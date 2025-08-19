# Version Compatibility Guide

This document contains the exact versions of all components used in this project to ensure successful builds and compatibility.

## Build Tools

| Component | Version | File Location | Purpose |
|-----------|---------|---------------|---------|
| **Gradle** | 8.7 | `gradle/wrapper/gradle-wrapper.properties` | Build system |
| **Android Gradle Plugin** | 8.4.1 | `build.gradle` (project level) | Android build plugin |
| **Kotlin** | 1.9.24 | `build.gradle` (project level) | Programming language |

## Android Configuration

| Component | Version | File Location | Purpose |
|-----------|---------|---------------|---------|
| **Compile SDK** | 34 | `app/build.gradle` | Target Android API |
| **Target SDK** | 33 | `app/build.gradle` | Google Play requirement |
| **Minimum SDK** | 26 | `app/build.gradle` | Device compatibility |

## Dependencies

### Core Dependencies

| Dependency | Version | Purpose | Notes |
|------------|---------|---------|-------|
| `xyz.metakeep.sdk:lib` | 2.0.3 | MetaKeep SDK | **CRITICAL**: Use `lib`, not `lib-android` |

### AndroidX Dependencies

| Dependency | Version | Purpose | Compatibility |
|------------|---------|---------|---------------|
| `androidx.core:core-ktx` | 1.13.1 | Core Android functionality | API 26+ |
| `androidx.appcompat:appcompat` | 1.7.0 | App compatibility | API 26+ |
| `androidx.activity:activity-ktx` | 1.9.1 | Activity extensions | API 26+ |
| `androidx.constraintlayout:constraintlayout` | 2.1.4 | Layout system | API 26+ |

### UI Dependencies

| Dependency | Version | Purpose | Compatibility |
|------------|---------|---------|---------------|
| `com.google.android.material:material` | 1.12.0 | Material Design | API 26+ |

### Test Dependencies

| Dependency | Version | Purpose | Notes |
|------------|---------|---------|-------|
| `junit:junit` | 4.13.2 | Unit testing | Standard testing |
| `androidx.test.ext:junit` | 1.1.3 | Android testing | API 26+ |
| `androidx.test.espresso:espresso-core` | 3.4.0 | UI testing | API 26+ |

## Critical Version Notes

### 1. MetaKeep SDK
- **Use**: `xyz.metakeep.sdk:lib:2.0.3`
- **Do NOT use**: `xyz.metakeep.sdk:lib-android:2.0.3`
- **Reason**: The `lib-android` artifact causes build failures and compatibility issues

### 2. Gradle Version
- **Minimum**: 8.7
- **Reason**: Required for Android Gradle Plugin 8.4.1 compatibility

### 3. Android Gradle Plugin
- **Version**: 8.4.1
- **Reason**: Latest stable version with full Kotlin 1.9.24 support

### 4. Target SDK
- **Version**: 33 (Android 13)
- **Reason**: Google Play Store requirement as of 2024

## Common Version Conflicts

### 1. Gradle vs AGP Mismatch
```
Error: Gradle 8.2 is not compatible with Android Gradle Plugin 8.4.1
Solution: Update Gradle to 8.7+
```

### 2. Kotlin vs AGP Mismatch
```
Error: Kotlin 1.9.0 is not compatible with AGP 8.4.1
Solution: Update Kotlin to 1.9.24+
```

### 3. MetaKeep SDK Artifact
```
Error: Could not resolve xyz.metakeep.sdk:lib-android:2.0.3
Solution: Use xyz.metakeep.sdk:lib:2.0.3
```

### 4. Target SDK Too Low
```
Error: Google Play requires targetSdkVersion 33 or higher
Solution: Set targetSdk to 33
```

## Verification Commands

After setting up the project, verify versions with:

```bash
# Check Gradle version
./gradlew --version

# Check Android Gradle Plugin version
./gradlew properties | grep "androidGradlePlugin"

# Check Kotlin version
./gradlew properties | grep "kotlin"

# Check all dependencies
./gradlew dependencies
```

---

**Remember**: These versions have been tested and verified to work together. Any deviation may cause build or runtime errors.
