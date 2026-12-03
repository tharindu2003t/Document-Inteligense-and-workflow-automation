# 05 — AUTOMATED TESTING AND DEBUGGING WALKTHROUGH

- **Baseline -> Final**: `16` tests -> `31` tests (`+15` new tests).
- **Real Bug Caught During `T-003A-FIX` Testing**:
  - `MongoMappingVerificationTest` මුලින්ම `Cannot create PersistentEntity for 'java.time.Instant'` (`InaccessibleObjectException`) error එක දුන්නා.
  - හේතුව: Bare `MongoMappingContext` එකට `MongoCustomConversions` (`SimpleTypeHolder`) register කර නොතිබීමයි. `context.setSimpleTypeHolder(new MongoCustomConversions(List.of()).getSimpleTypeHolder())` දැමූ පසු tests 2ම pass විය!
- **Real Bug Caught During Runtime Testing**:
  - `runtime_stdout.log` පරීක්ෂා කිරීමේදී `MongoAutoConfiguration` විසින් `localhost:27017` වෙත connect වන බව හඳුනාගෙන `application.yml` හි exclude guard එක දැමීමෙන් එය විසඳන ලදී.
