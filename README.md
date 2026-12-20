# jetpack-compose-ui-kit

Jetpack Compose quantity selector with caller-owned state.

**Developer preview · MIT**

Call Quantity(count) { count = it } from a composable with mutable count. The caller owns persistence. Verify that Remove and Add disable at opposite ends.

Android library module. Build with SDK 35, Gradle 8.9 and JDK 17. The unit test covers the reducer. Test the UI in an Android host.

## Check locally

```sh
gradle testDebugUnitTest assembleDebug
```

See [next steps](ROADMAP.md) and [contribution guidance](CONTRIBUTING.md).
