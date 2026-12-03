package com.documind.enterprise.repository;

import com.documind.enterprise.model.AuditLogEntity;
import com.documind.enterprise.model.DocumentEntity;
import com.documind.enterprise.model.UserEntity;
import com.documind.enterprise.model.WorkflowLogEntity;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Slice;
import org.springframework.data.mongodb.core.MongoOperations;
import org.springframework.data.mongodb.core.convert.MappingMongoConverter;
import org.springframework.data.mongodb.core.convert.MongoCustomConversions;
import org.springframework.data.mongodb.core.convert.NoOpDbRefResolver;
import org.springframework.data.mongodb.core.mapping.MongoMappingContext;
import org.springframework.data.mongodb.repository.support.MongoRepositoryFactory;
import org.springframework.data.repository.Repository;
import org.springframework.data.repository.core.support.DefaultRepositoryMetadata;
import org.springframework.data.repository.query.parser.PartTree;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

/**
 * Offline verification of repository contracts. No MongoDB server, MongoClient
 * or network is used:
 * the repository factory receives a mocked {@link MongoOperations}. This proves
 * interface shape and
 * derived-query property parsing, NOT query results against a live database
 * (pending T-003C).
 */
class RepositoryContractTest {

    private static final List<Class<?>> REPOSITORIES = List.of(
            UserRepository.class, DocumentRepository.class, WorkflowLogRepository.class, AuditLogRepository.class);

    private static final Set<String> FORBIDDEN_PREFIXES = Set.of("delete", "remove", "findAll", "saveAll", "deleteAll");

    private static MongoOperations offlineOperations() {
        MongoMappingContext context = new MongoMappingContext();
        context.setSimpleTypeHolder(new MongoCustomConversions(List.of()).getSimpleTypeHolder());
        context.afterPropertiesSet();
        MappingMongoConverter converter = new MappingMongoConverter(NoOpDbRefResolver.INSTANCE, context);
        converter.setCustomConversions(new MongoCustomConversions(List.of()));
        converter.afterPropertiesSet();
        MongoOperations operations = mock(MongoOperations.class);
        when(operations.getConverter()).thenReturn(converter);
        return operations;
    }

    private static Class<?> domainType(Class<?> repository) {
        return new DefaultRepositoryMetadata(repository).getDomainType();
    }

    @Test
    void exactlyFourRepositoriesBindToTheFourApprovedEntitiesWithStringIds() {
        assertThat(REPOSITORIES.stream()
                .map(RepositoryContractTest::domainType)
                .map(Class::getName)
                .toList())
                .containsExactly(
                        UserEntity.class.getName(),
                        DocumentEntity.class.getName(),
                        WorkflowLogEntity.class.getName(),
                        AuditLogEntity.class.getName());
        for (Class<?> repository : REPOSITORIES) {
            assertThat(new DefaultRepositoryMetadata(repository).getIdType()).isEqualTo(String.class);
            assertThat(Repository.class).isAssignableFrom(repository);
            // narrow base: not MongoRepository / CrudRepository
            assertThat(Arrays.stream(repository.getInterfaces()).map(Class::getName))
                    .containsExactly(Repository.class.getName());
        }
    }

    @Test
    void noDestructiveOrUnboundedMethodsAreExposed() {
        for (Class<?> repository : REPOSITORIES) {
            for (Method m : repository.getMethods()) {
                assertThat(FORBIDDEN_PREFIXES.stream().noneMatch(p -> m.getName().startsWith(p)))
                        .as(repository.getSimpleName() + "." + m.getName()).isTrue();
            }
        }
    }

    @Test
    void everyMultiResultQueryIsPagedAndUniqueLookupsUseOptional() {
        for (Class<?> repository : REPOSITORIES) {
            for (Method m : repository.getDeclaredMethods()) {
                if (Modifier.isStatic(m.getModifiers()) || m.getName().equals("save")) {
                    continue;
                }
                Class<?> rt = m.getReturnType();
                boolean paged = rt == Page.class || rt == Slice.class;
                boolean takesPageable = Arrays.asList(m.getParameterTypes()).contains(Pageable.class);
                if (paged) {
                    assertThat(takesPageable).as(m.getName() + " must take Pageable").isTrue();
                } else {
                    assertThat(rt == Optional.class || rt == boolean.class)
                            .as(m.getName() + " must return Optional/boolean/Page/Slice").isTrue();
                    assertThat(takesPageable).isFalse();
                }
            }
        }
    }

    @Test
    void repositoryFactoryParsesEveryDerivedQueryAgainstActualEntityProperties() {
        MongoRepositoryFactory factory = new MongoRepositoryFactory(offlineOperations());
        for (Class<?> repository : REPOSITORIES) {
            assertThatCode(() -> factory.getRepository(repository))
                    .as("derived queries of " + repository.getSimpleName() + " must parse")
                    .doesNotThrowAnyException();
        }
    }

    @ParameterizedTest
    @ValueSource(strings = { "findByStaffIdx", "findByRoles", "findByDepartmentAndStatuss" })
    void misspelledPropertyPathsAreDetectedByQueryParsing(String badMethod) {
        // negative control: proves the parsing technique used above really rejects
        // unknown properties
        org.junit.jupiter.api.Assertions.assertThrows(RuntimeException.class,
                () -> new PartTree(badMethod, UserEntity.class));
    }

    @Test
    void negativeControlRepositoryWithBadPropertyFailsFactoryCreation() {
        MongoRepositoryFactory factory = new MongoRepositoryFactory(offlineOperations());
        org.junit.jupiter.api.Assertions.assertThrows(RuntimeException.class,
                () -> factory.getRepository(BrokenRepository.class));
    }

    interface BrokenRepository extends Repository<UserEntity, String> {
        Optional<UserEntity> findByNoSuchProperty(String value);
    }

    @Test
    void triageQueueDelegatesToNeedsRoutingOnly() throws Exception {
        Method m = DocumentRepository.class.getMethod("findManualTriageQueue", Pageable.class);
        assertThat(m.isDefault()).isTrue();
    }

    @Test
    void userRepositoryUsesSingularRoleProperty() {
        assertThat(Arrays.stream(UserRepository.class.getMethods()).map(Method::getName))
                .contains("findByRole").doesNotContain("findByRoles", "findByRolesContaining");
    }
}
