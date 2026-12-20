# android-offline-first

Persistent offline counter with idempotent acknowledgement and restart recovery.

**Developer preview · MIT**

Record two counts, acknowledge the first and reopen. One count should remain. Each device sequence advances only after the previous count is acknowledged.

## Run on a device

Use JDK 17, Android SDK 35 and Gradle 8.9. Connect an API 26+ emulator or development device, then run `gradle installDebug`. Launch `android-offline-first`. Repeat the exercise with TalkBack, rotate the screen and restart. Local JVM tests cover the model. The activity still needs a device run.

The transport is simulated. A real receiver must deduplicate device and sequence pairs.

## Check locally

```sh
gradle testDebugUnitTest assembleDebug
```

See [next steps](ROADMAP.md) and [contribution guidance](CONTRIBUTING.md).
