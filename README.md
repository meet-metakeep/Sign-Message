# Sign Message - MetaKeep SDK Integration

Android application demonstrating MetaKeep SDK integration for signing messages. This project has been configured with the correct versions and dependencies to ensure compatibility and successful builds.

## Prerequisites

- **Android Studio**: Arctic Fox (2020.3.1) or later
- **Android SDK**: API Level 26+ (Android 8.0+)
- **Java**: JDK 8 or later
- **Gradle**: 8.7+
- **MetaKeep Account**: Developer account with app ID

## System Requirements

- **Minimum SDK**: API 26 (Android 8.0)
- **Target SDK**: API 33 (Android 13)
- **Compile SDK**: API 34 (Android 14)

## Installation & Setup

### 1. Clone the Repository

```bash
git clone https://github.com/meet-metakeep/Sign-Message.git
cd Sign-Message
```

### 2. Configure MetaKeep App ID

Update the `app/build.gradle` file with your MetaKeep app ID:

```gradle
manifestPlaceholders = [
    metakeepDomain: "YOUR_APP_ID.auth.metakeep.xyz",
    metakeepScheme: "com.example.signmessage"
]
```

**Important**: Replace `YOUR_APP_ID` with your actual MetaKeep app ID from the developer console.

### 3. Build and Run

```bash
# Clean build
./gradlew clean

# Build the project
./gradlew build

# Install on device/emulator
./gradlew installDebug

# Launch the app
adb shell am start -n com.example.signmessage/.MainActivity
```

## Dependencies

### Core Dependencies

```gradle
dependencies {
    // MetaKeep SDK - Core dependency
    implementation "xyz.metakeep.sdk:lib:2.0.3"
    
    // AndroidX Core
    implementation 'androidx.core:core-ktx:1.13.1'
    implementation 'androidx.appcompat:appcompat:1.7.0'
    implementation 'androidx.activity:activity-ktx:1.9.1'
    
    // UI Components
    implementation 'com.google.android.material:material:1.12.0'
    implementation 'androidx.constraintlayout:constraintlayout:2.1.4'
}
```

### Build Configuration

```gradle
// Project-level build.gradle
buildscript {
    ext.kotlin_version = "1.9.24"
    dependencies {
        classpath 'com.android.tools.build:gradle:8.4.1'
        classpath "org.jetbrains.kotlin:kotlin-gradle-plugin:$kotlin_version"
    }
}

// App-level build.gradle
android {
    compileSdk 34
    defaultConfig {
        minSdk 26
        targetSdk 33
    }
    compileOptions {
        sourceCompatibility JavaVersion.VERSION_1_8
        targetCompatibility JavaVersion.VERSION_1_8
    }
    kotlinOptions {
        jvmTarget = '1.8'
    }
}
```

## MetaKeep SDK Configuration

### 1. SDK Initialization

```kotlin
import xyz.metakeep.sdk.AppContext
import xyz.metakeep.sdk.MetaKeep
import xyz.metakeep.sdk.Callback

class MainActivity : AppCompatActivity() {
    private lateinit var metakeepSDK: MetaKeep
    
    private fun initializeMetaKeepSDK() {
        metakeepSDK = MetaKeep(
            appId = "YOUR_APP_ID",
            appContext = AppContext(this)
        )
    }
}
```

### 2. Sign Message Implementation

```kotlin
private fun signMessage(message: String, reason: String) {
    val callback = Callback(
        onSuccess = { response ->
            // Handle successful signing
            Log.d("MetaKeep", "Success: $response")
        },
        onFailure = { error ->
            // Handle signing failure
            Log.d("MetaKeep", "Failure: $error")
        }
    )
    
    metakeepSDK.signMessage(message, reason, callback)
}
```

### 3. Deep Link Configuration

The app is configured to handle MetaKeep authentication callbacks through deep links:

```xml
<intent-filter android:autoVerify="true">
    <action android:name="android.intent.action.VIEW" />
    <category android:name="android.intent.category.DEFAULT" />
    <category android:name="android.intent.category.BROWSABLE" />
    <data android:scheme="${metakeepScheme}" />
    <data android:host="${metakeepDomain}" />
</intent-filter>
```

## Troubleshooting

### Common Build Issues

1. **Gradle Version Mismatch**
   - Ensure you're using Gradle 8.7+
   - Update `gradle-wrapper.properties` if needed

2. **Android Gradle Plugin Version**
   - Use version 8.4.1 or later
   - Update in project-level `build.gradle`

3. **Kotlin Version**
   - Use Kotlin 1.9.24 or later
   - Ensure consistency between project and app levels

4. **MetaKeep SDK Dependency**
   - Use `xyz.metakeep.sdk:lib:2.0.3` 
   - Ensure proper repository configuration

### Runtime Issues

1. **App Not Responding to Deep Links**
   - Verify manifest placeholders are correctly set
   - Check that `metakeepDomain` and `metakeepScheme` are properly configured

2. **SDK Initialization Failure**
   - Verify app ID is correct
   - Check internet connectivity
   - Ensure proper permissions are granted

## Version Compatibility Matrix

| Component | Version | Notes |
|-----------|---------|-------|
| **Gradle** | 8.7+ | Required for Android Gradle Plugin 8.4.1 |
| **Android Gradle Plugin** | 8.4.1+ | Latest stable version |
| **Kotlin** | 1.9.24+ | Compatible with AGP 8.4.1 |
| **MetaKeep SDK** | 2.0.3 | Latest stable version |
| **Compile SDK** | 34 | Android 14 |
| **Target SDK** | 33 | Android 13 (Google Play requirement) |
| **Minimum SDK** | 26 | Android 8.0 |


