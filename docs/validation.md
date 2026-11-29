# Validation scope

## Planner unit checks

Run from the repository root with a full JDK 11+ and Bash:

```bash
bash scripts/check-planner.sh
```

The script uses the JDK compiler module with `--release 11`, creates a temporary build directory, runs the Java test harness, and removes the build directory. Failures throw an assertion or compilation error and result in a nonzero exit code. No Maven, external dependencies, devices or credentials are involved.

The 16 checks cover control precedence, highest-confidence selection, error priority, default and configured confidence decisions, inclusive boundaries, unchanged screens, empty detections, observation exhaustion, exact deadline boundaries, prevention of late taps, tap exhaustion, terminal state retention, invalid boxes/confidence, metadata and configuration validation.

## Local evidence

On November 28, 2026, all 16 checks passed on the available OpenJDK 21 runtime. This workspace includes the compiler module but omits the JDK release-symbol archive, so local compilation used `-source 11 -target 11` rather than `--release 11`. That validates source/bytecode targeting and behavior on Java 21; the GitHub Actions JDK 11 job is the separate compatibility check on Java 11.

The CI workflow uses full Temurin JDK installations on versions 11 and 21. Consult the actual workflow runs for CI status. The policy checks do not validate Appium/Selenium integration, inference quality, coordinate transformation, player diagnostics or the private CRM.
