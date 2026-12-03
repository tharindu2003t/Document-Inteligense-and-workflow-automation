# 12 — REGRESSION TEST REPORT (T-003-UPGRADE)

- **Command**: `.\mvnw.cmd verify -o` (after all `4.1.3` fixes, Java `21.0.13.1`)
- **Result**: **`BUILD SUCCESS`** — `Tests run: 11, Failures: 0, Errors: 0, Skipped: 0`
  - `DocuMindApplicationTests`: `1/1` (`4.952 s`)
  - `GlobalExceptionHandlerTest`: `4/4` (`2.183 s`)
  - `HealthAndSecurityBaselineTest`: `6/6` (`1.038 s`)
- **Comparison vs Baseline (`3.3.11`)**: `11/11` preserved (`0` tests disabled or weakened).
- **Status**: `PASSED`
