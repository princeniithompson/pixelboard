# PixelBoard — GO BIG A-TO-Z BLUEPRINT

## AI REBUILD & UPLOAD GUIDE
- **App Name**: PixelBoard
- **Package Name**: `com.akshaykadam.pixelboard`
- **Version**: 18.6.3.1002251336-release-arm64-v8a (code 176071768)
- **SDK**: minSdk=29, targetSdk=37
- **APK Size**: 121.8 MB
- **App Classes Exported**: 160 / 160 (100% — ZERO CAPS)
- **Decoded XML Files**: 158
- **Text Assets**: 1
- **Binary Media / Fonts / Raw**: 578
- **Native Libraries (.so)**: 17
- **Export Truncated**: NO (100% complete A-to-Z)

### How to Rebuild This App in AI Studio, Gemini, or ChatGPT
1. **Best for AI Studio**: Unzip this Go Big bundle and push the `app/` + `gradle/` structure to GitHub, then import into AI Studio (or upload files from `decompiled/java/`, `app/src/main/res/`, and `AndroidManifest.xml`).
2. **Best for Chat without Token Crashes**: Use the files in `ai_parts/` (0 Java part(s), 0 Smali part(s)). Each part stays under ~1.5 MB (~375K tokens) so Gemini and ChatGPT will never fail with `exceeded the maximum number of tokens allowed`.
3. **Exact Logic & UI**: `decompiled/java/` has full constant-propagated pseudo-Java (no line caps), `decompiled/smali/` has exact Dalvik bytecode, and `app/src/main/res/` has decoded layouts, vector icons, strings, colors, and raw images/fonts.

## 1. RECONSTRUCTED GRADLE SETUP
### `settings.gradle.kts`
```kotlin
pluginManagement {
    repositories {
        google()
        mavenCentral()
        gradlePluginPortal()
    }
}
dependencyResolutionManagement {
    repositoriesMode.set(RepositoriesMode.FAIL_ON_PROJECT_REPOS)
    repositories {
        google()
        mavenCentral()
    }
}
rootProject.name = "PixelBoard"
include(":app")
```

### `app/build.gradle.kts`
```kotlin
// Reconstructed from APK metadata, AndroidManifest.xml, and DEX library signatures.
plugins {
    id("com.android.application")
    id("org.jetbrains.kotlin.android")
}

android {
    namespace = "com.akshaykadam.pixelboard"
    compileSdk = 37

    defaultConfig {
        applicationId = "com.akshaykadam.pixelboard"
        minSdk = 29
        targetSdk = 37
        versionCode = 176071768
        versionName = "18.6.3.1002251336-release-arm64-v8a"
    }
}

dependencies {
    implementation("androidx.core:core-ktx:1.15.0")
    implementation("com.squareup.okhttp3:okhttp:4.12.0")
}
```

## 2. ANDROID MANIFEST (DECODED)
```xml
<?xml version="1.0" encoding="utf-8"?>
<manifest
  xmlns:android="http://schemas.android.com/apk/res/android"
  android:versionCode="176071768"
  android:versionName="18.6.3.1002251336-release-arm64-v8a"
  android:compileSdkVersion="37"
  android:compileSdkVersionCodename="DEV"
  coreApp="true"
  package="com.akshaykadam.pixelboard"
  platformBuildVersionCode="37"
  platformBuildVersionName="DEV">
  <uses-sdk
    android:minSdkVersion="29"
    android:targetSdkVersion="37">
  </uses-sdk>
  <original-package android:name="com.android.inputmethod.latin">
  </original-package>
  <supports-screens
    android:anyDensity="true"
    android:smallScreens="true"
    android:normalScreens="true"
    android:largeScreens="true">
  </supports-screens>
  <uses-permission android:name="android.permission.ACCESS_NETWORK_STATE">
  </uses-permission>
  <uses-permission android:name="android.permission.ACCESS_WIFI_STATE">
  </uses-permission>
  <uses-permission android:name="android.permission.GET_ACCOUNTS">
  </uses-permission>
  <uses-permission android:name="android.permission.INTERNET">
  </uses-permission>
  <uses-permission android:name="android.permission.READ_CONTACTS">
  </uses-permission>
  <uses-permission android:name="android.permission.READ_USER_DICTIONARY">
  </uses-permission>
  <uses-permission android:name="android.permission.RECEIVE_BOOT_COMPLETED">
  </uses-permission>
  <uses-permission android:name="android.permission.VIBRATE">
  </uses-permission>
  <uses-permission android:name="android.permission.WRITE_USER_DICTIONARY">
  </uses-permission>
  <uses-permission android:name="android.permission.GET_PACKAGE_SIZE">
  </uses-permission>
  <uses-permission android:name="android.permission.WAKE_LOCK">
  </uses-permission>
  <uses-permission android:name="com.google.android.providers.gsf.permission.READ_GSERVICES">
  </uses-permission>
  <uses-permission-sdk-23 android:name="android.permission.READ_MEDIA_IMAGES">
  </uses-permission-sdk-23>
  <uses-permission-sdk-23 android:name="android.permission.READ_MEDIA_VISUAL_USER_SELECTED">
  </uses-permission-sdk-23>
  <uses-permission-sdk-23 android:name="android.permission.RECORD_AUDIO">
  </uses-permission-sdk-23>
  <uses-permission android:name="android.permission.FOREGROUND_SERVICE">
  </uses-permission>
  <uses-permission-sdk-23 android:name="android.permission.INTERACT_ACROSS_PROFILES">
  </uses-permission-sdk-23>
  <uses-permission android:name="com.google.android.setupwizard.READ_DEVICE_ORIGIN_FIRST_PARTY">
  </uses-permission>
  <uses-feature
    android:name="android.hardware.faketouch"
    android:required="true">
  </uses-feature>
  <uses-feature
    android:name="android.hardware.screen.portrait"
    android:required="false">
  </uses-feature>
  <uses-feature
    android:name="android.hardware.microphone"
    android:required="false">
  </uses-feature>
  <uses-feature
    android:name="android.hardware.wifi"
    android:required="false">
  </uses-feature>
  <uses-permission-sdk-23 android:name="android.permission.CAMERA">
  </uses-permission-sdk-23>
  <uses-feature
    android:name="android.hardware.camera.any"
    android:required="false">
  </uses-feature>
  <uses-feature
    android:name="android.hardware.camera"
    android:required="false">
  </uses-feature>
  <uses-feature
    android:name="android.hardware.camera.autofocus"
    android:required="false">
  </uses-feature>
  <uses-permission-sdk-23
    android:name="android.permission.READ_EXTERNAL_STORAGE"
    android:maxSdkVersion="32">
  </uses-permission-sdk-23>
  <uses-permission android:name="com.google.android.apps.aicore.service.BIND_SERVICE">
  </uses-permission>
  <uses-permission android:name="android.permission.INJECT_KEY_EVENTS">
  </uses-permission>
  <uses-permission android:name="android.permission.PERSONAL_CONTEXT_PUBLISH_HINTS">
  </uses-permission>
  <uses-permission android:name="android.permission.PERSONAL_CONTEXT_RECEIVE_INSIGHTS">
  </uses-permission>
  <uses-permission android:name="android.permission.PERSONAL_CONTEXT_HOST_INSIGHT_SURFACE">
  </uses-permission>
  <uses-permission android:name="com.google.android.apps.miphone.astrea.permission.RECEIVE_CONVERSATION_ID">
  </uses-permission>
  <queries>
    <package android:name="com.google.android.apps.inputmethod.datahound.app">
    </package>
    <package android:name="com.google.android.inputmethod.keyboarddevutils">
    </package>
    <package android:name="com.google.android.as">
    </package>
    <intent>
      <action android:name="android.view.InputMethod">
      </action>
    </intent>
    <package android:name="com.google.android.apps.village.boond">
    </package>
    <intent>
      <action android:name="android.intent.action.VIEW">
      </action>
      <category android:name="android.intent.category.BROWSABLE">
      </category>
      <data android:scheme="https">
      </data>
    </intent>
    <package android:name="com.google.android.apps.pixel.customizationbundle">
    </package>
    <package android:name="com.google.android.apps.pixel.creativeassistant">
    </package>
    <package android:name="com.google.android.googlequicksearchbox">
    </package>
    <package android:name="com.google.android.apps.bard">
    </package>
    <package android:name="com.google.android.apps.internal.betterbug">
    </package>
    <package android:name="com.google.android.marvin.talkback">
    </package>
    <package android:name="com.google.android.accessibility.talkback">
    </package>
    <package android:name="com.google.android.as.oss">
    </package>
    <intent>
      <action android:name="com.android.photopicker.core.embedded.EmbeddedService.BIND">
      </action>
    </intent>
    <package android:name="com.google.android.aicore">
    </package>
    <intent>
      <action android:name="androidx.window.extensions.layout.EngagementModeService">
      </action>
    </intent>
    <package android:name="com.google.android.tts">
    </package>
    <package android:name="com.google.audio.hearing.visualization.accessibility.scribe">
    </package>
  </queries>
  <permission
    android:name="com.akshaykadam.pixelboard.pixelbundle.RECEIVER"
    android:protectionLevel="0x8000002"
    android:knownCerts="@array/array_0x7f030084">
  </permission>
  <permission
    android:name="com.akshaykadam.pixelboard.DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION"
    android:protectionLevel="0x2">
  </permission>
  <uses-permission android:name="android.permission.CAMERA">
  </uses-permission>
  <uses-permission android:name="android.permission.READ_MEDIA_IMAGES">
  </uses-permission>
  <uses-permission android:name="android.permission.READ_EXTERNAL_STORAGE">
  </uses-permission>
  <uses-permission android:name="android.permission.REQUEST_INSTALL_PACKAGES">
  </uses-permission>
  <application
    android:theme="@style/style_0x7f150029"
    android:label="PixelBoard"
    android:icon="@mipmap/ic_app"
    android:name="com.google.android.apps.inputmethod.latin.HiltLatinApp"
    android:backupAgent="com.google.android.libraries.inputmethod.backup.BackupAgent"
    android:allowBackup="true"
    android:killAfterRestore="false"
    android:restoreAnyVersion="true"
    android:supportsRtl="true"
    android:multiArch="false"
    android:extractNativeLibs="false"
    android:usesCleartextTraffic="false"
    android:roundIcon="@mipmap/ic_app_round"
    android:appComponentFactory="androidx.core.app.CoreComponentFactory"
    android:crossProfile="true"
    android:gwpAsanMode="1"
    android:enableOnBackInvokedCallback="true">
    <property
      android:name="android.window.PROPERTY_ACTIVITY_EMBEDDING_SPLITS_ENABLED"
      android:value="true">
    </property>
    <profileable android:shell="true">
    </profileable>
    <uses-native-library
      android:name="libedgetpu_util.so"
      android:required="false">
    </uses-native-library>
    <uses-native-library
      android:name="libedgetpu_client.google.so"
      android:required="false">
    </uses-native-library>
    <meta-data
      android:name="com.google.android.backup.api_key"
      android:value="AEdPqrEAAAAIl3fO6Spo7vqdonbORA0gOqfXPTnKWTdG6eHJNA">
    </meta-data>
    <meta-data
      android:name="com.google.android.partnersetup.RLZ_BOUNTY_ACCESS_POINT"
      android:value="y0,yg">
    </meta-data>
    <service
      android:name="com.android.inputmethod.latin.LatinIME"
      android:permission="android.permission.BIND_INPUT_METHOD"
      android:exported="true"
      android:directBootAware="true">
      <intent-filter>
        <action android:name="android.view.InputMethod">
        </action>
      </intent-filter>
      <meta-data
        android:name="android.view.im"
        android:resource="@xml/method">
      </meta-data>
    </service>
    <activity
      android:theme="@style/SettingsTheme.Transparent"
      android:name="com.google.android.libraries.inputmethod.launcher.LauncherActivity"
      android:enabled="@bool/show_launcher_icon"
      android:exported="true"
      android:configChanges="0x4a0">
      <intent-filter>
        <action android:name="android.intent.action.MAIN">
        </action>
        <category android:name="android.intent.category.LAUNCHER">
        </category>
      </intent-filter>
    </activity>
    <service
      android:name="com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService"
      android:enabled="false"
      android:exported="false"
      android:process="">
      <intent-filter>
        <action android:name="com.google.android.libraries.phenotype.registration.PhenotypeMetadataHolderService">
        </action>
      </intent-filter>
      <meta-data
        android:name="com.google.android.gms.phenotype.heterodyne_info.binarypb:com.google.android.apps.search.assistant.device"
        android:resource="@raw/raw_0x7f130006">
      </meta-data>
      <meta-data
        android:name="com.google.android.gms.phenotype.heterodyne_info.binarypb:com.google.android.gms.auth_account_client"
        android:resource="@raw/raw_0x7f130007">
      </meta-data>
      <meta-data
        android:name="com.google.android.gms.phenotype.registration.binarypb:com.google.android.gms.auth_account_client"
        android:resource="@raw/raw_0x7f130008">
      </meta-data>
      <meta-data
        android:name="com.google.android.gms.phenotype.heterodyne_info.binarypb:com.google.android.gms.learning"
        android:resource="@raw/raw_0x7f13000f">
      </meta-data>
      <meta-data
        android:name="com.google.android.gms.phenotype.registration.binarypb:com.google.android.gms.learning"
        android:resource="@raw/raw_0x7f130010">
      </meta-data>
      <meta-data
        android:name="com.google.android.gms.phenotype.heterodyne_info.binarypb:com.google.android.gms.clearcut_client"
        android:resource="@raw/raw_0x7f130009">
      </meta-data>
      <meta-data
        android:name="com.google.android.gms.phenotype.registration.binarypb:com.google.android.gms.clearcut_client"
        android:resource="@raw/raw_0x7f13000a">
      </meta-data>
      <meta-data
        android:name="com.google.android.gms.phenotype.heterodyne_info.binarypb:com.google.android.libraries.consentverifier"
        android:resource="@raw/raw_0x7f130035">
      </meta-data>
      <meta-data
        android:name="com.google.android.gms.phenotype.registration.binarypb:com.google.android.libraries.consentverifier"
        android:resource="@raw/raw_0x7f130036">
      </meta-data>
      <meta-data
        android:name="com.google.android.gms.phenotype.heterodyne_info.binarypb:com.google.android.gms"
        android:resource="@raw/raw_0x7f13000d">
      </meta-data>
      <meta-data
        android:name="com.google.android.gms.phenotype.heterodyne_info.binarypb:com.google.android.gms.droidguardclient"
        android:resource="@raw/raw_0x7f13000b">
      </meta-data>
      <meta-data
        android:name="com.google.android.gms.phenotype.registration.binarypb:com.google.android.gms.droidguardclient"
        android:resource="@raw/raw_0x7f13000c">
      </meta-data>
      <meta-data
        android:name="com.google.android.gms.phenotype.registration.binarypb:com.google.android.gms.icing.mdd"
        android:resource="@raw/raw_0x7f13000e">
      </meta-data>
      <meta-data
        android:name="com.google.android.gms.phenotype.heterodyne_info.binarypb:com.google.android.gms.setupservices"
        android:resource="@raw/raw_0x7f130011">
      </meta-data>
      <meta-data
        android:name="com.google.android.gms.phenotype.heterodyne_info.binarypb:com.google.android.gms.usagereporting"
        android:resource="@raw/raw_0x7f130012">
      </meta-data>
      <meta-data
        android:name="com.google.android.gms.phenotype.registration.binarypb:com.akshaykadam.pixelboard"
        android:resource="@raw/raw_0x7f13002a">
      </meta-data>
      <meta-data
        android:name="com.google.android.gms.phenotype.heterodyne_info.binarypb:com.google.android.libraries.performance.primes"
        android:resource="@raw/raw_0x7f130037">
      </meta-data>
      <meta-data
        android:name="com.google.android.gms.phenotype.registration.binarypb:com.google.android.libraries.performance.primes"
        android:resource="@raw/raw_0x7f130038">
      </meta-data>
    </service>
    <meta-data
      android:name="com.google.android.gms.phenotype.registration.xml:com.google.android.gms.auth_account_client"
      android:resource="@xml/xml_0x7f170005">
    </meta-data>
    <meta-data
      android:name="com.google.android.gms.phenotype.registration.xml:com.google.android.gms.learning"
      android:resource="@xml/xml_0x7f170009">
    </meta-data>
    <meta-data
      android:name="com.google.android.gms.phenotype.registration.xml:com.google.android.gms.clearcut_client"
      android:resource="@xml/xml_0x7f170006">
    </meta-data>
    <meta-data
      android:name="com.google.android.gms.phenotype.registration.xml:com.google.android.libraries.consentverifier"
      android:resource="@xml/xml_0x7f17002c">
    </meta-data>
    <meta-data
      android:name="com.google.android.gms.phenotype.registration.xml:com.google.android.gms.droidguardclient"
      android:resource="@xml/xml_0x7f170007">
    </meta-data>
    <meta-data
      android:name="com.google.android.gms.phenotype.registration.xml:com.google.android.gms.icing.mdd"
      android:resource="@xml/xml_0x7f170008">
    </meta-data>
    <meta-data
      android:name="com.google.android.gms.phenotype.registration.xml:com.akshaykadam.pixelboard"
      android:resource="@xml/xml_0x7f170021">
    </meta-data>
    <meta-data
      android:name="com.google.android.gms.phenotype.registration.xml:com.google.android.libraries.performance.primes"
      android:resource="@xml/xml_0x7f17002d">
    </meta-data>
    <receiver
      android:name="com.google.android.apps.inputmethod.latin.core.ApkUpdatedReceiver"
      android:exported="false">
      <intent-filter>
        <action android:name="android.intent.action.MY_PACKAGE_REPLACED">
        </action>
      </intent-filter>
    </receiver>
    <activity
      android:theme="@style/DayNightTheme.NoActionBar"
      android:name="com.google.android.apps.inputmethod.latin.firstrun.LatinFirstRunActivity"
      android:exported="false"
      android:finishOnTaskLaunch="true"
      android:clearTaskOnLaunch="true"
      android:launchMode="2"
      android:configChanges="0x420"
      android:windowSoftInputMode="0x3">
      <intent-filter>
        <action android:name="com.google.android.libraries.inputmethod.launcher.FIRST_RUN">
        </action>
        <category android:name="android.intent.category.DEFAULT">
        </category>
      </intent-filter>
    </activity>
    <meta-data
      android:name="android.content.APP_RESTRICTIONS"
      android:resource="@xml/xml_0x7f170001">
    </meta-data>
    <activity
      android:theme="@style/style_0x7f150431"
      android:label="PixelBoard Settings"
      android:name="com.google.android.apps.inputmethod.latin.preference.SettingsActivity"
      android:exported="true"
      android:taskAffinity="com.google.android.apps.inputmethod.latin.preference.SettingsActivity"
      android:configChanges="0x30">
    </activity>
    <provider
      android:name="com.google.android.apps.inputmethod.latin.preference.SettingsSearchIndexablesProvider"
      android:permission="android.permission.READ_SEARCH_INDEXABLES"
      android:enabled="false"
      android:exported="true"
      android:multiprocess="false"
      android:authorities="com.akshaykadam.pixelboard"
      android:grantUriPermissions="true">
      <intent-filter>
        <action android:name="android.content.action.SEARCH_INDEXABLES_PROVIDER">
        </action>
      </intent-filter>
    </provider>
    <activity
      android:theme="@style/DayNightTheme.NoActionBar"
      android:name="com.google.android.apps.inputmethod.libs.sharing.SharingLinkReceiveActivity"
      android:exported="false">
      <intent-filter>
        <action android:name="com.google.android.libraries.inputmethod.launcher.SHARING_LINK">
        </action>
        <category android:name="android.intent.category.DEFAULT">
        </category>
      </intent-filter>
    </activity>
    <activity
      android:theme="@style/SettingsTheme.Transparent"
      android:name="com.google.android.apps.inputmethod.latin.sharing.LinkReceivingLauncherActivity"
      android:exported="true"
      android:configChanges="0x4a0">
      <intent-filter>
        <action android:name="android.intent.action.VIEW">
        </action>
        <category android:name="android.intent.category.DEFAULT">
        </category>
        <category android:name="android.intent.category.BROWSABLE">
        </category>
        <data
          android:scheme="https"
          android:host="deeplink.com.akshaykadam.pixelboard">
        </data>
      </intent-filter>
    </activity>
    <service
      android:label="PixelBoard Spell Checker"
      android:name="com.android.inputmethod.latin.spellcheck.AndroidSpellCheckerService"
      android:permission="android.permission.BIND_TEXT_SERVICE"
      android:exported="true">
      <intent-filter>
        <action android:name="android.service.textservice.SpellCheckerService">
        </action>
      </intent-filter>
      <meta-data
        android:name="android.view.textservice.scs"
        android:resource="@xml/spell_checker">
      </meta-data>
    </service>
    <activity
      android:theme="@style/style_0x7f150431"
      android:label="PixelBoard Spell Checker Settings"
      android:name="com.google.android.apps.inputmethod.latin.spelling.LatinSpellCheckerSettingsActivity"
      android:exported="true">
      <intent-filter>
        <action android:name="android.intent.action.MAIN">
        </action>
      </intent-filter>
    </activity>
    <activity
      android:theme="@style/style_0x7f150431"
      android:label="@string/string_0x7f1416a1"
      android:name="com.google.android.apps.inputmethod.latin.stylus.StylusSettingsActivity"
      android:exported="true">
    </activity>
    <service
      android:name="com.google.android.gms.learning.internal.training.InAppTrainingService"
      android:enabled="true"
      android:exported="false"
      android:process=":train">
      <intent-filter>
        <action android:name="com.google.android.gms.learning.training.START">
        </action>
      </intent-filter>
    </service>
    <provider
      android:name="com.google.android.apps.inputmethod.libs.clipboard.ClipboardContentProvider"
      android:exported="false"
      android:authorities="com.akshaykadam.pixelboard.clipboard_content">
    </provider>
    <service
      android:name="com.google.android.apps.inputmethod.libs.dataservice.superpacks.SuperpacksForegroundTaskService"
      android:exported="false"
      android:foregroundServiceType="0x800">
    </service>
    <service
      android:name="com.google.android.apps.inputmethod.libs.dataservice.superpacks.SuperpacksBackgroundJobService"
      android:permission="android.permission.BIND_JOB_SERVICE"
      android:exported="false">
    </service>
    <receiver
      android:name="com.google.android.apps.inputmethod.libs.kcm.InputDeviceReceiver"
      android:exported="true">
      <intent-filter>
        <action android:name="android.hardware.input.action.QUERY_KEYBOARD_LAYOUTS">
        </action>
      </intent-filter>
      <meta-data
        android:name="android.hardware.input.metadata.KEYBOARD_LAYOUTS"
        android:resource="@xml/xml_0x7f17082f">
      </meta-data>
    </receiver>
    <provider
      android:name="com.google.android.apps.inputmethod.libs.keyhound.InputActionFileProvider"
      android:exported="false"
      android:authorities="com.akshaykadam.pixelboard.inputactionprovider"
      android:grantUriPermissions="true">
      <meta-data
        android:name="android.support.FILE_PROVIDER_PATHS"
        android:resource="@xml/input_action_path">
      </meta-data>
    </provider>
    <meta-data
      android:name="com.google.android.gms.version"
      android:value="@integer/google_play_services_version">
    </meta-data>
    <activity
      android:theme="@style/style_0x7f150767"
      android:name="com.google.android.apps.inputmethod.libs.search.sticker.StickerFavoritePacksReorderActivity"
      android:exported="false">
    </activity>
    <activity
      android:theme="@style/style_0x7f150767"
      android:name="com.google.android.apps.inputmethod.libs.search.sticker.StickerPacksManagementActivity"
      android:exported="false">
    </activity>
    <activity
      android:theme="@style/style_0x7f150251"
      android:name="com.google.android.apps.inputmethod.libs.swissarmyknife.DecoderStateReportActivity"
      android:exported="false"
      android:configChanges="0x480">
    </activity>
    <activity
      android:theme="@style/style_0x7f150515"
      android:name="com.google.android.apps.inputmethod.libs.swissarmyknife.QualityBugReportActivity"
      android:exported="false"
      android:excludeFromRecents="true"
      android:configChanges="0x480"
      android:windowSoftInputMode="0x12"
      preprocess_flags="[swissarmyknife]">
    </activity>
    <provider
      android:name="com.google.android.apps.inputmethod.libs.swissarmyknife.CrashResistantSwissArmyKnifeFileProvider"
      android:exported="false"
      android:authorities="com.akshaykadam.pixelboard.swissarmyknifefileprovider"
      android:grantUriPermissions="true">
      <meta-data
        android:name="android.support.FILE_PROVIDER_PATHS"
        android:resource="@xml/sak_file_provider_paths">
      </meta-data>
    </provider>
    <activity
      android:theme="@style/style_0x7f1509fc"
      android:label="@string/theme_builder_title"
      android:name="com.google.android.apps.inputmethod.libs.theme.builder.ThemeBuilderActivity"
      android:exported="false"
      android:configChanges="0xf80">
    </activity>
    <activity
      android:theme="@style/style_0x7f1509fc"
      android:label="@string/theme_editor_title"
      android:name="com.google.android.apps.inputmethod.libs.theme.builder.ThemeEditorActivity"
      android:exported="false"
      android:configChanges="0xf80">
    </activity>
    <service
      android:name="com.google.android.apps.inputmethod.libs.trainingcache.examplestoreservice.ExampleStoreServiceMultiplexer"
      android:enabled="true"
      android:exported="false"
      android:process=":train">
      <intent-filter>
        <action android:name="com.google.android.gms.learning.EXAMPLE_STORE">
        </action>
      </intent-filter>
      <intent-filter android:priority="-100">
        <action android:name="com.google.android.gms.learning.EXAMPLE_STORE_V2">
        </action>
        <data android:scheme="app">
        </data>
      </intent-filter>
    </service>
    <service
      android:name="com.google.android.apps.inputmethod.libs.trainingcache.replaycache.precomputedfeature.speech.examplestoreservice.SpeechPrecomputedFeatureExampleStoreService"
      android:enabled="true"
      android:exported="false">
      <intent-filter android:priority="0">
        <action android:name="com.google.android.gms.learning.EXAMPLE_STORE_V2">
        </action>
        <data
          android:scheme="app"
          android:host="*"
          android:pathPrefix="/speech_precomputed_feature_data">
        </data>
      </intent-filter>
    </service>
    <service
      android:name="com.google.android.apps.inputmethod.libs.trainingcache.replaycache.sanitycheckeval.nwpp13n.examplestoreservice.NwpSanityCheckEvalExampleStoreService"
      android:enabled="true"
      android:exported="false">
      <intent-filter android:priority="0">
        <action android:name="com.google.android.gms.learning.EXAMPLE_STORE_V2">
        </action>
        <data
          android:scheme="app"
          android:host="*"
          android:pathPrefix="/nwp_sanity_check_eval_data">
        </data>
      </intent-filter>
    </service>
    <activity
      android:theme="@style/Theme.AppCompat.Light.NoActionBar.Translucent"
      android:name="com.google.android.apps.inputmethod.libs.universaldictation.utils.StartActivityForResult"
      android:exported="false">
    </activity>
    <activity
      android:theme="@style/style_0x7f150b06"
      android:name="com.google.android.play.core.common.PlayCoreDialogWrapperActivity"
      android:exported="false"
      android:stateNotNeeded="true">
    </activity>
    <activity
      android:name="com.google.android.play.core.missingsplits.PlayCoreMissingSplitsActivity"
      android:enabled="false"
      android:exported="false"
      android:process=":playcore_missing_splits_activity"
      android:stateNotNeeded="true"
      android:launchMode="3">
    </activity>
    <activity
      android:theme="@0x01030010"
      android:name="com.google.android.gms.common.api.GoogleApiActivity"
      android:exported="false">
    </activity>
    <service
      android:name="com.google.android.gms.learning.internal.training.InAppJobService"
      android:permission="android.permission.BIND_JOB_SERVICE"
      android:enabled="true"
      android:exported="false">
    </service>
    <service
      android:name="com.google.firebase.components.ComponentDiscoveryService"
      android:exported="false">
      <meta-data
        android:name="com.google.firebase.components:com.google.firebase.dynamiclinks.internal.FirebaseDynamicLinkRegistrar"
        android:value="com.google.firebase.components.ComponentRegistrar">
      </meta-data>
    </service>
    <receiver
      android:name="com.google.android.libraries.appdoctor.AppDoctorReceiver"
      android:permission="com.google.android.gms.permission.INTERNAL_BROADCAST"
      android:exported="true">
      <intent-filter>
        <action android:name="com.google.android.libraries.appdoctor.ACTION_TELE_DOCTOR_FIX">
        </action>
      </intent-filter>
    </receiver>
    <receiver
      android:name="com.google.android.libraries.inputmethod.accounts.checker.AccountsCapabilitiesChangedReceiver"
      android:enabled="@bool/bool_0x7f0500b4"
      android:exported="@bool/bool_0x7f0500b4">
      <intent-filter>
        <action android:name="com.google.android.gms.auth.ACCOUNT_CAPABILITIES_CHANGED">
        </action>
      </intent-filter>
    </receiver>
    <activity
      android:theme="@style/style_0x7f150a0e"
      android:name="com.google.android.libraries.inputmethod.activitytransition.KeyboardActivityResultTrampolineActivity"
      android:exported="false"
      android:excludeFromRecents="true">
    </activity>
    <provider
      android:name="com.google.android.libraries.inputmethod.startup.MainProcessInitializationProvider"
      android:exported="false"
      android:authorities="com.akshaykadam.pixelboard.androidx-startup"
      android:initOrder="0x7ffffffe"
      android:directBootAware="true">
      <meta-data
        android:name="com.google.android.libraries.inputmethod.appdoctor.initializer.AppDoctorInitializer"
        android:value="androidx.startup">
      </meta-data>
      <meta-data
        android:name="com.google.android.libraries.inputmethod.appstart.initializer.AppStartTrackerInitializer"
        android:value="androidx.startup">
      </meta-data>
      <meta-data
        android:name="com.google.android.libraries.inputmethod.flogger.initializer.FloggerInitializer"
        android:value="androidx.startup">
      </meta-data>
      <meta-data
        android:name="com.google.android.libraries.inputmethod.lethe.initializer.CrashProtectorInitializer"
        android:value="androidx.startup">
      </meta-data>
      <meta-data
        android:name="com.google.android.libraries.inputmethod.metrics.initializer.MetricsManagerInitializer"
        android:value="androidx.startup">
      </meta-data>
      <meta-data
        android:name="com.google.android.libraries.inputmethod.statusmonitors.initializer.DeviceStatusInitializer"
        android:value="androidx.startup">
      </meta-data>
      <meta-data
        android:name="com.google.android.libraries.inputmethod.strictmode.initializer.StrictModeInitializer"
        android:value="androidx.startup">
      </meta-data>
      <meta-data
        android:name="com.google.android.libraries.inputmethod.userunlock.initializer.UserUnlockMonitorInitializer"
        android:value="androidx.startup">
      </meta-data>
    </provider>
    <activity
      android:theme="@0x01030237"
      android:label="BlankActivity"
      android:name="com.google.android.libraries.inputmethod.blankactivity.BlankActivity"
      android:exported="false"
      android:configChanges="0x40001fff">
    </activity>
    <activity
      android:theme="@0x01030130"
      android:name="com.google.android.libraries.inputmethod.companionwidget.accesspoint.PhysicalKeyboardShortcutsActivity"
      android:exported="false"
      android:taskAffinity=""
      android:clearTaskOnLaunch="true"
      android:excludeFromRecents="true"
      android:launchMode="2">
    </activity>
    <activity
      android:theme="@style/DayNightTheme.NoActionBar"
      android:label="Feature Split Debug"
      android:name="com.google.android.libraries.inputmethod.featuresplit.debugactivity.FeatureSplitDebugActivity"
      android:exported="false">
    </activity>
    <service
      android:name="com.google.android.libraries.inputmethod.featuresplit.metrics.FeatureSplitMultiprocessMetricsService"
      android:exported="false">
    </service>
    <activity
      android:theme="@0x01030010"
      android:name="com.google.android.libraries.inputmethod.featuresplit.ondemanddownload.ConfirmationActivity"
      android:exported="false">
    </activity>
    <provider
      android:name="com.google.android.libraries.inputmethod.fileprovider.CrashResistantFileProvider"
      android:exported="false"
      android:authorities="com.akshaykadam.pixelboard.fileprovider"
      android:grantUriPermissions="true">
      <meta-data
        android:name="android.support.FILE_PROVIDER_PATHS"
        android:resource="@xml/file_provider_paths">
      </meta-data>
    </provider>
    <service
      android:name="androidx.work.impl.foreground.SystemForegroundService"
      android:enabled="@bool/bool_0x7f050008"
      android:exported="false"
      android:directBootAware="false"
      android:foregroundServiceType="0x800">
    </service>
    <activity
      android:theme="@0x01030130"
      android:name="com.google.android.libraries.inputmethod.permissions.PermissionsActivity"
      android:exported="false"
      android:taskAffinity=""
      android:clearTaskOnLaunch="true"
      android:excludeFromRecents="true"
      android:launchMode="2">
    </activity>
    <receiver
      android:name="com.google.android.libraries.inputmethod.pixelbundle.PixelBundleBroadcastReceiver"
      android:permission="com.akshaykadam.pixelboard.pixelbundle.RECEIVER"
      android:exported="true">
    </receiver>
    <activity
      android:theme="@style/style_0x7f150b05"
      android:label="@string/string_0x7f140886"
      android:icon="@mipmap/mipmap_0x7f110004"
      android:name="com.google.android.libraries.inputmethod.pksimulator.settings.PkSimulatorToggleActivity"
      android:enabled="false"
      android:exported="false"
      android:clearTaskOnLaunch="true"
      android:excludeFromRecents="true"
      android:launchMode="2"
      android:windowSoftInputMode="0x1"
      android:showWhenLocked="true">
      <intent-filter>
        <action android:name="android.intent.action.MAIN">
        </action>
        <category android:name="android.intent.category.ACCESSIBILITY_SHORTCUT_TARGET">
        </category>
      </intent-filter>
      <meta-data
        android:name="android.accessibilityshortcut.target"
        android:resource="@xml/xml_0x7f170ec8">
      </meta-data>
    </activity>
    <activity
      android:theme="@style/DayNightTheme.NoActionBar"
      android:name="com.google.android.libraries.inputmethod.pksimulator.settings.PkSimulatorSettingActivity"
      android:enabled="false"
      android:exported="false">
      <intent-filter>
        <action android:name="com.google.android.libraries.inputmethod.pksimulator.intent.action.SETTINGS">
        </action>
        <category android:name="android.accessibilityservice.SERVICE_SETTINGS">
        </category>
      </intent-filter>
    </activity>
    <provider
      android:name="com.google.android.libraries.inputmethod.tracing.ColdStartupTraceContentProvider"
      android:exported="false"
      android:multiprocess="true"
      android:authorities="com.akshaykadam.pixelboard.tracing"
      android:initOrder="0x7fffffff"
      android:directBootAware="true">
    </provider>
    <service
      android:label="LocalComputationResultHandlingService"
      android:name="com.google.android.libraries.inputmethod.trainingcache.localcomputation.LocalComputationResultHandlingService"
      android:exported="false">
      <intent-filter>
        <action android:name="com.google.android.gms.learning.COMPUTATION_RESULT">
        </action>
        <data
          android:scheme="app"
          android:host="*"
          android:pathPattern="/NEBULAE_LC-.*">
        </data>
      </intent-filter>
    </service>
    <service
      android:label="FederatedResultHandlingService"
      android:name="com.google.android.libraries.inputmethod.trainingcache.trainer.dynamictrainer.FederatedResultHandlingService"
      android:exported="false">
      <intent-filter>
        <action android:name="com.google.android.gms.learning.COMPUTATION_RESULT">
        </action>
        <data
          android:scheme="app"
          android:host="*"
          android:pathPattern="/FEDERATED_.*">
        </data>
      </intent-filter>
    </service>
    <provider
      android:name="com.google.android.libraries.inputmethod.webdebugbridge.WebDebugBridgeContentProvider"
      android:exported="true"
      android:authorities="com.akshaykadam.pixelboard.wdb">
    </provider>
    <activity
      android:theme="@style/TransparentActivity"
      android:name="com.google.android.libraries.inputmethod.workprofile.EmptyActivity"
      android:exported="false">
    </activity>
    <activity
      android:theme="@style/TransparentActivity"
      android:name="com.google.android.libraries.inputmethod.workprofile.TrampolineActivity"
      android:exported="false">
    </activity>
    <receiver
      android:name="com.google.android.libraries.inputmethod.workprofile.CanInteractAcrossProfilesBroadcastReceiver"
      android:exported="false">
      <intent-filter>
        <action android:name="android.content.pm.action.CAN_INTERACT_ACROSS_PROFILES_CHANGED">
        </action>
      </intent-filter>
    </receiver>
    <service
      android:name="com.google.android.enterprise.connectedapps.CrossProfileConnector_Service"
      android:exported="false">
    </service>
    <provider
      android:name="com.google.mlkit.common.internal.MlKitInitProvider"
      android:exported="false"
      android:authorities="com.akshaykadam.pixelboard.mlkitinitprovider"
      android:initOrder="99">
    </provider>
    <service
      android:name="com.google.mlkit.common.internal.MlKitComponentDiscoveryService"
      android:exported="false"
      android:directBootAware="true">
      <meta-data
        android:name="com.google.firebase.components:com.google.mlkit.common.internal.CommonComponentRegistrar"
        android:value="com.google.firebase.components.ComponentRegistrar">
      </meta-data>
      <meta-data
        android:name="com.google.firebase.components:com.google.mlkit.vision.common.internal.VisionCommonRegistrar"
        android:value="com.google.firebase.components.ComponentRegistrar">
      </meta-data>
      <meta-data
        android:name="com.google.firebase.components:com.google.mlkit.vision.text.internal.TextRegistrar"
        android:value="com.google.firebase.components.ComponentRegistrar">
      </meta-data>
    </service>
    <receiver
      android:name="com.google.android.libraries.performance.primes.transmitter.LifeboatReceiver"
      android:exported="false"
      android:process=":primes_lifeboat">
    </receiver>
    <receiver
      android:name="com.google.android.libraries.phenotype.client.stable.AccountRemovedBroadcastReceiver"
      android:exported="true"
      android:process=""
      android:directBootAware="false">
      <intent-filter>
        <action android:name="android.accounts.action.ACCOUNT_REMOVED">
        </action>
      </intent-filter>
    </receiver>
    <receiver
      android:name="com.google.android.libraries.phenotype.client.stable.PhenotypeUpdateBackgroundBroadcastReceiver"
      android:permission="com.google.android.gms.permission.PHENOTYPE_UPDATE_BROADCAST"
      android:exported="true"
      android:process="">
      <intent-filter>
        <action android:name="com.google.android.gms.phenotype.UPDATE">
        </action>
      </intent-filter>
    </receiver>
    <activity
      android:theme="@style/style_0x7f150b0e"
      android:label="@string/preferences_license_title"
      android:name="com.google.android.libraries.social.licenses.LicenseMenuActivity"
      android:exported="true">
    </activity>
    <activity
      android:theme="@style/style_0x7f150b0e"
      android:label="@string/preferences_license_title"
      android:name="com.google.android.libraries.social.licenses.LicenseActivity"
      android:exported="false">
    </activity>
    <service
      android:name="android.net.http.MetaDataHolder"
      android:enabled="false"
      android:exported="false">
      <meta-data
        android:name="android.net.http.EnableTelemetry"
        android:value="true">
      </meta-data>
    </service>
    <service
      android:name="androidx.camera.core.impl.MetadataHolderService"
      android:enabled="false"
      android:exported="false">
      <meta-data
        android:name="androidx.camera.core.impl.MetadataHolderService.DEFAULT_CONFIG_PROVIDER"
        android:value="androidx.camera.camera2.Camera2Config$DefaultProvider">
      </meta-data>
    </service>
    <service
      android:name="androidx.room.MultiInstanceInvalidationService"
      android:exported="false"
      android:directBootAware="true">
    </service>
    <uses-library
      android:name="androidx.window.extensions"
      android:required="false">
    </uses-library>
    <uses-library
      android:name="androidx.window.sidecar"
      android:required="false">
    </uses-library>
    <service
      android:name="androidx.work.impl.background.systemjob.SystemJobService"
      android:permission="android.permission.BIND_JOB_SERVICE"
      android:enabled="@bool/bool_0x7f050009"
      android:exported="true"
      android:directBootAware="false">
    </service>
    <receiver
      android:name="androidx.work.impl.utils.ForceStopRunnable$BroadcastReceiver"
      android:enabled="true"
      android:exported="false"
      android:directBootAware="false">
    </receiver>
    <receiver
      android:name="androidx.work.impl.background.systemalarm.RescheduleReceiver"
      android:enabled="false"
      android:exported="false"
      android:directBootAware="false">
      <intent-filter>
        <action android:name="android.intent.action.BOOT_COMPLETED">
        </action>
      </intent-filter>
    </receiver>
    <receiver
      android:name="androidx.work.impl.diagnostics.DiagnosticsReceiver"
      android:permission="android.permission.DUMP"
      android:enabled="true"
      android:exported="true"
      android:directBootAware="false">
      <intent-filter>
        <action android:name="androidx.work.diagnostics.REQUEST_DIAGNOSTICS">
        </action>
      </intent-filter>
    </receiver>
    <service
      android:name="com.google.android.build.data.PropertiesServiceHolder"
      android:enabled="false"
      android:exported="false"
      android:process="">
      <intent-filter>
        <action android:name="com.google.android.build.data.Properties">
        </action>
      </intent-filter>
      <meta-data
        android:name="com.google.android.build.data.properties"
        android:resource="@raw/raw_0x7f130003">
      </meta-data>
    </service>
    <meta-data
      android:name="com.akshaykadam.pixelboard.feature.advanced_voice_typing"
      android:value="true">
    </meta-data>
    <meta-data
      android:name="com.akshaykadam.pixelboard.feature.ai_writing_tools"
      android:value="true">
    </meta-data>
    <activity
      android:theme="@style/style_0x7f150431"
      android:name="com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsActivity"
      android:exported="true">
    </activity>
    <provider
      android:name="com.akshaykadam.pixelboard.extension.settings.GboardPatchesSettingsProvider"
      android:exported="false"
      android:authorities="com.akshaykadam.pixelboard.gboard_patches"
      android:grantUriPermissions="true">
    </provider>
  </application>
</manifest>

```

## 3. ALL APP RESOURCES (resources.arsc — ZERO CAPS)
### Strings (5241)
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <string name="cronetproviderclassname">com.google.android.gms.net.PlayServicesCronetProvider</string>
    <string name="string_0x7f140001" formatted="false">Keep suggestion \"%s\"</string>
    <string name="string_0x7f140002">Suggestion was kept.</string>
    <string name="string_0x7f140003" formatted="false">Remove suggestion \"%s\"</string>
    <string name="string_0x7f140004">Suggestion was removed.</string>
    <string name="string_0x7f140005">.</string>
    <string name="string_0x7f140007">Navigate up</string>
    <string name="string_0x7f140008">More options</string>
    <string name="string_0x7f140009">Done</string>
    <string name="string_0x7f14000c">OFF</string>
    <string name="string_0x7f14000d">ON</string>
    <string name="string_0x7f14000e">A B C</string>
    <string name="string_0x7f14000f">Alt+</string>
    <string name="string_0x7f140010">Ctrl+</string>
    <string name="string_0x7f140011">delete</string>
    <string name="string_0x7f140012">enter</string>
    <string name="string_0x7f140013">Function+</string>
    <string name="string_0x7f140014">Meta+</string>
    <string name="string_0x7f140015">Shift+</string>
    <string name="string_0x7f140016">space</string>
    <string name="string_0x7f140017">Sym+</string>
    <string name="string_0x7f140018">Menu+</string>
    <string name="string_0x7f140019">Search…</string>
    <string name="string_0x7f14001a">Clear query</string>
    <string name="string_0x7f14001c">Search</string>
    <string name="string_0x7f14001d">Submit query</string>
    <string name="string_0x7f14001e">Voice search</string>
    <string name="string_0x7f140022">Collapse</string>
    <string name="string_0x7f140023">Customize feature menus</string>
    <string name="string_0x7f140024">Drag to reorganize, or place in your shortcut top bar</string>
    <string name="string_0x7f140025">Customize your menu and shortcuts</string>
    <string name="string_0x7f140026">Hold and drag to customize</string>
    <string name="string_0x7f140027">Access all keyboard features here</string>
    <string name="string_0x7f140028">See more features</string>
    <string name="string_0x7f140029">Now you can find all keyboard features in this menu</string>
    <string name="string_0x7f14002a">Move down</string>
    <string name="string_0x7f14002b" formatted="false">Move %1$s down</string>
    <string name="string_0x7f14002c">Move to top</string>
    <string name="string_0x7f14002d" formatted="false">Move %1$s to top</string>
    <string name="string_0x7f14002e">Move up</string>
    <string name="string_0x7f14002f" formatted="false">Move %1$s up</string>
    <string name="string_0x7f140030">Accessibility</string>
    <string name="string_0x7f140031">Button</string>
    <string name="string_0x7f140032">Drop down</string>
    <string name="string_0x7f140034">Tab</string>
    <string name="string_0x7f140035">Hide symbol keyboard</string>
    <string name="string_0x7f140036">Cleaned up</string>
    <string name="string_0x7f140037">Full transcript</string>
    <string name="string_0x7f140038">Move to bottom</string>
    <string name="string_0x7f140039">action key</string>
    <string name="string_0x7f14003a">action key enabled</string>
    <string name="string_0x7f14003b">smiley</string>
    <string name="string_0x7f14003c">emoticon</string>
    <string name="string_0x7f14003d">Dialog shown to add item.</string>
    <string name="string_0x7f14003e">Add a new item</string>
    <string name="string_0x7f140041">Enter text</string>
    <string name="string_0x7f140042">Please input some text before saving</string>
    <string name="string_0x7f140043" formatted="false">%1$s: %2$d variants available.</string>
    <string name="string_0x7f140044">Add to dictionary</string>
    <string name="string_0x7f140045">Address</string>
    <string name="string_0x7f140046">Adjust the display density dpi for rendering keyboard.</string>
    <string name="string_0x7f140047">Adjust density dpi</string>
    <string name="string_0x7f140048">Voice typing with advanced features is not available right now</string>
    <string name="string_0x7f140049">Couldn\'t connect. Processed offline</string>
    <string name="string_0x7f14004a">Network is slow. Still processing…</string>
    <string name="string_0x7f14004b">Close Rambler</string>
    <string name="string_0x7f14004c">Use your voice to make any edits</string>
    <string name="string_0x7f14004d">Dismiss suggestions</string>
    <string name="string_0x7f14004e">Make it sound friendly</string>
    <string name="string_0x7f14004f">Add some happy emoji</string>
    <string name="string_0x7f140050">\"Replace pizza with sushi\"</string>
    <string name="string_0x7f140051">Make this into a list</string>
    <string name="string_0x7f140052">Try saying</string>
    <string name="string_0x7f140053">Close</string>
    <string name="string_0x7f140054">Remove pauses, “ums,” and “ahs”</string>
    <string name="string_0x7f140055">Tidy up automatically</string>
    <string name="string_0x7f140056">Just say “make it sound friendly” or “add some happy emoji”</string>
    <string name="string_0x7f140057">Edit in your own words</string>
    <string name="string_0x7f140059">Mix and match languages</string>
    <string name="string_0x7f14005a">When you use this feature, your text, audio input, and personal dictionary will be temporarily processed by Google. Rambler can make mistakes, so double-check it.</string>
    <string name="string_0x7f14005b">No thanks</string>
    <string name="string_0x7f14005c">Get started</string>
    <string name="string_0x7f14005d">Just speak naturally</string>
    <string name="string_0x7f14005e">Close</string>
    <string name="string_0x7f14005f">Start using Rambler</string>
    <string name="string_0x7f140060">Turn natural speech into polished text</string>
    <string name="string_0x7f140061">Say it faster without typing</string>
    <string name="string_0x7f140062" formatted="false">You\'ve reached your limit for using Rambler for now. You can still use the offline version, or try again in %1$s.</string>
    <string name="string_0x7f140063">OK</string>
    <string name="string_0x7f140064">Usage limit reached</string>
    <string name="string_0x7f140065" formatted="false">%1$s and %2$s</string>
    <string name="string_0x7f140066">Retry with Rambler</string>
    <string name="string_0x7f140067">Retrying offline…</string>
    <string name="string_0x7f140068">Retrying…</string>
    <string name="string_0x7f140069">Rambler session interrupted. Try again</string>
    <string name="string_0x7f14006a">Got it</string>
    <string name="string_0x7f14006b">Still working…</string>
    <string name="string_0x7f14006c">Thank you. Your feedback helps make Rambler better for everyone</string>
    <string name="string_0x7f14006d">Proofread is temporarily unavailable. Try again later.</string>
    <string name="string_0x7f14006e">This tool is loading. Check back soon.</string>
    <string name="string_0x7f14006f">Model is being loaded. Please try again in a few minutes.</string>
    <string name="string_0x7f140070" formatted="false">Still downloading updates (%1$s). Try again in a while.</string>
    <string name="string_0x7f140071">To proofread, connect to Wi-Fi to update your device automatically.</string>
    <string name="string_0x7f140072">Still downloading updates. Try again in a while.</string>
    <string name="string_0x7f140073">Your request timed out. Go back and try again.</string>
    <string name="string_0x7f140074">All apps</string>
    <string name="string_0x7f140075">Alt enabled</string>
    <string name="string_0x7f140076">Alt</string>
    <string name="string_0x7f140079">androidx.startup</string>
    <string name="string_0x7f14007a">Emoji Kitchen stickers available</string>
    <string name="string_0x7f14007f">Turn off apostrophe auto-switch?</string>
    <string name="string_0x7f140080">Enable app markup</string>
    <string name="string_0x7f140081">com.google.android.material.appbar.AppBarLayout$ScrollingViewBehavior</string>
    <string name="string_0x7f140082">Art</string>
    <string name="string_0x7f140083">assets:theme_package_metadata_no_background.binarypb</string>
    <string name="string_0x7f140084">Voice typing stopped</string>
    <string name="string_0x7f140085">Not available in your current device language. Change your device language to match your Gboard language to use this. &lt;br&gt;&lt;a href=https://support.google.com/gboard/answer/11197787#device_language&gt;Learn more&lt;/a&gt;</string>
    <string name="string_0x7f140086">Microphone already in use</string>
    <string name="string_0x7f140088">Unable to receive audio, another app might be using your microphone.</string>
    <string name="string_0x7f14008a">Say</string>
    <string name="string_0x7f14008b">Add the list item</string>
    <string name="string_0x7f14008c">Add</string>
    <string name="string_0x7f14008d">Apply the editing command</string>
    <string name="string_0x7f14008e">Is the highlighted text a voice command? If so, tap or say “Apply”</string>
    <string name="string_0x7f14008f">Apply</string>
    <string name="string_0x7f140090">Clear all text</string>
    <string name="string_0x7f140091">To remove all text, say:</string>
    <string name="string_0x7f140092">Clear all</string>
    <string name="string_0x7f140093">Clear the body field</string>
    <string name="string_0x7f140094">Clear body</string>
    <string name="string_0x7f140095">Remove the last sentence</string>
    <string name="string_0x7f140096">Clear the to/cc/bcc field</string>
    <string name="string_0x7f140097">Clear to/cc/bcc</string>
    <string name="string_0x7f140098">Clear the subject field</string>
    <string name="string_0x7f140099">Clear subject</string>
    <string name="string_0x7f14009a">Clear</string>
    <string name="string_0x7f14009b">Say the email message</string>
    <string name="string_0x7f14009c">Discard the draft</string>
    <string name="string_0x7f14009d">Discard</string>
    <string name="string_0x7f14009e" formatted="false">%s emoji</string>
    <string name="string_0x7f14009f">Select the first one</string>
    <string name="string_0x7f1400a0">1st one</string>
    <string name="string_0x7f1400a1">&lt;linkable&gt;Manage settings&lt;/linkable&gt;</string>
    <string name="string_0x7f1400a2">Type and send</string>
    <string name="string_0x7f1400a3">Add emojis</string>
    <string name="string_0x7f1400a4">Forms</string>
    <string name="string_0x7f1400a6">Kissing emoji</string>
    <string name="string_0x7f1400a7">Remove all text</string>
    <string name="string_0x7f1400a8">Clear all</string>
    <string name="string_0x7f1400a9">Remove the last sentence</string>
    <string name="string_0x7f1400aa">Remove the last text you voice typed</string>
    <string name="string_0x7f1400ab">Clear</string>
    <string name="string_0x7f1400ac">Clear</string>
    <string name="string_0x7f1400ad">Tap to select it, then say or spell out the new word</string>
    <string name="string_0x7f1400ae">To replace or correct a word</string>
    <string name="string_0x7f1400b0">Crying emoji</string>
    <string name="string_0x7f1400b1">Delete the last word or a selected word</string>
    <string name="string_0x7f1400b2">Delete</string>
    <string name="string_0x7f1400b4">Happy face emoji</string>
    <string name="string_0x7f1400b6">Heart emoji</string>
    <string name="string_0x7f1400b8">Heart eyes emoji</string>
    <string name="string_0x7f1400ba">In love face emoji</string>
    <string name="string_0x7f1400bb">Double-tap the mic to continue voice typing until you tap it again, close the keyboard, or say “Stop”</string>
    <string name="string_0x7f1400bc">To keep the mic open</string>
    <string name="string_0x7f1400be">Lol emoji</string>
    <string name="string_0x7f1400bf">Move to the next text field</string>
    <string name="string_0x7f1400c0">Next</string>
    <string name="string_0x7f1400c1">Move to the previous text field</string>
    <string name="string_0x7f1400c2">Previous</string>
    <string name="string_0x7f1400c3">Send your voice-typed text</string>
    <string name="string_0x7f1400c4">Send</string>
    <string name="string_0x7f1400c6">Smiling with teeth emoji</string>
    <string name="string_0x7f1400c7">Stop voice typing and close the mic. You can also tap the mic to stop.</string>
    <string name="string_0x7f1400c8">Stop</string>
    <string name="string_0x7f1400ca">Thank you emoji</string>
    <string name="string_0x7f1400cc">Thumbs up emoji</string>
    <string name="string_0x7f1400cd">Undo the last “Clear” or “Delete” action</string>
    <string name="string_0x7f1400ce">Undo</string>
    <string name="string_0x7f1400cf">All voice commands</string>
    <string name="string_0x7f1400d0">Voice typing will automatically detect your language. You can turn it off in &lt;multilangsettingslink&gt;Settings&lt;/multilangsettingslink&gt;</string>
    <string name="string_0x7f1400d1">Add a new line</string>
    <string name="string_0x7f1400d2">New line</string>
    <string name="string_0x7f1400d3">Add a new paragraph</string>
    <string name="string_0x7f1400d4">New paragraph</string>
    <string name="string_0x7f1400d5">Next suggestion</string>
    <string name="string_0x7f1400d6">Next</string>
    <string name="string_0x7f1400d7">See voice commands&lt;br&gt;and access settings.</string>
    <string name="string_0x7f1400d8">Previous suggestion</string>
    <string name="string_0x7f1400d9">Previous</string>
    <string name="string_0x7f1400da">Fix mistakes in the text</string>
    <string name="string_0x7f1400db">More fix options</string>
    <string name="string_0x7f1400dc">More fixes</string>
    <string name="string_0x7f1400dd">Fix it</string>
    <string name="string_0x7f1400de">Done</string>
    <string name="string_0x7f1400df">Done</string>
    <string name="string_0x7f1400e0">Say clear the body</string>
    <string name="string_0x7f1400e1">Say clear the recipient/cc/bcc</string>
    <string name="string_0x7f1400e2">Say clear the subject</string>
    <string name="string_0x7f1400e3">Say the recipient</string>
    <string name="string_0x7f1400e4">Say the subject</string>
    <string name="string_0x7f1400e5">Search</string>
    <string name="string_0x7f1400e6">Search</string>
    <string name="string_0x7f1400e7">Select the second one</string>
    <string name="string_0x7f1400e8">2nd one</string>
    <string name="string_0x7f1400e9">Send Message</string>
    <string name="string_0x7f1400ea">Send</string>
    <string name="string_0x7f1400eb">Go to message field</string>
    <string name="string_0x7f1400ec">Add message</string>
    <string name="string_0x7f1400ed">Go to subject field</string>
    <string name="string_0x7f1400ee">Add subject</string>
    <string name="string_0x7f1400ef">voice command info for capitalizing words</string>
    <string name="string_0x7f1400f0">&lt;genaicommand&gt;Capitalize  … &lt;/genaicommand&gt;</string>
    <string name="string_0x7f1400f1">voice command info for changing words</string>
    <string name="string_0x7f1400f2">&lt;genaicommand&gt;Change  …  to  … &lt;/genaicommand&gt;</string>
    <string name="string_0x7f1400f3">voice command info for inserting words after other words</string>
    <string name="string_0x7f1400f4">&lt;genaicommand&gt;Insert  …  after  … &lt;/genaicommand&gt;</string>
    <string name="string_0x7f1400f5">voice command info for inserting words before other words</string>
    <string name="string_0x7f1400f6">&lt;genaicommand&gt;Insert  …  before  … &lt;/genaicommand&gt;</string>
    <string name="string_0x7f1400f7">voice command info for lowercasing words</string>
    <string name="string_0x7f1400f8">&lt;genaicommand&gt;Lowercase  … &lt;/genaicommand&gt;</string>
    <string name="string_0x7f1400f9">Next time say</string>
    <string name="string_0x7f1400fa">voice command info for removing words</string>
    <string name="string_0x7f1400fb">&lt;genaicommand&gt;Remove  …  &lt;/genaicommand&gt;</string>
    <string name="string_0x7f1400fc">Say the list item</string>
    <string name="string_0x7f1400fd">Say the note</string>
    <string name="string_0x7f1400fe">Say the title</string>
    <string name="string_0x7f1400ff">Double-tap to keep mic open&lt;br&gt;until you close the keyboard</string>
    <string name="string_0x7f140100">Stop dictation</string>
    <string name="string_0x7f140101">Stop</string>
    <string name="string_0x7f140102">Undo</string>
    <string name="string_0x7f140103">Undo</string>
    <string name="string_0x7f140104">Use this suggestion</string>
    <string name="string_0x7f140105">Use this</string>
    <string name="string_0x7f140106">Command not available in this app</string>
    <string name="string_0x7f140107">Say the word you’d like to&lt;br&gt;replace the selection with</string>
    <string name="string_0x7f140109">Try saying</string>
    <string name="string_0x7f14010a">Voice command to rephrase the text</string>
    <string name="string_0x7f14010b">Rephrase it</string>
    <string name="string_0x7f14010c">Rewriting…</string>
    <string name="string_0x7f14010d">This works if you’ve previously set up and used at least 2 languages that support advanced voice typing features</string>
    <string name="string_0x7f14010e">To use advanced features, update your Android System Intelligence app on Google Play. &lt;a href=https://play.google.com/store/apps/details?id=com.google.android.as&gt;Update&lt;/a&gt; &lt;br&gt;&lt;br&gt;&lt;a href=https://support.google.com/gboard/answer/11197787#update_app&gt;Learn more&lt;/a&gt;</string>
    <string name="string_0x7f14010f">To use advanced features, update your Android System. &lt;androidsettings-system_update_settings&gt;Update&lt;/androidsettings-system_update_settings&gt; &lt;br&gt;&lt;br&gt;&lt;a href=https://support.google.com/gboard/answer/11197787#update_app&gt;Learn more&lt;/a&gt;</string>
    <string name="string_0x7f140110">To use this, the Google app must be enabled.</string>
    <string name="string_0x7f140111">Voice typing needs an update to use advanced features. Connect to Wi-Fi to download automatically. &lt;br&gt;&lt;a href=https://support.google.com/gboard/answer/11197787#update_to_use&gt;Learn more&lt;/a&gt;</string>
    <string name="string_0x7f140112">To use advanced features, your primary Gboard and device languages must be the same. &lt;br&gt;&lt;a href=https://support.google.com/gboard/answer/11197787#device_language&gt;Learn more&lt;/a&gt;</string>
    <string name="string_0x7f140113">Advanced features have been turned off by your Google Workspace admin. &lt;br&gt;&lt;a href=https://support.google.com/gboard/answer/11197787&gt;Learn more&lt;/a&gt;</string>
    <string name="string_0x7f140114">Advanced features aren’t available in your current Gboard language. &lt;br&gt;&lt;a href=https://support.google.com/gboard/answer/11197787#language_availability&gt;Learn more about supported languages&lt;/a&gt;</string>
    <string name="string_0x7f140115">Advanced features aren’t available with Voice Access turned on.</string>
    <string name="string_0x7f140116">Advanced features are currently unavailable for apps in a work profile. Switch to your personal apps to use. &lt;br&gt;&lt;a href=https://support.google.com/gboard/answer/11197787#not_available_work_profile&gt;Learn more&lt;/a&gt;</string>
    <string name="string_0x7f140117">Advanced voice typing features will be available once the language download is complete</string>
    <string name="string_0x7f140119">Auto-correct words only</string>
    <string name="string_0x7f14011b">Auto-correct words and sentences</string>
    <string name="string_0x7f14011c">Auto-correction levels</string>
    <string name="string_0x7f14011d" formatted="false">Translate your replies to %s?</string>
    <string name="string_0x7f14011e">Autocompleted query</string>
    <string name="string_0x7f14011f">Use Autofill with Google</string>
    <string name="string_0x7f140120">Turn on</string>
    <string name="string_0x7f140121">Back to previous state</string>
    <string name="string_0x7f140122">Back</string>
    <string name="string_0x7f140123">Back</string>
    <string name="string_0x7f140124">unknown error</string>
    <string name="string_0x7f140125">Take a photo of words to scan</string>
    <string name="string_0x7f140126">com.google.android.material.bottomsheet.BottomSheetBehavior</string>
    <string name="string_0x7f140127">Collapse</string>
    <string name="string_0x7f140128">Collapse the bottom sheet</string>
    <string name="string_0x7f140129">Expand</string>
    <string name="string_0x7f14012a">Expand the bottom sheet</string>
    <string name="string_0x7f14012b">Expand halfway</string>
    <string name="string_0x7f14012c">Half expand the bottom sheet</string>
    <string name="string_0x7f14012d">Drag handle</string>
    <string name="string_0x7f14012e">Collapsed</string>
    <string name="string_0x7f14012f">Expanded</string>
    <string name="string_0x7f140130">Half expanded</string>
    <string name="string_0x7f140131">Decrease brightness</string>
    <string name="string_0x7f140132">Increase brightness</string>
    <string name="string_0x7f140135">Pre-existing text</string>
    <string name="string_0x7f140136">Please describe the bug in detail (Used as bug’s description).</string>
    <string name="string_0x7f140137">Please describe the bug in one sentence (Used as bug’s title).</string>
    <string name="string_0x7f140138">Please enter the existing bug’s ID you want to update. (eg. 109743611)</string>
    <string name="string_0x7f14013a">Help us fix typing issues by attaching the following text segments in your feedback. You can add more details on the next screen. \n\nYour feedback will be sent to Google and may be reviewed by human reviewers to improve this feature and Google\'s machine learning technologies. Do not send feedback if the text contains personal information that can be used to identify you or others.</string>
    <string name="string_0x7f14013c">Include typing data in your feedback?</string>
    <string name="string_0x7f14013e">Show more</string>
    <string name="string_0x7f14013f">Voice data</string>
    <string name="string_0x7f140140">Default</string>
    <string name="string_0x7f140141">Yes, I\'m in</string>
    <string name="string_0x7f140142">Not now</string>
    <string name="string_0x7f14014a">Grant permission</string>
    <string name="string_0x7f14014b">Gboard needs access to the camera in order to enable scan text.</string>
    <string name="string_0x7f14014c">Camera permission required</string>
    <string name="string_0x7f14014d">Camera permissions not granted by the user</string>
    <string name="string_0x7f14014e">Can’t proofread text in this field</string>
    <string name="string_0x7f140150">Version 3</string>
    <string name="string_0x7f140151">Version 5</string>
    <string name="string_0x7f140152">Can’t connect to servers. Your device’s offline.</string>
    <string name="string_0x7f140153">Caps lock disabled</string>
    <string name="string_0x7f140154">Caps Lock enabled</string>
    <string name="string_0x7f140155">Caps lock enabled</string>
    <string name="string_0x7f140156">Caps Lock</string>
    <string name="string_0x7f140157">Take picture</string>
    <string name="string_0x7f140158">Care of</string>
    <string name="string_0x7f140159">FREQUENTLY USED</string>
    <string name="string_0x7f14015a">capitalize</string>
    <string name="string_0x7f14015b">Henkan</string>
    <string name="string_0x7f14015c">voiced sound mark</string>
    <string name="string_0x7f14015d">left</string>
    <string name="string_0x7f14015e">Muhenkan</string>
    <string name="string_0x7f14015f">redo</string>
    <string name="string_0x7f140160">right</string>
    <string name="string_0x7f140161">comma</string>
    <string name="string_0x7f140162">period</string>
    <string name="string_0x7f140163">prolonged sound mark</string>
    <string name="string_0x7f140164">undo</string>
    <string name="string_0x7f140165">undo is disabled</string>
    <string name="string_0x7f140166">Zenkaku Hankaku</string>
    <string name="string_0x7f140167">Alphabet keyboard</string>
    <string name="string_0x7f140168">Kana keyboard</string>
    <string name="string_0x7f140169" formatted="false">Characters entered %1$d of %2$d</string>
    <string name="string_0x7f14016a" formatted="false">Character limit exceeded %1$d of %2$d</string>
    <string name="string_0x7f14016b" formatted="false">%1$d/%2$d</string>
    <string name="string_0x7f14016c">Check mark</string>
    <string name="string_0x7f14016d">Go to page 2 of 3</string>
    <string name="string_0x7f14016e">Go to page 3 of 3</string>
    <string name="string_0x7f14016f">Go to page 1 of 3</string>
    <string name="string_0x7f140170">Go to page 2 of 3</string>
    <string name="string_0x7f140171">Choose your typing layout</string>
    <string name="string_0x7f140172">This will delete all the words Rambler has learned from your past corrections</string>
    <string name="string_0x7f140173">Clear All</string>
    <string name="string_0x7f140174">Clear all corrected words?</string>
    <string name="string_0x7f140175">Clear all</string>
    <string name="string_0x7f140176">Clear all overrides</string>
    <string name="string_0x7f140177">Clear override</string>
    <string name="string_0x7f140178">Clear query</string>
    <string name="string_0x7f140179">Clear text</string>
    <string name="string_0x7f14017a">This text field does not support clipboard</string>
    <string name="string_0x7f14017b">Add one item</string>
    <string name="string_0x7f14017c">Disabled because there is no enough room for the dialog.</string>
    <string name="string_0x7f14017d">Disabled because items are selected.</string>
    <string name="string_0x7f14017e">Delete selected items</string>
    <string name="string_0x7f14017f">Pin selected items</string>
    <string name="string_0x7f140180">Unpin selected items</string>
    <string name="string_0x7f140181">Your clipboard is empty</string>
    <string name="string_0x7f140182">Once you copy a piece of text, it will show up here.</string>
    <string name="string_0x7f140183">Close edit menu</string>
    <string name="string_0x7f140184">Back to clipboard</string>
    <string name="string_0x7f140185">Open edit menu</string>
    <string name="string_0x7f140186">Edit clipboard</string>
    <string name="string_0x7f140187">This is extracted from an item that you copied.</string>
    <string name="string_0x7f140188">Clipboard</string>
    <string name="string_0x7f140189">Select Items</string>
    <string name="string_0x7f14018a">Image</string>
    <string name="string_0x7f14018b">images</string>
    <string name="string_0x7f14018c">Disabled because opt-in is disabled</string>
    <string name="string_0x7f14018d">A notification to let users know that current application does not support pasting images.</string>
    <string name="string_0x7f14018e">Turn on Clipboard</string>
    <string name="string_0x7f14018f">Gboard\'s clipboard lets you copy text and images, keeping them for 1 hour, to quickly paste many things at once.</string>
    <string name="string_0x7f140190">Copy more for faster pasting</string>
    <string name="string_0x7f140191">Turn on clipboard</string>
    <string name="string_0x7f140192">Turn off clipboard</string>
    <string name="string_0x7f140193">Pinned</string>
    <string name="string_0x7f140194">Screenshot</string>
    <string name="string_0x7f140196">Clipboard screenshot feature requires full access to your images. Update the permission in System settings &gt; Apps &gt; Gboard &gt; Permissions</string>
    <string name="string_0x7f140197">Screenshot icon</string>
    <string name="string_0x7f140198">Add screenshots to your Gboard clipboard for easier pasting. You can change it anytime in &lt;linkable&gt;Settings.&lt;/linkable&gt;</string>
    <string name="string_0x7f140199">Faster screenshot pasting</string>
    <string name="string_0x7f14019a">The checkbox for selecting clip item</string>
    <string name="string_0x7f14019b">No items copied within the last hour</string>
    <string name="string_0x7f14019c">Clipboard is empty</string>
    <string name="string_0x7f14019d">Turn on</string>
    <string name="string_0x7f14019e">Clipboard allows you to access your recent copy and paste history</string>
    <string name="string_0x7f14019f">Turn on Clipboard?</string>
    <string name="string_0x7f1401a0">Tips</string>
    <string name="string_0x7f1401a1">Use the edit icon to pin, add or delete clips.</string>
    <string name="string_0x7f1401a2">Tap on a clip to paste it in the text box.</string>
    <string name="string_0x7f1401a3">Touch and hold a clip to pin it. Unpinned clips will be deleted after 1 hour.</string>
    <string name="string_0x7f1401a4">Welcome to Gboard clipboard, any text you copy will be saved here.</string>
    <string name="string_0x7f1401a5">Recent</string>
    <string name="string_0x7f1401a6">Close features menu</string>
    <string name="string_0x7f1401a7" formatted="false">%s closed</string>
    <string name="string_0x7f1401a8">Back to keyboard</string>
    <string name="string_0x7f1401aa">Close voice command list</string>
    <string name="string_0x7f1401ab">More features closed</string>
    <string name="string_0x7f1401ac">More keyboard options closed</string>
    <string name="string_0x7f1401ad">Alternatives are dismissed</string>
    <string name="string_0x7f1401af">Standard keyboard</string>
    <string name="string_0x7f1401b0">More stylus options closed</string>
    <string name="string_0x7f1401b1">Close Text Editing</string>
    <string name="string_0x7f1401b2">Close undo access point promotion</string>
    <string name="string_0x7f1401b3">More voice options closed</string>
    <string name="string_0x7f1401b4">Open more keyboard options</string>
    <string name="string_0x7f1401b5">Open more stylus options</string>
    <string name="string_0x7f1401b6">Open more voice options</string>
    <string name="string_0x7f1401b7">Colon</string>
    <string name="string_0x7f1401b8">, </string>
    <string name="string_0x7f1401b9">Enable</string>
    <string name="string_0x7f1401ba" formatted="false">Google Play services must be enabled for %1$s.</string>
    <string name="string_0x7f1401bb">Enable Google Play services</string>
    <string name="string_0x7f1401bc">Install</string>
    <string name="string_0x7f1401bd" formatted="false">Install Google Play services to continue using %1$s.</string>
    <string name="string_0x7f1401be">Install Google Play services</string>
    <string name="string_0x7f1401bf">Google Play services availability</string>
    <string name="string_0x7f1401c0">Google Play services error</string>
    <string name="string_0x7f1401c1" formatted="false">%1$s couldn\'t connect to Google Play services. Please sign-in to your Google account.</string>
    <string name="string_0x7f1401c2">Sign-in required</string>
    <string name="string_0x7f1401c3" formatted="false">%1$s couldn\'t connect to Google Play services. Please try again.</string>
    <string name="string_0x7f1401c4">Please try again</string>
    <string name="string_0x7f1401c5" formatted="false">%1$s is having trouble with Google Play services. Please try again.</string>
    <string name="string_0x7f1401c6" formatted="false">%1$s can\'t run because your device doesn\'t support Google Play services. Please use a supported device.</string>
    <string name="string_0x7f1401c7">Device not compatible</string>
    <string name="string_0x7f1401c8">Update</string>
    <string name="string_0x7f1401c9" formatted="false">Update Google Play services to use %1$s.</string>
    <string name="string_0x7f1401ca">Update Google Play services</string>
    <string name="string_0x7f1401cb">Google Play services updating</string>
    <string name="string_0x7f1401cc" formatted="false">%1$s will be available once the Google Play services update is complete.</string>
    <string name="string_0x7f1401cd" formatted="false">Update Google Play services to use %1$s.</string>
    <string name="string_0x7f1401ce">Open on phone</string>
    <string name="string_0x7f1401d1">Define the order of displayed access point icons, separated by semicolon</string>
    <string name="string_0x7f1401d2">Access point icon order</string>
    <string name="string_0x7f1401d3">An integer value in pixels used to set the horizontal offset of the composing view (the view that displays the composing text, e.g. pinyin in Chinese pinyin keyboard) to avoid being covered by the camera.</string>
    <string name="string_0x7f1401d4">Composing view horizontal offset</string>
    <string name="string_0x7f1401d5">Define the access point icons count that shown on the suggestion strip.</string>
    <string name="string_0x7f1401d6">Icons count on suggestions strip</string>
    <string name="string_0x7f1401d7">The file name of default dark theme in system themes directory</string>
    <string name="string_0x7f1401d8">Default dark theme file name</string>
    <string name="string_0x7f1401d9">A string value that explicitly sets the default keyboard height from a list of supported values. The keyboard height ratio will be ignored if this value is set.</string>
    <string name="string_0x7f1401da">The default keyboard height</string>
    <string name="string_0x7f1401db">Sets default keyboard mode for foldable inner screen or tablet screen. For tablet devices, please set both configs using the same value</string>
    <string name="string_0x7f1401dc">Default keyboard mode on foldable unfolded screen</string>
    <string name="string_0x7f1401dd">Default keyboard mode on phone or tablet screen</string>
    <string name="string_0x7f1401de">Sets default keyboard mode for phone or tablet screen. For foldable devices, use the config below for inner screen. For tablet devices, please set both configs using the same value</string>
    <string name="string_0x7f1401df">Format: languageTag1=layout11|layout12,languageTag2=layout21|layout22.</string>
    <string name="string_0x7f1401e0">Default layouts for languages</string>
    <string name="string_0x7f1401e1">The file name of default theme in system themes directory</string>
    <string name="string_0x7f1401e2">Default theme file name</string>
    <string name="string_0x7f1401e3">-1</string>
    <string name="string_0x7f1401e4">Default themes directory</string>
    <string name="string_0x7f1401e5">Semicolon-separated list of language / layout pairs to disable (e.g. zh-CN:9key;en-US). If variant is not specified, the entire language is disabled.</string>
    <string name="string_0x7f1401e6">Disable languages / layouts</string>
    <string name="string_0x7f1401e7">Whether to enable the theme for extra small screen. This theme won’t change the keyboard height.</string>
    <string name="string_0x7f1401e8">Enable extra small screen theme (without height change)</string>
    <string name="string_0x7f1401e9">floating</string>
    <string name="string_0x7f1401ea">Whether to force entering full screen mode in all apps.</string>
    <string name="string_0x7f1401eb">Force full screen mode</string>
    <string name="string_0x7f1401ec">Enable voice toolbar and start voice typing automatically when keyboard is shown</string>
    <string name="string_0x7f1401ed">When the key tap touch duration is short, it is difficult to notice the tap and release effects. Key release haptic feedback will not be performed if touch duration is smaller than this given value (in milliseconds).</string>
    <string name="string_0x7f1401ee">Key release haptic feedback cutoff</string>
    <string name="string_0x7f1401ef">Whether to ignore the display cutout area and extend the IME window to fullscreen. If it is true then the keyboard UI might be cut off by the coutout area if keyboard paddings are not set properly. Please set Enable display cutout customization to true first.</string>
    <string name="string_0x7f1401f0">Ignore display cutout area</string>
    <string name="string_0x7f1401f1">Japanese layout setup flow enables users to choose their preferred Japanese typing layout during the first time the user opens a Japanese keyboard. If disabled, it defaults to a 12-key layout</string>
    <string name="string_0x7f1401f2">Japanese layout setup flow</string>
    <string name="string_0x7f1401f3">Whether to show key borders</string>
    <string name="string_0x7f1401f4">[Foldable device unfolded screen] Keyboard bottom padding in landscape</string>
    <string name="string_0x7f1401f5">[Foldable device unfolded screen] Keyboard bottom padding in portrait</string>
    <string name="string_0x7f1401f6">Keyboard bottom padding in landscape</string>
    <string name="string_0x7f1401f7">Keyboard bottom padding in portrait</string>
    <string name="string_0x7f1401f8">A float value to be multiplied when computing keyboard height in landscape mode. The value should between 0.5 and 2.0, inclusive</string>
    <string name="string_0x7f1401f9">[Foldable device unfolded screen] Keyboard height ratio in landscape mode</string>
    <string name="string_0x7f1401fa">A float value to be multiplied when computing keyboard height in portrait mode. The value should between 0.5 and 2.0, inclusive</string>
    <string name="string_0x7f1401fb">[Foldable device unfolded screen] Keyboard height ratio in portrait mode</string>
    <string name="string_0x7f1401fc">A float value to be multiplied when computing keyboard height in landscape mode. The value should between 0.5 and 2.0, inclusive. If the default keyboard height is set, this value will be ignored.</string>
    <string name="string_0x7f1401fd">Keyboard height ratio in landscape mode</string>
    <string name="string_0x7f1401fe">A float value to be multiplied when computing keyboard height in normal keyboard landscape mode. The value should between 0.5 and 2.0, inclusive</string>
    <string name="string_0x7f1401ff">Keyboard height ratio in normal keyboard landscape mode only</string>
    <string name="string_0x7f140200">A float value to be multiplied when computing keyboard height in normal keyboard portrait mode. The value should between 0.5 and 2.0, inclusive</string>
    <string name="string_0x7f140201">Keyboard height ratio in normal keyboard portrait mode only</string>
    <string name="string_0x7f140202">A float value to be multiplied when computing keyboard height in portrait mode. The value should between 0.5 and 2.0, inclusive. If the default keyboard height is set, this value will be ignored.</string>
    <string name="string_0x7f140203">Keyboard height ratio in portrait mode</string>
    <string name="string_0x7f140204">[Foldable device unfolded screen] Keyboard left padding in landscape</string>
    <string name="string_0x7f140205">[Foldable device unfolded screen] Keyboard left padding in portrait</string>
    <string name="string_0x7f140206">Keyboard left padding in landscape</string>
    <string name="string_0x7f140207">Keyboard left padding in portrait</string>
    <string name="string_0x7f140208">An integer value used to set the maximum height of the keyboard, in pixels, including the keyboard body, keyboard header and system navigation bar.</string>
    <string name="string_0x7f140209">Keyboard max height incl nav</string>
    <string name="string_0x7f14020a">Floating</string>
    <string name="string_0x7f14020b">Left-handed mode</string>
    <string name="string_0x7f14020c">Fullwidth</string>
    <string name="string_0x7f14020d">Right-handed mode</string>
    <string name="string_0x7f14020e">Split</string>
    <string name="string_0x7f14020f">The keyboard mode will be enforced to normal mode if the default value is set to 1 and the preference visibility is set to invisible, otherwise the keyboard mode is not enforced. Note that this only works on phone devices.</string>
    <string name="string_0x7f140210">Keyboard mode</string>
    <string name="string_0x7f140211">[Foldable device unfolded screen] Keyboard right padding in landscape</string>
    <string name="string_0x7f140212">[Foldable device unfolded screen] Keyboard right padding in portrait</string>
    <string name="string_0x7f140213">Keyboard right padding in landscape</string>
    <string name="string_0x7f140214">Keyboard right padding in portrait</string>
    <string name="string_0x7f140215">lefthanded</string>
    <string name="string_0x7f140216">By default, the suggestions strip shows a maximum of 5 (or 6 on landscape mode) access point icons. Valid value should between 3 and 8, inclusive</string>
    <string name="string_0x7f140217">Maximum icons on suggestions strip</string>
    <string name="string_0x7f140218">normal</string>
    <string name="string_0x7f140219">Scan Text</string>
    <string name="string_0x7f14021a">righthanded</string>
    <string name="string_0x7f14021b">Whether to show the Settings icon in the feature menu.</string>
    <string name="string_0x7f14021c">Settings icon</string>
    <string name="string_0x7f14021d">Show “Seamless voice typing” access point</string>
    <string name="string_0x7f14021e">Visibility of “Seamless voice typing” setting in Gboard voice settings. If “Seamless voice typing” is enabled, voice typing will start automatically when keyboard is shown</string>
    <string name="string_0x7f14021f">Show “Seamless voice typing” setting</string>
    <string name="string_0x7f140220">split</string>
    <string name="string_0x7f140221">Whether to show the Theme icon in the feature menu.</string>
    <string name="string_0x7f140222">Theme icon</string>
    <string name="string_0x7f140223">Use system font instead of Gboard default one.</string>
    <string name="string_0x7f140224">Finish customizing feature menus</string>
    <string name="string_0x7f140225">Enter code</string>
    <string name="string_0x7f140226">Can’t connect to server</string>
    <string name="string_0x7f140227">Consumer goods</string>
    <string name="string_0x7f140228" formatted="false">%1$s: %2$s</string>
    <string name="string_0x7f140229" formatted="false">City (%1$s)</string>
    <string name="string_0x7f14022a" formatted="false">Company (%1$s)</string>
    <string name="string_0x7f14022b" formatted="false">Country (%1$s)</string>
    <string name="string_0x7f14022c">Custom Field</string>
    <string name="string_0x7f14022d" formatted="false">Department (%1$s)</string>
    <string name="string_0x7f14022e" formatted="false">Email (%1$s)</string>
    <string name="string_0x7f14022f" formatted="false">Event (%1$s)</string>
    <string name="string_0x7f140230">Family Name</string>
    <string name="string_0x7f140231" formatted="false">Formatted Address (%1$s)</string>
    <string name="string_0x7f140232">Given Name</string>
    <string name="string_0x7f140233" formatted="false">Job Description (%1$s)</string>
    <string name="string_0x7f140234">Middle Name</string>
    <string name="string_0x7f140235">Name</string>
    <string name="string_0x7f140236" formatted="false">Neighborhood (%1$s)</string>
    <string name="string_0x7f140237" formatted="false">Nickname (%1$s)</string>
    <string name="string_0x7f140238">Note</string>
    <string name="string_0x7f140239" formatted="false">Office Location (%1$s)</string>
    <string name="string_0x7f14023a" formatted="false">Phone (%1$s)</string>
    <string name="string_0x7f14023b">Phonetic Family Name</string>
    <string name="string_0x7f14023c">Phonetic Given Name</string>
    <string name="string_0x7f14023d">Phonetic Middle Name</string>
    <string name="string_0x7f14023e" formatted="false">Phonetic Name (%1$s)</string>
    <string name="string_0x7f14023f" formatted="false">Phonetic Name Style (%1$s)</string>
    <string name="string_0x7f140240" formatted="false">PO Box (%1$s)</string>
    <string name="string_0x7f140241" formatted="false">Post Code (%1$s)</string>
    <string name="string_0x7f140242">Prefix</string>
    <string name="string_0x7f140243" formatted="false">Region (%1$s)</string>
    <string name="string_0x7f140244" formatted="false">Street (%1$s)</string>
    <string name="string_0x7f140245">Suffix</string>
    <string name="string_0x7f140246" formatted="false">Symbol (%1$s)</string>
    <string name="string_0x7f140247" formatted="false">Title (%1$s)</string>
    <string name="string_0x7f140248" formatted="false">Website (%1$s)</string>
    <string name="string_0x7f140249">Later</string>
    <string name="string_0x7f14024a">Allowing access to contacts along with your microphone will make dictations more precise.</string>
    <string name="string_0x7f14024b">Improve voice typing with more accurate name spelling?</string>
    <string name="string_0x7f14024c">Access contacts to improve spelling?</string>
    <string name="string_0x7f14024d">Contacts</string>
    <string name="string_0x7f14024e">Insert all above</string>
    <string name="string_0x7f14024f">Allow</string>
    <string name="string_0x7f140250">Suggest relevant contact info such as names, phone numbers, and addresses</string>
    <string name="string_0x7f140251">Allow Quick Insert to access your contacts?</string>
    <string name="string_0x7f140252">We’re still learning and can’t show suggestions for this. Try another request.</string>
    <string name="string_0x7f140253">feedback</string>
    <string name="string_0x7f140254">No results found.</string>
    <string name="string_0x7f140255" formatted="false">%d results found.</string>
    <string name="string_0x7f140256">Suggested query</string>
    <string name="string_0x7f140257">Control enabled</string>
    <string name="string_0x7f140258">Control</string>
    <string name="string_0x7f14025c">Copy</string>
    <string name="string_0x7f14025d" formatted="false">This app does not support %s here</string>
    <string name="string_0x7f14025e">crash_recovery_enable_clean_flag</string>
    <string name="string_0x7f14025f">Create a new bug report</string>
    <string name="string_0x7f140260" formatted="false">https://crowdsource.google.com/csf/?utm_source=gboard&amp;utm_medium=1p_referral&amp;utm_campaign=asr1k v_%1$s&amp;utm_content=voice_typing_unavailable_dialog&amp;utm_term=%2$s&amp;pl=%3$s&amp;hl=%4$s#/contribute/audio_donation</string>
    <string name="string_0x7f140261" formatted="false">Record and donate simple phrases in %s using Google Crowdsource to help make Google products even better for your language, region and culture.</string>
    <string name="string_0x7f140262">Learn About Google Crowdsource</string>
    <string name="string_0x7f140263">No thanks</string>
    <string name="string_0x7f140264">Donate via Crowdsource</string>
    <string name="string_0x7f140265" formatted="false">Donate audio to help Google get better at %s</string>
    <string name="string_0x7f140266" formatted="false">Voice Typing is currently not available in %s</string>
    <string name="string_0x7f140267">Failed to open the link by the default browser</string>
    <string name="string_0x7f140268">Created sticker</string>
    <string name="string_0x7f140269">Select for deletion</string>
    <string name="string_0x7f14026a">Try creating images in Gemini</string>
    <string name="string_0x7f14026b">Photo sticker</string>
    <string name="string_0x7f14026c">Sticker can be deleted in Pixel Studio</string>
    <string name="string_0x7f14026d">Clear sticker deletion selections</string>
    <string name="string_0x7f14026e">Delete selected stickers</string>
    <string name="string_0x7f14026f">Custom stickers</string>
    <string name="string_0x7f140270">Date</string>
    <string name="string_0x7f140271">Date time keyboard</string>
    <string name="string_0x7f140272">Date/time</string>
    <string name="string_0x7f140273">D E F</string>
    <string name="string_0x7f140275">set default keyboard height to 33 mm</string>
    <string name="string_0x7f140276">keyboard_height_33_mm</string>
    <string name="string_0x7f140277">set default keyboard height to 35 mm</string>
    <string name="string_0x7f140278">keyboard_height_35_mm</string>
    <string name="string_0x7f140279">set default keyboard height to 37 mm</string>
    <string name="string_0x7f14027a">keyboard_height_37_mm</string>
    <string name="string_0x7f14027b">set default keyboard height to 39 mm</string>
    <string name="string_0x7f14027c">keyboard_height_39_mm</string>
    <string name="string_0x7f14027d">set default keyboard height to 47 mm</string>
    <string name="string_0x7f14027e">keyboard_height_47_mm</string>
    <string name="string_0x7f14027f">set default keyboard height to 48 mm</string>
    <string name="string_0x7f140280">keyboard_height_48_mm</string>
    <string name="string_0x7f140281">set default keyboard height to 49 mm</string>
    <string name="string_0x7f140282">keyboard_height_49_mm</string>
    <string name="string_0x7f140283">set default keyboard height to 52 mm</string>
    <string name="string_0x7f140284">keyboard_height_52_mm</string>
    <string name="string_0x7f140286">Default query</string>
    <string name="default_web_client_id">917133497490-p6duk8r3bfvipihm31k4m9tdfd220qqh.apps.googleusercontent.com</string>
    <string name="string_0x7f140288">Delete this search from your history?</string>
    <string name="string_0x7f140289">Switch to fullscreen handwriting</string>
    <string name="string_0x7f14028a">Switch to half screen handwriting</string>
    <string name="string_0x7f14028b">Foldable</string>
    <string name="string_0x7f14028c">foldable</string>
    <string name="string_0x7f14028d">Phone</string>
    <string name="string_0x7f14028e">phone</string>
    <string name="string_0x7f14028f">Large tablet</string>
    <string name="string_0x7f140290">tablet_large</string>
    <string name="string_0x7f140291">Small tablet</string>
    <string name="string_0x7f140292">tablet_small</string>
    <string name="string_0x7f140293">Unknown</string>
    <string name="string_0x7f140294">unknown</string>
    <string name="string_0x7f140295">Autofill suggestions are now above your keyboard</string>
    <string name="string_0x7f140298">The key code to be fired when the user presses the dedicated dictation physical key on a physical keyboard.</string>
    <string name="string_0x7f140299">Key code of dictation key</string>
    <string name="string_0x7f14029a">Go to a text field to use dictation</string>
    <string name="string_0x7f14029b">Paused</string>
    <string name="string_0x7f14029c">Dictation type</string>
    <string name="string_0x7f14029d">Simple word-for-word voice typing, with some advanced features</string>
    <string name="string_0x7f14029e">Standard</string>
    <string name="string_0x7f14029f">Digit keyboard</string>
    <string name="string_0x7f1402a0">Digit keyboard</string>
    <string name="string_0x7f1402a1">Digit mode disabled</string>
    <string name="string_0x7f1402a2">Digit mode enabled</string>
    <string name="string_0x7f1402a3">Seamless voice typing is not available in this input field</string>
    <string name="string_0x7f1402a4">Turn off digit mode</string>
    <string name="string_0x7f1402a5">Disable Remove Suggestion</string>
    <string name="string_0x7f1402a6">Voice typing is not supported for email addresses</string>
    <string name="string_0x7f1402a7">Voice typing is disabled in Incognito Mode</string>
    <string name="string_0x7f1402a8">Scan text feature is disabled</string>
    <string name="string_0x7f1402a9">Hide detailed information for the clip item.</string>
    <string name="string_0x7f1402ab">Don\'t include</string>
    <string name="string_0x7f1402ac">Dot 中国</string>
    <string name="string_0x7f1402ad">Dot cn</string>
    <string name="string_0x7f1402ae">Dot com</string>
    <string name="string_0x7f1402af">Dot edu</string>
    <string name="string_0x7f1402b0">Dot gov</string>
    <string name="string_0x7f1402b1">Dot hk</string>
    <string name="string_0x7f1402b2">Dot net</string>
    <string name="string_0x7f1402b3">Dot org</string>
    <string name="string_0x7f1402b4">Dot tw</string>
    <string name="string_0x7f1402b5">Double left book title mark</string>
    <string name="string_0x7f1402b6">Double right book title mark</string>
    <string name="string_0x7f1402b7">. </string>
    <string name="string_0x7f1402b8">Down arrow</string>
    <string name="string_0x7f1402be" formatted="false">%1$s ms</string>
    <string name="string_0x7f1402bf">Edit</string>
    <string name="string_0x7f1402c0">Edit flag</string>
    <string name="string_0x7f1402c1">Change keyboard size or position</string>
    <string name="string_0x7f1402c2">Current keyboard does not support resizing</string>
    <string name="string_0x7f1402c3">Keyboard Resize is disabled in tabletop mode</string>
    <string name="string_0x7f1402c4">&lt;b&gt;&lt;linkable&gt;Edit languages&lt;/linkable&gt;&lt;/b&gt;</string>
    <string name="string_0x7f1402c6">With Proactive Assistance, Gemini shows you personalized suggestions right when you need them</string>
    <string name="string_0x7f1402c7">Get info instantly</string>
    <string name="string_0x7f1402c8">Ellipsis</string>
    <string name="string_0x7f1402cb">Email</string>
    <string name="string_0x7f1402cc">emoji bidirectional switcher</string>
    <string name="string_0x7f1402cd">Emoji button</string>
    <string name="string_0x7f1402ce">ACTIVITIES AND EVENTS</string>
    <string name="string_0x7f1402cf">Activities and events</string>
    <string name="string_0x7f1402d0">Activities &amp; Events</string>
    <string name="string_0x7f1402d1">ANIMALS AND NATURE</string>
    <string name="string_0x7f1402d2">Animals and nature</string>
    <string name="string_0x7f1402d3">Animals &amp; Nature</string>
    <string name="string_0x7f1402d4">SMILEYS AND EMOTIONS</string>
    <string name="string_0x7f1402d5">Smileys and Emotions</string>
    <string name="string_0x7f1402d6">Smileys &amp; Emotions</string>
    <string name="string_0x7f1402d7">FLAGS</string>
    <string name="string_0x7f1402d8">Flags</string>
    <string name="string_0x7f1402d9">Flags</string>
    <string name="string_0x7f1402da">FOOD AND DRINK</string>
    <string name="string_0x7f1402db">Food and drink</string>
    <string name="string_0x7f1402dc">Food &amp; Drink</string>
    <string name="string_0x7f1402dd">OBJECTS</string>
    <string name="string_0x7f1402de">Objects</string>
    <string name="string_0x7f1402df">Objects</string>
    <string name="string_0x7f1402e0">PEOPLE</string>
    <string name="string_0x7f1402e1">People</string>
    <string name="string_0x7f1402e2">People</string>
    <string name="string_0x7f1402e3">RECENTLY USED</string>
    <string name="string_0x7f1402e4">Recents</string>
    <string name="string_0x7f1402e5">Recent Emoji</string>
    <string name="string_0x7f1402e6">SYMBOLS</string>
    <string name="string_0x7f1402e7">Symbols</string>
    <string name="string_0x7f1402e8">Symbols</string>
    <string name="string_0x7f1402e9">TRAVEL AND PLACES</string>
    <string name="string_0x7f1402ea">Travel and places</string>
    <string name="string_0x7f1402eb">Travel &amp; Places</string>
    <string name="string_0x7f1402ec" formatted="false">%1$s emoji</string>
    <string name="string_0x7f1402ed">No emojis available</string>
    <string name="string_0x7f1402ee">You haven\'t used any emojis yet</string>
    <string name="string_0x7f1402ef">Emoji keyboard</string>
    <string name="string_0x7f1402f0">Favorites</string>
    <string name="string_0x7f1402f1">Home</string>
    <string name="string_0x7f1402f2">Recent</string>
    <string name="string_0x7f1402f3">Open emoji panel</string>
    <string name="string_0x7f1402f4">Emoji panel</string>
    <string name="string_0x7f1402f5">Close emoji panel</string>
    <string name="string_0x7f1402f6">Tap to browse emoji kitchen</string>
    <string name="string_0x7f1402f7">Pick emoji</string>
    <string name="string_0x7f1402f8">com.google.android.libraries.inputmethod.contentsuggestion.browse.resource.ExtendedFabBehavior</string>
    <string name="string_0x7f1402f9" formatted="false">Back to %s</string>
    <string name="string_0x7f1402fa">Emoji Kitchen Browse Keyboard</string>
    <string name="string_0x7f1402fb">You don\'t have any favorites yet</string>
    <string name="string_0x7f1402fc">You haven\'t shared any stickers yet</string>
    <string name="string_0x7f1402fd">No results for this search</string>
    <string name="string_0x7f1402fe">Search for emoji kitchen</string>
    <string name="string_0x7f1402ff">Emoji Kitchen</string>
    <string name="string_0x7f140300">Favorite</string>
    <string name="string_0x7f140301">Favorited</string>
    <string name="string_0x7f140302">Emoji Kitchen sticker</string>
    <string name="string_0x7f140303" formatted="false">Emoji Kitchen sticker for %1$s emoji and %2$s emoji</string>
    <string name="string_0x7f140304">Could not load Emoji Kitchen sticker</string>
    <string name="string_0x7f140305">Loading Emoji Kitchen sticker</string>
    <string name="string_0x7f140306">No Emoji Kitchen sticker available for this combination</string>
    <string name="string_0x7f140307">Still loading Emoji search data. Try again later.</string>
    <string name="string_0x7f140308">Search Emoji Kitchen with text or emoji</string>
    <string name="string_0x7f140309">Unable to search Emoji Kitchen in selected language</string>
    <string name="string_0x7f14030a">Cancelled</string>
    <string name="string_0x7f14030b">Share Emoji Kitchen Sticker</string>
    <string name="string_0x7f14030c">Move</string>
    <string name="string_0x7f14030d">Emoji key in the way?</string>
    <string name="string_0x7f14030f">Emoji being loaded</string>
    <string name="string_0x7f140310">No matching emoji</string>
    <string name="string_0x7f140311">Emoji Results</string>
    <string name="string_0x7f140312">Recents</string>
    <string name="string_0x7f140313">Increase emoji size</string>
    <string name="string_0x7f140314">Decrease emoji size</string>
    <string name="string_0x7f140315" formatted="false">%d emoji</string>
    <string name="string_0x7f140316" formatted="false">%d large emoji</string>
    <string name="string_0x7f140317">Search emoji</string>
    <string name="string_0x7f140318">dark skin tone</string>
    <string name="string_0x7f140319">light skin tone</string>
    <string name="string_0x7f14031a">medium skin tone</string>
    <string name="string_0x7f14031b">medium dark skin tone</string>
    <string name="string_0x7f14031c">medium light skin tone</string>
    <string name="string_0x7f14031d">shadow</string>
    <string name="string_0x7f14031e" formatted="false">%1$s and %2$s</string>
    <string name="string_0x7f14031f">emoji variant selector</string>
    <string name="string_0x7f140320">Emoji suggestion applied. Double tap to apply next emoji suggestion.</string>
    <string name="string_0x7f140321">Emoji suggestion applied. Double tap to remove emoji suggestion.</string>
    <string name="string_0x7f140322">Emoji suggestions available</string>
    <string name="string_0x7f140323">No emoji suggestions available</string>
    <string name="string_0x7f140324">Emoji suggestion removed. Double tap to apply next emoji suggestion.</string>
    <string name="string_0x7f140325">Emoticon button</string>
    <string name="string_0x7f140326">ANIMALS</string>
    <string name="string_0x7f140327">CLASSIC</string>
    <string name="string_0x7f140328">CRYING</string>
    <string name="string_0x7f140329">DANCING</string>
    <string name="string_0x7f14032a">FLEXING</string>
    <string name="string_0x7f14032b">HUGGING</string>
    <string name="string_0x7f14032c">LOOK OF DISAPPROVAL</string>
    <string name="string_0x7f14032d">LOVE</string>
    <string name="string_0x7f14032e">NERVOUS</string>
    <string name="string_0x7f14032f">POINTERS</string>
    <string name="string_0x7f140330">Recent Emoticons</string>
    <string name="string_0x7f140331">RECENTS</string>
    <string name="string_0x7f140332">SHRUGGIE</string>
    <string name="string_0x7f140333">SMILING</string>
    <string name="string_0x7f140334">SURPRISE</string>
    <string name="string_0x7f140335">TABLE FLIP</string>
    <string name="string_0x7f140336">Emoticon</string>
    <string name="string_0x7f140337">You haven\'t used any emoticons yet</string>
    <string name="string_0x7f140338">Emoticon keyboard</string>
    <string name="string_0x7f140339">Emoticon keyboard</string>
    <string name="string_0x7f14033a">emoticon_keyboard_subcategory_selected_str</string>
    <string name="string_0x7f14033b">/ᐠ｡ꞈ｡ᐟ\\</string>
    <string name="string_0x7f14033c">/╲/\\╭(•‿•)╮/\\╱\\</string>
    <string name="string_0x7f14033d">*\\0/*</string>
    <string name="string_0x7f14033e">:-\\</string>
    <string name="string_0x7f14033f">\\(ϋ)/♩</string>
    <string name="string_0x7f140340">\\(๑╹◡╹๑)ﾉ♬</string>
    <string name="string_0x7f140342">(･–･) \\(･◡･)/</string>
    <string name="string_0x7f140343">¯\\_ಠ_ಠ_/¯</string>
    <string name="string_0x7f140344">¯\\_(ツ)_/¯</string>
    <string name="string_0x7f140345">¯\\_( ͠° ͟ʖ °͠ )_/¯</string>
    <string name="string_0x7f140346">¯\\_〳 •̀ o •́ 〵_/¯</string>
    <string name="string_0x7f140347">¯\\_(☯෴☯)_/¯</string>
    <string name="string_0x7f140348">¯\\_༼ •́ ͜ʖ •̀ ༽_/¯</string>
    <string name="string_0x7f140349">¯\\_( ͡° ͜ʖ ͡°)_/¯</string>
    <string name="string_0x7f14034a">¯\\(°_o)/¯</string>
    <string name="string_0x7f14034b">¯\\_༼ᴼل͜ᴼ༽_/¯</string>
    <string name="string_0x7f14034c">¯\\(◉‿◉)/¯</string>
    <string name="string_0x7f14034d">¯\\_ʘ‿ʘ_/¯</string>
    <string name="string_0x7f14034e">¯\\_༼ ಥ ‿ ಥ ༽_/¯</string>
    <string name="string_0x7f14034f">¯\\_(⊙_ʖ⊙)_/¯</string>
    <string name="string_0x7f140354">Suggest words near the cursor while typing</string>
    <string name="string_0x7f140355">Word suggestion</string>
    <string name="string_0x7f140357">enable_auto_capitalization_on_pk=false</string>
    <string name="string_0x7f140358">Enable floating keyboard automatically by default when the device is in landscape mode.</string>
    <string name="string_0x7f140359">Enable auto float keyboard in landscape mode</string>
    <string name="string_0x7f14035a">Turn on digit mode</string>
    <string name="string_0x7f14035b">Enable this feature if you want to customize the Ignore display cutout area feature.</string>
    <string name="string_0x7f14035c">Enable display cutout customization</string>
    <string name="string_0x7f14035e">Toggle on = Autocorrect suggestions are shown on the toolbar and at the cursor when toolbar is minimized\nToggle off = Autocorrect suggestions are shown on the toolbar</string>
    <string name="string_0x7f14035f">Autocorrect suggestions shown at the cursor when toolbar is minimized</string>
    <string name="string_0x7f140360">Whether to enable the Material Focus Ring for Gboard elements when using physical keyboards or gamepads.</string>
    <string name="string_0x7f140361">Enable Material Focus Ring</string>
    <string name="string_0x7f140362">config_global_direct_to_dictation=false</string>
    <string name="string_0x7f140363">Whether to show the Handwriting icon in the feature menu.</string>
    <string name="string_0x7f140364">Handwriting icon</string>
    <string name="string_0x7f140365">enable_hebrew_qwerty_layout=false</string>
    <string name="string_0x7f140366">enable_hi_10key_layout=false</string>
    <string name="string_0x7f140367">enable_hi_10key_layout_b=false</string>
    <string name="string_0x7f14036b">enable_korean_composition_mode=false</string>
    <string name="string_0x7f14036c">Enables advanced modifier key handling (Shift, Ctrl, Alt, Meta) for PK simulator.</string>
    <string name="string_0x7f14036d">Enable modifier key handler for PK simulator</string>
    <string name="string_0x7f14036e">enable_pk_simulator=false</string>
    <string name="string_0x7f14036f">Show accessibility layout</string>
    <string name="string_0x7f140370">Show full physical keyboard keys in QWERTY, QWERTZ, and AZERTY layouts</string>
    <string name="string_0x7f140371">enable_secondary_digits_preference=false</string>
    <string name="string_0x7f140372">Whether to enable two-pane setting display for Gboard settings on foldable and tablet screens.</string>
    <string name="string_0x7f140373">Settings two-pane display</string>
    <string name="string_0x7f140374">Enable languages</string>
    <string name="string_0x7f140375">enable_simplified_expression_keyboard=false</string>
    <string name="string_0x7f140376">enable_stylus_widget=false</string>
    <string name="string_0x7f140377">enable_super_icon=false</string>
    <string name="string_0x7f140378">Enable the text preview on top of the keyboard to show the last several words</string>
    <string name="string_0x7f140379">Enable the text preview</string>
    <string name="string_0x7f14037a">Whether to enable the undo feature</string>
    <string name="string_0x7f14037b">Undo</string>
    <string name="string_0x7f14037c">enable_voice_widget=true</string>
    <string name="string_0x7f14037d">Enable the voice widget</string>
    <string name="string_0x7f14037f">Enter</string>
    <string name="string_0x7f140380" formatted="false">%1$s (%2$s)</string>
    <string name="string_0x7f140381">Equals</string>
    <string name="string_0x7f140382">Error: invalid</string>
    <string name="string_0x7f140383" formatted="false">Displaying error card for \'%s\'.</string>
    <string name="string_0x7f140384">Error</string>
    <string name="string_0x7f140385">Can\'t connect to the internet</string>
    <string name="string_0x7f140386">Emoji search unavailable</string>
    <string name="string_0x7f140387">Event</string>
    <string name="string_0x7f140388">Exclamation</string>
    <string name="string_0x7f140389">Finish changing keyboard size and position</string>
    <string name="string_0x7f14038a">Exit floating keyboard</string>
    <string name="string_0x7f14038b">Exiting tabletop layout</string>
    <string name="string_0x7f14038c">Exiting floating keyboard</string>
    <string name="string_0x7f14038d">Exiting keyboard editing view</string>
    <string name="string_0x7f14038e">Exiting one handed keyboard</string>
    <string name="string_0x7f14038f">Exiting split keyboard</string>
    <string name="string_0x7f140390">Advanced</string>
    <string name="string_0x7f140391">Expand</string>
    <string name="string_0x7f140392">Expand</string>
    <string name="string_0x7f140393">Resize keyboard on the bottom edge</string>
    <string name="string_0x7f140394">Resize keyboard on the bottom left corner</string>
    <string name="string_0x7f140395">Resize keyboard on the left edge</string>
    <string name="string_0x7f140396">Resize keyboard on the top left corner</string>
    <string name="string_0x7f140397">Resize keyboard on the bottom right corner</string>
    <string name="string_0x7f140398">Resize keyboard on the right edge</string>
    <string name="string_0x7f140399">Resize keyboard on the top right corner</string>
    <string name="string_0x7f14039a">Resize keyboard on the top edge</string>
    <string name="string_0x7f14039b">Exit one handed mode</string>
    <string name="string_0x7f14039c">Show dropdown menu</string>
    <string name="string_0x7f14039d">Cancel current search query</string>
    <string name="string_0x7f14039e">Click to cancel report</string>
    <string name="string_0x7f14039f">Expand search field</string>
    <string name="string_0x7f1403a0" formatted="false">Hide %s</string>
    <string name="string_0x7f1403a1">More options</string>
    <string name="string_0x7f1403a2">More categories</string>
    <string name="string_0x7f1403a3">Rich content</string>
    <string name="string_0x7f1403a4">Expressions</string>
    <string name="string_0x7f1403a5">Search for GIF</string>
    <string name="string_0x7f1403a6">View more emojis</string>
    <string name="string_0x7f1403a7">More emojis</string>
    <string name="string_0x7f1403a8">View more expressions</string>
    <string name="string_0x7f1403a9">More expressions</string>
    <string name="string_0x7f1403aa">Popular</string>
    <string name="string_0x7f1403ab">Search for sticker</string>
    <string name="string_0x7f1403ac">Expression tab entry point</string>
    <string name="string_0x7f1403ad">Opening an external app is blocked.</string>
    <string name="string_0x7f1403ae">https://support.google.com</string>
    <string name="string_0x7f1403af">Close emoji fast-access row introduction</string>
    <string name="string_0x7f1403b0">Introducing the emoji row! Access your favorite emojis instantly</string>
    <string name="string_0x7f1403b1">Swipe to remove the emoji row at any time</string>
    <string name="string_0x7f1403b2">Emoji fast-access row introduction is closed</string>
    <string name="string_0x7f1403b3">Showing emoji fast-access row introduction</string>
    <string name="string_0x7f1403b4">Remove row</string>
    <string name="string_0x7f1403b5">Emoji Row</string>
    <string name="string_0x7f1403b6">Remove emoji fast-access row</string>
    <string name="string_0x7f1403b7">Remove emoji fast-access row. Not clickable until the introduction tooltip is closed</string>
    <string name="string_0x7f1403b8">Faster voice typing is enabled</string>
    <string name="string_0x7f1403ba">Pack added!</string>
    <string name="string_0x7f1403bb">Pass</string>
    <string name="string_0x7f1403bc">Pack passed, see you next time!</string>
    <string name="string_0x7f1403bd">Install Pending Modules</string>
    <string name="string_0x7f1403be">Installed Modules</string>
    <string name="string_0x7f1403bf">Pending Modules</string>
    <string name="string_0x7f1403c0">Can not send feedback in this input field</string>
    <string name="string_0x7f1403c1">Analyzing typing data…</string>
    <string name="string_0x7f1403c2">What went wrong?</string>
    <string name="string_0x7f1403c3">Describe the problem here</string>
    <string name="string_0x7f1403c4">Next</string>
    <string name="string_0x7f1403c5">Thank you for helping us improve Gboard!</string>
    <string name="string_0x7f1403c6">Feedback</string>
    <string name="string_0x7f1403c7">Please describe the problem before proceeding</string>
    <string name="firebase_database_url">https://com-gboard-1132.firebaseio.com</string>
    <string name="string_0x7f1403c9" formatted="false">Select &lt;b&gt;%s&lt;/b&gt; in your Language &amp;amp; input settings</string>
    <string name="string_0x7f1403ca">ENABLE IN SETTINGS</string>
    <string name="string_0x7f1403cb">Setup Wizard</string>
    <string name="string_0x7f1403cc">Finish setting up the keyboard</string>
    <string name="string_0x7f1403cd" formatted="false">For better typing suggestions, please grant following permissions to &lt;b&gt;%1$s&lt;/b&gt;:</string>
    <string name="string_0x7f1403ce">You can set &lt;b&gt;&lt;linkable&gt;additional languages&lt;/linkable&gt;&lt;/b&gt;</string>
    <string name="string_0x7f1403cf" formatted="false">Send anonymous usage statistics to help improve &lt;b&gt;%s&lt;/b&gt;</string>
    <string name="string_0x7f1403d0" formatted="false">Select &lt;b&gt;%s&lt;/b&gt; as your default input method</string>
    <string name="string_0x7f1403d1">SELECT INPUT METHOD</string>
    <string name="string_0x7f1403d2">SET PERMISSIONS</string>
    <string name="string_0x7f1403d3">Done!</string>
    <string name="string_0x7f1403d4">Enable these languages that were shared with you</string>
    <string name="string_0x7f1403d5">Search flag by keywords</string>
    <string name="string_0x7f1403d6">floating keyboard</string>
    <string name="string_0x7f1403d7">Floating mode</string>
    <string name="string_0x7f1403d8">Drag here to exit floating mode</string>
    <string name="string_0x7f1403d9">Floating keyboard globe key</string>
    <string name="string_0x7f1403de">google-sans</string>
    <string name="string_0x7f1403df">google-sans-flex</string>
    <string name="string_0x7f1403e0">google-sans-medium</string>
    <string name="string_0x7f1403e1">google-sans-text</string>
    <string name="string_0x7f1403e2">google-sans-text-bold</string>
    <string name="string_0x7f1403e3">google-sans-text-medium</string>
    <string name="string_0x7f1403e4">sans-serif</string>
    <string name="string_0x7f1403e5">sans-serif-bold</string>
    <string name="string_0x7f1403e6">sans-serif-medium</string>
    <string name="string_0x7f1403e7">Open the settings.</string>
    <string name="string_0x7f1403e8">Close the banner.</string>
    <string name="string_0x7f1403e9">Keyboard Font size follows the system setting.</string>
    <string name="string_0x7f1403ea">Emoji size follows system setting.</string>
    <string name="string_0x7f1403eb">Keyboard font size follows system setting.</string>
    <string name="string_0x7f1403ec">Emoji and keyboard font size follows system setting.</string>
    <string name="string_0x7f1403ed">Keyboard font size updated</string>
    <string name="string_0x7f1403ee">Emoji size updated</string>
    <string name="string_0x7f1403ef">Keyboard font size updated</string>
    <string name="string_0x7f1403f0">Emoji and keyboard font size updated</string>
    <string name="string_0x7f1403f1">Increase font size</string>
    <string name="string_0x7f1403f2">Decrease font size</string>
    <string name="string_0x7f1403f3">Force the toolbar in horizontal mode and disable dragging</string>
    <string name="string_0x7f1403f4">Force the horizontal toolbar</string>
    <string name="string_0x7f1403f5">Updating on-device speech models in the foreground. To track progress, please observe the download notification. To disable this developer option, toggle experiment flag: force_speech_language_pack_updates.</string>
    <string name="string_0x7f1403f6">free_cursor=false</string>
    <string name="string_0x7f1403f7">Swipe space bar to move your cursor</string>
    <string name="string_0x7f1403f8">Swipe or press &amp; hold space bar to move your cursor</string>
    <string name="string_0x7f1403f9">free_cursor_del_swipe_delete=false</string>
    <string name="string_0x7f1403fa">Drag to move the cursor</string>
    <string name="string_0x7f1403fb">Exit</string>
    <string name="string_0x7f1403fc">free_cursor_in_split_keyboard_gap=false</string>
    <string name="string_0x7f1403fd">Keep pressing here for three seconds to lock the cursor mode</string>
    <string name="string_0x7f1403fe">Hold ^1 sec(s) to lock</string>
    <string name="string_0x7f1403ff">Trackpad Mode</string>
    <string name="string_0x7f140400">Press &amp; hold the space bar to move the cursor</string>
    <string name="string_0x7f140401">Text editing</string>
    <string name="string_0x7f140402">Full screen mode is disabled in tabletop mode</string>
    <string name="string_0x7f140403">Full width colon</string>
    <string name="string_0x7f140404">Full width comma</string>
    <string name="string_0x7f140405">Full width exclamation</string>
    <string name="string_0x7f140406">Full width left parenthesis</string>
    <string name="string_0x7f140407">Full width left square bracket</string>
    <string name="string_0x7f140408">Full width period</string>
    <string name="string_0x7f140409">Full width question mark</string>
    <string name="string_0x7f14040a">Full width right parenthesis</string>
    <string name="string_0x7f14040b">Full width right square bracket</string>
    <string name="string_0x7f14040c">Full width semicolon</string>
    <string name="string_0x7f14040d">Full width tilde</string>
    <string name="string_0x7f14040e">Fullscreen</string>
    <string name="string_0x7f14040f">function key enabled</string>
    <string name="string_0x7f140410">function key</string>
    <string name="string_0x7f140411">Cancel current search query</string>
    <string name="string_0x7f140412">Something\'s gone wrong.\nPlease wait a while and then try again.</string>
    <string name="string_0x7f140413">Back to letter keyboard</string>
    <string name="string_0x7f140414">Browse</string>
    <string name="string_0x7f140415">Search emoji kitchen</string>
    <string name="string_0x7f140416">Emoji kitchen</string>
    <string name="string_0x7f140417">Search for emoji</string>
    <string name="string_0x7f140418" formatted="false">%s emoji</string>
    <string name="string_0x7f140419">Emoticons</string>
    <string name="string_0x7f14041a" formatted="false">%s Emoticons</string>
    <string name="string_0x7f14041b">Animated GIF</string>
    <string name="string_0x7f14041c">Search for GIFs</string>
    <string name="string_0x7f14041d" formatted="false">%s GIFs</string>
    <string name="string_0x7f14041e">GIFs</string>
    <string name="string_0x7f14041f">&lt;b&gt;&lt;linkable&gt;Add more languages&lt;/linkable&gt;&lt;/b&gt;</string>
    <string name="string_0x7f140420">Want to share with others?</string>
    <string name="string_0x7f140421">Enable the languages that were shared with you in Gboard:</string>
    <string name="string_0x7f140422">You are not connected to the internet</string>
    <string name="string_0x7f140423">market://details?id=com.google.android.inputmethod.latin</string>
    <string name="string_0x7f140424">http://play.google.com/store/apps/details?id=com.google.android.inputmethod.latin</string>
    <string name="string_0x7f140425">Something\'s gone wrong.\nPlease wait a moment and then try again.</string>
    <string name="string_0x7f140426">Rich Symbols</string>
    <string name="string_0x7f140427" formatted="false">Search %s</string>
    <string name="string_0x7f140428">Search keyboard</string>
    <string name="string_0x7f140429">Share these languages with others for easier communication</string>
    <string name="string_0x7f14042a">Network unavailable</string>
    <string name="string_0x7f14042b">Share</string>
    <string name="string_0x7f14042c">Type in your language with Gboard</string>
    <string name="string_0x7f14042d">Share Gboard</string>
    <string name="string_0x7f14042e" formatted="false">Showing %s emoji</string>
    <string name="string_0x7f14042f" formatted="false">Showing %s Emoticons</string>
    <string name="string_0x7f140430" formatted="false">Showing featured %s stickers</string>
    <string name="string_0x7f140431" formatted="false">Showing %s GIFs</string>
    <string name="string_0x7f140432" formatted="false">Showing %s Rich Symbols</string>
    <string name="string_0x7f140433" formatted="false">Showing %s Stickers</string>
    <string name="string_0x7f140434">Sticker</string>
    <string name="string_0x7f140435">Stickers</string>
    <string name="string_0x7f140436">Sticker Pack</string>
    <string name="string_0x7f140437">Search for Sticker</string>
    <string name="gcm_defaultsenderid">917133497490</string>
    <string name="string_0x7f140439" formatted="false">%1$s replaced %2$s</string>
    <string name="string_0x7f14043a" formatted="false">%1$s is selected</string>
    <string name="string_0x7f14043b">G H I</string>
    <string name="string_0x7f14043c">Failed to fetch GIFs.</string>
    <string name="string_0x7f14043e" formatted="false">Show more %s GIFs</string>
    <string name="string_0x7f14043f">recents</string>
    <string name="string_0x7f140440">trending</string>
    <string name="string_0x7f140441">You haven\'t used any GIFs yet</string>
    <string name="string_0x7f140442">Open image in external browser</string>
    <string name="string_0x7f140443">Thank you</string>
    <string name="string_0x7f140444">Good morning</string>
    <string name="string_0x7f140445">Happy birthday</string>
    <string name="string_0x7f140446">GIF Keyboard</string>
    <string name="string_0x7f140447">Next time you need to use Gboard it will automatically enable voice typing</string>
    <string name="string_0x7f140448">Activate voice typing as default text input method?</string>
    <string name="string_0x7f140449">Voice typing is now your default input method</string>
    <string name="string_0x7f14044b">path(M 0,0 C 0.05, 0, 0.133333, 0.06, 0.166666, 0.4 C 0.208333, 0.82, 0.25, 1, 1, 1)</string>
    <string name="string_0x7f14044e">M 0,0 C 0.05, 0, 0.133333, 0.06, 0.166666, 0.4 C 0.208333, 0.82, 0.25, 1, 1, 1</string>
    <string name="string_0x7f140450">cubic-bezier(0.4, 0, 1, 1)</string>
    <string name="string_0x7f140451">cubic-bezier(0, 0, 0.2, 1)</string>
    <string name="string_0x7f140452">cubic-bezier(0, 0, 1, 1)</string>
    <string name="string_0x7f140453">cubic-bezier(0.2, 0, 0, 1)</string>
    <string name="string_0x7f14045b">Go</string>
    <string name="google_api_key">AIzaSyDPejeIUWuoRgIrn35eLPSjig2WR8C3jBg</string>
    <string name="google_app_id">1:917133497490:android:439bf8f355424942</string>
    <string name="google_crash_reporting_api_key">AIzaSyDPejeIUWuoRgIrn35eLPSjig2WR8C3jBg</string>
    <string name="string_0x7f14045f">google logo key</string>
    <string name="string_0x7f140460">google logo key enabled</string>
    <string name="google_storage_bucket">gboard-1132.google.com.a.appspot.com</string>
    <string name="string_0x7f140462">Handwrite here!</string>
    <string name="string_0x7f140463">Waiting for the handwriting support to download...</string>
    <string name="string_0x7f140464">Handwriting area</string>
    <string name="string_0x7f140465">com.google.android.apps.handwriting.ime</string>
    <string name="string_0x7f140466">Enable</string>
    <string name="string_0x7f140467" formatted="false">Start handwriting in %1$s?</string>
    <string name="string_0x7f140468">Handwriting</string>
    <string name="string_0x7f140469">You can click the globe icon to switch between different input modes.</string>
    <string name="string_0x7f14046a">Dismiss</string>
    <string name="string_0x7f14046b">You can click the globe icon GLOBE_ICON to switch between different input modes</string>
    <string name="string_0x7f14046c">Fast</string>
    <string name="string_0x7f14046d">Mid-fast</string>
    <string name="string_0x7f14046e">Mid-slow</string>
    <string name="string_0x7f14046f">Normal</string>
    <string name="string_0x7f140470">Slow</string>
    <string name="string_0x7f140471">Very fast</string>
    <string name="string_0x7f140472">Very slow</string>
    <string name="string_0x7f140473">Extra thick</string>
    <string name="string_0x7f140474">Extra thin</string>
    <string name="string_0x7f140475">Mid-thick</string>
    <string name="string_0x7f140476">Mid-thin</string>
    <string name="string_0x7f140477">Normal</string>
    <string name="string_0x7f140478">Thick</string>
    <string name="string_0x7f140479">Thin</string>
    <string name="string_0x7f14047a">Press Shift+Space to switch language</string>
    <string name="string_0x7f14047b">All languages</string>
    <string name="string_0x7f14047c">Suggested languages</string>
    <string name="string_0x7f14047e">Hide emoji keyboard</string>
    <string name="string_0x7f14047f">Hide keyboard</string>
    <string name="string_0x7f140480">Hide keyboard</string>
    <string name="string_0x7f140481">Hide voice commands</string>
    <string name="string_0x7f140482">Hide more candidates</string>
    <string name="string_0x7f140483">Hide Translate</string>
    <string name="string_0x7f140484">Go to page 2</string>
    <string name="string_0x7f140485">Go to page 2 of 4</string>
    <string name="string_0x7f140486">Go to page 3</string>
    <string name="string_0x7f140487">Go to page 3 of 4</string>
    <string name="string_0x7f140488">Go back to page 1</string>
    <string name="string_0x7f140489">Go to page 4 of 4</string>
    <string name="string_0x7f14048a">Go back to page 1 of 4</string>
    <string name="string_0x7f14048b">Home</string>
    <string name="string_0x7f14048c">Can’t connect. Check your Wi-Fi or mobile network and try again.</string>
    <string name="string_0x7f14048e">assistant</string>
    <string name="string_0x7f14048f">audio_dump</string>
    <string name="string_0x7f140490">autofill</string>
    <string name="string_0x7f140491">chatbot</string>
    <string name="string_0x7f140492">clipboard</string>
    <string name="string_0x7f140493">compose_catalog</string>
    <string name="string_0x7f140494">conversation_context_debug</string>
    <string name="string_0x7f140495">editor_info</string>
    <string name="string_0x7f140496">emojify_plus</string>
    <string name="string_0x7f140497">emoticon</string>
    <string name="string_0x7f140498">on_demand_feature_split</string>
    <string name="string_0x7f140499">quality_bug_report</string>
    <string name="string_0x7f14049a">flag_editor</string>
    <string name="string_0x7f14049b">floating_keyboard</string>
    <string name="string_0x7f14049c">gif_search</string>
    <string name="string_0x7f14049d">handwriting_promo</string>
    <string name="string_0x7f14049e">jarvis</string>
    <string name="string_0x7f14049f">jetson_feedback</string>
    <string name="string_0x7f1404a0">keyboard_resize</string>
    <string name="string_0x7f1404a1">language_switcher</string>
    <string name="string_0x7f1404a2">muse_toggle_playground_ap</string>
    <string name="string_0x7f1404a3">ocr</string>
    <string name="string_0x7f1404a4">one_handed</string>
    <string name="string_0x7f1404a5">quick_settings</string>
    <string name="string_0x7f1404a6">rich_symbol</string>
    <string name="string_0x7f1404a7">seamless_voice_typing</string>
    <string name="string_0x7f1404a8">settings</string>
    <string name="string_0x7f1404a9">share</string>
    <string name="string_0x7f1404aa">signboard</string>
    <string name="string_0x7f1404ab">signboard_back</string>
    <string name="string_0x7f1404ac">signboard_education</string>
    <string name="string_0x7f1404ad">signboard_feedback</string>
    <string name="string_0x7f1404ae">signboard_minimize</string>
    <string name="string_0x7f1404af">signboard_on_power_key</string>
    <string name="string_0x7f1404b0">smiley</string>
    <string name="string_0x7f1404b1">split</string>
    <string name="string_0x7f1404b2">sticker</string>
    <string name="string_0x7f1404b3">super_insert</string>
    <string name="string_0x7f1404b4">textediting</string>
    <string name="string_0x7f1404b5">theme_setting</string>
    <string name="string_0x7f1404b6">translate</string>
    <string name="string_0x7f1404b7">undo</string>
    <string name="string_0x7f1404b8">undo_cooperative</string>
    <string name="string_0x7f1404b9">voice</string>
    <string name="string_0x7f1404ba">more_access_points</string>
    <string name="string_0x7f1404bb">LEARNING_CENTER_BUTTON_ID</string>
    <string name="string_0x7f1404bc">keyboard_shortcuts</string>
    <string name="string_0x7f1404bf">emoji_row</string>
    <string name="string_0x7f1404c5">keyboard_mode</string>
    <string name="string_0x7f1404c6">keyboard_resize</string>
    <string name="string_0x7f1404ce">widget_delete</string>
    <string name="string_0x7f1404cf">widget_enable_markup</string>
    <string name="string_0x7f1404d0">widget_hide_keyboard</string>
    <string name="string_0x7f1404d1">widget_ime_action</string>
    <string name="string_0x7f1404d2">widget_keyboard</string>
    <string name="string_0x7f1404d3">widget_access_point_settings</string>
    <string name="string_0x7f1404d4">widget_access_point_stylus_gestures</string>
    <string name="string_0x7f1404d5">widget_change_widget_orientation</string>
    <string name="string_0x7f1404d6">widget_more_access_points</string>
    <string name="string_0x7f1404d7" formatted="false">%s attached</string>
    <string name="string_0x7f1404d8" formatted="false">%s image</string>
    <string name="string_0x7f1404d9">This feature is in testing. Sticker sharing will be enabled soon.</string>
    <string name="string_0x7f1404da">This app does not support images here</string>
    <string name="string_0x7f1404db">Report content</string>
    <string name="string_0x7f1404dc">Image from Gboard Clipboard</string>
    <string name="string_0x7f1404dd">Image from Gboard</string>
    <string name="string_0x7f1404de" formatted="false">The image saved at %1$s</string>
    <string name="string_0x7f1404df">The most recently copied image</string>
    <string name="string_0x7f1404e0">Add</string>
    <string name="string_0x7f1404e1">I agree</string>
    <string name="string_0x7f1404e2">Cancel</string>
    <string name="string_0x7f1404e3">Close</string>
    <string name="string_0x7f1404e4">Continue</string>
    <string name="string_0x7f1404e5">Copy</string>
    <string name="string_0x7f1404e6">Cut</string>
    <string name="string_0x7f1404e7">Delete</string>
    <string name="string_0x7f1404e8">Done</string>
    <string name="string_0x7f1404e9">Go back</string>
    <string name="string_0x7f1404ea">Got it</string>
    <string name="string_0x7f1404eb">More</string>
    <string name="string_0x7f1404ec">Next</string>
    <string name="string_0x7f1404ed">No</string>
    <string name="string_0x7f1404ee">No thanks</string>
    <string name="string_0x7f1404ef">Not now</string>
    <string name="string_0x7f1404f0" formatted="false">%d selected</string>
    <string name="string_0x7f1404f1">Off</string>
    <string name="string_0x7f1404f2">OK</string>
    <string name="string_0x7f1404f3">On</string>
    <string name="string_0x7f1404f4">Open</string>
    <string name="string_0x7f1404f5">Paste</string>
    <string name="string_0x7f1404f6">Recents</string>
    <string name="string_0x7f1404f7">Redo</string>
    <string name="string_0x7f1404f8">Save</string>
    <string name="string_0x7f1404f9">Search</string>
    <string name="string_0x7f1404fa">Select</string>
    <string name="string_0x7f1404fb">Select all</string>
    <string name="string_0x7f1404fc">Send</string>
    <string name="string_0x7f1404fd">Settings</string>
    <string name="string_0x7f1404fe">Something went wrong</string>
    <string name="string_0x7f1404ff">Try</string>
    <string name="string_0x7f140500">Try again</string>
    <string name="string_0x7f140501">Undo</string>
    <string name="string_0x7f140502">Yes</string>
    <string name="ime_name">Gboard</string>
    <string name="string_0x7f140506">com.google.android.apps.inputmethod.hindi</string>
    <string name="string_0x7f140507">Zero-width non-joiner control character</string>
    <string name="string_0x7f140508">Swipe on space bar to accept</string>
    <string name="string_0x7f140509">Tap or swipe on the inline suggestion to accept</string>
    <string name="string_0x7f14050a">Tap or swipe to accept</string>
    <string name="string_0x7f14050b">Wrong. Please try again.</string>
    <string name="string_0x7f14050c">Insert text</string>
    <string name="string_0x7f140511">Edit</string>
    <string name="string_0x7f140512">Paste item</string>
    <string name="string_0x7f140513">Pin</string>
    <string name="string_0x7f140514">Unpin</string>
    <string name="string_0x7f140515">Tab</string>
    <string name="string_0x7f140516">ja_qwerty_enable_always_symbol_key=false</string>
    <string name="string_0x7f140517">Close button</string>
    <string name="string_0x7f140519">User dictionary of Google Japanese Input can be exported from &lt;a href=com.google.android.apps.inputmethod.japanese.userdictionary.UserDictionaryToolActivity://launch&gt;&lt;b&gt;HERE&lt;/b&gt;&lt;/a&gt;</string>
    <string name="string_0x7f14051a">ja-JP</string>
    <string name="string_0x7f14051b">Showing Japanese layout setup flow. Choose your typing layout for Hiragana.</string>
    <string name="string_0x7f14051c">Japanese layout setup flow. Choose your typing layout for Alphabet.</string>
    <string name="string_0x7f14051d">Japanese layout setup flow. Choose your typing layout for Hiragana.</string>
    <string name="string_0x7f14051e">com.google.android.inputmethod.japanese</string>
    <string name="string_0x7f140520">Choose your typing layout for Alphabet</string>
    <string name="string_0x7f140521">Japanese layout setup flow finished.</string>
    <string name="string_0x7f140522">Choose your typing layout for Hiragana</string>
    <string name="string_0x7f140523">Japanese layout setup flow skipped.</string>
    <string name="string_0x7f140524">Showing Japanese 12 keys keyboard.</string>
    <string name="string_0x7f140525">Alphabet keyboard.</string>
    <string name="string_0x7f140526">Usage dictionary icon</string>
    <string name="string_0x7f140527">Back or last page</string>
    <string name="string_0x7f140528">Proofread your message with a tap</string>
    <string name="string_0x7f140529">Fix it</string>
    <string name="string_0x7f14052a">More fixes</string>
    <string name="string_0x7f14052b">Close proofread</string>
    <string name="string_0x7f14052c">Close menu</string>
    <string name="string_0x7f14052d">Close Writing Tools</string>
    <string name="string_0x7f14052e">Use Gboard to proofread your text and correct spelling, grammar, and punctuation. Just tap to fix the error, or say “Fix it” when you’re using Assistant voice typing.\n\nThe text that’s proofread will be sent to Google and temporarily processed to create grammar and writing suggestions.\n\nYour use of the proofreading feature in Gboard is subject to the Generative AI Terms of Service. To learn how your data is handled, visit the\nGoogle Privacy Policy.</string>
    <string name="string_0x7f140530">Proofread with Gboard</string>
    <string name="string_0x7f140531">Go to Settings to hide writing tools while typing?</string>
    <string name="string_0x7f140532">The text that’s proofread and your feedback will be sent to Google and may be read by human reviewers to improve this feature and Google’s machine learning technologies. Do not send feedback if the text that’s proofread contains personal information that can be used to identify you or others.\n\nTo learn how your data is handled, visit the Google Privacy Policy.</string>
    <string name="string_0x7f140533">Send feedback?</string>
    <string name="string_0x7f140534">Nothing to suggest yet</string>
    <string name="string_0x7f140535">Unable to proofread</string>
    <string name="string_0x7f140536">Proofreading message…</string>
    <string name="string_0x7f140537">Proofread</string>
    <string name="string_0x7f140538">Select content to report</string>
    <string name="string_0x7f140539">Writing Tools</string>
    <string name="string_0x7f14053a">Correct typos, grammar, and punctuation with just a tap. See suggestions after you type a message.</string>
    <string name="string_0x7f14053b">Proofread your message</string>
    <string name="string_0x7f14053c">Menu</string>
    <string name="string_0x7f14053d">New! Proofread with on-device AI</string>
    <string name="string_0x7f14053e">Writing tools are ready to use</string>
    <string name="string_0x7f140541">PI</string>
    <string name="string_0x7f140542">Submit</string>
    <string name="string_0x7f140543">Dismiss popup menu</string>
    <string name="string_0x7f140544">How should this text change?</string>
    <string name="string_0x7f140545">What do you want to write?</string>
    <string name="string_0x7f140546">Edit</string>
    <string name="string_0x7f140547">Thinking for complex writing.\nGboard needs a bit more time to learn your writing style. Keep typing and check back soon!</string>
    <string name="string_0x7f140548">Can’t show suggestions for this. Try something else.</string>
    <string name="string_0x7f140549">Can’t connect to the server, try again later.</string>
    <string name="string_0x7f14054a">Can’t connect. Check your Wi-Fi or mobile network.</string>
    <string name="string_0x7f14054b">Use conversation history as context</string>
    <string name="string_0x7f14054c">Notice for calling AI models for Writing Tools.</string>
    <string name="string_0x7f14054d">With Google’s Private AI Compute, your data is encrypted and processed in a private, dedicated space on your device and in the cloud. No one can see your data, not even Google. Unless you share with Google or other apps, your info stays private. It can’t be traced back to you or accessed by anyone at Google. You can change this setting anytime. Writing tools use AI, so they may make mistakes.</string>
    <string name="string_0x7f14054e">Writing tools use Google Private AI Compute to process your input text. Your data is encrypted and processed in a private, dedicated space on your device and in the cloud. No one can see your data, not even Google. Unless you share with Google or other apps, your info stays private. Writing tools use AI, so they may make mistakes. Learn more</string>
    <string name="string_0x7f14054f">Personalized suggestions</string>
    <string name="string_0x7f140550">Off</string>
    <string name="string_0x7f140551">On</string>
    <string name="string_0x7f140552">Setting will apply for future responses</string>
    <string name="string_0x7f140553">Use screen context</string>
    <string name="string_0x7f140554">Screen context is unavailable at this time</string>
    <string name="string_0x7f140555">Screen context is unavailable for this app</string>
    <string name="string_0x7f140556">Personalized suggestions are unavailable at this time</string>
    <string name="string_0x7f140557">Personalized suggestions are unavailable for this app</string>
    <string name="string_0x7f140558">No content available</string>
    <string name="string_0x7f140559">Dismiss notice</string>
    <string name="string_0x7f14055a">Personalized</string>
    <string name="string_0x7f14055b">Retry</string>
    <string name="string_0x7f14055c">Something went wrong. Please try again.</string>
    <string name="string_0x7f14055e" formatted="false">Suggested instructions: %1$s</string>
    <string name="string_0x7f14055f" formatted="false">Draft saved for %d minutes</string>
    <string name="string_0x7f140560">Thinking for complex writing. Tuned for this chat.</string>
    <string name="string_0x7f140561">Your edits</string>
    <string name="string_0x7f140562">Your text</string>
    <string name="string_0x7f140563">- Open Writing Tools</string>
    <string name="string_0x7f140564">Get more writing help</string>
    <string name="string_0x7f140565">Something went wrong. Try speaking again.</string>
    <string name="string_0x7f140566">Can\'t start. Microphone in use.</string>
    <string name="string_0x7f140567">Can\'t support request. Learn more</string>
    <string name="string_0x7f140568">Couldn\'t catch that. Try again.</string>
    <string name="string_0x7f140569">Rambler feedback</string>
    <string name="string_0x7f14056a">Help improve Rambler by reporting quality issues or bugs</string>
    <string name="string_0x7f14056b">Can\'t connect. Retry offline.</string>
    <string name="string_0x7f14056c">Can\'t connect. Tap icon to retry.</string>
    <string name="string_0x7f14056d">Something went wrong. Try speaking again.</string>
    <string name="string_0x7f14056e">Offline mode lets you use voice typing even when there’s no internet connection, but you may get slightly different text.</string>
    <string name="string_0x7f14056f">OK</string>
    <string name="string_0x7f140570">Usage limit reached ⓘ︎</string>
    <string name="string_0x7f140571">Offline mode</string>
    <string name="string_0x7f140572">Offline mode ⓘ︎</string>
    <string name="string_0x7f140573">Something went wrong. Try again.</string>
    <string name="string_0x7f140574">J K L</string>
    <string name="string_0x7f140575">High</string>
    <string name="string_0x7f140576">Low</string>
    <string name="string_0x7f140577">Mid-high</string>
    <string name="string_0x7f140578">Mid-low</string>
    <string name="string_0x7f140579">Normal</string>
    <string name="string_0x7f14057a">Black Theme</string>
    <string name="string_0x7f14057b">Blue Theme</string>
    <string name="string_0x7f14057c">Blue Grey Theme</string>
    <string name="string_0x7f14057d">Brown Theme</string>
    <string name="string_0x7f14057e">Cyan Theme</string>
    <string name="string_0x7f14057f">Deep Purple Theme</string>
    <string name="string_0x7f140580">Green Theme</string>
    <string name="string_0x7f140581">Light Pink Theme</string>
    <string name="string_0x7f140582">Pink Theme</string>
    <string name="string_0x7f140583">Red Theme</string>
    <string name="string_0x7f140584">Sand Theme</string>
    <string name="string_0x7f140585">Teal Theme</string>
    <string name="string_0x7f140586">Google Dark Theme</string>
    <string name="string_0x7f140587">Google Light Theme</string>
    <string name="string_0x7f140588">Holo Blue Theme</string>
    <string name="string_0x7f140589">Holo White Theme</string>
    <string name="string_0x7f14058a">Material Dark Theme</string>
    <string name="string_0x7f14058b">Material Light Theme</string>
    <string name="string_0x7f14058c">ALT + </string>
    <string name="string_0x7f14058d">CTRL + </string>
    <string name="string_0x7f14058e">Press a switch combination to add or remove it from the list</string>
    <string name="string_0x7f14058f">Clear key assignment</string>
    <string name="string_0x7f140590">SHIFT + </string>
    <string name="string_0x7f140591">Symbols</string>
    <string name="string_0x7f140593" formatted="false">100%</string>
    <string name="string_0x7f140594" formatted="false">115%</string>
    <string name="string_0x7f140595" formatted="false">130%</string>
    <string name="string_0x7f140596" formatted="false">150%</string>
    <string name="string_0x7f140597" formatted="false">180%</string>
    <string name="string_0x7f140598" formatted="false">200%</string>
    <string name="string_0x7f140599" formatted="false">85%</string>
    <string name="string_0x7f14059a" formatted="false">%s hidden</string>
    <string name="string_0x7f14059c">Change keyboard size or position</string>
    <string name="string_0x7f14059f">accessory_symbol</string>
    <string name="string_0x7f1405a0">clipboard</string>
    <string name="string_0x7f1405a1">clipboard_add_entry</string>
    <string name="string_0x7f1405a2">smiley</string>
    <string name="string_0x7f1405a3">emoji_kitchen</string>
    <string name="string_0x7f1405a4">emoji_search_result</string>
    <string name="string_0x7f1405a5">emoticon</string>
    <string name="string_0x7f1405a6">expression_moment</string>
    <string name="string_0x7f1405a7">fast_access_bar</string>
    <string name="string_0x7f1405a8">free_cursor</string>
    <string name="string_0x7f1405a9">gif_search_result</string>
    <string name="string_0x7f1405aa">ocr_capture</string>
    <string name="string_0x7f1405ab">rich_symbol</string>
    <string name="string_0x7f1405ac">sticker_search_result</string>
    <string name="string_0x7f1405ad">text_editing</string>
    <string name="string_0x7f1405ae" formatted="false">%s</string>
    <string name="string_0x7f1405af" formatted="false">%s keyboard</string>
    <string name="string_0x7f1405b0" formatted="false">%s keyboard hidden</string>
    <string name="string_0x7f1405b1">Capitalize words, Sentence case</string>
    <string name="string_0x7f1405b2">Word filter, Safe search, Bad words</string>
    <string name="string_0x7f1405b3">Revert autocorrect, Backspace undo, Fix autocorrect</string>
    <string name="string_0x7f1405b4">PK suggestions, Hardware keyboard suggestions</string>
    <string name="string_0x7f1405b5">Copy paste chips, Clipboard suggestions, Paste from clipboard</string>
    <string name="string_0x7f1405b6">Double tap period, Spacebar period</string>
    <string name="string_0x7f1405b7">Emoji prediction</string>
    <string name="string_0x7f1405b8">Emoji Kitchen, Mix emoji, Combine emoji</string>
    <string name="string_0x7f1405b9">Emoji suggestions, Text to emoji</string>
    <string name="string_0x7f1405ba">Assistant voice typing, NGA, Smart dictation</string>
    <string name="string_0x7f1405bb">Voice punctuation, Automatic periods</string>
    <string name="string_0x7f1405bc">Emoji bar, Quick emoji row</string>
    <string name="string_0x7f1405bd">Swipe typing, Swype, Flow input, Slide typing</string>
    <string name="string_0x7f1405be">Grammar correction, Sentence correction, Blue underline</string>
    <string name="string_0x7f1405bf">Spell check, Underline errors, Misspelling, Red underline</string>
    <string name="string_0x7f1405c0">Numbers, Numeric keys, Top row</string>
    <string name="string_0x7f1405c1">Faster voice typing, Offline dictation, Local speech</string>
    <string name="string_0x7f1405c2">Character popup, Letter preview, Key pop-up</string>
    <string name="string_0x7f1405c3">Image paste, Copy images</string>
    <string name="string_0x7f1405c4">Gesture delete, Slide delete, Swipe delete</string>
    <string name="string_0x7f1405c5">Gesture cursor, Slide spacebar, Move cursor</string>
    <string name="string_0x7f1405c6">Key tap sound, Keyboard noise, Click sound</string>
    <string name="string_0x7f1405c7">Sticker suggestions</string>
    <string name="string_0x7f1405c8">Share usage, Statistics, Logging</string>
    <string name="string_0x7f1405c9">Haptic feedback, Key tap vibration, Haptics</string>
    <string name="string_0x7f1405ca">Share audio, Improve voice</string>
    <string name="string_0x7f1405cb">Dictation, Speech to text, Mic button</string>
    <string name="string_0x7f1405cc">Swipe trail, Gesture trace, Visual feedback</string>
    <string name="string_0x7f1405cd">Contact names, People names</string>
    <string name="string_0x7f1405ce">Proofread, Fix it, Writing helper, Check writing, GenAI</string>
    <string name="string_0x7f1405cf">Touch hold duration, Key press delay, Symbol delay</string>
    <string name="string_0x7f1405d0">Layout, Keyboard, Add layout, Add keyboard, Add language</string>
    <string name="string_0x7f1405d1">Autocorrect, Spell correction, Typing correction, Correct words</string>
    <string name="string_0x7f1405d2">Word suggestions, Predictive text</string>
    <string name="string_0x7f1405d3">Small keyboard, Resize keyboard, Left hand, Right hand</string>
    <string name="string_0x7f1405d4">Learn from typing, Typing history, Adaptive learning</string>
    <string name="string_0x7f1405d5">Delete data, Clear history, Reset Gboard</string>
    <string name="string_0x7f1405d6">Emoji button, Emoticon key</string>
    <string name="string_0x7f1405d7">Globe key, Change keyboard, Switch input</string>
    <string name="string_0x7f1405d8">App icon, Gboard icon, Hide icon</string>
    <string name="string_0x7f1405d9">PK toolbar, Accessory keyboard</string>
    <string name="string_0x7f1405da">Prediction bar, Candidate strip, Hide suggestions</string>
    <string name="string_0x7f1405db">Improve Gboard, Federated learning</string>
    <string name="string_0x7f1405dc">Advanced search</string>
    <string name="string_0x7f1405dd">Clear search</string>
    <string name="string_0x7f1405de">Quick Insert Editbox</string>
    <string name="string_0x7f1405df">Emoji</string>
    <string name="string_0x7f1405e0">GIF</string>
    <string name="string_0x7f1405e1">Sticker</string>
    <string name="string_0x7f1405e2">Assamese (InScript)</string>
    <string name="string_0x7f1405e4">Autofill</string>
    <string name="string_0x7f1405e5">Back</string>
    <string name="string_0x7f1405e6">ABC</string>
    <string name="string_0x7f1405f3">AÅB</string>
    <string name="string_0x7f1405f8">АБВ</string>
    <string name="string_0x7f1405fc">ABC</string>
    <string name="string_0x7f140601">ΑΒΓ</string>
    <string name="string_0x7f140606">ɑβɕ</string>
    <string name="string_0x7f140607">123</string>
    <string name="string_0x7f14062c">ABÇ</string>
    <string name="string_0x7f140631">Bengali (InScript)</string>
    <string name="string_0x7f140632">Bulgarian, Phonetic (Traditional)</string>
    <string name="string_0x7f140633">Clear</string>
    <string name="string_0x7f140634">Clipboard</string>
    <string name="string_0x7f140635">Standard keyboard</string>
    <string name="string_0x7f140637">Done</string>
    <string name="string_0x7f140638">.net,.org,.edu,.gov</string>
    <string name="string_0x7f140639">.jp,.com,.co.jp,.net,.ne.jp</string>
    <string name="string_0x7f14063a">.kr,.co.kr,.net,.org,.gov</string>
    <string name="string_0x7f14063b">.cn,.net,.org,.edu,.gov</string>
    <string name="string_0x7f14063c">.hk,.net,.org,.edu,.gov</string>
    <string name="string_0x7f14063d">.tw,.net,.org,.edu,.gov</string>
    <string name="string_0x7f14063f">English (India)</string>
    <string name="string_0x7f140640">Feedback</string>
    <string name="string_0x7f140641">Floating</string>
    <string name="string_0x7f140642">French (BÉPO)</string>
    <string name="string_0x7f140644">Gujarati</string>
    <string name="string_0x7f140645">Hide clipboard</string>
    <string name="string_0x7f140646">Hide translate</string>
    <string name="string_0x7f140647">Hindi (InScript)</string>
    <string name="string_0x7f140649">Proofread</string>
    <string name="string_0x7f14064a">Kannada</string>
    <string name="string_0x7f14064b">Kazakh</string>
    <string name="string_0x7f14064c">Mode</string>
    <string name="string_0x7f14064d">Resize</string>
    <string name="string_0x7f14064e">Size</string>
    <string name="string_0x7f14064f">Kurdish</string>
    <string name="string_0x7f140650">Next language</string>
    <string name="string_0x7f140651">Malayalam</string>
    <string name="string_0x7f140652">Marathi</string>
    <string name="string_0x7f140653">Write with your voice</string>
    <string name="string_0x7f140654">Montenegrin (Cyrillic)</string>
    <string name="string_0x7f140655">Montenegrin (Latin)</string>
    <string name="string_0x7f140656">Nepali (Traditional)</string>
    <string name="string_0x7f140657">Odia</string>
    <string name="string_0x7f140658">One-handed</string>
    <string name="string_0x7f140659">Pause</string>
    <string name="string_0x7f14065a" formatted="false">, ? ! # ) ( / ; \' @ : - \" + % &amp;</string>
    <string name="string_0x7f14065b" formatted="false">Allow suggestions from your %1$s?</string>
    <string name="string_0x7f14065c">Show keyboard shortcuts</string>
    <string name="string_0x7f14065d">Proofread</string>
    <string name="string_0x7f14065e">Punjabi</string>
    <string name="string_0x7f14065f">Remove suggestion</string>
    <string name="string_0x7f140660">Reset</string>
    <string name="string_0x7f140661">Romanian</string>
    <string name="string_0x7f140662">.com,.net,.org,.edu,.gov</string>
    <string name="string_0x7f140663">.jp,.com,.co.jp,.net,.ne.jp</string>
    <string name="string_0x7f140664">.com,.kr,.co.kr,.net,.org,.gov</string>
    <string name="string_0x7f140665">.com,.cn,.net,.org,.edu,.gov</string>
    <string name="string_0x7f140666">.com,.hk,.net,.org,.edu,.gov</string>
    <string name="string_0x7f140667">.com,.tw,.net,.org,.edu,.gov</string>
    <string name="string_0x7f140668">Serbian (Cyrillic)</string>
    <string name="string_0x7f140669">Serbian (Latin)</string>
    <string name="string_0x7f14066a">Share Gboard</string>
    <string name="string_0x7f14066b">Show clipboard</string>
    <string name="string_0x7f14066c">Show translate</string>
    <string name="string_0x7f14066d">Sign-to-text</string>
    <string name="string_0x7f14066e">Sinhala</string>
    <string name="string_0x7f140672">English</string>
    <string name="string_0x7f14067b">${variant}</string>
    <string name="string_0x7f140680">Split keyboard</string>
    <string name="string_0x7f140681">Start sign-to-text</string>
    <string name="string_0x7f140682">Stop sign-to-text</string>
    <string name="string_0x7f140683">Quick Insert</string>
    <string name="string_0x7f140684">Search all</string>
    <string name="string_0x7f140685">Loading…</string>
    <string name="string_0x7f140686">Suggested</string>
    <string name="string_0x7f140687">Checking for more suggestions…</string>
    <string name="string_0x7f140688">Switch to horizontal toolbar</string>
    <string name="string_0x7f140689">!?#</string>
    <string name="string_0x7f14068a">Switch to vertical toolbar</string>
    <string name="string_0x7f14068b">Tamil</string>
    <string name="string_0x7f14068c">Telugu</string>
    <string name="string_0x7f14068d">Text editing</string>
    <string name="string_0x7f14068e">Text editing</string>
    <string name="string_0x7f14068f">Thai (Kedmanee)</string>
    <string name="string_0x7f140690">Thai (Pattachote)</string>
    <string name="string_0x7f140691">Theme</string>
    <string name="string_0x7f140692">Translate</string>
    <string name="string_0x7f140693">Hide undo chips</string>
    <string name="string_0x7f140694">Urdu</string>
    <string name="string_0x7f140695">Voice</string>
    <string name="string_0x7f140696">Wait</string>
    <string name="string_0x7f140697">Hide on-screen keyboard</string>
    <string name="string_0x7f140698">Show on-screen keyboard</string>
    <string name="string_0x7f140699">Show symbols keyboard</string>
    <string name="string_0x7f14069a">Hide symbols keyboard</string>
    <string name="string_0x7f14069b">Try handwriting demo</string>
    <string name="string_0x7f14069c">Japanese language pack is not downloaded yet</string>
    <string name="string_0x7f14069d">Suggested language</string>
    <string name="string_0x7f14069e">More languages</string>
    <string name="string_0x7f14069f">language_settings_key</string>
    <string name="string_0x7f1406a0">Physical keyboard settings</string>
    <string name="string_0x7f1406a1">Assyrian</string>
    <string name="string_0x7f1406a2">Arabic</string>
    <string name="string_0x7f1406a3">Balinese</string>
    <string name="string_0x7f1406a4">Bench</string>
    <string name="string_0x7f1406a5">Tamazight</string>
    <string name="string_0x7f1406a6">Bagri</string>
    <string name="string_0x7f1406a7">Bhili</string>
    <string name="string_0x7f1406a8">Tai Dam</string>
    <string name="string_0x7f1406a9">Bangla</string>
    <string name="string_0x7f1406aa">Brahui</string>
    <string name="string_0x7f1406ab">Bodo</string>
    <string name="string_0x7f1406ac">Batak Mandailing</string>
    <string name="string_0x7f1406ad">Batak Simalungun</string>
    <string name="string_0x7f1406ae">Buginese</string>
    <string name="string_0x7f1406af">Cherokee</string>
    <string name="string_0x7f1406b0">Western Cham</string>
    <string name="string_0x7f1406b1">Chokwe</string>
    <string name="string_0x7f1406b2">Eastern Cham</string>
    <string name="string_0x7f1406b3">Dogri</string>
    <string name="string_0x7f1406b4">Jula</string>
    <string name="string_0x7f1406b5">Fula</string>
    <string name="string_0x7f1406b6">Gagauz</string>
    <string name="string_0x7f1406b7">Gujari</string>
    <string name="string_0x7f1406b8">Gondi</string>
    <string name="string_0x7f1406b9">Garo</string>
    <string name="string_0x7f1406ba">Hadiyya</string>
    <string name="string_0x7f1406bb">Fiji Hindi</string>
    <string name="string_0x7f1406bc">Halbi</string>
    <string name="string_0x7f1406bd">Nuosu</string>
    <string name="string_0x7f1406be">Javanese</string>
    <string name="string_0x7f1406bf">Georgian</string>
    <string name="string_0x7f1406c0">Khorasani Turkic</string>
    <string name="string_0x7f1406c1">Konkani</string>
    <string name="string_0x7f1406c2">Kurukh</string>
    <string name="string_0x7f1406c3">Kambaata</string>
    <string name="string_0x7f1406c4">Lepcha</string>
    <string name="string_0x7f1406c5">Lezgian</string>
    <string name="string_0x7f1406c6">Limbu</string>
    <string name="string_0x7f1406c7">Lambadi</string>
    <string name="string_0x7f1406c8">Lingala</string>
    <string name="string_0x7f1406c9">Makassarese</string>
    <string name="string_0x7f1406ca">Maba</string>
    <string name="string_0x7f1406cb">Manipuri</string>
    <string name="string_0x7f1406cc">Southern Min</string>
    <string name="string_0x7f1406cd">Norman</string>
    <string name="string_0x7f1406ce">Ojibwe</string>
    <string name="string_0x7f1406cf">Rangpuri</string>
    <string name="string_0x7f1406d0">Balkan Romani</string>
    <string name="string_0x7f1406d1">Vlax Romani</string>
    <string name="string_0x7f1406d2">Sasak</string>
    <string name="string_0x7f1406d3">Santali</string>
    <string name="string_0x7f1406d4">Saraiki</string>
    <string name="string_0x7f1406d5">Silt\'e</string>
    <string name="string_0x7f1406d6">Sundanese</string>
    <string name="string_0x7f1406d7">Sylheti</string>
    <string name="string_0x7f1406d8">Tigrinya</string>
    <string name="string_0x7f1406d9">Talysh</string>
    <string name="string_0x7f1406da">Kok Borok</string>
    <string name="string_0x7f1406db">Mundari</string>
    <string name="string_0x7f1406dc">Uzbek</string>
    <string name="string_0x7f1406dd">Vasavi</string>
    <string name="string_0x7f1406de">Chinese (Simplified)</string>
    <string name="string_0x7f1406df">Cantonese</string>
    <string name="string_0x7f1406e0">Chinese (Traditional)</string>
    <string name="string_0x7f1406e1">Alphabet</string>
    <string name="string_0x7f1406e2">The default width of the input area in dp for the split keyboard on large tablets, excluding the middle blank space. Increasing this width reduces the width of the middle blank space, and vice versa. If the specified width is too large, the keyboard will fall back to normal mode.</string>
    <string name="string_0x7f1406e3">[Large tablet] Default input area width of split keyboard (in dp)</string>
    <string name="string_0x7f1406e4">Auto-capitalization on physical keyboard</string>
    <string name="string_0x7f1406e5">More features opened</string>
    <string name="string_0x7f1406e6" formatted="false">%s opened</string>
    <string name="string_0x7f1406e7" formatted="false">settings menu on left, %s on right</string>
    <string name="string_0x7f1406e8">layout_ar_transliteration=false</string>
    <string name="string_0x7f1406e9">layout_kk_arab=false</string>
    <string name="string_0x7f1406ea">All voice commands</string>
    <string name="string_0x7f1406eb">Detailed edits</string>
    <string name="string_0x7f1406ec">Rewrite</string>
    <string name="string_0x7f1406ed">Capitalize a word</string>
    <string name="string_0x7f1406ee">Capitalize &lt;b&gt;Saturday&lt;/b&gt;</string>
    <string name="string_0x7f1406ef">Rewrites the message in a friendly tone</string>
    <string name="string_0x7f1406f0">Replace a word in a sentence</string>
    <string name="string_0x7f1406f1">Change &lt;b&gt;big&lt;/b&gt; to &lt;b&gt;small&lt;/b&gt;</string>
    <string name="string_0x7f1406f2">Rewrites the message to be longer, with added details</string>
    <string name="string_0x7f1406f3">Adds or replaces some words with emoji</string>
    <string name="string_0x7f1406f4">Rewrites the message in a professional tone</string>
    <string name="string_0x7f1406f5">Add a word after another word</string>
    <string name="string_0x7f1406f6">Insert &lt;b&gt;day&lt;/b&gt; after &lt;b&gt;rainy&lt;/b&gt;</string>
    <string name="string_0x7f1406f7">Add a word before another word</string>
    <string name="string_0x7f1406f8">Insert &lt;b&gt;red&lt;/b&gt; before &lt;b&gt;car&lt;/b&gt;</string>
    <string name="string_0x7f1406f9">Remove a word in a sentence</string>
    <string name="string_0x7f1406fa">Remove &lt;b&gt;city&lt;/b&gt;</string>
    <string name="string_0x7f1406fb">Rewrites the message clearly using different words and phrasing</string>
    <string name="string_0x7f1406fc">Replace a word in a sentence</string>
    <string name="string_0x7f1406fd">Replace &lt;b&gt;sad&lt;/b&gt; with &lt;b&gt;happy&lt;/b&gt;</string>
    <string name="string_0x7f1406fe">Rewrites the message to be more concise</string>
    <string name="string_0x7f1406ff">Change the spelling of a word by saying it one letter at a time</string>
    <string name="string_0x7f140700">Spell &lt;b&gt;there&lt;/b&gt; as &lt;b&gt;t-h-e-i-r&lt;/b&gt;</string>
    <string name="string_0x7f140701">All commands</string>
    <string name="string_0x7f140702">All voice commands</string>
    <string name="string_0x7f140704">Cursor left</string>
    <string name="string_0x7f140705">Left arrow</string>
    <string name="string_0x7f140706">Left black square bracket</string>
    <string name="string_0x7f140707">Left double quotation mark</string>
    <string name="string_0x7f140708">Switch to left handed keyboard</string>
    <string name="string_0x7f140709">left handed keyboard</string>
    <string name="string_0x7f14070a">Left-handed</string>
    <string name="string_0x7f14070b">Left hexagon bracket</string>
    <string name="string_0x7f14070c">Left parenthesis</string>
    <string name="string_0x7f14070d">Left single quotation mark</string>
    <string name="string_0x7f14070e">Left square bracket</string>
    <string name="string_0x7f14070f">Left vertical double quotation mark</string>
    <string name="string_0x7f140710">Left vertical single quotation mark</string>
    <string name="string_0x7f140711">Less than or equal to</string>
    <string name="string_0x7f140712">Letter keyboard</string>
    <string name="string_0x7f140714">Loading results</string>
    <string name="string_0x7f140716">Local image</string>
    <string name="string_0x7f140717">images</string>
    <string name="string_0x7f140718">screenshots</string>
    <string name="string_0x7f140719">Location</string>
    <string name="string_0x7f14071b">Loading</string>
    <string name="string_0x7f14071e">sans-serif-medium</string>
    <string name="string_0x7f14071f">sans-serif</string>
    <string name="string_0x7f140720">sans-serif-medium</string>
    <string name="string_0x7f140721">sans-serif</string>
    <string name="string_0x7f140722">path(M 0,0 C 0.05, 0, 0.133333, 0.06, 0.166666, 0.4 C 0.208333, 0.82, 0.25, 1, 1, 1)</string>
    <string name="string_0x7f140725">M 0,0 C 0.05, 0, 0.133333, 0.06, 0.166666, 0.4 C 0.208333, 0.82, 0.25, 1, 1, 1</string>
    <string name="string_0x7f140727">cubic-bezier(0.4, 0, 1, 1)</string>
    <string name="string_0x7f140728">cubic-bezier(0, 0, 0.2, 1)</string>
    <string name="string_0x7f140729">cubic-bezier(0, 0, 1, 1)</string>
    <string name="string_0x7f14072a">cubic-bezier(0.2, 0, 0, 1)</string>
    <string name="string_0x7f140776">mail dot</string>
    <string name="string_0x7f140777">learn more</string>
    <string name="string_0x7f140778">Unavailable</string>
    <string name="string_0x7f140779">:</string>
    <string name="string_0x7f140780">cubic-bezier(0.4, 0.0, 1.0, 1.0)</string>
    <string name="string_0x7f140781">cubic-bezier(0.0, 0.0, 0.2, 1.0)</string>
    <string name="string_0x7f140782">path(M 0,0 C 0.05, 0, 0.133333, 0.06, 0.166666, 0.4 C 0.208333, 0.82, 0.25, 1, 1, 1)</string>
    <string name="string_0x7f140783">cubic-bezier(0.0, 0.0, 1.0, 1.0)</string>
    <string name="string_0x7f140784">cubic-bezier(0.4, 0.0, 0.2, 1.0)</string>
    <string name="string_0x7f140785">Range end</string>
    <string name="string_0x7f140786">Range start</string>
    <string name="string_0x7f140787">Value</string>
    <string name="string_0x7f140797">Downloads</string>
    <string name="string_0x7f140798">Updating your typing experience</string>
    <string name="string_0x7f14079d">Play or pause media</string>
    <string name="string_0x7f14079e" formatted="false">More options for %1$s</string>
    <string name="string_0x7f14079f">Try the full keyboard</string>
    <string name="string_0x7f1407a0">Middle dot</string>
    <string name="string_0x7f1407a1">You\'re ready to start using Gboard with these languages:</string>
    <string name="string_0x7f1407a2">Dash</string>
    <string name="string_0x7f1407a3">M N O</string>
    <string name="string_0x7f1407a5">More candidates</string>
    <string name="string_0x7f1407a6">More symbols mode</string>
    <string name="string_0x7f1407a7">More than or equal to</string>
    <string name="string_0x7f1407a8">Show morse hint card</string>
    <string name="string_0x7f1407a9">Hide morse hint card</string>
    <string name="string_0x7f1407aa">Morse hint card shown</string>
    <string name="string_0x7f1407ab">Move keyboard position</string>
    <string name="string_0x7f1407af">Overflow menu</string>
    <string name="string_0x7f1407b0">Close</string>
    <string name="string_0x7f1407b1">M14,18.2 11.4,15.6 10,17 14,21 22,13 20.6,11.6z</string>
    <string name="string_0x7f1407b2">icon</string>
    <string name="string_0x7f1407b3">M13.4,15 11,15 11,17 13.4,17 21,17 21,15z</string>
    <string name="string_0x7f1407b4">icon path</string>
    <string name="string_0x7f1407b5">M23,7H9C7.9,7,7,7.9,7,9v14c0,1.1,0.9,2,2,2h14c1.1,0,2-0.9,2-2V9C25,7.9,24.1,7,23,7z</string>
    <string name="string_0x7f1407b6">button</string>
    <string name="string_0x7f1407b7">button path</string>
    <string name="string_0x7f1407b8">M23,7H9C7.9,7,7,7.9,7,9v14c0,1.1,0.9,2,2,2h14c1.1,0,2-0.9,2-2V9C25,7.9,24.1,7,23,7z M23,23H9V9h14V23z</string>
    <string name="string_0x7f1407b9">Checked</string>
    <string name="string_0x7f1407ba">Partially checked</string>
    <string name="string_0x7f1407bb">Not checked</string>
    <string name="string_0x7f1407ea">circle_group</string>
    <string name="string_0x7f1407eb">M4,16 A12,12 0 0,1 16,4 H16 A12,12 0 0,1 16,28 H16 A12,12 0 0,1 4,16</string>
    <string name="string_0x7f1407ec">M0,16 A11,11 0 0,1 11,5 H21 A11,11 0 0,1 21,27 H11 A11,11 0 0,1 0,16</string>
    <string name="string_0x7f1407ed">circle</string>
    <string name="string_0x7f1407ee">M2,16 A14,14 0 0,1 16,2 H16 A14,14 0 0,1 16,30 H16 A14,14 0 0,1 2,16</string>
    <string name="string_0x7f1407ef">M8,16 A8,8 0 0,1 16,8 H16 A8,8 0 0,1 16,24 H16 A8,8 0 0,1 8,16</string>
    <string name="string_0x7f1407f0">M1,16 A15,15 0 0,1 16,1 H36 A15,15 0 0,1 36,31 H16 A15,15 0 0,1 1,16</string>
    <string name="string_0x7f1407f1">M0,16 A16,16 0 0,1 16,0 H36 A16,16 0 0,1 36,32 H16 A16,16 0 0,1 0,16</string>
    <string name="string_0x7f1407f4">Sticker from Pixel Studio</string>
    <string name="string_0x7f1407f5">Tab</string>
    <string name="string_0x7f1407f8">com.google.android.apps.inputmethod.libs.expression.navbar.NavbarFabBehavior</string>
    <string name="string_0x7f1407f9">Scroll navigation bar to the left.</string>
    <string name="string_0x7f1407fa">Scroll navigation bar to the right.</string>
    <string name="string_0x7f1407fc">Previous</string>
    <string name="string_0x7f1407fe">network not available</string>
    <string name="string_0x7f1407ff">New languages installation are completed, please tap the globe key to switch languages.</string>
    <string name="string_0x7f140800">here</string>
    <string name="string_0x7f140801" formatted="false">%1$s Tap the globe key to switch languages or tap %2$s to add more.</string>
    <string name="string_0x7f140802" formatted="false">%1$s, etc. are now installed.</string>
    <string name="string_0x7f140803" formatted="false">%1$s Tap the language key to switch.</string>
    <string name="string_0x7f140804">news dot</string>
    <string name="string_0x7f140805">Next emoji suggestion.</string>
    <string name="string_0x7f140806">Next language</string>
    <string name="string_0x7f140807">Text to speech has failed</string>
    <string name="string_0x7f140808" formatted="false">%s</string>
    <string name="string_0x7f140809">Applying edits…</string>
    <string name="string_0x7f14080a">Learn more</string>
    <string name="string_0x7f14080b">VOICE_WRITING_TOOLS_REPORTING_BUTTON_ID</string>
    <string name="string_0x7f14080c">Open menu for reporting Writing Tools results</string>
    <string name="string_0x7f14080d">Custom</string>
    <string name="string_0x7f14080e">Default</string>
    <string name="string_0x7f14080f">Initials</string>
    <string name="string_0x7f140810">Maiden Name</string>
    <string name="string_0x7f140811">Other Name</string>
    <string name="string_0x7f140812">Short Name</string>
    <string name="string_0x7f140813">No application found to handle the action</string>
    <string name="string_0x7f140814">Your writing already has a good amount of detail</string>
    <string name="string_0x7f140815">Your text already works best without adding emojis</string>
    <string name="string_0x7f140816">You already have a friendly tone</string>
    <string name="string_0x7f140817">Your text looks good</string>
    <string name="string_0x7f140818">Your tone already sounds professional</string>
    <string name="string_0x7f140819">Your wording already looks great</string>
    <string name="string_0x7f14081a">Your text is already very short</string>
    <string name="string_0x7f14081b">All set! Your message has been proofread.</string>
    <string name="string_0x7f14081c">No emoji found</string>
    <string name="string_0x7f14081d">No GIFs found</string>
    <string name="string_0x7f14081e">No keys assigned</string>
    <string name="string_0x7f14081f">Can’t find any suggestions.\n Check back as suggestions keep improving.</string>
    <string name="string_0x7f140820">No suggestions available</string>
    <string name="string_0x7f140821">Can’t use this tool right now. Try again later.</string>
    <string name="string_0x7f140822">No results</string>
    <string name="string_0x7f140823">no results</string>
    <string name="string_0x7f140824">No results found</string>
    <string name="string_0x7f140825">Nothing to see here</string>
    <string name="string_0x7f140826">Try a different option to create a new emoji</string>
    <string name="string_0x7f140827">No text detected</string>
    <string name="string_0x7f140828">No text to proofread</string>
    <string name="string_0x7f140829">No text to rewrite</string>
    <string name="string_0x7f14082b">normal keyboard</string>
    <string name="string_0x7f14082d">Not set</string>
    <string name="string_0x7f14082e">Current application</string>
    <string name="string_0x7f14082f">Added to dictionary</string>
    <string name="string_0x7f140830" formatted="false">%1$s does not support image pasting here</string>
    <string name="string_0x7f140831" formatted="false">Enjoy typing in %1$s?\n Share with others.</string>
    <string name="string_0x7f140832">Tap to enable contact suggestions.</string>
    <string name="string_0x7f140833">Number</string>
    <string name="string_0x7f140834">Number keyboard</string>
    <string name="string_0x7f140835">Numeric password keyboard</string>
    <string name="string_0x7f140836">Scan Text with OCR</string>
    <string name="string_0x7f140837">Insert</string>
    <string name="string_0x7f140838">Scan Text</string>
    <string name="string_0x7f140839">Set this string value for a specific display if this display is supposed to have a set of independent keyboard size and position data. (e.g. “custom_display_1”).</string>
    <string name="string_0x7f14083a">Customized display id</string>
    <string name="string_0x7f14083b">Faster voice typing has been installed (100MB) and now works offline. You can deactivate this from &lt;linkable&gt;Settings&gt;Voice Typing&lt;/linkable&gt;.</string>
    <string name="string_0x7f14083c">Faster voice typing has been installed (100MB) and now works offline. You can deactivate this from Settings.</string>
    <string name="string_0x7f14083d">A promo to let users know that a faster voice typing experience is now available for them.</string>
    <string name="string_0x7f14083e">On page 1</string>
    <string name="string_0x7f14083f">On page 2</string>
    <string name="string_0x7f140840">On page 3</string>
    <string name="string_0x7f140841">On page 4</string>
    <string name="string_0x7f140842" formatted="false">Remove duplicate %s key?</string>
    <string name="string_0x7f140843">One handed mode</string>
    <string name="string_0x7f140844">One-handed mode shrinks down your keyboard to let you easily type with one hand</string>
    <string name="string_0x7f140845">Enable one-handed mode?</string>
    <string name="string_0x7f140846">Off</string>
    <string name="string_0x7f140848">Open features menu</string>
    <string name="string_0x7f140849">Check out useful Gboard tools in the menu</string>
    <string name="string_0x7f14084a">Open Emoji Kitchen settings</string>
    <string name="string_0x7f14084b">More keyboard options opened</string>
    <string name="string_0x7f14084c">Alternatives are available</string>
    <string name="string_0x7f14084d">Split keyboard</string>
    <string name="string_0x7f14084e">More stylus options opened</string>
    <string name="string_0x7f14084f">More voice options opened</string>
    <string name="string_0x7f140850">Close more keyboard options</string>
    <string name="string_0x7f140851">Close more stylus options</string>
    <string name="string_0x7f140852">Close more voice options</string>
    <string name="string_0x7f140855">Organization</string>
    <string name="string_0x7f140857">Page down</string>
    <string name="string_0x7f140858">Page up</string>
    <string name="string_0x7f14085a">Password keyboard</string>
    <string name="string_0x7f14085b">password_number_row_setting_default_value=true</string>
    <string name="string_0x7f14085c">Show password</string>
    <string name="string_0x7f14085d">Pasted</string>
    <string name="string_0x7f14085e">M12,4.5C7,4.5 2.73,7.61 1,12c1.73,4.39 6,7.5 11,7.5s9.27,-3.11 11,-7.5c-1.73,-4.39 -6,-7.5 -11,-7.5zM12,17c-2.76,0 -5,-2.24 -5,-5s2.24,-5 5,-5 5,2.24 5,5 -2.24,5 -5,5zM12,9c-1.66,0 -3,1.34 -3,3s1.34,3 3,3 3,-1.34 3,-3 -1.34,-3 -3,-3z</string>
    <string name="string_0x7f14085f">M2,4.27 L19.73,22 L22.27,19.46 L4.54,1.73 L4.54,1 L23,1 L23,23 L1,23 L1,4.27 Z</string>
    <string name="string_0x7f140860">M2,4.27 L2,4.27 L4.54,1.73 L4.54,1.73 L4.54,1 L23,1 L23,23 L1,23 L1,4.27 Z</string>
    <string name="string_0x7f140861">M3.27,4.27 L19.74,20.74</string>
    <string name="string_0x7f140862">Pause voice typing</string>
    <string name="string_0x7f140863">Person</string>
    <string name="string_0x7f140864">specified file</string>
    <string name="string_0x7f140865">The shortcut cannot contain spaces</string>
    <string name="string_0x7f140866">Import file is empty</string>
    <string name="string_0x7f140867" formatted="false">Stopped import due to unsupported encoding found in %1$s, line %2$d.</string>
    <string name="string_0x7f140868">Import finished</string>
    <string name="string_0x7f140869" formatted="false">Stopped import due to a format error in %1$s, line %2$d.</string>
    <string name="string_0x7f14086a" formatted="false">Stopped import due to unsupported language tag in %1$s, line %2$d.</string>
    <string name="string_0x7f14086b" formatted="false">Stopped import due to unknown error in %1$s, line %2$d.</string>
    <string name="string_0x7f14086c" formatted="false">Stopped import due to unsupported dictionary version in %1$s, line %2$d.</string>
    <string name="string_0x7f14086d">All languages</string>
    <string name="string_0x7f14086e">Export</string>
    <string name="string_0x7f14086f">Import</string>
    <string name="string_0x7f140870">Part of speech:</string>
    <string name="string_0x7f140871">Optional shortcut</string>
    <string name="string_0x7f140872">Shortcut:</string>
    <string name="string_0x7f140873">Type a word</string>
    <string name="string_0x7f140874">You don\'t have any words in the personal dictionary. Tap \"+\" to add a word.</string>
    <string name="string_0x7f140875">Dial keyboard</string>
    <string name="string_0x7f140876">Phone number</string>
    <string name="string_0x7f140877">Dial keyboard</string>
    <string name="string_0x7f140879">Can not show keyboard shortcuts in this input field</string>
    <string name="string_0x7f14087b">To maximize the toolbar and &lt;b&gt;show suggestions&lt;/b&gt; while typing, open this menu</string>
    <string name="string_0x7f14087c" formatted="false">Changed the keyboard language to %s</string>
    <string name="string_0x7f14087d">Go to Settings</string>
    <string name="string_0x7f14087e">Turn on Accessibility layout now</string>
    <string name="string_0x7f14087f">Turn on now</string>
    <string name="string_0x7f140880">Turn on “Accessibility layout” in Gboard setting to get full physical keyboard functionality</string>
    <string name="string_0x7f140881">To use accessibility on-screen keyboard, first turn on Gboard.</string>
    <string name="string_0x7f140882">Turn on Gboard</string>
    <string name="string_0x7f140883">Set Gboard as your default keyboard to use this feature.</string>
    <string name="string_0x7f140884">Access keys and shortcuts without a physical keyboard. Turning on this feature will also add additional keys to some on-screen keyboard layouts when your device is in tablet mode.</string>
    <string name="string_0x7f140885">Access keys and shortcuts without a physical keyboard</string>
    <string name="string_0x7f140886">Accessibility on-screen keyboard</string>
    <string name="string_0x7f140887">Minimize toolbar and hide suggestions</string>
    <string name="string_0x7f140888">More keyboard options</string>
    <string name="string_0x7f140889">Plus</string>
    <string name="string_0x7f14088a">Learn more</string>
    <string name="string_0x7f14088b">For more info, contact your IT admin.</string>
    <string name="string_0x7f14088c">Your organization doesn’t allow you to open external apps.</string>
    <string name="string_0x7f14088d" formatted="false">Your organization doesn’t allow you to use \"%s\".</string>
    <string name="string_0x7f14088e" formatted="false">Your organization doesn’t allow you to change \"%s\".</string>
    <string name="string_0x7f14088f">Blocked by work policy</string>
    <string name="string_0x7f140890">Available alternatives</string>
    <string name="string_0x7f140891">P Q R S</string>
    <string name="string_0x7f140892">A string value to predefine device form factor to bypass the on-device detection logic.</string>
    <string name="string_0x7f140893">Device form factor</string>
    <string name="string_0x7f140894">cangjie_standard_standard</string>
    <string name="string_0x7f140895">cangjie_version_3</string>
    <string name="string_0x7f140896">pinyin_standard_jyutping</string>
    <string name="string_0x7f140897">right</string>
    <string name="string_0x7f140899">1000</string>
    <string name="string_0x7f14089a">1.0</string>
    <string name="string_0x7f14089b">1000</string>
    <string name="string_0x7f14089c">2500</string>
    <string name="string_0x7f14089d">checkmark</string>
    <string name="string_0x7f14089e">300</string>
    <string name="string_0x7f14089f">3000</string>
    <string name="string_0x7f1408a0">2000</string>
    <string name="string_0x7f1408a1">700</string>
    <string name="string_0x7f1408a2">1.0</string>
    <string name="string_0x7f1408a3">1.0</string>
    <string name="string_0x7f1408a5">2</string>
    <string name="string_0x7f1408a6">1000</string>
    <string name="string_0x7f1408a7">1000</string>
    <string name="string_0x7f1408a8">200</string>
    <string name="string_0x7f1408a9">500</string>
    <string name="string_0x7f1408ab">quanpin</string>
    <string name="string_0x7f1408ac">1</string>
    <string name="string_0x7f1408ad">1.0</string>
    <string name="string_0x7f1408ae">right</string>
    <string name="string_0x7f1408af">right</string>
    <string name="string_0x7f1408b0">Gboard default</string>
    <string name="string_0x7f1408b1">System default</string>
    <string name="string_0x7f1408b2">assets:theme_package_metadata_color_black.binarypb</string>
    <string name="string_0x7f1408b3">assets:theme_package_metadata_color_blue.binarypb</string>
    <string name="string_0x7f1408b4">assets:theme_package_metadata_color_blue_grey.binarypb</string>
    <string name="string_0x7f1408b5">assets:theme_package_metadata_color_brown.binarypb</string>
    <string name="string_0x7f1408b6">assets:theme_package_metadata_color_cyan.binarypb</string>
    <string name="string_0x7f1408b7">assets:theme_package_metadata_color_deep_purple.binarypb</string>
    <string name="string_0x7f1408b8">assets:theme_package_metadata_color_green.binarypb</string>
    <string name="string_0x7f1408b9">assets:theme_package_metadata_color_light_pink.binarypb</string>
    <string name="string_0x7f1408ba">assets:theme_package_metadata_color_pink.binarypb</string>
    <string name="string_0x7f1408bb">assets:theme_package_metadata_color_red.binarypb</string>
    <string name="string_0x7f1408bc">assets:theme_package_metadata_color_sand.binarypb</string>
    <string name="string_0x7f1408bd">assets:theme_package_metadata_color_teal.binarypb</string>
    <string name="string_0x7f1408be">silk:</string>
    <string name="string_0x7f1408bf">silk:dark</string>
    <string name="string_0x7f1408c0">silk:light</string>
    <string name="string_0x7f1408c1">assets:theme_package_metadata_google_blue_dark.binarypb</string>
    <string name="string_0x7f1408c2">assets:theme_package_metadata_google_blue_light.binarypb</string>
    <string name="string_0x7f1408c3">assets:theme_package_metadata_holo_blue.binarypb</string>
    <string name="string_0x7f1408c4">assets:theme_package_metadata_holo_white.binarypb</string>
    <string name="string_0x7f1408c5">silk:material3_dark</string>
    <string name="string_0x7f1408c6">silk:material3_light</string>
    <string name="string_0x7f1408c7">assets:theme_package_metadata_material_dark.binarypb</string>
    <string name="string_0x7f1408c8">assets:theme_package_metadata_material_light.binarypb</string>
    <string name="string_0x7f1408c9">system_auto:</string>
    <string name="string_0x7f1408ca">system_auto:dark</string>
    <string name="string_0x7f1408cb">system_auto:light</string>
    <string name="string_0x7f1408cc">2</string>
    <string name="string_0x7f1408cd">0</string>
    <string name="string_0x7f1408ce">quanpin</string>
    <string name="string_0x7f1408cf">1</string>
    <string name="string_0x7f1408d0">shuangpin_abc</string>
    <string name="string_0x7f1408d1">shuangpin_flypy</string>
    <string name="string_0x7f1408d2">shuangpin_jiajia</string>
    <string name="string_0x7f1408d3">shuangpin_ms</string>
    <string name="string_0x7f1408d4">shuangpin_ziguang</string>
    <string name="string_0x7f1408d5">shuangpin_ziranma</string>
    <string name="string_0x7f1408d6">false</string>
    <string name="string_0x7f1408d7">true</string>
    <string name="string_0x7f1408d8">access_point_on_power_key</string>
    <string name="string_0x7f1408d9">access_points_count_on_bar</string>
    <string name="string_0x7f1408da">access_points_showing_order</string>
    <string name="string_0x7f1408dc">pref_key_ad_backend_override</string>
    <string name="string_0x7f1408e0">enable_always_show_pk_toolbar_orientation_tooltip</string>
    <string name="string_0x7f1408e1">enable_always_show_dragging_toolbar_tooltip</string>
    <string name="string_0x7f1408e2">always_true</string>
    <string name="string_0x7f1408e3">android_account</string>
    <string name="string_0x7f1408e4">android_account_v2</string>
    <string name="string_0x7f1408e5">apostrophe_behavior_promo_result</string>
    <string name="string_0x7f1408e6">enable_auto_capitalization</string>
    <string name="string_0x7f1408e7">pref_key_auto_correction_levels_auto_correction</string>
    <string name="string_0x7f1408e8">pref_key_auto_correction_level_words_and_sentences</string>
    <string name="string_0x7f1408e9">enable_auto_language_switching</string>
    <string name="string_0x7f1408ea">enable_auto_space_smart_punctuation</string>
    <string name="string_0x7f1408eb">block_offensive_words</string>
    <string name="string_0x7f1408ec">cangjie_standard</string>
    <string name="string_0x7f1408ed">cangjie_version</string>
    <string name="string_0x7f1408ee">cangjie_version_zh_tw</string>
    <string name="string_0x7f1408ef">cantonese_romanization_scheme</string>
    <string name="string_0x7f1408f0">chinese_digits_mixed_input</string>
    <string name="string_0x7f1408f1">chinese_english_mixed_input</string>
    <string name="string_0x7f1408f2">chinese_english_mixed_input_zh_hk</string>
    <string name="string_0x7f1408f3">chinese_english_mixed_input_zh_tw</string>
    <string name="string_0x7f1408f5">pref_key_clear_agentic_dictation_onboarding_history</string>
    <string name="string_0x7f1408f6">pref_key_clear_agentic_dictation_promo_banner_history</string>
    <string name="string_0x7f1408f7">pref_key_clear_all_corrected_words</string>
    <string name="string_0x7f1408f9">clear_usage_store</string>
    <string name="string_0x7f1408fa">clipboard_first_shown_time</string>
    <string name="string_0x7f1408fb">clipboard_history_retention</string>
    <string name="string_0x7f1408fc">clipboard_last_clicked_chip_timestamp</string>
    <string name="string_0x7f1408fd">clipboard_latest_shown_time</string>
    <string name="string_0x7f1408fe">clipboard_opt_in</string>
    <string name="string_0x7f1408ff">clipboard_opt_in_dialog_shown</string>
    <string name="string_0x7f140900">clipboard_pinned_item_char_number</string>
    <string name="string_0x7f140901">clipboard_pinned_item_daily_log</string>
    <string name="string_0x7f140902">clipboard_pinned_item_word_number</string>
    <string name="string_0x7f140903">clipboard_unpinned_item_threshold_time</string>
    <string name="string_0x7f140904">config_theme</string>
    <string name="string_0x7f140905">pref_key_contacts_suggestion_notice_posted</string>
    <string name="string_0x7f140906">current_device_mode</string>
    <string name="string_0x7f140907">current_input_method_entry</string>
    <string name="string_0x7f140908">current_input_method_subtype</string>
    <string name="string_0x7f140909">customized_order_personalize_last_check_time</string>
    <string name="string_0x7f14090a">customized_order_personalize_last_checked_feature</string>
    <string name="string_0x7f14090b">split_keyboard_handedness</string>
    <string name="string_0x7f14090c">dictation_debug_audio_dump</string>
    <string name="string_0x7f14090d">dictation_share_debug_audio</string>
    <string name="string_0x7f14090e">dictation_type_jetson</string>
    <string name="string_0x7f14090f">dictation_type_traditional</string>
    <string name="string_0x7f140910">disable_stylus_toolbar</string>
    <string name="string_0x7f140911">enable_at_cursor_suggestions_for_pk</string>
    <string name="string_0x7f140912">enable_auto_paste_chips</string>
    <string name="string_0x7f140913">enable_auto_show_translate</string>
    <string name="string_0x7f140914">auto_space</string>
    <string name="string_0x7f140915">enable_auto_space_zh_hk</string>
    <string name="string_0x7f140916">enable_auto_space_zh_tw</string>
    <string name="string_0x7f140917">enable_auto_spacing</string>
    <string name="string_0x7f140918">enable_autospace_after_punctuation</string>
    <string name="string_0x7f140919">enable_battery_saver_theme</string>
    <string name="string_0x7f14091a">enable_chinese_inline_composing</string>
    <string name="string_0x7f14091b">enable_chinese_inline_composing_cn</string>
    <string name="string_0x7f14091c">Control whether Chinese (Simplified) characters are composed in the inline text field or in a separate floating view.</string>
    <string name="string_0x7f14091d">Enable Chinese (Simplified) inline composing</string>
    <string name="string_0x7f14091e">enable_chinese_inline_composing_hk</string>
    <string name="string_0x7f14091f">Control whether Cantonese characters are composed in the inline text field or in a separate floating view.</string>
    <string name="string_0x7f140920">Enable Cantonese inline composing</string>
    <string name="string_0x7f140921">enable_chinese_inline_composing_tw</string>
    <string name="string_0x7f140922">Control whether Chinese (Traditional) characters are composed in the inline text field or in a separate floating view.</string>
    <string name="string_0x7f140923">Enable Chinese (Traditional) inline composing</string>
    <string name="string_0x7f140924">pref_key_enable_conv2query</string>
    <string name="string_0x7f140925">enable_double_space_period</string>
    <string name="string_0x7f140926">enable_dynamic_diacritic_key</string>
    <string name="string_0x7f140927">enable_emoji_alt_physical_key</string>
    <string name="string_0x7f140928">pref_key_enable_emoji_suggestion</string>
    <string name="string_0x7f140929">enable_emoji_to_expression</string>
    <string name="string_0x7f14092a">enable_emojify</string>
    <string name="string_0x7f14092b">enable_enhanced_voice_typing</string>
    <string name="string_0x7f14092c">enable_enhanced_voice_typing_auto_punctuation</string>
    <string name="string_0x7f14092d">enable_enhanced_voice_typing_automatic_language_switching</string>
    <string name="string_0x7f14092e">enable_enhanced_voice_typing_speech_enhancement</string>
    <string name="string_0x7f14092f">enable_entity_extraction</string>
    <string name="string_0x7f140930">enable_fast_access_bar</string>
    <string name="string_0x7f140931">pref_enable_flick_symbols</string>
    <string name="string_0x7f140932">enable_free_cursor_by_long_press_space</string>
    <string name="string_0x7f140933">enable_gesture_auto_commit</string>
    <string name="string_0x7f140934">enable_gesture_auto_commit_zh_tw</string>
    <string name="string_0x7f140935">enable_gesture_input</string>
    <string name="string_0x7f140936">enable_global_direct_to_dictation</string>
    <string name="string_0x7f140937">pref_key_enable_grammar_checker</string>
    <string name="string_0x7f140938">enable_hybrid_handwriting_setting</string>
    <string name="string_0x7f140939">enable_incremental_gesture_input</string>
    <string name="string_0x7f14093a">enable_incremental_gesture_input_ko</string>
    <string name="string_0x7f14093b">enable_incremental_gesture_input_zh_tw</string>
    <string name="string_0x7f14093c">pref_key_enable_inline_suggestion</string>
    <string name="string_0x7f14093d">enable_iw_staggered_layout</string>
    <string name="string_0x7f14093e">enable_jetson</string>
    <string name="string_0x7f14093f">pref_key_enable_jetson_in_toolbar</string>
    <string name="string_0x7f140940">enable_key_border</string>
    <string name="string_0x7f140941">enable_llm_pc_flow_mode</string>
    <string name="string_0x7f140942">scribe_enable_low_latency_scroke</string>
    <string name="string_0x7f140943">enable_mark_misspelled_words</string>
    <string name="string_0x7f140944">enable_number_row</string>
    <string name="string_0x7f140945">enable_number_row_in_password</string>
    <string name="string_0x7f140946">enable_ondevice_voice</string>
    <string name="string_0x7f140947">enable_pk_simulator_setting</string>
    <string name="string_0x7f140948">enable_popup_on_keypress</string>
    <string name="string_0x7f140949">enable_right_alt_key_toggle_korean_english</string>
    <string name="string_0x7f14094a">enable_rounded_keys</string>
    <string name="string_0x7f14094b">enable_sc_tc_conversion</string>
    <string name="string_0x7f14094c">enable_sc_tc_conversion_zh_hk</string>
    <string name="string_0x7f14094d">enable_sc_tc_conversion_zh_tw</string>
    <string name="string_0x7f14094e">enable_screenshot_in_clipboard</string>
    <string name="string_0x7f14094f">enable_scribe</string>
    <string name="string_0x7f140950">enable_scribe_partial_commit</string>
    <string name="string_0x7f140951">enable_scrub_delete</string>
    <string name="string_0x7f140952">enable_scrub_move</string>
    <string name="string_0x7f140953">enable_secondary_digits</string>
    <string name="string_0x7f140954">enable_secondary_symbols</string>
    <string name="string_0x7f140955">enable_shift_key_toggle_chinese_english</string>
    <string name="string_0x7f140956">The default value of the preference to control whether the Shift key on physical keyboards can be used to toggle between Chinese and English.</string>
    <string name="string_0x7f140957">Enable the Shift key to toggle Chinese and English by default</string>
    <string name="string_0x7f140958">enable_shortcuts_dictionary</string>
    <string name="string_0x7f140959">pref_key_enable_show_cursoranchorinfo</string>
    <string name="string_0x7f14095a">enable_smart_reply</string>
    <string name="string_0x7f14095b">enable_softkey_debug</string>
    <string name="string_0x7f14095c">enable_sound_on_keypress</string>
    <string name="string_0x7f14095d">enable_sticker_predictions_while_typing</string>
    <string name="string_0x7f14095e">enable_user_metrics</string>
    <string name="string_0x7f14095f">enable_vibrate_on_keypress</string>
    <string name="string_0x7f140960">enable_voice_donation</string>
    <string name="string_0x7f140961">enable_voice_input</string>
    <string name="string_0x7f140962">enabled_ime_language_tags</string>
    <string name="string_0x7f140963">enabled_input_method_entries</string>
    <string name="string_0x7f140964">enabled_input_method_subtypes</string>
    <string name="string_0x7f140965">enhanced_voice_typing_prefer_detect_language</string>
    <string name="string_0x7f140966">float_keyboard_default</string>
    <string name="string_0x7f140967">desk_float_keyboard_default</string>
    <string name="string_0x7f140968">keyboard_mode_foldable_float_keyboard_default</string>
    <string name="string_0x7f140969">float_keyboard_in_freeform</string>
    <string name="string_0x7f14096a">float_keyboard_in_landscape</string>
    <string name="string_0x7f14096b">float_keyboard_in_multi_window</string>
    <string name="string_0x7f14096c">tablet_float_keyboard_default</string>
    <string name="string_0x7f14096d">floating_keyboard_mode_data</string>
    <string name="string_0x7f14096e">foldable_access_point_on_power_key</string>
    <string name="string_0x7f14096f">foldable_access_points_count_on_bar</string>
    <string name="string_0x7f140970">foldable_access_points_showing_order</string>
    <string name="string_0x7f140971">keyboard_mode_foldable_one_handed_mode</string>
    <string name="string_0x7f140972">fuzzy_pinyin</string>
    <string name="string_0x7f140973">fuzzy_pinyin_an_ang</string>
    <string name="string_0x7f140974">fuzzy_pinyin_c_ch</string>
    <string name="string_0x7f140975">fuzzy_pinyin_en_eng</string>
    <string name="string_0x7f140976">fuzzy_pinyin_f_h</string>
    <string name="string_0x7f140977">fuzzy_pinyin_ian_iang</string>
    <string name="string_0x7f140978">fuzzy_pinyin_in_ing</string>
    <string name="string_0x7f140979">fuzzy_pinyin_k_g</string>
    <string name="string_0x7f14097a">fuzzy_pinyin_l_n</string>
    <string name="string_0x7f14097b">fuzzy_pinyin_r_l</string>
    <string name="string_0x7f14097c">fuzzy_pinyin_s_sh</string>
    <string name="string_0x7f14097d">fuzzy_pinyin_uan_uang</string>
    <string name="string_0x7f14097e">fuzzy_pinyin_z_zh</string>
    <string name="string_0x7f14097f">fuzzy_pinyin_zh_hk</string>
    <string name="string_0x7f140980">pref_gesture_preview_trail</string>
    <string name="string_0x7f140981">handwriting_scrollout_delay</string>
    <string name="string_0x7f140982">handwriting_stroke_width_scale</string>
    <string name="string_0x7f140983">handwriting_timeout_ms</string>
    <string name="string_0x7f140984">has_migrate_foldable_access_point_on_power_key</string>
    <string name="string_0x7f140985">has_migrate_foldable_access_points_showing_order</string>
    <string name="string_0x7f140986">has_reorganized_access_points_order</string>
    <string name="string_0x7f140987">has_shown_super_insert_toast</string>
    <string name="string_0x7f140988">has_shown_voice_toolbar</string>
    <string name="string_0x7f140989">pref_key_has_user_tapped_rate_us</string>
    <string name="string_0x7f14098a">import_user_contacts</string>
    <string name="string_0x7f14098b">insert_mode_time_out</string>
    <string name="string_0x7f14098c">is_ios_switcher</string>
    <string name="string_0x7f14098d">japanese_12keys_flick_only</string>
    <string name="string_0x7f14098e">japanese_12keys_toggle_only</string>
    <string name="string_0x7f14098f">japanese_12keys_use_qwerty_layout_for_alphabet</string>
    <string name="string_0x7f140990">japanese_landscape_qwerty</string>
    <string name="string_0x7f140991">japanese_last_used_hiragana_alphabet_keyboard_type</string>
    <string name="string_0x7f140992">japanese_overlay_henkan_muhenkan_to_ime_on_off</string>
    <string name="string_0x7f140993">japanese_pk_kana_input</string>
    <string name="string_0x7f140994">japanese_space_character_form</string>
    <string name="string_0x7f140995">japanese_use_tri_state_mode</string>
    <string name="string_0x7f140996">pref_key_jarvis_by_word_revert</string>
    <string name="string_0x7f140997">pref_key_jarvis_eligible</string>
    <string name="string_0x7f140998">pref_key_jarvis_opt_in</string>
    <string name="string_0x7f140999">pref_key_jarvis_opt_in_shown</string>
    <string name="string_0x7f14099a">show_fix_it_button</string>
    <string name="string_0x7f14099c">pref_key_jetson_feedback</string>
    <string name="string_0x7f14099d">pref_key_jetson_finish_icon</string>
    <string name="string_0x7f14099e">key_long_press_delay</string>
    <string name="string_0x7f14099f">key_long_press_delay_for_a11y</string>
    <string name="string_0x7f1409a0">normal_keyboard_resize_keyboard_custom_body_height_ratio</string>
    <string name="string_0x7f1409a1">normal_desk__land_keyboard_resize_keyboard_custom_body_height_ratio</string>
    <string name="string_0x7f1409a2">floating_keyboard_resize_keyboard_custom_body_height_ratio</string>
    <string name="string_0x7f1409a3">floating_desk__land_keyboard_resize_keyboard_custom_body_height_ratio</string>
    <string name="string_0x7f1409a4">floating_keyboard_mode_foldable_keyboard_resize_keyboard_custom_body_height_ratio</string>
    <string name="string_0x7f1409a5">floating_keyboard_mode_foldable__land_keyboard_resize_keyboard_custom_body_height_ratio</string>
    <string name="string_0x7f1409a6">floating__land_keyboard_resize_keyboard_custom_body_height_ratio</string>
    <string name="string_0x7f1409a7">normal_keyboard_mode_foldable_keyboard_resize_keyboard_custom_body_height_ratio</string>
    <string name="string_0x7f1409a8">normal_keyboard_mode_foldable__land_keyboard_resize_keyboard_custom_body_height_ratio</string>
    <string name="string_0x7f1409a9">normal__land_keyboard_resize_keyboard_custom_body_height_ratio</string>
    <string name="string_0x7f1409aa">one_handed_mode_new_uikeyboard_resize_keyboard_custom_body_height_ratio</string>
    <string name="string_0x7f1409ab">one_handed_mode_keyboard_mode_foldable_new_uikeyboard_resize_keyboard_custom_body_height_ratio</string>
    <string name="string_0x7f1409ac">one_handed_mode_keyboard_mode_foldable__land_new_uikeyboard_resize_keyboard_custom_body_height_ratio</string>
    <string name="string_0x7f1409ad">split_keyboard_resize_keyboard_custom_body_height_ratio</string>
    <string name="string_0x7f1409ae">split_desk__land_keyboard_resize_keyboard_custom_body_height_ratio</string>
    <string name="string_0x7f1409af">split_keyboard_mode_foldable_keyboard_resize_keyboard_custom_body_height_ratio</string>
    <string name="string_0x7f1409b0">split_keyboard_mode_foldable__land_keyboard_resize_keyboard_custom_body_height_ratio</string>
    <string name="string_0x7f1409b1">split__land_keyboard_resize_keyboard_custom_body_height_ratio</string>
    <string name="string_0x7f1409b2">floating_keyboard_resize_keyboard_custom_body_size</string>
    <string name="string_0x7f1409b3">floating_desk__land_keyboard_resize_keyboard_custom_body_size</string>
    <string name="string_0x7f1409b4">floating_keyboard_mode_foldable_keyboard_resize_keyboard_custom_body_size</string>
    <string name="string_0x7f1409b5">floating_keyboard_mode_foldable__land_keyboard_resize_keyboard_custom_body_size</string>
    <string name="string_0x7f1409b6">floating__land_keyboard_resize_keyboard_custom_body_size</string>
    <string name="string_0x7f1409b7">one_handed_mode_new_uikeyboard_resize_keyboard_custom_body_size</string>
    <string name="string_0x7f1409b8">one_handed_mode_keyboard_mode_foldable_new_uikeyboard_resize_keyboard_custom_body_size</string>
    <string name="string_0x7f1409b9">one_handed_mode_keyboard_mode_foldable__land_new_uikeyboard_resize_keyboard_custom_body_size</string>
    <string name="string_0x7f1409ba">keyboard_emoji_scale_setting</string>
    <string name="string_0x7f1409bb">keyboard_font_size_setting</string>
    <string name="string_0x7f1409bc">keyboard_height_ratio</string>
    <string name="string_0x7f1409bd">normal_keyboard_resize_keyboard_left_margin_ratio</string>
    <string name="string_0x7f1409be">normal_desk__land_keyboard_resize_keyboard_left_margin_ratio</string>
    <string name="string_0x7f1409bf">floating_keyboard_resize_keyboard_left_margin_ratio</string>
    <string name="string_0x7f1409c0">floating_desk__land_keyboard_resize_keyboard_left_margin_ratio</string>
    <string name="string_0x7f1409c1">floating_keyboard_mode_foldable_keyboard_resize_keyboard_left_margin_ratio</string>
    <string name="string_0x7f1409c2">floating_keyboard_mode_foldable__land_keyboard_resize_keyboard_left_margin_ratio</string>
    <string name="string_0x7f1409c3">floating__land_keyboard_resize_keyboard_left_margin_ratio</string>
    <string name="string_0x7f1409c4">normal_keyboard_mode_foldable_keyboard_resize_keyboard_left_margin_ratio</string>
    <string name="string_0x7f1409c5">normal_keyboard_mode_foldable__land_keyboard_resize_keyboard_left_margin_ratio</string>
    <string name="string_0x7f1409c6">normal__land_keyboard_resize_keyboard_left_margin_ratio</string>
    <string name="string_0x7f1409c7">one_handed_mode_new_uikeyboard_resize_keyboard_left_margin_ratio</string>
    <string name="string_0x7f1409c8">one_handed_mode_keyboard_mode_foldable_new_uikeyboard_resize_keyboard_left_margin_ratio</string>
    <string name="string_0x7f1409c9">one_handed_mode_keyboard_mode_foldable__land_new_uikeyboard_resize_keyboard_left_margin_ratio</string>
    <string name="string_0x7f1409ca">split_keyboard_resize_keyboard_left_margin_ratio</string>
    <string name="string_0x7f1409cb">split_desk__land_keyboard_resize_keyboard_left_margin_ratio</string>
    <string name="string_0x7f1409cc">split_keyboard_mode_foldable_keyboard_resize_keyboard_left_margin_ratio</string>
    <string name="string_0x7f1409cd">split_keyboard_mode_foldable__land_keyboard_resize_keyboard_left_margin_ratio</string>
    <string name="string_0x7f1409ce">split__land_keyboard_resize_keyboard_left_margin_ratio</string>
    <string name="string_0x7f1409cf">keyboard_mode</string>
    <string name="string_0x7f1409d0">desk_keyboard_mode</string>
    <string name="string_0x7f1409d1">keyboard_mode_foldable_keyboard_mode</string>
    <string name="string_0x7f1409d2">keyboard_mode_landscape</string>
    <string name="string_0x7f1409d3">keyboard_mode_tablet_keyboard_mode</string>
    <string name="string_0x7f1409d4">normal_keyboard_resize_keyboard_padding_bottom</string>
    <string name="string_0x7f1409d5">normal_desk__land_keyboard_resize_keyboard_padding_bottom</string>
    <string name="string_0x7f1409d6">floating_keyboard_resize_keyboard_padding_bottom</string>
    <string name="string_0x7f1409d7">floating_desk__land_keyboard_resize_keyboard_padding_bottom</string>
    <string name="string_0x7f1409d8">floating_keyboard_mode_foldable_keyboard_resize_keyboard_padding_bottom</string>
    <string name="string_0x7f1409d9">floating_keyboard_mode_foldable__land_keyboard_resize_keyboard_padding_bottom</string>
    <string name="string_0x7f1409da">floating__land_keyboard_resize_keyboard_padding_bottom</string>
    <string name="string_0x7f1409db">normal_keyboard_mode_foldable_keyboard_resize_keyboard_padding_bottom</string>
    <string name="string_0x7f1409dc">normal_keyboard_mode_foldable__land_keyboard_resize_keyboard_padding_bottom</string>
    <string name="string_0x7f1409dd">normal__land_keyboard_resize_keyboard_padding_bottom</string>
    <string name="string_0x7f1409de">one_handed_mode_new_uikeyboard_resize_keyboard_padding_bottom</string>
    <string name="string_0x7f1409df">one_handed_mode_keyboard_mode_foldable_new_uikeyboard_resize_keyboard_padding_bottom</string>
    <string name="string_0x7f1409e0">one_handed_mode_keyboard_mode_foldable__land_new_uikeyboard_resize_keyboard_padding_bottom</string>
    <string name="string_0x7f1409e1">split_keyboard_resize_keyboard_padding_bottom</string>
    <string name="string_0x7f1409e2">split_desk__land_keyboard_resize_keyboard_padding_bottom</string>
    <string name="string_0x7f1409e3">split_keyboard_mode_foldable_keyboard_resize_keyboard_padding_bottom</string>
    <string name="string_0x7f1409e4">split_keyboard_mode_foldable__land_keyboard_resize_keyboard_padding_bottom</string>
    <string name="string_0x7f1409e5">split__land_keyboard_resize_keyboard_padding_bottom</string>
    <string name="string_0x7f1409e6">keyboard_slide_sensitivity_ratio</string>
    <string name="string_0x7f1409e7">additional_keyboard_theme</string>
    <string name="string_0x7f1409e8">normal_keyboard_resize_keyboard_width_ratio</string>
    <string name="string_0x7f1409e9">normal_desk__land_keyboard_resize_keyboard_width_ratio</string>
    <string name="string_0x7f1409ea">floating_keyboard_resize_keyboard_width_ratio</string>
    <string name="string_0x7f1409eb">floating_desk__land_keyboard_resize_keyboard_width_ratio</string>
    <string name="string_0x7f1409ec">floating_keyboard_mode_foldable_keyboard_resize_keyboard_width_ratio</string>
    <string name="string_0x7f1409ed">floating_keyboard_mode_foldable__land_keyboard_resize_keyboard_width_ratio</string>
    <string name="string_0x7f1409ee">floating__land_keyboard_resize_keyboard_width_ratio</string>
    <string name="string_0x7f1409ef">normal_keyboard_mode_foldable_keyboard_resize_keyboard_width_ratio</string>
    <string name="string_0x7f1409f0">normal_keyboard_mode_foldable__land_keyboard_resize_keyboard_width_ratio</string>
    <string name="string_0x7f1409f1">normal__land_keyboard_resize_keyboard_width_ratio</string>
    <string name="string_0x7f1409f2">one_handed_mode_new_uikeyboard_resize_keyboard_width_ratio</string>
    <string name="string_0x7f1409f3">one_handed_mode_keyboard_mode_foldable_new_uikeyboard_resize_keyboard_width_ratio</string>
    <string name="string_0x7f1409f4">one_handed_mode_keyboard_mode_foldable__land_new_uikeyboard_resize_keyboard_width_ratio</string>
    <string name="string_0x7f1409f5">one_handed_mode__land_new_uikeyboard_resize_keyboard_width_ratio</string>
    <string name="string_0x7f1409f6">split_keyboard_resize_keyboard_width_ratio</string>
    <string name="string_0x7f1409f7">split_desk__land_keyboard_resize_keyboard_width_ratio</string>
    <string name="string_0x7f1409f8">split_keyboard_mode_foldable_keyboard_resize_keyboard_width_ratio</string>
    <string name="string_0x7f1409f9">split_keyboard_mode_foldable__land_keyboard_resize_keyboard_width_ratio</string>
    <string name="string_0x7f1409fa">split__land_keyboard_resize_keyboard_width_ratio</string>
    <string name="string_0x7f1409fb">korean_10key_timeout_milliseconds</string>
    <string name="string_0x7f1409fc">autocorrect_consonant_conflict</string>
    <string name="string_0x7f1409fe">last_stylus_active_timestamp_ms</string>
    <string name="string_0x7f1409ff">last_stylus_disconnect_timestamp_ms</string>
    <string name="string_0x7f140a00">last_voice_dictate_time</string>
    <string name="string_0x7f140a01">last_voice_toolbar_dictate_time</string>
    <string name="string_0x7f140a02">latest_activation_time</string>
    <string name="string_0x7f140a03">pref_key_latest_unified_ime_activation_time</string>
    <string name="string_0x7f140a04">pref_key_auto_correction</string>
    <string name="string_0x7f140a05">pref_key_latin_auto_correction_levels</string>
    <string name="string_0x7f140a06">pref_key_latin_enable_ac_revert</string>
    <string name="string_0x7f140a07">pref_key_latin_morse_character_commit_timeout</string>
    <string name="string_0x7f140a08">pref_key_latin_morse_word_commit_timeout</string>
    <string name="string_0x7f140a09">latin_pk_auto_capitalize</string>
    <string name="string_0x7f140a0a">pref_key_pk_auto_correction</string>
    <string name="string_0x7f140a0b">layout_promo_display_count</string>
    <string name="string_0x7f140a0c">layout_promo_last_display_timestamp</string>
    <string name="string_0x7f140a0d">layout_promo_result</string>
    <string name="string_0x7f140a0e">local_computation_monitor_task_status</string>
    <string name="string_0x7f140a0f">mode_data_proto_preference_migrated</string>
    <string name="string_0x7f140a10">pref_key_morse_dash_key_assignment</string>
    <string name="string_0x7f140a11">Control the Morse keyboard with external switches. This is where you assign switches to the dash key function</string>
    <string name="string_0x7f140a12">Dash Switch Access</string>
    <string name="string_0x7f140a13">pref_key_morse_dot_key_assignment</string>
    <string name="string_0x7f140a14">Control the Morse keyboard with external switches. This is where you assign switches to the dot key function</string>
    <string name="string_0x7f140a15">Dot Switch Access</string>
    <string name="string_0x7f140a16">pref_key_morse_enable_character_commit</string>
    <string name="string_0x7f140a17">pref_key_morse_enable_key_repeat_on_hold</string>
    <string name="string_0x7f140a18">enable_mini_keyboard_height</string>
    <string name="string_0x7f140a19">pref_key_morse_enable_word_commit</string>
    <string name="string_0x7f140a1a">pref_key_morse_repeat_interval</string>
    <string name="string_0x7f140a1b">pref_key_morse_repeat_start_delay</string>
    <string name="string_0x7f140a1c">mozc_log_verbose_level</string>
    <string name="string_0x7f140a20">next_word_prediction</string>
    <string name="string_0x7f140a21">normal_keyboard_mode_data</string>
    <string name="string_0x7f140a22">ondevice_pack_auto_download_completed</string>
    <string name="string_0x7f140a23">has_ondevice_toast_shown</string>
    <string name="string_0x7f140a24">one_handed_keyboard_mode_data</string>
    <string name="string_0x7f140a2d">one_handed_mode</string>
    <string name="string_0x7f140a2e">open_source_licenses</string>
    <string name="string_0x7f140a2f">opt_out_from_stt_toolbar</string>
    <string name="string_0x7f140a30">opt_out_from_voice_toolbar</string>
    <string name="string_0x7f140a31">pref_key_use_personalized_dicts</string>
    <string name="string_0x7f140a32">personalize_top_bar_banner_shown_times</string>
    <string name="string_0x7f140a33">reduction_top_bar_check_times</string>
    <string name="string_0x7f140a34">personalize_top_bar_last_check_time</string>
    <string name="string_0x7f140a35">pinyin_scheme</string>
    <string name="string_0x7f140a36">pk_always_show_vk</string>
    <string name="string_0x7f140a37">Auto-correct words while typing on physical keyboard.</string>
    <string name="string_0x7f140a38">Auto-correction on physical keyboard</string>
    <string name="string_0x7f140a39">pk_enable_enter_diacritics</string>
    <string name="string_0x7f140a3a">Control whether to add a diacritical mark or accent mark by touching &amp; holding a letter key on physical keyboard.</string>
    <string name="string_0x7f140a3b">Touch &amp; hold for diacritical marks</string>
    <string name="string_0x7f140a3c">pref_key_post_correction_trigger_times</string>
    <string name="string_0x7f140a3d">pref_key_post_correction_undo_or_edit_times</string>
    <string name="string_0x7f140a3e">pref_key_post_correction_undo_times</string>
    <string name="string_0x7f140a3f">previous_keyboard_mode</string>
    <string name="string_0x7f140a40">desk_previous_keyboard_mode</string>
    <string name="string_0x7f140a41">keyboard_mode_foldable_previous_keyboard_mode</string>
    <string name="string_0x7f140a42">previous_keyboard_mode_landscape</string>
    <string name="string_0x7f140a43">keyboard_mode_tablet_previous_keyboard_mode</string>
    <string name="string_0x7f140a44">one_handed_mode_new_uiprevious_one_handed_mode</string>
    <string name="string_0x7f140a45">one_handed_mode_keyboard_mode_foldable_new_uiprevious_one_handed_mode</string>
    <string name="string_0x7f140a46">promoted_high_investment_features</string>
    <string name="string_0x7f140a47">pref_key_rambler_custom_instruction</string>
    <string name="string_0x7f140a48">rambler_dictionary</string>
    <string name="string_0x7f140a49">recognizer_type_history</string>
    <string name="string_0x7f140a4a">remained_access_points_on_bar</string>
    <string name="string_0x7f140a4b">reset_auto_show_translate</string>
    <string name="string_0x7f140a4c">return_to_prime_after_apostrophe</string>
    <string name="string_0x7f140a4d">scribe_partial_commit_word_num</string>
    <string name="string_0x7f140a4e">scribe_stroke_width_scale</string>
    <string name="string_0x7f140a4f">scribe_timeout</string>
    <string name="string_0x7f140a50">settings_header_about</string>
    <string name="string_0x7f140a51">settings_header_add_language</string>
    <string name="string_0x7f140a52">settings_header_clipboard</string>
    <string name="string_0x7f140a53">settings_header_correction</string>
    <string name="string_0x7f140a54">settings_header_developer_options</string>
    <string name="string_0x7f140a55">settings_header_dictionary</string>
    <string name="string_0x7f140a56">settings_header_expression</string>
    <string name="string_0x7f140a58">settings_header_gesture</string>
    <string name="string_0x7f140a59">settings_header_help_and_feedback</string>
    <string name="string_0x7f140a5a">settings_header_jetson_voice</string>
    <string name="string_0x7f140a5b">settings_header_language</string>
    <string name="string_0x7f140a5d">settings_header_personal_dictionary</string>
    <string name="string_0x7f140a5e">settings_header_physical_keyboard</string>
    <string name="string_0x7f140a5f">settings_header_pk_simulator</string>
    <string name="string_0x7f140a60">settings_header_preferences</string>
    <string name="string_0x7f140a61">settings_header_privacy</string>
    <string name="string_0x7f140a62">settings_header_rate_us</string>
    <string name="string_0x7f140a63">settings_header_sharing</string>
    <string name="string_0x7f140a64">settings_header_stylus</string>
    <string name="string_0x7f140a65">settings_header_theme</string>
    <string name="string_0x7f140a66">settings_header_traditional_voice</string>
    <string name="string_0x7f140a67">settings_header_translate</string>
    <string name="string_0x7f140a68">settings_header_unified_ime</string>
    <string name="string_0x7f140a69">settings_header_work_profile_footer</string>
    <string name="string_0x7f140a6a">show_agsa_voice_settings</string>
    <string name="string_0x7f140a6b">show_canonical_romanization</string>
    <string name="string_0x7f140a6c">show_comma_key</string>
    <string name="string_0x7f140a6d">show_emoji_button_on_toolbar</string>
    <string name="string_0x7f140a6e">show_emoji_switch_key</string>
    <string name="string_0x7f140a6f">show_floating_auto_correction_suggestions_on_pk</string>
    <string name="string_0x7f140a70">show_floating_suggestions_while_editing_recent_autocorrected_word</string>
    <string name="string_0x7f140a71">show_language_switch_key</string>
    <string name="string_0x7f140a72">show_launcher_icon</string>
    <string name="string_0x7f140a73">show_period_key</string>
    <string name="string_0x7f140a74">show_pk_toolbar</string>
    <string name="string_0x7f140a75">pref_show_recent_emoji_in_symbol_keyboard</string>
    <string name="string_0x7f140a76">show_suggestion_strip</string>
    <string name="string_0x7f140a77">show_suggestions</string>
    <string name="string_0x7f140a78">show_system_physical_keyboard_settings</string>
    <string name="string_0x7f140a79">show_system_spell_check_settings</string>
    <string name="string_0x7f140a7a">sign_in_account</string>
    <string name="string_0x7f140a7b">sign_out_account</string>
    <string name="string_0x7f140a7c">sound_volume</string>
    <string name="string_0x7f140a7e">spellchecker_enable_chips_ui</string>
    <string name="string_0x7f140a7f">split_keyboard_mode_foldable_keyboard_resize_keyboard_custom_input_area_width</string>
    <string name="string_0x7f140a80">split_keyboard_mode_foldable__land_keyboard_resize_keyboard_custom_input_area_width</string>
    <string name="string_0x7f140a81">split_keyboard_mode__land_keyboard_resize_keyboard_custom_input_area_width</string>
    <string name="string_0x7f140a82">split_keyboard_resize_keyboard_custom_input_area_width</string>
    <string name="string_0x7f140a83">split__land_keyboard_resize_keyboard_custom_input_area_width</string>
    <string name="string_0x7f140a84">split_keyboard_handedness_ja</string>
    <string name="string_0x7f140a85">split_keyboard_handedness_zh</string>
    <string name="string_0x7f140a86">split_keyboard_mode_data</string>
    <string name="string_0x7f140a87">split_with_duplicate_keys</string>
    <string name="string_0x7f140a88">pref_key_stop_dictation_after_sending_writing_tools_v2_prompts</string>
    <string name="string_0x7f140a8a">switch_to_first_ime_entry_on_next_activation</string>
    <string name="string_0x7f140a8b">pref_key_switch_to_muse</string>
    <string name="string_0x7f140a8c">system_haptic_settings</string>
    <string name="string_0x7f140a8d">keyboard_mode_tablet_migrated</string>
    <string name="string_0x7f140a8e">pref_key_text_stylization_internal</string>
    <string name="string_0x7f140a8f">pref_key_translate_accepted_term</string>
    <string name="string_0x7f140a90">pref_key_translate_all_sources</string>
    <string name="string_0x7f140a91">pref_key_translate_all_targets</string>
    <string name="string_0x7f140a92">pref_key_translate_recent_source_languages</string>
    <string name="string_0x7f140a93">pref_key_translate_recent_target_languages</string>
    <string name="string_0x7f140a94">pref_key_translate_source_language</string>
    <string name="string_0x7f140a95">pref_key_translate_target_language</string>
    <string name="string_0x7f140a96">use_bluetooth_mic</string>
    <string name="string_0x7f140a97">use_system_font</string>
    <string name="string_0x7f140a98">user_enable_federated_training</string>
    <string name="string_0x7f140a99">user_noticed_rounded_key</string>
    <string name="string_0x7f140a9a">vibration_duration</string>
    <string name="string_0x7f140a9b">view_preferences</string>
    <string name="string_0x7f140a9c">voice_donation_promo_banner</string>
    <string name="string_0x7f140a9d">voice_donation_promo_banner_clicked</string>
    <string name="string_0x7f140a9e">voice_toolbar_shown_count</string>
    <string name="string_0x7f140a9f">voice_use_time</string>
    <string name="string_0x7f140aa0">widget_x_position</string>
    <string name="string_0x7f140aa1">widget_y_position</string>
    <string name="string_0x7f140aa2">scribe_word_level_del_to_line_height_ratio</string>
    <string name="string_0x7f140aa3">writing_tools_cooperative_mode</string>
    <string name="string_0x7f140aa4">writing_tools_enable_history_for_debug</string>
    <string name="string_0x7f140aa6">pref_key_writing_tools_enable_pi_override</string>
    <string name="string_0x7f140aa7">writing_tools_enable_screen_content</string>
    <string name="string_0x7f140aa8">writing_tools_enable_zip_context</string>
    <string name="string_0x7f140aa9">pref_key_writing_tools_opt_in</string>
    <string name="string_0x7f140aaa">pref_key_writing_tools_pi_override_enabled_features</string>
    <string name="string_0x7f140aab">pref_key_writing_tools_screen_context_opt_in</string>
    <string name="string_0x7f140aac">pref_key_writing_tools_screen_context_opt_in_timestamp</string>
    <string name="string_0x7f140aad">pref_key_writing_tools_screen_context_opt_in_timestamp_v1</string>
    <string name="string_0x7f140aae">pref_key_writing_tools_screen_context_opt_in_v1</string>
    <string name="string_0x7f140aaf">pref_key_writing_tools_v2_backend_type_override</string>
    <string name="string_0x7f140ab0">writing_tools_v2_enable_screenshot_context</string>
    <string name="string_0x7f140ab1">writing_tools_v2_p13n_always_on_no_toggle</string>
    <string name="string_0x7f140ab2">writing_tools_v2_p13n_user_name</string>
    <string name="string_0x7f140ab3">zhuyin_use_staggered_layout</string>
    <string name="string_0x7f140ab4">Even when disabled, you can still swipe on the spacebar for Trackpad</string>
    <string name="string_0x7f140ab5">Long press spacebar for Trackpad</string>
    <string name="string_0x7f140ab6" formatted="false">\"%1$s\" copied to clipboard.</string>
    <string name="preferences_license_title">Third Party Notices</string>
    <string name="string_0x7f140ab9">Pre-installed language pack directory</string>
    <string name="string_0x7f140aba">Prevent Gboard from opening external apps (e.g., web browser, play store).</string>
    <string name="string_0x7f140abb">Prevent opening external apps</string>
    <string name="primes_marker">PrImEs</string>
    <string name="string_0x7f140abd">https://www.google.com/policies/privacy/</string>
    <string name="string_0x7f140abe">pixel_bundle_backup_theme</string>
    <string name="project_id">google.com:gboard-1132</string>
    <string name="string_0x7f140ac0">Use the writing tools shortcut to improve your text easily</string>
    <string name="string_0x7f140ac1">Proofread is not supported, please switch to on-screen keyboard.</string>
    <string name="string_0x7f140ac2">12 keys (QWERTY on landscape)</string>
    <string name="string_0x7f140ac3">GODAN (QWERTY on landscape)</string>
    <string name="string_0x7f140ac4">:</string>
    <string name="string_0x7f140ac5">,</string>
    <string name="string_0x7f140ac6">!</string>
    <string name="string_0x7f140ac7">\?</string>
    <string name="string_0x7f140ac8">;</string>
    <string name="string_0x7f140ac9">.</string>
    <string name="string_0x7f140aca">Full pinyin</string>
    <string name="string_0x7f140acb">Question mark</string>
    <string name="string_0x7f140acc">Quick Insert</string>
    <string name="string_0x7f140ace">ON_TOUCH</string>
    <string name="string_0x7f140acf">Tap ✓ to finish and see your text</string>
    <string name="string_0x7f140ad2" formatted="false">SWITCH TO %s</string>
    <string name="string_0x7f140ad3">Recently searched query</string>
    <string name="string_0x7f140ad4">Recognized results available. Tap to select text</string>
    <string name="string_0x7f140ad5">No more actions to redo</string>
    <string name="string_0x7f140ad7">My Stickers</string>
    <string name="string_0x7f140ad8">Reset keyboard size and position</string>
    <string name="string_0x7f140ad9">com.google.android.apps.inputmethod.libs.expression.navbar.ResizeSiblingViewsOfFooterBehavior</string>
    <string name="string_0x7f140ada">Could not load suggestions</string>
    <string name="string_0x7f140adb">Revert emoji suggestion.</string>
    <string name="string_0x7f140adc" formatted="false">Delete %1$s</string>
    <string name="string_0x7f140add">Rich symbol keyboard</string>
    <string name="string_0x7f140ade">rich_symbol_keyboard_subcategory_selected_str</string>
    <string name="string_0x7f140adf">Recent Symbols</string>
    <string name="string_0x7f140ae0">You haven\'t used any symbols yet</string>
    <string name="string_0x7f140ae1">Toggle Korean and English</string>
    <string name="string_0x7f140ae2">Cursor right</string>
    <string name="string_0x7f140ae3">Right arrow</string>
    <string name="string_0x7f140ae4">Right black square bracket</string>
    <string name="string_0x7f140ae5">Right double quotation mark</string>
    <string name="string_0x7f140ae6">Switch to right handed keyboard</string>
    <string name="string_0x7f140ae7">right handed keyboard</string>
    <string name="string_0x7f140ae8">Right-handed</string>
    <string name="string_0x7f140ae9">Right hexagon bracket</string>
    <string name="string_0x7f140aea">Right parenthesis</string>
    <string name="string_0x7f140aeb">Right single quotation mark</string>
    <string name="string_0x7f140aec">Right square bracket</string>
    <string name="string_0x7f140aed">Right vertical double quotation mark</string>
    <string name="string_0x7f140aee">Right vertical single quotation mark</string>
    <string name="string_0x7f140aef">ro.com.google.rlz_ap_whitelist</string>
    <string name="string_0x7f140af0">ro.com.google.rlzbrandcode</string>
    <string name="string_0x7f140af1">Notation of Yuan</string>
    <string name="string_0x7f140af2">A promo to let users be aware of the rounded key.</string>
    <string name="string_0x7f140af3">Your keyboard keys have a new look</string>
    <string name="string_0x7f140af4">Unable to receive audio, try again later</string>
    <string name="string_0x7f140af5">Can\'t reach Google right now</string>
    <string name="string_0x7f140af6">Same as device</string>
    <string name="string_0x7f140af7">Remove</string>
    <string name="string_0x7f140af8">Scan password</string>
    <string name="string_0x7f140af9">Settings unavailable on this screen size</string>
    <string name="string_0x7f140afa">Screenshot</string>
    <string name="string_0x7f140afb">The most recently captured screenshot</string>
    <string name="string_0x7f140afc">The app does not support stylus handwriting gesture here</string>
    <string name="string_0x7f140afd" formatted="false">Error creating handwriting model for %s</string>
    <string name="string_0x7f140afe">Downloading stylus handwriting model</string>
    <string name="string_0x7f140aff" formatted="false">Stylus handwriting for %s is not supported</string>
    <string name="string_0x7f140b00">Scroll to left</string>
    <string name="string_0x7f140b01">Scroll to right</string>
    <string name="string_0x7f140b02" formatted="false">Couldn\'t find a language matching \"%1$s\".</string>
    <string name="string_0x7f140b03">Search box collapsed</string>
    <string name="string_0x7f140b04">Search language</string>
    <string name="string_0x7f140b09">To select a suggestion, first press &amp; hold the Alt key</string>
    <string name="string_0x7f140b0a">Then press the number of the suggestion to select it</string>
    <string name="string_0x7f140b0b">Select content to report</string>
    <string name="string_0x7f140b0c" formatted="false">Select pinyin %1$s</string>
    <string name="string_0x7f140b0d">Select text</string>
    <string name="string_0x7f140b0e" formatted="false">Select zhuyin %s</string>
    <string name="string_0x7f140b10">Semicolon</string>
    <string name="string_0x7f140b11">Send</string>
    <string name="string_0x7f140b12">The most recently copied textual content</string>
    <string name="string_0x7f140b14">Separator</string>
    <string name="string_0x7f140b15">Debug Feature Split</string>
    <string name="string_0x7f140b16">setting_about_key</string>
    <string name="string_0x7f140b18">Source = APK</string>
    <string name="string_0x7f140b19">Source = DOWNLOAD</string>
    <string name="string_0x7f140b1a">Source = OEM</string>
    <string name="string_0x7f140b1b" formatted="false">MAIN(%s)</string>
    <string name="string_0x7f140b1c">Up to date</string>
    <string name="string_0x7f140b1d">Update pending</string>
    <string name="string_0x7f140b1e" formatted="false">Version = %d</string>
    <string name="string_0x7f140b1f">About</string>
    <string name="string_0x7f140b20">Current version</string>
    <string name="string_0x7f140b21">Adjust to the language you’re speaking if it’s supported and detected by advanced voice typing features</string>
    <string name="string_0x7f140b22">Unable to use advanced features right now. &lt;br&gt;&lt;helpcenterlink&gt;Learn more&lt;/helpcenterlink&gt;</string>
    <string name="string_0x7f140b23">Use advanced voice commands to edit text, add emoji, and more</string>
    <string name="string_0x7f140b29">Offline speech recognition</string>
    <string name="string_0x7f140b2a">Manage downloaded languages</string>
    <string name="string_0x7f140b2e">Show on-screen keyboard</string>
    <string name="string_0x7f140b2f">setting_appearance_category_key</string>
    <string name="string_0x7f140b30">Appearance</string>
    <string name="string_0x7f140b31">Capitalize the first word of each sentence while using on-screen keyboard</string>
    <string name="string_0x7f140b32">Auto-capitalization</string>
    <string name="string_0x7f140b33">Correct words while typing</string>
    <string name="string_0x7f140b34">Auto-correction</string>
    <string name="string_0x7f140b35">setting_auto_correction_undo_category_key</string>
    <string name="string_0x7f140b36">Undo</string>
    <string name="string_0x7f140b37">setting_auto_corrections_category_key</string>
    <string name="string_0x7f140b38">Automatic corrections</string>
    <string name="string_0x7f140b39">Inserts a space automatically between English words</string>
    <string name="string_0x7f140b3a">Inserts space automatically</string>
    <string name="string_0x7f140b3b">Auto-space after punctuation</string>
    <string name="string_0x7f140b3c">Gboard can save power on OLED screens by going dark</string>
    <string name="string_0x7f140b3d">Switch to dark theme in battery saver</string>
    <string name="string_0x7f140b3e">Block offensive words from showing</string>
    <string name="string_0x7f140b3f">Don\'t suggest offensive words</string>
    <string name="string_0x7f140b40">Cangjie settings</string>
    <string name="string_0x7f140b41">Cangjie version</string>
    <string name="string_0x7f140b42">Suggest digits when inputting Pinyin</string>
    <string name="string_0x7f140b43">Suggest digits</string>
    <string name="string_0x7f140b44">Suggest popular English words when inputting Pinyin</string>
    <string name="string_0x7f140b45">Suggest popular English words when inputting Zhuyin and Pinyin</string>
    <string name="string_0x7f140b46">Suggest English words</string>
    <string name="string_0x7f140b4b">Delete your word correction history</string>
    <string name="string_0x7f140b4c">Clear all corrected words</string>
    <string name="string_0x7f140b4d">Clear all on-device data that Gboard has saved to improve your typing and voice typing experience</string>
    <string name="string_0x7f140b4e">Delete learned words and data</string>
    <string name="string_0x7f140b4f">Failed to clear</string>
    <string name="string_0x7f140b50">Clearing learned words…</string>
    <string name="string_0x7f140b51">Cleared</string>
    <string name="string_0x7f140b52">Clipboard</string>
    <string name="string_0x7f140b53">Keep clipboard history for</string>
    <string name="string_0x7f140b54">Show emoji</string>
    <string name="string_0x7f140b55">Show stickers</string>
    <string name="string_0x7f140b56">Corrections &amp; suggestions</string>
    <string name="string_0x7f140b57">Developer options</string>
    <string name="string_0x7f140b58">Your learned words will be erased. This operation cannot be undone. To confirm delete, enter the following number to continue.</string>
    <string name="string_0x7f140b5a">Note</string>
    <string name="string_0x7f140b60">Dictionary</string>
    <string name="string_0x7f140b61">Double tap on spacebar to add period followed by a space</string>
    <string name="string_0x7f140b62">Double-space period</string>
    <string name="string_0x7f140b63">Edit</string>
    <string name="string_0x7f140b64">setting_emoji_kitchen_category_key_expression_settings</string>
    <string name="string_0x7f140b65">Undo auto-correct on backspace</string>
    <string name="string_0x7f140b66">Advanced features</string>
    <string name="string_0x7f140b67">Show recently copied text and images in suggestions bar</string>
    <string name="string_0x7f140b68">Translate your replies</string>
    <string name="string_0x7f140b69">When messages using Live Translate detect the languages below</string>
    <string name="string_0x7f140b6a">Learn and use words you\'ve corrected when voice typing with Rambler</string>
    <string name="string_0x7f140b6b">Use dictionary words</string>
    <string name="string_0x7f140b6c">GIF category suggestions</string>
    <string name="string_0x7f140b6d">Show topics next to GIF search bar</string>
    <string name="string_0x7f140b6e">Enable dynamic diacritic key</string>
    <string name="string_0x7f140b6f">Show stickers and explore options on emoji key tap</string>
    <string name="string_0x7f140b70">Replace words with suggested related emoji in one tap</string>
    <string name="string_0x7f140b71">Text-to-emoji options</string>
    <string name="string_0x7f140b72">Add punctuation</string>
    <string name="string_0x7f140b73">Automatically switch language</string>
    <string name="string_0x7f140b74">Show addresses, phone numbers, and other items pulled from recently copied text</string>
    <string name="string_0x7f140b75">Show popular and frequently used emoji on the main keyboard</string>
    <string name="string_0x7f140b76">Emoji fast-access row</string>
    <string name="string_0x7f140b77">Automatically start voice typing when keyboard is shown</string>
    <string name="string_0x7f140b78">Seamless voice typing</string>
    <string name="string_0x7f140b7b">Suggest words inline while typing</string>
    <string name="string_0x7f140b7c">Smart compose</string>
    <string name="string_0x7f140b7d">Row-stagger</string>
    <string name="string_0x7f140b7f">Turns natural speech into polished text and edit in your own words</string>
    <string name="string_0x7f140b80" formatted="false">%1$s. &lt;a href=%2$s&gt;Learn more&lt;/a&gt;</string>
    <string name="string_0x7f140b81">Rambler</string>
    <string name="string_0x7f140b82">Turns natural speech into polished text. Spells names from your contacts</string>
    <string name="string_0x7f140b83">setting_enable_llm_pc_flow_mode_category</string>
    <string name="string_0x7f140b84">Advanced correction configurations</string>
    <string name="string_0x7f140b85">Allow fast typing to trigger more aggressive sentence-level correction</string>
    <string name="string_0x7f140b86">Flow mode</string>
    <string name="string_0x7f140b87">Automatically send keyboard usage statistics to Google</string>
    <string name="string_0x7f140b88">Number row</string>
    <string name="string_0x7f140b89">Number row for passwords</string>
    <string name="string_0x7f140b8a">Always show on QWERTY, QWERTZ, and AZERTY for password input</string>
    <string name="string_0x7f140b8b">Always show on QWERTY, QWERTZ, and AZERTY layouts</string>
    <string name="string_0x7f140b8c">Save recent screenshots in clipboard</string>
    <string name="string_0x7f140b8d">Use stylus to write in text fields</string>
    <string name="string_0x7f140b8e">Commit the words immediately as you write</string>
    <string name="string_0x7f140b8f">Commit handwritten text immediately</string>
    <string name="string_0x7f140b90">Manage when your keyboard shows suggestions</string>
    <string name="string_0x7f140b91">Smart replies</string>
    <string name="string_0x7f140b92">Physical Alt key shows the emoji keyboard</string>
    <string name="string_0x7f140b93">Emoji with the physical keyboard</string>
    <string name="string_0x7f140b94">Share usage statistics</string>
    <string name="string_0x7f140b95">Audio donations</string>
    <string name="string_0x7f140b96">Use voice typing</string>
    <string name="string_0x7f140b97">Add punctuation automatically when voice typing</string>
    <string name="string_0x7f140b98">&lt;br&gt;&lt;helpcenterlink&gt;Learn more&lt;/helpcenterlink&gt; &lt;br&gt;&lt;br&gt;&lt;learningcenterlink&gt;See voice commands&lt;/learningcenterlink&gt; &lt;br&gt;&lt;br&gt;&lt;personalizationlink&gt;Manage personalization&lt;/personalizationlink&gt;</string>
    <string name="string_0x7f140b99">Emojis, Stickers &amp; GIFs</string>
    <string name="string_0x7f140b9a">Emojis, stickers &amp; GIFs</string>
    <string name="string_0x7f140b9b">setting_expression_strip_category_key_expression_settings</string>
    <string name="string_0x7f140b9c">Help Google get better at recognizing words and phrases for everyone, based on your Gboard usage patterns on this device. &lt;br&gt;&lt;br&gt;These patterns are combined with learnings from other users, and used to improve Google\'s voice and typing services. &lt;br&gt;&lt;br&gt;Audio recordings and transcripts of what you say will be saved on this device. This setting does not affect how Google processes, transcribes, and learns from your dictated audio in real time or from Gboard voice typing audio snippets that you donate. &lt;br&gt;&lt;br&gt;&lt;linkable&gt;Learn more&lt;/linkable&gt;</string>
    <string name="string_0x7f140b9d">Improve for everyone</string>
    <string name="string_0x7f140b9e">setting_flag_editor_key</string>
    <string name="string_0x7f140b9f">Flag Editor</string>
    <string name="string_0x7f140ba0">Touch a key and pull downward to enter its hinted symbol</string>
    <string name="string_0x7f140ba1">Flick keys to enter symbols</string>
    <string name="string_0x7f140ba2">Fuzzy Pinyin settings</string>
    <string name="string_0x7f140ba3">a‌n = a‌n‌g</string>
    <string name="string_0x7f140ba4">c = c‌h</string>
    <string name="string_0x7f140ba5">e‌n = e‌n‌g</string>
    <string name="string_0x7f140ba6">f = h</string>
    <string name="string_0x7f140ba7">i‌a‌n = i‌a‌n‌g</string>
    <string name="string_0x7f140ba8">i‌n = i‌n‌g</string>
    <string name="string_0x7f140ba9">k = g</string>
    <string name="string_0x7f140baa">l = n</string>
    <string name="string_0x7f140bab">r = l</string>
    <string name="string_0x7f140bac">s = s‌h</string>
    <string name="string_0x7f140bad">u‌a‌n = u‌a‌n‌g</string>
    <string name="string_0x7f140bae">z = z‌h</string>
    <string name="string_0x7f140baf">Fuzzy Pinyin</string>
    <string name="string_0x7f140bb0">Fuzzy match</string>
    <string name="string_0x7f140bb1">Glide typing</string>
    <string name="string_0x7f140bb2">Auto commit the current composing text before the next glide input</string>
    <string name="string_0x7f140bb3">Auto commit glide input</string>
    <string name="string_0x7f140bb4">Show the suggested word while gesturing</string>
    <string name="string_0x7f140bb5">Dynamic suggestion preview</string>
    <string name="string_0x7f140bb6">Glide your finger from letter to letter</string>
    <string name="string_0x7f140bb7">Glide typing</string>
    <string name="string_0x7f140bb8">Show how your finger moves across the keyboard</string>
    <string name="string_0x7f140bb9">Glide trail</string>
    <string name="string_0x7f140bba">Thin</string>
    <string name="string_0x7f140bbb">Thick</string>
    <string name="string_0x7f140bbc">Handwriting stroke width</string>
    <string name="string_0x7f140bbd">Slow</string>
    <string name="string_0x7f140bbe">Fast</string>
    <string name="string_0x7f140bbf">Handwriting speed</string>
    <string name="string_0x7f140bc0">Handwriting settings</string>
    <string name="string_0x7f140bc1">Keyboard vibration</string>
    <string name="string_0x7f140bc2">Help &amp; feedback</string>
    <string name="string_0x7f140bc3">Access information from contacts for suggestions</string>
    <string name="string_0x7f140bc4">Suggest contacts</string>
    <string name="string_0x7f140bc5">setting_improve_google_keyboard_category_key</string>
    <string name="string_0x7f140bc6">Show typing text inline before selecting candidates</string>
    <string name="string_0x7f140bc7">Inline composing</string>
    <string name="string_0x7f140bc8">12 keys layout settings</string>
    <string name="string_0x7f140bc9">Only use Flick input and disable toggle (Keitai) input. This setting cannot be used at the same time as Toggle only.</string>
    <string name="string_0x7f140bca">Flick only</string>
    <string name="string_0x7f140bcb">Only use toggle (Keitai) input and disable flick input. This setting cannot be used at the same time as Flick only.</string>
    <string name="string_0x7f140bcc">Toggle only</string>
    <string name="string_0x7f140bcd">Use QWERTY layout for alphabet input mode.</string>
    <string name="string_0x7f140bce">QWERTY for alphabet</string>
    <string name="string_0x7f140bcf">Japanese 109A</string>
    <string name="string_0x7f140bd0">Use 変換/無変換 keys in Japanese physical keyboard as IME ON/OFF keys.</string>
    <string name="string_0x7f140bd1">Use 変換/無変換 keys as IME ON/OFF</string>
    <string name="string_0x7f140bd2">Physical keyboard settings</string>
    <string name="string_0x7f140bd3">Use Kana input instead of Romaji input on the physical keyboard.</string>
    <string name="string_0x7f140bd4">Use Kana input on the physical keyboard</string>
    <string name="string_0x7f140bd5">Software keyboard settings</string>
    <string name="string_0x7f140bd6">Always use half-width space regardless of the input mode.</string>
    <string name="string_0x7f140bd7">Use half-width space</string>
    <string name="string_0x7f140bd8">Add dedicated Digit keyboard in addition to Hiragana and Alphabet keyboard.</string>
    <string name="string_0x7f140bd9">Use tri-state keyboard</string>
    <string name="string_0x7f140bda">Use QWERTY layout when device orientation is landscape.</string>
    <string name="string_0x7f140bdb">QWERTY on landscape mode</string>
    <string name="string_0x7f140bdc">Rambler voice typing</string>
    <string name="string_0x7f140bdd">Touch &amp; hold duration</string>
    <string name="string_0x7f140bde">Touch &amp; hold duration for accessibility</string>
    <string name="string_0x7f140bdf">Enable character timeout</string>
    <string name="string_0x7f140be0">Enable word timeout</string>
    <string name="string_0x7f140be1">Enable key repeat</string>
    <string name="string_0x7f140be2">setting_key_press_category_key</string>
    <string name="string_0x7f140be3">Key tap</string>
    <string name="string_0x7f140be4">Use default</string>
    <string name="string_0x7f140be5">Set the size and number of emoji shown in a row</string>
    <string name="string_0x7f140be6">Emoji size</string>
    <string name="string_0x7f140be7">Font size</string>
    <string name="string_0x7f140be8">Low</string>
    <string name="string_0x7f140be9">High</string>
    <string name="string_0x7f140bea">Flick input sensitivity</string>
    <string name="string_0x7f140beb">setting_keys_category_key</string>
    <string name="string_0x7f140bec">Keys</string>
    <string name="string_0x7f140bed">Add keyboard</string>
    <string name="string_0x7f140bee">Keyboard selected</string>
    <string name="string_0x7f140bef">Keyboard unselected</string>
    <string name="string_0x7f140bf0">setting_language_layout_key</string>
    <string name="string_0x7f140bf1">No languages selected</string>
    <string name="string_0x7f140bf2">Remove</string>
    <string name="string_0x7f140bf3" formatted="false">Remove %1$s</string>
    <string name="string_0x7f140bf4">Selected languages are deleted</string>
    <string name="string_0x7f140bf5">Language settings</string>
    <string name="string_0x7f140bf6">Language updated</string>
    <string name="string_0x7f140bf7">Keyboard languages &amp; layouts</string>
    <string name="string_0x7f140bf8">Languages</string>
    <string name="string_0x7f140bf9">Language settings</string>
    <string name="string_0x7f140bfa">Automatically add a space after selecting a suggested word</string>
    <string name="string_0x7f140bfb">Auto-space after suggestions</string>
    <string name="string_0x7f140bfc">Capitalize the first word of each sentence while using physical keyboard</string>
    <string name="string_0x7f140bfd">Auto-capitalization</string>
    <string name="string_0x7f140bfe">Auto-correct words while typing</string>
    <string name="string_0x7f140bff">Auto-correction</string>
    <string name="string_0x7f140c00">setting_layout_category_key</string>
    <string name="string_0x7f140c01">setting_layout_category_key_expression_setting</string>
    <string name="string_0x7f140c02">Layout</string>
    <string name="string_0x7f140c03">Improve Gboard &amp; voice typing</string>
    <string name="string_0x7f140c04">License details for open source software</string>
    <string name="string_0x7f140c05">Open source licenses</string>
    <string name="string_0x7f140c06">Touch &amp; hold keys for numbers</string>
    <string name="string_0x7f140c07">Touch &amp; hold keys for symbols</string>
    <string name="string_0x7f140c08">Underline misspelled words in red</string>
    <string name="string_0x7f140c09">Spell check</string>
    <string name="string_0x7f140c0c">Morse settings</string>
    <string name="string_0x7f140c0d">Character timeout</string>
    <string name="string_0x7f140c0e">0.25 sec</string>
    <string name="string_0x7f140c0f">5 sec</string>
    <string name="string_0x7f140c10">This setting controls how long Gboard waits before it turns a Morse code sequence into a letter. The default timeout is 1 second.</string>
    <string name="string_0x7f140c11">Mini keyboard height</string>
    <string name="string_0x7f140c12">This setting controls how long Gboard waits before it turns a series of letters into a word. This setting is off by default, so there\'s no timeout.</string>
    <string name="string_0x7f140c13">This setting lets you hold down the dot (.) or dash (-) to repeat the keystroke. For example, press and hold the dash (-) key to produce multiple dashes.</string>
    <string name="string_0x7f140c14">Word timeout</string>
    <string name="string_0x7f140c15">0.25 sec</string>
    <string name="string_0x7f140c16">5 sec</string>
    <string name="string_0x7f140c17" formatted="false">At most %d language(s) can be enabled in multilingual typing</string>
    <string name="string_0x7f140c18">Only applicable if multiple languages are enabled</string>
    <string name="string_0x7f140c19">Automatically display word suggestions while you type with:</string>
    <string name="string_0x7f140c1a">Multilingual typing</string>
    <string name="string_0x7f140c1c">Use previous context to make suggestions</string>
    <string name="string_0x7f140c1d">Next-word suggestions</string>
    <string name="string_0x7f140c1e">One-handed keyboard</string>
    <string name="string_0x7f140c1f">setting_personal_dictionary_key</string>
    <string name="string_0x7f140c20">Used by personal apps</string>
    <string name="string_0x7f140c21">Personal dictionary</string>
    <string name="string_0x7f140c22">Adapt Gboard to your typing and voice typing usage patterns</string>
    <string name="string_0x7f140c23">Improve typing and voice typing based on your Gboard usage patterns and corrections. &lt;br&gt;Transcripts of what you say and type will be saved on this device. You can delete them anytime by deleting learned words and data. &lt;br&gt;&lt;br&gt;&lt;linkable&gt;Learn more&lt;/linkable&gt;</string>
    <string name="string_0x7f140c24">Personalization</string>
    <string name="string_0x7f140c25">Personalize for you</string>
    <string name="string_0x7f140c26">Physical keyboard</string>
    <string name="string_0x7f140c27">setting_physical_keyboard_auto_correction_category_key</string>
    <string name="string_0x7f140c28">setting_physical_keyboard_general_category_key</string>
    <string name="string_0x7f140c29">General</string>
    <string name="string_0x7f140c2a">setting_physical_keyboard_suggestions_category_key</string>
    <string name="string_0x7f140c2b">setting_physical_keyboard_toolbar_category_key</string>
    <string name="string_0x7f140c2c">Toolbar</string>
    <string name="string_0x7f140c2d">Pinyin scheme</string>
    <string name="string_0x7f140c2e">Pinyin settings</string>
    <string name="string_0x7f140c2f">Touch &amp; hold a letter key to add a diacritical mark or accent mark</string>
    <string name="string_0x7f140c30">Touch &amp; hold for diacritical marks</string>
    <string name="string_0x7f140c31">Show indicator to see which key you\'re pressing</string>
    <string name="string_0x7f140c32">Key pop-up</string>
    <string name="string_0x7f140c33">Preferences</string>
    <string name="string_0x7f140c34">Privacy</string>
    <string name="string_0x7f140c36">Privacy Policy</string>
    <string name="string_0x7f140c37">setting_privacy_voice_category_key</string>
    <string name="string_0x7f140c38">Voice</string>
    <string name="string_0x7f140c39">Use your contacts to spell names correctly</string>
    <string name="string_0x7f140c3a">Contact names</string>
    <string name="string_0x7f140c3e">Remember corrected words</string>
    <string name="string_0x7f140c3f">Delete</string>
    <string name="string_0x7f140c40">This will delete the selected words Rambler has learned from your past corrections</string>
    <string name="string_0x7f140c41">Delete words?</string>
    <string name="string_0x7f140c42">You don’t have any words in the voice correction list. Words you fix after dictating with Rambler will show here.</string>
    <string name="string_0x7f140c43">Export</string>
    <string name="string_0x7f140c44">Import</string>
    <string name="string_0x7f140c45">One word per line</string>
    <string name="string_0x7f140c46">Paste words to add to your voice correction list</string>
    <string name="string_0x7f140c47">No new words found</string>
    <string name="string_0x7f140c48">No words to export</string>
    <string name="string_0x7f140c49">Voice correction list</string>
    <string name="string_0x7f140c4a">Rambler learns from your contacts and from words you fix after dictating. Your personal dictionary is used for typing only.</string>
    <string name="string_0x7f140c4b">Rate Gboard</string>
    <string name="string_0x7f140c4c">Rate us</string>
    <string name="string_0x7f140c4d">Are you enjoying Gboard?</string>
    <string name="string_0x7f140c4e">Thanks for letting us know! Please rate us on the Play Store.</string>
    <string name="string_0x7f140c4f">Rate on Play Store</string>
    <string name="string_0x7f140c50">Fast</string>
    <string name="string_0x7f140c51">Slow</string>
    <string name="string_0x7f140c52">Repeat rate</string>
    <string name="string_0x7f140c53">0.25 sec</string>
    <string name="string_0x7f140c54">1 sec</string>
    <string name="string_0x7f140c55">Start repeating after</string>
    <string name="string_0x7f140c56">This setting is restricted in demo mode.</string>
    <string name="string_0x7f140c57">Automatically switch back to the letter keyboard after an apostrophe (\')</string>
    <string name="string_0x7f140c58">Auto-switch after apostrophes</string>
    <string name="string_0x7f140c59">Use Right Alt key to toggle between Korean and English</string>
    <string name="string_0x7f140c5a">Romanization settings</string>
    <string name="string_0x7f140c5b">Delete words by gliding left from \"Delete\" key</string>
    <string name="string_0x7f140c5c">Glide delete</string>
    <string name="string_0x7f140c5d">Glide across space bar to move cursor</string>
    <string name="string_0x7f140c5e">Glide cursor control</string>
    <string name="string_0x7f140c5f">Share Gboard</string>
    <string name="string_0x7f140c60">Use Shift key to toggle between Chinese and English</string>
    <string name="string_0x7f140c61">setting_shortcuts_category_key</string>
    <string name="string_0x7f140c62">Shortcuts</string>
    <string name="string_0x7f140c63">Show canonical romanization when a certain candidate is pressed</string>
    <string name="string_0x7f140c64">Show canonical romanization</string>
    <string name="string_0x7f140c65">Comma key</string>
    <string name="string_0x7f140c66">Show on keyboard for applicable languages</string>
    <string name="string_0x7f140c67">Show a button on the keyboard toolbar to open emoji keyboard</string>
    <string name="string_0x7f140c68">Show a button on the keyboard toolbar to open emoji keyboard. Only available in unfolded device state.</string>
    <string name="string_0x7f140c69">Emojis on toolbar</string>
    <string name="string_0x7f140c6a">Access emoji key with a dedicated key. This hides the language switch key.</string>
    <string name="string_0x7f140c6b">Show a dedicated key to access emoji</string>
    <string name="string_0x7f140c6c">Emoji key</string>
    <string name="string_0x7f140c6d">Change languages with a dedicated key. This hides the emoji key.</string>
    <string name="string_0x7f140c6e">Show a dedicated key to switch languages</string>
    <string name="string_0x7f140c6f">Language switch key</string>
    <string name="string_0x7f140c70">Show in app list</string>
    <string name="string_0x7f140c71">App icon</string>
    <string name="string_0x7f140c72">Period key</string>
    <string name="string_0x7f140c73">Show the keyboard toolbar while typing</string>
    <string name="string_0x7f140c74">Show toolbar</string>
    <string name="string_0x7f140c75">Show row of recently used emoji</string>
    <string name="string_0x7f140c76">Emoji in symbols keyboard</string>
    <string name="string_0x7f140c77">Show in suggestion strip</string>
    <string name="string_0x7f140c78">Word suggestions</string>
    <string name="string_0x7f140c79">Layouts, keyboard shortcuts and modifier keys</string>
    <string name="string_0x7f140c7a">System physical keyboard settings</string>
    <string name="string_0x7f140c7b">Use Gboard\'s spell checker to access spelling and grammar features</string>
    <string name="string_0x7f140c7c">Change default spell checker</string>
    <string name="string_0x7f140c7d">Simplified Chinese</string>
    <string name="string_0x7f140c7e">Play when tapping keys</string>
    <string name="string_0x7f140c7f">Sound</string>
    <string name="string_0x7f140c80">Volume</string>
    <string name="string_0x7f140c81">setting_spelling_and_grammar_category_key</string>
    <string name="string_0x7f140c82">Spelling &amp; grammar</string>
    <string name="string_0x7f140c83">Spelling</string>
    <string name="string_0x7f140c84">When the keyboard is set to split layout, some keys will be duplicated on both sides</string>
    <string name="string_0x7f140c85">Split layout to include duplicated keys</string>
    <string name="string_0x7f140c86">Show suggestions and access features</string>
    <string name="string_0x7f140c87">Suggestion strip</string>
    <string name="string_0x7f140c88">setting_suggestions_category_key</string>
    <string name="string_0x7f140c89">setting_suggestions_category_key_expression_settings</string>
    <string name="string_0x7f140c8a">Suggestions</string>
    <string name="string_0x7f140c8b">Suggestion strip</string>
    <string name="string_0x7f140c8c">Show on-screen keyboard while using physical keyboard</string>
    <string name="string_0x7f140c8d">Show on-screen keyboard while using the stylus in text fields</string>
    <string name="string_0x7f140c8f">setting_sync_clear_key</string>
    <string name="string_0x7f140c91">Theme</string>
    <string name="string_0x7f140c92">PixelBoard Settings</string>
    <string name="string_0x7f140c94">Terms of Service</string>
    <string name="string_0x7f140c95">Traditional Chinese</string>
    <string name="string_0x7f140c96">Translate</string>
    <string name="string_0x7f140c97">Use auto-correction</string>
    <string name="string_0x7f140c98">Use the microphone on your connected device</string>
    <string name="string_0x7f140c99">Bluetooth microphone</string>
    <string name="string_0x7f140c9a">PixelBoard Settings</string>
    <string name="string_0x7f140c9b">Used by personal apps</string>
    <string name="string_0x7f140c9c">Used by work apps</string>
    <string name="string_0x7f140c9d">setting_user_dictionary_category_key</string>
    <string name="string_0x7f140c9e">Learned words</string>
    <string name="string_0x7f140c9f">Vibrate on keypress</string>
    <string name="string_0x7f140ca0">Vibration strength on keypress</string>
    <string name="string_0x7f140ca1">All voice commands</string>
    <string name="string_0x7f140ca2">Snippets of your audio input on Gboard will be sent to and stored on Google servers to help improve speech recognition for everyone. This setting does not affect audio saved on your device or how Google processes, transcribes, and learns from your audio in real time</string>
    <string name="string_0x7f140ca3">\nLearn more</string>
    <string name="string_0x7f140ca4">Voice typing</string>
    <string name="string_0x7f140ca5">Used by work apps</string>
    <string name="string_0x7f140ca6">Work dictionary</string>
    <string name="string_0x7f140ca7">setting_writing_tools_category_key</string>
    <string name="string_0x7f140ca8">Writing tools</string>
    <string name="string_0x7f140ca9">Enable PI Model Override (v4p1xs)</string>
    <string name="string_0x7f140caa">PI Override Enabled Features</string>
    <string name="string_0x7f140cac">Zhuyin/Pinyin settings</string>
    <string name="string_0x7f140cad">Toggle between ortholinear and row-staggered layouts. Full-size keyboard is always staggered.</string>
    <string name="string_0x7f140cae">Staggered Zhuyin keyboard</string>
    <string name="string_0x7f140caf">Gboard settings are not available in this input field</string>
    <string name="string_0x7f140cb1">Settings</string>
    <string name="string_0x7f140cb2">suggestions_on_pk_category_key</string>
    <string name="string_0x7f140cb3">PK Suggestions</string>
    <string name="string_0x7f140cb4">System default</string>
    <string name="string_0x7f140cb5">System default (disabled)</string>
    <string name="string_0x7f140cb9">Collapse</string>
    <string name="string_0x7f140cba">Expand</string>
    <string name="string_0x7f140cbb">Learn more</string>
    <string name="string_0x7f140cbc" formatted="false">Play %1$s</string>
    <string name="string_0x7f140cbe">Settings</string>
    <string name="string_0x7f140cbf">All set!</string>
    <string name="string_0x7f140cc0" formatted="false">Step %d</string>
    <string name="string_0x7f140cc1">This input field does not support sharing Gboard</string>
    <string name="string_0x7f140cc2">Share through</string>
    <string name="string_0x7f140cc3">I\'m using Gboard to type. You can try it at:</string>
    <string name="string_0x7f140cc4">You\'re already using Gboard.</string>
    <string name="string_0x7f140cc5" formatted="false">You\'re already using Gboard in %1$s.</string>
    <string name="string_0x7f140cc6" formatted="false">You\'re already using Gboard in %1$s and %2$s.</string>
    <string name="string_0x7f140cc7" formatted="false">I\'m using Gboard to type in %1$s. You can try it at:</string>
    <string name="string_0x7f140cc8" formatted="false">I\'m using Gboard to type in %1$s and %2$s. You can try it at:</string>
    <string name="string_0x7f140cc9">Shift disabled</string>
    <string name="string_0x7f140cca">Shift enabled</string>
    <string name="string_0x7f140ccb">Shift enabled</string>
    <string name="string_0x7f140ccc">More symbols</string>
    <string name="string_0x7f140ccd">Shift</string>
    <string name="string_0x7f140cce">Toggle Chinese and English</string>
    <string name="string_0x7f140ccf">Shift locked</string>
    <string name="string_0x7f140cd0">Symbols</string>
    <string name="string_0x7f140cd1">Shift Tab</string>
    <string name="string_0x7f140cd2">Access clipboard</string>
    <string name="string_0x7f140cd3">Access Emoji</string>
    <string name="string_0x7f140cd4">Access Proofread</string>
    <string name="string_0x7f140cd5">Access Gboard settings</string>
    <string name="string_0x7f140cd6">Access list of system/apps shortcuts</string>
    <string name="string_0x7f140cd7">Access sign-to-text</string>
    <string name="string_0x7f140cd8">Access Quick Insert</string>
    <string name="string_0x7f140cd9">Access translate</string>
    <string name="string_0x7f140cda">Access Voice Typing</string>
    <string name="string_0x7f140cdb">Access Writing Tools</string>
    <string name="string_0x7f140cdc">Select suggestion on the toolbar</string>
    <string name="string_0x7f140cdd">Switch Languages</string>
    <string name="string_0x7f140cde">Start or stop the navigation mode</string>
    <string name="string_0x7f140cdf">Open the on-screen symbols keyboard</string>
    <string name="string_0x7f140ce0">Input Unicode characters</string>
    <string name="string_0x7f140ce1">Showing recently copied or captured content as candidate</string>
    <string name="string_0x7f140ce2">Show emoji keyboard</string>
    <string name="string_0x7f140ce3">Show voice commands</string>
    <string name="string_0x7f140ce4">Added to dictionary. Click the button on the right to undo the change.</string>
    <string name="string_0x7f140ce5">Show the physical keyboard toolbar while typing.</string>
    <string name="string_0x7f140ce6">Show physical keyboard toolbar</string>
    <string name="string_0x7f140ce7">Show detailed information for a clip item.</string>
    <string name="string_0x7f140ce8">Undo delete view shown.</string>
    <string name="string_0x7f140ce9">Showing floating keyboard</string>
    <string name="string_0x7f140cea" formatted="false">Showing %s</string>
    <string name="string_0x7f140ceb">Showing keyboard editing view</string>
    <string name="string_0x7f140cec" formatted="false">Showing %s keyboard</string>
    <string name="string_0x7f140ced">Showing left handed keyboard</string>
    <string name="string_0x7f140cee">Showing right handed keyboard</string>
    <string name="string_0x7f140cef">Showing split keyboard</string>
    <string name="string_0x7f140cf0">Showing text keyboard</string>
    <string name="string_0x7f140cf1">Minimize</string>
    <string name="string_0x7f140cf2">Minimize</string>
    <string name="string_0x7f140cf3">Double Pinyin - Intelligent ABC</string>
    <string name="string_0x7f140cf4">Double Pinyin - flyPY</string>
    <string name="string_0x7f140cf5">Double Pinyin - Pinyin PlusPlus</string>
    <string name="string_0x7f140cf6">Double Pinyin - Microsoft</string>
    <string name="string_0x7f140cf7">Double Pinyin - Unispim</string>
    <string name="string_0x7f140cf8">Double Pinyin - Ziranma</string>
    <string name="string_0x7f140cfb">Minimize keyboard</string>
    <string name="string_0x7f140cfc">Move camera preview</string>
    <string name="string_0x7f140cfd">Settings</string>
    <string name="string_0x7f140cfe">Show keyboard</string>
    <string name="string_0x7f140cff">Always set Sign-to-text as default</string>
    <string name="string_0x7f140d00">Hide sign-to-text</string>
    <string name="string_0x7f140d01">End</string>
    <string name="string_0x7f140d02">Remove last sentence</string>
    <string name="string_0x7f140d03">Remove last word</string>
    <string name="string_0x7f140d04">Undo</string>
    <string name="string_0x7f140d05">Translate your sign language into text for messages, notes, Gemini, and more</string>
    <string name="string_0x7f140d06">Sign-to-text uses your phone’s camera to capture video of you signing and translates it using an AI model. The original video never leaves your device, but points representing the movement of your body are sent to Google for processing and deleted after translation. This feature is in its early stages, and may make mistakes, so double-check the translations.</string>
    <string name="string_0x7f140d07">By using sign-to-text, you agree to &lt;linkable&gt;Google’s Terms of Service&lt;/linkable&gt;, &lt;linkable&gt;AI Prohibited Use Policy&lt;/linkable&gt;, and &lt;linkable&gt;Privacy Policy&lt;/linkable&gt;.</string>
    <string name="string_0x7f140d08">Sign-to-text</string>
    <string name="string_0x7f140d09">Signboard download failed, please try again.</string>
    <string name="string_0x7f140d0a">Video explaining what sign-to-text is and how to use it</string>
    <string name="string_0x7f140d0b" formatted="false">Downloading sign-to-text... %d%%</string>
    <string name="string_0x7f140d0c">Please let us know how we are doing.</string>
    <string name="string_0x7f140d0d">Illustration animation about where to find sign-to-text in Gboard</string>
    <string name="string_0x7f140d0e">Sign-to-text is running slowly. Try closing other apps or restarting your device.</string>
    <string name="string_0x7f140d0f">Poor lighting. Try moving to a brighter spot.</string>
    <string name="string_0x7f140d10">Bottom left corner</string>
    <string name="string_0x7f140d11">Bottom right corner</string>
    <string name="string_0x7f140d12">Close</string>
    <string name="string_0x7f140d13">Large</string>
    <string name="string_0x7f140d14">Medium</string>
    <string name="string_0x7f140d15">Move</string>
    <string name="string_0x7f140d16">Resize</string>
    <string name="string_0x7f140d17">Small</string>
    <string name="string_0x7f140d18">Top left corner</string>
    <string name="string_0x7f140d19">Top right corner</string>
    <string name="string_0x7f140d1a">X-small</string>
    <string name="string_0x7f140d1b">No internet connection</string>
    <string name="string_0x7f140d1c">Sign-to-text camera preview</string>
    <string name="string_0x7f140d1d">You can now use sign-to-text</string>
    <string name="string_0x7f140d1e">Translating...</string>
    <string name="string_0x7f140d1f">Sign now</string>
    <string name="string_0x7f140d20">Sign</string>
    <string name="string_0x7f140d21">Tap on sign-to-text again to launch</string>
    <string name="string_0x7f140d25">Single left book title mark</string>
    <string name="string_0x7f140d26">Single right book title mark</string>
    <string name="string_0x7f140d27">Skip</string>
    <string name="string_0x7f140d28">Slight pause mark</string>
    <string name="string_0x7f140d29" formatted="false">Switch to keyboard view to use %s</string>
    <string name="string_0x7f140d2a">Unsupported voice command</string>
    <string name="string_0x7f140d2b">Auto-fix commands are not supported</string>
    <string name="string_0x7f140d2c">Text composing commands are not supported</string>
    <string name="string_0x7f140d2d">Style rewriting commands are not supported</string>
    <string name="string_0x7f140d2e">Translation commands are not supported</string>
    <string name="string_0x7f140d2f">Just a moment. Still loading.</string>
    <string name="string_0x7f140d30">SmartEdit helps you add, remove, or replace words easily with just your voice.\n\nTo apply your edits, your editing commands and text that’s edited will be sent to Google and temporarily processed. No audio or voice data is sent.\n\nYour use of the SmartEdit feature in Gboard is subject to the Generative AI Terms of Service. To learn how your data is handled, visit the\nGoogle Privacy Policy.</string>
    <string name="string_0x7f140d32">SmartEdit with Gboard</string>
    <string name="string_0x7f140d33">Dismiss the banner</string>
    <string name="string_0x7f140d34">A promotion banner to introduce the new feature that supports editing text with voice</string>
    <string name="string_0x7f140d35" formatted="false">Next time, use AI and say:\n%1$s</string>
    <string name="string_0x7f140d36">Capitalize …</string>
    <string name="string_0x7f140d37">Change … to …</string>
    <string name="string_0x7f140d38">Insert … after …</string>
    <string name="string_0x7f140d39">Insert … before …</string>
    <string name="string_0x7f140d3a">Lowercase …</string>
    <string name="string_0x7f140d3b">Remove …</string>
    <string name="string_0x7f140d3c">More</string>
    <string name="string_0x7f140d3d">Emoji keyboard</string>
    <string name="string_0x7f140d3e">ALL_SUB_CATEGORY</string>
    <string name="string_0x7f140d3f">smiley_keyboard_subcategory_selected_str</string>
    <string name="string_0x7f140d43">^|\\</string>
    <string name="string_0x7f140d44">9 ^ | \\</string>
    <string name="string_0x7f140d45">Uh oh, something went wrong!</string>
    <string name="string_0x7f140d46">Space</string>
    <string name="string_0x7f140d47">android_software_xr_api_spatial</string>
    <string name="string_0x7f140d49">device</string>
    <string name="string_0x7f140d4a">device_size</string>
    <string name="string_0x7f140d4b">expressions</string>
    <string name="string_0x7f140d4c">four_or_more_letter_rows</string>
    <string name="string_0x7f140d4d">keyboard_mode</string>
    <string name="string_0x7f140d4e">layout_9key_split</string>
    <string name="string_0x7f140d4f">orientation</string>
    <string name="string_0x7f140d50">physical_keyboard</string>
    <string name="string_0x7f140d51">pk_simulator_vk_ready</string>
    <string name="string_0x7f140d52">renderable_saudi_riyal</string>
    <string name="string_0x7f140d53">show_secondary_digits</string>
    <string name="string_0x7f140d54">true</string>
    <string name="string_0x7f140d55">burmese_zawgyi</string>
    <string name="string_0x7f140d56">PixelBoard Spell Checker</string>
    <string name="string_0x7f140d5a">Underline grammatical errors in blue</string>
    <string name="string_0x7f140d5b">Grammar check</string>
    <string name="string_0x7f140d5c">Show button that lets you fix grammar, spelling, and punctuation errors</string>
    <string name="string_0x7f140d5d">Proofread</string>
    <string name="string_0x7f140d5e">PixelBoard Spell Checker</string>
    <string name="string_0x7f140d5f">Look up contact names</string>
    <string name="string_0x7f140d60">PixelBoard Spell Checker Settings</string>
    <string name="split_1244338116">Additional module (FingerSpelling)</string>
    <string name="split_1377033522">Additional module (Tenor Animation)</string>
    <string name="split_n1675184395">Additional module (Dictation)</string>
    <string name="split_n567379174">Additional module (Brella)</string>
    <string name="string_0x7f140d68">PixelBoard Spell Checker Settings</string>
    <string name="string_0x7f140d69">The default width of the input area in dp for the split keyboard on devices other than large tablets (e.g., foldables, phones in landscape), excluding the middle blank space. Increasing this width reduces the width of the middle blank space, and vice versa. If the specified width is too large, the keyboard will fall back to normal mode.</string>
    <string name="string_0x7f140d6a">Default input area width of split keyboard (in dp)</string>
    <string name="string_0x7f140d6b">PixelBoard Spell Checker Settings</string>
    <string name="string_0x7f140d6c">Try the split keyboard</string>
    <string name="string_0x7f140d6d">Confirmation for duplicated keys removal shown.</string>
    <string name="string_0x7f140d6e">Duplicate keys removed. You can change this anytime.</string>
    <string name="string_0x7f140d6f">Tooltip suggests the user to remove duplicated keys.</string>
    <string name="string_0x7f140d73">This is an internal tool for improving Gboard typing quality. Click &lt;b&gt;&lt;linkable&gt;here&lt;/linkable&gt;&lt;/b&gt; for an explanation of the data collected by the report.</string>
    <string name="string_0x7f140d75">Recent Stickers</string>
    <string name="string_0x7f140d76">Sticker Keyboard</string>
    <string name="string_0x7f140d77">No stickers available</string>
    <string name="string_0x7f140d78">Add sticker packs</string>
    <string name="string_0x7f140d79">Manage stickers</string>
    <string name="string_0x7f140d7a">Reorder stickers</string>
    <string name="string_0x7f140d7b">Close sticker reorder activity</string>
    <string name="string_0x7f140d7c">Remove sticker pack</string>
    <string name="string_0x7f140d7d">Reorder sticker pack</string>
    <string name="string_0x7f140d7e">Added sticker packs</string>
    <string name="string_0x7f140d7f">All sticker packs</string>
    <string name="string_0x7f140d80">Reorder stickers</string>
    <string name="string_0x7f140d81">Back to browse packs</string>
    <string name="string_0x7f140d82">Explore packs</string>
    <string name="string_0x7f140d83">browse packs</string>
    <string name="string_0x7f140d84">You haven\'t used any stickers yet</string>
    <string name="string_0x7f140d85">No stickers found</string>
    <string name="string_0x7f140d86">Add pack</string>
    <string name="string_0x7f140d87">Added</string>
    <string name="string_0x7f140d88">Remove pack</string>
    <string name="string_0x7f140d89">Search stickers</string>
    <string name="string_0x7f140d8a">Stop voice typing</string>
    <string name="string_0x7f140d8b">ja_12keys_toggleflick_hiragana_alphabet</string>
    <string name="string_0x7f140d8c">ja_50keys</string>
    <string name="string_0x7f140d8d">ja_godan</string>
    <string name="string_0x7f140d8e">ja_qwerty_hiragana</string>
    <string name="string_0x7f140d8f">Dot</string>
    <string name="string_0x7f140d90">Horizontal</string>
    <string name="string_0x7f140d91">Left falling</string>
    <string name="string_0x7f140d92">Vertical</string>
    <string name="string_0x7f140d93">Wildcard</string>
    <string name="string_0x7f140d94">Turning</string>
    <string name="string_0x7f140d95">Use your stylus to write in any text field. Your handwriting will be converted to text that you can edit or delete.</string>
    <string name="string_0x7f140d96">Delete</string>
    <string name="string_0x7f140d97">Scratch out text to &lt;b&gt;delete&lt;/b&gt;</string>
    <string name="string_0x7f140d98">Use your stylus to scratch out a letter, word, or phrase to delete</string>
    <string name="string_0x7f140d99">Use your stylus to scratch out a word or phrase to delete it</string>
    <string name="string_0x7f140d9a">Insert</string>
    <string name="string_0x7f140d9b">Draw a caret to add a &lt;b&gt;new &lt;/b&gt;space</string>
    <string name="string_0x7f140d9c">Use your stylus to draw a caret or arrow where you\'d like to add new text</string>
    <string name="string_0x7f140d9d">Join/split</string>
    <string name="string_0x7f140d9e">Draw vertical lines to &lt;b&gt;join&lt;/b&gt; text or separate&lt;b&gt;words&lt;/b&gt;</string>
    <string name="string_0x7f140d9f">Draw a “|” between text to insert a space or merge the text before and after the space</string>
    <string name="string_0x7f140da0">New line</string>
    <string name="string_0x7f140da1" formatted="false">Draw down, then &lt;b&gt;%s&lt;/b&gt; between two words</string>
    <string name="string_0x7f140da2">left</string>
    <string name="string_0x7f140da3">right</string>
    <string name="string_0x7f140da4" formatted="false">Draw down, then %s with your stylus to move text to a new line</string>
    <string name="string_0x7f140da5">left</string>
    <string name="string_0x7f140da6">right</string>
    <string name="string_0x7f140da7">Reset</string>
    <string name="string_0x7f140da8">Select</string>
    <string name="string_0x7f140da9">Circle text to &lt;b&gt;select&lt;/b&gt;</string>
    <string name="string_0x7f140daa">Draw a circle around a letter, word, or phrase to select it</string>
    <string name="string_0x7f140dab">Try out your stylus</string>
    <string name="string_0x7f140dac">Write</string>
    <string name="string_0x7f140dad">Use your stylus and your handwriting is automatically converted to text</string>
    <string name="string_0x7f140dae">Try it</string>
    <string name="string_0x7f140daf">com.google.android.apps.inputmethod.latin.stylus.StylusSettingsActivity</string>
    <string name="string_0x7f140db0">More stylus options</string>
    <string name="string_0x7f140db1">Submit</string>
    <string name="string_0x7f140db3" formatted="false">%s</string>
    <string name="string_0x7f140db4">Multilingual typing</string>
    <string name="string_0x7f140db5">Afar</string>
    <string name="string_0x7f140db6">Abkhaz</string>
    <string name="string_0x7f140db7">Abron</string>
    <string name="string_0x7f140db8">Ambonese Malay</string>
    <string name="string_0x7f140db9">Acehnese</string>
    <string name="string_0x7f140dba">Saint Lucian Creole French</string>
    <string name="string_0x7f140dbb">Acholi</string>
    <string name="string_0x7f140dbc">Achterhoeks</string>
    <string name="string_0x7f140dbd">Dangme</string>
    <string name="string_0x7f140dbe">Amdo Tibetan</string>
    <string name="string_0x7f140dbf">Adyghe</string>
    <string name="string_0x7f140dc0">Ahirani</string>
    <string name="string_0x7f140dc1">Assyrian (Iraq)</string>
    <string name="string_0x7f140dc2">Assyrian (Syria)</string>
    <string name="string_0x7f140dc3">Ajagbe</string>
    <string name="string_0x7f140dc4">Akan</string>
    <string name="string_0x7f140dc5">Akuapem</string>
    <string name="string_0x7f140dc6">Asante</string>
    <string name="string_0x7f140dc7">Gheg Albanian</string>
    <string name="string_0x7f140dc8">Tosk Albanian</string>
    <string name="string_0x7f140dc9">Alur</string>
    <string name="string_0x7f140dca">Amis</string>
    <string name="string_0x7f140dcb">Aragonese</string>
    <string name="string_0x7f140dcc">Angika</string>
    <string name="string_0x7f140dcd">Anaang</string>
    <string name="string_0x7f140dce">Arabic (Gulf)</string>
    <string name="string_0x7f140dcf">Arabic (Bahrain)</string>
    <string name="string_0x7f140dd0">Arabic (Algeria)</string>
    <string name="string_0x7f140dd1">Arabic (Egypt)</string>
    <string name="string_0x7f140dd2">Arabic (Iraq)</string>
    <string name="string_0x7f140dd3">Arabic (Libya)</string>
    <string name="string_0x7f140dd4">Arabic (Morocco)</string>
    <string name="string_0x7f140dd5">Arabic (Mauritania)</string>
    <string name="string_0x7f140dd6">Arabic (Oman)</string>
    <string name="string_0x7f140dd7">Arabic (Saudi Arabia)</string>
    <string name="string_0x7f140dd8">Arabic (Sudan)</string>
    <string name="string_0x7f140dd9">Arabic (Chad)</string>
    <string name="string_0x7f140dda">Arabic (Tunisia)</string>
    <string name="string_0x7f140ddb">Arabic (Levant)</string>
    <string name="string_0x7f140ddc">Arabic (Yemen)</string>
    <string name="string_0x7f140ddd">Mapuche</string>
    <string name="string_0x7f140dde">Assamese (Latin)</string>
    <string name="string_0x7f140ddf">Asturian</string>
    <string name="string_0x7f140de0">Avar</string>
    <string name="string_0x7f140de1">Awadhi</string>
    <string name="string_0x7f140de2">Aymara (Bolivia)</string>
    <string name="string_0x7f140de3">Bashkir</string>
    <string name="string_0x7f140de4">Bahamian Creole</string>
    <string name="string_0x7f140de5">Balochi</string>
    <string name="string_0x7f140de6">Balochi (Latin)</string>
    <string name="string_0x7f140de7">Balinese (Latin)</string>
    <string name="string_0x7f140de8">Balinese (Aksara Bali)</string>
    <string name="string_0x7f140de9">Austro-Bavarian</string>
    <string name="string_0x7f140dea">Basaa</string>
    <string name="string_0x7f140deb">Bamum</string>
    <string name="string_0x7f140dec">Batak Toba</string>
    <string name="string_0x7f140ded">Ghomala</string>
    <string name="string_0x7f140dee">Southern Balochi</string>
    <string name="string_0x7f140def">Baoulé</string>
    <string name="string_0x7f140df0">Central Bikol</string>
    <string name="string_0x7f140df1">Bench (Latin)</string>
    <string name="string_0x7f140df2">Bench (Ge\'ez)</string>
    <string name="string_0x7f140df3">Belarusian</string>
    <string name="string_0x7f140df4">Bemba</string>
    <string name="string_0x7f140df5">Tamazight (Latin)</string>
    <string name="string_0x7f140df6">Tamazight (Tifinagh)</string>
    <string name="string_0x7f140df7">Betawi</string>
    <string name="string_0x7f140df8">Balti</string>
    <string name="string_0x7f140df9">Bagheli</string>
    <string name="string_0x7f140dfa">Mahasu Pahari</string>
    <string name="string_0x7f140dfb">Haryanvi</string>
    <string name="string_0x7f140dfc">Western Balochi</string>
    <string name="string_0x7f140dfd">Eastern Balochi</string>
    <string name="string_0x7f140dfe">Bagri (India)</string>
    <string name="string_0x7f140dff">Bagri (Pakistan)</string>
    <string name="string_0x7f140e00">Balkan Gagauz Turkish</string>
    <string name="string_0x7f140e01">Banggai</string>
    <string name="string_0x7f140e02">Bhili (Devanagari)</string>
    <string name="string_0x7f140e03">Bhili (Gujarati)</string>
    <string name="string_0x7f140e04">Bhojpuri</string>
    <string name="string_0x7f140e05">Bislama</string>
    <string name="string_0x7f140e06">Edo</string>
    <string name="string_0x7f140e07">Kannauji</string>
    <string name="string_0x7f140e08">Banjar</string>
    <string name="string_0x7f140e09">Buhid</string>
    <string name="string_0x7f140e0a">Pa\'O Karen</string>
    <string name="string_0x7f140e0b">Tai Dam (Tai Viet)</string>
    <string name="string_0x7f140e0c">Tai Dam (Latin)</string>
    <string name="string_0x7f140e0d">Bambara (Latin)</string>
    <string name="string_0x7f140e0e">Bambara (N\'Ko)</string>
    <string name="string_0x7f140e0f">Northern Betsimisaraka Malagasy</string>
    <string name="string_0x7f140e10">Bangla (Bangladesh)</string>
    <string name="string_0x7f140e11">Bangla (India)</string>
    <string name="string_0x7f140e12">Bangla (Latin)</string>
    <string name="string_0x7f140e13">Bundeli</string>
    <string name="string_0x7f140e14">Tibetan</string>
    <string name="string_0x7f140e15">Berom</string>
    <string name="string_0x7f140e16">Koronadal Blaan</string>
    <string name="string_0x7f140e17">Bishnupriya</string>
    <string name="string_0x7f140e18">Bakhtiari</string>
    <string name="string_0x7f140e19">Breton</string>
    <string name="string_0x7f140e1a">Brahui (Latin)</string>
    <string name="string_0x7f140e1b">Brahui (Arabic)</string>
    <string name="string_0x7f140e1c">Bodo (Latin)</string>
    <string name="string_0x7f140e1d">Bodo (Devanagari)</string>
    <string name="string_0x7f140e1e">Bodo (Bengali)</string>
    <string name="string_0x7f140e1f">Bosnian (Cyrillic)</string>
    <string name="string_0x7f140e20">Akoose</string>
    <string name="string_0x7f140e21">Batak Mandailing (Latin)</string>
    <string name="string_0x7f140e22">Batak Mandailing (Surat Batak)</string>
    <string name="string_0x7f140e23">Rinconada Bikol</string>
    <string name="string_0x7f140e24">Batak Simalungun (Latin)</string>
    <string name="string_0x7f140e25">Batak Simalungun (Surat Batak)</string>
    <string name="string_0x7f140e26">Karo</string>
    <string name="string_0x7f140e27">Alas</string>
    <string name="string_0x7f140e28">Ntcham</string>
    <string name="string_0x7f140e29">Buginese (Latin)</string>
    <string name="string_0x7f140e2a">Buginese (Lontara)</string>
    <string name="string_0x7f140e2b">Bulu-Bene</string>
    <string name="string_0x7f140e2c">Bangala</string>
    <string name="string_0x7f140e2d">Bukusu</string>
    <string name="string_0x7f140e2e">Buryat (Mongolia)</string>
    <string name="string_0x7f140e2f">Buryat (Russia)</string>
    <string name="string_0x7f140e30">Southern Betsimisaraka Malagasy</string>
    <string name="string_0x7f140e31">Valencian</string>
    <string name="string_0x7f140e32">Chavacano</string>
    <string name="string_0x7f140e33">Chopi</string>
    <string name="string_0x7f140e34">Chakma</string>
    <string name="string_0x7f140e35">Eastern Min</string>
    <string name="string_0x7f140e36">Chechen</string>
    <string name="string_0x7f140e37">Cebuano</string>
    <string name="string_0x7f140e38">Kiga</string>
    <string name="string_0x7f140e39">Chamorro</string>
    <string name="string_0x7f140e3a">Choctaw</string>
    <string name="string_0x7f140e3b">Cherokee (Uppercase Only)</string>
    <string name="string_0x7f140e3c">Cherokee (Uppercase and Lowercase)</string>
    <string name="string_0x7f140e3d">Chuwabu</string>
    <string name="string_0x7f140e3e">Western Cham (Cham)</string>
    <string name="string_0x7f140e3f">Western Cham (Latin)</string>
    <string name="string_0x7f140e40">Chokwe (Angola)</string>
    <string name="string_0x7f140e41">Chokwe (DRC)</string>
    <string name="string_0x7f140e42">Eastern Cham (Cham)</string>
    <string name="string_0x7f140e43">Eastern Cham (Latin)</string>
    <string name="string_0x7f140e44">Chaldean Neo-Aramaic</string>
    <string name="string_0x7f140e45">Hakha Chin</string>
    <string name="string_0x7f140e46">Montenegrin</string>
    <string name="string_0x7f140e47">Coptic</string>
    <string name="string_0x7f140e48">Capiznon</string>
    <string name="string_0x7f140e49">Cree (Syllabics)</string>
    <string name="string_0x7f140e4a">Cree (Latin)</string>
    <string name="string_0x7f140e4b">Crimean Tatar (Latin)</string>
    <string name="string_0x7f140e4c">Crimean Tatar (Cyrillic)</string>
    <string name="string_0x7f140e4d">Seychellois Creole</string>
    <string name="string_0x7f140e4e">Kashubian</string>
    <string name="string_0x7f140e4f">Chittagonian</string>
    <string name="string_0x7f140e50">Church Slavonic</string>
    <string name="string_0x7f140e51">Chuvash</string>
    <string name="string_0x7f140e52">Cuyonon</string>
    <string name="string_0x7f140e53">Dagbani</string>
    <string name="string_0x7f140e54">Dargwa</string>
    <string name="string_0x7f140e55">Dakhini</string>
    <string name="string_0x7f140e56">Dagaare</string>
    <string name="string_0x7f140e57">Dhundhari</string>
    <string name="string_0x7f140e58">Dinka</string>
    <string name="string_0x7f140e59">Zaza</string>
    <string name="string_0x7f140e5a">Zarma</string>
    <string name="string_0x7f140e5b">Dungan</string>
    <string name="string_0x7f140e5c">Dan</string>
    <string name="string_0x7f140e5d">Dogri (Latin)</string>
    <string name="string_0x7f140e5e">Dogri (Arabic)</string>
    <string name="string_0x7f140e5f">Dogri (Devanagari)</string>
    <string name="string_0x7f140e60">Gedeo</string>
    <string name="string_0x7f140e61">Drents</string>
    <string name="string_0x7f140e62">Lower Sorbian</string>
    <string name="string_0x7f140e63">Kadazandusun</string>
    <string name="string_0x7f140e64">Dotyali</string>
    <string name="string_0x7f140e65">Dhivehi</string>
    <string name="string_0x7f140e66">Jula (Latin)</string>
    <string name="string_0x7f140e67">Jula (N\'Ko)</string>
    <string name="string_0x7f140e68">Dazaga</string>
    <string name="string_0x7f140e69">Efik</string>
    <string name="string_0x7f140e6a">Emilian</string>
    <string name="string_0x7f140e6b">English (UK)</string>
    <string name="string_0x7f140e6c">English (US)</string>
    <string name="string_0x7f140e6d">Spanish (US)</string>
    <string name="string_0x7f140e6e">Estonian</string>
    <string name="string_0x7f140e6f">Basque</string>
    <string name="string_0x7f140e70">Ewondo</string>
    <string name="string_0x7f140e71">Extremaduran</string>
    <string name="string_0x7f140e72">Persian</string>
    <string name="string_0x7f140e73">Dari</string>
    <string name="string_0x7f140e74">Fang</string>
    <string name="string_0x7f140e75">Fantse</string>
    <string name="string_0x7f140e76">Kuhmareyi</string>
    <string name="string_0x7f140e77">Fula (Latin)</string>
    <string name="string_0x7f140e78">Fula (Adlam)</string>
    <string name="string_0x7f140e79">Filipino (Baybayin)</string>
    <string name="string_0x7f140e7a">Fijian</string>
    <string name="string_0x7f140e7b">Faroese</string>
    <string name="string_0x7f140e7c">Fon</string>
    <string name="string_0x7f140e7d">Adamawa Fulfulde</string>
    <string name="string_0x7f140e7e">Pulaar</string>
    <string name="string_0x7f140e7f">Fulfulde (Niger)</string>
    <string name="string_0x7f140e80">Friulian</string>
    <string name="string_0x7f140e81">Fulfulde (Nigeria)</string>
    <string name="string_0x7f140e82">Gagauz (Latin)</string>
    <string name="string_0x7f140e83">Gagauz (Cyrillic)</string>
    <string name="string_0x7f140e84">Southern Oromo</string>
    <string name="string_0x7f140e85">Gayo</string>
    <string name="string_0x7f140e86">Garhwali</string>
    <string name="string_0x7f140e87">Northern Grebo</string>
    <string name="string_0x7f140e88">Guadeloupean Creole</string>
    <string name="string_0x7f140e89">Guianan Creole</string>
    <string name="string_0x7f140e8a">Scottish Gaelic</string>
    <string name="string_0x7f140e8b">Mehri</string>
    <string name="string_0x7f140e8c">Godwari</string>
    <string name="string_0x7f140e8d">Ge\'ez</string>
    <string name="string_0x7f140e8e">Kiribati</string>
    <string name="string_0x7f140e8f">Kachi Koli</string>
    <string name="string_0x7f140e90">Gujari (Pakistan)</string>
    <string name="string_0x7f140e91">Gujari (India)</string>
    <string name="string_0x7f140e92">Galician</string>
    <string name="string_0x7f140e93">Gilaki</string>
    <string name="string_0x7f140e94">Gamo</string>
    <string name="string_0x7f140e95">Gondi (Devanagari)</string>
    <string name="string_0x7f140e96">Gondi (Telugu)</string>
    <string name="string_0x7f140e97">Gogo</string>
    <string name="string_0x7f140e98">Gorontalo</string>
    <string name="string_0x7f140e99">Gronings</string>
    <string name="string_0x7f140e9a">Ghanaian Pidgin</string>
    <string name="string_0x7f140e9b">Gor</string>
    <string name="string_0x7f140e9c">Garo (Latin)</string>
    <string name="string_0x7f140e9d">Garo (Bengali)</string>
    <string name="string_0x7f140e9e">Swiss German</string>
    <string name="string_0x7f140e9f">Alsatian</string>
    <string name="string_0x7f140ea0">Gujarati (Latin)</string>
    <string name="string_0x7f140ea1">Wayuu</string>
    <string name="string_0x7f140ea2">Farefare</string>
    <string name="string_0x7f140ea3">Gourmanché</string>
    <string name="string_0x7f140ea4">Gusii</string>
    <string name="string_0x7f140ea5">Manx</string>
    <string name="string_0x7f140ea6">Gulay</string>
    <string name="string_0x7f140ea7">Gurung</string>
    <string name="string_0x7f140ea8">Kalam Kohistani</string>
    <string name="string_0x7f140ea9">Guyanese Creole</string>
    <string name="string_0x7f140eaa">Hausa (Ghana)</string>
    <string name="string_0x7f140eab">Gorani</string>
    <string name="string_0x7f140eac">Eastern Oromo</string>
    <string name="string_0x7f140ead">Hakka</string>
    <string name="string_0x7f140eae">Ha</string>
    <string name="string_0x7f140eaf">Hawaiian</string>
    <string name="string_0x7f140eb0">Haya</string>
    <string name="string_0x7f140eb1">Hazaragi</string>
    <string name="string_0x7f140eb2">Hadiyya (Ge\'ez)</string>
    <string name="string_0x7f140eb3">Hadiyya (Latin)</string>
    <string name="string_0x7f140eb4">Hmu</string>
    <string name="string_0x7f140eb5">Hehe</string>
    <string name="string_0x7f140eb6">Hinglish</string>
    <string name="string_0x7f140eb8">Fiji Hindi (Latin)</string>
    <string name="string_0x7f140eb9">Fiji Hindi (Devanagari)</string>
    <string name="string_0x7f140eba">Hiligaynon</string>
    <string name="string_0x7f140ebb">Halbi (Devanagari)</string>
    <string name="string_0x7f140ebc">Halbi (Odia)</string>
    <string name="string_0x7f140ebd">Hmong</string>
    <string name="string_0x7f140ebe">Southern Hindko</string>
    <string name="string_0x7f140ebf">Chhattisgarhi</string>
    <string name="string_0x7f140ec0">Hani</string>
    <string name="string_0x7f140ec1">Hanunuo</string>
    <string name="string_0x7f140ec2">Northern Hindko</string>
    <string name="string_0x7f140ec3">Hiri Motu</string>
    <string name="string_0x7f140ec4">Harauti</string>
    <string name="string_0x7f140ec5">Hunsrik</string>
    <string name="string_0x7f140ec6">Upper Sorbian</string>
    <string name="string_0x7f140ec7">Haitian Creole</string>
    <string name="string_0x7f140ec8">Hawu</string>
    <string name="string_0x7f140ec9">Hawaiian Pidgin</string>
    <string name="string_0x7f140eca">Armenian</string>
    <string name="string_0x7f140ecb">Iban</string>
    <string name="string_0x7f140ecc">Ibibio</string>
    <string name="string_0x7f140ecd">Ebira</string>
    <string name="string_0x7f140ece">Igala</string>
    <string name="string_0x7f140ecf">Nuosu (Yi)</string>
    <string name="string_0x7f140ed0">Nuosu (Latin)</string>
    <string name="string_0x7f140ed1">Izon</string>
    <string name="string_0x7f140ed2">Ilocano</string>
    <string name="string_0x7f140ed3">Ingush</string>
    <string name="string_0x7f140ed4">Isoko</string>
    <string name="string_0x7f140ed5">Itawit</string>
    <string name="string_0x7f140ed6">Inuktitut (Syllabics)</string>
    <string name="string_0x7f140ed7">Inuktitut (Latin)</string>
    <string name="string_0x7f140ed8">Iu Mien</string>
    <string name="string_0x7f140ed9">Hebrew</string>
    <string name="string_0x7f140eda">Japanese</string>
    <string name="string_0x7f140edb">Jamaican Patois</string>
    <string name="string_0x7f140edc">Jambi Malay</string>
    <string name="string_0x7f140edd">Lojban</string>
    <string name="string_0x7f140ede">Yiddish (US)</string>
    <string name="string_0x7f140edf">Javanese (Latin)</string>
    <string name="string_0x7f140ee0">Banyumasan</string>
    <string name="string_0x7f140ee1">Javanese (Aksara Jawa)</string>
    <string name="string_0x7f140ee2">Georgian (Mkhedruli)</string>
    <string name="string_0x7f140ee3">Georgian (Khutsuri)</string>
    <string name="string_0x7f140ee4">Karakalpak (Latin)</string>
    <string name="string_0x7f140ee5">Karakalpak (Cyrillic)</string>
    <string name="string_0x7f140ee6">Jingpho</string>
    <string name="string_0x7f140ee7">Kamba</string>
    <string name="string_0x7f140ee8">Xaasongaxango</string>
    <string name="string_0x7f140ee9">Kabardian</string>
    <string name="string_0x7f140eea">Kabiye</string>
    <string name="string_0x7f140eeb">Kafa</string>
    <string name="string_0x7f140eec">Makonde</string>
    <string name="string_0x7f140eed">Cape Verdean Creole</string>
    <string name="string_0x7f140eee">Kekchi</string>
    <string name="string_0x7f140eef">Korku</string>
    <string name="string_0x7f140ef0">Kutchi</string>
    <string name="string_0x7f140ef1">Kumaoni</string>
    <string name="string_0x7f140ef2">Kongo</string>
    <string name="string_0x7f140ef3">Komering</string>
    <string name="string_0x7f140ef4">Kaingang</string>
    <string name="string_0x7f140ef5">Khasi</string>
    <string name="string_0x7f140ef6">Tai Lue</string>
    <string name="string_0x7f140ef7">Khams Tibetan</string>
    <string name="string_0x7f140ef8">Khowar</string>
    <string name="string_0x7f140ef9">Kikuyu</string>
    <string name="string_0x7f140efa">Kirmanjki</string>
    <string name="string_0x7f140efb">Kwanyama</string>
    <string name="string_0x7f140efc">Khmu</string>
    <string name="string_0x7f140efd">Eastern Pwo</string>
    <string name="string_0x7f140efe">Kazakh (Cyrillic)</string>
    <string name="string_0x7f140eff">Kazakh (Latin)</string>
    <string name="string_0x7f140f00">Kazakh (Arabic)</string>
    <string name="string_0x7f140f01">Kalaallisut</string>
    <string name="string_0x7f140f02">Khmer</string>
    <string name="string_0x7f140f03">Kimbundu</string>
    <string name="string_0x7f140f04">Khorasani Turkic (Latin)</string>
    <string name="string_0x7f140f05">Khorasani Turkic (Arabic)</string>
    <string name="string_0x7f140f06">Kannada (Latin)</string>
    <string name="string_0x7f140f07">Kankanaey</string>
    <string name="string_0x7f140f08">Koongo</string>
    <string name="string_0x7f140f09">Maharashtrian Konkani</string>
    <string name="string_0x7f140f0a">Korean</string>
    <string name="string_0x7f140f0b">Komi-Permyak</string>
    <string name="string_0x7f140f0c">Konkani (Latin)</string>
    <string name="string_0x7f140f0d">Konkani (Devanagari)</string>
    <string name="string_0x7f140f0e">Konkani (Kannada)</string>
    <string name="string_0x7f140f0f">Konzo</string>
    <string name="string_0x7f140f10">Kanuri</string>
    <string name="string_0x7f140f11">Karachay-Balkar</string>
    <string name="string_0x7f140f12">Krio</string>
    <string name="string_0x7f140f13">Karay-a</string>
    <string name="string_0x7f140f14">Karelian</string>
    <string name="string_0x7f140f15">Kurukh (Devanagari)</string>
    <string name="string_0x7f140f17">Kashmiri (Latin)</string>
    <string name="string_0x7f140f18">Kashmiri (Arabic)</string>
    <string name="string_0x7f140f19">Kashmiri (Devanagari)</string>
    <string name="string_0x7f140f1a">Kölsch</string>
    <string name="string_0x7f140f1b">Sgaw Karen</string>
    <string name="string_0x7f140f1c">Kambaata (Latin)</string>
    <string name="string_0x7f140f1d">Kambaata (Ge\'ez)</string>
    <string name="string_0x7f140f1e">Kikongo-Kituba</string>
    <string name="string_0x7f140f1f">Kumyk</string>
    <string name="string_0x7f140f20">Komi</string>
    <string name="string_0x7f140f21">Parkari Koli</string>
    <string name="string_0x7f140f22">Cornish</string>
    <string name="string_0x7f140f23">Khmer Surin</string>
    <string name="string_0x7f140f24">Kui</string>
    <string name="string_0x7f140f25">Kuvi (Latin)</string>
    <string name="string_0x7f140f26">Kuvi (Devanagari)</string>
    <string name="string_0x7f140f27">Kuvi (Odia)</string>
    <string name="string_0x7f140f28">Kuvi (Telugu)</string>
    <string name="string_0x7f140f29">Western Kayah (Kayah Li)</string>
    <string name="string_0x7f140f2a">Ladino</string>
    <string name="string_0x7f140f2b">Ladino (Israel)</string>
    <string name="string_0x7f140f2c">Lango</string>
    <string name="string_0x7f140f2d">Lama</string>
    <string name="string_0x7f140f2e">Lak</string>
    <string name="string_0x7f140f2f">Lendu</string>
    <string name="string_0x7f140f30">Lepcha (Lepcha)</string>
    <string name="string_0x7f140f31">Lepcha (Tibetan)</string>
    <string name="string_0x7f140f32">Ledo Kaili</string>
    <string name="string_0x7f140f33">Lezgian (Azerbaijan)</string>
    <string name="string_0x7f140f34">Lezgian (Russia)</string>
    <string name="string_0x7f140f35">Luganda</string>
    <string name="string_0x7f140f36">Lugbara</string>
    <string name="string_0x7f140f37">Lahu</string>
    <string name="string_0x7f140f38">Limburgish</string>
    <string name="string_0x7f140f39">Limbu (Devanagari)</string>
    <string name="string_0x7f140f3a">Limbu (Limbu)</string>
    <string name="string_0x7f140f3b">Ligurian</string>
    <string name="string_0x7f140f3c">Lisu</string>
    <string name="string_0x7f140f3d">Livonian</string>
    <string name="string_0x7f140f3e">Lampung Api</string>
    <string name="string_0x7f140f3f">Laki</string>
    <string name="string_0x7f140f40">Lakota</string>
    <string name="string_0x7f140f41">Ladin</string>
    <string name="string_0x7f140f42">Lambadi (Devanagari)</string>
    <string name="string_0x7f140f43">Lambadi (Kannada)</string>
    <string name="string_0x7f140f44">Lambadi (Telugu)</string>
    <string name="string_0x7f140f45">Lombard</string>
    <string name="string_0x7f140f46">Lingala (Angola)</string>
    <string name="string_0x7f140f47">Lingala (DRC)</string>
    <string name="string_0x7f140f48">Lao</string>
    <string name="string_0x7f140f49">Elhomwe</string>
    <string name="string_0x7f140f4a">Northern Luri</string>
    <string name="string_0x7f140f4b">Achomi</string>
    <string name="string_0x7f140f4c">Latgalian</string>
    <string name="string_0x7f140f4d">Luba-Katanga</string>
    <string name="string_0x7f140f4e">Luba-Kasai</string>
    <string name="string_0x7f140f4f">Luo</string>
    <string name="string_0x7f140f50">Mizo</string>
    <string name="string_0x7f140f51">Southern Luri</string>
    <string name="string_0x7f140f52">Laz (Latin)</string>
    <string name="string_0x7f140f53">Madurese</string>
    <string name="string_0x7f140f54">Magahi (India)</string>
    <string name="string_0x7f140f55">Maithili (India)</string>
    <string name="string_0x7f140f56">Maithili (Latin)</string>
    <string name="string_0x7f140f57">Makassarese (Latin)</string>
    <string name="string_0x7f140f58">Makassarese (Lontara)</string>
    <string name="string_0x7f140f59">Maasai</string>
    <string name="string_0x7f140f5a">North Moluccan Malay</string>
    <string name="string_0x7f140f5b">Massa</string>
    <string name="string_0x7f140f5c">Maba (Arabic)</string>
    <string name="string_0x7f140f5d">Maba (Latin)</string>
    <string name="string_0x7f140f5e">Moksha</string>
    <string name="string_0x7f140f5f">Maguindanao</string>
    <string name="string_0x7f140f60">Mandar</string>
    <string name="string_0x7f140f61">Melanau</string>
    <string name="string_0x7f140f62">Mende</string>
    <string name="string_0x7f140f63">Kedah Malay</string>
    <string name="string_0x7f140f64">Meru</string>
    <string name="string_0x7f140f65">Kelantan-Pattani Malay</string>
    <string name="string_0x7f140f66">Bangka Malay</string>
    <string name="string_0x7f140f67">Makassar Malay</string>
    <string name="string_0x7f140f68">Moba</string>
    <string name="string_0x7f140f69">Makhuwa-Meetto</string>
    <string name="string_0x7f140f6a">Meadow Mari</string>
    <string name="string_0x7f140f6b">Ma\'anyan</string>
    <string name="string_0x7f140f6c">Minangkabau</string>
    <string name="string_0x7f140f6d">Mandeali</string>
    <string name="string_0x7f140f6e">Dhatki</string>
    <string name="string_0x7f140f6f">Kituba</string>
    <string name="string_0x7f140f70">Malayalam (Latin)</string>
    <string name="string_0x7f140f71">Xong</string>
    <string name="string_0x7f140f72">Mongolian</string>
    <string name="string_0x7f140f73">Muna</string>
    <string name="string_0x7f140f74">Manipuri (Latin)</string>
    <string name="string_0x7f140f75">Manipuri (Bengali)</string>
    <string name="string_0x7f140f76">Manipuri (Meitei)</string>
    <string name="string_0x7f140f77">Mandinka</string>
    <string name="string_0x7f140f78">Northern Min</string>
    <string name="string_0x7f140f79">Mon</string>
    <string name="string_0x7f140f7a">Mongondow</string>
    <string name="string_0x7f140f7b">Mossi</string>
    <string name="string_0x7f140f7c">Marba</string>
    <string name="string_0x7f140f7d">Mamasa</string>
    <string name="string_0x7f140f7e">Manggarai</string>
    <string name="string_0x7f140f7f">Marathi (Latin)</string>
    <string name="string_0x7f140f80">Hill Mari</string>
    <string name="string_0x7f140f81">Maranao</string>
    <string name="string_0x7f140f82">Malay (Latin) (Brunei)</string>
    <string name="string_0x7f140f83">Malay (Latin) (Malaysia)</string>
    <string name="string_0x7f140f84">Malay (Latin) (Singapore)</string>
    <string name="string_0x7f140f85">Malay (Arabic) (Malaysia)</string>
    <string name="string_0x7f140f86">Malay (Arabic) (Brunei)</string>
    <string name="string_0x7f140f87">Sabah Malay</string>
    <string name="string_0x7f140f88">Muong</string>
    <string name="string_0x7f140f89">Mewari</string>
    <string name="string_0x7f140f8a">Mundang</string>
    <string name="string_0x7f140f8b">Musi</string>
    <string name="string_0x7f140f8c">International Phonetic Alphabet</string>
    <string name="string_0x7f140f8d">Malvi</string>
    <string name="string_0x7f140f8e">Marwari (Pakistan)</string>
    <string name="string_0x7f140f8f">Duri</string>
    <string name="string_0x7f140f90">Indus Kohistani</string>
    <string name="string_0x7f140f91">Sar</string>
    <string name="string_0x7f140f92">Hmong Daw</string>
    <string name="string_0x7f140f93">Erzya</string>
    <string name="string_0x7f140f94">Masaba</string>
    <string name="string_0x7f140f95">Mazanderani</string>
    <string name="string_0x7f140f96">Nauruan</string>
    <string name="string_0x7f140f97">Nahuatl</string>
    <string name="string_0x7f140f98">Southern Min (POJ)</string>
    <string name="string_0x7f140f99">Southern Min (TL)</string>
    <string name="string_0x7f140f9a">Neapolitan</string>
    <string name="string_0x7f140f9b">Ndau</string>
    <string name="string_0x7f140f9c">Northern Ndebele</string>
    <string name="string_0x7f140f9d">Low Saxon</string>
    <string name="string_0x7f140f9e">Nepali (Latin)</string>
    <string name="string_0x7f140f9f">Newari</string>
    <string name="string_0x7f140fa0">Ndonga</string>
    <string name="string_0x7f140fa1">Ngbaka Gbaya</string>
    <string name="string_0x7f140fa2">Lomwe</string>
    <string name="string_0x7f140fa3">Nias</string>
    <string name="string_0x7f140fa4">Ngaju</string>
    <string name="string_0x7f140fa5">Nandi</string>
    <string name="string_0x7f140fa6">Niuean</string>
    <string name="string_0x7f140fa7">Norwegian Nynorsk</string>
    <string name="string_0x7f140fa8">Nande</string>
    <string name="string_0x7f140fa9">Northern Thai</string>
    <string name="string_0x7f140faa">Nimadi</string>
    <string name="string_0x7f140fab">Southern Ndebele</string>
    <string name="string_0x7f140fac">Norman (France)</string>
    <string name="string_0x7f140fad">Guernsey Norman</string>
    <string name="string_0x7f140fae">Jersey Norman</string>
    <string name="string_0x7f140faf">Gallo</string>
    <string name="string_0x7f140fb0">Northern Sotho</string>
    <string name="string_0x7f140fb1">Nupe</string>
    <string name="string_0x7f140fb2">Nung</string>
    <string name="string_0x7f140fb3">Navajo</string>
    <string name="string_0x7f140fb4">Giryama</string>
    <string name="string_0x7f140fb5">Nyamwezi</string>
    <string name="string_0x7f140fb6">Nkore</string>
    <string name="string_0x7f140fb7">Nyoro</string>
    <string name="string_0x7f140fb8">Nyakyusa</string>
    <string name="string_0x7f140fb9">Occitan</string>
    <string name="string_0x7f140fba">Ojibwe (Latin)</string>
    <string name="string_0x7f140fbb">Ojibwe (Syllabics)</string>
    <string name="string_0x7f140fbc">Livvi-Karelian</string>
    <string name="string_0x7f140fbd">Odia (India)</string>
    <string name="string_0x7f140fbe">Odia (Latin)</string>
    <string name="string_0x7f140fbf">Ossetian</string>
    <string name="string_0x7f140fc0">Osage</string>
    <string name="string_0x7f140fc1">Punjabi (Arabic)</string>
    <string name="string_0x7f140fc2">Punjabi (Latin)</string>
    <string name="string_0x7f140fc3">Punjabi (Gurmukhi)</string>
    <string name="string_0x7f140fc4">Pangasinan</string>
    <string name="string_0x7f140fc5">Kapampangan</string>
    <string name="string_0x7f140fc6">Papiamentu (Bonaire and Curaçao)</string>
    <string name="string_0x7f140fc7">Papiamento (Aruba)</string>
    <string name="string_0x7f140fc8">Bouyei</string>
    <string name="string_0x7f140fc9">Picard</string>
    <string name="string_0x7f140fca">Nigerian Pidgin</string>
    <string name="string_0x7f140fcb">Pennsylvania Dutch</string>
    <string name="string_0x7f140fcc">Palatine German</string>
    <string name="string_0x7f140fcd">Pahari-Pothwari</string>
    <string name="string_0x7f140fce">Pokot</string>
    <string name="string_0x7f140fcf">Kohistani Shina</string>
    <string name="string_0x7f140fd0">Plateau Malagasy</string>
    <string name="string_0x7f140fd1">Pamona</string>
    <string name="string_0x7f140fd2">Piedmontese</string>
    <string name="string_0x7f140fd3">Papuan Malay</string>
    <string name="string_0x7f140fd4">Pontic Greek</string>
    <string name="string_0x7f140fd5">Guinea-Bissau Creole</string>
    <string name="string_0x7f140fd6">Parauk Wa</string>
    <string name="string_0x7f140fd7">Central Malay</string>
    <string name="string_0x7f140fd8">Southwestern Pashayi</string>
    <string name="string_0x7f140fd9">Southeastern Pashayi</string>
    <string name="string_0x7f140fda">Purepecha</string>
    <string name="string_0x7f140fdb">Quechua</string>
    <string name="string_0x7f140fdc">K\'iche\'</string>
    <string name="string_0x7f140fdd">Chimborazo Highland Kichwa</string>
    <string name="string_0x7f140fde">South Bolivian Quechua</string>
    <string name="string_0x7f140fdf">Ayacucho Quechua</string>
    <string name="string_0x7f140fe0">Cusco Quechua</string>
    <string name="string_0x7f140fe1">Qashqai</string>
    <string name="string_0x7f140fe2">Réunion Creole</string>
    <string name="string_0x7f140fe3">Rejang</string>
    <string name="string_0x7f140fe4">Rohingya</string>
    <string name="string_0x7f140fe5">Nyaturu</string>
    <string name="string_0x7f140fe6">Arakanese</string>
    <string name="string_0x7f140fe7">Rangpuri (Devanagari)</string>
    <string name="string_0x7f140fe8">Rangpuri (Bengali)</string>
    <string name="string_0x7f140fe9">Romansh</string>
    <string name="string_0x7f140fea">Balkan Romani (Bulgaria)</string>
    <string name="string_0x7f140feb">Balkan Romani (Macedonia)</string>
    <string name="string_0x7f140fec">Vlax Romani (Albania)</string>
    <string name="string_0x7f140fed">Vlax Romani (Romania)</string>
    <string name="string_0x7f140fee">Rundi</string>
    <string name="string_0x7f140fef">Rusyn</string>
    <string name="string_0x7f140ff0">Marwari (India)</string>
    <string name="string_0x7f140ff1">Sanskrit (Latin)</string>
    <string name="string_0x7f140ff2">Sakha</string>
    <string name="string_0x7f140ff3">Sasak (Latin)</string>
    <string name="string_0x7f140ff4">Sasak (Aksara Bali)</string>
    <string name="string_0x7f140ff5">Santali (Latin)</string>
    <string name="string_0x7f140ff6">Santali (Devanagari)</string>
    <string name="string_0x7f140ff7">Santali (Bengali)</string>
    <string name="string_0x7f140ff8">Santali (Ol Chiki)</string>
    <string name="string_0x7f140ff9">Saurashtra</string>
    <string name="string_0x7f140ffa">Ngambay</string>
    <string name="string_0x7f140ffb">Sardinian</string>
    <string name="string_0x7f140ffc">Sadri</string>
    <string name="string_0x7f140ffd">Shina</string>
    <string name="string_0x7f140ffe">Sicilian</string>
    <string name="string_0x7f140fff">Scots</string>
    <string name="string_0x7f141000">Sindhi (Latin)</string>
    <string name="string_0x7f141001">Sindhi (Arabic)</string>
    <string name="string_0x7f141002">Sindhi (Devanagari)</string>
    <string name="string_0x7f141003">Toraja-Sa\'dan</string>
    <string name="string_0x7f141004">Sassarese</string>
    <string name="string_0x7f141005">Southern Kurdish</string>
    <string name="string_0x7f141006">Northern Sami</string>
    <string name="string_0x7f141007">Cebaara Senoufo</string>
    <string name="string_0x7f141008">Sena</string>
    <string name="string_0x7f141009">Sango</string>
    <string name="string_0x7f14100a">Kipsigis</string>
    <string name="string_0x7f14100b">Surgujia</string>
    <string name="string_0x7f14100c">Samogitian</string>
    <string name="string_0x7f14100d">Sebat Bet Gurage</string>
    <string name="string_0x7f14100e">Shan</string>
    <string name="string_0x7f14100f">Sinhala</string>
    <string name="string_0x7f141010">Sidamo</string>
    <string name="string_0x7f141011">Surjapuri</string>
    <string name="string_0x7f141012">Sakalava Malagasy</string>
    <string name="string_0x7f141013">Saraiki (Urdu Arabic)</string>
    <string name="string_0x7f141014">Saraiki (Sindhi Arabic)</string>
    <string name="string_0x7f141015">Soninke</string>
    <string name="string_0x7f141016">Songe</string>
    <string name="string_0x7f141017">Southern Thai</string>
    <string name="string_0x7f141018">Supyire</string>
    <string name="string_0x7f141019">Serbian (Cyrillic)</string>
    <string name="string_0x7f14101a">Montenegrin (Latin)</string>
    <string name="string_0x7f14101b">Montenegrin (Cyrillic)</string>
    <string name="string_0x7f14101c">Serbian (Latin)</string>
    <string name="string_0x7f14101d">Sranan</string>
    <string name="string_0x7f14101e">Serer</string>
    <string name="string_0x7f14101f">Swazi (Swaziland)</string>
    <string name="string_0x7f141020">Swazi (South Africa)</string>
    <string name="string_0x7f141021">Sesotho (Lesotho)</string>
    <string name="string_0x7f141022">Silt\'e (Ge\'ez)</string>
    <string name="string_0x7f141023">Silt\'e (Latin)</string>
    <string name="string_0x7f141024">Siberian Tatar</string>
    <string name="string_0x7f141025">Sundanese (Latin)</string>
    <string name="string_0x7f141026">Sundanese (Arabic)</string>
    <string name="string_0x7f141027">Sundanese (Aksara Sunda)</string>
    <string name="string_0x7f141028">Sukuma</string>
    <string name="string_0x7f141029">Shekhawati</string>
    <string name="string_0x7f14102a">Upper Saxon</string>
    <string name="string_0x7f14102b">Classical Syriac</string>
    <string name="string_0x7f14102c">Sylheti (Bengali)</string>
    <string name="string_0x7f14102d">Sylheti (Latin)</string>
    <string name="string_0x7f14102e">Sylheti (Syloti Nagri)</string>
    <string name="string_0x7f14102f">Silesian</string>
    <string name="string_0x7f141030">Tamil (Latin)</string>
    <string name="string_0x7f141031">Tabasaran</string>
    <string name="string_0x7f141032">Eastern Tamang</string>
    <string name="string_0x7f141033">Aborlan</string>
    <string name="string_0x7f141034">Tulu</string>
    <string name="string_0x7f141035">Tai Nuea</string>
    <string name="string_0x7f141036">Tandroy-Mahafaly Malagasy</string>
    <string name="string_0x7f141037">Telugu (Latin)</string>
    <string name="string_0x7f141038">Temne</string>
    <string name="string_0x7f141039">Teso</string>
    <string name="string_0x7f14103a">Tetum</string>
    <string name="string_0x7f14103b">Thai</string>
    <string name="string_0x7f14103c">Tigrinya (Eritrea)</string>
    <string name="string_0x7f14103d">Tigrinya (Ethiopia)</string>
    <string name="string_0x7f14103e">Tiv</string>
    <string name="string_0x7f14103f">Tokelauan</string>
    <string name="string_0x7f141040">Tati</string>
    <string name="string_0x7f141041">Filipino (Latin)</string>
    <string name="string_0x7f141042">Klingon</string>
    <string name="string_0x7f141043">Tetela</string>
    <string name="string_0x7f141044">Talysh (Azerbaijan)</string>
    <string name="string_0x7f141045">Talysh (Iran)</string>
    <string name="string_0x7f141046">Talysh (Russia)</string>
    <string name="string_0x7f141047">Tswana (Botswana)</string>
    <string name="string_0x7f141048">Tongan</string>
    <string name="string_0x7f141049">Tok Pisin</string>
    <string name="string_0x7f14104a">Trinidadian Creole English</string>
    <string name="string_0x7f14104b">Kok Borok (Bengali)</string>
    <string name="string_0x7f14104c">Kok Borok (Latin)</string>
    <string name="string_0x7f14104d">Torwali</string>
    <string name="string_0x7f14104e">Tswa</string>
    <string name="string_0x7f14104f">Tausug</string>
    <string name="string_0x7f141050">Tooro</string>
    <string name="string_0x7f141051">Isan</string>
    <string name="string_0x7f141052">Tumbuka</string>
    <string name="string_0x7f141053">Turkana</string>
    <string name="string_0x7f141054">Tuvalu</string>
    <string name="string_0x7f141055">Tweants</string>
    <string name="string_0x7f141056">Tahitian</string>
    <string name="string_0x7f141057">Tuvan</string>
    <string name="string_0x7f141058">Tay</string>
    <string name="string_0x7f141059">Udmurt</string>
    <string name="string_0x7f14105a">Umbundu</string>
    <string name="string_0x7f14105b">Mundari (Devanagari)</string>
    <string name="string_0x7f14105c">Mundari (Latin)</string>
    <string name="string_0x7f14105d">Mundari (Bengali)</string>
    <string name="string_0x7f14105e">Mundari (Odia)</string>
    <string name="string_0x7f14105f">Urdu (Latin)</string>
    <string name="string_0x7f141060">Urum</string>
    <string name="string_0x7f141061">Uzbek (Latin)</string>
    <string name="string_0x7f141062">Uzbek (Cyrillic)</string>
    <string name="string_0x7f141063">Varhadi</string>
    <string name="string_0x7f141064">Vai</string>
    <string name="string_0x7f141065">Vasavi (Devanagari)</string>
    <string name="string_0x7f141066">Vasavi (Gujarati)</string>
    <string name="string_0x7f141067">Venda</string>
    <string name="string_0x7f141068">Venetian</string>
    <string name="string_0x7f141069">Veluws</string>
    <string name="string_0x7f14106a">Veps</string>
    <string name="string_0x7f14106b">Kutai Malay</string>
    <string name="string_0x7f14106c">West Flemish</string>
    <string name="string_0x7f14106d">East Franconian</string>
    <string name="string_0x7f14106e">Central Makhuwa</string>
    <string name="string_0x7f14106f">Võro</string>
    <string name="string_0x7f141070">Walloon</string>
    <string name="string_0x7f141071">Wolaytta</string>
    <string name="string_0x7f141072">Waray</string>
    <string name="string_0x7f141073">Wagdi</string>
    <string name="string_0x7f141074">Cameroon Pidgin</string>
    <string name="string_0x7f141075">Wanetsi</string>
    <string name="string_0x7f141076">Merwari</string>
    <string name="string_0x7f141077">Kalmyk Oirat</string>
    <string name="string_0x7f141078">Kaitag</string>
    <string name="string_0x7f141079">Mingrelian</string>
    <string name="string_0x7f14107a">Mingrelian (Latin)</string>
    <string name="string_0x7f14107b">Manado Malay</string>
    <string name="string_0x7f14107c">Kangri</string>
    <string name="string_0x7f14107d">Soga</string>
    <string name="string_0x7f14107e">Konkomba</string>
    <string name="string_0x7f14107f">Sherpa</string>
    <string name="string_0x7f141080">Yaka</string>
    <string name="string_0x7f141081">Yao</string>
    <string name="string_0x7f141082">Yiddish (Israel)</string>
    <string name="string_0x7f141083">Maay Maay</string>
    <string name="string_0x7f141084">Nenets</string>
    <string name="string_0x7f141085">Nheengatu</string>
    <string name="string_0x7f141086">Yucatec Maya</string>
    <string name="string_0x7f141087">Zhuang</string>
    <string name="string_0x7f141088">Zeelandic</string>
    <string name="string_0x7f141089">Zande</string>
    <string name="string_0x7f14108a">Yongbei Zhuang</string>
    <string name="string_0x7f14108b">Youjiang Zhuang</string>
    <string name="string_0x7f14108c">!?;,:\"()\'-/@_</string>
    <string name="string_0x7f14108d">Suggested queries are available</string>
    <string name="string_0x7f14108e" formatted="false">%1$s: %2$s</string>
    <string name="string_0x7f14108f">Touch &amp; hold to see how suggestions are generated</string>
    <string name="string_0x7f141090">Double-check suggestions before sharing personal info</string>
    <string name="string_0x7f141091" formatted="false">%1$s, %2$s</string>
    <string name="string_0x7f141092">Browsing History</string>
    <string name="string_0x7f141093">Search recently visited URLs</string>
    <string name="string_0x7f141094">Copy &amp; paste multiple items? Try Clipboard</string>
    <string name="string_0x7f141095">Search clipboard</string>
    <string name="string_0x7f141096">Search contacts</string>
    <string name="string_0x7f141097">Search emojis, GIFs and more</string>
    <string name="string_0x7f141098">OK</string>
    <string name="string_0x7f141099" formatted="false">To turn on and off Caps Lock, press Fn + %1$s</string>
    <string name="string_0x7f14109a">Images</string>
    <string name="string_0x7f14109b">Search local images</string>
    <string name="string_0x7f14109c">Proactive Assistance</string>
    <string name="string_0x7f14109d">Search proactive assistance</string>
    <string name="string_0x7f14109e">Search to insert</string>
    <string name="string_0x7f14109f">Whether to enable the Super Insert feature.</string>
    <string name="string_0x7f1410a1">Enable Super Insert</string>
    <string name="string_0x7f1410a2">Tools</string>
    <string name="string_0x7f1410a3">com.google.android.apps.inputmethod.libs.dataservice.superpacks</string>
    <string name="string_0x7f1410a4">Downloads</string>
    <string name="string_0x7f1410a5">Updating your typing experience</string>
    <string name="string_0x7f1410a7">Switch the handedness of the keyboard</string>
    <string name="string_0x7f1410a8">Switch</string>
    <string name="string_0x7f1410a9">Keyboard layout switched to tabletop mode</string>
    <string name="string_0x7f1410aa">Arrows</string>
    <string name="string_0x7f1410ab">Full width</string>
    <string name="string_0x7f1410ac">Symbol keyboard</string>
    <string name="string_0x7f1410ad">Symbol keyboard</string>
    <string name="string_0x7f1410ae">Brackets</string>
    <string name="string_0x7f1410af">General</string>
    <string name="string_0x7f1410b0">Mathematics</string>
    <string name="string_0x7f1410b1">Numbers</string>
    <string name="string_0x7f1410b2">Shapes</string>
    <string name="string_0x7f1410b6">,:;</string>
    <string name="string_0x7f1410b7">Symbols mode</string>
    <string name="string_0x7f1410b8">([{&amp;«„“</string>
    <string name="string_0x7f1410b9">¡¿\n\n</string>
    <string name="string_0x7f1410bb">#@&amp;._*</string>
    <string name="string_0x7f1410bc">,-:;</string>
    <string name="string_0x7f1410bd">\'-</string>
    <string name="string_0x7f1410bf">A promo to let users be aware of the system globe key.</string>
    <string name="string_0x7f1410c0">Switch keyboards with the new key below</string>
    <string name="string_0x7f1410c1">Change keyboards by tapping the new keyboard-switching key</string>
    <string name="string_0x7f1410c2">ro.com.google.ime.number_row</string>
    <string name="string_0x7f1410c3">ro.com.google.ime.vibration</string>
    <string name="string_0x7f1410c4">ro.com.google.ime.key_border</string>
    <string name="string_0x7f1410c5">ro.com.google.ime.bs_theme</string>
    <string name="string_0x7f1410c7">ro.com.google.ime.key_popup</string>
    <string name="string_0x7f1410c8">ro.com.google.ime.secondary_sym</string>
    <string name="string_0x7f1410c9">ro.com.google.ime.hideicon</string>
    <string name="string_0x7f1410ca">ro.com.google.ime.showicon</string>
    <string name="string_0x7f1410cc">Tab</string>
    <string name="string_0x7f1410ce">miss you</string>
    <string name="string_0x7f1410cf">wink</string>
    <string name="string_0x7f1410d0">awkward</string>
    <string name="string_0x7f1410d1">ew</string>
    <string name="string_0x7f1410d2">angry</string>
    <string name="string_0x7f1410d3">shocked</string>
    <string name="string_0x7f1410d4">why</string>
    <string name="string_0x7f1410d5">thumbs up</string>
    <string name="string_0x7f1410d6">wow</string>
    <string name="string_0x7f1410d7">ouch</string>
    <string name="string_0x7f1410d8">oops</string>
    <string name="string_0x7f1410d9">youre welcome</string>
    <string name="string_0x7f1410da">whatever</string>
    <string name="string_0x7f1410db">lazy</string>
    <string name="string_0x7f1410dc">stressed</string>
    <string name="string_0x7f1410dd">embarrassed</string>
    <string name="string_0x7f1410de">clapping</string>
    <string name="string_0x7f1410df">awesome</string>
    <string name="string_0x7f1410e0">jk</string>
    <string name="string_0x7f1410e1">good luck</string>
    <string name="string_0x7f1410e2">high five</string>
    <string name="string_0x7f1410e3">nervous</string>
    <string name="string_0x7f1410e4">duh</string>
    <string name="string_0x7f1410e5">hungry</string>
    <string name="string_0x7f1410e6">aww</string>
    <string name="string_0x7f1410e7">scared</string>
    <string name="string_0x7f1410e8">bored</string>
    <string name="string_0x7f1410e9">sigh</string>
    <string name="string_0x7f1410ea">kiss</string>
    <string name="string_0x7f1410eb">sad</string>
    <string name="string_0x7f1410ec">good night</string>
    <string name="string_0x7f1410ed">good morning</string>
    <string name="string_0x7f1410ee">confused</string>
    <string name="string_0x7f1410ef">chill out</string>
    <string name="string_0x7f1410f0">dance</string>
    <string name="string_0x7f1410f1">love</string>
    <string name="string_0x7f1410f2">happy</string>
    <string name="string_0x7f1410f3">cry</string>
    <string name="string_0x7f1410f4">yes</string>
    <string name="string_0x7f1410f5">no</string>
    <string name="string_0x7f1410f6">lol</string>
    <string name="string_0x7f1410f7">excited</string>
    <string name="string_0x7f1410f8">bye</string>
    <string name="string_0x7f1410f9">sorry</string>
    <string name="string_0x7f1410fa">congratulations</string>
    <string name="string_0x7f1410fb">annoyed</string>
    <string name="string_0x7f1410fc">sleepy</string>
    <string name="string_0x7f1410fd">hello</string>
    <string name="string_0x7f1410fe">hugs</string>
    <string name="string_0x7f1410ff">ok</string>
    <string name="string_0x7f141100">please</string>
    <string name="string_0x7f141101">thank you</string>
    <string name="string_0x7f141102">omg</string>
    <string name="string_0x7f141103">crazy</string>
    <string name="string_0x7f141104">shrug</string>
    <string name="string_0x7f141105">smile</string>
    <string name="string_0x7f141106">Search Tenor</string>
    <string name="string_0x7f141107">Gboard doesn’t support proofreading for one of the languages you’re using</string>
    <string name="string_0x7f141108">Gboard doesn’t support proofreading for one of the languages you’re using</string>
    <string name="string_0x7f141109">Download failed</string>
    <string name="string_0x7f14110a">Text editing</string>
    <string name="string_0x7f14110b">Text Copied</string>
    <string name="string_0x7f14110c">Cursor down</string>
    <string name="string_0x7f14110d">Disabled because empty editor</string>
    <string name="string_0x7f14110e">Disabled because no text selected</string>
    <string name="string_0x7f14110f">Move cursor to the head</string>
    <string name="string_0x7f141110">Move cursor to the end</string>
    <string name="string_0x7f141111">Close select mode</string>
    <string name="string_0x7f141112">Open select mode</string>
    <string name="string_0x7f141113">Cursor up</string>
    <string name="string_0x7f141114" formatted="false">The text copied at %1$s</string>
    <string name="string_0x7f141115">Text keyboard</string>
    <string name="string_0x7f141116">Text keyboard hidden</string>
    <string name="string_0x7f141117">Text recognizer error</string>
    <string name="string_0x7f141118">Failed to process results</string>
    <string name="string_0x7f141161" formatted="false">%d%%</string>
    <string name="string_0x7f141162">Adjust Brightness</string>
    <string name="string_0x7f141163">Pinch to Scale, Drag to Move</string>
    <string name="string_0x7f141164">Delete theme</string>
    <string name="string_0x7f141165">Are you sure you want to delete the theme?</string>
    <string name="string_0x7f141166">Edit theme</string>
    <string name="string_0x7f141167">Failed to load image</string>
    <string name="string_0x7f141168">No image picker apps available</string>
    <string name="string_0x7f141169">Unable to access image gallery</string>
    <string name="theme_builder_title">Create Keyboard Theme</string>
    <string name="string_0x7f14116b">Apply</string>
    <string name="string_0x7f14116c">Key borders</string>
    <string name="string_0x7f14116d">Appearance will follow system settings</string>
    <string name="string_0x7f14116e">None</string>
    <string name="string_0x7f14116f">Rectangular</string>
    <string name="string_0x7f141170">Rounded</string>
    <string name="string_0x7f141171">Key shape</string>
    <string name="theme_editor_title">Edit Keyboard Theme</string>
    <string name="string_0x7f141173">Dynamic color theme</string>
    <string name="string_0x7f141174">Dynamic Color</string>
    <string name="string_0x7f141175" formatted="false">%1$s theme %2$d</string>
    <string name="string_0x7f141176">Colors</string>
    <string name="string_0x7f141177">Default</string>
    <string name="string_0x7f141178">My themes</string>
    <string name="string_0x7f141179">System</string>
    <string name="string_0x7f14117a" formatted="false">Show more %s</string>
    <string name="string_0x7f14117b">Default dark theme</string>
    <string name="string_0x7f14117c">Default Dark</string>
    <string name="string_0x7f14117d">Default theme</string>
    <string name="string_0x7f14117e">Default</string>
    <string name="string_0x7f14117f">Default auto theme</string>
    <string name="string_0x7f141180">System Auto</string>
    <string name="string_0x7f141181">theme_package_metadata_android_xr_dark_base.binarypb</string>
    <string name="string_0x7f141182">theme_package_metadata_android_xr_light_base.binarypb</string>
    <string name="string_0x7f141183">theme_package_metadata_dynamic_color_dark_base.binarypb</string>
    <string name="string_0x7f141184">theme_package_metadata_dynamic_color_light_base.binarypb</string>
    <string name="string_0x7f141185">theme_package_metadata_material3_dark_base.binarypb</string>
    <string name="string_0x7f141186">theme_package_metadata_material3_light_base.binarypb</string>
    <string name="string_0x7f141187">Create keyboard theme with my image</string>
    <string name="string_0x7f141188">Theme settings</string>
    <string name="string_0x7f141189">Theme settings are not available in this input field</string>
    <string name="string_0x7f14118a" formatted="false">Remove duplicate %1$s, %2$s and %3$s keys?</string>
    <string name="string_0x7f14118b">Negative feedback</string>
    <string name="string_0x7f14118c">Positive feedback</string>
    <string name="string_0x7f14118d">Thanks for the feedback!</string>
    <string name="string_0x7f14118e">Tilde</string>
    <string name="string_0x7f141191">Change keyboard</string>
    <string name="string_0x7f141192">Cannot remove all languages</string>
    <string name="string_0x7f141193">Cannot unselect all layouts</string>
    <string name="string_0x7f141194" formatted="false">The key \'%1$s\' is already assigned to \'%2$s\'</string>
    <string name="string_0x7f141195">Waiting for the language to be downloaded...</string>
    <string name="string_0x7f141196">Failed to download this language</string>
    <string name="string_0x7f141197">Please choose to create a bug or update an existing one</string>
    <string name="string_0x7f141198">Error building keyboard bug report</string>
    <string name="string_0x7f141199">Please input the existing bug’s ID</string>
    <string name="string_0x7f14119a">Please input the bug’s title</string>
    <string name="string_0x7f14119b">No permission to enable:</string>
    <string name="string_0x7f14119c">No permission to enable:\nVoice typing</string>
    <string name="string_0x7f14119d">This application has disabled scrubbing</string>
    <string name="string_0x7f14119e">Emoji search data unavailable</string>
    <string name="string_0x7f14119f">Emoji search doesn\'t work for the language</string>
    <string name="string_0x7f1411a0">Handwriting to text is not yet supported on this device</string>
    <string name="string_0x7f1411a1">Handwriting to text is not supported when screen reader is active</string>
    <string name="string_0x7f1411a2">Double-tap to caps lock</string>
    <string name="string_0x7f1411a3">Hold and drag to move toolbar</string>
    <string name="string_0x7f1411a4">alt</string>
    <string name="string_0x7f1411a5">1</string>
    <string name="string_0x7f1411a6">+</string>
    <string name="string_0x7f1411a9">https://www.google.com/policies/terms/</string>
    <string name="string_0x7f1411aa">Standard voice typing</string>
    <string name="string_0x7f1411ab">Translate</string>
    <string name="string_0x7f1411ac">This text field does not support translate</string>
    <string name="string_0x7f1411ad">Connecting to Google Translate server</string>
    <string name="string_0x7f1411ae">Cannot connect to Google Translate server</string>
    <string name="string_0x7f1411af">Detect language</string>
    <string name="string_0x7f1411b0">Translate from</string>
    <string name="string_0x7f1411b1">Translate to</string>
    <string name="string_0x7f1411b2">Network unavailable</string>
    <string name="string_0x7f1411b3">Type here to translate</string>
    <string name="string_0x7f1411b4">Enter text</string>
    <string name="string_0x7f1411b5">Translate board.</string>
    <string name="string_0x7f1411b6">Tap to expand source language list.</string>
    <string name="string_0x7f1411b7" formatted="false">Translate text from %s</string>
    <string name="string_0x7f1411b8">Swap languages</string>
    <string name="string_0x7f1411b9">Tap to expand target language list.</string>
    <string name="string_0x7f1411ba" formatted="false">Translate text to %s</string>
    <string name="string_0x7f1411bb">The text that you type into the translate box will be sent to Google for translation. Learn More.</string>
    <string name="string_0x7f1411bc">Using Google Translate</string>
    <string name="string_0x7f1411bd">Single character candidates, on</string>
    <string name="string_0x7f1411be">Single character candidates, off</string>
    <string name="string_0x7f1411bf">T U V</string>
    <string name="string_0x7f1411c0" formatted="false">Remove duplicate %1$s and %2$s keys?</string>
    <string name="string_0x7f1411c1">Alphabet</string>
    <string name="string_0x7f1411c2">Hiragana</string>
    <string name="string_0x7f1411c3">This text field does not support undo</string>
    <string name="string_0x7f1411c4">Undo text or actions anytime from the menu</string>
    <string name="string_0x7f1411c5">The undo and redo chips are also available from the access point.</string>
    <string name="string_0x7f1411c6">No more actions to undo</string>
    <string name="string_0x7f1411c7" formatted="false">%d items deleted</string>
    <string name="string_0x7f1411c8">1 item deleted</string>
    <string name="string_0x7f1411c9">undo=false</string>
    <string name="string_0x7f1411ca">Undo</string>
    <string name="string_0x7f1411cb">Undo</string>
    <string name="string_0x7f1411cc">When enabled, Gboard stops handling the CTRL+Z key sequence. Instead, the app will handle it.</string>
    <string name="string_0x7f1411cd">Suppress physical keyboard handling for undo</string>
    <string name="string_0x7f1411ce">quotation mark</string>
    <string name="string_0x7f1411cf">Number sign</string>
    <string name="string_0x7f1411d0">Dollar sign</string>
    <string name="string_0x7f1411d1">Percent sign</string>
    <string name="string_0x7f1411d2">Ampersand</string>
    <string name="string_0x7f1411d3">Apostrophe</string>
    <string name="string_0x7f1411d4">Period</string>
    <string name="string_0x7f1411d5">slash</string>
    <string name="string_0x7f1411d6">less-than sign</string>
    <string name="string_0x7f1411d7">greater-than sign</string>
    <string name="string_0x7f1411d8">Backslash</string>
    <string name="string_0x7f1411d9">circumflex accent</string>
    <string name="string_0x7f1411da">underline</string>
    <string name="string_0x7f1411db">grave accent</string>
    <string name="string_0x7f1411dc">Left curly bracket</string>
    <string name="string_0x7f1411dd">vertical line</string>
    <string name="string_0x7f1411de">Right curly bracket</string>
    <string name="string_0x7f1411df">Inverted exclamation mark</string>
    <string name="string_0x7f1411e0">Pound sign</string>
    <string name="string_0x7f1411e1">currency sign</string>
    <string name="string_0x7f1411e2">section sign</string>
    <string name="string_0x7f1411e3">Feminine ordinal indicator</string>
    <string name="string_0x7f1411e4">Left-pointing double angle quotation mark</string>
    <string name="string_0x7f1411e5">Micro sign</string>
    <string name="string_0x7f1411e6">pilcrow sign</string>
    <string name="string_0x7f1411e7">Superscript one</string>
    <string name="string_0x7f1411e8">Masculine ordinal indicator</string>
    <string name="string_0x7f1411e9">Right-pointing double angle quotation mark</string>
    <string name="string_0x7f1411ea">Inverted question mark</string>
    <string name="string_0x7f1411eb">Sharp S</string>
    <string name="string_0x7f1411ec">A, grave</string>
    <string name="string_0x7f1411ed">A, acute</string>
    <string name="string_0x7f1411ee">A, circumflex</string>
    <string name="string_0x7f1411ef">A, tilde</string>
    <string name="string_0x7f1411f0">A, diaeresis</string>
    <string name="string_0x7f1411f1">A, ring above</string>
    <string name="string_0x7f1411f2">A, E, ligature</string>
    <string name="string_0x7f1411f3">C, cedilla</string>
    <string name="string_0x7f1411f4">E, grave</string>
    <string name="string_0x7f1411f5">E, acute</string>
    <string name="string_0x7f1411f6">E, circumflex</string>
    <string name="string_0x7f1411f7">E, diaeresis</string>
    <string name="string_0x7f1411f8">I, grave</string>
    <string name="string_0x7f1411f9">I, acute</string>
    <string name="string_0x7f1411fa">I, circumflex</string>
    <string name="string_0x7f1411fb">I, diaeresis</string>
    <string name="string_0x7f1411fc">Eth</string>
    <string name="string_0x7f1411fd">N, tilde</string>
    <string name="string_0x7f1411fe">O, grave</string>
    <string name="string_0x7f1411ff">O, acute</string>
    <string name="string_0x7f141200">O, circumflex</string>
    <string name="string_0x7f141201">O, tilde</string>
    <string name="string_0x7f141202">O, diaeresis</string>
    <string name="string_0x7f141203">O, stroke</string>
    <string name="string_0x7f141204">U, grave</string>
    <string name="string_0x7f141205">U, acute</string>
    <string name="string_0x7f141206">U, circumflex</string>
    <string name="string_0x7f141207">U, diaeresis</string>
    <string name="string_0x7f141208">Y, acute</string>
    <string name="string_0x7f141209">Thorn</string>
    <string name="string_0x7f14120a">Y, diaeresis</string>
    <string name="string_0x7f14120b">A, macron</string>
    <string name="string_0x7f14120c">A, breve</string>
    <string name="string_0x7f14120d">A, ogonek</string>
    <string name="string_0x7f14120e">C, acute</string>
    <string name="string_0x7f14120f">C, circumflex</string>
    <string name="string_0x7f141210">C, dot above</string>
    <string name="string_0x7f141211">C, caron</string>
    <string name="string_0x7f141212">D, caron</string>
    <string name="string_0x7f141213">D, stroke</string>
    <string name="string_0x7f141214">E, macron</string>
    <string name="string_0x7f141215">E, breve</string>
    <string name="string_0x7f141216">E, dot above</string>
    <string name="string_0x7f141217">E, ogonek</string>
    <string name="string_0x7f141218">E, caron</string>
    <string name="string_0x7f141219">G, circumflex</string>
    <string name="string_0x7f14121a">G, breve</string>
    <string name="string_0x7f14121b">G, dot above</string>
    <string name="string_0x7f14121c">G, cedilla</string>
    <string name="string_0x7f14121d">H, circumflex</string>
    <string name="string_0x7f14121e">H, stroke</string>
    <string name="string_0x7f14121f">I, tilde</string>
    <string name="string_0x7f141220">I, macron</string>
    <string name="string_0x7f141221">I, breve</string>
    <string name="string_0x7f141222">I, ogonek</string>
    <string name="string_0x7f141223">Dotless I</string>
    <string name="string_0x7f141224">I, J, ligature</string>
    <string name="string_0x7f141225">J, circumflex</string>
    <string name="string_0x7f141226">K, cedilla</string>
    <string name="string_0x7f141227">Kra</string>
    <string name="string_0x7f141228">L, acute</string>
    <string name="string_0x7f141229">L, cedilla</string>
    <string name="string_0x7f14122a">L, caron</string>
    <string name="string_0x7f14122b">L, middle dot</string>
    <string name="string_0x7f14122c">L, stroke</string>
    <string name="string_0x7f14122d">N, acute</string>
    <string name="string_0x7f14122e">N, cedilla</string>
    <string name="string_0x7f14122f">N, caron</string>
    <string name="string_0x7f141230">N, preceded by apostrophe</string>
    <string name="string_0x7f141231">Eng</string>
    <string name="string_0x7f141232">O, macron</string>
    <string name="string_0x7f141233">O, breve</string>
    <string name="string_0x7f141234">O, double acute</string>
    <string name="string_0x7f141235">O, E, ligature</string>
    <string name="string_0x7f141236">R, acute</string>
    <string name="string_0x7f141237">R, cedilla</string>
    <string name="string_0x7f141238">R, caron</string>
    <string name="string_0x7f141239">S, acute</string>
    <string name="string_0x7f14123a">S, circumflex</string>
    <string name="string_0x7f14123b">S, cedilla</string>
    <string name="string_0x7f14123c">S, caron</string>
    <string name="string_0x7f14123d">T, cedilla</string>
    <string name="string_0x7f14123e">T, caron</string>
    <string name="string_0x7f14123f">T, stroke</string>
    <string name="string_0x7f141240">U, tilde</string>
    <string name="string_0x7f141241">U, macron</string>
    <string name="string_0x7f141242">U, breve</string>
    <string name="string_0x7f141243">U, ring above</string>
    <string name="string_0x7f141244">U, double acute</string>
    <string name="string_0x7f141245">U, ogonek</string>
    <string name="string_0x7f141246">W, circumflex</string>
    <string name="string_0x7f141247">Y, circumflex</string>
    <string name="string_0x7f141248">Z, acute</string>
    <string name="string_0x7f141249">Z, dot above</string>
    <string name="string_0x7f14124a">Z, caron</string>
    <string name="string_0x7f14124b">Long S</string>
    <string name="string_0x7f14124c">O, horn</string>
    <string name="string_0x7f14124d">U, horn</string>
    <string name="string_0x7f14124e">S, comma below</string>
    <string name="string_0x7f14124f">T, comma below</string>
    <string name="string_0x7f141250">Schwa</string>
    <string name="string_0x7f141251">A, dot below</string>
    <string name="string_0x7f141252">A, hook above</string>
    <string name="string_0x7f141253">A, circumflex and acute</string>
    <string name="string_0x7f141254">A, circumflex and grave</string>
    <string name="string_0x7f141255">A, circumflex and hook above</string>
    <string name="string_0x7f141256">A, circumflex and tilde</string>
    <string name="string_0x7f141257">A, circumflex and dot below</string>
    <string name="string_0x7f141258">A, breve and acute</string>
    <string name="string_0x7f141259">A, breve and grave</string>
    <string name="string_0x7f14125a">A, breve and hook above</string>
    <string name="string_0x7f14125b">A, breve and tilde</string>
    <string name="string_0x7f14125c">A, breve and dot below</string>
    <string name="string_0x7f14125d">E, dot below</string>
    <string name="string_0x7f14125e">E, hook above</string>
    <string name="string_0x7f14125f">E, tilde</string>
    <string name="string_0x7f141260">E, circumflex and acute</string>
    <string name="string_0x7f141261">E, circumflex and grave</string>
    <string name="string_0x7f141262">E, circumflex and hook above</string>
    <string name="string_0x7f141263">E, circumflex and tilde</string>
    <string name="string_0x7f141264">E, circumflex and dot below</string>
    <string name="string_0x7f141265">I, hook above</string>
    <string name="string_0x7f141266">I, dot below</string>
    <string name="string_0x7f141267">O, dot below</string>
    <string name="string_0x7f141268">O, hook above</string>
    <string name="string_0x7f141269">O, circumflex and acute</string>
    <string name="string_0x7f14126a">O, circumflex and grave</string>
    <string name="string_0x7f14126b">O, circumflex and hook above</string>
    <string name="string_0x7f14126c">O, circumflex and tilde</string>
    <string name="string_0x7f14126d">O, circumflex and dot below</string>
    <string name="string_0x7f14126e">O, horn and acute</string>
    <string name="string_0x7f14126f">O, horn and grave</string>
    <string name="string_0x7f141270">O, horn and hook above</string>
    <string name="string_0x7f141271">O, horn and tilde</string>
    <string name="string_0x7f141272">O, horn and dot below</string>
    <string name="string_0x7f141273">U, dot below</string>
    <string name="string_0x7f141274">U, hook above</string>
    <string name="string_0x7f141275">U, horn and acute</string>
    <string name="string_0x7f141276">U, horn and grave</string>
    <string name="string_0x7f141277">U, horn and hook above</string>
    <string name="string_0x7f141278">U, horn and tilde</string>
    <string name="string_0x7f141279">U, horn and dot below</string>
    <string name="string_0x7f14127a">Y, grave</string>
    <string name="string_0x7f14127b">Y, dot below</string>
    <string name="string_0x7f14127c">Y, hook above</string>
    <string name="string_0x7f14127d">Y, tilde</string>
    <string name="string_0x7f14127e">horizontal bar</string>
    <string name="string_0x7f14127f">Single low-9 quotation mark</string>
    <string name="string_0x7f141280">Dagger</string>
    <string name="string_0x7f141281">Double dagger</string>
    <string name="string_0x7f141282">bullet</string>
    <string name="string_0x7f141283">two dot leader</string>
    <string name="string_0x7f141284">Per mille sign</string>
    <string name="string_0x7f141285">Prime</string>
    <string name="string_0x7f141286">Double prime</string>
    <string name="string_0x7f141287">Single left-pointing angle quotation mark</string>
    <string name="string_0x7f141288">Single right-pointing angle quotation mark</string>
    <string name="string_0x7f141289">reference mark</string>
    <string name="string_0x7f14128a">overline</string>
    <string name="string_0x7f14128b">double question mark</string>
    <string name="string_0x7f14128c">question exclamation mark</string>
    <string name="string_0x7f14128d">Superscript four</string>
    <string name="string_0x7f14128e">Superscript latin small letter n</string>
    <string name="string_0x7f14128f">Ruble</string>
    <string name="string_0x7f141290">degree fahrenheit</string>
    <string name="string_0x7f141291">numero sign</string>
    <string name="string_0x7f141292">roman numeral one</string>
    <string name="string_0x7f141293">roman numeral two</string>
    <string name="string_0x7f141294">roman numeral three</string>
    <string name="string_0x7f141295">roman numeral four</string>
    <string name="string_0x7f141296">roman numeral five</string>
    <string name="string_0x7f141297">roman numeral six</string>
    <string name="string_0x7f141298">roman numeral seven</string>
    <string name="string_0x7f141299">roman numeral eight</string>
    <string name="string_0x7f14129a">roman numeral nine</string>
    <string name="string_0x7f14129b">roman numeral ten</string>
    <string name="string_0x7f14129c">roman numeral eleven</string>
    <string name="string_0x7f14129d">roman numeral twelve</string>
    <string name="string_0x7f14129e">roman numeral fifty</string>
    <string name="string_0x7f14129f">roman numeral one hundred</string>
    <string name="string_0x7f1412a0">roman numeral five hundred</string>
    <string name="string_0x7f1412a1">roman numeral one thousand</string>
    <string name="string_0x7f1412a2">small roman numeral one</string>
    <string name="string_0x7f1412a3">small roman numeral two</string>
    <string name="string_0x7f1412a4">small roman numeral three</string>
    <string name="string_0x7f1412a5">small roman numeral four</string>
    <string name="string_0x7f1412a6">small roman numeral five</string>
    <string name="string_0x7f1412a7">small roman numeral six</string>
    <string name="string_0x7f1412a8">small roman numeral seven</string>
    <string name="string_0x7f1412a9">small roman numeral eight</string>
    <string name="string_0x7f1412aa">small roman numeral nine</string>
    <string name="string_0x7f1412ab">small roman numeral ten</string>
    <string name="string_0x7f1412ac">small roman numeral eleven</string>
    <string name="string_0x7f1412ad">small roman numeral twelve</string>
    <string name="string_0x7f1412ae">small roman numeral fifty</string>
    <string name="string_0x7f1412af">small roman numeral one hundred</string>
    <string name="string_0x7f1412b0">small roman numeral five hundred</string>
    <string name="string_0x7f1412b1">small roman numeral one thousand</string>
    <string name="string_0x7f1412b2">leftwards arrow with stroke</string>
    <string name="string_0x7f1412b3">rightwards arrow with stroke</string>
    <string name="string_0x7f1412b4">leftwards wave arrow</string>
    <string name="string_0x7f1412b5">rightwards wave arrow</string>
    <string name="string_0x7f1412b6">leftwards two headed arrow</string>
    <string name="string_0x7f1412b7">upwards two headed arrow</string>
    <string name="string_0x7f1412b8">rightwards two headed arrow</string>
    <string name="string_0x7f1412b9">downwards two headed arrow</string>
    <string name="string_0x7f1412ba">leftwards arrow with tail</string>
    <string name="string_0x7f1412bb">rightwards arrow with tail</string>
    <string name="string_0x7f1412bc">leftwards arrow from bar</string>
    <string name="string_0x7f1412bd">upwards arrow from bar</string>
    <string name="string_0x7f1412be">rightwards arrow from bar</string>
    <string name="string_0x7f1412bf">downwards arrow from bar</string>
    <string name="string_0x7f1412c0">up down arrow with base</string>
    <string name="string_0x7f1412c1">leftwards arrow with loop</string>
    <string name="string_0x7f1412c2">rightwards arrow with loop</string>
    <string name="string_0x7f1412c3">left right wave arrow</string>
    <string name="string_0x7f1412c4">left right arrow with stroke</string>
    <string name="string_0x7f1412c5">downwards zigzag arrow</string>
    <string name="string_0x7f1412c6">upwards arrow with tip leftwards</string>
    <string name="string_0x7f1412c7">upwards arrow with tip rightwards</string>
    <string name="string_0x7f1412c8">downwards arrow with tip leftwards</string>
    <string name="string_0x7f1412c9">downwards arrow with tip rightwards</string>
    <string name="string_0x7f1412ca">rightwards arrow with corner downwards</string>
    <string name="string_0x7f1412cb">downwards arrow with corner leftwards</string>
    <string name="string_0x7f1412cc">anticlockwise top semicircle arrow</string>
    <string name="string_0x7f1412cd">clockwise top semicircle arrow</string>
    <string name="string_0x7f1412ce">north west arrow to long bar</string>
    <string name="string_0x7f1412cf">leftwards arrow to bar over rightwards arrow to bar</string>
    <string name="string_0x7f1412d0">anticlockwise open circle arrow</string>
    <string name="string_0x7f1412d1">clockwise open circle arrow</string>
    <string name="string_0x7f1412d2">leftwards harpoon with barb upwards</string>
    <string name="string_0x7f1412d3">leftwards harpoon with barb downwards</string>
    <string name="string_0x7f1412d4">upwards harpoon with barb rightwards</string>
    <string name="string_0x7f1412d5">upwards harpoon with barb leftwards</string>
    <string name="string_0x7f1412d6">rightwards harpoon with barb upwards</string>
    <string name="string_0x7f1412d7">rightwards harpoon with barb downwards</string>
    <string name="string_0x7f1412d8">downwards harpoon with barb rightwards</string>
    <string name="string_0x7f1412d9">downwards harpoon with barb leftwards</string>
    <string name="string_0x7f1412da">rightwards arrow over leftwards arrow</string>
    <string name="string_0x7f1412db">upwards arrow leftwards of downwards arrow</string>
    <string name="string_0x7f1412dc">leftwards arrow over rightwards arrow</string>
    <string name="string_0x7f1412dd">leftwards paired arrows</string>
    <string name="string_0x7f1412de">upwards paired arrows</string>
    <string name="string_0x7f1412df">rightwards paired arrows</string>
    <string name="string_0x7f1412e0">downwards paired arrows</string>
    <string name="string_0x7f1412e1">leftwards harpoon over rightwards harpoon</string>
    <string name="string_0x7f1412e2">rightwards harpoon over leftwards harpoon</string>
    <string name="string_0x7f1412e3">leftwards double arrow with stroke</string>
    <string name="string_0x7f1412e4">left right double arrow with stroke</string>
    <string name="string_0x7f1412e5">rightwards double arrow with stroke</string>
    <string name="string_0x7f1412e6">leftwards double arrow</string>
    <string name="string_0x7f1412e7">upwards double arrow</string>
    <string name="string_0x7f1412e8">rightwards double arrow</string>
    <string name="string_0x7f1412e9">downwards double arrow</string>
    <string name="string_0x7f1412ea">left right double arrow</string>
    <string name="string_0x7f1412eb">up down double arrow</string>
    <string name="string_0x7f1412ec">north west double arrow</string>
    <string name="string_0x7f1412ed">north east double arrow</string>
    <string name="string_0x7f1412ee">south east double arrow</string>
    <string name="string_0x7f1412ef">south west double arrow</string>
    <string name="string_0x7f1412f0">leftwards triple arrow</string>
    <string name="string_0x7f1412f1">rightwards triple arrow</string>
    <string name="string_0x7f1412f2">leftwards squiggle arrow</string>
    <string name="string_0x7f1412f3">rightwards squiggle arrow</string>
    <string name="string_0x7f1412f4">upwards arrow with double stroke</string>
    <string name="string_0x7f1412f5">downwards arrow with double stroke</string>
    <string name="string_0x7f1412f6">leftwards dashed arrow</string>
    <string name="string_0x7f1412f7">upwards dashed arrow</string>
    <string name="string_0x7f1412f8">rightwards dashed arrow</string>
    <string name="string_0x7f1412f9">downwards dashed arrow</string>
    <string name="string_0x7f1412fa">for all</string>
    <string name="string_0x7f1412fb">partial differential</string>
    <string name="string_0x7f1412fc">there exists</string>
    <string name="string_0x7f1412fd">Empty set</string>
    <string name="string_0x7f1412fe">Increment</string>
    <string name="string_0x7f1412ff">nabla</string>
    <string name="string_0x7f141300">element of</string>
    <string name="string_0x7f141301">not an element of</string>
    <string name="string_0x7f141302">contains as member</string>
    <string name="string_0x7f141303">does not contain as member</string>
    <string name="string_0x7f141304">n-ary product</string>
    <string name="string_0x7f141305">n-ary summation</string>
    <string name="string_0x7f141306">minus sign</string>
    <string name="string_0x7f141307">square root</string>
    <string name="string_0x7f141308">proportional to</string>
    <string name="string_0x7f141309">right angle</string>
    <string name="string_0x7f14130a">angle</string>
    <string name="string_0x7f14130b">divides</string>
    <string name="string_0x7f14130c">parallel to</string>
    <string name="string_0x7f14130d">logical and</string>
    <string name="string_0x7f14130e">logical or</string>
    <string name="string_0x7f14130f">intersection</string>
    <string name="string_0x7f141310">union</string>
    <string name="string_0x7f141311">integral</string>
    <string name="string_0x7f141312">double integral</string>
    <string name="string_0x7f141313">contour integral</string>
    <string name="string_0x7f141314">therefore</string>
    <string name="string_0x7f141315">because</string>
    <string name="string_0x7f141316">ratio</string>
    <string name="string_0x7f141317">proportion</string>
    <string name="string_0x7f141318">tilde operator</string>
    <string name="string_0x7f141319">Almost equal to</string>
    <string name="string_0x7f14131a">Not equal to</string>
    <string name="string_0x7f14131b">identical to</string>
    <string name="string_0x7f14131c">less-than over equal to</string>
    <string name="string_0x7f14131d">greater-than over equal to</string>
    <string name="string_0x7f14131e">much less-than</string>
    <string name="string_0x7f14131f">much greater-than</string>
    <string name="string_0x7f141320">not less-than</string>
    <string name="string_0x7f141321">not greater-than</string>
    <string name="string_0x7f141322">subset of</string>
    <string name="string_0x7f141323">superset of</string>
    <string name="string_0x7f141324">not a subset of</string>
    <string name="string_0x7f141325">not a superset of</string>
    <string name="string_0x7f141326">subset of or equal to</string>
    <string name="string_0x7f141327">superset of or equal to</string>
    <string name="string_0x7f141328">circled plus</string>
    <string name="string_0x7f141329">circled times</string>
    <string name="string_0x7f14132a">circled digit one</string>
    <string name="string_0x7f14132b">circled digit two</string>
    <string name="string_0x7f14132c">circled digit three</string>
    <string name="string_0x7f14132d">circled digit four</string>
    <string name="string_0x7f14132e">circled digit five</string>
    <string name="string_0x7f14132f">circled digit six</string>
    <string name="string_0x7f141330">circled digit seven</string>
    <string name="string_0x7f141331">circled digit eight</string>
    <string name="string_0x7f141332">circled digit nine</string>
    <string name="string_0x7f141333">circled number ten</string>
    <string name="string_0x7f141334">parenthesized digit one</string>
    <string name="string_0x7f141335">parenthesized digit two</string>
    <string name="string_0x7f141336">parenthesized digit three</string>
    <string name="string_0x7f141337">parenthesized digit four</string>
    <string name="string_0x7f141338">parenthesized digit five</string>
    <string name="string_0x7f141339">parenthesized digit six</string>
    <string name="string_0x7f14133a">parenthesized digit seven</string>
    <string name="string_0x7f14133b">parenthesized digit eight</string>
    <string name="string_0x7f14133c">parenthesized digit nine</string>
    <string name="string_0x7f14133d">parenthesized number ten</string>
    <string name="string_0x7f14133e">black square</string>
    <string name="string_0x7f14133f">white square</string>
    <string name="string_0x7f141340">black up-pointing triangle</string>
    <string name="string_0x7f141341">white up-pointing triangle</string>
    <string name="string_0x7f141342">black right-pointing triangle</string>
    <string name="string_0x7f141343">white right-pointing triangle</string>
    <string name="string_0x7f141344">black down-pointing triangle</string>
    <string name="string_0x7f141345">white down-pointing triangle</string>
    <string name="string_0x7f141346">black left-pointing triangle</string>
    <string name="string_0x7f141347">white left-pointing triangle</string>
    <string name="string_0x7f141348">black diamond</string>
    <string name="string_0x7f141349">white diamond</string>
    <string name="string_0x7f14134a">white diamond containing black small diamond</string>
    <string name="string_0x7f14134b">fisheye</string>
    <string name="string_0x7f14134c">lozenge</string>
    <string name="string_0x7f14134d">white circle</string>
    <string name="string_0x7f14134e">black circle</string>
    <string name="string_0x7f14134f">circle with left half black</string>
    <string name="string_0x7f141350">circle with right half black</string>
    <string name="string_0x7f141351">black lower right triangle</string>
    <string name="string_0x7f141352">black lower left triangle</string>
    <string name="string_0x7f141353">black upper left triangle</string>
    <string name="string_0x7f141354">black upper right triangle</string>
    <string name="string_0x7f141355">Black star</string>
    <string name="string_0x7f141356">white star</string>
    <string name="string_0x7f141357">female sign</string>
    <string name="string_0x7f141358">male sign</string>
    <string name="string_0x7f141359">white heart suit</string>
    <string name="string_0x7f14135a">white diamond suit</string>
    <string name="string_0x7f14135b">white spade suit</string>
    <string name="string_0x7f14135c">white club suit</string>
    <string name="string_0x7f14135d">multiplication x</string>
    <string name="string_0x7f14135e">ballot x</string>
    <string name="string_0x7f14135f">heavy ballot x</string>
    <string name="string_0x7f141360">outlined greek cross</string>
    <string name="string_0x7f141361">heavy greek cross</string>
    <string name="string_0x7f141362">open centre cross</string>
    <string name="string_0x7f141363">heavy open centre cross</string>
    <string name="string_0x7f141364">shadowed white latin cross</string>
    <string name="string_0x7f141365">outlined latin cross</string>
    <string name="string_0x7f141366">maltese cross</string>
    <string name="string_0x7f141367">four teardrop-spoked asterisk</string>
    <string name="string_0x7f141368">four balloon-spoked asterisk</string>
    <string name="string_0x7f141369">heavy four balloon-spoked asterisk</string>
    <string name="string_0x7f14136a">four club-spoked asterisk</string>
    <string name="string_0x7f14136b">black four pointed star</string>
    <string name="string_0x7f14136c">white four pointed star</string>
    <string name="string_0x7f14136d">stress outlined white star</string>
    <string name="string_0x7f14136e">circled white star</string>
    <string name="string_0x7f14136f">open centre black star</string>
    <string name="string_0x7f141370">black centre white star</string>
    <string name="string_0x7f141371">outlined black star</string>
    <string name="string_0x7f141372">heavy outlined black star</string>
    <string name="string_0x7f141373">pinwheel star</string>
    <string name="string_0x7f141374">shadowed white star</string>
    <string name="string_0x7f141375">heavy asterisk</string>
    <string name="string_0x7f141376">open centre asterisk</string>
    <string name="string_0x7f141377">eight pointed pinwheel star</string>
    <string name="string_0x7f141378">six pointed black star</string>
    <string name="string_0x7f141379">eight pointed rectilinear black star</string>
    <string name="string_0x7f14137a">heavy eight pointed rectilinear black star</string>
    <string name="string_0x7f14137b">twelve pointed black star</string>
    <string name="string_0x7f14137c">sixteen pointed asterisk</string>
    <string name="string_0x7f14137d">teardrop-spoked asterisk</string>
    <string name="string_0x7f14137e">open centre teardrop-spoked asterisk</string>
    <string name="string_0x7f14137f">heavy teardrop-spoked asterisk</string>
    <string name="string_0x7f141380">six petalled black and white florette</string>
    <string name="string_0x7f141381">black florette</string>
    <string name="string_0x7f141382">white florette</string>
    <string name="string_0x7f141383">eight petalled outlined black florette</string>
    <string name="string_0x7f141384">circled open centre eight pointed star</string>
    <string name="string_0x7f141385">heavy teardrop-spoked pinwheel asterisk</string>
    <string name="string_0x7f141386">tight trifoliate snowflake</string>
    <string name="string_0x7f141387">heavy chevron snowflake</string>
    <string name="string_0x7f141388">heavy sparkle</string>
    <string name="string_0x7f141389">balloon-spoked asterisk</string>
    <string name="string_0x7f14138a">eight teardrop-spoked propeller asterisk</string>
    <string name="string_0x7f14138b">heavy eight teardrop-spoked propeller asterisk</string>
    <string name="string_0x7f14138c">shadowed white circle</string>
    <string name="string_0x7f14138d">lower right drop-shadowed white square</string>
    <string name="string_0x7f14138e">upper right drop-shadowed white square</string>
    <string name="string_0x7f14138f">lower right shadowed white square</string>
    <string name="string_0x7f141390">upper right shadowed white square</string>
    <string name="string_0x7f141391">black diamond minus white x</string>
    <string name="string_0x7f141392">heavy single turned comma quotation mark ornament</string>
    <string name="string_0x7f141393">heavy single comma quotation mark ornament</string>
    <string name="string_0x7f141394">heavy double turned comma quotation mark ornament</string>
    <string name="string_0x7f141395">heavy double comma quotation mark ornament</string>
    <string name="string_0x7f141396">heavy exclamation mark ornament</string>
    <string name="string_0x7f141397">rotated heavy black heart bullet</string>
    <string name="string_0x7f141398">floral heart</string>
    <string name="string_0x7f141399">rotated floral heart bullet</string>
    <string name="string_0x7f14139a">medium left parenthesis ornament</string>
    <string name="string_0x7f14139b">medium right parenthesis ornament</string>
    <string name="string_0x7f14139c">light left tortoise shell bracket ornament</string>
    <string name="string_0x7f14139d">light right tortoise shell bracket ornament</string>
    <string name="string_0x7f14139e">medium left curly bracket ornament</string>
    <string name="string_0x7f14139f">medium right curly bracket ornament</string>
    <string name="string_0x7f1413a0">ditto mark</string>
    <string name="string_0x7f1413a1">ideographic iteration mark</string>
    <string name="string_0x7f1413a2">left white tortoise shell bracket</string>
    <string name="string_0x7f1413a3">right white tortoise shell bracket</string>
    <string name="string_0x7f1413a4">hiragana iteration mark</string>
    <string name="string_0x7f1413a5">hiragana voiced iteration mark</string>
    <string name="string_0x7f1413a6">katakana middle dot</string>
    <string name="string_0x7f1413a7">katakana-hiragana prolonged sound mark</string>
    <string name="string_0x7f1413a8">katakana iteration mark</string>
    <string name="string_0x7f1413a9">katakana voiced iteration mark</string>
    <string name="string_0x7f1413aa">cjk unified ideographs</string>
    <string name="string_0x7f1413ab">presentation form for vertical left parenthesis</string>
    <string name="string_0x7f1413ac">presentation form for vertical right parenthesis</string>
    <string name="string_0x7f1413ad">presentation form for vertical left curly bracket</string>
    <string name="string_0x7f1413ae">presentation form for vertical right curly bracket</string>
    <string name="string_0x7f1413af">presentation form for vertical left tortoise shell bracket</string>
    <string name="string_0x7f1413b0">presentation form for vertical right tortoise shell bracket</string>
    <string name="string_0x7f1413b1">presentation form for vertical left black lenticular bracket</string>
    <string name="string_0x7f1413b2">presentation form for vertical right black lenticular bracket</string>
    <string name="string_0x7f1413b3">presentation form for vertical left double angle bracket</string>
    <string name="string_0x7f1413b4">presentation form for vertical right double angle bracket</string>
    <string name="string_0x7f1413b5">presentation form for vertical left angle bracket</string>
    <string name="string_0x7f1413b6">presentation form for vertical right angle bracket</string>
    <string name="string_0x7f1413b7">presentation form for vertical left corner bracket</string>
    <string name="string_0x7f1413b8">presentation form for vertical right corner bracket</string>
    <string name="string_0x7f1413b9">Full width ampersand</string>
    <string name="string_0x7f1413ba">fullwidth full stop</string>
    <string name="string_0x7f1413bb">Full width slash</string>
    <string name="string_0x7f1413bc">fullwidth reverse solidus</string>
    <string name="string_0x7f1413bd">fullwidth circumflex accent</string>
    <string name="string_0x7f1413be">fullwidth low line</string>
    <string name="string_0x7f1413bf">fullwidth grave accent</string>
    <string name="string_0x7f1413c0">fullwidth left curly bracket</string>
    <string name="string_0x7f1413c1">fullwidth vertical line</string>
    <string name="string_0x7f1413c2">fullwidth right curly bracket</string>
    <string name="string_0x7f1413c3">´</string>
    <string name="string_0x7f1413c4">˘</string>
    <string name="string_0x7f1413c5">ˇ</string>
    <string name="string_0x7f1413c6">¸</string>
    <string name="string_0x7f1413c7">ˆ</string>
    <string name="string_0x7f1413c9">ʼ</string>
    <string name="string_0x7f1413ca">¨</string>
    <string name="string_0x7f1413cb">˙</string>
    <string name="string_0x7f1413cc">.</string>
    <string name="string_0x7f1413cd">˝</string>
    <string name="string_0x7f1413ce">˵</string>
    <string name="string_0x7f1413cf">\"</string>
    <string name="string_0x7f1413d0">ˋ</string>
    <string name="string_0x7f1413d1">͂</string>
    <string name="string_0x7f1413d2">ˀ</string>
    <string name="string_0x7f1413d3">\'</string>
    <string name="string_0x7f1413d4">/</string>
    <string name="string_0x7f1413d5">¯</string>
    <string name="string_0x7f1413d6">ˍ</string>
    <string name="string_0x7f1413d7">˛</string>
    <string name="string_0x7f1413d8">\\</string>
    <string name="string_0x7f1413d9">ʽ</string>
    <string name="string_0x7f1413da">˚</string>
    <string name="string_0x7f1413db">-</string>
    <string name="string_0x7f1413dc">˜</string>
    <string name="string_0x7f1413dd">ʻ</string>
    <string name="string_0x7f1413de">\'</string>
    <string name="string_0x7f1413df">ˌ</string>
    <string name="string_0x7f1413e0">This writing tool doesn’t support languages in your text</string>
    <string name="string_0x7f1413e1">A tooltip to indicate a requested rewrite style is not supported</string>
    <string name="string_0x7f1413e2">Trying to make voice edits?</string>
    <string name="string_0x7f1413e3">Open the list of supported voice rewrite command options</string>
    <string name="string_0x7f1413e4">Options</string>
    <string name="string_0x7f1413e5">Command not supported. Check the options.</string>
    <string name="string_0x7f1413e6">Up arrow</string>
    <string name="string_0x7f1413e7">Update an existing bug report</string>
    <string name="string_0x7f1413e8" formatted="false">Capital %1$s</string>
    <string name="string_0x7f1413e9">URL</string>
    <string name="string_0x7f1413ea">Use default</string>
    <string name="string_0x7f1413eb">Use device font size</string>
    <string name="string_0x7f1413ec">use_dummy_ime_in_alphabet=false</string>
    <string name="string_0x7f1413ee">Help Google get better at recognizing words and phrases for everyone, based on your Gboard usage patterns on this device.</string>
    <string name="string_0x7f1413ef">Accept</string>
    <string name="string_0x7f1413f0" formatted="false">Theme (%1$d) created on %2$s</string>
    <string name="string_0x7f1413f1">OFF</string>
    <string name="string_0x7f1413f2">ON</string>
    <string name="string_0x7f1413f3">9key</string>
    <string name="string_0x7f1413f4">Abkhaz</string>
    <string name="string_0x7f1413f5">Aborlan</string>
    <string name="string_0x7f1413f6">Abron</string>
    <string name="string_0x7f1413f7">Achomi</string>
    <string name="string_0x7f1413f8">Adyghe</string>
    <string name="string_0x7f1413f9">Ahirani</string>
    <string name="string_0x7f1413fa">abc → आहिराणी</string>
    <string name="string_0x7f1413fb">Ajagbe</string>
    <string name="string_0x7f1413fc">Akan</string>
    <string name="string_0x7f1413fd">Akoose</string>
    <string name="string_0x7f1413ff">Albanian</string>
    <string name="string_0x7f141400">Alsatian</string>
    <string name="string_0x7f141401">Amdo Tibetan</string>
    <string name="string_0x7f141402">Amharic</string>
    <string name="string_0x7f141403">Angika</string>
    <string name="string_0x7f141405">abc → العربية</string>
    <string name="string_0x7f141406">Arabic</string>
    <string name="string_0x7f141407">Arabic (2)</string>
    <string name="string_0x7f141408">Arakanese</string>
    <string name="string_0x7f141409">Armenian</string>
    <string name="string_0x7f14140a">abc → অসমীয়া</string>
    <string name="string_0x7f14140c">ÁŠERTŦ</string>
    <string name="string_0x7f14140d">Assamese</string>
    <string name="string_0x7f14140e">Assyrian</string>
    <string name="string_0x7f14140f">Avar</string>
    <string name="string_0x7f141410">abc → अवधी</string>
    <string name="string_0x7f141411">Awadhi</string>
    <string name="string_0x7f141412">Aymara</string>
    <string name="string_0x7f141413">Azerbaijani</string>
    <string name="string_0x7f141414">Azerbaijani</string>
    <string name="string_0x7f141415">Bagheli</string>
    <string name="string_0x7f141416">Bagri</string>
    <string name="string_0x7f141417">Bahamian</string>
    <string name="string_0x7f141418">Bakhtiari</string>
    <string name="string_0x7f141419">abc → بلوچی</string>
    <string name="string_0x7f14141a">Balinese</string>
    <string name="string_0x7f14141b">Balochi</string>
    <string name="string_0x7f14141c">Balti</string>
    <string name="string_0x7f14141d">Bambara</string>
    <string name="string_0x7f14141e">Bamum</string>
    <string name="string_0x7f14141f">Baoulé</string>
    <string name="string_0x7f141420">Basaá</string>
    <string name="string_0x7f141421">Bashkir</string>
    <string name="string_0x7f141422">Batak Mandailing</string>
    <string name="string_0x7f141423">Simalungun</string>
    <string name="string_0x7f141424">Austro-Bavarian</string>
    <string name="string_0x7f141425">Baybayin</string>
    <string name="string_0x7f141426">abc → بلوچی مکرانی</string>
    <string name="string_0x7f141427">Belarusian</string>
    <string name="string_0x7f141428">Belarusian (\')</string>
    <string name="string_0x7f141429">Bench</string>
    <string name="string_0x7f14142a">Bangla</string>
    <string name="string_0x7f14142b">BÉPO</string>
    <string name="string_0x7f14142c">abc → بلتی</string>
    <string name="string_0x7f14142d">abc → बघेली</string>
    <string name="string_0x7f14142f">abc → हरियाणवी</string>
    <string name="string_0x7f141431">abc → بلوچی زبان</string>
    <string name="string_0x7f141432">abc → بهاغري</string>
    <string name="string_0x7f141433">abc → बागड़ी</string>
    <string name="string_0x7f141434">abc → भीली</string>
    <string name="string_0x7f141435">abc → ભીલી</string>
    <string name="string_0x7f141436">Bhili</string>
    <string name="string_0x7f141437">abc → भोजपुरी</string>
    <string name="string_0x7f141438">Bhojpuri</string>
    <string name="string_0x7f141439">Bishnupriya Manipuri</string>
    <string name="string_0x7f14143a">abc → कन्नौजी</string>
    <string name="string_0x7f14143b">abc → বাংলা</string>
    <string name="string_0x7f14143c">abc → बुन्देली</string>
    <string name="string_0x7f14143e">Bodo</string>
    <string name="string_0x7f14143f">Bosnian</string>
    <string name="string_0x7f141440">abc → বিষ্ণুপ্রিয়া মণিপুরী</string>
    <string name="string_0x7f141441">Brahui</string>
    <string name="string_0x7f141442">abc → براہوئی</string>
    <string name="string_0x7f141443">abc → বোড়ো</string>
    <string name="string_0x7f141444">abc → बोड़ो</string>
    <string name="string_0x7f141445">Buginese</string>
    <string name="string_0x7f141446">Buhid</string>
    <string name="string_0x7f141447">Bulgarian</string>
    <string name="string_0x7f141448">BDS</string>
    <string name="string_0x7f141449">Bulgarian Phonetic</string>
    <string name="string_0x7f14144a">Bulu-Bene</string>
    <string name="string_0x7f14144b">Bundeli</string>
    <string name="string_0x7f14144c">Burmese</string>
    <string name="string_0x7f14144d">Buryat</string>
    <string name="string_0x7f14144e">Buryat</string>
    <string name="string_0x7f14144f">Cangjie</string>
    <string name="string_0x7f141450">Cantonese</string>
    <string name="string_0x7f141451">Jyutping</string>
    <string name="string_0x7f141452">Yale</string>
    <string name="string_0x7f141453">Catalan</string>
    <string name="string_0x7f141455">Cebaara Senoufo</string>
    <string name="string_0x7f141456">Chakma</string>
    <string name="string_0x7f141457">Chakma Compact</string>
    <string name="string_0x7f141458">Chaldean Neo-Aramaic</string>
    <string name="string_0x7f141459">Chamorro</string>
    <string name="string_0x7f14145a">Chechen</string>
    <string name="string_0x7f14145b">Cherokee</string>
    <string name="string_0x7f14145c">Chhattisgarhi</string>
    <string name="string_0x7f14145d">Kichwa</string>
    <string name="string_0x7f14145e">Chittagonian</string>
    <string name="string_0x7f14145f">Choctaw</string>
    <string name="string_0x7f141460">Church Slavonic</string>
    <string name="string_0x7f141461">Chuvash</string>
    <string name="string_0x7f141462">ClearFlow</string>
    <string name="string_0x7f141463">Classical Syriac</string>
    <string name="string_0x7f141464">Colemak</string>
    <string name="string_0x7f141465">Compact</string>
    <string name="string_0x7f141466">Coptic</string>
    <string name="string_0x7f141467">Cree</string>
    <string name="string_0x7f141468">Crimean Tatar</string>
    <string name="string_0x7f141469">Croatian</string>
    <string name="string_0x7f14146a">abc → চাঁটগাঁইয়া</string>
    <string name="string_0x7f14146b">Dagaare</string>
    <string name="string_0x7f14146c">Dagbani</string>
    <string name="string_0x7f14146d">Dakhini</string>
    <string name="string_0x7f14146e">Dangme</string>
    <string name="string_0x7f14146f">Danish</string>
    <string name="string_0x7f141470">Dargwa</string>
    <string name="string_0x7f141471">Dari</string>
    <string name="string_0x7f141472">abc → دکنی</string>
    <string name="string_0x7f141473">Neo2</string>
    <string name="string_0x7f141474">Dhatki</string>
    <string name="string_0x7f141475">abc → ढूंढारी</string>
    <string name="string_0x7f141476">Dhivehi</string>
    <string name="string_0x7f141477">Dhundhari</string>
    <string name="string_0x7f141478">Dinka</string>
    <string name="string_0x7f141479">Dogri</string>
    <string name="string_0x7f14147a">Dogri</string>
    <string name="string_0x7f14147b">abc → ڈوگری</string>
    <string name="string_0x7f14147c">abc → डोगरी</string>
    <string name="string_0x7f14147d">Dotyali</string>
    <string name="string_0x7f14147f">Dungan</string>
    <string name="string_0x7f141480">Dvorak</string>
    <string name="string_0x7f141481">Dvorak (ÑÇ)</string>
    <string name="string_0x7f141482">Dzongkha</string>
    <string name="string_0x7f141483">East Franconian</string>
    <string name="string_0x7f141484">Eastern Cham</string>
    <string name="string_0x7f141485">Eastern Min</string>
    <string name="string_0x7f141486">Eastern Pwo</string>
    <string name="string_0x7f141487">Efik</string>
    <string name="string_0x7f141488">abc → Ελληνικά</string>
    <string name="string_0x7f141489">Emilian</string>
    <string name="string_0x7f14148a">Erzya</string>
    <string name="string_0x7f14148b">Esperanto</string>
    <string name="string_0x7f14148c">Estonian</string>
    <string name="string_0x7f14148d">Ewe</string>
    <string name="string_0x7f14148e">Ewondo</string>
    <string name="string_0x7f14148f">abc → فارسی</string>
    <string name="string_0x7f141490">Fantse</string>
    <string name="string_0x7f141491">Farefare</string>
    <string name="string_0x7f141492">Faroese</string>
    <string name="string_0x7f141493">Fiji Hindi</string>
    <string name="string_0x7f141494">Finnish</string>
    <string name="string_0x7f141495">Fon</string>
    <string name="string_0x7f141497">Friulian</string>
    <string name="string_0x7f141498">Fula</string>
    <string name="string_0x7f141499">Adlam</string>
    <string name="string_0x7f14149a">Fulfulde</string>
    <string name="string_0x7f14149b">Full</string>
    <string name="string_0x7f14149c">Gagauz</string>
    <string name="string_0x7f14149d">Garhwali</string>
    <string name="string_0x7f14149e">Garo</string>
    <string name="string_0x7f14149f">abc → गढ़वाली</string>
    <string name="string_0x7f1414a0">abc → गोड़वाड़ी</string>
    <string name="string_0x7f1414a1">Ge\'ez</string>
    <string name="string_0x7f1414a2">Typewriter</string>
    <string name="string_0x7f1414a3">Khutsuri</string>
    <string name="string_0x7f1414a4">Georgian</string>
    <string name="string_0x7f1414a5">German</string>
    <string name="string_0x7f1414a6">Ghomala</string>
    <string name="string_0x7f1414a7">Gilaki</string>
    <string name="string_0x7f1414a8">abc → گوجری</string>
    <string name="string_0x7f1414a9">abc → गुजरी</string>
    <string name="string_0x7f1414aa">abc → गोंडी</string>
    <string name="string_0x7f1414ab">abc → గోండీ</string>
    <string name="string_0x7f1414ac">Godwari</string>
    <string name="string_0x7f1414ad">Gondi</string>
    <string name="string_0x7f1414ae">Gor</string>
    <string name="string_0x7f1414af">Gorani</string>
    <string name="string_0x7f1414b0">Gourmanché</string>
    <string name="string_0x7f1414b1">Grebo</string>
    <string name="string_0x7f1414b2">Greek</string>
    <string name="string_0x7f1414b3">abc → আ\'চিক</string>
    <string name="string_0x7f1414b4">abc → ગુજરાતી</string>
    <string name="string_0x7f1414b5">Gujarati</string>
    <string name="string_0x7f1414b6">Gujari</string>
    <string name="string_0x7f1414b7">Gulay</string>
    <string name="string_0x7f1414b9">Hadiyya</string>
    <string name="string_0x7f1414ba">Hakka</string>
    <string name="string_0x7f1414bb">Halbi</string>
    <string name="string_0x7f1414bc">Handwriting</string>
    <string name="string_0x7f1414bd">Hani</string>
    <string name="string_0x7f1414be">Hanunuo</string>
    <string name="string_0x7f1414bf">Harauti</string>
    <string name="string_0x7f1414c0">Haryanvi</string>
    <string name="string_0x7f1414c1">Hausa</string>
    <string name="string_0x7f1414c2">Hawaiian</string>
    <string name="string_0x7f1414c3">Hawu</string>
    <string name="string_0x7f1414c4">Hazaragi</string>
    <string name="string_0x7f1414c5">Hebrew</string>
    <string name="string_0x7f1414c6">Hiligaynon</string>
    <string name="string_0x7f1414c7">Hill Mari</string>
    <string name="string_0x7f1414c8">Hindi</string>
    <string name="string_0x7f1414c9">Compact</string>
    <string name="string_0x7f1414ca">Flick A</string>
    <string name="string_0x7f1414cb">Flick B</string>
    <string name="string_0x7f1414cc">abc → हिन्दी</string>
    <string name="string_0x7f1414cd">Hindko</string>
    <string name="string_0x7f1414ce">abc → हलबी</string>
    <string name="string_0x7f1414cf">abc → ହଲବୀ</string>
    <string name="string_0x7f1414d0">abc → ہندکو‬</string>
    <string name="string_0x7f1414d1">abc → छत्तीसगढ़ी</string>
    <string name="string_0x7f1414d2">abc → ہندکو</string>
    <string name="string_0x7f1414d3">abc → हरौती</string>
    <string name="string_0x7f1414d4">Hungarian</string>
    <string name="string_0x7f1414d5">abc → Հայերեն</string>
    <string name="string_0x7f1414d6">Ibibio</string>
    <string name="string_0x7f1414d7">Icelandic</string>
    <string name="string_0x7f1414d8">Igala</string>
    <string name="string_0x7f1414da">Indus Kohistani</string>
    <string name="string_0x7f1414db">Ingush</string>
    <string name="string_0x7f1414dc">Inuktitut</string>
    <string name="string_0x7f1414dd">Inuktitut</string>
    <string name="string_0x7f1414de">IPA Chart</string>
    <string name="string_0x7f1414df">Isoko</string>
    <string name="string_0x7f1414e1">Izon</string>
    <string name="string_0x7f1414e2">12 keys</string>
    <string name="string_0x7f1414e3">50 keys</string>
    <string name="string_0x7f1414e4">QWERTY</string>
    <string name="string_0x7f1414e5">Javanese</string>
    <string name="string_0x7f1414e6">abc → ייִדיש</string>
    <string name="string_0x7f1414e7">Jula</string>
    <string name="string_0x7f1414e8">Kabardian</string>
    <string name="string_0x7f1414e9">Kabiye</string>
    <string name="string_0x7f1414ea">Kachi Koli</string>
    <string name="string_0x7f1414eb">Kaitag</string>
    <string name="string_0x7f1414ec">Kalaallisut</string>
    <string name="string_0x7f1414ed">Kalami</string>
    <string name="string_0x7f1414ee">Kalmyk Oirat</string>
    <string name="string_0x7f1414ef">Kamba</string>
    <string name="string_0x7f1414f0">Kambaata</string>
    <string name="string_0x7f1414f1">Kangri</string>
    <string name="string_0x7f1414f2">Kannada</string>
    <string name="string_0x7f1414f3">Kannauji</string>
    <string name="string_0x7f1414f4">Kanuri</string>
    <string name="string_0x7f1414f5">Karachay-Balkar</string>
    <string name="string_0x7f1414f6">Karakalpak</string>
    <string name="string_0x7f1414f7">Karelian</string>
    <string name="string_0x7f1414f8">Kashmiri</string>
    <string name="string_0x7f1414f9">Kayah Li</string>
    <string name="string_0x7f1414fa">Kazakh</string>
    <string name="string_0x7f1414fb">Kazakh</string>
    <string name="string_0x7f1414fd">Kazakh PC</string>
    <string name="string_0x7f1414fe">abc → कौरकू</string>
    <string name="string_0x7f1414ff">abc → कुमाँऊनी</string>
    <string name="string_0x7f141500">Khams Tibetan</string>
    <string name="string_0x7f141501">Khmer</string>
    <string name="string_0x7f141502">Khmer Surin</string>
    <string name="string_0x7f141503">Khmu</string>
    <string name="string_0x7f141504">Khorasani Turkic</string>
    <string name="string_0x7f141505">Khorasani Turkic</string>
    <string name="string_0x7f141506">Khowar</string>
    <string name="string_0x7f141508">K\'iche\'</string>
    <string name="string_0x7f141509">Kikuyu</string>
    <string name="string_0x7f14150a">Kinyarwanda</string>
    <string name="string_0x7f14150b">Kirmanjki</string>
    <string name="string_0x7f14150e">abc → ಕನ್ನಡ</string>
    <string name="string_0x7f14150f">abc → कोंकणी</string>
    <string name="string_0x7f141510">Kok Borok</string>
    <string name="string_0x7f141511">abc → कोंकणी</string>
    <string name="string_0x7f141512">abc → ಕೊಂಕಣಿ</string>
    <string name="string_0x7f141513">Kölsch</string>
    <string name="string_0x7f141514">Komi</string>
    <string name="string_0x7f141515">Komi-Permyak</string>
    <string name="string_0x7f141516">Konkani</string>
    <string name="string_0x7f141517">Konkomba</string>
    <string name="string_0x7f141518">10 key</string>
    <string name="string_0x7f14151a">Single vowel</string>
    <string name="string_0x7f14151b">2-Bulsik</string>
    <string name="string_0x7f14151d">Korku</string>
    <string name="string_0x7f14151e">Krio</string>
    <string name="string_0x7f14151f">abc → कुड़ुख़</string>
    <string name="string_0x7f141520">abc → کٲشُر</string>
    <string name="string_0x7f141521">abc → कॉशुर</string>
    <string name="string_0x7f141522">Kuhmareyi</string>
    <string name="string_0x7f141523">Kui</string>
    <string name="string_0x7f141524">Kumaoni</string>
    <string name="string_0x7f141525">Kumyk</string>
    <string name="string_0x7f141526">Kurdish</string>
    <string name="string_0x7f141527">Kurdish</string>
    <string name="string_0x7f141528">Kurukh</string>
    <string name="string_0x7f141529">Kutchi</string>
    <string name="string_0x7f14152a">Kuvi</string>
    <string name="string_0x7f14152b">Kuvi</string>
    <string name="string_0x7f14152c">Kyrgyz</string>
    <string name="string_0x7f14152d">Lak</string>
    <string name="string_0x7f14152e">Laki</string>
    <string name="string_0x7f14152f">Lakota</string>
    <string name="string_0x7f141530">Lama</string>
    <string name="string_0x7f141531">Lambadi</string>
    <string name="string_0x7f141532">Lango</string>
    <string name="string_0x7f141533">Lao</string>
    <string name="string_0x7f141534">abc → ລາວ</string>
    <string name="string_0x7f141535">Latin</string>
    <string name="string_0x7f141536">Laz</string>
    <string name="string_0x7f141537">Lepcha</string>
    <string name="string_0x7f141538">Lezgian</string>
    <string name="string_0x7f14153a">Ligurian</string>
    <string name="string_0x7f14153b">Limbu</string>
    <string name="string_0x7f14153c">Limburgish</string>
    <string name="string_0x7f14153d">Lingala</string>
    <string name="string_0x7f14153e">Lisu</string>
    <string name="string_0x7f14153f">Livvi-Karelian</string>
    <string name="string_0x7f141540">abc → बंजारा</string>
    <string name="string_0x7f141541">abc → ಲಂಬಾಣಿ</string>
    <string name="string_0x7f141542">abc → లంబాడి</string>
    <string name="string_0x7f141543">Lojban</string>
    <string name="string_0x7f141544">Low Saxon</string>
    <string name="string_0x7f141545">Luganda</string>
    <string name="string_0x7f141546">Luxembourgish</string>
    <string name="string_0x7f141547">Maasai</string>
    <string name="string_0x7f141548">Maba</string>
    <string name="string_0x7f141549">Macedonian</string>
    <string name="string_0x7f14154a">Madurese</string>
    <string name="string_0x7f14154b">abc → मगही</string>
    <string name="string_0x7f14154c">Magahi</string>
    <string name="string_0x7f14154d">Pahari</string>
    <string name="string_0x7f14154e">abc → मैथिली</string>
    <string name="string_0x7f14154f">Maithili</string>
    <string name="string_0x7f141550">Makassarese</string>
    <string name="string_0x7f141551">Malay</string>
    <string name="string_0x7f141552">Malayalam</string>
    <string name="string_0x7f141553">Maltese</string>
    <string name="string_0x7f141554">Malvi</string>
    <string name="string_0x7f141555">Mandeali</string>
    <string name="string_0x7f141556">Manipuri</string>
    <string name="string_0x7f141557">Manx</string>
    <string name="string_0x7f141558">Maori</string>
    <string name="string_0x7f141559">Marathi</string>
    <string name="string_0x7f14155a">Marwari</string>
    <string name="string_0x7f14155b">Massa</string>
    <string name="string_0x7f14155c">Mazanderani</string>
    <string name="string_0x7f14155d">Meadow Mari</string>
    <string name="string_0x7f14155e">Mehri</string>
    <string name="string_0x7f14155f">Mende</string>
    <string name="string_0x7f141560">Meru</string>
    <string name="string_0x7f141561">Merwari</string>
    <string name="string_0x7f141562">Mewari</string>
    <string name="string_0x7f141563">Minangkabau</string>
    <string name="string_0x7f141564">Mingrelian</string>
    <string name="string_0x7f141565">Mingrelian</string>
    <string name="string_0x7f141566">abc → मंडयाली</string>
    <string name="string_0x7f141567">abc → മലയാളം</string>
    <string name="string_0x7f141568">abc → Монгол</string>
    <string name="string_0x7f141569">abc → মৈতৈলোন্</string>
    <string name="string_0x7f14156a">abc → ꯃꯤꯇꯩ</string>
    <string name="string_0x7f14156b">Moba</string>
    <string name="string_0x7f14156c">Moksha</string>
    <string name="string_0x7f14156d">Mon</string>
    <string name="string_0x7f14156e">Mongolian</string>
    <string name="string_0x7f14156f">Montenegrin</string>
    <string name="string_0x7f141570">Morse code</string>
    <string name="string_0x7f141571">Mossi</string>
    <string name="string_0x7f141572">abc → मराठी</string>
    <string name="string_0x7f141573">abc → मेवाड़ी</string>
    <string name="string_0x7f141574">Mundang</string>
    <string name="string_0x7f141575">Mundari</string>
    <string name="string_0x7f141576">abc → मालवी</string>
    <string name="string_0x7f141577">abc → مارواري</string>
    <string name="string_0x7f141578">Nande</string>
    <string name="string_0x7f141579">Native</string>
    <string name="string_0x7f14157a">Navajo</string>
    <string name="string_0x7f14157b">abc → नेपाली</string>
    <string name="string_0x7f14157c">Nenets</string>
    <string name="string_0x7f14157d">Nepali</string>
    <string name="string_0x7f14157e">Dynamic</string>
    <string name="string_0x7f14157f">Romanized</string>
    <string name="string_0x7f141580">Traditional</string>
    <string name="string_0x7f141581">Newari</string>
    <string name="string_0x7f141582">Ngambay</string>
    <string name="string_0x7f141583">Nias</string>
    <string name="string_0x7f141584">Nimadi</string>
    <string name="string_0x7f141585">abc → निमाड़ी</string>
    <string name="string_0x7f141586">Northern Luri</string>
    <string name="string_0x7f141587">Northern Min</string>
    <string name="string_0x7f141588">Northern Sami</string>
    <string name="string_0x7f141589">Northern Sotho</string>
    <string name="string_0x7f14158a">Bokmål</string>
    <string name="string_0x7f14158b">Ntcham</string>
    <string name="string_0x7f14158c">Nuosu</string>
    <string name="string_0x7f14158d">Nupe</string>
    <string name="string_0x7f14158e">Nyakyusa</string>
    <string name="string_0x7f14158f">Nyanja</string>
    <string name="string_0x7f141590">Nyaturu</string>
    <string name="string_0x7f141591">Nynorsk</string>
    <string name="string_0x7f141592">Odia</string>
    <string name="string_0x7f141593">Ojibwe</string>
    <string name="string_0x7f141594">abc → ଓଡ଼ିଆ</string>
    <string name="string_0x7f141595">Osage</string>
    <string name="string_0x7f141596">Ossetian</string>
    <string name="string_0x7f141597">abc → پنجابی</string>
    <string name="string_0x7f141598">abc → ਪੰਜਾਬੀ</string>
    <string name="string_0x7f141599">Pahari-Pothwari</string>
    <string name="string_0x7f14159a">Palatine German</string>
    <string name="string_0x7f14159b">Pa\'O Karen</string>
    <string name="string_0x7f14159c">Parkari Koli</string>
    <string name="string_0x7f14159d">Pashayi</string>
    <string name="string_0x7f14159e">Pashto</string>
    <string name="string_0x7f14159f">PC</string>
    <string name="string_0x7f1415a0">Persian</string>
    <string name="string_0x7f1415a1">abc → پہاڑی</string>
    <string name="string_0x7f1415a2">Piedmontese</string>
    <string name="string_0x7f1415a3">Pokot</string>
    <string name="string_0x7f1415a4">Pontic Greek</string>
    <string name="string_0x7f1415a5">abc → پشتو</string>
    <string name="string_0x7f1415a6">Pulaar</string>
    <string name="string_0x7f1415a7">Punjabi</string>
    <string name="string_0x7f1415a8">Purepecha</string>
    <string name="string_0x7f1415a9">Qashqai</string>
    <string name="string_0x7f1415aa">Quechua</string>
    <string name="string_0x7f1415ab">QÜERTY</string>
    <string name="string_0x7f1415ac">Quick</string>
    <string name="string_0x7f1415ad">QWERTY (\')</string>
    <string name="string_0x7f1415ae">QWERTY (Ç)</string>
    <string name="string_0x7f1415af">QWERTY (^)</string>
    <string name="string_0x7f1415b0">QWERTY (-)</string>
    <string name="string_0x7f1415b1">QWERTY (ʻ)</string>
    <string name="string_0x7f1415b2">QWERTY (Ñ)</string>
    <string name="string_0x7f1415b3">Pinyin</string>
    <string name="string_0x7f1415b4">Wubi</string>
    <string name="string_0x7f1415b5">Rangpuri</string>
    <string name="string_0x7f1415b6">Rejang</string>
    <string name="string_0x7f1415b7">abc → कामता</string>
    <string name="string_0x7f1415b8">Rohingya</string>
    <string name="string_0x7f1415b9">Romani</string>
    <string name="string_0x7f1415ba">Romanian</string>
    <string name="string_0x7f1415bb">Rundi</string>
    <string name="string_0x7f1415bc">Russian</string>
    <string name="string_0x7f1415be">Student</string>
    <string name="string_0x7f1415c1">Rusyn</string>
    <string name="string_0x7f1415c2">abc → मारवाड़ी</string>
    <string name="string_0x7f1415c3">abc → संस्कृतम्</string>
    <string name="string_0x7f1415c4">Sadri</string>
    <string name="string_0x7f1415c5">Sakha</string>
    <string name="string_0x7f1415c6">Samoan</string>
    <string name="string_0x7f1415c7">Sango</string>
    <string name="string_0x7f1415c8">Sanskrit</string>
    <string name="string_0x7f1415c9">Santali</string>
    <string name="string_0x7f1415ca">Sar</string>
    <string name="string_0x7f1415cb">Saraiki</string>
    <string name="string_0x7f1415cc">Sasak</string>
    <string name="string_0x7f1415cd">abc → সাঁওতালি</string>
    <string name="string_0x7f1415cf">abc → ᱥᱟᱱᱛᱟᱞᱤ</string>
    <string name="string_0x7f1415d0">Saurashtra</string>
    <string name="string_0x7f1415d1">abc → सदरी</string>
    <string name="string_0x7f1415d2">abc → شینا‬</string>
    <string name="string_0x7f1415d3">abc → سنڌي</string>
    <string name="string_0x7f1415d4">abc → सिन्धी</string>
    <string name="string_0x7f1415d5">Sebat Bet Gurage</string>
    <string name="string_0x7f1415d6">Serbian</string>
    <string name="string_0x7f1415d7">Serer</string>
    <string name="string_0x7f1415d8">Sgaw Karen</string>
    <string name="string_0x7f1415da">Shan</string>
    <string name="string_0x7f1415db">Shekhawati</string>
    <string name="string_0x7f1415dc">Sherpa</string>
    <string name="string_0x7f1415dd">Shina</string>
    <string name="string_0x7f1415de">abc → සිංහල</string>
    <string name="string_0x7f1415df">Siberian Tatar</string>
    <string name="string_0x7f1415e0">Silt\'e</string>
    <string name="string_0x7f1415e1">Sindhi</string>
    <string name="string_0x7f1415e2">Sinhala</string>
    <string name="string_0x7f1415e3">abc → सुरजापुरी</string>
    <string name="string_0x7f1415e4">abc → سرائيڪ</string>
    <string name="string_0x7f1415e5">abc → سرائیکی‬</string>
    <string name="string_0x7f1415e6">Soga</string>
    <string name="string_0x7f1415e7">Somali</string>
    <string name="string_0x7f1415e8">Soninke</string>
    <string name="string_0x7f1415e9">Southern Kurdish</string>
    <string name="string_0x7f1415ea">Southern Luri</string>
    <string name="string_0x7f1415eb">Southern Min</string>
    <string name="string_0x7f1415ec">Stroke</string>
    <string name="string_0x7f1415ed">Sundanese</string>
    <string name="string_0x7f1415ee">Supyire</string>
    <string name="string_0x7f1415ef">Surgujia</string>
    <string name="string_0x7f1415f0">Surjapuri</string>
    <string name="string_0x7f1415f1">Svorak</string>
    <string name="string_0x7f1415f2">Swedish</string>
    <string name="string_0x7f1415f3">Swiss</string>
    <string name="string_0x7f1415f4">Swiss German</string>
    <string name="string_0x7f1415f5">abc → शेखावाटी</string>
    <string name="string_0x7f1415f7">Sylheti</string>
    <string name="string_0x7f1415f8">Sylheti</string>
    <string name="string_0x7f1415f9">abc → தமிழ்</string>
    <string name="string_0x7f1415fa">Tabasaran</string>
    <string name="string_0x7f1415fb">Tai Dam</string>
    <string name="string_0x7f1415fc">Tai Lue</string>
    <string name="string_0x7f1415fd">Tai Nuea</string>
    <string name="string_0x7f1415ff">Tajik</string>
    <string name="string_0x7f141600">Talysh</string>
    <string name="string_0x7f141601">Azerbaijani</string>
    <string name="string_0x7f141602">Tamang</string>
    <string name="string_0x7f141603">Tamazight</string>
    <string name="string_0x7f141604">Tamazight</string>
    <string name="string_0x7f141605">Tamazight No Shift</string>
    <string name="string_0x7f141606">Tamil</string>
    <string name="string_0x7f141607">Tamil Phonetic</string>
    <string name="string_0x7f141608">Tatar</string>
    <string name="string_0x7f141609">Tati</string>
    <string name="string_0x7f14160a">Tausug</string>
    <string name="string_0x7f14160b">abc → ತುಳು</string>
    <string name="string_0x7f14160c">abc → తెలుగు</string>
    <string name="string_0x7f14160d">Telugu</string>
    <string name="string_0x7f14160e">Temne</string>
    <string name="string_0x7f14160f">Tetela</string>
    <string name="string_0x7f141610">Tetum</string>
    <string name="string_0x7f141612">Thai</string>
    <string name="string_0x7f141613">Tibetan</string>
    <string name="string_0x7f141614">Tibetan Alphabetical</string>
    <string name="string_0x7f141615">Tigrinya</string>
    <string name="string_0x7f141616">Tongan</string>
    <string name="string_0x7f141617">Torwali</string>
    <string name="string_0x7f141618">abc → ককবরক</string>
    <string name="string_0x7f141619">Tswa</string>
    <string name="string_0x7f14161a">Tswana</string>
    <string name="string_0x7f14161b">Tulu</string>
    <string name="string_0x7f14161c">Tumbuka</string>
    <string name="string_0x7f14161d">Turkish-F</string>
    <string name="string_0x7f14161e">Turkish-Q</string>
    <string name="string_0x7f14161f">Turkmen</string>
    <string name="string_0x7f141620">Tuvan</string>
    <string name="string_0x7f141621">Udmurt</string>
    <string name="string_0x7f141622">Ukrainian</string>
    <string name="string_0x7f141623">abc → মুন্ডা</string>
    <string name="string_0x7f141625">Upper Saxon</string>
    <string name="string_0x7f141626">abc → اردو</string>
    <string name="string_0x7f141627">Urdu</string>
    <string name="string_0x7f141628">Urum</string>
    <string name="string_0x7f141629">International</string>
    <string name="string_0x7f14162a">Uyghur</string>
    <string name="string_0x7f14162b">Uzbek</string>
    <string name="string_0x7f14162c">abc → वऱ्हाडी</string>
    <string name="string_0x7f14162d">Vai</string>
    <string name="string_0x7f14162e">Valencian</string>
    <string name="string_0x7f14162f">Varhadi</string>
    <string name="string_0x7f141631">Vasavi</string>
    <string name="string_0x7f141632">Venetian</string>
    <string name="string_0x7f141633">Veps</string>
    <string name="string_0x7f141634">Võro</string>
    <string name="string_0x7f141635">Wagdi</string>
    <string name="string_0x7f141636">Wanetsi</string>
    <string name="string_0x7f141637">Wayuu</string>
    <string name="string_0x7f141638">abc → वागड़ी</string>
    <string name="string_0x7f141639">Welsh</string>
    <string name="string_0x7f14163a">Cham</string>
    <string name="string_0x7f14163b">Wolof</string>
    <string name="string_0x7f14163c">abc → मेरवारी</string>
    <string name="string_0x7f14163d">Xaasongaxango</string>
    <string name="string_0x7f14163e">abc → कांगड़ी</string>
    <string name="string_0x7f14163f">Yao</string>
    <string name="string_0x7f141640">Yiddish</string>
    <string name="string_0x7f141641">Zarma</string>
    <string name="string_0x7f141642">Zhuyin</string>
    <string name="string_0x7f141643">Microphone already in use</string>
    <string name="string_0x7f141644">Exit dictation mode</string>
    <string name="string_0x7f141645">Dismiss permanently</string>
    <string name="string_0x7f141646">Voice command list closed.</string>
    <string name="string_0x7f141647">Minimize</string>
    <string name="string_0x7f141648">Collapse keyboard</string>
    <string name="string_0x7f141649">Educational tip about replacing text using voice.</string>
    <string name="string_0x7f14164a">Changes you make to dictated text may be used to improve your use of voice typing features.</string>
    <string name="string_0x7f14164b">A banner to let users know that changes they make to text may be used to improve voice typing features for their use.</string>
    <string name="string_0x7f14164c">Voice input not supported here</string>
    <string name="string_0x7f14164d">a promo to confirm with users that they have agreed to donate their audio input to help improve voice typing.</string>
    <string name="string_0x7f14164e">Thanks for improving voice typing</string>
    <string name="string_0x7f14164f">If you agree, snippets of your audio input on Gboard will be sent to and stored by Google to help improve voice typing for everyone.</string>
    <string name="string_0x7f141650">Your audio snippets will be sent to and stored on Google’s servers and used in line with Google\'s &lt;linkable&gt;privacy policy.&lt;/linkable&gt; They\'ll only be used to improve speech technology. As part of this improvement, human reviewers may listen to or transcribe some snippets.</string>
    <string name="string_0x7f141651">Used only to improve technology</string>
    <string name="string_0x7f141652">&lt;html&gt;You can remove permission to store new audio snippets on Google servers anytime by turning this feature off in &lt;linkable&gt;keyboard settings.&lt;/linkable&gt; You won\'t have access to your audio snippets once they\'re sent to Google.&lt;/html&gt;</string>
    <string name="string_0x7f141653">Change your settings anytime</string>
    <string name="string_0x7f141654">Your audio snippets won\'t be associated with you or your account. Snippets include a maximum of 15 seconds of speech and may be up to 25 seconds long if there are periods of silence or unrecognized speech. Google won\'t keep them beyond 18 months.</string>
    <string name="string_0x7f141655">Not associated with you</string>
    <string name="string_0x7f141656">Horizontal divider</string>
    <string name="string_0x7f141657">Donating audio snippets</string>
    <string name="string_0x7f141658">A notification which asks users to try again when writes to create voice donation audit records fail.</string>
    <string name="string_0x7f141659">I\'m in</string>
    <string name="string_0x7f14165a">When you talk to Gboard, you can donate snippets of your speech to help improve the technology</string>
    <string name="string_0x7f14165b">Make voice typing better for everyone</string>
    <string name="string_0x7f14165c">Unable to turn on audio donations. Please try again in a few moments.</string>
    <string name="string_0x7f14165d">Unable to turn off audio donations. Please try again in a few moments.</string>
    <string name="string_0x7f14165e">A promo to let users know they can help improve voice typing.</string>
    <string name="string_0x7f14165f">Help improve voice typing?</string>
    <string name="string_0x7f141660">A promo to remind the user that voice donation is enabled.</string>
    <string name="string_0x7f141662">Initializing…</string>
    <string name="string_0x7f141663">Listening…</string>
    <string name="string_0x7f141664">Speak now</string>
    <string name="string_0x7f141665">Voice typing disabled</string>
    <string name="string_0x7f141666">Insert text</string>
    <string name="string_0x7f141667">Use voice typing</string>
    <string name="string_0x7f141668">&lt;helpcenterlink&gt;Learn more about advanced features&lt;/helpcenterlink&gt;</string>
    <string name="string_0x7f141669">Educational tip about how to open commands list.</string>
    <string name="string_0x7f14166a">Educational tip about long pressing the microphone to start voice dictation in locked mode.</string>
    <string name="string_0x7f14166b">Minimize keyboard</string>
    <string name="string_0x7f14166c">Hide your keyboard while voice typing</string>
    <string name="string_0x7f14166d">Educational tip about dictation in multiple languages.</string>
    <string name="string_0x7f14166e">Voice input is not available right now</string>
    <string name="string_0x7f14166f">DOWNLOAD NOW</string>
    <string name="string_0x7f141670">Downloading voice models</string>
    <string name="string_0x7f141671">Waiting for WiFi</string>
    <string name="string_0x7f141672">&lt;voicetypingsettingslink&gt;Manage settings&lt;/voicetypingsettingslink&gt;</string>
    <string name="string_0x7f141673">Allow</string>
    <string name="string_0x7f141674">Deny</string>
    <string name="string_0x7f141675">Gboard needs access to the microphone in order to enable voice typing.</string>
    <string name="string_0x7f141676">Mic permission required</string>
    <string name="string_0x7f141677">Back</string>
    <string name="string_0x7f141678">To quickly find the toolbar, tap Minimize on your keyboard while voice typing</string>
    <string name="string_0x7f141679">To quickly find the toolbar, tap MINIMIZE minimize icon on your keyboard while voice typing</string>
    <string name="string_0x7f14167a">Quickly switch from the toolbar to the keyboard. Just tap the keyboard icon.</string>
    <string name="string_0x7f14167b">Skip</string>
    <string name="string_0x7f14167c">Use the toolbar for easy voice typing</string>
    <string name="string_0x7f14167d">Open the keyboard anytime</string>
    <string name="string_0x7f14167e">Voice input started automatically</string>
    <string name="string_0x7f14167f">Voice input stopped</string>
    <string name="string_0x7f141680">Google Voice Search is not supported on your device</string>
    <string name="string_0x7f141681">More voice options</string>
    <string name="string_0x7f141682">Decrease volume</string>
    <string name="string_0x7f141683">Mute</string>
    <string name="string_0x7f141684">Increase volume</string>
    <string name="string_0x7f141685">Make it friendly</string>
    <string name="string_0x7f141686">Elaborate it</string>
    <string name="string_0x7f141687">Emojify it</string>
    <string name="string_0x7f141688">Make it professional</string>
    <string name="string_0x7f141689">Fix it</string>
    <string name="string_0x7f14168a">Rephrase it</string>
    <string name="string_0x7f14168b">Shorten it</string>
    <string name="string_0x7f14168c" formatted="false">Next time try saying:\n%1$s</string>
    <string name="string_0x7f14168d">Blog</string>
    <string name="string_0x7f14168e">Custom</string>
    <string name="string_0x7f14168f">FTP</string>
    <string name="string_0x7f141690">Home</string>
    <string name="string_0x7f141691">Homepage</string>
    <string name="string_0x7f141692">Other</string>
    <string name="string_0x7f141693">Profile</string>
    <string name="string_0x7f141694">Work</string>
    <string name="string_0x7f141695">Hide writing tools</string>
    <string name="string_0x7f141696">Show writing tools</string>
    <string name="string_0x7f141697">Handwriting demo is not available in this input field</string>
    <string name="string_0x7f141698">Physical and on-screen keyboard layouts don’t match. Adjust in settings?</string>
    <string name="string_0x7f141699">No, thanks</string>
    <string name="string_0x7f14169a">Go to settings</string>
    <string name="string_0x7f14169b">An integer value in pixels used to move the docked horizontal toolbar down.</string>
    <string name="string_0x7f14169c">Vertical offset of docked horizontal toolbar</string>
    <string name="string_0x7f1416a0">Each of your Gboard settings applies to both your personal profile and your work profile, but neither profile can access suggestions, clipboard content, dictionaries, or recent emojis associated with the other profile</string>
    <string name="string_0x7f1416a1">Write in text fields</string>
    <string name="string_0x7f1416a2">writing_helper_enable_by_word_revert=false</string>
    <string name="string_0x7f1416a3">Connect to Wi-Fi to automatically update your writing tools</string>
    <string name="string_0x7f1416a4">To create suggestions, your text will be sent to Google and temporarily processed. No audio or voice data is sent.</string>
    <string name="string_0x7f1416a5">Powerful tools to improve\nyour writing</string>
    <string name="string_0x7f1416a6">Show writing tools icon in suggestion strip while typing</string>
    <string name="string_0x7f1416a7">Describe your edit</string>
    <string name="string_0x7f1416a9">Whether to enable Writing Tools V1.5 hybrid (PI + on-device) mode.</string>
    <string name="string_0x7f1416aa">Enable Writing Tools Hybrid Mode</string>
    <string name="string_0x7f1416ab">Your original text and feedback will be sent to Google and may be read by human reviewers to improve this feature and Google’s machine learning technologies. Do not send feedback if your text contains personal information that can be used to identify you or others.</string>
    <string name="string_0x7f1416ac">Help</string>
    <string name="string_0x7f1416ad">Enter some text to use writing tools</string>
    <string name="string_0x7f1416ae">Next</string>
    <string name="string_0x7f1416af">Previous</string>
    <string name="string_0x7f1416b0">Generating messages…</string>
    <string name="string_0x7f1416b1">Popup Window</string>
    <string name="string_0x7f1416b2">This feature is not available in this field</string>
    <string name="string_0x7f1416ba">Use this</string>
    <string name="string_0x7f1416bc">Report</string>
    <string name="string_0x7f1416bd">Report this</string>
    <string name="string_0x7f1416be">Scroll to left</string>
    <string name="string_0x7f1416bf">Scroll to right</string>
    <string name="string_0x7f1416c0">Show less</string>
    <string name="string_0x7f1416c1">Show more</string>
    <string name="string_0x7f1416c2">Friendly</string>
    <string name="string_0x7f1416c3">Elaborate</string>
    <string name="string_0x7f1416c4">Emojify</string>
    <string name="string_0x7f1416c5">Professional</string>
    <string name="string_0x7f1416c6">History</string>
    <string name="string_0x7f1416c7">Image</string>
    <string name="string_0x7f1416c8">Proofread</string>
    <string name="string_0x7f1416c9">Rephrase</string>
    <string name="string_0x7f1416ca">Shorten</string>
    <string name="string_0x7f1416cb">Suggested</string>
    <string name="string_0x7f1416cc">Couldn’t load suggestions</string>
    <string name="string_0x7f1416cd">Writing tools are unavailable right now</string>
    <string name="string_0x7f1416ce">To use this feature, enable Writing Tools V2 in Gboard Settings or flags.</string>
    <string name="string_0x7f1416cf">To use this feature, please adjust your display size.</string>
    <string name="string_0x7f1416d0">Powerful tools to help you fix mistakes, shorten text, use a professional tone, and more</string>
    <string name="string_0x7f1416d1">Type something to get started</string>
    <string name="string_0x7f1416d2">www dot</string>
    <string name="string_0x7f1416d3">W X Y Z</string>
    <string name="string_0x7f1416d4">Tap a smiley to get stickers</string>
    <string name="pixelboard_patches_settings_title">Advanced settings</string>
    <string name="pixelboard_patches_updates_title">PixelBoard updates</string>
    <string name="pixelboard_clipboard_pin_tip_short">Recent</string>
    <string name="string_0x7f1402b9">-af</string>
    <string name="string_0x7f140058">«ነገ እንገናኛለን፣ ⁦ठीक हैं？⁩»\n«⁦がんばって、⁩ማድረግ ይችላሉ!»</string>
    <string name="string_0x7f141661" formatted="false">«%s»</string>
    <string name="string_0x7f1416bb">«ይህን ተጠቀም»</string>
    <string name="string_0x7f1410b5" formatted="false">.,;:!?)]}%&amp;»“</string>
    <string name="string_0x7f140b13">(Sehr geehrter|Sehr geehrte|Liebe|Lieber|Hallo)(,| [^\n,]*,)[\n ]*</string>
    <string name="string_0x7f14169f">aka inc vs esp etc</string>
    <string name="string_0x7f1410b4">!?</string>
    <string name="string_0x7f14169e">po\'</string>
    <string name="string_0x7f14044a">\'ss02\' 1</string>
</resources>
```

### Colors (396)
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <color name="color_0x7f060000">#FF80CBC4</color>
    <color name="color_0x7f060001">#FF80CBC4</color>
    <color name="color_0x7f060002">#FFFFFFFF</color>
    <color name="color_0x7f060003">#FF37474F</color>
    <color name="color_0x7f060004">#FFFFFFFF</color>
    <color name="color_0x7f060013">#FF7FA87F</color>
    <color name="color_0x7f060022">#30000000</color>
    <color name="color_0x7f060066">#FF4285F4</color>
    <color name="color_0x7f060067">#FF34A853</color>
    <color name="color_0x7f060068">#FFEA4335</color>
    <color name="color_0x7f060069">#FFF1BC29</color>
    <color name="color_0x7f06006f">#264285F4</color>
    <color name="color_0x7f060070">#54669DF6</color>
    <color name="color_0x7f060075">#FF263238</color>
    <color name="color_0x7f060076">#FFECEFF1</color>
    <color name="color_0x7f06007b">#FF4F4F51</color>
    <color name="color_0x7f06007c">#00000000</color>
    <color name="color_0x7f06007d">#00000000</color>
    <color name="color_0x7f06007e">#00000000</color>
    <color name="color_0x7f06007f">#00000000</color>
    <color name="color_0x7f060080">#00000000</color>
    <color name="color_0x7f060081">#FFFFFFFF</color>
    <color name="color_0x7f060082">#0FFFFFFF</color>
    <color name="color_0x7f060083">#FF4F4F51</color>
    <color name="color_0x7f060084">#14000000</color>
    <color name="color_0x7f060085">#33000000</color>
    <color name="color_0x7f060086">#FF1A73E8</color>
    <color name="color_0x7f060087">#80FFFFFF</color>
    <color name="color_0x7f060088">#80000000</color>
    <color name="color_0x7f06008d">#FF514B40</color>
    <color name="color_0x7f06008e">#FF8E8A82</color>
    <color name="color_0x7f06008f">#FF514B40</color>
    <color name="color_0x7f060090">#FFFFFFFF</color>
    <color name="color_0x7f060091">#FFFAF9F5</color>
    <color name="color_0x7f060092">#FFE8E1D7</color>
    <color name="color_0x7f060093">#FF1C1B1F</color>
    <color name="color_0x7f060094">#FFF2EFE9</color>
    <color name="color_0x7f060095">#FF635F57</color>
    <color name="color_0x7f060096">#FF5A595B</color>
    <color name="color_0x7f060097">#FFD6D7D7</color>
    <color name="color_0x7f06009a">#FF21272B</color>
    <color name="color_0x7f06009b">#FF999999</color>
    <color name="color_0x7f06009c">#1AFFFFFF</color>
    <color name="color_0x7f06009d">#FF424242</color>
    <color name="color_0x7f06009e">#FFFFFFFF</color>
    <color name="color_0x7f0600a1">#FF999999</color>
    <color name="color_0x7f0600a2">#FF999999</color>
    <color name="color_0x7f0600a3">#FF1A73E8</color>
    <color name="color_0x7f0600a4">#FF424242</color>
    <color name="color_0x7f0600a9">#1FFFFFFF</color>
    <color name="color_0x7f0600ab">#FFC7E4FF</color>
    <color name="color_0x7f0600ac">#FF3C8FE3</color>
    <color name="color_0x7f0600ad">#FFDCE2FF</color>
    <color name="color_0x7f0600ae">#FF987BE9</color>
    <color name="color_0x7f0600af">#FFD7E6FF</color>
    <color name="color_0x7f0600b0">#FF2E64DE</color>
    <color name="color_0x7f0600c3">#8A000000</color>
    <color name="color_0x7f0600c6">#FF121212</color>
    <color name="color_0x7f0600c7">#FFCF6679</color>
    <color name="color_0x7f0600c8">#FFFFFFFF</color>
    <color name="color_0x7f0600c9">#FF000000</color>
    <color name="color_0x7f0600ca">#FF000000</color>
    <color name="color_0x7f0600cb">#FF000000</color>
    <color name="color_0x7f0600cc">#FFFFFFFF</color>
    <color name="color_0x7f0600cd">#FFBA86FC</color>
    <color name="color_0x7f0600ce">#FF000000</color>
    <color name="color_0x7f0600cf">#FF3700B3</color>
    <color name="color_0x7f0600d0">#FF03DAC6</color>
    <color name="color_0x7f0600d1">#FF03DAC6</color>
    <color name="color_0x7f0600d2">#FF121212</color>
    <color name="color_0x7f0600d3">#FFFFFFFF</color>
    <color name="color_0x7f0600d4">#FFB00020</color>
    <color name="color_0x7f0600d5">#FF000000</color>
    <color name="color_0x7f0600d6">#FFFFFFFF</color>
    <color name="color_0x7f0600d7">#FFFFFFFF</color>
    <color name="color_0x7f0600d8">#FF000000</color>
    <color name="color_0x7f0600d9">#FF000000</color>
    <color name="color_0x7f0600da">#FF6200EE</color>
    <color name="color_0x7f0600db">#FF3700B3</color>
    <color name="color_0x7f0600dc">#FF3700B3</color>
    <color name="color_0x7f0600dd">#FF03DAC6</color>
    <color name="color_0x7f0600de">#FF018786</color>
    <color name="color_0x7f0600df">#FFFFFFFF</color>
    <color name="color_0x7f0600e4">#0A000000</color>
    <color name="color_0x7f0600e5">#0F000000</color>
    <color name="color_0x7f0600e6">#1AFFFFFF</color>
    <color name="color_0x7f0600e7">#2EFFFFFF</color>
    <color name="color_0x7f0600e9">#FF323232</color>
    <color name="color_0x7f0600f0">#FFFFFFFF</color>
    <color name="color_0x7f0600f1">#FFA9D288</color>
    <color name="color_0x7f0600f2">#FFFF7043</color>
    <color name="color_0x7f0600f3">#FFFF5722</color>
    <color name="color_0x7f0600f4">#E637474F</color>
    <color name="color_0x7f0600f5">#FF4285F4</color>
    <color name="color_0x7f0600f8">#FF313539</color>
    <color name="color_0x7f0600f9">#FF90CEF4</color>
    <color name="color_0x7f0600fa">#FFDFE3E7</color>
    <color name="color_0x7f0600fb">#FFDFE3E7</color>
    <color name="color_0x7f0600fc">#FF1D6586</color>
    <color name="color_0x7f0600fd">#FF181C1F</color>
    <color name="color_0x7f0600fe">#1A000000</color>
    <color name="color_0x7f060104">#FFD1E1FF</color>
    <color name="color_0x7f060135">#FF6991D6</color>
    <color name="color_0x7f06025a">#FF410E0B</color>
    <color name="color_0x7f06025b">#FFFFFFFF</color>
    <color name="color_0x7f06025c">#FF601410</color>
    <color name="color_0x7f06025d">#FF8C1D18</color>
    <color name="color_0x7f06025e">#FFB3261E</color>
    <color name="color_0x7f060262">#FFF2B8B5</color>
    <color name="color_0x7f060263">#FFF9DEDC</color>
    <color name="color_0x7f060278">#FF474747</color>
    <color name="color_0x7f06027a">#FF777777</color>
    <color name="color_0x7f06028f">#FF1F1F1F</color>
    <color name="color_0x7f060290">#FFFFFFFF</color>
    <color name="color_0x7f060293">#FF303030</color>
    <color name="color_0x7f06029a">#FF131314</color>
    <color name="color_0x7f06029f">#FFE3E3E3</color>
    <color name="color_0x7f0602a2">#FFF2F2F2</color>
    <color name="color_0x7f0602aa">#FF444746</color>
    <color name="color_0x7f0602ac">#FF747775</color>
    <color name="color_0x7f0602ad">#FF8E918F</color>
    <color name="color_0x7f0602af">#FFC4C7C5</color>
    <color name="color_0x7f0602b0">#FFE1E3E1</color>
    <color name="color_0x7f0602cf">#FF041E49</color>
    <color name="color_0x7f0602d0">#FFFFFFFF</color>
    <color name="color_0x7f0602d1">#FF062E6F</color>
    <color name="color_0x7f0602d2">#FF0842A0</color>
    <color name="color_0x7f0602d3">#FF0B57D0</color>
    <color name="color_0x7f0602d6">#FF7CACF8</color>
    <color name="color_0x7f0602d7">#FFA8C7FA</color>
    <color name="color_0x7f0602d8">#FFD3E3FD</color>
    <color name="color_0x7f0602f7">#FF001D35</color>
    <color name="color_0x7f0602f8">#FFFFFFFF</color>
    <color name="color_0x7f0602f9">#FF003355</color>
    <color name="color_0x7f0602fa">#FF004A77</color>
    <color name="color_0x7f0602fb">#FF00639B</color>
    <color name="color_0x7f0602fe">#FF5AB3F0</color>
    <color name="color_0x7f0602ff">#FF7FCFFF</color>
    <color name="color_0x7f060300">#FFC2E7FF</color>
    <color name="color_0x7f060305">#FF072711</color>
    <color name="color_0x7f060306">#FFFFFFFF</color>
    <color name="color_0x7f060307">#FF0A3818</color>
    <color name="color_0x7f060308">#FF0F5223</color>
    <color name="color_0x7f060309">#FF146C2E</color>
    <color name="color_0x7f06030d">#FF6DD58C</color>
    <color name="color_0x7f06030e">#FFC4EED0</color>
    <color name="color_0x7f060312">#FFFFFFFF</color>
    <color name="color_0x7f060320">#99000000</color>
    <color name="color_0x7f060343">#FF37393B</color>
    <color name="color_0x7f060344">#FF1E1F20</color>
    <color name="color_0x7f060345">#FF282A2C</color>
    <color name="color_0x7f060346">#FF333537</color>
    <color name="color_0x7f060347">#FF1B1B1B</color>
    <color name="color_0x7f060348">#FF0E0E0E</color>
    <color name="color_0x7f060349">#FF131314</color>
    <color name="color_0x7f0603d5">#FFF0F4F9</color>
    <color name="color_0x7f0603d6">#FFE9EEF6</color>
    <color name="color_0x7f0603d7">#FFDDE3EA</color>
    <color name="color_0x7f0603d8">#FFF8FAFD</color>
    <color name="color_0x7f0603da">#FFD3DBE5</color>
    <color name="color_0x7f0603f4">#FF000000</color>
    <color name="color_0x7f0603fa">#FF4285F4</color>
    <color name="color_0x7f0603fb">#FF1A73E8</color>
    <color name="color_0x7f0603fc">#FF1967D2</color>
    <color name="color_0x7f06040e">#FF34A853</color>
    <color name="color_0x7f060415">#FFDADCE0</color>
    <color name="color_0x7f060417">#FFF8F9FA</color>
    <color name="color_0x7f060418">#FF9AA0A6</color>
    <color name="color_0x7f06041a">#FF5F6368</color>
    <color name="color_0x7f06041b">#FF3C4043</color>
    <color name="color_0x7f06041c">#FF202124</color>
    <color name="color_0x7f060445">#FFFFFFFF</color>
    <color name="color_0x7f06044c">#FFF9AB00</color>
    <color name="color_0x7f06056f">#FF5F6368</color>
    <color name="color_0x7f060570">#FF3C4043</color>
    <color name="color_0x7f0605c1">#00000000</color>
    <color name="color_0x7f0605cd">#FF999999</color>
    <color name="color_0x7f0605ce">#FF00FFFF</color>
    <color name="color_0x7f0605d2">#6680CBC4</color>
    <color name="color_0x7f0605d3">#66009688</color>
    <color name="color_0x7f0605d4">#FF777777</color>
    <color name="color_0x7f0605d5">#8833B5E5</color>
    <color name="color_0x7f0605d6">#77FF4444</color>
    <color name="color_0x7f0605d7">#FFFFFFFF</color>
    <color name="color_0x7f0605d8">#80FFFFFF</color>
    <color name="color_0x7f0605d9">#FFF1F3F4</color>
    <color name="color_0x7f0605db">#FF616161</color>
    <color name="color_0x7f0605dc">#FFF8F9FA</color>
    <color name="color_0x7f0605dd">#FF202124</color>
    <color name="color_0x7f0605de">#CC80CBC4</color>
    <color name="color_0x7f0605df">#FF26A69A</color>
    <color name="color_0x7f0605e0">#1FFFFFFF</color>
    <color name="color_0x7f0605e1">#0DFFFFFF</color>
    <color name="color_0x7f0605e2">#3DFFFFFF</color>
    <color name="color_0x7f0605e3">#3DFFFFFF</color>
    <color name="color_0x7f0605e5">#1937474F</color>
    <color name="color_0x7f0605e6">#1AFFFFFF</color>
    <color name="color_0x7f0605e7">#FF000000</color>
    <color name="color_0x7f0605e8">#1AFFFFFF</color>
    <color name="color_0x7f0605e9">#99FFFFFF</color>
    <color name="color_0x7f0605ea">#CCBAE2DB</color>
    <color name="color_0x7f0605eb">#CCFFFFFF</color>
    <color name="color_0x7f0605ec">#CCFFFFFF</color>
    <color name="color_0x7f0605ed">#54CFD8DC</color>
    <color name="color_0x7f0605ee">#FFFFFFFF</color>
    <color name="color_0x7f0605ef">#FF4DB6AC</color>
    <color name="color_0x7f0605f0">#CCFFFFFF</color>
    <color name="color_0x7f0605f1">#99FFFFFF</color>
    <color name="color_0x7f0605f2">#ADFFFFFF</color>
    <color name="color_0x7f0605f3">#99FFFFFF</color>
    <color name="color_0x7f0605f4">#99FFFFFF</color>
    <color name="color_0x7f0605f5">#6037474F</color>
    <color name="color_0x7f0606d0">#FF410E0B</color>
    <color name="color_0x7f0606d1">#FFFFFFFF</color>
    <color name="color_0x7f0606d2">#FF601410</color>
    <color name="color_0x7f0606d3">#FF8C1D18</color>
    <color name="color_0x7f0606d4">#FFB3261E</color>
    <color name="color_0x7f0606d8">#FFF2B8B5</color>
    <color name="color_0x7f0606d9">#FFF9DEDC</color>
    <color name="color_0x7f060705">#FF1D1B20</color>
    <color name="color_0x7f060706">#FFFFFFFF</color>
    <color name="color_0x7f060707">#FF211F26</color>
    <color name="color_0x7f060708">#FF2B2930</color>
    <color name="color_0x7f060709">#FF322F35</color>
    <color name="color_0x7f06070a">#FF36343B</color>
    <color name="color_0x7f06070b">#FF3B383E</color>
    <color name="color_0x7f06070d">#FF0F0D13</color>
    <color name="color_0x7f060710">#FF141218</color>
    <color name="color_0x7f060714">#FFDED8E1</color>
    <color name="color_0x7f060715">#FFE6E0E9</color>
    <color name="color_0x7f060716">#FFECE6F0</color>
    <color name="color_0x7f060717">#FFF3EDF7</color>
    <color name="color_0x7f060718">#FFF5EFF7</color>
    <color name="color_0x7f060719">#FFF7F2FA</color>
    <color name="color_0x7f06071a">#FFFEF7FF</color>
    <color name="color_0x7f060720">#FF49454F</color>
    <color name="color_0x7f060722">#FF79747E</color>
    <color name="color_0x7f060723">#FF938F99</color>
    <color name="color_0x7f060725">#FFCAC4D0</color>
    <color name="color_0x7f060726">#FFE7E0EC</color>
    <color name="color_0x7f060745">#FF21005D</color>
    <color name="color_0x7f060746">#FFFFFFFF</color>
    <color name="color_0x7f060747">#FF381E72</color>
    <color name="color_0x7f060748">#FF4F378B</color>
    <color name="color_0x7f060749">#FF6750A4</color>
    <color name="color_0x7f06074d">#FFD0BCFF</color>
    <color name="color_0x7f06074e">#FFEADDFF</color>
    <color name="color_0x7f06076d">#FF1D192B</color>
    <color name="color_0x7f06076e">#FFFFFFFF</color>
    <color name="color_0x7f06076f">#FF332D41</color>
    <color name="color_0x7f060770">#FF4A4458</color>
    <color name="color_0x7f060771">#FF625B71</color>
    <color name="color_0x7f060775">#FFCCC2DC</color>
    <color name="color_0x7f060776">#FFE8DEF8</color>
    <color name="color_0x7f06077b">#FF31111D</color>
    <color name="color_0x7f06077c">#FFFFFFFF</color>
    <color name="color_0x7f06077d">#FF492532</color>
    <color name="color_0x7f06077e">#FF633B48</color>
    <color name="color_0x7f06077f">#FF7D5260</color>
    <color name="color_0x7f060783">#FFEFB8C8</color>
    <color name="color_0x7f060784">#FFFFD8E4</color>
    <color name="color_0x7f060871">#FF80CBC4</color>
    <color name="color_0x7f060872">#FF008577</color>
    <color name="color_0x7f0608bd">#FFF5F5F5</color>
    <color name="color_0x7f0608bf">#FFFAFAFA</color>
    <color name="color_0x7f0608c0">#FF757575</color>
    <color name="color_0x7f0608c1">#FF424242</color>
    <color name="color_0x7f0608c2">#FF303030</color>
    <color name="color_0x7f0608c3">#FF212121</color>
    <color name="color_0x7f0608d4">#FFFFFFFF</color>
    <color name="color_0x7f0608d5">#FFFFFFFF</color>
    <color name="color_0x7f0608d6">#FFFFFFFF</color>
    <color name="color_0x7f0608d7">#FFFFFFFF</color>
    <color name="color_0x7f0608d8">#FFFFFFFF</color>
    <color name="color_0x7f0608d9">#FFFFFFFF</color>
    <color name="color_0x7f0608da">#FFFFFFFF</color>
    <color name="color_0x7f0608db">#FFFFFFFF</color>
    <color name="color_0x7f0608dc">#FFFFFFFF</color>
    <color name="color_0x7f0608dd">#FFFFFFFF</color>
    <color name="color_0x7f0608de">#FFFFFFFF</color>
    <color name="color_0x7f0608df">#FFFFFFFF</color>
    <color name="color_0x7f0608e0">#FFFFFFFF</color>
    <color name="color_0x7f0608e1">#FFFFFFFF</color>
    <color name="color_0x7f0608e2">#FFFFFFFF</color>
    <color name="color_0x7f0608e3">#FFFFFFFF</color>
    <color name="color_0x7f0608e4">#FFFFFFFF</color>
    <color name="color_0x7f0608e5">#FFFFFFFF</color>
    <color name="color_0x7f0608e6">#FFFFFFFF</color>
    <color name="color_0x7f0608e7">#FFFFFFFF</color>
    <color name="color_0x7f0608e8">#FFFFFFFF</color>
    <color name="color_0x7f0608e9">#FFFFFFFF</color>
    <color name="color_0x7f0608ea">#FFFFFFFF</color>
    <color name="color_0x7f0608ed">#FFFFFFFF</color>
    <color name="color_0x7f0608ee">#FFFFFFFF</color>
    <color name="color_0x7f0608f1">#FFFFFFFF</color>
    <color name="color_0x7f0608f2">#FFFFFFFF</color>
    <color name="color_0x7f0608f3">#FFFFFFFF</color>
    <color name="color_0x7f0608f4">#FFFFFFFF</color>
    <color name="color_0x7f0608f5">#FFFFFFFF</color>
    <color name="color_0x7f0608f6">#FFFFFFFF</color>
    <color name="color_0x7f0608f7">#FFFFFFFF</color>
    <color name="color_0x7f0608f8">#FFFFFFFF</color>
    <color name="color_0x7f0608f9">#FFFFFFFF</color>
    <color name="color_0x7f0608fa">#FFFFFFFF</color>
    <color name="color_0x7f0608fb">#FFFFFFFF</color>
    <color name="color_0x7f0608fc">#FFFFFFFF</color>
    <color name="color_0x7f0608fd">#FFFFFFFF</color>
    <color name="color_0x7f0608fe">#FFFFFFFF</color>
    <color name="color_0x7f0608ff">#FFFFFFFF</color>
    <color name="color_0x7f060900">#FFFFFFFF</color>
    <color name="color_0x7f060901">#FFFFFFFF</color>
    <color name="color_0x7f060911">#1AFFFFFF</color>
    <color name="color_0x7f06093a">#52000000</color>
    <color name="color_0x7f060945">#6B000000</color>
    <color name="color_0x7f060946">#1F000000</color>
    <color name="color_0x7f060948">#00000000</color>
    <color name="color_0x7f060949">#DE000000</color>
    <color name="color_0x7f06094d">#FF000000</color>
    <color name="color_0x7f06094f">#FF5F6368</color>
    <color name="color_0x7f060950">#FF3C474C</color>
    <color name="color_0x7f060951">#FFFFFFFF</color>
    <color name="color_0x7f060952">#88333333</color>
    <color name="color_0x7f060953">#FFDDDDDD</color>
    <color name="color_0x7f06095a">#FFFFFFFF</color>
    <color name="color_0x7f06095b">#DE000000</color>
    <color name="color_0x7f06095c">#4DFFFFFF</color>
    <color name="color_0x7f06095d">#39000000</color>
    <color name="color_0x7f0609bc">#FF4285F4</color>
    <color name="color_0x7f0609bd">#FF3B78E7</color>
    <color name="color_0x7f0609cb">#FF0F9D58</color>
    <color name="color_0x7f0609da">#FFDB4437</color>
    <color name="color_0x7f0609e9">#FFF4B400</color>
    <color name="color_0x7f0609f8">#FF9E9E9E</color>
    <color name="color_0x7f060aa1">#FFFFFFFF</color>
    <color name="color_0x7f060aa5">#FFFFFFFF</color>
    <color name="color_0x7f060ab6">#33FFFFFF</color>
    <color name="color_0x7f060ab7">#1F000000</color>
    <color name="color_0x7f060ab8">#88000000</color>
    <color name="color_0x7f060ab9">#FFE8EAED</color>
    <color name="color_0x7f060aba">#FF202124</color>
    <color name="color_0x7f060abb">#FF757575</color>
    <color name="color_0x7f060abc">#B3FFFFFF</color>
    <color name="color_0x7f060abd">#8A000000</color>
    <color name="color_0x7f060abe">#36FFFFFF</color>
    <color name="color_0x7f060abf">#24000000</color>
    <color name="color_0x7f060ac0">#FFE53935</color>
    <color name="color_0x7f060b0b">#FFFFFFFF</color>
    <color name="color_0x7f060b0c">#FF00201C</color>
    <color name="color_0x7f060b0f">#FFFFFFFF</color>
    <color name="color_0x7f060b10">#FF051F1B</color>
    <color name="color_0x7f060b13">#FF1B1B1B</color>
    <color name="color_0x7f060b15">#FF474747</color>
    <color name="color_0x7f060b1a">#FF777777</color>
    <color name="color_0x7f060b1b">#FFC7C6C5</color>
    <color name="color_0x7f060b1c">#FF006B5F</color>
    <color name="color_0x7f060b1d">#FFC5EAE2</color>
    <color name="color_0x7f060b21">#FF4A635E</color>
    <color name="color_0x7f060b22">#FFCCE8E2</color>
    <color name="color_0x7f060b25">#FFF9FAF8</color>
    <color name="color_0x7f060b26">#FFF9FAF8</color>
    <color name="color_0x7f060b27">#FFEEEEEE</color>
    <color name="color_0x7f060b28">#FFE8E8E8</color>
    <color name="color_0x7f060b29">#FFE3E3E3</color>
    <color name="color_0x7f060b2a">#FFF4F4F4</color>
    <color name="color_0x7f060b2c">#FFDADADA</color>
    <color name="color_0x7f060b2e">#FFE3E3E3</color>
    <color name="color_0x7f060b53">#BFFFFFFF</color>
    <color name="color_0x7f060b5f">#FF80CBC4</color>
    <color name="color_0x7f060b63">#FF4285F4</color>
    <color name="color_0x7f060b64">#FFF1F3F4</color>
    <color name="color_0x7f060b65">#FFD2E3FC</color>
    <color name="color_0x7f060b66">#FFFEDFC8</color>
    <color name="color_0x7f060b67">#FFCEEAD6</color>
    <color name="color_0x7f060b68">#FFFAD2CF</color>
    <color name="color_0x7f060b69">#FFFEEFC3</color>
    <color name="color_0x7f060b6a">#FFFDCFE8</color>
    <color name="color_0x7f060b6b">#FF616161</color>
    <color name="color_0x7f060b6c">#FFBDBDBD</color>
    <color name="color_0x7f060b6f">#FFBDBDBD</color>
    <color name="color_0x7f060b70">#FFF1F1F1</color>
    <color name="color_0x7f060b71">#3DFFFFFF</color>
    <color name="color_0x7f060b72">#32FFFFFF</color>
    <color name="color_0x7f060b74">#80000000</color>
    <color name="color_0x7f060b75">#FF21272B</color>
    <color name="color_0x7f060b76">#4CFFFFFF</color>
    <color name="color_0x7f060b77">#4C000000</color>
    <color name="color_0x7f060b78">#E6616161</color>
    <color name="color_0x7f060b79">#E6FFFFFF</color>
    <color name="color_0x7f060b7a">#FF999999</color>
    <color name="color_0x7f060b7b">#00000000</color>
    <color name="color_0x7f060b7c">#4CAAAAAA</color>
    <color name="color_0x7f060b80">#FFE5E5E5</color>
    <color name="color_0x7f060b82">#FF6DD58C</color>
    <color name="color_0x7f060b83">#FFC4EED0</color>
    <color name="color_0x7f0605f7">#8A121317</color>
    <color name="color_0x7f060adb">#FFF28B82</color>
</resources>
```

### Dimens (1505)
```xml
<?xml version="1.0" encoding="utf-8"?>
<resources>
    <dimen name="dimen_0x7f070000">16.0dp</dimen>
    <dimen name="dimen_0x7f070001">72.0dp</dimen>
    <dimen name="dimen_0x7f070002">56.0dp</dimen>
    <dimen name="dimen_0x7f070003">0.0dp</dimen>
    <dimen name="dimen_0x7f070004">0.0dp</dimen>
    <dimen name="dimen_0x7f070005">4.0dp</dimen>
    <dimen name="dimen_0x7f07000c">-3.0dp</dimen>
    <dimen name="dimen_0x7f070010">48.0dp</dimen>
    <dimen name="dimen_0x7f070011">48.0dp</dimen>
    <dimen name="dimen_0x7f070013">6.0dp</dimen>
    <dimen name="dimen_0x7f070014">8.0dp</dimen>
    <dimen name="dimen_0x7f070016">720.0dp</dimen>
    <dimen name="dimen_0x7f070017">320.0dp</dimen>
    <dimen name="dimen_0x7f070018">2.0dp</dimen>
    <dimen name="dimen_0x7f070019">4.0dp</dimen>
    <dimen name="dimen_0x7f07001a">4.0dp</dimen>
    <dimen name="dimen_0x7f07001b">2.0dp</dimen>
    <dimen name="dimen_0x7f07001e">320.0dp</dimen>
    <dimen name="dimen_0x7f07001f">320.0dp</dimen>
    <dimen name="dimen_0x7f070020">8.0dp</dimen>
    <dimen name="dimen_0x7f070021">8.0dp</dimen>
    <dimen name="dimen_0x7f070024">24.0dp</dimen>
    <dimen name="dimen_0x7f070025">18.0dp</dimen>
    <dimen name="dimen_0x7f070026">8.0dp</dimen>
    <dimen name="dimen_0x7f070029">32.0dp</dimen>
    <dimen name="dimen_0x7f07002a">8.0dp</dimen>
    <dimen name="dimen_0x7f07002b">8.0dp</dimen>
    <dimen name="dimen_0x7f07002c">7.0dp</dimen>
    <dimen name="dimen_0x7f07002d">4.0dp</dimen>
    <dimen name="dimen_0x7f07002e">10.0dp</dimen>
    <dimen name="dimen_0x7f07002f">16.0dp</dimen>
    <dimen name="dimen_0x7f070030">80.0dp</dimen>
    <dimen name="dimen_0x7f070031">64.0dp</dimen>
    <dimen name="dimen_0x7f070032">48.0dp</dimen>
    <dimen name="dimen_0x7f070034">296.0dp</dimen>
    <dimen name="dimen_0x7f070035">4.0dp</dimen>
    <dimen name="dimen_0x7f07003a">20.0dp</dimen>
    <dimen name="dimen_0x7f07003b">48.0dp</dimen>
    <dimen name="dimen_0x7f07003c">36.0dp</dimen>
    <dimen name="dimen_0x7f07003d">16.0dp</dimen>
    <dimen name="dimen_0x7f07003e">0.0px</dimen>
    <dimen name="dimen_0x7f07004a">14.0sp</dimen>
    <dimen name="dimen_0x7f070051">2.0dp</dimen>
    <dimen name="dimen_0x7f070052">2.0dp</dimen>
    <dimen name="dimen_0x7f070053">136.0dp</dimen>
    <dimen name="dimen_0x7f070054">10.0dp</dimen>
    <dimen name="dimen_0x7f070055">20.0dp</dimen>
    <dimen name="dimen_0x7f070056">2.0dp</dimen>
    <dimen name="dimen_0x7f070057">32.0dp</dimen>
    <dimen name="dimen_0x7f070058">32.0dp</dimen>
    <dimen name="dimen_0x7f070059">28.0dp</dimen>
    <dimen name="dimen_0x7f07005a">4.0dp</dimen>
    <dimen name="dimen_0x7f07005b">2.0dp</dimen>
    <dimen name="dimen_0x7f07005c">8.0dp</dimen>
    <dimen name="dimen_0x7f07005d">4.0dp</dimen>
    <dimen name="dimen_0x7f07005e">4.0dp</dimen>
    <dimen name="dimen_0x7f07005f">8.0dp</dimen>
    <dimen name="dimen_0x7f070060">12.0dp</dimen>
    <dimen name="dimen_0x7f070061">12.0dp</dimen>
    <dimen name="dimen_0x7f070062">8.0dp</dimen>
    <dimen name="dimen_0x7f070063">14.0sp</dimen>
    <dimen name="dimen_0x7f070064">36.0dp</dimen>
    <dimen name="dimen_0x7f070065">6.0dp</dimen>
    <dimen name="dimen_0x7f070066">12.0dp</dimen>
    <dimen name="dimen_0x7f070067">36.0dp</dimen>
    <dimen name="dimen_0x7f070068">4.0dp</dimen>
    <dimen name="dimen_0x7f070069">16.0dp</dimen>
    <dimen name="dimen_0x7f07006a">10.0dp</dimen>
    <dimen name="dimen_0x7f07006b">14.0dp</dimen>
    <dimen name="dimen_0x7f07006c">20.0dp</dimen>
    <dimen name="dimen_0x7f07006d">10.5dp</dimen>
    <dimen name="dimen_0x7f07006e">15.0dp</dimen>
    <dimen name="dimen_0x7f07006f">21.0dp</dimen>
    <dimen name="dimen_0x7f070070">80.0sp</dimen>
    <dimen name="dimen_0x7f070071">100.0dp</dimen>
    <dimen name="dimen_0x7f070073">12.0dp</dimen>
    <dimen name="dimen_0x7f070074">32.0dp</dimen>
    <dimen name="dimen_0x7f070075">3.0dp</dimen>
    <dimen name="dimen_0x7f070076">28.0dp</dimen>
    <dimen name="dimen_0x7f070077">32.0dp</dimen>
    <dimen name="dimen_0x7f070078">300.0dp</dimen>
    <dimen name="dimen_0x7f070079">8.0dp</dimen>
    <dimen name="dimen_0x7f07007a">18.0dp</dimen>
    <dimen name="dimen_0x7f07007b">1.0dp</dimen>
    <dimen name="dimen_0x7f07007c">208.0dp</dimen>
    <dimen name="dimen_0x7f07007e">4.0dp</dimen>
    <dimen name="dimen_0x7f070080">4.0dp</dimen>
    <dimen name="dimen_0x7f070081">2.0dp</dimen>
    <dimen name="dimen_0x7f070082">2.0dp</dimen>
    <dimen name="dimen_0x7f070083">11.0dp</dimen>
    <dimen name="dimen_0x7f070084">18.0dp</dimen>
    <dimen name="dimen_0x7f070085">10.0dp</dimen>
    <dimen name="dimen_0x7f070088">16.0dp</dimen>
    <dimen name="dimen_0x7f070089">82.0dp</dimen>
    <dimen name="dimen_0x7f07008c">300.0dp</dimen>
    <dimen name="dimen_0x7f07008d">10.0dp</dimen>
    <dimen name="dimen_0x7f07008e">1.0dp</dimen>
    <dimen name="dimen_0x7f07008f">2.0dp</dimen>
    <dimen name="dimen_0x7f070090">15.0dp</dimen>
    <dimen name="dimen_0x7f070091">52.0dp</dimen>
    <dimen name="dimen_0x7f070092">16.0dp</dimen>
    <dimen name="dimen_0x7f070093">14.0dp</dimen>
    <dimen name="dimen_0x7f070094">38.0dp</dimen>
    <dimen name="dimen_0x7f070096">8.0dp</dimen>
    <dimen name="dimen_0x7f070097">4.0dp</dimen>
    <dimen name="dimen_0x7f070098">21.0dp</dimen>
    <dimen name="dimen_0x7f070099">36.0dp</dimen>
    <dimen name="dimen_0x7f07009a">10.0dp</dimen>
    <dimen name="dimen_0x7f07009b">2.0dp</dimen>
    <dimen name="dimen_0x7f07009c">1.6dp</dimen>
    <dimen name="dimen_0x7f07009d">15.0dp</dimen>
    <dimen name="dimen_0x7f07009e">38.0dp</dimen>
    <dimen name="dimen_0x7f07009f">16.0dp</dimen>
    <dimen name="dimen_0x7f0700a0">48.0dp</dimen>
    <dimen name="dimen_0x7f0700a1">4.0dp</dimen>
    <dimen name="dimen_0x7f0700a2">8.0dp</dimen>
    <dimen name="dimen_0x7f0700a3">36.0dp</dimen>
    <dimen name="dimen_0x7f0700a4">36.0dp</dimen>
    <dimen name="dimen_0x7f0700a5">4.0dp</dimen>
    <dimen name="dimen_0x7f0700a6">24.0dp</dimen>
    <dimen name="dimen_0x7f0700a7">22.0dp</dimen>
    <dimen name="dimen_0x7f0700a8">4.0dp</dimen>
    <dimen name="dimen_0x7f0700a9">8.0dp</dimen>
    <dimen name="dimen_0x7f0700aa">44.0dp</dimen>
    <dimen name="dimen_0x7f0700ac">2.0dp</dimen>
    <dimen name="dimen_0x7f0700ad">2.0dp</dimen>
    <dimen name="dimen_0x7f0700ae">5.0dp</dimen>
    <dimen name="dimen_0x7f0700af">4.0dp</dimen>
    <dimen name="dimen_0x7f0700b0">10.0dp</dimen>
    <dimen name="dimen_0x7f0700b1">18.0dp</dimen>
    <dimen name="dimen_0x7f0700b2">8.0dp</dimen>
    <dimen name="dimen_0x7f0700b3">24.0dp</dimen>
    <dimen name="dimen_0x7f0700b4">42.0dp</dimen>
    <dimen name="dimen_0x7f0700b5">14.0dp</dimen>
    <dimen name="dimen_0x7f0700b6">4.0dp</dimen>
    <dimen name="dimen_0x7f0700b7">4.0dp</dimen>
    <dimen name="dimen_0x7f0700b8">16.0dp</dimen>
    <dimen name="dimen_0x7f0700b9">4.0dp</dimen>
    <dimen name="dimen_0x7f0700ba">8.0dp</dimen>
    <dimen name="dimen_0x7f0700bb">12.0dp</dimen>
    <dimen name="dimen_0x7f0700bc">56.0dp</dimen>
    <dimen name="dimen_0x7f0700bd">10.0dp</dimen>
    <dimen name="dimen_0x7f0700be">13.0dp</dimen>
    <dimen name="dimen_0x7f0700bf">3.0dp</dimen>
    <dimen name="dimen_0x7f0700c0">26.0dp</dimen>
    <dimen name="dimen_0x7f0700c1">22.0dp</dimen>
    <dimen name="dimen_0x7f0700c2">10.0dp</dimen>
    <dimen name="dimen_0x7f0700c3">16.0dp</dimen>
    <dimen name="dimen_0x7f0700c4">13.0dp</dimen>
    <dimen name="dimen_0x7f0700c5">10.0dp</dimen>
    <dimen name="dimen_0x7f0700c6">20.0dp</dimen>
    <dimen name="dimen_0x7f0700c7">16.0dp</dimen>
    <dimen name="dimen_0x7f0700c8">1.0dp</dimen>
    <dimen name="dimen_0x7f0700c9">20.0dp</dimen>
    <dimen name="dimen_0x7f0700ca">10.0dp</dimen>
    <dimen name="dimen_0x7f0700cb">2.0dp</dimen>
    <dimen name="dimen_0x7f0700cc">1.0dp</dimen>
    <dimen name="dimen_0x7f0700cd">22.0dp</dimen>
    <dimen name="dimen_0x7f0700ce">24.0dp</dimen>
    <dimen name="dimen_0x7f0700cf">24.0dp</dimen>
    <dimen name="dimen_0x7f0700d0">14.0dp</dimen>
    <dimen name="dimen_0x7f0700d1">21.0dp</dimen>
    <dimen name="dimen_0x7f0700d2">16.0dp</dimen>
    <dimen name="dimen_0x7f0700d3">14.0dp</dimen>
    <dimen name="dimen_0x7f0700d4">14.0dp</dimen>
    <dimen name="dimen_0x7f0700d6">100.0dp</dimen>
    <dimen name="dimen_0x7f0700de">10.0dp</dimen>
    <dimen name="dimen_0x7f0700df">10.0dp</dimen>
    <dimen name="dimen_0x7f0700e0">24.0dp</dimen>
    <dimen name="dimen_0x7f0700e2">96.0dp</dimen>
    <dimen name="dimen_0x7f0700e3">6.0dp</dimen>
    <dimen name="dimen_0x7f0700e4">4.0dp</dimen>
    <dimen name="dimen_0x7f0700e5">82.0dp</dimen>
    <dimen name="dimen_0x7f0700e6">72.0dp</dimen>
    <dimen name="dimen_0x7f0700e7">34.0dp</dimen>
    <dimen name="dimen_0x7f0700e8">18.0dp</dimen>
    <dimen name="dimen_0x7f0700e9">100.0dp</dimen>
    <dimen name="dimen_0x7f0700ea">12.0dp</dimen>
    <dimen name="dimen_0x7f0700eb">12.0dp</dimen>
    <dimen name="dimen_0x7f0700ec">6.0dp</dimen>
    <dimen name="dimen_0x7f0700ed">38.0dp</dimen>
    <dimen name="dimen_0x7f0700ee">5.0dp</dimen>
    <dimen name="dimen_0x7f0700ef">16.0dp</dimen>
    <dimen name="dimen_0x7f0700f0">48.0dp</dimen>
    <dimen name="dimen_0x7f0700f1">84.0dp</dimen>
    <dimen name="dimen_0x7f0700f2">19.0dp</dimen>
    <dimen name="dimen_0x7f0700f4">45.0dp</dimen>
    <dimen name="dimen_0x7f0700f7">4.0dp</dimen>
    <dimen name="dimen_0x7f0700fb">8.0dp</dimen>
    <dimen name="dimen_0x7f0700fc">56.0dp</dimen>
    <dimen name="dimen_0x7f0700fd">24.0dp</dimen>
    <dimen name="dimen_0x7f070101">8.0dp</dimen>
    <dimen name="dimen_0x7f070104">8.0dp</dimen>
    <dimen name="dimen_0x7f070105">16.0dp</dimen>
    <dimen name="dimen_0x7f070106">64.0dp</dimen>
    <dimen name="dimen_0x7f070107">0.5dp</dimen>
    <dimen name="dimen_0x7f070108">6.0dp</dimen>
    <dimen name="dimen_0x7f070109">24.0dp</dimen>
    <dimen name="dimen_0x7f07010a">40.0dp</dimen>
    <dimen name="dimen_0x7f07010b">56.0dp</dimen>
    <dimen name="dimen_0x7f07010c">6.0dp</dimen>
    <dimen name="dimen_0x7f07010d">6.0dp</dimen>
    <dimen name="dimen_0x7f07010e">16.0dp</dimen>
    <dimen name="dimen_0x7f07010f">32.0dp</dimen>
    <dimen name="dimen_0x7f070110">24.0dp</dimen>
    <dimen name="dimen_0x7f070111">16.0dp</dimen>
    <dimen name="dimen_0x7f070112">32.0dp</dimen>
    <dimen name="dimen_0x7f070114">280.0dp</dimen>
    <dimen name="dimen_0x7f070117">128.0dp</dimen>
    <dimen name="dimen_0x7f070119">0.0dp</dimen>
    <dimen name="dimen_0x7f07011a">6.0dp</dimen>
    <dimen name="dimen_0x7f07011b">0.0dp</dimen>
    <dimen name="dimen_0x7f07011c">-1.0px</dimen>
    <dimen name="dimen_0x7f07011d">-1.0px</dimen>
    <dimen name="dimen_0x7f07011e">12.0dp</dimen>
    <dimen name="dimen_0x7f07011f">14.0dp</dimen>
    <dimen name="dimen_0x7f070120">16.0dp</dimen>
    <dimen name="dimen_0x7f070121">14.0sp</dimen>
    <dimen name="dimen_0x7f070122">264.0dp</dimen>
    <dimen name="dimen_0x7f070124">14.0sp</dimen>
    <dimen name="dimen_0x7f070126">5.0dp</dimen>
    <dimen name="dimen_0x7f070127">12.0sp</dimen>
    <dimen name="dimen_0x7f070128">18.0sp</dimen>
    <dimen name="dimen_0x7f070129">0.0dp</dimen>
    <dimen name="dimen_0x7f07012a">24.0dp</dimen>
    <dimen name="dimen_0x7f07012b">24.0dp</dimen>
    <dimen name="dimen_0x7f07012c">16.0dp</dimen>
    <dimen name="dimen_0x7f070130">100.0dp</dimen>
    <dimen name="dimen_0x7f070131">0.5pt</dimen>
    <dimen name="dimen_0x7f070132">2.0dp</dimen>
    <dimen name="dimen_0x7f070133">26.0dp</dimen>
    <dimen name="dimen_0x7f070134">20.0dp</dimen>
    <dimen name="dimen_0x7f070135">18.0dp</dimen>
    <dimen name="dimen_0x7f070136">26.0dp</dimen>
    <dimen name="dimen_0x7f070137">20.0dp</dimen>
    <dimen name="dimen_0x7f070138">18.0dp</dimen>
    <dimen name="dimen_0x7f070139">8.0dp</dimen>
    <dimen name="dimen_0x7f07013a">4.0dp</dimen>
    <dimen name="dimen_0x7f07013b">28.0dp</dimen>
    <dimen name="dimen_0x7f07013c">34.0dp</dimen>
    <dimen name="dimen_0x7f07013d">54.0dp</dimen>
    <dimen name="dimen_0x7f07013e">54.0dp</dimen>
    <dimen name="dimen_0x7f07013f">24.0dp</dimen>
    <dimen name="dimen_0x7f070140">56.0dp</dimen>
    <dimen name="dimen_0x7f070141">36.0dp</dimen>
    <dimen name="dimen_0x7f070142">57.0dp</dimen>
    <dimen name="dimen_0x7f070143">36.0dp</dimen>
    <dimen name="dimen_0x7f070144">60.0dp</dimen>
    <dimen name="dimen_0x7f070145">32.0dp</dimen>
    <dimen name="dimen_0x7f070146">120.0dp</dimen>
    <dimen name="dimen_0x7f070147">380.0dp</dimen>
    <dimen name="dimen_0x7f070148">24.0dp</dimen>
    <dimen name="dimen_0x7f070149">54.0dp</dimen>
    <dimen name="dimen_0x7f07014a">30.0dp</dimen>
    <dimen name="dimen_0x7f07014b">20.0dp</dimen>
    <dimen name="dimen_0x7f07014c">36.0dp</dimen>
    <dimen name="dimen_0x7f07014d">34.0dp</dimen>
    <dimen name="dimen_0x7f07014e">18.0dp</dimen>
    <dimen name="dimen_0x7f07014f">2.0dp</dimen>
    <dimen name="dimen_0x7f070150">28.0dp</dimen>
    <dimen name="dimen_0x7f070151">20.0dp</dimen>
    <dimen name="dimen_0x7f070152">2.0dp</dimen>
    <dimen name="dimen_0x7f070153">48.0dp</dimen>
    <dimen name="dimen_0x7f070154">36.0dp</dimen>
    <dimen name="dimen_0x7f070155">3.0dp</dimen>
    <dimen name="dimen_0x7f070156">12.0dp</dimen>
    <dimen name="dimen_0x7f070157">40.0dp</dimen>
    <dimen name="dimen_0x7f070158">48.0dp</dimen>
    <dimen name="dimen_0x7f070159">5.0dp</dimen>
    <dimen name="dimen_0x7f07015a">106.0dp</dimen>
    <dimen name="dimen_0x7f07015b">45.0dp</dimen>
    <dimen name="dimen_0x7f07015c">48.0dp</dimen>
    <dimen name="dimen_0x7f07015d">45.0dp</dimen>
    <dimen name="dimen_0x7f07015e">40.0dp</dimen>
    <dimen name="dimen_0x7f07015f">8.0dp</dimen>
    <dimen name="dimen_0x7f070160">16.0dp</dimen>
    <dimen name="dimen_0x7f070161">48.0dp</dimen>
    <dimen name="dimen_0x7f070162">4.0dp</dimen>
    <dimen name="dimen_0x7f070163">4.0dp</dimen>
    <dimen name="dimen_0x7f070164">8.0dp</dimen>
    <dimen name="dimen_0x7f070165">8.0dp</dimen>
    <dimen name="dimen_0x7f070166">4.0dp</dimen>
    <dimen name="dimen_0x7f07016a">56.0dp</dimen>
    <dimen name="dimen_0x7f07016b">16.0dp</dimen>
    <dimen name="dimen_0x7f07016c">60.0dp</dimen>
    <dimen name="dimen_0x7f07016d">24.0dp</dimen>
    <dimen name="dimen_0x7f07016e">82.0dp</dimen>
    <dimen name="dimen_0x7f07016f">82.0dp</dimen>
    <dimen name="dimen_0x7f070170">100.0dp</dimen>
    <dimen name="dimen_0x7f070171">20.0dp</dimen>
    <dimen name="dimen_0x7f070172">2.0dp</dimen>
    <dimen name="dimen_0x7f070173">48.0dp</dimen>
    <dimen name="dimen_0x7f070174">4.0dp</dimen>
    <dimen name="dimen_0x7f070175">10.0dp</dimen>
    <dimen name="dimen_0x7f070176">5.0dp</dimen>
    <dimen name="dimen_0x7f070177">12.0dp</dimen>
    <dimen name="dimen_0x7f070178">5.0dp</dimen>
    <dimen name="dimen_0x7f070179">45.0dp</dimen>
    <dimen name="dimen_0x7f07017a">32.0dp</dimen>
    <dimen name="dimen_0x7f07017b">8.0dp</dimen>
    <dimen name="dimen_0x7f07017c">5.0dp</dimen>
    <dimen name="dimen_0x7f07017d">30.0dp</dimen>
    <dimen name="dimen_0x7f07017e">45.0dp</dimen>
    <dimen name="dimen_0x7f07017f">5.0dp</dimen>
    <dimen name="dimen_0x7f070180">30.0dp</dimen>
    <dimen name="dimen_0x7f070181">10.0dp</dimen>
    <dimen name="dimen_0x7f070182">3.0dp</dimen>
    <dimen name="dimen_0x7f070183">5.0dp</dimen>
    <dimen name="dimen_0x7f070184">75.0dp</dimen>
    <dimen name="dimen_0x7f070185">15.0dp</dimen>
    <dimen name="dimen_0x7f070186">19.0dp</dimen>
    <dimen name="dimen_0x7f070187">120.0dp</dimen>
    <dimen name="dimen_0x7f070188">155.0dp</dimen>
    <dimen name="dimen_0x7f070189">5.0dp</dimen>
    <dimen name="dimen_0x7f07018a">8.0dp</dimen>
    <dimen name="dimen_0x7f07018b">0.0dp</dimen>
    <dimen name="dimen_0x7f07018c">50.0dp</dimen>
    <dimen name="dimen_0x7f07018d">15.0dp</dimen>
    <dimen name="dimen_0x7f07018e">36.0dp</dimen>
    <dimen name="dimen_0x7f07018f">5.0dp</dimen>
    <dimen name="dimen_0x7f070190">14.0dp</dimen>
    <dimen name="dimen_0x7f070191">50.0dp</dimen>
    <dimen name="dimen_0x7f070192">35.0dp</dimen>
    <dimen name="dimen_0x7f070193">14.0dp</dimen>
    <dimen name="dimen_0x7f070194">12.0dp</dimen>
    <dimen name="dimen_0x7f070195">48.0dp</dimen>
    <dimen name="dimen_0x7f070196">24.0dp</dimen>
    <dimen name="dimen_0x7f070197">18.0dp</dimen>
    <dimen name="dimen_0x7f070198">20.0dp</dimen>
    <dimen name="dimen_0x7f070199">56.0dp</dimen>
    <dimen name="dimen_0x7f07019a">24.0dp</dimen>
    <dimen name="dimen_0x7f07019b">8.0dp</dimen>
    <dimen name="dimen_0x7f07019c">11.0dp</dimen>
    <dimen name="dimen_0x7f07019d">22.0dp</dimen>
    <dimen name="dimen_0x7f07019e">12.0dp</dimen>
    <dimen name="dimen_0x7f07019f">24.0dp</dimen>
    <dimen name="dimen_0x7f0701a0">96.0dp</dimen>
    <dimen name="dimen_0x7f0701a1">260.0dp</dimen>
    <dimen name="dimen_0x7f0701a2">202.0dp</dimen>
    <dimen name="dimen_0x7f0701a3">206.0dp</dimen>
    <dimen name="dimen_0x7f0701a4">241.0dp</dimen>
    <dimen name="dimen_0x7f0701a5">245.0dp</dimen>
    <dimen name="dimen_0x7f0701a6">6.0dp</dimen>
    <dimen name="dimen_0x7f0701a7">42.0dp</dimen>
    <dimen name="dimen_0x7f0701a8">28.0dp</dimen>
    <dimen name="dimen_0x7f0701a9">48.0dp</dimen>
    <dimen name="dimen_0x7f0701aa">2.0dp</dimen>
    <dimen name="dimen_0x7f0701ab">10.0dp</dimen>
    <dimen name="dimen_0x7f0701ac">20.0dp</dimen>
    <dimen name="dimen_0x7f0701ad">8.0dp</dimen>
    <dimen name="dimen_0x7f0701ae">8.0dp</dimen>
    <dimen name="dimen_0x7f0701af">58.0dp</dimen>
    <dimen name="dimen_0x7f0701b0">32.0dp</dimen>
    <dimen name="dimen_0x7f0701b1">44.0dp</dimen>
    <dimen name="dimen_0x7f0701b2">18.0dp</dimen>
    <dimen name="dimen_0x7f0701b3">3.0dp</dimen>
    <dimen name="dimen_0x7f0701b4">7.0dp</dimen>
    <dimen name="dimen_0x7f0701b5">8.0dp</dimen>
    <dimen name="dimen_0x7f0701b6">12.0dp</dimen>
    <dimen name="dimen_0x7f0701b7">16.0dp</dimen>
    <dimen name="dimen_0x7f0701b8">118.0dp</dimen>
    <dimen name="dimen_0x7f0701b9">400.0dp</dimen>
    <dimen name="dimen_0x7f0701ba">480.0dp</dimen>
    <dimen name="dimen_0x7f0701bb">55.0dp</dimen>
    <dimen name="dimen_0x7f0701cc">436.0dp</dimen>
    <dimen name="dimen_0x7f0701cd">120.0dp</dimen>
    <dimen name="dimen_0x7f0701ce">336.0dp</dimen>
    <dimen name="dimen_0x7f0701cf">540.0dp</dimen>
    <dimen name="dimen_0x7f0701d0">600.0dp</dimen>
    <dimen name="dimen_0x7f0701d1">360.0dp</dimen>
    <dimen name="dimen_0x7f0701d2">489.0dp</dimen>
    <dimen name="dimen_0x7f0701d3">96.0dp</dimen>
    <dimen name="dimen_0x7f0701d4">40.0dp</dimen>
    <dimen name="dimen_0x7f0701d6">14.0dp</dimen>
    <dimen name="dimen_0x7f0701d7">20.0dp</dimen>
    <dimen name="dimen_0x7f0701d8">20.0dp</dimen>
    <dimen name="dimen_0x7f0701d9">998.0dp</dimen>
    <dimen name="dimen_0x7f0701da">1000.0dp</dimen>
    <dimen name="dimen_0x7f0701db">2.0dp</dimen>
    <dimen name="dimen_0x7f0701dd">64.0dp</dimen>
    <dimen name="dimen_0x7f0701de">152.0dp</dimen>
    <dimen name="dimen_0x7f0701df">112.0dp</dimen>
    <dimen name="dimen_0x7f0701eb">56.0dp</dimen>
    <dimen name="dimen_0x7f0701ec">36.0dp</dimen>
    <dimen name="dimen_0x7f0701ee">56.0dp</dimen>
    <dimen name="dimen_0x7f0701f0">36.0dp</dimen>
    <dimen name="dimen_0x7f0701f1">96.0dp</dimen>
    <dimen name="dimen_0x7f0701f2">48.0dp</dimen>
    <dimen name="dimen_0x7f070209">1.0dp</dimen>
    <dimen name="dimen_0x7f07020c">8.0dp</dimen>
    <dimen name="dimen_0x7f07020d">3.0dp</dimen>
    <dimen name="dimen_0x7f07020e">6.0dp</dimen>
    <dimen name="dimen_0x7f07020f">8.0dp</dimen>
    <dimen name="dimen_0x7f070211">8.0dp</dimen>
    <dimen name="dimen_0x7f070212">6.0dp</dimen>
    <dimen name="dimen_0x7f070216">12.0dp</dimen>
    <dimen name="dimen_0x7f070225">0.0dp</dimen>
    <dimen name="dimen_0x7f070226">6.0dp</dimen>
    <dimen name="dimen_0x7f070227">48.0dp</dimen>
    <dimen name="dimen_0x7f070229">4.0dp</dimen>
    <dimen name="dimen_0x7f07022b">16.0sp</dimen>
    <dimen name="dimen_0x7f07022c">6.0dp</dimen>
    <dimen name="dimen_0x7f070230">6.0dp</dimen>
    <dimen name="dimen_0x7f070231">8.0dp</dimen>
    <dimen name="dimen_0x7f07026f">48.0dp</dimen>
    <dimen name="dimen_0x7f070270">28.0dp</dimen>
    <dimen name="dimen_0x7f070271">32.0dp</dimen>
    <dimen name="dimen_0x7f070272">4.0dp</dimen>
    <dimen name="dimen_0x7f070273">16.0dp</dimen>
    <dimen name="dimen_0x7f070274">20.0dp</dimen>
    <dimen name="dimen_0x7f070275">12.0dp</dimen>
    <dimen name="dimen_0x7f070277">8.0dp</dimen>
    <dimen name="dimen_0x7f070278">48.0dp</dimen>
    <dimen name="dimen_0x7f070279">6.0dp</dimen>
    <dimen name="dimen_0x7f07032d">5.0dp</dimen>
    <dimen name="dimen_0x7f07032e">1.0dp</dimen>
    <dimen name="dimen_0x7f07032f">8.0dp</dimen>
    <dimen name="dimen_0x7f070330">10.0dp</dimen>
    <dimen name="dimen_0x7f070331">6.0dp</dimen>
    <dimen name="dimen_0x7f070332">30.0dp</dimen>
    <dimen name="dimen_0x7f070333">43.0dp</dimen>
    <dimen name="dimen_0x7f070334">2.0dp</dimen>
    <dimen name="dimen_0x7f070335">22.0dp</dimen>
    <dimen name="dimen_0x7f07033d">20.0dp</dimen>
    <dimen name="dimen_0x7f07033e">11.0dp</dimen>
    <dimen name="dimen_0x7f07033f">8.0dp</dimen>
    <dimen name="dimen_0x7f070340">13.0dp</dimen>
    <dimen name="dimen_0x7f070342">2.0dp</dimen>
    <dimen name="dimen_0x7f070343">6.0dp</dimen>
    <dimen name="dimen_0x7f070344">20.0dp</dimen>
    <dimen name="dimen_0x7f070345">28.0dp</dimen>
    <dimen name="dimen_0x7f070346">10.0dp</dimen>
    <dimen name="dimen_0x7f070347">4.0dp</dimen>
    <dimen name="dimen_0x7f070348">25.0dp</dimen>
    <dimen name="dimen_0x7f070349">2000.0dp</dimen>
    <dimen name="dimen_0x7f07034a">2.0dp</dimen>
    <dimen name="dimen_0x7f07034c">14.0dp</dimen>
    <dimen name="dimen_0x7f07034d">46.0dp</dimen>
    <dimen name="dimen_0x7f07034e">10.0dp</dimen>
    <dimen name="dimen_0x7f07034f">50.0dp</dimen>
    <dimen name="dimen_0x7f070350">14.0dp</dimen>
    <dimen name="dimen_0x7f070351">117.0dp</dimen>
    <dimen name="dimen_0x7f070352">18.0dp</dimen>
    <dimen name="dimen_0x7f070353">32.0dp</dimen>
    <dimen name="dimen_0x7f070354">73.0dp</dimen>
    <dimen name="dimen_0x7f070355">20.0dp</dimen>
    <dimen name="dimen_0x7f070356">15.0dp</dimen>
    <dimen name="dimen_0x7f070357">9.0dp</dimen>
    <dimen name="dimen_0x7f070358">15.0dp</dimen>
    <dimen name="dimen_0x7f070359">1.0dp</dimen>
    <dimen name="dimen_0x7f07035a">22.0dp</dimen>
    <dimen name="dimen_0x7f07035b">11.0dp</dimen>
    <dimen name="dimen_0x7f07035c">16.0dp</dimen>
    <dimen name="dimen_0x7f07035d">8.0dp</dimen>
    <dimen name="dimen_0x7f07035e">12.0dp</dimen>
    <dimen name="dimen_0x7f07035f">20.0dp</dimen>
    <dimen name="dimen_0x7f070360">800.0dp</dimen>
    <dimen name="dimen_0x7f070361">120.0dp</dimen>
    <dimen name="dimen_0x7f070362">320.0dp</dimen>
    <dimen name="dimen_0x7f070363">8.0dp</dimen>
    <dimen name="dimen_0x7f070364">8.0dp</dimen>
    <dimen name="dimen_0x7f070365">4.0dp</dimen>
    <dimen name="dimen_0x7f070366">10.0dp</dimen>
    <dimen name="dimen_0x7f070367">7.0dp</dimen>
    <dimen name="dimen_0x7f070368">10.0sp</dimen>
    <dimen name="dimen_0x7f070369">14.0dp</dimen>
    <dimen name="dimen_0x7f07036a">12.0sp</dimen>
    <dimen name="dimen_0x7f07036b">3.0dp</dimen>
    <dimen name="dimen_0x7f07036c">20.0sp</dimen>
    <dimen name="dimen_0x7f07036d">32.0dp</dimen>
    <dimen name="dimen_0x7f07036e">4.0dp</dimen>
    <dimen name="dimen_0x7f07036f">216.0dp</dimen>
    <dimen name="dimen_0x7f070370">24.0dp</dimen>
    <dimen name="dimen_0x7f070371">24.0dp</dimen>
    <dimen name="dimen_0x7f070372">1.0dp</dimen>
    <dimen name="dimen_0x7f070373">4.0dp</dimen>
    <dimen name="dimen_0x7f070374">16.0sp</dimen>
    <dimen name="dimen_0x7f070375">12.0sp</dimen>
    <dimen name="dimen_0x7f070376">15.0dp</dimen>
    <dimen name="dimen_0x7f070377">8.0dp</dimen>
    <dimen name="dimen_0x7f070378">320.0dp</dimen>
    <dimen name="dimen_0x7f070379">16.0dp</dimen>
    <dimen name="dimen_0x7f07037a">4.0dp</dimen>
    <dimen name="dimen_0x7f07037b">1.0dp</dimen>
    <dimen name="dimen_0x7f07037c">8.0dp</dimen>
    <dimen name="dimen_0x7f07037d">14.0dp</dimen>
    <dimen name="dimen_0x7f07037e">6.0dp</dimen>
    <dimen name="dimen_0x7f07037f">8.0dp</dimen>
    <dimen name="dimen_0x7f070380">6.0dp</dimen>
    <dimen name="dimen_0x7f070381">10.0dp</dimen>
    <dimen name="dimen_0x7f070382">6.0dp</dimen>
    <dimen name="dimen_0x7f070383">16.0dp</dimen>
    <dimen name="dimen_0x7f070384">3.0dp</dimen>
    <dimen name="dimen_0x7f070385">28.0dp</dimen>
    <dimen name="dimen_0x7f070386">16.0dp</dimen>
    <dimen name="dimen_0x7f070387">24.0dp</dimen>
    <dimen name="dimen_0x7f070388">300.0dp</dimen>
    <dimen name="dimen_0x7f070389">56.0dp</dimen>
    <dimen name="dimen_0x7f07038a">200.0dp</dimen>
    <dimen name="dimen_0x7f07038b">8.0dp</dimen>
    <dimen name="dimen_0x7f07038c">16.0dp</dimen>
    <dimen name="dimen_0x7f07038d">12.0dp</dimen>
    <dimen name="dimen_0x7f07038e">282.0dp</dimen>
    <dimen name="dimen_0x7f07038f">700.0dp</dimen>
    <dimen name="dimen_0x7f070390">1.0dp</dimen>
    <dimen name="dimen_0x7f070391">40.0dp</dimen>
    <dimen name="dimen_0x7f070392">28.0dp</dimen>
    <dimen name="dimen_0x7f070393">52.0dp</dimen>
    <dimen name="dimen_0x7f070394">60.0dp</dimen>
    <dimen name="dimen_0x7f070395">9.0dp</dimen>
    <dimen name="dimen_0x7f070396">194.0dp</dimen>
    <dimen name="dimen_0x7f070397">384.0dp</dimen>
    <dimen name="dimen_0x7f070398">60.0dp</dimen>
    <dimen name="dimen_0x7f070399">25.0dp</dimen>
    <dimen name="dimen_0x7f07039a">180.0dp</dimen>
    <dimen name="dimen_0x7f07039b">100.0dp</dimen>
    <dimen name="dimen_0x7f07039c">44.0dp</dimen>
    <dimen name="dimen_0x7f07039d">1.0dp</dimen>
    <dimen name="dimen_0x7f07039e">136.0dp</dimen>
    <dimen name="dimen_0x7f07039f">48.0dp</dimen>
    <dimen name="dimen_0x7f0703a0">4.0dp</dimen>
    <dimen name="dimen_0x7f0703a1">12.0dp</dimen>
    <dimen name="dimen_0x7f0703a2">16.0dp</dimen>
    <dimen name="dimen_0x7f0703a3">12.0dp</dimen>
    <dimen name="dimen_0x7f0703a4">10.0dp</dimen>
    <dimen name="dimen_0x7f0703a5">1.0dp</dimen>
    <dimen name="dimen_0x7f0703a6">2.0dp</dimen>
    <dimen name="dimen_0x7f0703a7">15.0dp</dimen>
    <dimen name="dimen_0x7f0703a8">52.0dp</dimen>
    <dimen name="dimen_0x7f0703a9">20.0dp</dimen>
    <dimen name="dimen_0x7f0703aa">16.0dp</dimen>
    <dimen name="dimen_0x7f0703ab">10.0dp</dimen>
    <dimen name="dimen_0x7f0703ac">14.0dp</dimen>
    <dimen name="dimen_0x7f0703ad">38.0dp</dimen>
    <dimen name="dimen_0x7f0703ae">8.0dp</dimen>
    <dimen name="dimen_0x7f0703af">4.0dp</dimen>
    <dimen name="dimen_0x7f0703b0">36.0dp</dimen>
    <dimen name="dimen_0x7f0703b1">8.0dp</dimen>
    <dimen name="dimen_0x7f0703b2">-150.0dp</dimen>
    <dimen name="dimen_0x7f0703b7">36.0dp</dimen>
    <dimen name="dimen_0x7f0703b8">20.0dp</dimen>
    <dimen name="dimen_0x7f0703b9">16.0dp</dimen>
    <dimen name="dimen_0x7f0703ba">32.0dp</dimen>
    <dimen name="dimen_0x7f0703bb">8.0dp</dimen>
    <dimen name="dimen_0x7f0703bc">6.0dp</dimen>
    <dimen name="dimen_0x7f0703bd">2.0dp</dimen>
    <dimen name="dimen_0x7f0703be">8.0dp</dimen>
    <dimen name="dimen_0x7f0703bf">18.0dp</dimen>
    <dimen name="dimen_0x7f0703c0">535.0dp</dimen>
    <dimen name="dimen_0x7f0703c1">40.0dp</dimen>
    <dimen name="dimen_0x7f0703c2">38.0dp</dimen>
    <dimen name="dimen_0x7f0703c3">235.0dp</dimen>
    <dimen name="dimen_0x7f0703c4">239.0dp</dimen>
    <dimen name="dimen_0x7f0703c5">6.0dp</dimen>
    <dimen name="dimen_0x7f0703c6">32.0dp</dimen>
    <dimen name="dimen_0x7f0703c7">8.0dp</dimen>
    <dimen name="dimen_0x7f0703c8">18.0dp</dimen>
    <dimen name="dimen_0x7f0703c9">16.0dp</dimen>
    <dimen name="dimen_0x7f0703ca">14.0sp</dimen>
    <dimen name="dimen_0x7f0703cb">16.0dp</dimen>
    <dimen name="dimen_0x7f0703cc">4.0dp</dimen>
    <dimen name="dimen_0x7f0703cd">142.0dp</dimen>
    <dimen name="dimen_0x7f0703ce">104.0dp</dimen>
    <dimen name="dimen_0x7f0703cf">12.0dp</dimen>
    <dimen name="dimen_0x7f0703d0">24.0dp</dimen>
    <dimen name="dimen_0x7f0703d1">12.0dp</dimen>
    <dimen name="dimen_0x7f0703d2">4.0dp</dimen>
    <dimen name="dimen_0x7f0703d3">4.0dp</dimen>
    <dimen name="dimen_0x7f0703d4">16.0dp</dimen>
    <dimen name="dimen_0x7f0703d5">14.0dp</dimen>
    <dimen name="dimen_0x7f0703d6">10.0dp</dimen>
    <dimen name="dimen_0x7f0703d7">15.0dp</dimen>
    <dimen name="dimen_0x7f0703d8">14.0dp</dimen>
    <dimen name="dimen_0x7f0703d9">8.0dp</dimen>
    <dimen name="dimen_0x7f0703da">2.0dp</dimen>
    <dimen name="dimen_0x7f0703db">14.0dp</dimen>
    <dimen name="dimen_0x7f0703dc">0.0dp</dimen>
    <dimen name="dimen_0x7f0703dd">4.0dp</dimen>
    <dimen name="dimen_0x7f0703de">5.0dp</dimen>
    <dimen name="dimen_0x7f0703e0">7.0dp</dimen>
    <dimen name="dimen_0x7f0703e1">4.0dp</dimen>
    <dimen name="dimen_0x7f0703e4">-8.0dp</dimen>
    <dimen name="dimen_0x7f0703e6">8.0dp</dimen>
    <dimen name="dimen_0x7f0703e7">9.0dp</dimen>
    <dimen name="dimen_0x7f0703e8">11.0dp</dimen>
    <dimen name="dimen_0x7f0703f0">16.0sp</dimen>
    <dimen name="dimen_0x7f0703f1">12.0sp</dimen>
    <dimen name="dimen_0x7f0703f2">14.0sp</dimen>
    <dimen name="dimen_0x7f0703f3">12.0dp</dimen>
    <dimen name="dimen_0x7f0703f4">8.0dp</dimen>
    <dimen name="dimen_0x7f0703f5">12.0dp</dimen>
    <dimen name="dimen_0x7f0703f6">7.0dp</dimen>
    <dimen name="dimen_0x7f0703f7">14.0dp</dimen>
    <dimen name="dimen_0x7f0703f8">80.0dp</dimen>
    <dimen name="dimen_0x7f0703f9">54.0dp</dimen>
    <dimen name="dimen_0x7f0703fa">5.0dp</dimen>
    <dimen name="dimen_0x7f0703fb">4.0dp</dimen>
    <dimen name="dimen_0x7f0703fc">6.0dp</dimen>
    <dimen name="dimen_0x7f0703fd">48.0dp</dimen>
    <dimen name="dimen_0x7f0703fe">7.5dp</dimen>
    <dimen name="dimen_0x7f070400">2.0dp</dimen>
    <dimen name="dimen_0x7f070402">44.0dp</dimen>
    <dimen name="dimen_0x7f070403">50.0dp</dimen>
    <dimen name="dimen_0x7f070404">25.0dp</dimen>
    <dimen name="dimen_0x7f070405">22.0dp</dimen>
    <dimen name="dimen_0x7f070406">11.0dp</dimen>
    <dimen name="dimen_0x7f070407">11.0dp</dimen>
    <dimen name="dimen_0x7f070408">-11.0dp</dimen>
    <dimen name="dimen_0x7f070409">16.0dp</dimen>
    <dimen name="dimen_0x7f07040a">8.0dp</dimen>
    <dimen name="dimen_0x7f07040b">14.0dp</dimen>
    <dimen name="dimen_0x7f07040c">14.0dp</dimen>
    <dimen name="dimen_0x7f07040f">16.0dp</dimen>
    <dimen name="dimen_0x7f070410">24.0dp</dimen>
    <dimen name="dimen_0x7f070411">16.0dp</dimen>
    <dimen name="dimen_0x7f070412">16.0dp</dimen>
    <dimen name="dimen_0x7f070413">16.0dp</dimen>
    <dimen name="dimen_0x7f070414">96.0dp</dimen>
    <dimen name="dimen_0x7f070415">112.0dp</dimen>
    <dimen name="dimen_0x7f070416">112.0dp</dimen>
    <dimen name="dimen_0x7f07041c">48.0dp</dimen>
    <dimen name="dimen_0x7f07041d">24.0dp</dimen>
    <dimen name="dimen_0x7f070424">6.0dp</dimen>
    <dimen name="dimen_0x7f070428">12.0dp</dimen>
    <dimen name="dimen_0x7f07042b">2.0dp</dimen>
    <dimen name="dimen_0x7f07042c">32.0dp</dimen>
    <dimen name="dimen_0x7f07042d">4.0dp</dimen>
    <dimen name="dimen_0x7f07042e">64.0dp</dimen>
    <dimen name="dimen_0x7f07042f">40.0dp</dimen>
    <dimen name="dimen_0x7f070430">16.0dp</dimen>
    <dimen name="dimen_0x7f070431">12.0dp</dimen>
    <dimen name="dimen_0x7f070432">80.0dp</dimen>
    <dimen name="dimen_0x7f070433">20.0dp</dimen>
    <dimen name="dimen_0x7f070436">6.0dp</dimen>
    <dimen name="dimen_0x7f070437">4.0dp</dimen>
    <dimen name="dimen_0x7f070438">12.0dp</dimen>
    <dimen name="dimen_0x7f070439">16.0dp</dimen>
    <dimen name="dimen_0x7f07043b">4.0dp</dimen>
    <dimen name="dimen_0x7f07043c">64.0dp</dimen>
    <dimen name="dimen_0x7f07043d">8.0dp</dimen>
    <dimen name="dimen_0x7f07043f">0.0dp</dimen>
    <dimen name="dimen_0x7f070440">2.0dp</dimen>
    <dimen name="dimen_0x7f070442">4.0dp</dimen>
    <dimen name="dimen_0x7f070445">10.0dp</dimen>
    <dimen name="dimen_0x7f070446">20.0dp</dimen>
    <dimen name="dimen_0x7f070447">0.0dp</dimen>
    <dimen name="dimen_0x7f070448">20.0dp</dimen>
    <dimen name="dimen_0x7f070449">4.0dp</dimen>
    <dimen name="dimen_0x7f07044a">320.0dp</dimen>
    <dimen name="dimen_0x7f07044b">6.0dp</dimen>
    <dimen name="dimen_0x7f07044c">24.0dp</dimen>
    <dimen name="dimen_0x7f07044d">24.0dp</dimen>
    <dimen name="dimen_0x7f07044e">6.0dp</dimen>
    <dimen name="dimen_0x7f070450">12.0dp</dimen>
    <dimen name="dimen_0x7f070451">16.0dp</dimen>
    <dimen name="dimen_0x7f070452">12.0dp</dimen>
    <dimen name="dimen_0x7f070453">12.0dp</dimen>
    <dimen name="dimen_0x7f070454">0.0dp</dimen>
    <dimen name="dimen_0x7f070455">1.0dp</dimen>
    <dimen name="dimen_0x7f070457">6.0dp</dimen>
    <dimen name="dimen_0x7f070459">7.0dp</dimen>
    <dimen name="dimen_0x7f07045b">2.0dp</dimen>
    <dimen name="dimen_0x7f07045d">1.0dp</dimen>
    <dimen name="dimen_0x7f07045e">1.0dp</dimen>
    <dimen name="dimen_0x7f07045f">1.0dp</dimen>
    <dimen name="dimen_0x7f070465">18.0dp</dimen>
    <dimen name="dimen_0x7f070467">152.0dp</dimen>
    <dimen name="dimen_0x7f070468">120.0dp</dimen>
    <dimen name="dimen_0x7f070469">112.0dp</dimen>
    <dimen name="dimen_0x7f07046a">112.0dp</dimen>
    <dimen name="dimen_0x7f07046e">64.0dp</dimen>
    <dimen name="dimen_0x7f070470">32.0dp</dimen>
    <dimen name="dimen_0x7f070473">1.0dp</dimen>
    <dimen name="dimen_0x7f070474">18.0dp</dimen>
    <dimen name="dimen_0x7f070475">16.0dp</dimen>
    <dimen name="dimen_0x7f070476">6.0dp</dimen>
    <dimen name="dimen_0x7f070478">80.0dp</dimen>
    <dimen name="dimen_0x7f07047d">2.0dp</dimen>
    <dimen name="dimen_0x7f07047e">12.0dp</dimen>
    <dimen name="dimen_0x7f070484">8.0dp</dimen>
    <dimen name="dimen_0x7f070485">24.0dp</dimen>
    <dimen name="dimen_0x7f070486">24.0dp</dimen>
    <dimen name="dimen_0x7f070487">1.0dp</dimen>
    <dimen name="dimen_0x7f070488">24.0dp</dimen>
    <dimen name="dimen_0x7f07048c">8.0dp</dimen>
    <dimen name="dimen_0x7f07048d">20.0dp</dimen>
    <dimen name="dimen_0x7f07048e">16.0dp</dimen>
    <dimen name="dimen_0x7f07048f">1.0dp</dimen>
    <dimen name="dimen_0x7f070490">16.0dp</dimen>
    <dimen name="dimen_0x7f07049a">8.0dp</dimen>
    <dimen name="dimen_0x7f07049b">20.0dp</dimen>
    <dimen name="dimen_0x7f07049c">12.0dp</dimen>
    <dimen name="dimen_0x7f07049d">1.0dp</dimen>
    <dimen name="dimen_0x7f07049e">12.0dp</dimen>
    <dimen name="dimen_0x7f0704a0">1.0dp</dimen>
    <dimen name="dimen_0x7f0704a1">120.0dp</dimen>
    <dimen name="dimen_0x7f0704a2">128.0dp</dimen>
    <dimen name="dimen_0x7f0704a3">1.0dp</dimen>
    <dimen name="dimen_0x7f0704a5">24.0dp</dimen>
    <dimen name="dimen_0x7f0704a6">96.0dp</dimen>
    <dimen name="dimen_0x7f0704a7">16.0dp</dimen>
    <dimen name="dimen_0x7f0704a8">36.0dp</dimen>
    <dimen name="dimen_0x7f0704a9">28.0dp</dimen>
    <dimen name="dimen_0x7f0704aa">28.0dp</dimen>
    <dimen name="dimen_0x7f0704ab">80.0dp</dimen>
    <dimen name="dimen_0x7f0704ac">12.0dp</dimen>
    <dimen name="dimen_0x7f0704ad">28.0dp</dimen>
    <dimen name="dimen_0x7f0704ae">26.0dp</dimen>
    <dimen name="dimen_0x7f0704af">26.0dp</dimen>
    <dimen name="dimen_0x7f0704b7">56.0dp</dimen>
    <dimen name="dimen_0x7f0704b8">8.0dp</dimen>
    <dimen name="dimen_0x7f0704b9">24.0dp</dimen>
    <dimen name="dimen_0x7f0704ba">16.0dp</dimen>
    <dimen name="dimen_0x7f0704bb">16.0dp</dimen>
    <dimen name="dimen_0x7f0704bc">56.0dp</dimen>
    <dimen name="dimen_0x7f0704bd">24.0dp</dimen>
    <dimen name="dimen_0x7f0704be">96.0dp</dimen>
    <dimen name="dimen_0x7f0704bf">36.0dp</dimen>
    <dimen name="dimen_0x7f0704c0">80.0dp</dimen>
    <dimen name="dimen_0x7f0704c1">28.0dp</dimen>
    <dimen name="dimen_0x7f0704c9">40.0dp</dimen>
    <dimen name="dimen_0x7f0704ca">24.0dp</dimen>
    <dimen name="dimen_0x7f0704d0">24.0dp</dimen>
    <dimen name="dimen_0x7f0704e8">8.0dp</dimen>
    <dimen name="dimen_0x7f0704e9">8.0dp</dimen>
    <dimen name="dimen_0x7f0704ea">24.0dp</dimen>
    <dimen name="dimen_0x7f0704ed">1.0dp</dimen>
    <dimen name="dimen_0x7f070501">32.0dp</dimen>
    <dimen name="dimen_0x7f070502">1.0dp</dimen>
    <dimen name="dimen_0x7f070503">24.0dp</dimen>
    <dimen name="dimen_0x7f070505">10.0dp</dimen>
    <dimen name="dimen_0x7f07050f">16.0dp</dimen>
    <dimen name="dimen_0x7f07051c">10.0dp</dimen>
    <dimen name="dimen_0x7f07051d">16.0dp</dimen>
    <dimen name="dimen_0x7f07051e">48.0dp</dimen>
    <dimen name="dimen_0x7f07051f">48.0dp</dimen>
    <dimen name="dimen_0x7f070522">64.0dp</dimen>
    <dimen name="dimen_0x7f070523">4.0dp</dimen>
    <dimen name="dimen_0x7f070524">40.0dp</dimen>
    <dimen name="dimen_0x7f070525">24.0dp</dimen>
    <dimen name="dimen_0x7f070526">32.0dp</dimen>
    <dimen name="dimen_0x7f070527">56.0dp</dimen>
    <dimen name="dimen_0x7f070528">6.0dp</dimen>
    <dimen name="dimen_0x7f07052a">96.0dp</dimen>
    <dimen name="dimen_0x7f07052b">4.0dp</dimen>
    <dimen name="dimen_0x7f07052c">80.0dp</dimen>
    <dimen name="dimen_0x7f07052d">44.0dp</dimen>
    <dimen name="dimen_0x7f07052e">360.0dp</dimen>
    <dimen name="dimen_0x7f07052f">220.0dp</dimen>
    <dimen name="dimen_0x7f070533">64.0dp</dimen>
    <dimen name="dimen_0x7f070534">6.0dp</dimen>
    <dimen name="dimen_0x7f070535">40.0dp</dimen>
    <dimen name="dimen_0x7f070536">56.0dp</dimen>
    <dimen name="dimen_0x7f070537">16.0dp</dimen>
    <dimen name="dimen_0x7f070538">16.0dp</dimen>
    <dimen name="dimen_0x7f070539">8.0dp</dimen>
    <dimen name="dimen_0x7f07053a">24.0dp</dimen>
    <dimen name="dimen_0x7f07053b">56.0dp</dimen>
    <dimen name="dimen_0x7f07053c">32.0dp</dimen>
    <dimen name="dimen_0x7f07053d">56.0dp</dimen>
    <dimen name="dimen_0x7f07053e">4.0dp</dimen>
    <dimen name="dimen_0x7f07053f">16.0dp</dimen>
    <dimen name="dimen_0x7f070540">16.0dp</dimen>
    <dimen name="dimen_0x7f070541">360.0dp</dimen>
    <dimen name="dimen_0x7f070544">24.0dp</dimen>
    <dimen name="dimen_0x7f07054b">24.0dp</dimen>
    <dimen name="dimen_0x7f07054c">1.0dp</dimen>
    <dimen name="dimen_0x7f070550">2.0dp</dimen>
    <dimen name="dimen_0x7f070551">1.0dp</dimen>
    <dimen name="dimen_0x7f070554">3.0dp</dimen>
    <dimen name="dimen_0x7f07055c">40.0dp</dimen>
    <dimen name="dimen_0x7f07055d">4.0dp</dimen>
    <dimen name="dimen_0x7f07055e">4.0dp</dimen>
    <dimen name="dimen_0x7f070563">4.0dp</dimen>
    <dimen name="dimen_0x7f070564">4.0dp</dimen>
    <dimen name="dimen_0x7f070565">4.0dp</dimen>
    <dimen name="dimen_0x7f070572">24.0dp</dimen>
    <dimen name="dimen_0x7f070573">4.0dp</dimen>
    <dimen name="dimen_0x7f070579">24.0dp</dimen>
    <dimen name="dimen_0x7f07057a">4.0dp</dimen>
    <dimen name="dimen_0x7f07057c">56.0dp</dimen>
    <dimen name="dimen_0x7f07058b">72.0dp</dimen>
    <dimen name="dimen_0x7f070590">2.0dp</dimen>
    <dimen name="dimen_0x7f070594">4.0dp</dimen>
    <dimen name="dimen_0x7f070595">32.0dp</dimen>
    <dimen name="dimen_0x7f070598">256.0dp</dimen>
    <dimen name="dimen_0x7f07059b">44.0dp</dimen>
    <dimen name="dimen_0x7f07059c">6.0dp</dimen>
    <dimen name="dimen_0x7f07059d">4.0dp</dimen>
    <dimen name="dimen_0x7f0705a3">16.0dp</dimen>
    <dimen name="dimen_0x7f0705af">4.0dp</dimen>
    <dimen name="dimen_0x7f0705b0">12.0dp</dimen>
    <dimen name="dimen_0x7f0705b5">44.0dp</dimen>
    <dimen name="dimen_0x7f0705b6">16.0dp</dimen>
    <dimen name="dimen_0x7f0705b7">8.0dp</dimen>
    <dimen name="dimen_0x7f0705c3">16.0dp</dimen>
    <dimen name="dimen_0x7f0705c4">12.0dp</dimen>
    <dimen name="dimen_0x7f0705df">32.0dp</dimen>
    <dimen name="dimen_0x7f0705e0">52.0dp</dimen>
    <dimen name="dimen_0x7f0705e4">2.0dp</dimen>
    <dimen name="dimen_0x7f0705e8">1.0dp</dimen>
    <dimen name="dimen_0x7f0705ed">64.0dp</dimen>
    <dimen name="dimen_0x7f0705ee">16.0dp</dimen>
    <dimen name="dimen_0x7f0705ef">16.0dp</dimen>
    <dimen name="dimen_0x7f0705f1">8.0dp</dimen>
    <dimen name="dimen_0x7f0705f2">8.0dp</dimen>
    <dimen name="dimen_0x7f0705f3">64.0dp</dimen>
    <dimen name="dimen_0x7f0705f4">64.0dp</dimen>
    <dimen name="dimen_0x7f0705fe">8.0dp</dimen>
    <dimen name="dimen_0x7f0705ff">8.0dp</dimen>
    <dimen name="dimen_0x7f070600">0.0dp</dimen>
    <dimen name="dimen_0x7f070601">0.0dp</dimen>
    <dimen name="dimen_0x7f070602">20.0dp</dimen>
    <dimen name="dimen_0x7f070603">12.0dp</dimen>
    <dimen name="dimen_0x7f070605">16.0dp</dimen>
    <dimen name="dimen_0x7f070606">8.0dp</dimen>
    <dimen name="dimen_0x7f070607">0.0dp</dimen>
    <dimen name="dimen_0x7f070608">0.0dp</dimen>
    <dimen name="dimen_0x7f070609">2.0dp</dimen>
    <dimen name="dimen_0x7f07060a">0.0dp</dimen>
    <dimen name="dimen_0x7f07060b">0.0dp</dimen>
    <dimen name="dimen_0x7f07060d">0.0dp</dimen>
    <dimen name="dimen_0x7f07060e">0.0dp</dimen>
    <dimen name="dimen_0x7f07060f">0.0dp</dimen>
    <dimen name="dimen_0x7f070610">0.0dp</dimen>
    <dimen name="dimen_0x7f070611">2.0dp</dimen>
    <dimen name="dimen_0x7f070612">0.0dp</dimen>
    <dimen name="dimen_0x7f070617">4.0dp</dimen>
    <dimen name="dimen_0x7f070619">6.0dp</dimen>
    <dimen name="dimen_0x7f07061a">48.0dp</dimen>
    <dimen name="dimen_0x7f07061b">38.0dp</dimen>
    <dimen name="dimen_0x7f07061d">4.0dp</dimen>
    <dimen name="dimen_0x7f07061e">14.0dp</dimen>
    <dimen name="dimen_0x7f070622">16.0dp</dimen>
    <dimen name="dimen_0x7f070623">4.0dp</dimen>
    <dimen name="dimen_0x7f070625">28.0dp</dimen>
    <dimen name="dimen_0x7f070626">12.0dp</dimen>
    <dimen name="dimen_0x7f070628">0.0dp</dimen>
    <dimen name="dimen_0x7f070629">12.0dp</dimen>
    <dimen name="dimen_0x7f07062a">12.0dp</dimen>
    <dimen name="dimen_0x7f07062b">0.0dp</dimen>
    <dimen name="dimen_0x7f07062c">4.0dp</dimen>
    <dimen name="dimen_0x7f07062d">28.0dp</dimen>
    <dimen name="dimen_0x7f07062e">28.0dp</dimen>
    <dimen name="dimen_0x7f070631">56.0dp</dimen>
    <dimen name="dimen_0x7f070633">20.0dp</dimen>
    <dimen name="dimen_0x7f070634">8.0dp</dimen>
    <dimen name="dimen_0x7f070635">4.0dp</dimen>
    <dimen name="dimen_0x7f070638">4.0dp</dimen>
    <dimen name="dimen_0x7f07063a">60.0dp</dimen>
    <dimen name="dimen_0x7f07063b">12.0dp</dimen>
    <dimen name="dimen_0x7f07063d">4.0dp</dimen>
    <dimen name="dimen_0x7f070650">4.0dp</dimen>
    <dimen name="dimen_0x7f070652">16.0dp</dimen>
    <dimen name="dimen_0x7f070653">16.0sp</dimen>
    <dimen name="dimen_0x7f07065d">2.0dp</dimen>
    <dimen name="dimen_0x7f07065e">6.0dp</dimen>
    <dimen name="dimen_0x7f070660">10.0dp</dimen>
    <dimen name="dimen_0x7f070664">8.0dp</dimen>
    <dimen name="dimen_0x7f070665">0.0dp</dimen>
    <dimen name="dimen_0x7f070666">1.0dp</dimen>
    <dimen name="dimen_0x7f070667">3.0dp</dimen>
    <dimen name="dimen_0x7f070668">6.0dp</dimen>
    <dimen name="dimen_0x7f0706a7">48.0dp</dimen>
    <dimen name="dimen_0x7f0706a8">28.0dp</dimen>
    <dimen name="dimen_0x7f0706a9">32.0dp</dimen>
    <dimen name="dimen_0x7f0706aa">4.0dp</dimen>
    <dimen name="dimen_0x7f0706ab">16.0dp</dimen>
    <dimen name="dimen_0x7f0706ac">20.0dp</dimen>
    <dimen name="dimen_0x7f0706ad">12.0dp</dimen>
    <dimen name="dimen_0x7f0706af">8.0dp</dimen>
    <dimen name="dimen_0x7f0706ba">24.0dp</dimen>
    <dimen name="dimen_0x7f0706bb">24.0dp</dimen>
    <dimen name="dimen_0x7f0706bc">48.0dp</dimen>
    <dimen name="dimen_0x7f0706bd">48.0dp</dimen>
    <dimen name="dimen_0x7f0706c0">20.0dp</dimen>
    <dimen name="dimen_0x7f0706c5">640.0dp</dimen>
    <dimen name="dimen_0x7f0706d6">1.0dp</dimen>
    <dimen name="dimen_0x7f0706db">12.0dp</dimen>
    <dimen name="dimen_0x7f0706dc">23.0dp</dimen>
    <dimen name="dimen_0x7f0706dd">8.0dp</dimen>
    <dimen name="dimen_0x7f0706de">32.0dp</dimen>
    <dimen name="dimen_0x7f0706df">4.0dp</dimen>
    <dimen name="dimen_0x7f0706e0">8.0dp</dimen>
    <dimen name="dimen_0x7f0706e1">4.0dp</dimen>
    <dimen name="dimen_0x7f0706e2">12.0dp</dimen>
    <dimen name="dimen_0x7f0706e3">8.0dp</dimen>
    <dimen name="dimen_0x7f0706e4">2.0dp</dimen>
    <dimen name="dimen_0x7f0706e7">10.0dp</dimen>
    <dimen name="dimen_0x7f0706ed">2.0dp</dimen>
    <dimen name="dimen_0x7f0706ee">4.0dp</dimen>
    <dimen name="dimen_0x7f0706ef">4.0dp</dimen>
    <dimen name="dimen_0x7f0706f0">2.0dp</dimen>
    <dimen name="dimen_0x7f0706f1">48.0dp</dimen>
    <dimen name="dimen_0x7f0706f2">36.0dp</dimen>
    <dimen name="dimen_0x7f0706f3">24.0dp</dimen>
    <dimen name="dimen_0x7f0706f4">4.0dp</dimen>
    <dimen name="dimen_0x7f0706f5">3.0dp</dimen>
    <dimen name="dimen_0x7f0706f6">2.5dp</dimen>
    <dimen name="dimen_0x7f0706f9">0.0dp</dimen>
    <dimen name="dimen_0x7f0706fa">0.0dp</dimen>
    <dimen name="dimen_0x7f0706fb">0.0dp</dimen>
    <dimen name="dimen_0x7f0706fc">0.0dp</dimen>
    <dimen name="dimen_0x7f0706fe">488.0dp</dimen>
    <dimen name="dimen_0x7f0706ff">56.0dp</dimen>
    <dimen name="dimen_0x7f070703">10.0dp</dimen>
    <dimen name="dimen_0x7f070704">22.0dp</dimen>
    <dimen name="dimen_0x7f070705">2.0dp</dimen>
    <dimen name="dimen_0x7f070706">1.0dp</dimen>
    <dimen name="dimen_0x7f070707">12.0dp</dimen>
    <dimen name="dimen_0x7f070708">8.0dp</dimen>
    <dimen name="dimen_0x7f070709">8.0dp</dimen>
    <dimen name="dimen_0x7f07070a">52.0dp</dimen>
    <dimen name="dimen_0x7f07070b">10.0dp</dimen>
    <dimen name="dimen_0x7f07070c">260.0dp</dimen>
    <dimen name="dimen_0x7f07070d">360.0dp</dimen>
    <dimen name="dimen_0x7f07070e">22.0dp</dimen>
    <dimen name="dimen_0x7f07070f">28.0dp</dimen>
    <dimen name="dimen_0x7f070710">24.0dp</dimen>
    <dimen name="dimen_0x7f070711">26.0dp</dimen>
    <dimen name="dimen_0x7f070712">2.0dp</dimen>
    <dimen name="dimen_0x7f070713">6.0dp</dimen>
    <dimen name="dimen_0x7f070714">32.0dp</dimen>
    <dimen name="dimen_0x7f070715">5.0dp</dimen>
    <dimen name="dimen_0x7f070716">2.0dp</dimen>
    <dimen name="dimen_0x7f070717">2.0dp</dimen>
    <dimen name="dimen_0x7f070719">6.0dp</dimen>
    <dimen name="dimen_0x7f07071a">8.0dp</dimen>
    <dimen name="dimen_0x7f07071b">28.0dp</dimen>
    <dimen name="dimen_0x7f07071c">20.0dp</dimen>
    <dimen name="dimen_0x7f07071d">16.0dp</dimen>
    <dimen name="dimen_0x7f07071e">20.0dp</dimen>
    <dimen name="dimen_0x7f07071f">36.0dp</dimen>
    <dimen name="dimen_0x7f070720">84.0dp</dimen>
    <dimen name="dimen_0x7f070721">16.0dp</dimen>
    <dimen name="dimen_0x7f070723">6.0dp</dimen>
    <dimen name="dimen_0x7f070725">0.0dp</dimen>
    <dimen name="dimen_0x7f070726">5.0dp</dimen>
    <dimen name="dimen_0x7f070727">40.0dp</dimen>
    <dimen name="dimen_0x7f070728">60.0dp</dimen>
    <dimen name="dimen_0x7f070729">10.0dp</dimen>
    <dimen name="dimen_0x7f07072a">10.0dp</dimen>
    <dimen name="dimen_0x7f07072b">10.0dp</dimen>
    <dimen name="dimen_0x7f07072c">10.0dp</dimen>
    <dimen name="dimen_0x7f07072f">4.0dp</dimen>
    <dimen name="dimen_0x7f070730">8.0dp</dimen>
    <dimen name="dimen_0x7f070732">10.0sp</dimen>
    <dimen name="dimen_0x7f070735">16.0dp</dimen>
    <dimen name="dimen_0x7f070738">5.0dp</dimen>
    <dimen name="dimen_0x7f070739">8.0dp</dimen>
    <dimen name="dimen_0x7f07073a">0.0dp</dimen>
    <dimen name="dimen_0x7f07073b">56.0dp</dimen>
    <dimen name="dimen_0x7f07073d">64.0dp</dimen>
    <dimen name="dimen_0x7f07073e">0.0dp</dimen>
    <dimen name="dimen_0x7f07073f">0.0dp</dimen>
    <dimen name="dimen_0x7f070740">2.0dp</dimen>
    <dimen name="dimen_0x7f070741">2.0dp</dimen>
    <dimen name="dimen_0x7f070742">2.0dp</dimen>
    <dimen name="dimen_0x7f070743">12.0dp</dimen>
    <dimen name="dimen_0x7f070744">8.0dp</dimen>
    <dimen name="dimen_0x7f070745">6.0dp</dimen>
    <dimen name="dimen_0x7f070747">320.0dp</dimen>
    <dimen name="dimen_0x7f070748">4.0dp</dimen>
    <dimen name="dimen_0x7f070749">16.0dp</dimen>
    <dimen name="dimen_0x7f07074a">16.0dp</dimen>
    <dimen name="dimen_0x7f07074b">4.0dp</dimen>
    <dimen name="dimen_0x7f07074c">6.0dp</dimen>
    <dimen name="dimen_0x7f07074e">1.0dp</dimen>
    <dimen name="dimen_0x7f07074f">4.0dp</dimen>
    <dimen name="dimen_0x7f070750">8.0dp</dimen>
    <dimen name="dimen_0x7f070751">8.0dp</dimen>
    <dimen name="dimen_0x7f070753">0.0dp</dimen>
    <dimen name="dimen_0x7f070759">15.0dp</dimen>
    <dimen name="dimen_0x7f07075a">32.0dp</dimen>
    <dimen name="dimen_0x7f07075b">3.0dp</dimen>
    <dimen name="dimen_0x7f07075c">1.0dp</dimen>
    <dimen name="dimen_0x7f07075d">1.0dp</dimen>
    <dimen name="dimen_0x7f07075e">36.0dp</dimen>
    <dimen name="dimen_0x7f070764">120.0dp</dimen>
    <dimen name="dimen_0x7f070765">128.0dp</dimen>
    <dimen name="dimen_0x7f070778">18.0dp</dimen>
    <dimen name="dimen_0x7f070779">52.0dp</dimen>
    <dimen name="dimen_0x7f07077a">8.0dp</dimen>
    <dimen name="dimen_0x7f07077b">8.0dp</dimen>
    <dimen name="dimen_0x7f07077c">88.0dp</dimen>
    <dimen name="dimen_0x7f07077d">8.0dp</dimen>
    <dimen name="dimen_0x7f07077e">24.0dp</dimen>
    <dimen name="dimen_0x7f070780">5.0dp</dimen>
    <dimen name="dimen_0x7f070781">1.0dp</dimen>
    <dimen name="dimen_0x7f070783">3.0dp</dimen>
    <dimen name="dimen_0x7f070785">8.0dp</dimen>
    <dimen name="dimen_0x7f070786">1.0dp</dimen>
    <dimen name="dimen_0x7f070787">8.0dp</dimen>
    <dimen name="dimen_0x7f070788">12.0dp</dimen>
    <dimen name="dimen_0x7f070789">0.0dp</dimen>
    <dimen name="dimen_0x7f07078a">0.0dp</dimen>
    <dimen name="dimen_0x7f07078b">6.0dp</dimen>
    <dimen name="dimen_0x7f07078c">20.0dp</dimen>
    <dimen name="dimen_0x7f07078d">20.0dp</dimen>
    <dimen name="dimen_0x7f07078e">24.0dp</dimen>
    <dimen name="dimen_0x7f07078f">12.0dp</dimen>
    <dimen name="dimen_0x7f070790">48.0dp</dimen>
    <dimen name="dimen_0x7f070791">120.0dp</dimen>
    <dimen name="dimen_0x7f070792">20.0dp</dimen>
    <dimen name="dimen_0x7f070793">12.0dp</dimen>
    <dimen name="dimen_0x7f070794">12.0dp</dimen>
    <dimen name="dimen_0x7f070795">0.0dp</dimen>
    <dimen name="dimen_0x7f070796">2.0dp</dimen>
    <dimen name="dimen_0x7f070797">6.0dp</dimen>
    <dimen name="dimen_0x7f070798">6.0dp</dimen>
    <dimen name="dimen_0x7f070799">48.0dp</dimen>
    <dimen name="dimen_0x7f07079a">2.0dp</dimen>
    <dimen name="dimen_0x7f07079b">6.0dp</dimen>
    <dimen name="dimen_0x7f07079c">4.0dp</dimen>
    <dimen name="dimen_0x7f0707a0">1.0dp</dimen>
    <dimen name="dimen_0x7f0707a1">3.0dp</dimen>
    <dimen name="dimen_0x7f0707a2">2.0dp</dimen>
    <dimen name="dimen_0x7f0707a8">4.0dp</dimen>
    <dimen name="dimen_0x7f0707a9">4.0dp</dimen>
    <dimen name="dimen_0x7f0707be">48.0dp</dimen>
    <dimen name="dimen_0x7f0707c2">22.0dp</dimen>
    <dimen name="dimen_0x7f0707c3">14.0dp</dimen>
    <dimen name="dimen_0x7f0707c4">24.0dp</dimen>
    <dimen name="dimen_0x7f0707c5">8.0dp</dimen>
    <dimen name="dimen_0x7f0707c6">4.0dp</dimen>
    <dimen name="dimen_0x7f0707c9">72.0dp</dimen>
    <dimen name="dimen_0x7f0707ca">8.0dp</dimen>
    <dimen name="dimen_0x7f0707cb">14.0dp</dimen>
    <dimen name="dimen_0x7f0707cc">24.0dp</dimen>
    <dimen name="dimen_0x7f0707cd">8.0dp</dimen>
    <dimen name="dimen_0x7f0707ce">16.0dp</dimen>
    <dimen name="dimen_0x7f0707d2">4.0dp</dimen>
    <dimen name="dimen_0x7f0707d7">40.0dp</dimen>
    <dimen name="dimen_0x7f0707da">4.0dp</dimen>
    <dimen name="dimen_0x7f0707dd">4.0dp</dimen>
    <dimen name="dimen_0x7f0707df">0.0dp</dimen>
    <dimen name="dimen_0x7f0707e0">4.0dp</dimen>
    <dimen name="dimen_0x7f0707e1">4.0dp</dimen>
    <dimen name="dimen_0x7f0707e2">24.0dp</dimen>
    <dimen name="dimen_0x7f0707e3">4.0dp</dimen>
    <dimen name="dimen_0x7f0707e6">1.0dp</dimen>
    <dimen name="dimen_0x7f0707e7">10.0dp</dimen>
    <dimen name="dimen_0x7f0707e8">8.0dp</dimen>
    <dimen name="dimen_0x7f0707e9">1.0dp</dimen>
    <dimen name="dimen_0x7f0707ea">4.0dp</dimen>
    <dimen name="dimen_0x7f0707eb">16.0dp</dimen>
    <dimen name="dimen_0x7f0707ec">48.0dp</dimen>
    <dimen name="dimen_0x7f0707ee">4.0dp</dimen>
    <dimen name="dimen_0x7f0707f0">8.0dp</dimen>
    <dimen name="dimen_0x7f0707f1">8.0dp</dimen>
    <dimen name="dimen_0x7f0707f2">8.0dp</dimen>
    <dimen name="dimen_0x7f0707f3">16.0dp</dimen>
    <dimen name="dimen_0x7f0707f5">16.0dp</dimen>
    <dimen name="dimen_0x7f0707f6">32.0dp</dimen>
    <dimen name="dimen_0x7f0707fa">0.0dp</dimen>
    <dimen name="dimen_0x7f0707fb">4.0dp</dimen>
    <dimen name="dimen_0x7f0707fe">16.0dp</dimen>
    <dimen name="dimen_0x7f0707ff">4.0dp</dimen>
    <dimen name="dimen_0x7f070801">4.0dp</dimen>
    <dimen name="dimen_0x7f070802">56.0dp</dimen>
    <dimen name="dimen_0x7f070803">14.0dp</dimen>
    <dimen name="dimen_0x7f070805">32.0dp</dimen>
    <dimen name="dimen_0x7f070806">32.0dp</dimen>
    <dimen name="dimen_0x7f070807">12.0dp</dimen>
    <dimen name="dimen_0x7f070809">10.0dp</dimen>
    <dimen name="dimen_0x7f07080a">38.0dp</dimen>
    <dimen name="dimen_0x7f07080b">8.0dp</dimen>
    <dimen name="dimen_0x7f07080c">24.0dp</dimen>
    <dimen name="dimen_0x7f07080d">51.0dp</dimen>
    <dimen name="dimen_0x7f07080e">2.0dp</dimen>
    <dimen name="dimen_0x7f07081e">36.0dp</dimen>
    <dimen name="dimen_0x7f07081f">36.0dp</dimen>
    <dimen name="dimen_0x7f070820">5.0dp</dimen>
    <dimen name="dimen_0x7f070821">5.0dp</dimen>
    <dimen name="dimen_0x7f070822">90.0dp</dimen>
    <dimen name="dimen_0x7f070823">10.0dp</dimen>
    <dimen name="dimen_0x7f070824">5.0dp</dimen>
    <dimen name="dimen_0x7f070825">24.0dp</dimen>
    <dimen name="dimen_0x7f070826">24.0dp</dimen>
    <dimen name="dimen_0x7f070827">60.0dp</dimen>
    <dimen name="dimen_0x7f070828">60.0dp</dimen>
    <dimen name="dimen_0x7f070829">15.0dp</dimen>
    <dimen name="dimen_0x7f07082a">58.0dp</dimen>
    <dimen name="dimen_0x7f07082b">28.0dp</dimen>
    <dimen name="dimen_0x7f07082c">1.0dp</dimen>
    <dimen name="dimen_0x7f07082d">58.0dp</dimen>
    <dimen name="dimen_0x7f07082e">50.0dp</dimen>
    <dimen name="dimen_0x7f07082f">50.0dp</dimen>
    <dimen name="dimen_0x7f070830">3.0dp</dimen>
    <dimen name="dimen_0x7f070831">1.0dp</dimen>
    <dimen name="dimen_0x7f070832">2.0dp</dimen>
    <dimen name="dimen_0x7f070833">45.0dp</dimen>
    <dimen name="dimen_0x7f070834">44.0dp</dimen>
    <dimen name="dimen_0x7f070835">2.0dp</dimen>
    <dimen name="dimen_0x7f070836">6.0dp</dimen>
    <dimen name="dimen_0x7f070837">24.0dp</dimen>
    <dimen name="dimen_0x7f070838">12.0dp</dimen>
    <dimen name="dimen_0x7f07083c">32.0dp</dimen>
    <dimen name="dimen_0x7f07083d">32.0dp</dimen>
    <dimen name="dimen_0x7f070842">15.0dp</dimen>
    <dimen name="dimen_0x7f070843">10.0dp</dimen>
    <dimen name="dimen_0x7f070844">10.0dp</dimen>
    <dimen name="dimen_0x7f070845">8.0dp</dimen>
    <dimen name="dimen_0x7f070846">72.0dp</dimen>
    <dimen name="dimen_0x7f070847">0.0dp</dimen>
    <dimen name="dimen_0x7f070848">0.0dp</dimen>
    <dimen name="dimen_0x7f070849">15.0dp</dimen>
    <dimen name="dimen_0x7f07084a">36.0dp</dimen>
    <dimen name="dimen_0x7f07084d">1.0dp</dimen>
    <dimen name="dimen_0x7f07084e">6.0dp</dimen>
    <dimen name="dimen_0x7f07084f">2.0dp</dimen>
    <dimen name="dimen_0x7f070850">50.0dp</dimen>
    <dimen name="dimen_0x7f070851">15.0dp</dimen>
    <dimen name="dimen_0x7f070852">4.0dp</dimen>
    <dimen name="dimen_0x7f070853">300.0dp</dimen>
    <dimen name="dimen_0x7f070854">22.0dp</dimen>
    <dimen name="dimen_0x7f070858">5.0dp</dimen>
    <dimen name="dimen_0x7f070859">4.0dp</dimen>
    <dimen name="dimen_0x7f07085a">3.0dp</dimen>
    <dimen name="dimen_0x7f07085b">5.0dp</dimen>
    <dimen name="dimen_0x7f07085d">36.0dp</dimen>
    <dimen name="dimen_0x7f07085e">36.0dp</dimen>
    <dimen name="dimen_0x7f07085f">187.0dp</dimen>
    <dimen name="dimen_0x7f070860">0.0dp</dimen>
    <dimen name="dimen_0x7f070862">8.0pt</dimen>
    <dimen name="dimen_0x7f070863">8.0pt</dimen>
    <dimen name="dimen_0x7f070864">16.0pt</dimen>
    <dimen name="dimen_0x7f070865">18.0dp</dimen>
    <dimen name="dimen_0x7f070866">37.0dp</dimen>
    <dimen name="dimen_0x7f070867">0.0dp</dimen>
    <dimen name="dimen_0x7f070868">16.0dp</dimen>
    <dimen name="dimen_0x7f070869">4.0dp</dimen>
    <dimen name="dimen_0x7f07086a">18.0dp</dimen>
    <dimen name="dimen_0x7f07086b">8.0dp</dimen>
    <dimen name="dimen_0x7f07086c">4.0dp</dimen>
    <dimen name="dimen_0x7f07086d">12.0dp</dimen>
    <dimen name="dimen_0x7f07086e">12.0dp</dimen>
    <dimen name="dimen_0x7f07086f">46.0dp</dimen>
    <dimen name="dimen_0x7f070870">16.0dp</dimen>
    <dimen name="dimen_0x7f070871">2.0dp</dimen>
    <dimen name="dimen_0x7f070872">32.0dp</dimen>
    <dimen name="dimen_0x7f070873">12.0dp</dimen>
    <dimen name="dimen_0x7f070874">16.0dp</dimen>
    <dimen name="dimen_0x7f070875">30.0dp</dimen>
    <dimen name="dimen_0x7f070876">16.0dp</dimen>
    <dimen name="dimen_0x7f070877">12.0dp</dimen>
    <dimen name="dimen_0x7f070878">24.0dp</dimen>
    <dimen name="dimen_0x7f070879">8.0dp</dimen>
    <dimen name="dimen_0x7f07087b">28.0dp</dimen>
    <dimen name="dimen_0x7f07087c">32.0dp</dimen>
    <dimen name="dimen_0x7f07087d">42.0dp</dimen>
    <dimen name="dimen_0x7f07087e">2.0dp</dimen>
    <dimen name="dimen_0x7f07087f">4.0dp</dimen>
    <dimen name="dimen_0x7f070880">360.0dp</dimen>
    <dimen name="dimen_0x7f070882">20.0dp</dimen>
    <dimen name="dimen_0x7f070883">24.0dp</dimen>
    <dimen name="dimen_0x7f070888">44.0dp</dimen>
    <dimen name="dimen_0x7f070890">2.0dp</dimen>
    <dimen name="dimen_0x7f070891">4.0dp</dimen>
    <dimen name="dimen_0x7f070892">6.0dp</dimen>
    <dimen name="dimen_0x7f070893">8.0dp</dimen>
    <dimen name="dimen_0x7f070894">10.0dp</dimen>
    <dimen name="dimen_0x7f070895">12.0dp</dimen>
    <dimen name="dimen_0x7f070896">14.0dp</dimen>
    <dimen name="dimen_0x7f070898">64.0dp</dimen>
    <dimen name="dimen_0x7f070899">72.0dp</dimen>
    <dimen name="dimen_0x7f07089c">32.0dp</dimen>
    <dimen name="dimen_0x7f07089e">40.0dp</dimen>
    <dimen name="dimen_0x7f07089f">48.0dp</dimen>
    <dimen name="dimen_0x7f0708a0">56.0dp</dimen>
    <dimen name="dimen_0x7f0708a1">0.0dp</dimen>
    <dimen name="dimen_0x7f0708a2">16.0dp</dimen>
    <dimen name="dimen_0x7f0708a4">20.0dp</dimen>
    <dimen name="dimen_0x7f0708a5">24.0dp</dimen>
    <dimen name="dimen_0x7f0708aa">16.0dp</dimen>
    <dimen name="dimen_0x7f0708b2">24.0dp</dimen>
    <dimen name="dimen_0x7f0708b6">56.0dp</dimen>
    <dimen name="dimen_0x7f0708b8">45.0dp</dimen>
    <dimen name="dimen_0x7f0708b9">40.0dp</dimen>
    <dimen name="dimen_0x7f0708ba">16.0dp</dimen>
    <dimen name="dimen_0x7f0708bb">24.0dp</dimen>
    <dimen name="dimen_0x7f0708bc">8.0dp</dimen>
    <dimen name="dimen_0x7f0708bd">20.0dp</dimen>
    <dimen name="dimen_0x7f0708be">10.0dp</dimen>
    <dimen name="dimen_0x7f0708bf">14.0dp</dimen>
    <dimen name="dimen_0x7f0708c0">10.0dp</dimen>
    <dimen name="dimen_0x7f0708c1">6.0dp</dimen>
    <dimen name="dimen_0x7f0708c2">6.0dp</dimen>
    <dimen name="dimen_0x7f0708c3">2.0dp</dimen>
    <dimen name="dimen_0x7f0708c4">1.0dp</dimen>
    <dimen name="dimen_0x7f0708c5">2.0dp</dimen>
    <dimen name="dimen_0x7f0708c6">16.0dp</dimen>
    <dimen name="dimen_0x7f0708c7">90.0dp</dimen>
    <dimen name="dimen_0x7f0708c8">80.0dp</dimen>
    <dimen name="dimen_0x7f0708c9">16.0dp</dimen>
    <dimen name="dimen_0x7f0708ca">1.6dp</dimen>
    <dimen name="dimen_0x7f0708cb">8.0dp</dimen>
    <dimen name="dimen_0x7f0708cc">32.0dp</dimen>
    <dimen name="dimen_0x7f0708cd">320.0dp</dimen>
    <dimen name="dimen_0x7f0708ce">16.0dp</dimen>
    <dimen name="dimen_0x7f0708e0">6.0dp</dimen>
    <dimen name="dimen_0x7f0708e1">8.0dp</dimen>
    <dimen name="dimen_0x7f0708e2">10.0dp</dimen>
    <dimen name="dimen_0x7f0708e3">10.0dp</dimen>
    <dimen name="dimen_0x7f0708e4">23.0dp</dimen>
    <dimen name="dimen_0x7f0708ef">14.0dp</dimen>
    <dimen name="dimen_0x7f0708f0">24.0dp</dimen>
    <dimen name="dimen_0x7f0708f1">16.0sp</dimen>
    <dimen name="dimen_0x7f0708f2">36.0dp</dimen>
    <dimen name="dimen_0x7f0708f3">24.0dp</dimen>
    <dimen name="dimen_0x7f0708f4">10.0dp</dimen>
    <dimen name="dimen_0x7f0708f5">1.0dp</dimen>
    <dimen name="dimen_0x7f0708f6">2.0dp</dimen>
    <dimen name="dimen_0x7f0708f7">15.0dp</dimen>
    <dimen name="dimen_0x7f0708f8">56.0dp</dimen>
    <dimen name="dimen_0x7f0708f9">24.0dp</dimen>
    <dimen name="dimen_0x7f0708fa">16.0dp</dimen>
    <dimen name="dimen_0x7f0708fb">16.0dp</dimen>
    <dimen name="dimen_0x7f0708fc">38.0dp</dimen>
    <dimen name="dimen_0x7f0708ff">18.0dp</dimen>
    <dimen name="dimen_0x7f070900">8.0dp</dimen>
    <dimen name="dimen_0x7f070901">32.0dp</dimen>
    <dimen name="dimen_0x7f070902">96.0dp</dimen>
    <dimen name="dimen_0x7f070903">105.0dp</dimen>
    <dimen name="dimen_0x7f070904">13.0dp</dimen>
    <dimen name="dimen_0x7f070905">10.0dp</dimen>
    <dimen name="dimen_0x7f070906">8.0dp</dimen>
    <dimen name="dimen_0x7f070907">2.0dp</dimen>
    <dimen name="dimen_0x7f070908">8.0dp</dimen>
    <dimen name="dimen_0x7f070909">17.0dp</dimen>
    <dimen name="dimen_0x7f07090a">6.0dp</dimen>
    <dimen name="dimen_0x7f07090b">15.0dp</dimen>
    <dimen name="dimen_0x7f07090c">8.0dp</dimen>
    <dimen name="dimen_0x7f07090d">10.0dp</dimen>
    <dimen name="dimen_0x7f07090e">150.0dp</dimen>
    <dimen name="dimen_0x7f07090f">20.0dp</dimen>
    <dimen name="dimen_0x7f070910">44.0dp</dimen>
    <dimen name="dimen_0x7f070911">10.0dp</dimen>
    <dimen name="dimen_0x7f070912">5.0dp</dimen>
    <dimen name="dimen_0x7f070913">24.0dp</dimen>
    <dimen name="dimen_0x7f070915">24.0dp</dimen>
    <dimen name="dimen_0x7f070916">4.0dp</dimen>
    <dimen name="dimen_0x7f070917">25.0dp</dimen>
    <dimen name="dimen_0x7f070918">3.0dp</dimen>
    <dimen name="dimen_0x7f070919">8.0dp</dimen>
    <dimen name="dimen_0x7f07091a">48.0dp</dimen>
    <dimen name="dimen_0x7f07091b">16.0dp</dimen>
    <dimen name="dimen_0x7f07091c">4.0dp</dimen>
    <dimen name="dimen_0x7f07091d">1.0dp</dimen>
    <dimen name="dimen_0x7f07091e">51.0dp</dimen>
    <dimen name="dimen_0x7f07091f">2.4dp</dimen>
    <dimen name="dimen_0x7f070920">1.6dp</dimen>
    <dimen name="dimen_0x7f070921">8.0dp</dimen>
    <dimen name="dimen_0x7f070922">12.0dp</dimen>
    <dimen name="dimen_0x7f070923">1000.0dp</dimen>
    <dimen name="dimen_0x7f070924">4.0dp</dimen>
    <dimen name="dimen_0x7f070925">20.0dp</dimen>
    <dimen name="dimen_0x7f070926">4.0dp</dimen>
    <dimen name="dimen_0x7f070927">60.0dp</dimen>
    <dimen name="dimen_0x7f070928">240.0dp</dimen>
    <dimen name="dimen_0x7f070929">52.0dp</dimen>
    <dimen name="dimen_0x7f07092a">4.0dp</dimen>
    <dimen name="dimen_0x7f07092b">6.0dp</dimen>
    <dimen name="dimen_0x7f07092d">14.0sp</dimen>
    <dimen name="dimen_0x7f07092e">16.0dp</dimen>
    <dimen name="dimen_0x7f07092f">4.0dp</dimen>
    <dimen name="dimen_0x7f070930">2.0dp</dimen>
    <dimen name="dimen_0x7f070931">18.0dp</dimen>
    <dimen name="dimen_0x7f070932">36.0dp</dimen>
    <dimen name="dimen_0x7f070933">76.0dp</dimen>
    <dimen name="dimen_0x7f070934">8.0dp</dimen>
    <dimen name="dimen_0x7f070937">974.0dp</dimen>
    <dimen name="dimen_0x7f070938">777.0dp</dimen>
    <dimen name="dimen_0x7f070939">686.0dp</dimen>
    <dimen name="dimen_0x7f07093a">620.0dp</dimen>
    <dimen name="dimen_0x7f07093b">579.0dp</dimen>
    <dimen name="dimen_0x7f07093e">8.0dp</dimen>
    <dimen name="dimen_0x7f07093f">6.0dp</dimen>
    <dimen name="dimen_0x7f070940">6.0dp</dimen>
    <dimen name="dimen_0x7f070941">4.0dp</dimen>
    <dimen name="dimen_0x7f070944">10.0dp</dimen>
    <dimen name="dimen_0x7f07094b">30.0dp</dimen>
    <dimen name="dimen_0x7f07094c">10.0dp</dimen>
    <dimen name="dimen_0x7f07094d">22.0dp</dimen>
    <dimen name="dimen_0x7f07094e">17.0dp</dimen>
    <dimen name="dimen_0x7f070951">19.0dp</dimen>
    <dimen name="dimen_0x7f070952">21.0dp</dimen>
    <dimen name="dimen_0x7f070953">40.0dp</dimen>
    <dimen name="dimen_0x7f070954">16.0dp</dimen>
    <dimen name="dimen_0x7f070956">12.0dp</dimen>
    <dimen name="dimen_0x7f070959">16.0dp</dimen>
    <dimen name="dimen_0x7f07095a">14.0dp</dimen>
    <dimen name="dimen_0x7f07095b">16.0dp</dimen>
    <dimen name="dimen_0x7f07095c">14.0dp</dimen>
    <dimen name="dimen_0x7f07095d">12.0dp</dimen>
    <dimen name="dimen_0x7f07095e">14.0dp</dimen>
    <dimen name="dimen_0x7f07095f">12.0dp</dimen>
    <dimen name="dimen_0x7f070960">64.0dp</dimen>
    <dimen name="dimen_0x7f070961">57.0dp</dimen>
    <dimen name="dimen_0x7f070962">45.0dp</dimen>
    <dimen name="dimen_0x7f070963">57.0dp</dimen>
    <dimen name="dimen_0x7f070964">45.0dp</dimen>
    <dimen name="dimen_0x7f070965">36.0dp</dimen>
    <dimen name="dimen_0x7f070966">36.0dp</dimen>
    <dimen name="dimen_0x7f070967">32.0dp</dimen>
    <dimen name="dimen_0x7f070968">28.0dp</dimen>
    <dimen name="dimen_0x7f070969">24.0dp</dimen>
    <dimen name="dimen_0x7f07096a">22.0dp</dimen>
    <dimen name="dimen_0x7f07096b">18.0dp</dimen>
    <dimen name="dimen_0x7f07096c">32.0dp</dimen>
    <dimen name="dimen_0x7f07096d">28.0dp</dimen>
    <dimen name="dimen_0x7f07096e">24.0dp</dimen>
    <dimen name="dimen_0x7f07096f">14.0dp</dimen>
    <dimen name="dimen_0x7f070970">12.0dp</dimen>
    <dimen name="dimen_0x7f070971">11.0dp</dimen>
    <dimen name="dimen_0x7f070972">12.0dp</dimen>
    <dimen name="dimen_0x7f070973">16.0dp</dimen>
    <dimen name="dimen_0x7f070974">14.0dp</dimen>
    <dimen name="dimen_0x7f070975">16.0dp</dimen>
    <dimen name="dimen_0x7f070976">14.0dp</dimen>
    <dimen name="dimen_0x7f070977">22.0dp</dimen>
    <dimen name="dimen_0x7f070978">16.0dp</dimen>
    <dimen name="dimen_0x7f070979">14.0dp</dimen>
    <dimen name="dimen_0x7f07097c">12.0dp</dimen>
    <dimen name="dimen_0x7f07097d">24.0dp</dimen>
    <dimen name="dimen_0x7f07097e">24.0dp</dimen>
    <dimen name="dimen_0x7f07097f">12.0dp</dimen>
    <dimen name="dimen_0x7f070980">270.0dp</dimen>
    <dimen name="dimen_0x7f070981">4.0dp</dimen>
    <dimen name="dimen_0x7f070982">20.0dp</dimen>
    <dimen name="dimen_0x7f070983">10.0dp</dimen>
    <dimen name="dimen_0x7f070984">10.0dp</dimen>
    <dimen name="dimen_0x7f070985">16.0dp</dimen>
    <dimen name="dimen_0x7f070986">114.0dp</dimen>
    <dimen name="dimen_0x7f070987">11.0sp</dimen>
    <dimen name="dimen_0x7f070988">140.0dp</dimen>
    <dimen name="dimen_0x7f070989">152.0dp</dimen>
    <dimen name="dimen_0x7f07098a">28.0dp</dimen>
    <dimen name="dimen_0x7f07098b">2.0dp</dimen>
    <dimen name="dimen_0x7f07098c">20.0dp</dimen>
    <dimen name="dimen_0x7f07098d">16.0dp</dimen>
    <dimen name="dimen_0x7f07098e">14.0dp</dimen>
    <dimen name="dimen_0x7f07098f">16.0dp</dimen>
    <dimen name="dimen_0x7f070990">16.0dp</dimen>
    <dimen name="dimen_0x7f070991">22.0dp</dimen>
    <dimen name="dimen_0x7f070992">48.0dp</dimen>
    <dimen name="dimen_0x7f070993">2.0dp</dimen>
    <dimen name="dimen_0x7f07099b">38.0dp</dimen>
    <dimen name="dimen_0x7f07099c">16.0dp</dimen>
    <dimen name="dimen_0x7f07099d">14.0dp</dimen>
    <dimen name="dimen_0x7f07099e">6.0dp</dimen>
    <dimen name="dimen_0x7f07099f">4.0dp</dimen>
    <dimen name="dimen_0x7f0709a0">300.0dp</dimen>
    <dimen name="dimen_0x7f0709a1">72.0dp</dimen>
    <dimen name="dimen_0x7f0709a2">32.0dp</dimen>
    <dimen name="dimen_0x7f0709a3">24.0dp</dimen>
    <dimen name="dimen_0x7f0709a4">18.0dp</dimen>
    <dimen name="dimen_0x7f0709a5">28.0dp</dimen>
    <dimen name="dimen_0x7f0709a6">5.0dp</dimen>
    <dimen name="dimen_0x7f0709a7">5.0dp</dimen>
    <dimen name="dimen_0x7f0709a8">10.0dp</dimen>
    <dimen name="dimen_0x7f0709a9">1.0dp</dimen>
    <dimen name="dimen_0x7f0709aa">2.0dp</dimen>
    <dimen name="dimen_0x7f0709ab">15.0dp</dimen>
    <dimen name="dimen_0x7f0709ac">10.0dp</dimen>
    <dimen name="dimen_0x7f0709ad">16.0dp</dimen>
    <dimen name="dimen_0x7f0709ae">38.0dp</dimen>
    <dimen name="dimen_0x7f0709af">280.0dp</dimen>
    <dimen name="dimen_0x7f0709b0">170.0dp</dimen>
    <dimen name="dimen_0x7f0709b1">20.0dp</dimen>
    <dimen name="dimen_0x7f0709b2">24.0dp</dimen>
    <dimen name="dimen_0x7f0709b3">28.0dp</dimen>
    <dimen name="dimen_0x7f0709b4">88.0dp</dimen>
    <dimen name="dimen_0x7f0709b5">12.0dp</dimen>
    <dimen name="dimen_0x7f0709b6">42.0dp</dimen>
    <dimen name="dimen_0x7f0709b7">15.0dp</dimen>
    <dimen name="dimen_0x7f0709b8">10.0dp</dimen>
    <dimen name="dimen_0x7f0709b9">1.0dp</dimen>
    <dimen name="dimen_0x7f0709ba">2.0dp</dimen>
    <dimen name="dimen_0x7f0709bb">15.0dp</dimen>
    <dimen name="dimen_0x7f0709bc">48.0dp</dimen>
    <dimen name="dimen_0x7f0709bd">16.0dp</dimen>
    <dimen name="dimen_0x7f0709be">38.0dp</dimen>
    <dimen name="dimen_0x7f0709bf">-8.0dp</dimen>
    <dimen name="dimen_0x7f0709c0">-16.0dp</dimen>
    <dimen name="dimen_0x7f0709c1">14.0dp</dimen>
    <dimen name="dimen_0x7f0709c2">-6.0dp</dimen>
    <dimen name="dimen_0x7f0709c3">10.0dp</dimen>
    <dimen name="dimen_0x7f0709c4">-6.0dp</dimen>
    <dimen name="dimen_0x7f0709c5">-22.0dp</dimen>
    <dimen name="dimen_0x7f0709c6">0.0dp</dimen>
    <dimen name="dimen_0x7f0709c7">28.0dp</dimen>
    <dimen name="dimen_0x7f0709c8">28.0dp</dimen>
    <dimen name="dimen_0x7f0709c9">220.0dp</dimen>
    <dimen name="dimen_0x7f0709ca">18.0dp</dimen>
    <dimen name="dimen_0x7f0709cb">5.0dp</dimen>
    <dimen name="dimen_0x7f0709cc">25.0dp</dimen>
    <dimen name="dimen_0x7f0709cd">15.0dp</dimen>
    <dimen name="dimen_0x7f0709ce">10.0dp</dimen>
    <dimen name="dimen_0x7f0709cf">25.0dp</dimen>
    <dimen name="dimen_0x7f0709d0">18.0dp</dimen>
    <dimen name="dimen_0x7f0709d1">14.0dp</dimen>
    <dimen name="dimen_0x7f0709d2">44.0dp</dimen>
    <dimen name="dimen_0x7f0709d3">6.0dp</dimen>
    <dimen name="dimen_0x7f0709d4">18.0dp</dimen>
    <dimen name="dimen_0x7f0709d5">1.0dp</dimen>
    <dimen name="dimen_0x7f0709d6">40.0dp</dimen>
    <dimen name="dimen_0x7f0709d7">80.0dp</dimen>
    <dimen name="dimen_0x7f0709d8">8.0dp</dimen>
    <dimen name="dimen_0x7f0709d9">2.0dp</dimen>
    <dimen name="dimen_0x7f0709da">48.0dp</dimen>
    <dimen name="dimen_0x7f0709db">36.0dp</dimen>
    <dimen name="dimen_0x7f0709dc">2.0dp</dimen>
    <dimen name="dimen_0x7f0709dd">28.0dp</dimen>
    <dimen name="dimen_0x7f0709de">100.0dp</dimen>
    <dimen name="dimen_0x7f0709df">40.0dp</dimen>
    <dimen name="dimen_0x7f0709e0">10.0dp</dimen>
    <dimen name="dimen_0x7f0709e1">2.0dp</dimen>
    <dimen name="dimen_0x7f0709e2">18.0dp</dimen>
    <dimen name="dimen_0x7f0709e3">10.0dp</dimen>
    <dimen name="dimen_0x7f0709e4">130.0dp</dimen>
    <dimen name="dimen_0x7f0709e5">8.0dp</dimen>
    <dimen name="dimen_0x7f0709e6">14.0dp</dimen>
    <dimen name="dimen_0x7f0709e7">24.0dp</dimen>
    <dimen name="dimen_0x7f0709e8">12.0dp</dimen>
    <dimen name="dimen_0x7f0709e9">36.0dp</dimen>
    <dimen name="dimen_0x7f0709ea">8.0dp</dimen>
    <dimen name="dimen_0x7f0709eb">12.0dp</dimen>
    <dimen name="dimen_0x7f0709ec">16.0dp</dimen>
    <dimen name="dimen_0x7f0709ed">281.0dp</dimen>
    <dimen name="dimen_0x7f0709ee">320.0dp</dimen>
    <dimen name="dimen_0x7f0709ef">6.0dp</dimen>
    <dimen name="dimen_0x7f0709f0">2.0dp</dimen>
    <dimen name="dimen_0x7f0709f1">8.0dp</dimen>
    <dimen name="dimen_0x7f0709f2">8.0dp</dimen>
    <dimen name="dimen_0x7f0709f3">44.0dp</dimen>
    <dimen name="dimen_0x7f0709f4">300.0dp</dimen>
    <dimen name="dimen_0x7f0709f5">24.0dp</dimen>
    <dimen name="dimen_0x7f0709f6">51.0dp</dimen>
    <dimen name="dimen_0x7f0709f7">70.0dp</dimen>
    <dimen name="dimen_0x7f0709f8">24.0dp</dimen>
    <dimen name="dimen_0x7f0709f9">6.0dp</dimen>
    <dimen name="dimen_0x7f0709fa">281.0dp</dimen>
    <dimen name="dimen_0x7f0709fb">235.0dp</dimen>
    <dimen name="dimen_0x7f0709fc">120.0dp</dimen>
    <dimen name="dimen_0x7f0709fd">16.0dp</dimen>
    <dimen name="dimen_0x7f0709fe">30.0dp</dimen>
    <dimen name="dimen_0x7f0709ff">4.0dp</dimen>
    <dimen name="dimen_0x7f070a00">8.0dp</dimen>
    <dimen name="dimen_0x7f070a01">8.0dp</dimen>
    <dimen name="dimen_0x7f070a02">28.0dp</dimen>
    <dimen name="dimen_0x7f070a03">16.0dp</dimen>
    <dimen name="dimen_0x7f070a04">274.0dp</dimen>
    <dimen name="dimen_0x7f070a06">246.0dp</dimen>
    <dimen name="dimen_0x7f070a07">146.0dp</dimen>
    <dimen name="dimen_0x7f070a08">24.0dp</dimen>
    <dimen name="dimen_0x7f070a09">12.0dp</dimen>
    <dimen name="dimen_0x7f070a0a">20.0dp</dimen>
    <dimen name="dimen_0x7f070a0b">60.0dp</dimen>
    <dimen name="dimen_0x7f070a0c">4.0dp</dimen>
    <dimen name="dimen_0x7f070a0d">3.0dp</dimen>
    <dimen name="dimen_0x7f070a0e">6.0dp</dimen>
    <dimen name="dimen_0x7f070a0f">4.0dp</dimen>
    <dimen name="dimen_0x7f070a10">388.0dp</dimen>
    <dimen name="dimen_0x7f070a11">288.0dp</dimen>
    <dimen name="dimen_0x7f070a12">7.0dp</dimen>
    <dimen name="dimen_0x7f070a13">10.0dp</dimen>
    <dimen name="dimen_0x7f070a14">2.0dp</dimen>
    <dimen name="dimen_0x7f070a15">64.0dp</dimen>
    <dimen name="dimen_0x7f070a16">56.0dp</dimen>
    <dimen name="dimen_0x7f070a17">52.0dp</dimen>
    <dimen name="dimen_0x7f070a18">4.0dp</dimen>
    <dimen name="dimen_0x7f070a19">24.0dp</dimen>
    <dimen name="dimen_0x7f070a1a">20.0dp</dimen>
    <dimen name="dimen_0x7f070a1b">16.0dp</dimen>
    <dimen name="dimen_0x7f070a1c">28.0dp</dimen>
    <dimen name="dimen_0x7f070a1d">56.0dp</dimen>
    <dimen name="dimen_0x7f070a1e">46.0dp</dimen>
    <dimen name="dimen_0x7f070a1f">28.0dp</dimen>
    <dimen name="dimen_0x7f070a20">6.0dp</dimen>
    <dimen name="dimen_0x7f070a21">12.0dp</dimen>
    <dimen name="dimen_0x7f070a22">65.0dp</dimen>
    <dimen name="dimen_0x7f070a23">42.0dp</dimen>
    <dimen name="dimen_0x7f070a24">12.0dp</dimen>
    <dimen name="dimen_0x7f070a25">8.0dp</dimen>
    <dimen name="dimen_0x7f070a26">12.0dp</dimen>
    <dimen name="dimen_0x7f070a27">6.0dp</dimen>
    <dimen name="dimen_0x7f070a28">6.0dp</dimen>
    <dimen name="dimen_0x7f070a29">20.0dp</dimen>
    <dimen name="dimen_0x7f070a2a">16.0dp</dimen>
    <dimen name="dimen_0x7f070a2b">34.0dp</dimen>
    <dimen name="dimen_0x7f070a2c">16.0dp</dimen>
    <dimen name="dimen_0x7f070a2d">23.0dp</dimen>
    <dimen name="dimen_0x7f070914">40.0dp</dimen>
    <dimen name="dimen_0x7f070169">24.0dp</dimen>
    <dimen name="dimen_0x7f0708ab">72.0dp</dimen>
    <dimen name="dimen_0x7f0708ae">48.0dp</dimen>
    <dimen name="dimen_0x7f0708af">137.0dp</dimen>
    <dimen name="dimen_0x7f0708b1">28.0dp</dimen>
    <dimen name="dimen_0x7f0708b3">16.0dp</dimen>
    <dimen name="dimen_0x7f0708b4">20.0dp</dimen>
    <dimen name="dimen_0x7f0708b5">20.0dp</dimen>
    <dimen name="dimen_0x7f0708b7">179.0dp</dimen>
    <dimen name="dimen_0x7f0708b0">36.0dp</dimen>
</resources>
```

### Drawables & Mipmaps (2058)
- drawable_0x7f080000 -> res/k9g.xml
- drawable_0x7f080001 -> res/mnQ.xml
- drawable_0x7f080002 -> res/I_c.xml
- drawable_0x7f080003 -> res/BA-.xml
- drawable_0x7f080004 -> res/HmE.xml
- drawable_0x7f080005 -> res/O5B.xml
- drawable_0x7f080006 -> res/mqm.xml
- drawable_0x7f080007 -> res/206.xml
- drawable_0x7f080008 -> res/P2m.xml
- drawable_0x7f080009 -> res/73f.xml
- drawable_0x7f08000a -> res/z7C.xml
- drawable_0x7f08000b -> res/h3u.xml
- drawable_0x7f08000c -> res/9O6.xml
- drawable_0x7f08000d -> res/jEH.xml
- drawable_0x7f08000e -> res/ujU.xml
- drawable_0x7f08000f -> res/5dQ.xml
- drawable_0x7f080010 -> res/xK8.xml
- drawable_0x7f080011 -> res/R5m.xml
- drawable_0x7f080012 -> res/6Gc.xml
- drawable_0x7f080013 -> res/V2k.xml
- drawable_0x7f080014 -> res/60M.xml
- drawable_0x7f080015 -> res/3e7.xml
- drawable_0x7f080016 -> res/_01.xml
- drawable_0x7f080017 -> res/-ab.xml
- drawable_0x7f080018 -> res/JQU.xml
- drawable_0x7f080019 -> res/XEe.xml
- drawable_0x7f08001a -> res/lc_.xml
- drawable_0x7f08001b -> res/m2P.xml
- drawable_0x7f08001c -> res/V-C.xml
- drawable_0x7f08001d -> res/eU-.xml
- drawable_0x7f08001e -> res/O-K.xml
- drawable_0x7f08001f -> res/hLa1.xml
- drawable_0x7f080020 -> res/3qi.xml
- drawable_0x7f080021 -> res/Jp0.xml
- drawable_0x7f080022 -> res/6xG.xml
- drawable_0x7f080023 -> res/QUw.xml
- drawable_0x7f080024 -> res/08Q.xml
- drawable_0x7f080025 -> res/hD8.xml
- drawable_0x7f080026 -> res/X2y.xml
- drawable_0x7f080027 -> res/p3W.xml
- drawable_0x7f080028 -> res/QhA.xml
- drawable_0x7f080029 -> res/edD.xml
- drawable_0x7f08002a -> res/0BI.xml
- drawable_0x7f08002b -> res/Gdc.xml
- drawable_0x7f08002c -> res/xTc.xml
- drawable_0x7f08002d -> res/Z8J.xml
- drawable_0x7f08002e -> res/fa8.xml
- drawable_0x7f08002f -> res/XDW.xml
- drawable_0x7f080030 -> res/CPH.xml
- drawable_0x7f080031 -> res/v7b.xml
- drawable_0x7f080032 -> res/CbW.xml
- drawable_0x7f080033 -> res/quk.xml
- drawable_0x7f080034 -> res/7DP.xml
- drawable_0x7f080035 -> res/4Q81.xml
- drawable_0x7f080036 -> res/9uO.xml
- drawable_0x7f080037 -> res/11n.xml
- drawable_0x7f080038 -> res/71u.xml
- drawable_0x7f080039 -> res/2hw.xml
- drawable_0x7f08003a -> res/Pi6.xml
- drawable_0x7f08003b -> res/_nw.xml
- drawable_0x7f08003c -> res/XAm.xml
- drawable_0x7f08003d -> res/H2J.xml
- drawable_0x7f08003e -> res/g1E.xml
- drawable_0x7f08003f -> res/NVQ.xml
- drawable_0x7f080040 -> res/-eS.xml
- drawable_0x7f080041 -> res/f2S.xml
- drawable_0x7f080042 -> res/ME3.xml
- drawable_0x7f080043 -> res/oo4.xml
- drawable_0x7f080044 -> res/mOs.xml
- drawable_0x7f080045 -> res/pdW.xml
- drawable_0x7f080046 -> res/Bdg.xml
- drawable_0x7f080047 -> res/17u.xml
- drawable_0x7f080048 -> res/Gt0.xml
- drawable_0x7f080049 -> res/KAe.xml
- drawable_0x7f08004a -> res/F5K.xml
- drawable_0x7f08004b -> res/LvZ.xml
- drawable_0x7f08004c -> res/i0_.xml
- drawable_0x7f08004d -> res/7B2.xml
- drawable_0x7f08004e -> res/Dt0.xml
- drawable_0x7f08004f -> res/H0p.xml
- drawable_0x7f080050 -> res/sF9.xml
- drawable_0x7f080051 -> res/g0s.xml
- drawable_0x7f080052 -> res/zw6.xml
- drawable_0x7f080053 -> res/1C5.xml
- drawable_0x7f080054 -> res/VSq.xml
- drawable_0x7f080055 -> res/Ftl.xml
- drawable_0x7f080056 -> res/_1m.xml
- drawable_0x7f080057 -> res/3uS.xml
- drawable_0x7f080058 -> res/ZvX.xml
- drawable_0x7f080059 -> res/lD6.xml
- drawable_0x7f08005a -> res/0W5.xml
- drawable_0x7f08005b -> res/s3p.xml
- drawable_0x7f08005c -> res/GOc.xml
- drawable_0x7f08005d -> res/GmV.xml
- drawable_0x7f08005e -> res/aaq.xml
- drawable_0x7f08005f -> res/f1k.xml
- drawable_0x7f080060 -> res/TLF.xml
- drawable_0x7f080061 -> res/Zet.xml
- drawable_0x7f080062 -> res/AES.xml
- drawable_0x7f080063 -> res/KGS.xml
- drawable_0x7f080064 -> res/FuR.xml
- drawable_0x7f080065 -> res/7yG.xml
- drawable_0x7f080066 -> res/Btm.xml
- drawable_0x7f080067 -> res/qXa1.xml
- drawable_0x7f080068 -> res/afv.xml
- drawable_0x7f080069 -> res/7at.xml
- drawable_0x7f08006a -> res/HOO.xml
- drawable_0x7f08006b -> res/pAP.xml
- drawable_0x7f08006c -> res/LLo.xml
- drawable_0x7f08006d -> res/2Fn.xml
- drawable_0x7f08006e -> res/2-l.xml
- drawable_0x7f08006f -> res/cNp.xml
- drawable_0x7f080070 -> res/l6Q.xml
- drawable_0x7f080071 -> res/ei4.xml
- drawable_0x7f080072 -> res/AKh.xml
- drawable_0x7f080073 -> res/7Y4.xml
- drawable_0x7f080074 -> res/oeP1.xml
- drawable_0x7f080075 -> res/mua.xml
- drawable_0x7f080076 -> res/t2Q.xml
- drawable_0x7f080077 -> res/V8C.xml
- drawable_0x7f080078 -> res/-VE.xml
- drawable_0x7f080079 -> res/y6s.xml
- drawable_0x7f08007a -> res/aQn.xml
- drawable_0x7f08007b -> res/Itr.xml
- drawable_0x7f08007c -> res/fXW.xml
- drawable_0x7f08007d -> res/EJb.xml
- drawable_0x7f08007e -> res/T6A.xml
- drawable_0x7f08007f -> res/f6V.xml
- drawable_0x7f080080 -> res/Phr.xml
- drawable_0x7f080081 -> res/cCd.xml
- drawable_0x7f080082 -> res/J-Y.xml
- drawable_0x7f080083 -> res/VeR.xml
- drawable_0x7f080084 -> res/68k.xml
- drawable_0x7f080085 -> res/xri.xml
- drawable_0x7f080086 -> res/w-W.xml
- drawable_0x7f080087 -> res/ngU.xml
- drawable_0x7f080088 -> res/ehf.xml
- drawable_0x7f080089 -> res/F5M.xml
- drawable_0x7f08008a -> res/gxy.xml
- drawable_0x7f08008b -> res/RY-.xml
- drawable_0x7f08008c -> res/qul.xml
- drawable_0x7f08008d -> res/G8_.xml
- drawable_0x7f08008e -> res/JDg.xml
- drawable_0x7f08008f -> res/Yv_.xml
- drawable_0x7f080090 -> res/-eN.xml
- drawable_0x7f080091 -> res/7ah.xml
- drawable_0x7f080092 -> res/hvL.xml
- drawable_0x7f080093 -> res/Cue.xml
- drawable_0x7f080094 -> res/Pql1.xml
- drawable_0x7f080095 -> res/-Jx.xml
- drawable_0x7f080096 -> res/Bno.xml
- drawable_0x7f080097 -> res/uwj.xml
- drawable_0x7f080098 -> res/uUD.xml
- drawable_0x7f080099 -> res/GXS.xml
- drawable_0x7f08009a -> res/TSM.xml
- drawable_0x7f08009b -> res/lAL.xml
- drawable_0x7f08009c -> res/Ewv.xml
- drawable_0x7f08009d -> res/rw6.xml
- drawable_0x7f08009e -> res/jSB.xml
- drawable_0x7f08009f -> res/HLS.xml
- drawable_0x7f0800a0 -> res/Ote.xml
- drawable_0x7f0800a1 -> res/lyM.xml
- drawable_0x7f0800a2 -> res/8Mq.xml
- drawable_0x7f0800a3 -> res/FI4.xml
- drawable_0x7f0800a4 -> res/xa4.xml
- drawable_0x7f0800a5 -> res/eKr.xml
- drawable_0x7f0800a6 -> res/eZk.xml
- drawable_0x7f0800a7 -> res/2wa.xml
- drawable_0x7f0800a8 -> res/21X.xml
- drawable_0x7f0800a9 -> res/7sB.xml
- drawable_0x7f0800aa -> res/9gg1.xml
- drawable_0x7f0800ab -> res/eSa.xml
- drawable_0x7f0800ac -> res/F3N.xml
- drawable_0x7f0800ad -> res/4Sj.xml
- drawable_0x7f0800ae -> res/XD3.xml
- drawable_0x7f0800af -> res/TAa.xml
- drawable_0x7f0800b0 -> res/GAG.xml
- drawable_0x7f0800b1 -> res/kST.xml
- drawable_0x7f0800b2 -> res/oZZ.xml
- drawable_0x7f0800b3 -> res/CvE.xml
- drawable_0x7f0800b4 -> res/5iv.xml
- drawable_0x7f0800b5 -> res/9qx.xml
- drawable_0x7f0800b6 -> res/q44.xml
- drawable_0x7f0800b7 -> res/xM0.xml
- drawable_0x7f0800b8 -> res/DnE.xml
- drawable_0x7f0800b9 -> res/JOM.xml
- drawable_0x7f0800ba -> res/5f9.xml
- drawable_0x7f0800bb -> res/L9o.xml
- drawable_0x7f0800bc -> res/KAE.xml
- drawable_0x7f0800bd -> res/BFN.xml
- drawable_0x7f0800be -> res/saB.xml
- drawable_0x7f0800bf -> res/WUf.xml
- drawable_0x7f0800c0 -> res/iSh.xml
- drawable_0x7f0800c1 -> res/P7M.xml
- drawable_0x7f0800c2 -> res/rnN.xml
- drawable_0x7f0800c3 -> res/hnM.xml
- drawable_0x7f0800c4 -> res/TJX.xml
- drawable_0x7f0800c5 -> res/hzV.xml
- drawable_0x7f0800c6 -> res/Au7.xml
- drawable_0x7f0800c7 -> res/YRl.xml
- drawable_0x7f0800c8 -> res/cf-.xml
- drawable_0x7f0800c9 -> res/KGU.xml
- drawable_0x7f0800ca -> res/NE2.xml
- drawable_0x7f0800cb -> res/OLJ.xml
- drawable_0x7f0800cc -> res/IkB.xml
- drawable_0x7f0800cd -> res/ofg.xml
- drawable_0x7f0800ce -> res/_tL.xml
- drawable_0x7f0800cf -> res/mr7.xml
- drawable_0x7f0800d0 -> res/w58.xml
- drawable_0x7f0800d1 -> res/f1n.xml
- drawable_0x7f0800d2 -> res/gIT.xml
- drawable_0x7f0800d3 -> res/5YT.xml
- drawable_0x7f0800d4 -> res/Y2_.xml
- drawable_0x7f0800d5 -> res/G8c1.xml
- drawable_0x7f0800d6 -> res/jv4.xml
- drawable_0x7f0800d7 -> res/pWE.xml
- drawable_0x7f0800d8 -> res/2Df.xml
- drawable_0x7f0800d9 -> res/WOu.xml
- drawable_0x7f0800da -> res/vHk.xml
- drawable_0x7f0800db -> res/K42.xml
- drawable_0x7f0800dc -> res/wNn.xml
- drawable_0x7f0800dd -> res/iVR.xml
- drawable_0x7f0800de -> res/ULj.xml
- drawable_0x7f0800df -> res/jSZ.xml
- drawable_0x7f0800e0 -> res/Hog.xml
- drawable_0x7f0800e1 -> res/fh-.xml
- drawable_0x7f0800e2 -> res/qF8.xml
- drawable_0x7f0800e3 -> res/z2P.xml
- drawable_0x7f0800e4 -> res/sSi.xml
- drawable_0x7f0800e5 -> res/o8x.xml
- drawable_0x7f0800e6 -> res/c1E1.xml
- drawable_0x7f0800e7 -> res/MAw.xml
- drawable_0x7f0800e8 -> res/IkZ.xml
- drawable_0x7f0800e9 -> res/r3D.xml
- drawable_0x7f0800ea -> res/Oh4.xml
- drawable_0x7f0800eb -> res/W8O.xml
- drawable_0x7f0800ec -> res/bNa.xml
- drawable_0x7f0800ed -> res/cPi.xml
- drawable_0x7f0800ee -> res/Rik.xml
- drawable_0x7f0800ef -> res/TAS.xml
- drawable_0x7f0800f0 -> res/ZFs.xml
- drawable_0x7f0800f1 -> res/S1S.xml
- drawable_0x7f0800f2 -> res/4FS.xml
- drawable_0x7f0800f3 -> res/0Sl.xml
- drawable_0x7f0800f4 -> res/4GT1.xml
- drawable_0x7f0800f5 -> res/dzP.xml
- drawable_0x7f0800f6 -> res/p8z.xml
- drawable_0x7f0800f7 -> res/Qvq.xml
- drawable_0x7f0800f8 -> res/c0W.xml
- drawable_0x7f0800f9 -> res/Vqn.xml
- drawable_0x7f0800fa -> res/rIR.xml
- drawable_0x7f0800fb -> res/dra.xml
- drawable_0x7f0800fc -> res/UAG.xml
- drawable_0x7f0800fd -> res/PSv.xml
- drawable_0x7f0800fe -> res/N8Q.xml
- drawable_0x7f0800ff -> res/0to.xml
- drawable_0x7f080100 -> res/p4S.xml
- drawable_0x7f080101 -> res/25W.xml
- drawable_0x7f080102 -> res/SOt.xml
- drawable_0x7f080103 -> res/XiT.xml
- drawable_0x7f080104 -> res/bKf.xml
- drawable_0x7f080105 -> res/84d.xml
- drawable_0x7f080106 -> res/c-q.xml
- drawable_0x7f080107 -> res/Vwg.xml
- drawable_0x7f080108 -> res/EWP.xml
- drawable_0x7f080109 -> res/w6q.xml
- drawable_0x7f08010a -> res/xdb.xml
- drawable_0x7f08010b -> res/zRo.xml
- drawable_0x7f08010c -> res/ivj.xml
- drawable_0x7f08010d -> res/zmr.xml
- drawable_0x7f08010e -> res/108.xml
- drawable_0x7f08010f -> res/xPX.xml
- drawable_0x7f080110 -> res/9_1.xml
- drawable_0x7f080111 -> res/oxV.xml
- drawable_0x7f080112 -> res/Y-O.xml
- drawable_0x7f080113 -> res/9D7.xml
- drawable_0x7f080114 -> res/sjJ.xml
- drawable_0x7f080115 -> res/9M9.xml
- drawable_0x7f080116 -> res/UAc.xml
- drawable_0x7f080117 -> res/WOK.xml
- drawable_0x7f080118 -> res/Va6.xml
- drawable_0x7f080119 -> res/f-Z.xml
- drawable_0x7f08011a -> res/Yvo.xml
- drawable_0x7f08011b -> res/YUc1.xml
- drawable_0x7f08011c -> res/cyM.xml
- drawable_0x7f08011d -> res/eCJ.xml
- drawable_0x7f08011e -> res/mhw.xml
- drawable_0x7f08011f -> res/iU7.xml
- drawable_0x7f080120 -> res/RH-.xml
- drawable_0x7f080121 -> res/yqM.xml
- drawable_0x7f080122 -> res/MfC.xml
- drawable_0x7f080123 -> res/QQ8.xml
- drawable_0x7f080124 -> res/MEn.xml
- drawable_0x7f080125 -> res/Biq.xml
- drawable_0x7f080126 -> res/-ec.xml
- drawable_0x7f080127 -> res/AJT.xml
- drawable_0x7f080128 -> res/GWl.xml
- drawable_0x7f080129 -> res/iRn.xml
- drawable_0x7f08012a -> res/PG9.xml
- drawable_0x7f08012b -> res/zut.xml
- drawable_0x7f08012c -> res/1fg.xml
- drawable_0x7f08012d -> res/dD5.xml
- drawable_0x7f08012e -> res/-Vr.xml
- drawable_0x7f08012f -> res/gFf.xml
- drawable_0x7f080130 -> res/xXY.xml
- drawable_0x7f080131 -> res/csV.xml
- drawable_0x7f080132 -> res/m1T.xml
- drawable_0x7f080133 -> res/qdz.xml
- drawable_0x7f080134 -> res/dD0.xml
- drawable_0x7f080135 -> res/lSN.xml
- drawable_0x7f080136 -> res/Bpx.xml
- drawable_0x7f080137 -> res/jwh1.xml
- drawable_0x7f080138 -> res/77O.xml
- drawable_0x7f080139 -> res/YAX.xml
- drawable_0x7f08013a -> res/2Ob.xml
- drawable_0x7f08013b -> res/WQp.xml
- drawable_0x7f08013c -> res/_rq.xml
- drawable_0x7f08013d -> res/6dj.xml
- drawable_0x7f08013e -> res/p7v.xml
- drawable_0x7f08013f -> res/0xo.xml
- drawable_0x7f080140 -> res/gFm.xml
- drawable_0x7f080141 -> res/JdJ.xml
- drawable_0x7f080142 -> res/8JK.xml
- drawable_0x7f080143 -> res/6Ew.xml
- drawable_0x7f080144 -> res/kgY.xml
- drawable_0x7f080145 -> res/7mB.xml
- drawable_0x7f080146 -> res/Vxi.xml
- drawable_0x7f080147 -> res/6SL.xml
- drawable_0x7f080148 -> res/Byb.xml
- drawable_0x7f080149 -> res/FvP.xml
- drawable_0x7f08014a -> res/3L7.xml
- drawable_0x7f08014b -> res/IqO.xml
- drawable_0x7f08014c -> res/k1y.xml
- drawable_0x7f08014d -> res/mph.xml
- drawable_0x7f08014e -> res/ViT.xml
- drawable_0x7f08014f -> res/UDW.xml
- drawable_0x7f080150 -> res/qBv.xml
- drawable_0x7f080151 -> res/Zxl.xml
- drawable_0x7f080152 -> res/1ai.xml
- drawable_0x7f080153 -> res/iG3.xml
- drawable_0x7f080154 -> res/vzl.xml
- drawable_0x7f080155 -> res/Cox.xml
- drawable_0x7f080156 -> res/Dwy.xml
- drawable_0x7f080157 -> res/7ok.xml
- drawable_0x7f080158 -> res/Sya.xml
- drawable_0x7f080159 -> res/r7D.xml
- drawable_0x7f08015a -> res/XSj.xml
- drawable_0x7f08015b -> res/VBT.xml
- drawable_0x7f08015c -> res/GlJ.xml
- drawable_0x7f08015d -> res/nWe.xml
- drawable_0x7f08015e -> res/tv41.xml
- drawable_0x7f08015f -> res/hPW.xml
- drawable_0x7f080160 -> res/h-G.xml
- drawable_0x7f080161 -> res/wGc.xml
- drawable_0x7f080162 -> res/92B.xml
- drawable_0x7f080163 -> res/qPT.xml
- drawable_0x7f080164 -> res/POa.xml
- drawable_0x7f080165 -> res/Fpu.xml
- drawable_0x7f080166 -> res/Kfe.xml
- drawable_0x7f080167 -> res/46-.xml
- drawable_0x7f080168 -> res/GBT.xml
- drawable_0x7f080169 -> res/HC2.xml
- drawable_0x7f08016a -> res/Wky.xml
- drawable_0x7f08016b -> res/15X.xml
- drawable_0x7f08016c -> res/cp5.xml
- drawable_0x7f08016d -> res/0BG.xml
- drawable_0x7f08016e -> res/73G.xml
- drawable_0x7f08016f -> res/DPJ.xml
- drawable_0x7f080170 -> res/8CO.xml
- drawable_0x7f080171 -> res/4zP.xml
- drawable_0x7f080172 -> res/-XV.xml
- drawable_0x7f080173 -> res/mB8.xml
- drawable_0x7f080174 -> res/tv4.xml
- drawable_0x7f080175 -> res/rQN.xml
- drawable_0x7f080176 -> res/c5O.xml
- drawable_0x7f080177 -> res/YWM.xml
- drawable_0x7f080178 -> res/TJw.xml
- drawable_0x7f080179 -> res/Ebt.xml
- drawable_0x7f08017a -> res/7Jv.xml
- drawable_0x7f08017b -> res/XFV.xml
- drawable_0x7f08017c -> res/WKx.xml
- drawable_0x7f08017d -> res/iFX.xml
- drawable_0x7f08017e -> res/OkB.xml
- drawable_0x7f08017f -> res/Ias.xml
- drawable_0x7f080180 -> res/V-R.xml
- drawable_0x7f080181 -> res/K9c.xml
- drawable_0x7f080182 -> res/ld-.xml
- drawable_0x7f080183 -> res/gGk.xml
- drawable_0x7f080184 -> res/B6i.xml
- drawable_0x7f080185 -> res/vHh.xml
- drawable_0x7f080186 -> res/pwx.xml
- drawable_0x7f080187 -> res/4H9.xml
- drawable_0x7f080188 -> res/Ny8.xml
- drawable_0x7f080189 -> res/YWZ.xml
- drawable_0x7f08018a -> res/D61.xml
- drawable_0x7f08018b -> res/wPJ.xml
- drawable_0x7f08018c -> res/dCp.xml
- drawable_0x7f08018d -> res/a5X.xml
- drawable_0x7f08018e -> res/59Y.xml
- drawable_0x7f08018f -> res/MZQ.xml
- drawable_0x7f080190 -> res/QpQ.xml
- drawable_0x7f080191 -> res/yad.xml
- drawable_0x7f080192 -> res/OX3.xml
- drawable_0x7f080193 -> res/HCr.xml
- drawable_0x7f080194 -> res/JTD1.xml
- drawable_0x7f080195 -> res/pn9.xml
- drawable_0x7f080196 -> res/R2x.xml
- drawable_0x7f080197 -> res/LtZ1.xml
- drawable_0x7f080198 -> res/LTs1.xml
- drawable_0x7f080199 -> res/S6l.xml
- drawable_0x7f08019a -> res/ZdM.xml
- drawable_0x7f08019b -> res/68-.xml
- drawable_0x7f08019c -> res/nmx.xml
- drawable_0x7f08019d -> res/PQZ.xml
- drawable_0x7f08019e -> res/vfv.xml
- drawable_0x7f08019f -> res/Hae.xml
- drawable_0x7f0801a0 -> res/BTx.xml
- drawable_0x7f0801a1 -> res/YNy.xml
- drawable_0x7f0801a2 -> res/QHA.xml
- drawable_0x7f0801a3 -> res/KT31.xml
- drawable_0x7f0801a4 -> res/ZCn.xml
- drawable_0x7f0801a5 -> res/heP.xml
- drawable_0x7f0801a6 -> res/oMw.xml
- drawable_0x7f0801a7 -> res/UvF.xml
- drawable_0x7f0801a8 -> res/Dzg.xml
- drawable_0x7f0801a9 -> res/sIa.xml
- drawable_0x7f0801aa -> res/uSQ.xml
- drawable_0x7f0801ab -> res/wTV.xml
- drawable_0x7f0801ac -> res/mQS.xml
- drawable_0x7f0801ad -> res/Le0.xml
- drawable_0x7f0801ae -> res/M16.xml
- drawable_0x7f0801af -> res/9kG.xml
- drawable_0x7f0801b0 -> res/NOv.xml
- drawable_0x7f0801b1 -> res/AuD.xml
- drawable_0x7f0801b2 -> res/UvG.xml
- drawable_0x7f0801b3 -> res/r_X1.xml
- drawable_0x7f0801b4 -> res/Qe9.xml
- drawable_0x7f0801b5 -> res/hic.xml
- drawable_0x7f0801b6 -> res/yBT.xml
- drawable_0x7f0801b7 -> res/O2s.xml
- drawable_0x7f0801b8 -> res/kJT.xml
- drawable_0x7f0801b9 -> res/kj3.xml
- drawable_0x7f0801ba -> res/RN-.xml
- drawable_0x7f0801bb -> res/zRG.xml
- drawable_0x7f0801bc -> res/T2m.xml
- drawable_0x7f0801bd -> res/BL8.xml
- drawable_0x7f0801be -> res/dQY.xml
- drawable_0x7f0801bf -> res/Sp0.xml
- drawable_0x7f0801c0 -> res/qyt.xml
- drawable_0x7f0801c1 -> res/tu3.xml
- drawable_0x7f0801c2 -> res/d9N.xml
- drawable_0x7f0801c3 -> res/zPJ.xml
- drawable_0x7f0801c4 -> res/s8Q.xml
- drawable_0x7f0801c5 -> res/6TQ.xml
- drawable_0x7f0801c6 -> res/9H-.xml
- drawable_0x7f0801c7 -> res/Iy-.xml
- drawable_0x7f0801c8 -> res/Cxo.xml
- drawable_0x7f0801c9 -> res/jql.xml
- drawable_0x7f0801ca -> res/niR.xml
- drawable_0x7f0801cb -> res/RNS.xml
- drawable_0x7f0801cc -> res/vvl.xml
- drawable_0x7f0801cd -> res/jC2.xml
- drawable_0x7f0801ce -> res/x0d.xml
- drawable_0x7f0801cf -> res/KQu.xml
- drawable_0x7f0801d0 -> res/iCO.xml
- drawable_0x7f0801d1 -> res/VUf.xml
- drawable_0x7f0801d2 -> res/btQ.xml
- drawable_0x7f0801d3 -> res/DwH.xml
- drawable_0x7f0801d4 -> res/P7A1.xml
- drawable_0x7f0801d5 -> res/EFV.xml
- drawable_0x7f0801d6 -> res/MK9.xml
- drawable_0x7f0801d7 -> res/SJ1.xml
- drawable_0x7f0801d8 -> res/cr6.xml
- drawable_0x7f0801d9 -> res/1xc.xml
- drawable_0x7f0801da -> res/daB.xml
- drawable_0x7f0801db -> res/KrY.xml
- drawable_0x7f0801dc -> res/mxs.xml
- drawable_0x7f0801dd -> res/JqO.xml
- drawable_0x7f0801de -> res/IFX.xml
- drawable_0x7f0801df -> res/ICm.xml
- drawable_0x7f0801e0 -> res/UcM.xml
- drawable_0x7f0801e1 -> res/Z1W.xml
- drawable_0x7f0801e2 -> res/RLa.xml
- drawable_0x7f0801e3 -> res/8pd.xml
- drawable_0x7f0801e5 -> res/XYW.xml
- drawable_0x7f0801e6 -> res/xji.xml
- drawable_0x7f0801e7 -> res/sA7.xml
- drawable_0x7f0801e8 -> res/oPD.xml
- drawable_0x7f0801eb -> res/EgY.xml
- drawable_0x7f0801ec -> res/9Tp.xml
- drawable_0x7f0801ed -> res/JlP.xml
- drawable_0x7f0801ee -> res/kn2.xml
- drawable_0x7f0801f3 -> res/YW7.xml
- drawable_0x7f0801f4 -> res/27a.xml
- drawable_0x7f0801f6 -> res/V7a.xml
- drawable_0x7f0801f7 -> res/tL0.xml
- drawable_0x7f0801f8 -> res/GKt.xml
- drawable_0x7f0801f9 -> res/4_3.xml
- drawable_0x7f0801fa -> res/ZNY.xml
- drawable_0x7f0801fb -> res/VN_.xml
- drawable_0x7f0801fd -> res/BJX.xml
- drawable_0x7f0801fe -> res/ZLU.xml
- drawable_0x7f0801ff -> res/GDx.xml
- drawable_0x7f080200 -> res/DVx.xml
- drawable_0x7f080201 -> res/Qda.xml
- drawable_0x7f080202 -> res/cmc.xml
- drawable_0x7f080203 -> res/Qtv.xml
- drawable_0x7f080204 -> res/D5h.xml
- drawable_0x7f080205 -> res/GC9.xml
- drawable_0x7f080206 -> res/t80.xml
- drawable_0x7f080207 -> res/Gtm.xml
- drawable_0x7f080208 -> res/bbD.xml
- drawable_0x7f08020e -> res/Cgn.xml
- drawable_0x7f08020f -> res/MO8.xml
- drawable_0x7f080212 -> res/L_7.xml
- drawable_0x7f080213 -> res/0MY.xml
- drawable_0x7f080216 -> res/aWQ.xml
- drawable_0x7f080217 -> res/XWc.xml
- drawable_0x7f080218 -> res/QZw.xml
- drawable_0x7f08021e -> res/j3D.xml
- drawable_0x7f08021f -> res/XxG.xml
- drawable_0x7f080220 -> res/bLh.xml
- drawable_0x7f080222 -> res/nTC.xml
- drawable_0x7f080223 -> res/cLD.xml
- drawable_0x7f080224 -> res/9PC.xml
- drawable_0x7f080225 -> res/7H1.xml
- drawable_0x7f080227 -> res/InE.xml
- drawable_0x7f080229 -> res/XKY.xml
- drawable_0x7f080231 -> res/4uR.xml
- drawable_0x7f080232 -> res/hqB.xml
- drawable_0x7f080233 -> res/V_D.xml
- drawable_0x7f080234 -> res/vww.xml
- drawable_0x7f080235 -> res/jYf.xml
- drawable_0x7f080237 -> res/TfD.xml
- drawable_0x7f080238 -> res/FSF.xml
- drawable_0x7f080239 -> res/-hH.xml
- drawable_0x7f08023a -> res/h49.xml
- drawable_0x7f08023b -> res/HOK.xml
- drawable_0x7f08023c -> res/2sn.xml
- drawable_0x7f08023d -> res/0ET.xml
- drawable_0x7f08023e -> res/yE6.xml
- drawable_0x7f08023f -> res/FKn.xml
- drawable_0x7f080240 -> res/jlo.xml
- drawable_0x7f080241 -> res/oEp.xml
- drawable_0x7f080242 -> res/qGA.xml
- drawable_0x7f080243 -> res/wVa.xml
- drawable_0x7f080244 -> res/LZV1.xml
- drawable_0x7f080245 -> res/sSW.xml
- drawable_0x7f080246 -> res/C3r.xml
- drawable_0x7f080247 -> res/5Bo.xml
- drawable_0x7f080248 -> res/r-7.xml
- drawable_0x7f080249 -> res/iLY.xml
- drawable_0x7f08024a -> res/mF3.xml
- drawable_0x7f08024b -> res/k1Z.xml
- drawable_0x7f08024c -> res/-DH.xml
- drawable_0x7f08024d -> res/wfk.xml
- drawable_0x7f08024e -> res/iIn.xml
- drawable_0x7f08024f -> res/s1m.xml
- drawable_0x7f080250 -> res/mJR.xml
- drawable_0x7f080251 -> res/gCg.xml
- drawable_0x7f080252 -> res/Pho.xml
- drawable_0x7f080253 -> res/gob.xml
- drawable_0x7f080254 -> res/BHi.xml
- drawable_0x7f080255 -> res/tbC.xml
- drawable_0x7f080256 -> res/gP-.xml
- drawable_0x7f080257 -> res/pmu.xml
- drawable_0x7f080258 -> res/KjB.xml
- drawable_0x7f080259 -> res/-Qy.xml
- drawable_0x7f08025a -> res/-D0.xml
- drawable_0x7f08025b -> res/TK6.xml
- drawable_0x7f08025c -> res/RQk.xml
- drawable_0x7f08025d -> res/JoS.xml
- drawable_0x7f08025e -> res/mLr.xml
- drawable_0x7f08025f -> res/YbQ.xml
- drawable_0x7f080260 -> res/shJ.xml
- drawable_0x7f080261 -> res/VS5.xml
- drawable_0x7f080262 -> res/PBP.xml
- drawable_0x7f080263 -> res/yUd.xml
- drawable_0x7f080264 -> res/0Es.xml
- drawable_0x7f080266 -> res/mGv.xml
- drawable_0x7f080267 -> res/USU.xml
- drawable_0x7f080268 -> res/fXX.xml
- drawable_0x7f080269 -> res/8MV.xml
- drawable_0x7f08026a -> res/k3z.xml
- drawable_0x7f08026b -> res/egr.xml
- drawable_0x7f08026c -> res/D1F.xml
- drawable_0x7f08026d -> res/ADU.xml
- drawable_0x7f08026e -> res/Bia.xml
- drawable_0x7f08026f -> res/3FE.xml
- drawable_0x7f080270 -> res/t5k.xml
- drawable_0x7f080271 -> res/5cR.xml
- drawable_0x7f080272 -> res/e28.xml
- drawable_0x7f080273 -> res/0F7.xml
- drawable_0x7f080274 -> res/GNf.xml
- drawable_0x7f080275 -> res/sFV.xml
- drawable_0x7f080276 -> res/upJ.xml
- drawable_0x7f080277 -> res/Jsw.xml
- drawable_0x7f080278 -> res/hYP.xml
- drawable_0x7f080279 -> res/aOV.xml
- drawable_0x7f08027a -> res/MOr.xml
- drawable_0x7f08027b -> res/1S71.xml
- drawable_0x7f08027c -> res/Dv8.xml
- drawable_0x7f08027d -> res/3p7.xml
- drawable_0x7f08027e -> res/YfB.xml
- drawable_0x7f08027f -> res/Qt9.xml
- drawable_0x7f080280 -> res/Mw9.xml
- drawable_0x7f080281 -> res/5kP.xml
- drawable_0x7f080282 -> res/KHA.xml
- drawable_0x7f080283 -> res/xL-.xml
- drawable_0x7f080284 -> res/lPr.xml
- drawable_0x7f080285 -> res/mO-.xml
- drawable_0x7f080286 -> res/iWk.xml
- drawable_0x7f080287 -> res/Z3p.xml
- drawable_0x7f080288 -> res/IhO.xml
- drawable_0x7f080289 -> res/6Of.xml
- drawable_0x7f08028a -> res/zEh.xml
- drawable_0x7f08028b -> res/tRK.xml
- drawable_0x7f08028c -> res/wlt.xml
- drawable_0x7f08028d -> res/Gj5.xml
- drawable_0x7f08028e -> res/-51.xml
- drawable_0x7f08028f -> res/20x1.xml
- drawable_0x7f080290 -> res/-KB.xml
- drawable_0x7f080291 -> res/Ibr.xml
- drawable_0x7f080292 -> res/C1R.xml
- drawable_0x7f080293 -> res/Wlw.xml
- drawable_0x7f080294 -> res/6A0.xml
- drawable_0x7f080295 -> res/a7j1.xml
- drawable_0x7f080296 -> res/nwx.xml
- drawable_0x7f080297 -> res/gqb.xml
- drawable_0x7f080298 -> res/whZ.xml
- drawable_0x7f080299 -> res/ZX-.xml
- drawable_0x7f08029a -> res/UPE.xml
- drawable_0x7f08029b -> res/bp4.xml
- drawable_0x7f08029c -> res/t8r.xml
- drawable_0x7f08029d -> res/pJv.xml
- drawable_0x7f08029e -> res/--X.xml
- drawable_0x7f08029f -> res/PnB.xml
- drawable_0x7f0802a0 -> res/36D.xml
- drawable_0x7f0802a1 -> res/ant.xml
- drawable_0x7f0802a2 -> res/M-v.xml
- drawable_0x7f0802a3 -> res/iig.xml
- drawable_0x7f0802a4 -> res/ZRE.xml
- drawable_0x7f0802a5 -> res/4yJ.xml
- drawable_0x7f0802a6 -> res/qpW.xml
- drawable_0x7f0802a7 -> res/HSo.xml
- drawable_0x7f0802a8 -> res/uni.xml
- drawable_0x7f0802a9 -> res/eVM.xml
- drawable_0x7f0802aa -> res/TTb.xml
- drawable_0x7f0802ab -> res/bWk.xml
- drawable_0x7f0802ac -> res/QaH.xml
- drawable_0x7f0802ad -> res/1nf.xml
- drawable_0x7f0802ae -> res/OvS1.xml
- drawable_0x7f0802af -> res/KWs.xml
- drawable_0x7f0802b0 -> res/feq.xml
- drawable_0x7f0802b1 -> res/vWS.xml
- drawable_0x7f0802b2 -> res/pWn.xml
- drawable_0x7f0802b3 -> res/lX9.xml
- drawable_0x7f0802b4 -> res/1t4.xml
- drawable_0x7f0802b5 -> res/8KZ.xml
- drawable_0x7f0802b7 -> res/4iG.xml
- drawable_0x7f0802b8 -> res/CQx.xml
- drawable_0x7f0802b9 -> res/2fH.xml
- drawable_0x7f0802ba -> res/mzE.xml
- drawable_0x7f0802bb -> res/t0N.xml
- drawable_0x7f0802bc -> res/lSB.xml
- drawable_0x7f0802bd -> res/LFS.xml
- drawable_0x7f0802be -> res/-pa.xml
- drawable_0x7f0802bf -> res/Xpq.xml
- drawable_0x7f0802c0 -> res/zue.xml
- drawable_0x7f0802c1 -> res/N2c.xml
- drawable_0x7f0802c2 -> res/LPR1.xml
- drawable_0x7f0802c3 -> res/5k_.xml
- drawable_0x7f0802c4 -> res/cV7.xml
- drawable_0x7f0802c5 -> res/o_7.xml
- drawable_0x7f0802c6 -> res/euA.xml
- drawable_0x7f0802c7 -> res/QcJ.xml
- drawable_0x7f0802c8 -> res/Ti4.xml
- drawable_0x7f0802c9 -> res/ixg.xml
- drawable_0x7f0802ca -> res/Uxm.xml
- drawable_0x7f0802cb -> res/eaj.xml
- drawable_0x7f0802cc -> res/jCa.xml
- drawable_0x7f0802cd -> res/u0t.xml
- drawable_0x7f0802ce -> res/XZ3.xml
- drawable_0x7f0802cf -> res/mPs.xml
- drawable_0x7f0802d0 -> res/2sv.xml
- drawable_0x7f0802d1 -> res/NAa.xml
- drawable_0x7f0802d2 -> res/kib.xml
- drawable_0x7f0802d3 -> res/piS.xml
- drawable_0x7f0802d5 -> res/iE1.xml
- drawable_0x7f0802d6 -> res/9UO.xml
- drawable_0x7f0802d7 -> res/XG3.xml
- drawable_0x7f0802d8 -> res/oE2.xml
- drawable_0x7f0802d9 -> res/MtK.xml
- drawable_0x7f0802da -> res/Hjk.xml
- drawable_0x7f0802db -> res/Aso.xml
- drawable_0x7f0802dc -> res/NbB.xml
- drawable_0x7f0802dd -> res/DJM.xml
- drawable_0x7f0802de -> res/qy4.xml
- drawable_0x7f0802df -> res/rZ6.xml
- drawable_0x7f0802e1 -> res/V3o.xml
- drawable_0x7f0802e2 -> res/23P.xml
- drawable_0x7f0802e3 -> res/_vc.xml
- drawable_0x7f0802e4 -> res/zTE.xml
- drawable_0x7f0802e5 -> res/FOd.xml
- drawable_0x7f0802e6 -> res/v8_.xml
- drawable_0x7f0802e7 -> res/sER.xml
- drawable_0x7f0802e8 -> res/mPY.xml
- drawable_0x7f0802e9 -> res/9oN.xml
- drawable_0x7f0802ea -> res/m2x.xml
- drawable_0x7f0802eb -> res/dyl.xml
- drawable_0x7f0802ec -> res/PpS.xml
- drawable_0x7f0802ed -> res/uKp.xml
- drawable_0x7f0802ee -> res/Kld.xml
- drawable_0x7f0802ef -> res/i9h.xml
- drawable_0x7f0802f0 -> res/d5E.xml
- drawable_0x7f0802f1 -> res/yRW.xml
- drawable_0x7f0802f2 -> res/SUW.xml
- drawable_0x7f0802f3 -> res/Q_h.xml
- drawable_0x7f0802f4 -> res/qba.xml
- drawable_0x7f0802f5 -> res/tCp.xml
- drawable_0x7f0802f6 -> res/GkK1.xml
- drawable_0x7f0802f7 -> res/n9o.xml
- drawable_0x7f0802f8 -> res/1Sq.xml
- drawable_0x7f0802f9 -> res/5BF.xml
- drawable_0x7f0802fa -> res/BBw.xml
- drawable_0x7f0802fb -> res/J1z.xml
- drawable_0x7f0802fc -> res/UcH.xml
- drawable_0x7f0802fd -> res/Cel.xml
- drawable_0x7f0802fe -> res/PMQ.xml
- drawable_0x7f0802ff -> res/pz8.xml
- drawable_0x7f080300 -> res/r5A.xml
- drawable_0x7f080301 -> res/7zS.xml
- drawable_0x7f080302 -> res/Ets.xml
- drawable_0x7f080303 -> res/Biy.xml
- drawable_0x7f080304 -> res/Wb-.xml
- drawable_0x7f080305 -> res/eQH.xml
- drawable_0x7f080306 -> res/-ZS.xml
- drawable_0x7f080307 -> res/6JT.xml
- drawable_0x7f080308 -> res/keV.xml
- drawable_0x7f080309 -> res/7i_.xml
- drawable_0x7f08030a -> res/NKy.xml
- drawable_0x7f08030b -> res/fwz.xml
- drawable_0x7f08030c -> res/DVD.xml
- drawable_0x7f08030d -> res/hJW.xml
- drawable_0x7f08030e -> res/AZo.xml
- drawable_0x7f08030f -> res/-4n.xml
- drawable_0x7f080310 -> res/Mx3.xml
- drawable_0x7f080311 -> res/gIF.xml
- drawable_0x7f080312 -> res/_sI.xml
- drawable_0x7f080313 -> res/_mQ.xml
- drawable_0x7f080314 -> res/hhr.xml
- drawable_0x7f080315 -> res/1y0.xml
- drawable_0x7f080316 -> res/rB4.xml
- drawable_0x7f080317 -> res/twF.xml
- drawable_0x7f080318 -> res/k13.xml
- drawable_0x7f080319 -> res/5M0.xml
- drawable_0x7f08031a -> res/5PB.xml
- drawable_0x7f08031b -> res/XaH.xml
- drawable_0x7f08031c -> res/V28.xml
- drawable_0x7f08031d -> res/oo6.xml
- drawable_0x7f08031e -> res/osX.xml
- drawable_0x7f08031f -> res/EDO.xml
- drawable_0x7f080320 -> res/WcZ.xml
- drawable_0x7f080321 -> res/Hvp.xml
- drawable_0x7f080322 -> res/bSF.xml
- drawable_0x7f080323 -> res/tuI.xml
- drawable_0x7f080326 -> res/3tp1.xml
- drawable_0x7f080327 -> res/2sb.xml
- drawable_0x7f080328 -> res/wj4.xml
- drawable_0x7f080329 -> res/CSP.xml
- drawable_0x7f08032a -> res/aqw.xml
- drawable_0x7f08032b -> res/Fe9.xml
- drawable_0x7f08032c -> res/UL4.xml
- drawable_0x7f08032d -> res/KUB.xml
- drawable_0x7f08032e -> res/uoH.xml
- drawable_0x7f08032f -> res/Vd_.xml
- drawable_0x7f080330 -> res/-Hp.xml
- drawable_0x7f080331 -> res/Mw5.xml
- drawable_0x7f080332 -> res/LTR.xml
- drawable_0x7f080333 -> res/zaB.xml
- drawable_0x7f080334 -> res/5Wk.xml
- drawable_0x7f080335 -> res/hwU.xml
- drawable_0x7f080336 -> res/fPI.xml
- drawable_0x7f080337 -> res/04u.xml
- drawable_0x7f080338 -> res/lnT.xml
- drawable_0x7f080339 -> res/W-f.xml
- drawable_0x7f08033a -> res/NoJ.xml
- drawable_0x7f08033b -> res/m5z1.xml
- drawable_0x7f08033c -> res/ht5.xml
- drawable_0x7f08033d -> res/DER.xml
- drawable_0x7f08033e -> res/2ft.xml
- drawable_0x7f08033f -> res/hjX.xml
- drawable_0x7f080340 -> res/14u.xml
- drawable_0x7f080341 -> res/cKS.xml
- drawable_0x7f080342 -> res/S9w.xml
- drawable_0x7f080343 -> res/2Sn.xml
- drawable_0x7f080344 -> res/jNh.xml
- drawable_0x7f080345 -> res/gMP.xml
- drawable_0x7f080346 -> res/o4m.xml
- drawable_0x7f080347 -> res/W2o.xml
- drawable_0x7f080348 -> res/isR.xml
- drawable_0x7f080349 -> res/GpP.xml
- drawable_0x7f08034a -> res/lNR.xml
- drawable_0x7f08034b -> res/pHQ.xml
- drawable_0x7f08034c -> res/OR_.xml
- drawable_0x7f08034d -> res/n8U.xml
- drawable_0x7f08034e -> res/5Yk.xml
- drawable_0x7f08034f -> res/UAR.xml
- drawable_0x7f080351 -> res/0Cz.xml
- drawable_0x7f080352 -> res/fBF.xml
- drawable_0x7f080353 -> res/QZk.xml
- drawable_0x7f080354 -> res/9_B.xml
- drawable_0x7f080355 -> res/lGf.xml
- drawable_0x7f080356 -> res/wCM.xml
- drawable_0x7f080357 -> res/brU.xml
- drawable_0x7f080358 -> res/VpM.xml
- drawable_0x7f080359 -> res/sdi.xml
- drawable_0x7f08035a -> res/ClX.xml
- drawable_0x7f08035b -> res/z0a.xml
- drawable_0x7f08035c -> res/80A.xml
- drawable_0x7f08035d -> res/rW8.xml
- drawable_0x7f08035e -> res/U8f.xml
- drawable_0x7f08035f -> res/6QV.xml
- drawable_0x7f080360 -> res/Nux1.xml
- drawable_0x7f080361 -> res/A4a.xml
- drawable_0x7f080362 -> res/OlH.xml
- drawable_0x7f080363 -> res/rxZ.xml
- drawable_0x7f080364 -> res/7ps.xml
- drawable_0x7f080365 -> res/EkZ.xml
- drawable_0x7f080366 -> res/v7T.xml
- drawable_0x7f080367 -> res/EZJ.xml
- drawable_0x7f080368 -> res/Z3B.xml
- drawable_0x7f080369 -> res/c5Y1.xml
- drawable_0x7f08036a -> res/FUt.xml
- drawable_0x7f08036b -> res/l3I.xml
- drawable_0x7f08036c -> res/QC5.xml
- drawable_0x7f08036d -> res/buH.xml
- drawable_0x7f08036e -> res/JpW.xml
- drawable_0x7f08036f -> res/mvo.xml
- drawable_0x7f080370 -> res/w9x.xml
- drawable_0x7f080371 -> res/7CL.xml
- drawable_0x7f080372 -> res/46F.xml
- drawable_0x7f080373 -> res/JPv.xml
- drawable_0x7f080374 -> res/JH8.xml
- drawable_0x7f080375 -> res/AMF.xml
- drawable_0x7f080376 -> res/uXD.xml
- drawable_0x7f080377 -> res/gV6.xml
- drawable_0x7f080378 -> res/m1D.xml
- drawable_0x7f080379 -> res/sw2.xml
- drawable_0x7f08037a -> res/ZYp.xml
- drawable_0x7f08037b -> res/v7D.xml
- drawable_0x7f08037e -> res/OhF.xml
- drawable_0x7f080393 -> res/s-d.xml
- drawable_0x7f080396 -> res/9Nx.xml
- drawable_0x7f080397 -> res/cCA.xml
- drawable_0x7f080398 -> res/xcy.xml
- drawable_0x7f080399 -> res/IIo.xml
- drawable_0x7f08039a -> res/vwI.xml
- drawable_0x7f08039b -> res/xLM.xml
- drawable_0x7f08039c -> res/tJ3.xml
- drawable_0x7f08039d -> res/VsP.xml
- drawable_0x7f08039e -> res/jff.xml
- drawable_0x7f08039f -> res/CkG.xml
- drawable_0x7f0803a0 -> res/Bnp.xml
- drawable_0x7f0803a1 -> res/8rh.xml
- drawable_0x7f0803a2 -> res/w9l.xml
- drawable_0x7f0803a3 -> res/9gg.xml
- drawable_0x7f0803a4 -> res/MLl.xml
- drawable_0x7f0803a5 -> res/MXQ.xml
- drawable_0x7f0803a6 -> res/lkh.xml
- drawable_0x7f0803a7 -> res/XIh.xml
- drawable_0x7f0803a8 -> res/32w.xml
- drawable_0x7f0803a9 -> res/RPB.xml
- drawable_0x7f0803aa -> res/NxL.xml
- drawable_0x7f0803ab -> res/HHd.xml
- drawable_0x7f0803ac -> res/BY2.xml
- drawable_0x7f0803ad -> res/iIh.xml
- drawable_0x7f0803ae -> res/zGL.xml
- drawable_0x7f0803af -> res/dwS.xml
- drawable_0x7f0803b0 -> res/fgL.xml
- drawable_0x7f0803b1 -> res/kND.xml
- drawable_0x7f0803b2 -> res/FLR.xml
- drawable_0x7f0803b3 -> res/CeM.xml
- drawable_0x7f0803b4 -> res/6Fn.xml
- drawable_0x7f0803b5 -> res/Ckm.xml
- drawable_0x7f0803b6 -> res/0ky.xml
- drawable_0x7f0803b7 -> res/lk7.xml
- drawable_0x7f0803b8 -> res/tCQ.xml
- drawable_0x7f0803b9 -> res/7n_.xml
- drawable_0x7f0803ba -> res/GtM.xml
- drawable_0x7f0803bb -> res/Xsn.xml
- emoji_kitchen_zero_state -> res/vab.xml
- drawable_0x7f0803bd -> res/vxD.xml
- drawable_0x7f0803be -> res/UVT.xml
- drawable_0x7f0803bf -> res/6Tm.xml
- drawable_0x7f0803c0 -> res/3fz.xml
- drawable_0x7f0803c1 -> res/5i4.xml
- drawable_0x7f0803c2 -> res/pJq.xml
- drawable_0x7f0803c3 -> res/Xq4.xml
- drawable_0x7f0803c4 -> res/gOL.xml
- drawable_0x7f0803c5 -> res/4mP.xml
- drawable_0x7f0803c6 -> res/Qr9.xml
- drawable_0x7f0803c7 -> res/6lG.xml
- drawable_0x7f0803c8 -> res/Mns.xml
- drawable_0x7f0803c9 -> res/a1l.xml
- drawable_0x7f0803ca -> res/RYo.xml
- drawable_0x7f0803d0 -> res/Tsw.xml
- drawable_0x7f0803d2 -> res/zlX.xml
- drawable_0x7f0803d3 -> res/_EL.xml
- drawable_0x7f0803d8 -> res/1Lj.xml
- drawable_0x7f0803d9 -> res/fOZ.xml
- drawable_0x7f0803da -> res/nYA.xml
- drawable_0x7f0803db -> res/4nM.xml
- drawable_0x7f0803dc -> res/zFG.xml
- drawable_0x7f0803dd -> res/Q80.xml
- drawable_0x7f0803de -> res/4Tr.xml
- drawable_0x7f0803df -> res/isQ.xml
- drawable_0x7f0803e0 -> res/b71.xml
- drawable_0x7f0803e1 -> res/wQo.xml
- drawable_0x7f0803e2 -> res/3CT.xml
- drawable_0x7f0803e3 -> res/A5A.xml
- drawable_0x7f0803f0 -> res/ROg.xml
- drawable_0x7f0803f1 -> res/p1E.xml
- drawable_0x7f0803f2 -> res/oVj1.xml
- drawable_0x7f0803f3 -> res/BVl.xml
- drawable_0x7f0803f4 -> res/wDZ.xml
- drawable_0x7f0803f5 -> res/DEo.xml
- drawable_0x7f0803f6 -> res/sbj.xml
- drawable_0x7f0803f8 -> res/6F4.xml
- drawable_0x7f0803f9 -> res/KUV.xml
- drawable_0x7f0803fa -> res/xBR.xml
- drawable_0x7f0803fb -> res/l_C.xml
- drawable_0x7f0803fc -> res/8zl.xml
- drawable_0x7f0803fd -> res/G3z.xml
- drawable_0x7f0803fe -> res/ld_.xml
- drawable_0x7f0803ff -> res/Szg.xml
- drawable_0x7f080400 -> res/m7h.xml
- drawable_0x7f080401 -> res/G8Y.xml
- drawable_0x7f080402 -> res/xA4.xml
- drawable_0x7f080403 -> res/kBv.xml
- drawable_0x7f080404 -> res/EA1.xml
- drawable_0x7f080405 -> res/DFr.xml
- drawable_0x7f080406 -> res/HSI.xml
- drawable_0x7f080407 -> res/Jeg.xml
- drawable_0x7f080409 -> res/k-S.xml
- drawable_0x7f08040a -> res/HeE.xml
- drawable_0x7f08040b -> res/0aL.xml
- drawable_0x7f08040c -> res/mx6.xml
- drawable_0x7f08040d -> res/CDn.xml
- drawable_0x7f08040f -> res/8BO.xml
- drawable_0x7f080410 -> res/4ud.xml
- drawable_0x7f080411 -> res/UO2.xml
- drawable_0x7f080412 -> res/E7F.xml
- drawable_0x7f080414 -> res/nni.xml
- drawable_0x7f080415 -> res/ZLB.xml
- drawable_0x7f080416 -> res/Ek8.xml
- drawable_0x7f080417 -> res/5oW.xml
- drawable_0x7f080419 -> res/GEn.xml
- drawable_0x7f08041b -> res/KRq.xml
- drawable_0x7f08041c -> res/HLy.xml
- drawable_0x7f08041d -> res/OQm.xml
- drawable_0x7f08041e -> res/4cL.xml
- drawable_0x7f08041f -> res/GkK.xml
- drawable_0x7f080420 -> res/VaV.xml
- drawable_0x7f080422 -> res/tI4.xml
- drawable_0x7f080423 -> res/7dU.xml
- drawable_0x7f080424 -> res/50Z.xml
- drawable_0x7f080425 -> res/9f0.xml
- drawable_0x7f080426 -> res/rId.xml
- drawable_0x7f080427 -> res/hwd.xml
- drawable_0x7f080428 -> res/7vf.xml
- drawable_0x7f080429 -> res/aS0.xml
- drawable_0x7f08042a -> res/fqh.xml
- drawable_0x7f08042b -> res/Xwu.xml
- drawable_0x7f08042c -> res/W6w.xml
- drawable_0x7f08042d -> res/cCh.xml
- drawable_0x7f08042e -> res/ACR.xml
- drawable_0x7f08042f -> res/E_r.xml
- drawable_0x7f080430 -> res/o6O.xml
- drawable_0x7f080431 -> res/8qB.xml
- drawable_0x7f080432 -> res/cue.xml
- drawable_0x7f080434 -> res/Q3X.xml
- drawable_0x7f080435 -> res/RLB.xml
- drawable_0x7f080436 -> res/4bD.xml
- drawable_0x7f080437 -> res/tzp.xml
- drawable_0x7f080439 -> res/uAm.xml
- drawable_0x7f08043a -> res/VAk.xml
- drawable_0x7f08043b -> res/CKr.xml
- drawable_0x7f08043c -> res/rMh.xml
- drawable_0x7f08043e -> res/7xw.xml
- drawable_0x7f08043f -> res/lqx.xml
- drawable_0x7f080440 -> res/ei1.xml
- drawable_0x7f080441 -> res/dVS.xml
- drawable_0x7f080442 -> res/u3r.xml
- drawable_0x7f080443 -> res/goL.xml
- drawable_0x7f080444 -> res/ckb.xml
- drawable_0x7f080445 -> res/ZKn.xml
- drawable_0x7f080446 -> res/sEX.xml
- drawable_0x7f080447 -> res/UQm.xml
- drawable_0x7f080448 -> res/zU_.xml
- drawable_0x7f080449 -> res/gpu.xml
- drawable_0x7f08044a -> res/tq7.xml
- drawable_0x7f08044b -> res/lWn.xml
- drawable_0x7f08044c -> res/YDw.xml
- drawable_0x7f08044d -> res/kCi.xml
- drawable_0x7f08044e -> res/7vX.xml
- drawable_0x7f080450 -> res/aBE.xml
- drawable_0x7f080451 -> res/95j1.xml
- drawable_0x7f080452 -> res/HyU.xml
- drawable_0x7f080453 -> res/bbk.xml
- drawable_0x7f080456 -> res/D6E.xml
- drawable_0x7f080457 -> res/6OE.xml
- drawable_0x7f080458 -> res/6qJ.xml
- drawable_0x7f08045a -> res/nC7.xml
- drawable_0x7f08045b -> res/ruz.xml
- drawable_0x7f08045c -> res/FZe.xml
- drawable_0x7f08045d -> res/viG.xml
- drawable_0x7f08045e -> res/a6L.xml
- drawable_0x7f08045f -> res/8W2.xml
- drawable_0x7f080460 -> res/V6B.xml
- drawable_0x7f080461 -> res/wmO.xml
- drawable_0x7f080462 -> res/8IK.xml
- drawable_0x7f080463 -> res/lzD.xml
- drawable_0x7f080464 -> res/rdJ.xml
- drawable_0x7f080466 -> res/wg7.xml
- drawable_0x7f080467 -> res/wWv1.xml
- drawable_0x7f080468 -> res/wwo.xml
- drawable_0x7f080469 -> res/zzy.xml
- drawable_0x7f08046a -> res/B1c.xml
- drawable_0x7f08046b -> res/M-x.xml
- drawable_0x7f08046c -> res/Jh2.xml
- drawable_0x7f08046d -> res/2p5.xml
- drawable_0x7f08046e -> res/V-W.xml
- drawable_0x7f08046f -> res/VMt.xml
- drawable_0x7f080470 -> res/WDy.xml
- drawable_0x7f080472 -> res/s4x.xml
- drawable_0x7f080473 -> res/zQI.xml
- drawable_0x7f080474 -> res/wxc.xml
- drawable_0x7f080475 -> res/2dI.xml
- drawable_0x7f080476 -> res/EKm.xml
- drawable_0x7f080477 -> res/3Sj.xml
- drawable_0x7f080478 -> res/AGS.xml
- drawable_0x7f080479 -> res/bYQ.xml
- drawable_0x7f08047a -> res/cEK.xml
- drawable_0x7f08047b -> res/Skz.xml
- drawable_0x7f08047c -> res/PTK.xml
- drawable_0x7f08047d -> res/d1a.xml
- drawable_0x7f08047e -> res/vnu.xml
- drawable_0x7f08047f -> res/Co3.xml
- drawable_0x7f080480 -> res/QWx.xml
- drawable_0x7f080481 -> res/IEr.xml
- drawable_0x7f080482 -> res/mDO.xml
- drawable_0x7f080483 -> res/hjU.xml
- drawable_0x7f080484 -> res/hmp.xml
- drawable_0x7f080485 -> res/OzX.xml
- drawable_0x7f080486 -> res/_WO.xml
- drawable_0x7f080487 -> res/MYO.xml
- drawable_0x7f080489 -> res/JGC.xml
- drawable_0x7f08048b -> res/Su5.xml
- drawable_0x7f08048c -> res/9m-.xml
- drawable_0x7f08048d -> res/P3v.xml
- drawable_0x7f08048e -> res/UjL.xml
- drawable_0x7f080490 -> res/0I-.xml
- drawable_0x7f080491 -> res/VEX.xml
- drawable_0x7f080492 -> res/FOE.xml
- drawable_0x7f080493 -> res/oeP.xml
- drawable_0x7f080494 -> res/R6y.xml
- drawable_0x7f080495 -> res/f0P.xml
- drawable_0x7f080496 -> res/dbL.xml
- drawable_0x7f080497 -> res/P0_.xml
- drawable_0x7f080498 -> res/SKI.xml
- drawable_0x7f080499 -> res/twB.xml
- drawable_0x7f08049a -> res/IXL.xml
- drawable_0x7f08049b -> res/ztp.xml
- drawable_0x7f08049d -> res/wA3.xml
- drawable_0x7f08049e -> res/leh.xml
- drawable_0x7f08049f -> res/X5r.xml
- drawable_0x7f0804a1 -> res/jwh.xml
- drawable_0x7f0804a2 -> res/oV_.xml
- drawable_0x7f0804a4 -> res/68N.xml
- drawable_0x7f0804a5 -> res/PG2.xml
- drawable_0x7f0804a6 -> res/6_r.xml
- drawable_0x7f0804a7 -> res/vIc.xml
- drawable_0x7f0804a8 -> res/Q60.xml
- drawable_0x7f0804a9 -> res/IxY.xml
- drawable_0x7f0804aa -> res/5Ma.xml
- drawable_0x7f0804ab -> res/wQL.xml
- drawable_0x7f0804ad -> res/aSn.xml
- drawable_0x7f0804af -> res/8ll.xml
- drawable_0x7f0804b0 -> res/pOU.xml
- drawable_0x7f0804b1 -> res/UNH.xml
- drawable_0x7f0804b3 -> res/lUc.xml
- drawable_0x7f0804b4 -> res/MaF.xml
- drawable_0x7f0804b5 -> res/iOC.xml
- drawable_0x7f0804b7 -> res/25e.xml
- drawable_0x7f0804b8 -> res/CLk.xml
- drawable_0x7f0804bc -> res/kdD.xml
- drawable_0x7f0804bd -> res/8Aw.xml
- drawable_0x7f0804be -> res/_-C.xml
- drawable_0x7f0804bf -> res/z7y.xml
- drawable_0x7f0804c0 -> res/Onx.xml
- drawable_0x7f0804c2 -> res/Khz1.xml
- drawable_0x7f0804c3 -> res/cIB.xml
- drawable_0x7f0804c4 -> res/xJG.xml
- drawable_0x7f0804c5 -> res/oek.xml
- drawable_0x7f0804c6 -> res/ish.xml
- drawable_0x7f0804c9 -> res/eJs.xml
- drawable_0x7f0804cb -> res/ox0.xml
- drawable_0x7f0804cc -> res/D8J.xml
- drawable_0x7f0804cd -> res/z6P.xml
- drawable_0x7f0804ce -> res/ywK1.xml
- drawable_0x7f0804cf -> res/vrF.xml
- drawable_0x7f0804d0 -> res/SRs.xml
- drawable_0x7f0804d1 -> res/yxY.xml
- drawable_0x7f0804d2 -> res/Ffr.xml
- drawable_0x7f0804d3 -> res/Xh1.xml
- drawable_0x7f0804d4 -> res/eZn.xml
- drawable_0x7f0804d5 -> res/QP6.xml
- drawable_0x7f0804d7 -> res/TI7.xml
- drawable_0x7f0804d8 -> res/qiI.xml
- drawable_0x7f0804da -> res/Q6G.xml
- drawable_0x7f0804db -> res/HKS.xml
- drawable_0x7f0804dc -> res/t_b.xml
- drawable_0x7f0804dd -> res/dHQ.xml
- drawable_0x7f0804de -> res/ZiU.xml
- drawable_0x7f0804df -> res/irg.xml
- drawable_0x7f0804e0 -> res/B8C.xml
- drawable_0x7f0804e2 -> res/zv-.xml
- drawable_0x7f0804e3 -> res/3uf.xml
- drawable_0x7f0804e4 -> res/C2Y1.xml
- drawable_0x7f0804e5 -> res/NTO.xml
- drawable_0x7f0804e6 -> res/nZR.xml
- drawable_0x7f0804e7 -> res/cqF.xml
- drawable_0x7f0804e8 -> res/b7S.xml
- drawable_0x7f0804e9 -> res/T2Q.xml
- drawable_0x7f0804ea -> res/V6O.xml
- drawable_0x7f0804eb -> res/rz_.xml
- drawable_0x7f0804ec -> res/zO1.xml
- drawable_0x7f0804ed -> res/8wN.xml
- drawable_0x7f0804ee -> res/dd9.xml
- drawable_0x7f0804f0 -> res/Pje.xml
- drawable_0x7f0804f1 -> res/F6a.xml
- drawable_0x7f0804f2 -> res/6qA.xml
- drawable_0x7f0804f3 -> res/vrb.xml
- drawable_0x7f0804f4 -> res/dcX.xml
- drawable_0x7f0804f5 -> res/YRM.xml
- drawable_0x7f0804f6 -> res/cEh.xml
- drawable_0x7f0804f7 -> res/CNd.xml
- drawable_0x7f0804f8 -> res/rBc.xml
- drawable_0x7f0804f9 -> res/Y8k.xml
- drawable_0x7f0804fa -> res/7IV1.xml
- drawable_0x7f0804fb -> res/CIy.xml
- drawable_0x7f0804fc -> res/xQH.xml
- drawable_0x7f0804fd -> res/MmB.xml
- drawable_0x7f0804fe -> res/hRV.xml
- drawable_0x7f0804ff -> res/v56.xml
- drawable_0x7f080501 -> res/TPr.xml
- drawable_0x7f080502 -> res/38h.xml
- drawable_0x7f080503 -> res/tcL.xml
- drawable_0x7f080504 -> res/C4R1.xml
- drawable_0x7f080505 -> res/JpV.xml
- drawable_0x7f080506 -> res/Ha7.xml
- drawable_0x7f080507 -> res/HbN.xml
- drawable_0x7f080508 -> res/q50.xml
- drawable_0x7f080509 -> res/zf3.xml
- drawable_0x7f08050a -> res/FJo.xml
- drawable_0x7f08050b -> res/aJw.xml
- drawable_0x7f08050c -> res/4aS.xml
- drawable_0x7f08050d -> res/1Y6.xml
- drawable_0x7f08050e -> res/5CC.xml
- drawable_0x7f08050f -> res/gHq.xml
- drawable_0x7f080510 -> res/vk4.xml
- drawable_0x7f080511 -> res/kKm.xml
- drawable_0x7f080512 -> res/gs4.xml
- drawable_0x7f080513 -> res/mmV.xml
- drawable_0x7f080514 -> res/DBH.xml
- drawable_0x7f080515 -> res/kiJ.xml
- drawable_0x7f080516 -> res/70O.xml
- drawable_0x7f080517 -> res/Qc0.xml
- drawable_0x7f080518 -> res/FiW.xml
- drawable_0x7f080519 -> res/wfK.xml
- drawable_0x7f08051a -> res/qal.xml
- drawable_0x7f08051b -> res/mQx.xml
- drawable_0x7f08051c -> res/Ot6.xml
- drawable_0x7f08051d -> res/ISy.xml
- drawable_0x7f08051e -> res/J5m.xml
- drawable_0x7f08051f -> res/sVH.xml
- drawable_0x7f080522 -> res/qyN.xml
- drawable_0x7f080523 -> res/BI6.xml
- drawable_0x7f080524 -> res/8Fc.xml
- drawable_0x7f080525 -> res/qTH.xml
- drawable_0x7f080526 -> res/NMW.xml
- drawable_0x7f080527 -> res/de_.xml
- drawable_0x7f080528 -> res/_EU.xml
- drawable_0x7f080529 -> res/Lyn.xml
- drawable_0x7f08052b -> res/BK6.xml
- drawable_0x7f08052c -> res/see.xml
- drawable_0x7f08052d -> res/OMc.xml
- drawable_0x7f08052e -> res/cHJ.xml
- drawable_0x7f08052f -> res/u62.xml
- drawable_0x7f080530 -> res/Y_1.xml
- drawable_0x7f080531 -> res/H0U.xml
- drawable_0x7f080532 -> res/RKx.xml
- drawable_0x7f080533 -> res/cWf.xml
- drawable_0x7f080534 -> res/2xk.xml
- drawable_0x7f080535 -> res/bP9.xml
- drawable_0x7f080536 -> res/sNK.xml
- drawable_0x7f08053e -> res/YGE.xml
- drawable_0x7f08053f -> res/d9P.xml
- drawable_0x7f08054d -> res/drawable/drawable_0x7f08054d.xml
- drawable_0x7f08054e -> res/HQr.xml
- drawable_0x7f08054f -> res/bpb.xml
- drawable_0x7f080554 -> res/PsP.xml
- drawable_0x7f080557 -> res/MbV.xml
- drawable_0x7f08055a -> res/3QO.xml
- drawable_0x7f08055b -> res/HDR.xml
- drawable_0x7f08055c -> res/veM.xml
- drawable_0x7f08055d -> res/qXv.xml
- drawable_0x7f08055e -> res/0SS.xml
- drawable_0x7f08055f -> res/JnU.xml
- drawable_0x7f080560 -> res/9gu.xml
- drawable_0x7f080564 -> res/06H.xml
- drawable_0x7f080568
- drawable_0x7f080571 -> res/XL7.xml
- drawable_0x7f080574
- drawable_0x7f080575
- drawable_0x7f080576
- drawable_0x7f080577
- drawable_0x7f080579 -> res/PN_.xml
- drawable_0x7f08057a -> res/K64.xml
- drawable_0x7f08057b -> res/-R6.xml
- drawable_0x7f08057c
- drawable_0x7f08057d -> res/RGS.xml
- drawable_0x7f080580
- drawable_0x7f080581 -> res/SI8.xml
- drawable_0x7f080582 -> res/fvB.xml
- drawable_0x7f080583 -> res/xvD.xml
- drawable_0x7f080584
- drawable_0x7f080585
- drawable_0x7f080586 -> res/IRu.xml
- drawable_0x7f080587 -> res/ddW1.xml
- drawable_0x7f080588 -> res/nX3.xml
- drawable_0x7f080589 -> res/qcQ.xml
- drawable_0x7f08058a -> res/hdL.xml
- drawable_0x7f08058b -> res/tjn.xml
- drawable_0x7f08058c -> res/Bw_.xml
- drawable_0x7f08058d -> res/-Qx.xml
- drawable_0x7f08058e -> res/4_A.xml
- drawable_0x7f08058f -> res/lGG.xml
- drawable_0x7f080590 -> res/NzV.xml
- drawable_0x7f080591 -> res/5fd.xml
- drawable_0x7f080592 -> res/GFA.xml
- drawable_0x7f080593 -> res/nE-.xml
- drawable_0x7f080594 -> res/006.xml
- drawable_0x7f080595 -> res/SkJ.xml
- drawable_0x7f080596 -> res/u1g.xml
- drawable_0x7f080597 -> res/R5G.xml
- drawable_0x7f080598 -> res/kYz.xml
- drawable_0x7f080599 -> res/wCN.xml
- drawable_0x7f08059a -> res/pkx.xml
- drawable_0x7f08059b -> res/KNn.xml
- drawable_0x7f08059c -> res/ZqN.xml
- drawable_0x7f08059d -> res/wmL.xml
- drawable_0x7f08059e -> res/WYj.xml
- drawable_0x7f08059f -> res/bcy.xml
- drawable_0x7f0805a0 -> res/Agr.xml
- drawable_0x7f0805a1 -> res/lZ0.xml
- drawable_0x7f0805a2 -> res/STw.xml
- drawable_0x7f0805a3 -> res/i3Q.xml
- drawable_0x7f0805a4 -> res/aZu.xml
- drawable_0x7f0805a5 -> res/zy2.xml
- drawable_0x7f0805a6 -> res/uAE.xml
- drawable_0x7f0805a7 -> res/mGn.xml
- drawable_0x7f0805a8 -> res/LdV.xml
- drawable_0x7f0805a9 -> res/3dG.xml
- drawable_0x7f0805aa -> res/OKW.xml
- drawable_0x7f0805ab -> res/kmq.xml
- drawable_0x7f0805ac -> res/9GH.xml
- drawable_0x7f0805ad -> res/868.xml
- drawable_0x7f0805ae -> res/Xz2.xml
- drawable_0x7f0805af -> res/uM7.xml
- drawable_0x7f0805b3 -> res/lzZ.xml
- drawable_0x7f0805b6 -> res/eeD.xml
- drawable_0x7f0805b7 -> res/fdn.xml
- drawable_0x7f0805b8 -> res/OsL.xml
- drawable_0x7f0805b9 -> res/c46.xml
- drawable_0x7f0805c0
- drawable_0x7f0805c1
- drawable_0x7f0805c2 -> res/ci6.xml
- drawable_0x7f0805c3 -> res/kH2.xml
- drawable_0x7f0805ca
- drawable_0x7f0805cb
- drawable_0x7f0805d0 -> res/2my.xml
- drawable_0x7f0805d1 -> res/17X.xml
- drawable_0x7f0805e4 -> res/kgR.xml
- drawable_0x7f0805e5 -> res/Ovd.xml
- drawable_0x7f0805e6 -> res/ZKj.xml
- drawable_0x7f0805e7 -> res/uL2.xml
- drawable_0x7f0805e9 -> res/hvW.xml
- drawable_0x7f0805ea -> res/8sP.xml
- drawable_0x7f0805eb -> res/5fW.xml
- drawable_0x7f0805ec -> res/qiZ.xml
- drawable_0x7f0805ef -> res/gKb.xml
- drawable_0x7f0805f0 -> res/Bne.xml
- drawable_0x7f0805f1 -> res/fWs.xml
- drawable_0x7f0805f2 -> res/dj8.xml
- drawable_0x7f0805f3 -> res/8yf.xml
- drawable_0x7f0805f4 -> res/iZB.xml
- drawable_0x7f0805f6 -> res/Wwp.webp
- drawable_0x7f0805fb -> res/hbj.xml
- drawable_0x7f0805fc -> res/c0P.xml
- drawable_0x7f0805fd -> res/ADn.xml
- drawable_0x7f0805ff -> res/VcD.xml
- drawable_0x7f080600 -> res/PYw1.xml
- drawable_0x7f080601 -> res/5Hq.xml
- drawable_0x7f080603 -> res/kTn.xml
- drawable_0x7f080604 -> res/11Q.xml
- drawable_0x7f080605 -> res/z9E.xml
- drawable_0x7f080606 -> res/psM.xml
- drawable_0x7f080607 -> res/W52.xml
- drawable_0x7f080608 -> res/rO2.xml
- drawable_0x7f080609 -> res/oL0.xml
- drawable_0x7f08060a -> res/1S7.xml
- drawable_0x7f08060b -> res/nMw.xml
- drawable_0x7f08060c -> res/n_W.xml
- drawable_0x7f08060d -> res/sLo.xml
- drawable_0x7f08060e -> res/_0h.xml
- drawable_0x7f08060f -> res/xT8.xml
- drawable_0x7f080610 -> res/qUA.xml
- drawable_0x7f080611 -> res/LTl.xml
- drawable_0x7f080612 -> res/dMs.xml
- drawable_0x7f080613 -> res/w2s.xml
- drawable_0x7f080614 -> res/CbF.xml
- drawable_0x7f080615 -> res/Obg.xml
- drawable_0x7f080616 -> res/JAF.xml
- drawable_0x7f080617 -> res/Oyh.xml
- drawable_0x7f080618 -> res/nYr.xml
- drawable_0x7f080619 -> res/Mgm.xml
- drawable_0x7f08061a -> res/N3g.xml
- drawable_0x7f08061b -> res/6hP.xml
- drawable_0x7f08061c -> res/ojy.xml
- drawable_0x7f08061d -> res/JEP.xml
- drawable_0x7f08061e -> res/DFw.xml
- drawable_0x7f08061f -> res/--N.xml
- drawable_0x7f080620 -> res/RGD.xml
- drawable_0x7f080621 -> res/DYV.xml
- drawable_0x7f080622 -> res/19U.xml
- drawable_0x7f080623 -> res/oTE.xml
- drawable_0x7f080624 -> res/PD0.xml
- drawable_0x7f080625 -> res/7eq.xml
- drawable_0x7f080626 -> res/hKL.xml
- drawable_0x7f080627 -> res/T5g.xml
- drawable_0x7f080628 -> res/bSf.xml
- drawable_0x7f080629 -> res/2Sd.xml
- drawable_0x7f08062a -> res/CtW.xml
- drawable_0x7f08062b -> res/Jap.xml
- drawable_0x7f08062c -> res/i_i.xml
- drawable_0x7f08062d -> res/sy0.xml
- drawable_0x7f08062e -> res/VmL.xml
- drawable_0x7f08062f -> res/dgn.xml
- drawable_0x7f080630 -> res/cP_.xml
- drawable_0x7f080631 -> res/h-I.xml
- drawable_0x7f080632 -> res/RlX.xml
- drawable_0x7f080633 -> res/PlP1.xml
- drawable_0x7f080634 -> res/tSS.xml
- drawable_0x7f080635 -> res/rdp.xml
- drawable_0x7f080636 -> res/OxO.xml
- drawable_0x7f080638 -> res/TRi.xml
- drawable_0x7f08063c -> res/K-A.xml
- drawable_0x7f08063d -> res/09x.xml
- drawable_0x7f08063e -> res/UIm.xml
- drawable_0x7f08063f -> res/KIS.xml
- drawable_0x7f080640 -> res/zNb.xml
- drawable_0x7f080641 -> res/1n6.xml
- drawable_0x7f080642 -> res/KKs.xml
- drawable_0x7f080643 -> res/M9i.xml
- drawable_0x7f080644 -> res/NpW.xml
- drawable_0x7f080645 -> res/q5M.xml
- drawable_0x7f080646 -> res/-Rf.xml
- drawable_0x7f080647 -> res/uoY.xml
- drawable_0x7f080648 -> res/Xp5.xml
- drawable_0x7f080649 -> res/x-4.xml
- drawable_0x7f08064a -> res/3h8.xml
- drawable_0x7f08064b -> res/bmC.xml
- drawable_0x7f08064d -> res/jqj.xml
- drawable_0x7f08064e -> res/Kru.xml
- drawable_0x7f08064f -> res/g3K.xml
- drawable_0x7f080651 -> res/4of.xml
- drawable_0x7f080652 -> res/khQ.xml
- drawable_0x7f080653 -> res/UPC.xml
- drawable_0x7f080660 -> res/CBG.xml
- drawable_0x7f080661 -> res/6EP.xml
- drawable_0x7f080662 -> res/uOJ.xml
- drawable_0x7f080664 -> res/sl4.xml
- drawable_0x7f080665 -> res/2FL.xml
- drawable_0x7f080666 -> res/G2_.xml
- drawable_0x7f080667 -> res/IdX.xml
- drawable_0x7f080668 -> res/sXm.xml
- drawable_0x7f080669 -> res/By_.xml
- drawable_0x7f08066a -> res/QNG.xml
- drawable_0x7f08066b -> res/k94.xml
- drawable_0x7f08066c -> res/7s4.xml
- drawable_0x7f08066d -> res/yTB.xml
- drawable_0x7f08066e -> res/oT3.xml
- drawable_0x7f08066f -> res/JDT.xml
- drawable_0x7f080670 -> res/w9K.xml
- drawable_0x7f080671 -> res/-BK.xml
- drawable_0x7f080672 -> res/27H.xml
- drawable_0x7f080673 -> res/PXX.xml
- drawable_0x7f080674 -> res/oaS.xml
- drawable_0x7f080675 -> res/JQh.xml
- drawable_0x7f080676 -> res/M2X.xml
- drawable_0x7f080677 -> res/D4w.xml
- drawable_0x7f080678 -> res/ccZ.xml
- drawable_0x7f08067d -> res/QDP.xml
- drawable_0x7f08067e -> res/SrN.xml
- drawable_0x7f08067f -> res/cAh.xml
- drawable_0x7f080680 -> res/RMu.xml
- drawable_0x7f080681 -> res/tpF.xml
- drawable_0x7f080682 -> res/V3-.xml
- drawable_0x7f080683 -> res/QZq.xml
- drawable_0x7f080684 -> res/tIk.xml
- drawable_0x7f080685 -> res/ejj.xml
- drawable_0x7f080686 -> res/-1y.xml
- drawable_0x7f080687 -> res/DGU.xml
- drawable_0x7f080688 -> res/I3p.xml
- drawable_0x7f080689 -> res/QNP.xml
- drawable_0x7f08068a -> res/e0W.xml
- drawable_0x7f08068b -> res/XzI.xml
- drawable_0x7f08068c -> res/bV2.xml
- drawable_0x7f08069c -> res/d03.xml
- drawable_0x7f08069d -> res/_fO.xml
- drawable_0x7f08069e -> res/gvR.xml
- drawable_0x7f08069f -> res/X4P.xml
- drawable_0x7f0806a0 -> res/3W5.xml
- drawable_0x7f0806a1 -> res/ZIP.xml
- drawable_0x7f0806a4 -> res/spN.xml
- drawable_0x7f0806a5 -> res/55C.xml
- drawable_0x7f0806a6 -> res/qWk.xml
- drawable_0x7f0806a7 -> res/dZe.xml
- drawable_0x7f0806a8 -> res/6i5.xml
- drawable_0x7f0806a9 -> res/Jux.xml
- drawable_0x7f0806ab -> res/uJV.xml
- drawable_0x7f0806ae -> res/Sks.xml
- drawable_0x7f0806af -> res/cvl.xml
- drawable_0x7f0806b0 -> res/CIf.xml
- drawable_0x7f0806b1 -> res/svM.xml
- drawable_0x7f0806b2 -> res/bll.xml
- drawable_0x7f0806b4 -> res/p36.xml
- drawable_0x7f0806b6 -> res/L5q.xml
- drawable_0x7f0806b7 -> res/xgy.xml
- drawable_0x7f0806b8 -> res/mAn.xml
- drawable_0x7f0806b9 -> res/lwf.xml
- drawable_0x7f0806bc -> res/WsJ.xml
- drawable_0x7f0806bf -> res/HqL.xml
- drawable_0x7f0806c0 -> res/vi-1.xml
- drawable_0x7f0806c4 -> res/V3_.xml
- drawable_0x7f0806c5 -> res/fRE.xml
- drawable_0x7f0806c6 -> res/BVL.xml
- drawable_0x7f0806c7 -> res/GCW.xml
- drawable_0x7f0806c8 -> res/gBZ.xml
- drawable_0x7f0806c9 -> res/sNn.xml
- drawable_0x7f0806ca -> res/V-Z.xml
- drawable_0x7f0806cb -> res/Y3P.xml
- drawable_0x7f0806cd -> res/q8i.xml
- drawable_0x7f0806cf -> res/67b.xml
- drawable_0x7f0806d0 -> res/WcQ.xml
- drawable_0x7f0806d2 -> res/FSt.xml
- drawable_0x7f0806d4 -> res/Djm.xml
- drawable_0x7f0806d5 -> res/apk.xml
- drawable_0x7f0806d7 -> res/sVb.xml
- drawable_0x7f0806d8 -> res/PbH.xml
- drawable_0x7f0806d9 -> res/gnf.xml
- drawable_0x7f0806dc -> res/4Qs.xml
- drawable_0x7f0806dd -> res/iOQ.xml
- drawable_0x7f0806e2 -> res/fJD1.xml
- drawable_0x7f0806e3 -> res/ML4.xml
- drawable_0x7f0806e4 -> res/rCz.xml
- drawable_0x7f0806e5 -> res/DvX.xml
- drawable_0x7f0806e6 -> res/QPz.xml
- drawable_0x7f0806e8 -> res/BbL.xml
- drawable_0x7f0806e9 -> res/DTR.xml
- drawable_0x7f0806ea -> res/jgE.xml
- drawable_0x7f0806ee -> res/CnI.xml
- drawable_0x7f0806ef -> res/1ZI.xml
- drawable_0x7f0806f0 -> res/ca2.xml
- drawable_0x7f0806f1 -> res/Y7Y.xml
- drawable_0x7f0806f2 -> res/ZHq.xml
- drawable_0x7f0806f3 -> res/LKH.xml
- drawable_0x7f0806f4 -> res/xgr.xml
- drawable_0x7f0806f5 -> res/Bu0.xml
- drawable_0x7f0806f6 -> res/lV2.xml
- drawable_0x7f0806f7 -> res/enI.xml
- drawable_0x7f0806f8 -> res/Nkv.xml
- drawable_0x7f0806fa -> res/eqQ.xml
- drawable_0x7f0806fb -> res/B8n.xml
- drawable_0x7f0806fc -> res/YDW.xml
- drawable_0x7f0806fd -> res/p2Q.xml
- drawable_0x7f0806ff -> res/Xj9.xml
- drawable_0x7f080700 -> res/bsi.xml
- drawable_0x7f080701 -> res/x0G.xml
- drawable_0x7f080702 -> res/yMT1.xml
- drawable_0x7f080703 -> res/LOH.xml
- drawable_0x7f080704 -> res/TYW.xml
- drawable_0x7f080705 -> res/IaB.xml
- drawable_0x7f080707 -> res/_rJ.xml
- drawable_0x7f080708 -> res/UER1.xml
- drawable_0x7f080709 -> res/Bjp.xml
- drawable_0x7f08070a -> res/S88.xml
- drawable_0x7f08070b -> res/UeU.xml
- drawable_0x7f08070c -> res/hI8.xml
- drawable_0x7f08070d -> res/FOa.xml
- drawable_0x7f08070e -> res/syi.xml
- drawable_0x7f08070f -> res/c_8.xml
- drawable_0x7f080710 -> res/FPn.xml
- drawable_0x7f080711 -> res/kec.xml
- drawable_0x7f080712 -> res/eyE.xml
- drawable_0x7f080713 -> res/TS_.xml
- drawable_0x7f080714 -> res/KNZ.xml
- drawable_0x7f080715 -> res/wiV.xml
- drawable_0x7f080716 -> res/a5u.xml
- drawable_0x7f080717 -> res/lVx.xml
- drawable_0x7f080718 -> res/1kC.xml
- drawable_0x7f080719 -> res/V9P.xml
- drawable_0x7f08071d -> res/UFq.xml
- drawable_0x7f08071e -> res/Q0j.xml
- drawable_0x7f080723 -> res/08c.xml
- drawable_0x7f080724 -> res/QKN.xml
- drawable_0x7f080725 -> res/nnT.xml
- drawable_0x7f080726 -> res/fgm.xml
- drawable_0x7f080728 -> res/LUX.xml
- drawable_0x7f080733 -> res/dVz.xml
- drawable_0x7f080735 -> res/PVs.xml
- drawable_0x7f080736 -> res/muH.xml
- drawable_0x7f080737 -> res/sEx.xml
- drawable_0x7f080739 -> res/7-0.xml
- drawable_0x7f08073a -> res/yug.xml
- drawable_0x7f08074a -> res/S7W.xml
- drawable_0x7f080751 -> res/VCQ.xml
- drawable_0x7f080752 -> res/OII.xml
- drawable_0x7f080753 -> res/Ylr.xml
- drawable_0x7f080754 -> res/nEW1.xml
- drawable_0x7f080755 -> res/Ok9.jpg
- drawable_0x7f080759 -> res/u2H.xml
- drawable_0x7f08075a -> res/T4N.xml
- drawable_0x7f08075b -> res/hn9.xml
- drawable_0x7f08075c -> res/yT7.xml
- drawable_0x7f08075d -> res/djL.xml
- drawable_0x7f08075e -> res/X5P.xml
- drawable_0x7f080761 -> res/U7B.xml
- drawable_0x7f080762 -> res/zAz.xml
- drawable_0x7f080763 -> res/ipL.xml
- drawable_0x7f080764 -> res/tun.xml
- drawable_0x7f080766 -> res/we9.xml
- drawable_0x7f080767 -> res/_Gk.xml
- drawable_0x7f080768 -> res/NMZ.xml
- drawable_0x7f080769 -> res/3Fn.xml
- drawable_0x7f08076a -> res/y8F.xml
- drawable_0x7f08076b -> res/DYU.xml
- drawable_0x7f08076c -> res/CLC.xml
- drawable_0x7f08076d -> res/Kgk.xml
- drawable_0x7f08076f -> res/lbk.xml
- drawable_0x7f080770 -> res/pkz.xml
- drawable_0x7f080771 -> res/305.xml
- drawable_0x7f080772 -> res/ZKb.xml
- drawable_0x7f080773 -> res/Rx5.xml
- drawable_0x7f080774 -> res/uPB.xml
- drawable_0x7f080775 -> res/3fb.xml
- drawable_0x7f080776 -> res/Jjr.xml
- drawable_0x7f080777 -> res/iC7.xml
- drawable_0x7f080778 -> res/Dlm.xml
- drawable_0x7f080779 -> res/fCZ.xml
- drawable_0x7f08077a -> res/aR6.xml
- drawable_0x7f08077b -> res/0g3.xml
- drawable_0x7f08077c -> res/03B.xml
- drawable_0x7f08077d -> res/35D.xml
- drawable_0x7f08077e -> res/vtc.xml
- drawable_0x7f08077f -> res/Udr.xml
- drawable_0x7f080780 -> res/sbV.xml
- drawable_0x7f080781 -> res/qg0.xml
- drawable_0x7f080782 -> res/3Mp.xml
- drawable_0x7f080783 -> res/xAa.xml
- drawable_0x7f080784 -> res/vUz1.xml
- drawable_0x7f080785 -> res/s-p.xml
- ic_pixelboard_updates -> res/drawable/ic_pixelboard_updates.xml
- ic_gemini_sparkle -> res/drawable/ic_gemini_sparkle.xml
- drawable_0x7f0801e4 -> res/5Dk.9.png
- drawable_0x7f0801e9 -> res/6tg.png
- drawable_0x7f0801ea -> res/dYM.png
- drawable_0x7f0801ef -> res/7iE.png
- drawable_0x7f0801f0 -> res/RV0.png
- drawable_0x7f0801f1 -> res/h75.9.png
- drawable_0x7f0801f2 -> res/G29.9.png
- drawable_0x7f0801f5 -> res/sgl.9.png
- drawable_0x7f0801fc -> res/WhA.png
- drawable_0x7f080209 -> res/ejd.9.png
- drawable_0x7f08020a -> res/bXe.9.png
- drawable_0x7f08020b -> res/hhV.9.png
- drawable_0x7f08020c -> res/v4k.9.png
- drawable_0x7f08020d -> res/tU0.9.png
- drawable_0x7f080210 -> res/evJ.9.png
- drawable_0x7f080211 -> res/ZNQ.9.png
- drawable_0x7f080214 -> res/Pal.9.png
- drawable_0x7f080215 -> res/rjI.9.png
- drawable_0x7f080219 -> res/4kk.png
- drawable_0x7f08021a -> res/Wzh.png
- drawable_0x7f08021b -> res/ly0.png
- drawable_0x7f08021c -> res/gtS.9.png
- drawable_0x7f08021d -> res/ujo.9.png
- drawable_0x7f080221 -> res/7It.9.png
- drawable_0x7f080226 -> res/iRh.9.png
- drawable_0x7f080228 -> res/BGS.9.png
- drawable_0x7f08022a -> res/te1.png
- drawable_0x7f08022b -> res/5U-.png
- drawable_0x7f08022c -> res/2PF.png
- drawable_0x7f08022d -> res/YwO.9.png
- drawable_0x7f08022e -> res/9Xj.9.png
- drawable_0x7f08022f -> res/DLp.9.png
- drawable_0x7f080230 -> res/9nv.9.png
- drawable_0x7f08037c -> res/wUc.png
- drawable_0x7f08037e -> res/Tzl.png
- drawable_0x7f08037f -> res/Hxk.png
- drawable_0x7f080380 -> res/ZIo.png
- drawable_0x7f080520 -> res/Vbh.webp
- drawable_0x7f080521 -> res/zeC.webp
- drawable_0x7f080542 -> res/TE1.webp
- drawable_0x7f080543 -> res/XCu.webp
- drawable_0x7f080544 -> res/2r7.webp
- drawable_0x7f080545 -> res/pQe.webp
- drawable_0x7f080546 -> res/E7h.webp
- drawable_0x7f080547 -> res/bb5.png
- drawable_0x7f080548 -> res/qbm.png
- drawable_0x7f080549 -> res/ai7.png
- drawable_0x7f08054a -> res/FGs.webp
- drawable_0x7f08054b -> res/DO_.webp
- drawable_0x7f08054c -> res/oq2.webp
- drawable_0x7f08054d -> res/sYo.webp
- drawable_0x7f080556 -> res/HXg.webp
- drawable_0x7f080565 -> res/hOk.png
- drawable_0x7f080566 -> res/Dbg.png
- drawable_0x7f080567 -> res/7Br.webp
- drawable_0x7f080569 -> res/OYv.webp
- drawable_0x7f08056a -> res/Gw_.webp
- drawable_0x7f08056b -> res/Xtz.webp
- drawable_0x7f08056c -> res/x-a.webp
- drawable_0x7f08056d -> res/MSs.webp
- drawable_0x7f08056e -> res/MdK.webp
- drawable_0x7f08056f -> res/u43.webp
- drawable_0x7f080570 -> res/epV.webp
- drawable_0x7f080572 -> res/qNx.webp
- drawable_0x7f080573 -> res/1nU.webp
- drawable_0x7f080578 -> res/zbi.webp
- drawable_0x7f08057e -> res/IUK.webp
- drawable_0x7f0805b0 -> res/ldf.png
- drawable_0x7f0805b1 -> res/jIi.png
- drawable_0x7f0805b2 -> res/gp-.png
- drawable_0x7f0805b4 -> res/2lq.png
- drawable_0x7f0805b5 -> res/Tt8.png
- drawable_0x7f0805ba -> res/UvU.png
- drawable_0x7f0805bb -> res/oT8.webp
- drawable_0x7f0805bc -> res/ver.webp
- drawable_0x7f0805bd -> res/ohV.webp
- drawable_0x7f0805be -> res/iL5.webp
- drawable_0x7f0805bf -> res/Rt_.webp
- drawable_0x7f0805cc -> res/Unh.webp
- drawable_0x7f0805cd -> res/nyE.webp
- drawable_0x7f0805ce -> res/P7U.webp
- drawable_0x7f0805cf -> res/cy5.webp
- drawable_0x7f0805d2 -> res/ZUb.webp
- drawable_0x7f0805d3 -> res/JTB.webp
- drawable_0x7f0805d4 -> res/U9q.webp
- drawable_0x7f0805d5 -> res/deD.webp
- drawable_0x7f0805d6 -> res/evq.webp
- drawable_0x7f0805d7 -> res/hE7.webp
- drawable_0x7f0805d8 -> res/5x7.webp
- drawable_0x7f0805d9 -> res/UGG.webp
- drawable_0x7f0805da -> res/v-p.webp
- drawable_0x7f0805db -> res/sgH.webp
- drawable_0x7f0805dc -> res/l6W.webp
- drawable_0x7f0805dd -> res/ZsE.webp
- drawable_0x7f0805de -> res/eOm.webp
- drawable_0x7f0805df -> res/qjR.webp
- drawable_0x7f0805e0 -> res/lWL.webp
- drawable_0x7f0805e1 -> res/HXl.webp
- drawable_0x7f0805f5 -> res/MCZ.webp
- drawable_0x7f0805f7 -> res/yCY.webp
- drawable_0x7f0805f8 -> res/7MP.webp
- drawable_0x7f0805f9 -> res/qVT.webp
- drawable_0x7f0805fe -> res/cKC.webp
- drawable_0x7f080602 -> res/ejf.webp
- drawable_0x7f0806a3 -> res/YsU.png
- drawable_0x7f0806cc -> res/ns_.png
- drawable_0x7f0806fe -> res/Tks.png
- drawable_0x7f0806a7 -> res/TQs.xml
- drawable_0x7f080717 -> res/V_f.xml
- drawable_0x7f080221 -> res/mmw.9.png
- drawable_0x7f080221 -> res/eTZ.9.png
- drawable_0x7f080221 -> res/z98.9.png
- drawable_0x7f080221 -> res/7od.9.png
- drawable_0x7f080221 -> res/wLL.9.png
- drawable_0x7f0801e4 -> res/0cZ.9.png
- drawable_0x7f0801e9 -> res/w_V.png
- drawable_0x7f0801ea -> res/tSN.png
- drawable_0x7f0801ef -> res/zEr.png
- drawable_0x7f0801f0 -> res/eRv.png
- drawable_0x7f0801f1 -> res/ut7.9.png
- drawable_0x7f0801f2 -> res/fMc.9.png
- drawable_0x7f0801f5 -> res/K_h.9.png
- drawable_0x7f0801fc -> res/_qt.png
- drawable_0x7f080209 -> res/hZl.9.png
- drawable_0x7f08020a -> res/UEu.9.png
- drawable_0x7f08020b -> res/SVj.9.png
- drawable_0x7f08020c -> res/Pg8.9.png
- drawable_0x7f08020d -> res/8ha.9.png
- drawable_0x7f080210 -> res/pyy.9.png
- drawable_0x7f080211 -> res/W48.9.png
- drawable_0x7f080214 -> res/33x.9.png
- drawable_0x7f080215 -> res/NkI.9.png
- drawable_0x7f080219 -> res/BM2.png
- drawable_0x7f08021a -> res/2dI.png
- drawable_0x7f08021b -> res/qpl.png
- drawable_0x7f08021c -> res/YGb.9.png
- drawable_0x7f08021d -> res/xRU.9.png
- drawable_0x7f080221 -> res/TjC.9.png
- drawable_0x7f080226 -> res/ygK.9.png
- drawable_0x7f080228 -> res/i6F.9.png
- drawable_0x7f08022a -> res/H-I.png
- drawable_0x7f08022b -> res/EPI.png
- drawable_0x7f08022c -> res/xHp.png
- drawable_0x7f08022d -> res/vzR.9.png
- drawable_0x7f08022e -> res/D_t.9.png
- drawable_0x7f08022f -> res/SuS.9.png
- drawable_0x7f080230 -> res/psu.9.png
- drawable_0x7f08037c -> res/pNI.png
- drawable_0x7f08037e -> res/pBZ.png
- drawable_0x7f08037f -> res/VGJ.png
- drawable_0x7f080556 -> res/oFy.webp
- drawable_0x7f080567 -> res/CR2.webp
- drawable_0x7f0805f9 -> res/0Mt.webp
- drawable_0x7f0805fe -> res/mDL.webp
- drawable_0x7f0806a3 -> res/a8F.png
- drawable_0x7f0806cc -> res/-5N.png
- drawable_0x7f0806fe -> res/GNa.png
- drawable_0x7f0805f6 -> res/vMq.webp
- drawable_0x7f0802b6 -> res/XcY.webp
- drawable_0x7f080572 -> res/K5t.webp
- drawable_0x7f080572 -> res/_Cv.webp
- drawable_0x7f080572 -> res/mxH.webp
- drawable_0x7f08063e -> res/nIx.xml
- drawable_0x7f080640 -> res/GEA.xml
- drawable_0x7f080738 -> res/cJK.xml
- drawable_0x7f08073b -> res/gAX.xml
- drawable_0x7f08074b -> res/Vyq.xml
- drawable_0x7f08074c -> res/3Ox.xml
- drawable_0x7f08074d -> res/lCw.xml
- drawable_0x7f08074e -> res/xgh.xml
- drawable_0x7f08074f -> res/Xdv.xml
- drawable_0x7f080750 -> res/PrL.xml
- drawable_0x7f08071b -> res/oT01.xml
- drawable_0x7f080749 -> res/IZo.xml
- drawable_0x7f080750 -> res/sYs.xml
- drawable_0x7f08071a -> res/nEC.xml
- drawable_0x7f08071b -> res/6nV.xml
- drawable_0x7f08071d -> res/D8S.xml
- drawable_0x7f08071e -> res/bTh.xml
- drawable_0x7f08071f -> res/XHD.xml
- drawable_0x7f080721 -> res/3pM.xml
- drawable_0x7f08072e -> res/KVZ.xml
- drawable_0x7f08072f -> res/GES.xml
- drawable_0x7f080731 -> res/K83.xml
- drawable_0x7f080732 -> res/_rc.xml
- drawable_0x7f080738 -> res/t6X.xml
- drawable_0x7f08073b -> res/g5_.xml
- drawable_0x7f08073c -> res/8z4.xml
- drawable_0x7f08073d -> res/nkx.xml
- drawable_0x7f08073f -> res/Cff.xml
- drawable_0x7f080740 -> res/ynu.xml
- drawable_0x7f080742 -> res/WZ5.xml
- drawable_0x7f080744 -> res/n0o.xml
- drawable_0x7f080745 -> res/Ftd.xml
- drawable_0x7f080747 -> res/lMg.xml
- drawable_0x7f080749 -> res/U2v.xml
- drawable_0x7f08074a -> res/hOG.xml
- drawable_0x7f0801f7 -> res/7Nv.xml
- drawable_0x7f0801e4 -> res/JJc.9.png
- drawable_0x7f0801e9 -> res/-B9.png
- drawable_0x7f0801ea -> res/d3e.png
- drawable_0x7f0801ef -> res/o_c.png
- drawable_0x7f0801f0 -> res/Thx.png
- drawable_0x7f0801f1 -> res/io7.9.png
- drawable_0x7f0801f2 -> res/1JK.9.png
- drawable_0x7f0801f5 -> res/BLb.9.png
- drawable_0x7f0801fc -> res/iOt.png
- drawable_0x7f080209 -> res/jSZ.9.png
- drawable_0x7f08020a -> res/CKS.9.png
- drawable_0x7f08020b -> res/42p.9.png
- drawable_0x7f08020c -> res/0x8.9.png
- drawable_0x7f08020d -> res/Ytq.9.png
- drawable_0x7f080210 -> res/jS-.9.png
- drawable_0x7f080211 -> res/65N.9.png
- drawable_0x7f080214 -> res/uLY.9.png
- drawable_0x7f080215 -> res/IXv.9.png
- drawable_0x7f080219 -> res/m0K.png
- drawable_0x7f08021a -> res/dW-.png
- drawable_0x7f08021b -> res/arF.png
- drawable_0x7f08021c -> res/kJJ.9.png
- drawable_0x7f08021d -> res/tZh.9.png
- drawable_0x7f080221 -> res/aUy.9.png
- drawable_0x7f080226 -> res/KH3.9.png
- drawable_0x7f080228 -> res/lPz.9.png
- drawable_0x7f08022a -> res/Wr0.png
- drawable_0x7f08022b -> res/g-p.png
- drawable_0x7f08022c -> res/-NY.png
- drawable_0x7f08022d -> res/QJr.9.png
- drawable_0x7f08022e -> res/9NG.9.png
- drawable_0x7f08022f -> res/yHJ.9.png
- drawable_0x7f080230 -> res/NZ3.9.png
- drawable_0x7f08037c -> res/u01.png
- drawable_0x7f08037e -> res/MdO.png
- drawable_0x7f08037f -> res/KQg.png
- drawable_0x7f080380 -> res/iQj.png
- drawable_0x7f080520 -> res/59B.webp
- drawable_0x7f080521 -> res/IQq.webp
- drawable_0x7f080542 -> res/5HX.webp
- drawable_0x7f080543 -> res/gGE.webp
- drawable_0x7f080544 -> res/STy.webp
- drawable_0x7f080545 -> res/cGO.webp
- drawable_0x7f080546 -> res/3Tt.webp
- drawable_0x7f080547 -> res/ck4.png
- drawable_0x7f080548 -> res/71S.png
- drawable_0x7f080549 -> res/0z9.png
- drawable_0x7f08054a -> res/BcE.webp
- drawable_0x7f08054b -> res/6_t.webp
- drawable_0x7f08054c -> res/JiX.webp
- drawable_0x7f08054d -> res/OU_.webp
- drawable_0x7f080555 -> res/SHI.webp
- drawable_0x7f080556 -> res/9xi.webp
- drawable_0x7f080565 -> res/zAJ.png
- drawable_0x7f080566 -> res/uO7.png
- drawable_0x7f080567 -> res/dBF.webp
- drawable_0x7f080569 -> res/XVg.webp
- drawable_0x7f08056a -> res/bo8.webp
- drawable_0x7f08056b -> res/ES6.webp
- drawable_0x7f08056c -> res/B7k.webp
- drawable_0x7f08056d -> res/1ay.webp
- drawable_0x7f08056e -> res/6FA.webp
- drawable_0x7f08056f -> res/7-i.webp
- drawable_0x7f080570 -> res/PvA.webp
- drawable_0x7f080572 -> res/KWq.webp
- drawable_0x7f080573 -> res/W5C.webp
- drawable_0x7f080578 -> res/S4H.webp
- drawable_0x7f08057e -> res/sYu.webp
- drawable_0x7f0805b0 -> res/aLG.png
- drawable_0x7f0805b1 -> res/0cs.png
- drawable_0x7f0805b2 -> res/6JA.png
- drawable_0x7f0805b4 -> res/0MX.png
- drawable_0x7f0805b5 -> res/ECP.png
- drawable_0x7f0805ba -> res/8Zv.png
- drawable_0x7f0805bb -> res/_3R.webp
- drawable_0x7f0805bc -> res/Y1L.webp
- drawable_0x7f0805bd -> res/xem.webp
- drawable_0x7f0805be -> res/ncH.webp
- drawable_0x7f0805bf -> res/_gP.webp
- drawable_0x7f0805c4 -> res/fJu.webp
- drawable_0x7f0805c5 -> res/ZrU.webp
- drawable_0x7f0805c6 -> res/Uiz.webp
- drawable_0x7f0805c7 -> res/Sal.webp
- drawable_0x7f0805c8 -> res/SWy.webp
- drawable_0x7f0805c9 -> res/fCt.webp
- drawable_0x7f0805cc -> res/InQ.webp
- drawable_0x7f0805cd -> res/34z.webp
- drawable_0x7f0805ce -> res/HTT.webp
- drawable_0x7f0805cf -> res/Zuf.webp
- drawable_0x7f0805d2 -> res/doN.webp
- drawable_0x7f0805d3 -> res/29-.webp
- drawable_0x7f0805d4 -> res/mK9.webp
- drawable_0x7f0805d5 -> res/iXq.webp
- drawable_0x7f0805d6 -> res/PPv.webp
- drawable_0x7f0805d7 -> res/l6m.webp
- drawable_0x7f0805d8 -> res/ZsT.webp
- drawable_0x7f0805d9 -> res/GQD.webp
- drawable_0x7f0805da -> res/eLa.webp
- drawable_0x7f0805db -> res/e2_.webp
- drawable_0x7f0805dc -> res/IQS.webp
- drawable_0x7f0805dd -> res/X-X.webp
- drawable_0x7f0805de -> res/Fj6.webp
- drawable_0x7f0805df -> res/9o6.webp
- drawable_0x7f0805e0 -> res/IKi.webp
- drawable_0x7f0805e1 -> res/PIr.webp
- drawable_0x7f0805f5 -> res/OCJ.webp
- drawable_0x7f0805f7 -> res/Cz1.webp
- drawable_0x7f0805f8 -> res/UWP.webp
- drawable_0x7f0805f9 -> res/J52.webp
- drawable_0x7f0805fe -> res/ujg.webp
- drawable_0x7f080602 -> res/ae0.webp
- drawable_0x7f0806a3 -> res/qg2.png
- drawable_0x7f0806cc -> res/-Qo.png
- drawable_0x7f0806fe -> res/iDB.png
- drawable_0x7f080765 -> res/A9o.webp
- drawable_0x7f0801e4 -> res/opy.9.png
- drawable_0x7f0801e9 -> res/FWy.png
- drawable_0x7f0801ea -> res/9zF.png
- drawable_0x7f0801ef -> res/GfA.png
- drawable_0x7f0801f0 -> res/nf7.png
- drawable_0x7f0801f1 -> res/zVW.9.png
- drawable_0x7f0801f2 -> res/qDp.9.png
- drawable_0x7f0801f5 -> res/gj2.9.png
- drawable_0x7f0801fc -> res/kp-.png
- drawable_0x7f080209 -> res/1e9.9.png
- drawable_0x7f08020a -> res/s3O.9.png
- drawable_0x7f08020b -> res/X3M.9.png
- drawable_0x7f08020c -> res/Y7y.9.png
- drawable_0x7f08020d -> res/x3E.9.png
- drawable_0x7f080210 -> res/o9y.9.png
- drawable_0x7f080211 -> res/3u9.9.png
- drawable_0x7f080214 -> res/Lia.9.png
- drawable_0x7f080215 -> res/1If.9.png
- drawable_0x7f080219 -> res/NGs.png
- drawable_0x7f08021a -> res/s0a.png
- drawable_0x7f08021b -> res/49h.png
- drawable_0x7f08021c -> res/62z.9.png
- drawable_0x7f08021d -> res/nIJ.9.png
- drawable_0x7f080221 -> res/gZc.9.png
- drawable_0x7f080226 -> res/d56.9.png
- drawable_0x7f080228 -> res/uu2.9.png
- drawable_0x7f08022a -> res/Z85.png
- drawable_0x7f08022b -> res/jWx.png
- drawable_0x7f08022c -> res/URI.png
- drawable_0x7f08022d -> res/Noy.9.png
- drawable_0x7f08022e -> res/EA2.9.png
- drawable_0x7f08022f -> res/X4d.9.png
- drawable_0x7f080230 -> res/yYT.9.png
- drawable_0x7f08037c -> res/JO3.png
- drawable_0x7f08037e -> res/R71.png
- drawable_0x7f08037f -> res/glA.png
- drawable_0x7f080520 -> res/JjT.webp
- drawable_0x7f080521 -> res/WaJ.webp
- drawable_0x7f080542 -> res/1PP.webp
- drawable_0x7f080543 -> res/4wd.webp
- drawable_0x7f080544 -> res/ena.webp
- drawable_0x7f080545 -> res/IYz.webp
- drawable_0x7f080546 -> res/zav.webp
- drawable_0x7f080547 -> res/271.png
- drawable_0x7f080548 -> res/k0w.png
- drawable_0x7f080549 -> res/K_M.png
- drawable_0x7f08054a -> res/BYm.webp
- drawable_0x7f08054b -> res/QPs.webp
- drawable_0x7f08054c -> res/7Ib.webp
- drawable_0x7f08054d -> res/d2v.webp
- drawable_0x7f080556 -> res/6tz.webp
- drawable_0x7f080558 -> res/14U.webp
- drawable_0x7f080559 -> res/rhN.webp
- drawable_0x7f080565 -> res/BOH.png
- drawable_0x7f080566 -> res/rUZ.png
- drawable_0x7f080567 -> res/L0S.webp
- drawable_0x7f080569 -> res/fLo.webp
- drawable_0x7f08056a -> res/qrn.webp
- drawable_0x7f08056b -> res/Nvw.webp
- drawable_0x7f08056c -> res/aO5.webp
- drawable_0x7f08056d -> res/BnN.webp
- drawable_0x7f08056e -> res/FNl.webp
- drawable_0x7f08056f -> res/Fhs.webp
- drawable_0x7f080570 -> res/TEv.webp
- drawable_0x7f080572 -> res/-v_.webp
- drawable_0x7f080573 -> res/_4l.webp
- drawable_0x7f080578 -> res/Aq_.webp
- drawable_0x7f08057e -> res/VMO.webp
- drawable_0x7f0805b0 -> res/iCV.png
- drawable_0x7f0805b1 -> res/J_p.png
- drawable_0x7f0805b2 -> res/TEu.png
- drawable_0x7f0805b4 -> res/1GF.png
- drawable_0x7f0805b5 -> res/NWS.png
- drawable_0x7f0805ba -> res/94H.png
- drawable_0x7f0805bb -> res/1fe.webp
- drawable_0x7f0805bc -> res/91l.webp
- drawable_0x7f0805bd -> res/eMK.webp
- drawable_0x7f0805be -> res/Zr-.webp
- drawable_0x7f0805bf -> res/ACT.webp
- drawable_0x7f0805c4 -> res/lbx.webp
- drawable_0x7f0805c5 -> res/g0j.webp
- drawable_0x7f0805c6 -> res/C8N.webp
- drawable_0x7f0805c7 -> res/TE3.webp
- drawable_0x7f0805c8 -> res/ghh.webp
- drawable_0x7f0805c9 -> res/1Wf.webp
- drawable_0x7f0805cc -> res/nSu.webp
- drawable_0x7f0805cd -> res/Myo.webp
- drawable_0x7f0805ce -> res/heC.webp
- drawable_0x7f0805cf -> res/wwa.webp
- drawable_0x7f0805d2 -> res/GYm.webp
- drawable_0x7f0805d3 -> res/nVX.webp
- drawable_0x7f0805d4 -> res/2Gv.webp
- drawable_0x7f0805d5 -> res/Uic.webp
- drawable_0x7f0805d6 -> res/MUl.webp
- drawable_0x7f0805d7 -> res/ERa.webp
- drawable_0x7f0805d8 -> res/pYB.webp
- drawable_0x7f0805d9 -> res/sIq.webp
- drawable_0x7f0805da -> res/5_5.webp
- drawable_0x7f0805db -> res/nmi.webp
- drawable_0x7f0805dc -> res/YQE.webp
- drawable_0x7f0805dd -> res/XrM.webp
- drawable_0x7f0805de -> res/QBm.webp
- drawable_0x7f0805df -> res/GJx.webp
- drawable_0x7f0805e0 -> res/uNd.webp
- drawable_0x7f0805e1 -> res/eGa.webp
- drawable_0x7f0805f5 -> res/gRY.webp
- drawable_0x7f0805f7 -> res/akw.webp
- drawable_0x7f0805f8 -> res/vYZ.webp
- drawable_0x7f0805f9 -> res/not.webp
- drawable_0x7f0805fe -> res/hLk.webp
- drawable_0x7f080602 -> res/ctj.webp
- drawable_0x7f0806a3 -> res/yJ8.png
- drawable_0x7f0806cc -> res/4Cv.png
- drawable_0x7f0806fe -> res/86Q.png
- drawable_0x7f0801e9 -> res/pk9.png
- drawable_0x7f0801ea -> res/tGL.png
- drawable_0x7f0801ef -> res/j4u.png
- drawable_0x7f0801f0 -> res/8hL.png
- drawable_0x7f0801f1 -> res/NAx.9.png
- drawable_0x7f0801f2 -> res/MFp.9.png
- drawable_0x7f08021a -> res/KMr.png
- drawable_0x7f08021b -> res/Pbs.png
- drawable_0x7f080221 -> res/7Cu.9.png
- drawable_0x7f080226 -> res/7_t.9.png
- drawable_0x7f080228 -> res/GtE.9.png
- drawable_0x7f08022a -> res/u3N.png
- drawable_0x7f08022c -> res/MQE.png
- drawable_0x7f08037c -> res/ZDJ.png
- drawable_0x7f08037e -> res/8wm.png
- drawable_0x7f08037f -> res/up5.png
- drawable_0x7f080542 -> res/H9F.webp
- drawable_0x7f080543 -> res/JwZ.webp
- drawable_0x7f080544 -> res/ANo.webp
- drawable_0x7f080546 -> res/xVN.webp
- drawable_0x7f080547 -> res/nhl.png
- drawable_0x7f080548 -> res/w9k.png
- drawable_0x7f080549 -> res/VWl.png
- drawable_0x7f08054a -> res/am6.webp
- drawable_0x7f08054d -> res/XEj.webp
- drawable_0x7f080556 -> res/oca.webp
- drawable_0x7f0805f5 -> res/KVk.webp
- drawable_0x7f0805f9 -> res/W5s.webp
- drawable_0x7f0805fe -> res/4Rk.webp
- drawable_0x7f0806a3 -> res/tcg.png
- drawable_0x7f0806cc -> res/e_z.png
- drawable_0x7f0806fe -> res/727.png
- ic_app -> res/Ki_.xml
- ic_app_round -> res/31D.xml
- mipmap_0x7f110004 -> res/hdh.xml
- mipmap_0x7f110001 -> res/Tcw.webp
- mipmap_0x7f110002 -> res/FKo.webp
- mipmap_0x7f110001 -> res/cuu.webp
- mipmap_0x7f110002 -> res/eRH.webp
- mipmap_0x7f110001 -> res/3b_.webp
- mipmap_0x7f110002 -> res/EJy.webp
- mipmap_0x7f110001 -> res/JN5.webp
- mipmap_0x7f110002 -> res/ZCC.webp
- mipmap_0x7f110001 -> res/uRn.webp
- mipmap_0x7f110002 -> res/aQv.webp

### Fonts (60)
- font_0x7f090001
- font_0x7f090002
- font_0x7f090003
- font_0x7f090004
- font_0x7f090005
- font_0x7f09002a -> res/W9W.xml
- font_0x7f09002e -> res/I7A1.xml
- font_0x7f090031 -> res/fxq.xml
- font_0x7f090035 -> res/6n6.xml
- font_0x7f090036 -> res/4M6.xml
- font_0x7f090037 -> res/Y8f.xml
- font_0x7f090038 -> res/5Om.xml
- font_0x7f090039 -> res/lUL.xml
- font_0x7f09003b -> res/Ffn.xml
- font_0x7f09003f -> res/aPB.xml
- font_0x7f090041 -> res/wlf.xml
- font_0x7f090044 -> res/ewK.xml
- font_0x7f090047 -> res/IXS.xml
- font_0x7f090048 -> res/dMC.ttf
- font_0x7f090007
- font_0x7f090008
- font_0x7f090009
- font_0x7f09000a
- font_0x7f09000b
- font_0x7f090035 -> res/95j.xml
- font_0x7f090036 -> res/HJq.xml
- font_0x7f090037 -> res/aJO.xml
- font_0x7f090038 -> res/-SP.xml
- font_0x7f090039 -> res/9d2.xml
- font_0x7f09000c -> res/j7G.xml
- font_0x7f09000d -> res/ZPG.xml
- font_0x7f09000e -> res/LQV.xml
- font_0x7f09000f -> res/UeP.xml
- font_0x7f090010 -> res/wuQ.xml
- font_0x7f090011 -> res/Sgo.xml
- font_0x7f090012 -> res/cxz.xml
- font_0x7f090013 -> res/Mfv.xml
- font_0x7f090014 -> res/nxF.xml
- font_0x7f090015 -> res/r4f.xml
- font_0x7f090016 -> res/H5X.xml
- font_0x7f090017 -> res/7mA.xml
- font_0x7f090018 -> res/TaN.xml
- font_0x7f090019 -> res/dIi.xml
- font_0x7f09001a -> res/ko2.xml
- font_0x7f09001b -> res/Ca8.xml
- font_0x7f09001c -> res/YAh.xml
- font_0x7f09001d -> res/NEM.xml
- font_0x7f09001e -> res/X0x.xml
- font_0x7f09001f -> res/UrY.xml
- font_0x7f090020 -> res/KSB.xml
- font_0x7f090021 -> res/nO6.xml
- font_0x7f090022 -> res/n9F.xml
- font_0x7f090023 -> res/oaJ.xml
- font_0x7f090024 -> res/5UA.xml
- font_0x7f090025 -> res/Xvw.xml
- font_0x7f090026 -> res/MPw.xml
- font_0x7f090027 -> res/ocq.xml
- font_0x7f090028 -> res/dLk.xml
- font_0x7f090029 -> res/w8O.xml
- font_0x7f09004b

## 4. DECODED XML & TEXT ASSET INDEX
- `app/src/main/res/color-night-v31/settingslib_switch_track_on.xml`
- `app/src/main/res/color-night-v34/settingslib_main_switch_text_color.xml`
- `app/src/main/res/color-night-v34/settingslib_switch_track_outline_color.xml`
- `app/src/main/res/color-night-v36/settingslib_main_switch_text_color.xml`
- `app/src/main/res/color-night-v36/settingslib_switch_track_outline_color.xml`
- `app/src/main/res/color-night-v8/dialog_checkable_item_bg_color_selector.xml`
- `app/src/main/res/color-night-v8/dialog_checkable_item_text_color_selector.xml`
- `app/src/main/res/color-night-v8/material_timepicker_button_stroke.xml`
- `app/src/main/res/color-night-v8/material_timepicker_clockface.xml`
- `app/src/main/res/color-night-v8/material_timepicker_modebutton_tint.xml`
- `app/src/main/res/color-v31/gm3_dynamic_dark_default_color_primary_text.xml`
- `app/src/main/res/color-v31/gm3_dynamic_dark_default_color_secondary_text.xml`
- `app/src/main/res/color-v31/gm3_dynamic_dark_highlighted_text.xml`
- `app/src/main/res/color-v31/gm3_dynamic_dark_hint_foreground.xml`
- `app/src/main/res/color-v31/gm3_dynamic_dark_primary_text_disable_only.xml`
- `app/src/main/res/color-v31/gm3_dynamic_default_color_primary_text.xml`
- `app/src/main/res/color-v31/gm3_dynamic_default_color_secondary_text.xml`
- `app/src/main/res/color-v31/gm3_dynamic_highlighted_text.xml`
- `app/src/main/res/color-v31/gm3_dynamic_hint_foreground.xml`
- `app/src/main/res/color-v31/gm3_dynamic_primary_text_disable_only.xml`
- `app/src/main/res/color-v31/gm3_ref_palette_dynamic_neutral_variant12.xml`
- `app/src/main/res/color-v31/gm3_ref_palette_dynamic_neutral_variant17.xml`
- `app/src/main/res/color-v31/gm3_ref_palette_dynamic_neutral_variant22.xml`
- `app/src/main/res/color-v31/gm3_ref_palette_dynamic_neutral_variant24.xml`
- `app/src/main/res/color-v31/gm3_ref_palette_dynamic_neutral_variant4.xml`
- `app/src/main/res/color-v31/gm3_ref_palette_dynamic_neutral_variant6.xml`
- `app/src/main/res/color-v31/gm3_ref_palette_dynamic_neutral_variant87.xml`
- `app/src/main/res/color-v31/gm3_ref_palette_dynamic_neutral_variant92.xml`
- `app/src/main/res/color-v31/gm3_ref_palette_dynamic_neutral_variant94.xml`
- `app/src/main/res/color-v31/gm3_ref_palette_dynamic_neutral_variant96.xml`
- `app/src/main/res/color-v31/gm3_ref_palette_dynamic_neutral_variant98.xml`
- `app/src/main/res/color-v31/settingslib_expressive_color_button_filled_container.xml`
- `app/src/main/res/color-v31/settingslib_expressive_color_button_filled_text_icon.xml`
- `app/src/main/res/color-v31/settingslib_expressive_color_button_outlined_container.xml`
- `app/src/main/res/color-v31/settingslib_expressive_color_button_outlined_text_icon.xml`
- `app/src/main/res/color-v31/settingslib_expressive_color_button_tonal_container.xml`
- `app/src/main/res/color-v31/settingslib_expressive_color_button_tonal_text_icon.xml`
- `app/src/main/res/color-v31/settingslib_main_switch_text_color.xml`
- `app/src/main/res/color-v31/settingslib_neutral_variant12.xml`
- `app/src/main/res/color-v31/settingslib_neutral_variant17.xml`
- `app/src/main/res/color-v31/settingslib_neutral_variant22.xml`
- `app/src/main/res/color-v31/settingslib_neutral_variant24.xml`
- `app/src/main/res/color-v31/settingslib_neutral_variant55.xml`
- `app/src/main/res/color-v31/settingslib_neutral_variant6.xml`
- `app/src/main/res/color-v31/settingslib_neutral_variant87.xml`
- `app/src/main/res/color-v31/settingslib_neutral_variant92.xml`
- `app/src/main/res/color-v31/settingslib_neutral_variant94.xml`
- `app/src/main/res/color-v31/settingslib_neutral_variant96.xml`
- `app/src/main/res/color-v31/settingslib_neutral_variant98.xml`
- `app/src/main/res/color-v31/settingslib_surface_light.xml`
- `app/src/main/res/color-v31/settingslib_switch_thumb_color.xml`
- `app/src/main/res/color-v31/settingslib_switch_track_color.xml`
- `app/src/main/res/color-v31/settingslib_switch_track_off.xml`
- `app/src/main/res/color-v31/settingslib_text_color_primary.xml`
- `app/src/main/res/color-v31/settingslib_text_color_secondary.xml`
- `app/src/main/res/color-v34/settingslib_main_switch_text_color.xml`
- `app/src/main/res/color-v34/settingslib_switch_thumb_color.xml`
- `app/src/main/res/color-v34/settingslib_switch_track_outline_color.xml`
- `app/src/main/res/color-v36/settingslib_expressive_color_main_switch_bar_bg.xml`
- `app/src/main/res/color-v36/settingslib_expressive_color_main_switch_text.xml`
- `app/src/main/res/color-v36/settingslib_expressive_color_slider_halo.xml`
- `app/src/main/res/color-v36/settingslib_expressive_color_slider_thumb.xml`
- `app/src/main/res/color-v36/settingslib_expressive_color_slider_track_active.xml`
- `app/src/main/res/color-v36/settingslib_expressive_color_slider_track_inactive.xml`
- `app/src/main/res/color-v36/settingslib_expressive_color_switch_thumb.xml`
- `app/src/main/res/color-v36/settingslib_expressive_color_switch_thumb_icon.xml`
- `app/src/main/res/color-v36/settingslib_expressive_color_switch_track.xml`
- `app/src/main/res/color-v36/settingslib_main_switch_text_color.xml`
- `app/src/main/res/color-v36/settingslib_preference_ripple_color.xml`
- `app/src/main/res/color-v36/settingslib_switch_track_outline_color.xml`
- `app/src/main/res/color-v36/settingslib_text_color_primary.xml`
- `app/src/main/res/color-v36/settingslib_text_color_secondary.xml`
- `app/src/main/res/color/bg_floating_candidate_selector_gm3.xml`
- `app/src/main/res/color/bg_floating_usage_dictionary_word_item_selector.xml`
- `app/src/main/res/color/color_bg_ja_usage_dictionary_icon.xml`
- `app/src/main/res/color/color_bg_ja_usage_dictionary_window_close_button.xml`
- `app/src/main/res/color/color_candidate_text_material_dark_theme.xml`
- `app/src/main/res/color/color_candidate_text_material_light_theme.xml`
- `app/src/main/res/color/color_floating_candidate_ordinal.xml`
- `app/src/main/res/color/color_popup_menu_label.xml`
- `app/src/main/res/color/color_theme_details_dropdown_stroke.xml`
- `app/src/main/res/color/color_theme_listing_candidate_preview_card_stroke.xml`
- `app/src/main/res/color/color_translate_board_label_material_dark_theme.xml`
- `app/src/main/res/color/dialog_checkable_item_bg_color_selector.xml`
- `app/src/main/res/color/dialog_checkable_item_text_color_selector.xml`
- `app/src/main/res/color/gm3_dark_default_color_primary_text.xml`
- `app/src/main/res/color/gm3_dark_default_color_secondary_text.xml`
- `app/src/main/res/color/gm3_dark_highlighted_text.xml`
- `app/src/main/res/color/gm3_dark_hint_foreground.xml`
- `app/src/main/res/color/gm3_dark_primary_text_disable_only.xml`
- `app/src/main/res/color/gm3_default_color_primary_text.xml`
- `app/src/main/res/color/gm3_default_color_secondary_text.xml`
- `app/src/main/res/color/gm3_highlighted_text.xml`
- `app/src/main/res/color/gm3_hint_foreground.xml`
- `app/src/main/res/color/gm3_legacy_switch_thumb_icon_tint.xml`
- `app/src/main/res/color/gm3_primary_text_disable_only.xml`
- `app/src/main/res/color/header_preference_item_background.xml`
- `app/src/main/res/color/header_preference_primary_color.xml`
- `app/src/main/res/color/header_preference_summary_color.xml`
- `app/src/main/res/color/ja_layout_name_color_selector.xml`
- `app/src/main/res/color/language_picker_primary_text_color.xml`
- `app/src/main/res/color/language_picker_secondary_text_color.xml`
- `app/src/main/res/color/language_settings_kb_chip_bg_color.xml`
- `app/src/main/res/color/language_settings_kb_chip_fg_color.xml`
- `app/src/main/res/color/language_settings_kb_chip_outline_color.xml`
- `app/src/main/res/color/m3expressive_bottom_nav_item_icon_tint.xml`
- `app/src/main/res/color/m3expressive_bottom_nav_item_label_tint.xml`
- `app/src/main/res/color/m3expressive_bottom_nav_item_ripple_tint.xml`
- `app/src/main/res/color/m3expressive_button_outline_color_selector.xml`
- `app/src/main/res/color/m3expressive_button_outlined_background_color_selector.xml`
- `app/src/main/res/color/m3expressive_nav_rail_item_icon_tint.xml`
- `app/src/main/res/color/m3expressive_nav_rail_item_label_tint.xml`
- `app/src/main/res/color/m3expressive_nav_rail_item_ripple_tint.xml`
- `app/src/main/res/color/material_divider_color.xml`
- `app/src/main/res/color/material_on_surface_disabled.xml`
- `app/src/main/res/color/material_on_surface_emphasis_high_type.xml`
- `app/src/main/res/color/material_on_surface_emphasis_medium.xml`
- `app/src/main/res/color/material_personalized__highlighted_text.xml`
- `app/src/main/res/color/material_personalized__highlighted_text_inverse.xml`
- `app/src/main/res/color/material_personalized_color_primary_text.xml`
- `app/src/main/res/color/material_personalized_color_primary_text_inverse.xml`
- `app/src/main/res/color/material_personalized_color_secondary_text.xml`
- `app/src/main/res/color/material_personalized_color_secondary_text_inverse.xml`
- `app/src/main/res/color/material_personalized_hint_foreground.xml`
- `app/src/main/res/color/material_personalized_hint_foreground_inverse.xml`
- `app/src/main/res/color/material_personalized_primary_inverse_text_disable_only.xml`
- `app/src/main/res/color/material_personalized_primary_text_disable_only.xml`
- `app/src/main/res/color/material_slider_active_tick_marks_color.xml`
- `app/src/main/res/color/material_slider_active_track_color.xml`
- `app/src/main/res/color/material_slider_halo_color.xml`
- `app/src/main/res/color/material_slider_inactive_tick_marks_color.xml`
- `app/src/main/res/color/material_slider_inactive_track_color.xml`
- `app/src/main/res/color/material_slider_thumb_color.xml`
- `app/src/main/res/color/material_timepicker_button_background.xml`
- `app/src/main/res/color/material_timepicker_button_stroke.xml`
- `app/src/main/res/color/material_timepicker_clock_text_color.xml`
- `app/src/main/res/color/material_timepicker_clockface.xml`
- `app/src/main/res/color/material_timepicker_modebutton_tint.xml`
- `app/src/main/res/color/pk_indicator_color_selector.xml`
- `app/src/main/res/color/preference_highlight_color.xml`
- `app/src/main/res/color/settings_background_color.xml`
- `app/src/main/res/color/settings_color_surface_header.xml`
- `app/src/main/res/color/settings_two_pane_background_color.xml`
- `app/src/main/res/color/settingslib_btn_colored_text_material.xml`
- `app/src/main/res/color/settingslib_preference_ripple_color.xml`
- `app/src/main/res/color/settingslib_ripple_material_dark.xml`
- `app/src/main/res/color/settingslib_ripple_material_light.xml`
- `app/src/main/res/color/settingslib_section_button_background.xml`
- `app/src/main/res/color/settingslib_text_color_primary.xml`
- `app/src/main/res/color/stylus_education_tab_button_bg.xml`
- `app/src/main/res/color/stylus_education_tab_button_text.xml`
- `app/src/main/res/color/stylus_education_text_input_layout_stroke.xml`
- `app/src/main/res/color/switch_thumb_material_dark.xml`
- `app/src/main/res/color/switch_thumb_material_light.xml`
- `app/src/main/res/color/widget_popup_menu_item_highlight_color.xml`
- `app/src/main/res/drawable/drawable_0x7f08054d.xml`
- `app/src/main/res/drawable/ic_gemini_sparkle.xml`
- `app/src/main/res/drawable/ic_pixelboard_updates.xml`
- `app/src/main/assets/emoji_superpacks_manifest_20250115185814.json`

## 5. DETECTED LIBRARIES, NATIVE LIBS & CERTIFICATES
- com.google.* (782 classes)
- kotlin.collections.* (168 classes)
- kotlin.jvm.* (154 classes)
- org.chromium.* (144 classes)
- kotlin.* (121 classes)
- kotlin.sequences.* (87 classes)
- kotlin.text.* (84 classes)
- kotlin.io.* (82 classes)
- androidx.camera.* (78 classes)
- kotlin.time.* (57 classes)
- kotlin.coroutines.* (56 classes)
- kotlin.reflect.* (51 classes)
- kotlin.ranges.* (42 classes)
- kotlin.internal.* (29 classes)
- android.support.* (27 classes)
- org.intellij.* (25 classes)
- kotlin.comparisons.* (23 classes)
- java.util.* (22 classes)
- androidx.preference.* (16 classes)
- kotlin.random.* (16 classes)
- androidx.work.* (15 classes)
- kotlin.concurrent.* (15 classes)
- kotlin.contracts.* (13 classes)
- androidx.window.* (12 classes)
- java.nio.* (10 classes)
- androidx.media.* (9 classes)
- kotlin.uuid.* (9 classes)
- kotlin.properties.* (8 classes)
- androidx.core.* (7 classes)
- kotlin.streams.* (7 classes)
- org.jetbrains.* (7 classes)
- android.net.* (6 classes)
- android.view.* (6 classes)
- androidx.graphics.* (6 classes)
- kotlin.annotation.* (6 classes)
- kotlin.enums.* (6 classes)
- kotlin.experimental.* (6 classes)
- kotlin.js.* (5 classes)
- kotlin.math.* (5 classes)
- android.app.* (3 classes)
- android.graphics.* (3 classes)
- android.media.* (3 classes)
- android.os.* (3 classes)
- androidx.constraintlayout.* (3 classes)
- androidx.emoji.* (3 classes)
- androidx.hardware.* (3 classes)
- kotlin.jdk7.* (3 classes)
- android.hardware.* (2 classes)
- android.widget.* (2 classes)
- android.window.* (2 classes)
- androidx.opengl.* (2 classes)
- androidx.versionedparcelable.* (2 classes)
- kotlin.system.* (2 classes)
- kotlinx.coroutines.* (2 classes)
- android.animation.* (1 classes)
- android.icu.* (1 classes)
- android.transition.* (1 classes)
- android.util.* (1 classes)
- androidx.annotation.* (1 classes)
- androidx.autofill.* (1 classes)
- androidx.cardview.* (1 classes)
- androidx.coordinatorlayout.* (1 classes)
- androidx.lifecycle.* (1 classes)
- androidx.room.* (1 classes)
- androidx.swiperefreshlayout.* (1 classes)
- androidx.viewpager2.* (1 classes)
- okhttp3.internal.* (1 classes)
- lib/arm64-v8a/libandroidx.graphics.path.so (10 KB) | ARM64 64-bit | PIE=true | NX=true | RELRO=true
- lib/arm64-v8a/libdictation_jni.so (4.0 MB) | ARM64 64-bit | PIE=true | NX=true | RELRO=true
- lib/arm64-v8a/libexpressive_concepts_model_less_predictor_jni_native.so (18 KB) | ARM64 64-bit | PIE=true | NX=true | RELRO=true
- lib/arm64-v8a/libfilterframework_jni.so (68 KB) | ARM64 64-bit | PIE=true | NX=true | RELRO=true
- lib/arm64-v8a/libgrammar-checker_jni.so (18 KB) | ARM64 64-bit | PIE=true | NX=true | RELRO=true
- lib/arm64-v8a/libgraphics-core.so (237 KB) | ARM64 64-bit | PIE=true | NX=true | RELRO=true
- lib/arm64-v8a/libimage_processing_util_jni.so (31 KB) | ARM64 64-bit | PIE=true | NX=true | RELRO=true
- lib/arm64-v8a/libintegrated_shared_object.so (32.4 MB)
- lib/arm64-v8a/libjni_signalinitializer.so (52 KB) | ARM64 64-bit | PIE=true | NX=true | RELRO=true
- lib/arm64-v8a/libnative_crash_handler_jni.so (52 KB) | ARM64 64-bit | PIE=true | NX=true | RELRO=true
- lib/arm64-v8a/libogg_opus_encoder.so (18 KB) | ARM64 64-bit | PIE=true | NX=true | RELRO=true
- lib/arm64-v8a/libscam_partition.so (18 KB) | ARM64 64-bit | PIE=true | NX=true | RELRO=true
- lib/arm64-v8a/libscam_partitioner.so (18 KB) | ARM64 64-bit | PIE=true | NX=true | RELRO=true
- lib/arm64-v8a/libscam_scorer.so (18 KB) | ARM64 64-bit | PIE=true | NX=true | RELRO=true
- lib/arm64-v8a/libsurface_util_jni.so (4 KB) | ARM64 64-bit | PIE=true | NX=true | RELRO=true
- lib/arm64-v8a/libtenoranimation_jni.so (6.0 MB) | ARM64 64-bit | PIE=true | NX=true | RELRO=true
- lib/arm64-v8a/libtensorflow_jni.so (33.9 MB)
- Cert [META-INF/PIXELBOA.RSA] CN=PixelBoard,OU=PixelBoard,O=PixelBoard,L=Unknown,ST=Unknown,C=US | SHA256withRSA | SHA-256: 07:E1:8F:42:EC:4F:5F:17:9D:D2:5B:8E:FA:B1:7C:99:2A:1F:AB:F7:E2:DE:B3:7E:4C:49:72:E9:E8:30:E6:3D

## 6. URLS, ENDPOINTS, PROMPTS & KEY STRINGS
- `https://github.com/Akshayykadam`
- `https://github.com/Akshayykadam/PixelBoard`
- `https://www.apkmirror.com/apk/google-inc/gboard/gboard-the-google-keyboard-18-4-1-985164140-release/`
- `https://play.google.com/store/apps/details?id=com.google.audio.hearing.visualization.accessibility.scribe`
- `https://play.google.com/store/apps/details?id=com.google.android.tts`
- `http://`
- `https://`
- `content://`
- `https://github.com/Akshayykadam/PixelBoard/releases`
- `https://api.github.com/repos/Akshayykadam/PixelBoard/releases/latest`
- `staging-gboard-imagen-pa.sandbox.googleapis.com`
- `%s/%d/%s_manifest.json`
- `.encrypt_key.db`
- `.history.db`
- `.registry.db`
- `Attempted to change SQL schema for expression-history.db`
- `PersonalDictionary.db`
- `SuperDelightBundledMetadataParser#parse(): unable to parse locales from metadata.json`
- `boundary.db`
- `cform.db`
- `content://com.google.android.gms.common.appdoctor/fixes`
- `content://com.google.android.gms.phenotype/`
- `content://com.google.android.gsf.gservices`
- `content://com.google.android.gsf.gservices/prefix`
- `content://com.google.android.setupwizard.deviceorigin`
- `dictionarypack/([^/]+)/metadata.json`
- `ek_scaler.json`
- `emoji_kitchen.db`
- `emoji_superpacks_manifest_20250115185814.json`
- `expression-history.db`
- `http://schemas.android.com/apk/res/android`
- `https://crowdsource.google.com`
- `https://dl.google.com/android/voice/gboard/en_us/ondevice_recognizer/superpacks-manifest-20191115.json`
- `https://dl.google.com/android/voice/gboard/g2p_resources/g2p_resource-manifest-20231215.json`
- `https://dl.google.com/android/voice/gboard/terse/superpacks-manifest-20210519.json`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/de/capitalization_model.tflite`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/de/capitalization_vocab.txt`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/de/corrections_query_alternatives.binarypb`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/de/punctuation_model.tflite`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/de/spoken_emojis_patterns.binarypb`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/de/spoken_punctuation_config.binarypb`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/de/spoken_punctuation_model.tflite`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/en/capitalization_model.tflite`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/en/capitalization_vocab.txt`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/en/corrections_query_alternatives.binarypb`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/en/punctuation_model.tflite`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/en/spoken_emojis_patterns.binarypb`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/en/spoken_punctuation_config.binarypb`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/en/spoken_punctuation_model.tflite`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/es/capitalization_model.tflite`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/es/capitalization_vocab.txt`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/es/corrections_query_alternatives.binarypb`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/es/punctuation_model.tflite`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/es/spoken_emojis_patterns.binarypb`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/es/spoken_punctuation_config.binarypb`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/es/spoken_punctuation_model.tflite`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/fr/capitalization_model.tflite`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/fr/capitalization_vocab.txt`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/fr/corrections_query_alternatives.binarypb`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/fr/punctuation_model.tflite`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/fr/spoken_emojis_patterns.binarypb`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/fr/spoken_punctuation_config.binarypb`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/fr/spoken_punctuation_model.tflite`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/hi/punctuation_model.tflite`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/it/capitalization_model.tflite`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/it/capitalization_vocab.txt`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/it/corrections_query_alternatives.binarypb`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/it/punctuation_model.tflite`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/it/spoken_emojis_patterns.binarypb`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/it/spoken_punctuation_config.binarypb`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/it/spoken_punctuation_model.tflite`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/ja/punctuation_model.tflite`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/ja/spoken_emojis_patterns.binarypb`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/ja/spoken_punctuation_config.binarypb`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/ja/spoken_punctuation_model.tflite`
- `https://dl.google.com/gboard/klp/experiment/smartdictation/zh/punctuation_model.tflite`
- `https://dl.google.com/gboard/klp/experiment/smartedit/mobilebert6.2.quantized.tflite_nocompress`
- `https://dl.google.com/gboard/klp/experiment/smartedit/vocab.txt`
- `https://federatedcompute-pa.googleapis.com`
- `https://github.com/google/gson/blob/main/Troubleshooting.md#`
- `https://media.tenor.co/images`
- `https://media.tenor.com/images`
- `https://support.google.com/gboard/answer/11197787`
- `https://support.google.com/gboard?p=advanced-writing-tools`
- `https://tenor.googleapis.com/v2/autocomplete`
- `https://tenor.googleapis.com/v2/categories`
- `https://tenor.googleapis.com/v2/featured`
- `https://tenor.googleapis.com/v2/posts`
- `https://tenor.googleapis.com/v2/registershare`
- `https://tenor.googleapis.com/v2/search`
- `https://tenor.googleapis.com/v2/trending_terms`
- `https://www.gstatic.com/android/keyboard/dictionarypack/2026082418/metadata.json`
- `https://www.gstatic.com/android/keyboard/dynamic_art/20211015170549/manifest.json`
- `https://www.gstatic.com/android/keyboard/emojikitchen/`
- `https://www.gstatic.com/android/keyboard/emoticon_content_desc/202208161305/superpacks_manifest.json`
- `https://www.gstatic.com/android/keyboard/hmmpack/2025090313/metadata_2025090313.json`
- `https://www.gstatic.com/android/keyboard/langid/20191018/superpacks_manifest.json`
- `https://www.gstatic.com/android/keyboard/modelpack/contentcache/202301301334/superpacks_manifest.json`
- `https://www.gstatic.com/android/keyboard/modelpack/emoji/20250115185814/superpacks_manifest.zip`
- `https://www.gstatic.com/android/keyboard/modelpack/emojify/2023022202/superpacks_manifest.json`
- `https://www.gstatic.com/android/keyboard/modelpack/expressive_concepts/2020031023/superpacks_manifest.json`
- `https://www.gstatic.com/android/keyboard/modelpack/expressive_concepts_triggering/2020032611/superpacks_manifest.json`
- `https://www.gstatic.com/android/keyboard/modelpack/lite_emoji_predictor/2020091814/superpacks_manifest.json`
- `https://www.gstatic.com/android/keyboard/modelpack/proactiveek/embedding_gemma`
- `https://www.gstatic.com/android/keyboard/modelpack/theme_indices/201903111437/superpacks_manifest.json`
- `https://www.gstatic.com/android/keyboard/modelpack/transformer_concept/2020032617/superpacks_manifest.json`
- `https://www.gstatic.com/android/keyboard/modelpack/transformer_expression/2022041306/superpacks_manifest.json`
- `https://www.gstatic.com/android/keyboard/next_word_predictor/prod/superpacks-manifest-20210413_163718.json`
- `image-file-database.db`
- `manifest.json`
- `parsed_metadata.json`
- `segment.db`
- `superpacks.db`
- `trainingcache_stub.db`
- `trainingcachev2.db`
- `trainingcachev3.db`
- `Zip does not contain backup-image-file-database.db`
- `_([0-9]+).json`
- `backup-image-file-database.db`
- `gboard_clipboard.db`
- `handwriting.superpack_manifest.local.json`
- `http://apache.org/xml/features/disallow-doctype-decl`
- `http://apache.org/xml/features/nonvalidating/load-external-dtd`
- `http://cipa.jp/exif/1.0/`
- `http://hostname/?`
- `http://iptc.org/std/Iptc4xmpCore/1.0/xmlns/`
- `http://iptc.org/std/Iptc4xmpExt/2008-02-29/`
- `http://ns.adobe.com/DICOM/`
- `http://ns.adobe.com/StockPhoto/1.0/`
- `http://ns.adobe.com/TransformXMP/`
- `http://ns.adobe.com/album/1.0/`
- `http://ns.adobe.com/asf/1.0/`
- `http://ns.adobe.com/bwf/bext/1.0/`
- `http://ns.adobe.com/camera-raw-settings/1.0/`
- `http://ns.adobe.com/ccv/1.0/`
- `http://ns.adobe.com/creatorAtom/1.0/`
- `http://ns.adobe.com/exif/1.0/`
- `http://ns.adobe.com/exif/1.0/aux/`
- `http://ns.adobe.com/iX/1.0/`
- `http://ns.adobe.com/jp2k/1.0/`
- `http://ns.adobe.com/jpeg/1.0/`
- `http://ns.adobe.com/pdf/1.3/`
- `http://ns.adobe.com/pdfx/1.3/`
- `http://ns.adobe.com/photoshop/1.0/`
- `http://ns.adobe.com/png/1.0/`
- `http://ns.adobe.com/riff/info/`
- `http://ns.adobe.com/swf/1.0/`
- `http://ns.adobe.com/tiff/1.0/`
- `http://ns.adobe.com/xap/1.0/`
- `http://ns.adobe.com/xap/1.0/��`
- `http://ns.adobe.com/xap/1.0/bj/`
- `http://ns.adobe.com/xap/1.0/g/`
- `http://ns.adobe.com/xap/1.0/g/img/`
- `http://ns.adobe.com/xap/1.0/mm/`
- `http://ns.adobe.com/xap/1.0/rights/`
- `http://ns.adobe.com/xap/1.0/sType/Dimensions#`
- `http://ns.adobe.com/xap/1.0/sType/Font#`
- `http://ns.adobe.com/xap/1.0/sType/Job#`
- `http://ns.adobe.com/xap/1.0/sType/ManifestItem#`
- `http://ns.adobe.com/xap/1.0/sType/ResourceEvent#`
- `http://ns.adobe.com/xap/1.0/sType/ResourceRef#`
- `http://ns.adobe.com/xap/1.0/sType/Version#`
- `http://ns.adobe.com/xap/1.0/t/`
- `http://ns.adobe.com/xap/1.0/t/pg/`
- `http://ns.adobe.com/xmp/1.0/DynamicMedia/`
- `http://ns.adobe.com/xmp/1.0/Script/`
- `http://ns.adobe.com/xmp/Identifier/qual/1.0/`
- `http://ns.adobe.com/xmp/note/`
- `http://ns.adobe.com/xmp/transient/1.0/`
- `http://ns.adobe.com/xmp/wav/1.0/`
- `http://ns.useplus.org/ldf/xmp/1.0/`
- `http://purl.org/dc/1.1/`
- `http://purl.org/dc/elements/1.1/`
- `http://www.aiim.org/pdfa/ns/extension/`
- `http://www.aiim.org/pdfa/ns/field#`
- `http://www.aiim.org/pdfa/ns/id/`
- `http://www.aiim.org/pdfa/ns/property#`
- `http://www.aiim.org/pdfa/ns/schema#`
- `http://www.aiim.org/pdfa/ns/type#`
- `http://www.npes.org/pdfx/ns/id/`
- `http://www.w3.org/1999/02/22-rdf-syntax-ns#`
- `http://www.w3.org/1999/xlink`
- `http://www.w3.org/2000/svg`
- `http://www.w3.org/TR/SVG11/feature#`
- `http://www.w3.org/XML/1998/namespace`
- `http://xerces.apache.org/xerces2-j/features.html#disallow-doctype-decl`
- `http://xerces.apache.org/xerces2-j/features.html#external-parameter-entities`
- `http://xml.org/sax/features/external-general-entities`
- `http://xml.org/sax/features/external-parameter-entities`
- `http://xml.org/sax/properties/lexical-handler`
- `https://%s/v1/%s`
- `https://dl.google.com/dl/edgedl/japanese-ime/dictionary/24/mozcdata-24.20231001.9.zip`
- `https://dl.google.com/handwriting/models/handwriting_release.superpack_manifest.20260206.json`
- `https://gboard.app.goo.gl`
- `https://policies.google.com/privacy`
- `https://policies.google.com/terms`
- `https://policies.google.com/terms/generative-ai/use-policy`
- `https://reportingwidget.google.com/widget/49?`
- `https://sticker-pa.googleapis.com/v1/sticker/packs`
- `https://support.google.com/gboard/answer/9334583`
- `https://support.google.com/gboard?p=voice_typing`
- `https://support.google.com/work/android/?hl=en#topic=6151012`
- `https://www.gstatic.com/android/keyboard/animated_emojis/`
- `https://www.gstatic.com/android/keyboard/assets/00000000.json`
- `https://www.gstatic.com/android/keyboard/assets/00000001.mov`
- `https://www.gstatic.com/android/keyboard/grammar_checker/metadata_early_2021082601.json`
- `local://handwriting.superpack_manifest.local.json`
- `metadata.json`
- `models/gemini-3.5-flash`
- `user_dictionary.db`
- `http://crbug.com/483041824 Replaced by onResult.`
- `http://cv.iptc.org/newscodes/digitalsourcetype/compositeWithTrainedAlgorithmicMedia`
- `http://cv.iptc.org/newscodes/digitalsourcetype/trainedAlgorithmicMedia`
- `https://www.googleapis.com/auth/android_clockwork_search`
- `https://www.googleapis.com/auth/androidathome`
- `https://www.googleapis.com/auth/assistant`
- `https://www.googleapis.com/auth/assistant-sdk-prototype`
- `https://www.googleapis.com/auth/calendar`
- `https://www.googleapis.com/auth/chirp`
- `https://www.googleapis.com/auth/connected-device-registration`
- `https://www.googleapis.com/auth/docs`
- `https://www.googleapis.com/auth/ender`
- `https://www.googleapis.com/auth/gcm`
- `https://www.googleapis.com/auth/gmail.send`
- `https://www.googleapis.com/auth/googleit`
- `https://www.googleapis.com/auth/googlenow`
- `https://www.googleapis.com/auth/googleplay`
- `https://www.googleapis.com/auth/lens`
- `https://www.googleapis.com/auth/mobilemaps.firstparty`
- `https://www.googleapis.com/auth/search-actions`
- `https://www.googleapis.com/auth/speech/personalization`
- `https://www.googleapis.com/auth/translate`
- `https://www.googleapis.com/auth/weave.device`
- `https://www.googleapis.com/auth/weave.home`
- `https://www.googleapis.com/auth/weave.privileged`
- `https://www.googleapis.com/auth/webhistory`
- `https://www.googleapis.com/auth/youtube`
- "promoted fused native split readiness after dictation_jni load succeeded"
- "fused native split readiness check failed"
- "restored official rows while NgaState=INITIAL"
- "INITIAL voice settings restore failed"
- "promoted ric#a() after memoized dictation_jni readiness succeeded"
- "native readiness check failed"
- "INITIAL voice settings apply failed"
- "Advanced Voice runtime has no ClassLoader"
- "constructor context seed failed"
- "failed to read local settings"
- "failed to resolve application context via"
- "failed to parse settings"
- "Failed to refresh Advanced Voice Typing settings"
- "Saved Advanced Voice Typing enabled="
- "Failed to save enhanced voice typing state"
- "Loaded Advanced Voice Typing enabled="
- ", offlineSpeechLanguagesStatus="
- "Failed to render Advanced Voice Typing settings screen"
- "enl.c is not enf configuration data"
- "rtu.d is not an absf scope"
- "enf.a is not the static enf default"
- "Never (Unlimited / Manual deletion only)"
- "Failed to update slider view values"
- "Failed to configure clipboard history slider"
- "Failed to render Clipboard History settings screen"
- "Failed to sync clipboard onStartInputView"
- "Failed to retrieve surrounding text from extension"
- "Failed to filter voice text transcript"
- "display changed, keeping Rambler alive for"
- "could not track display changes:"
- "Failed to evaluate grouped feature availability:"
- "Failed to resolve feature marker:"
- "Context required for Gboard patch settings."
- "Unable to open file picker."
- "Failed to render settings screen"
- "Failed to cold restart Gboard"
- "Highlights and key improvements in this release"
- "Failed to load preview asset:"
- "Failed to destroy on-device speech recognizer"
- "Failed to detach keyboard preview"
- "Failed to resolve patches settings features"
- "Content resolver returned null output stream"
- "Failed to write selected binary document"
- "Failed to write selected document"
- "Failed to read selected binary document"
- "Failed to persist selected document tree"
- "Failed to read selected document"
- "Failed to roll back Gboard restart guard"
- "Failed to show Gboard restart error"
- "Failed to inspect Speech Services recognition service:"
- "Speech Services recognition service is unavailable:"
- "Failed to apply settings screen"
- "Failed to apply feature error screen"
- "Failed to prepare preview video asset:"
- "Failed to toggle switch row"
- "Failed to apply patches settings insets"
- "Speech Services recognition support query timed out"
- "handle choice dialog selection"
- "handle multi-choice dialog selection"
- "Failed to persist positive integer setting"
- "Failed to stop preview video playback"
- "Failed to persist text setting"
- "Failed to create preview video cache directory:"
- "Failed to materialize preview video asset:"
- "Failed to launch battery optimization settings"
- "Failed to configure preview video playback"
- "Failed to start preview video playback"
- "Failed to query installed on-device speech languages"
- "Content resolver returned null input stream"
- "Content resolver returned null input stream."
- "Failed to register platform back callback"
- "Failed to prepare safe Gboard restart"
- "Failed to schedule Gboard restart"
- "Failed to request Gboard restart"
- "Failed to restore Gboard crash recovery cleanup setting"
- "Failed to run Gboard crash recovery cleanup restoration"
- "Failed to schedule Gboard crash recovery cleanup restoration"
- "Failed to defer Gboard crash recovery cleanup restoration"
- "Failed to update Gboard restart action"
- "Failed to show confirmation dialog"
- "Failed to show navigation error message"
- "Unable to show unsupported Gboard package warning"
- "Failed to hide settings feature"
- "Failed to show settings feature"
- "Unable to open Developer options for"
- "Unexpected activity navigation failure:"
- "Activity navigation attempt failed:"
- "Failed to unregister platform back callback"
- "Content resolver returned null output stream."
- "Failed to launch binary document create picker"
- "Failed to launch document create picker"
- "Failed to initialize patches settings activity"
- "Failed to launch app all files access settings"
- "Failed to launch all files access settings"
- "Failed to launch app battery optimization settings"
- "Failed to launch binary document open picker"
- "Failed to launch document tree picker"
- "Failed to open external URL:"
- "Failed to resolve Live Transcribe launcher"
- "No supported Gboard Developer options entry is available"
- "Failed to launch document open picker"
- "Failed to request runtime permission"
- "Failed to show choice dialog"
- "Failed to show managed settings dialog"
- "Failed to show multi-choice dialog"
- "Failed to show positive integer dialog"
- "Failed to show preview dialog"
- "Failed to show text input dialog"
- "Failed to evaluate feature availability:"
- "Device-protected context required for Gboard crash recovery settings."
- "[rounded-keys] gboard-pref="
- "[rounded-keys] failed to apply to Gboard preferences"
- "Context required for Gboard settings text lookup."
- "Enter a positive number."
- "This settings page failed to load and was safely disabled."
- "The host app stayed alive. Reopen PixelBoard settings and try again."
- "Patches temporarily unavailable"
- "This screen hit an internal error and was safely disabled. Gboard stays alive. Reopen settings and try again."
- "Failed to load preview media."
- "Gboard could not be restarted. Reopen PixelBoard settings and try again."
- "AI writing tools, advanced voice typing, and Bluetooth microphone."
- "No keyboard settings available"
- "This build does not include any keyboard settings features."
- "Unsupported Gboard package"
- "The current Gboard package is %1$s. PixelBoard Patches supports only the official package com.google.android.inputmethod.latin and com.akshaykadam.pixelboard. Mixing Gboard builds from multiple sources may cause instability."
- "Unable to open Developer options for %1$s."
- "Controls Gboard AI Writing Tools availability, keyboard support, and backend routing."
- "AI Writing Tools unavailable"
- "The AI Writing Tools settings screen failed to load. Reopen PixelBoard settings and try again."
- "Show AI writing tools in the suggestion strip for instant proofreading, text rewriting, and smart suggestions."
- "Enable AI Writing Tools across all language layouts and input fields without restrictions."
- "Choose between Google Cloud processing or private on-device inference (AICore / Astrea)."
- "Enable 'Suggested' style chips and 'Describe your edit' freeform instruction bar."
- "Controls whether Advanced Voice Typing is forced on."
- "Voice typing -> Advanced features, Add punctuation"
- "Advanced Voice Typing unavailable"
- "The Advanced Voice Typing settings screen failed to load. Reopen PixelBoard settings and try again."
- "Enable Advanced Voice Typing"
- "Activate Pixel Rambler voice dictation for fast on-device speech-to-text with automatic punctuation."
- "Only en-US supports the complete feature set.\n\nEnglish en-AU, en-CA, en-GB, en-IE, en-IN, en-SG, en-US\nGerman de-AT, de-BE, de-CH, de-DE\nFrench fr-BE, fr-CA, fr-CH, fr-FR\nItalian it-CH, it-IT\nJapanese ja-JP\nSpanish es-ES, es-US"
- "Support this project on GitHub ������"
- "This feature took a significant amount of time to build. If it helps you, please give the project a Star on GitHub."
- "Speech Recognition & Synthesis (Installed)"
- "Speech Recognition & Synthesis (Not installed)"
- "Speech Recognition & Synthesis (Unable to verify)"
- "Package: com.google.android.tts. Required for Advanced Voice Typing: install Speech Recognition & Synthesis and download the offline speech recognition model for every language you use. Tap to open its Google Play page."
- "Unable to open the Speech Recognition & Synthesis Google Play page."
- "Downloaded offline languages"
- "Checking downloaded offline languages…"
- "No downloaded offline languages detected."
- "This Android version cannot query downloaded offline languages."
- "No on-device speech recognition service is available."
- "Unable to read downloaded offline languages. Check them in Live Transcribe."
- "Manage languages with Live Transcribe"
- "Use Google’s official Live Transcribe app to download the Speech Recognition & Synthesis offline recognition models required for Advanced Voice Typing. In Live Transcribe, open Settings → More settings → Primary language.\nTap to open Live Transcribe."
- "Unable to open Live Transcribe or its Google Play page."
- "Dictation payload (Installed)"
- "The currently installed %1$s meets the APK payload requirement for Advanced Voice Typing."
- "Installation requirement (currently met)"
- "No download is needed right now. For future updates or reinstalls, you must still use a bundle or split APKM and apply the patch with PixelBoard Patcher; a standalone APK cannot work.\nTap to view the APKMirror download page"
- "Dictation payload (Not installed)"
- "The currently installed %1$s does not contain libdictation_jni.so, which Advanced Voice Typing requires."
- "Get a bundle or split APKM"
- "Get a bundle or split APKM and apply the patch with PixelBoard Patcher; a standalone APK cannot work.\nTap to open the APKMirror download page"
- "Dictation payload (Unable to verify)"
- "The installed APK files for the selected Gboard package could not be inspected."
- "Verify the installation source"
- "It is currently unclear whether another download is needed. Verify that you used a bundle or split APKM and applied the patch with PixelBoard Patcher; a standalone APK cannot work.\nTap to view the APKMirror download page"
- "Enable Material 3 Expressive rounded (Belka) key style."
- "Show frequently used emojis instead of recently used emojis in the emoji drawer"
- "Google Sans Flex typography"
- "Enable Google Sans Flex font on keyboard keycaps and Material 3 Expressive styling."
- "Show proactive Undo chip in suggestion strip after autocorrection and text edits."
- "Manage clipboard retention duration"
- "Configure how long clipboard items are kept"
- "Clipboard settings unavailable"
- "Could not load clipboard history preferences"
- "Choose how long unpinned items are kept"
- "Clipboard history duration"
- "Check for updates, view changelog & download APK"
- "Direct updates, changelogs & APK downloads from GitHub"
- "Connecting to GitHub Releases repository..."
- "A new version of PixelBoard is available for download."
- "Downloading APK via Download Manager. Check notification bar for progress."
- "Update APK has been downloaded. Tap Install below."
- "PixelBoard v%1$s is currently the latest release."
- "Unable to check for updates"
- "Could not connect to GitHub. Please check your internet connection."
- "Tap 'Check for updates' to query the latest releases from GitHub."
- "Open the release page in your browser"
- "View all releases on GitHub"
- "Open the releases page in your browser"
- "Check for new releases when opening PixelBoard settings"
- "Desplazarse hacia arriba"
- "Habilitar herramientas de escritura con IA"
- "Muestra herramientas de escritura con IA en la tira de sugerencias para corrección instantánea, reescritura y sugerencias inteligentes."
- "Admitir todos los teclados"
- "Habilita las herramientas de escritura con IA en todas las distribuciones de idioma y campos de entrada sin restricciones."
- "Habilitar escritura por voz avanzada"
- "Activa el dictado por voz Pixel Rambler para transcripción rápida en el dispositivo con puntuación automática."
- "Habilita el estilo de teclas redondeadas Material 3 Expressive (Belka)."
- "Mostrar emojis de uso frecuente en lugar de emojis recientes en el panel de emojis"
- "Tipografía Google Sans Flex"
- "Habilita la fuente Google Sans Flex en las teclas del teclado y el estilo Material 3 Expressive."
- "Mostrar el chip Deshacer en la barra de sugerencias después de autocorrecciones y ediciones."
- "Activer les outils d'écriture IA"
- "Affichez les outils d'écriture IA dans la bande de suggestions pour la relecture instantanée, la réécriture et les suggestions intelligentes."
- "Prendre en charge tous les claviers"
- "Activez les outils d'écriture IA sur toutes les dispositions de langue et champs de saisie sans restriction."
- "Activer la saisie vocale avancée"
- "Activez la dictée vocale Pixel Rambler pour une synthèse vocale rapide sur l'appareil avec ponctuation automatique."
- "Activer le style de touches arrondies Material 3 Expressive (Belka)."
- "Émojis fréquemment utilisés"
- "Afficher les émojis fréquemment utilisés au lieu des récents dans le tiroir d'émojis"
- "Typographie Google Sans Flex"
- "Activer la police Google Sans Flex sur les touches du clavier et le style Material 3 Expressive."
- "Afficher le bouton Annuler dans la barre de suggestions après autocorrection et modifications."
- "Erweiterte Einstellungen"
- "Gboard wird neu gestartet"
- "KI-Schreibwerkzeuge aktivieren"
- "KI-Schreibwerkzeuge in der Vorschlagsleiste für sofortiges Korrekturlesen, Umschreiben und intelligente Vorschläge anzeigen."
- "Alle Tastaturen unterstützen"
- "KI-Schreibwerkzeuge für alle Sprachlayouts und Eingabefelder ohne Einschränkungen aktivieren."
- "Erweiterte Spracheingabe aktivieren"
- "Pixel Rambler Sprachdiktat für schnelle Spracherkennung auf dem Gerät mit automatischer Zeichensetzung aktivieren."
- "Material 3 Expressive abgerundeten Tastenstil (Belka) aktivieren."
- "Häufig verwendete Emojis"
- "Häufig verwendete Emojis anstelle von zuletzt verwendeten Emojis im Emoji-Bereich anzeigen"
- "Google Sans Flex Typografie"
- "Google Sans Flex-Schriftart auf Tastenkappen und Material 3 Expressive-Stil aktivieren."
- "Schaltfläche „Rückgängig“"
- "Proaktiven „Rückgängig“-Chip in der Vorschlagsleiste nach Autokorrektur und Textänderungen anzeigen."
- "Attiva strumenti di scrittura IA"
- "Mostra gli strumenti di scrittura IA nella barra dei suggerimenti per correzione immediata, riscrittura e suggerimenti smart."
- "Supporta tutte le tastiere"
- "Abilita gli strumenti di scrittura IA su tutti i layout di lingua e campi di testo senza restrizioni."
- "Attiva digitazione vocale avanzata"
- "Attiva la dettatura vocale Pixel Rambler per sintesi vocale rapida sul dispositivo con punteggiatura automatica."
- "Abilita lo stile dei tasti arrotondati Material 3 Expressive (Belka)."
- "Emoji usati di frequente"
- "Mostra gli emoji usati di frequente anziché quelli recenti nel cassetto delle emoji"
- "Tipografia Google Sans Flex"
- "Abilita il carattere Google Sans Flex sui tasti della tastiera e lo stile Material 3 Expressive."
- "Mostra il chip Annulla nella barra dei suggerimenti dopo la correzione automatica e le modifiche."
- "Ativar ferramentas de escrita com IA"
- "Mostra ferramentas de escrita com IA na barra de sugestões para revisão instantânea, reescrita de texto e sugestões inteligentes."
- "Suportar todos os teclados"
- "Ative ferramentas de escrita com IA em todos os layouts de idiomas e campos de entrada sem restrições."
- "Ativar digitação por voz avançada"
- "Ative o ditado por voz Pixel Rambler para conversão rápida de voz em texto no dispositivo com pontuação automática."
- "Ative o estilo de teclas arredondadas Material 3 Expressive (Belka)."
- "Emojis usados com frequência"
- "Mostrar emojis usados com frequência em vez de emojis recentes na gaveta de emojis"
- "Ative a fonte Google Sans Flex nas teclas do teclado e o estilo Material 3 Expressive."
- "Mostrar o chip Desfazer na barra de sugestões após autocorreção e edições de texto."
- "Включить инструменты письма с ИИ"
- "Отображать инструменты письма с ИИ в строке подсказок для быстрой проверки, перефразирования и умных предложений."
- "Поддержка всех клавиатур"
- "Включить инструменты письма с ИИ во всех языковых раскладках и полях ввода без ограничений."
- "Включить расширенный голосовой ввод"
- "Активируйте голосовой ввод Pixel Rambler для быстрого локального распознавания речи с автоматической пунктуацией."
- "Включить стиль скруглённых клавиш Material 3 Expressive (Belka)."
- "Часто используемые эмодзи"
- "Показывать часто используемые эмодзи вместо недавних на панели эмодзи"
- "Включить шрифт Google Sans Flex на клавишах клавиатуры и стиль Material 3 Expressive."
- "Показывать значок отмены в строке подсказок после автоисправления и редактирования текста."
- "Gboard पुनः आरंभ हो रहा है"
- "AI राइटिंग टूल्स सक्षम करें"
- "सुझाव पट्टी में त्वरित प्रूफरीडिंग, टेक्स्ट पुनर्लेखन और स्मार्ट सुझावों के लिए AI राइटिंग टूल्स दिखाएं।"
- "सभी कीबोर्ड का समर्थन करें"
- "बिना किसी प्रतिबंध के सभी भाषा लेआउट और इनपुट फ़ील्ड में AI राइटिंग टूल्स सक्षम करें।"
- "उन्नत वॉइस टाइपिंग सक्षम करें"
- "स्वचालित विराम चिह्नों के साथ तेज़ ऑन-डिवाइस स्पीच-टू-टेक्स्ट के लिए पिक्सेल रैम्बलर वॉयस डिक्टेशन सक्रिय करें।"
- "राउंडेड कीज़ (Rounded Keys)"
- "मटीरियल 3 एक्सप्रेसिव राउंडेड (Belka) कुंजी शैली सक्षम करें।"
- "अक्सर उपयोग किए जाने वाले इमोजी"
- "इमोजी ड्रॉअर में हाल ही में उपयोग किए गए इमोजी के बजाय अक्सर उपयोग किए जाने वाले इमोजी दिखाएं"
- "Google Sans Flex टाइपोग्राफी"
- "कीबोर्ड कीकैप्स पर Google Sans Flex फ़ॉन्ट और मटीरियल 3 एक्सप्रेसिव स्टाइल सक्षम करें।"
- "स्वतः सुधार और टेक्स्ट संपादन के बाद सुझाव पट्टी में सक्रिय अनडू चिप दिखाएं।"
- "自動句読点機能を備えた高速なオンデバイス音声入力を可能にするPixel Rambler音声ディクテーションを有効にします。"
- "Material 3 Expressiveの角丸（Belka）キースタイルを有効にします。"
- "Google Sans Flex タイポグラフィ"
- "キーボードのキーキャップでGoogle Sans FlexフォントとMaterial 3 Expressiveスタイルを有効にします。"
- "실시간 교정, 텍스트 재작성 및 스마트 추천을 위해 추천 표시줄에 AI 글쓰기 도구를 표시합니다."
- "제한 없이 모든 언어 레이아웃 및 입력란에서 AI 글쓰기 도구를 사용합니다."
- "자동 구두점이 포함된 빠른 온디바이스 음성 텍스트 변환을 위해 Pixel Rambler 음성 입력을 활성화합니다."
- "Material 3 Expressive 둥근(Belka) 키 스타일을 사용합니다."
- "그림문자 서랍에 최근 사용한 그림문자 대신 자주 사용하는 그림문자를 표시합니다"
- "키보드 키캡에 Google Sans Flex 글꼴 및 Material 3 Expressive 스타일을 적용합니다."
- "자동 수정 및 텍스트 편집 후 제안 스트립에 실행 취소 칩을 표시합니다."
- "在建议栏中显示 AI 写作工具，提供即时校对、文本重写和智能建议。"
- "无限制地在所有语言布局和输入字段中启用 AI 写作工具。"
- "激活 Pixel Rambler 语音听写功能，实现快速且带自动标点的设备端语音转文字。"
- "启用 Material 3 Expressive 圆角 (Belka) 按键样式。"
- "在键盘键帽上启用 Google Sans Flex 字体和 Material 3 Expressive 样式。"
- "حقل اختبار لوحة المفاتيح"
- "تعذّر تحميل صفحة الإعدادات هذه وتم تعطيلها بأمان."
- "ظل التطبيق المضيف يعمل. أعد فتح إعدادات PixelBoard وحاول مجدداً."
- "الترقيعات غير متوفرة مؤقتاً"
- "حدث خطأ داخلي في هذه الشاشة وتم تعطيلها بأمان، مع بقاء Gboard قيد التشغيل. أعد فتح الإعدادات وحاول مجدداً."
- "تعذّر تحميل وسائط المعاينة."
- "تعذّرت إعادة تشغيل Gboard. أعد فتح إعدادات PixelBoard وحاول مجدداً."
- "أدوات الكتابة بالذكاء الاصطناعي، والكتابة الصوتية المتقدمة، وميكروفون البلوتوث."
- "لا تتوفر إعدادات للوحة المفاتيح"
- "لا يتضمن هذا الإصدار أي ميزات لإعدادات لوحة المفاتيح."
- "حزمة Gboard الحالية هي %1$s. تدعم ترقيعات PixelBoard الحزمة الرسمية com.google.android.inputmethod.latin وحزمة com.akshaykadam.pixelboard فقط. قد يؤدي خلط إصدارات Gboard من مصادر متعددة إلى عدم الاستقرار."
- "تعذّر فتح خيارات المطور لـ %1$s."
- "أدوات الكتابة بالذكاء الاصطناعي"
- "التحكم في توفر أدوات الكتابة بالذكاء الاصطناعي في Gboard، ودعم لوحات المفاتيح، وتوجيه المعالجة الخلفية."
- "أدوات الكتابة بالذكاء الاصطناعي غير متوفرة"
- "تعذّر تحميل شاشة إعدادات أدوات الكتابة بالذكاء الاصطناعي. أعد فتح إعدادات PixelBoard وحاول مجدداً."
- "تفعيل أدوات الكتابة بالذكاء الاصطناعي"
- "إظهار أدوات الكتابة بالذكاء الاصطناعي في شريط الاقتراحات للتدقيق اللغوي الفوري وإعادة الصياغة والاقتراحات الذكية."
- "تفعيل أدوات الكتابة بالذكاء الاصطناعي عبر جميع تخطيطات اللغات وحقول الإدخال بدون قيود."
- "محرك معالجة الذكاء الاصطناعي"
- "الاختيار بين المعالجة عبر سحابة Google أو الاستنتاج الخاص على الجهاز (AICore / Astrea)."
- "أدوات الكتابة (الإصدار 2)"
- "تفعيل شرائح نمط 'المقترحة' وشريط التعليمات الحرة 'صف تعديلك'."
- "الكتابة الصوتية المتقدمة"
- "التحكم في فرض تفعيل الكتابة الصوتية المتقدمة."
- "الكتابة بالصوت -> الميزات المتقدمة، إضافة علامات الترقيم"
- "الكتابة الصوتية المتقدمة غير متوفرة"
- "تعذّر تحميل شاشة إعدادات الكتابة الصوتية المتقدمة. أعد فتح إعدادات PixelBoard وحاول مجدداً."
- "تفعيل الكتابة بالصوت المتقدمة"
- "تفعيل الإملاء الصوتي Pixel Rambler لتحويل الكلام إلى نص سريعاً على الجهاز مع علامات ترقيم تلقائية."
- "نموذج التعرف الصوتي بلا اتصال"
- "تدعم en-US فقط مجموعة الميزات الكاملة.\n\nالإنجليزية: en-AU، en-CA، en-GB، en-IE، en-IN، en-SG، en-US\nالألمانية: de-AT، de-BE، de-CH، de-DE\nالفرنسية: fr-BE، fr-CA، fr-CH، fr-FR\nالإيطالية: it-CH، it-IT\nاليابانية: ja-JP\nالإسبانية: es-ES، es-US"
- "ادعم هذا المشروع على GitHub ������"
- "استغرق بناء هذه الميزة وقتاً وجهداً كبيرين. إذا نالت إعجابك وأفادتك، يُرجى دعم المشروع بنجمة على GitHub."
- "خدمات التعرف على الكلام وتحويل النص إلى كلام (مثبّتة)"
- "خدمات التعرف على الكلام وتحويل النص إلى كلام (غير مثبّتة)"
- "خدمات التعرف على الكلام وتحويل النص إلى كلام (تعذّر التحقق)"
- "الحزمة: com.google.android.tts. متطلب للكتابة الصوتية المتقدمة: تثبيت خدمات 'التعرف على الكلام وتحويل النص إلى كلام' وتنزيل نموذج التعرف الصوتي بلا اتصال لكل لغة تستخدمها. انقر لفتح صفحته على Google Play."
- "تعذّر فتح صفحة خدمات 'التعرف على الكلام وتحويل النص إلى كلام' على Google Play."
- "اللغات المنزّلة بلا اتصال"
- "جارٍ التحقق من اللغات المنزّلة بلا اتصال…"
- "لم يتم العثور على أي لغات منزّلة بلا اتصال."
- "لا يمكن لإصدار Android هذا الاستعلام عن اللغات المنزّلة بلا اتصال."
- "لا تتوفر خدمة تعرف صوتي على الجهاز."
- "تعذّرت قراءة اللغات المنزّلة بلا اتصال. تحقق منها في تطبيق الكتابة المباشرة (Live Transcribe)."
- "إدارة اللغات عبر تطبيق الكتابة المباشرة"
- "استخدم تطبيق الكتابة المباشرة (Live Transcribe) الرسمي من Google لتنزيل نماذج التعرف الصوتي بلا اتصال المطلوبة للكتابة الصوتية المتقدمة. في التطبيق، افتح الإعدادات ← المزيد من الإعدادات ← اللغة الأساسية.\nانقر لفتح التطبيق."
- "تعذّر فتح تطبيق الكتابة المباشرة أو صفحته على Google Play."
- "حزمة الإملاء الصوتي (مثبّتة)"
- "تفي حزمة %1$s المثبتة حالياً بمتطلبات حزمة APK للكتابة الصوتية المتقدمة."
- "متطلبات التثبيت (مستوفاة حالياً)"
- "لا يلزم أي تنزيل حالياً. بالنسبة للتحديثات المستقبلية أو إعادة التثبيت، يجب عليك استخدام حزمة مجمّعة (Bundle) أو حزم مجزأة (APKM) وتطبيق الترقيع عبر PixelBoard Patcher؛ فحزم APK المستقلة لن تعمل.\nانقر لعرض صفحة التنزيل على APKMirror"
- "حزمة الإملاء الصوتي (غير مثبّتة)"
- "لا تحتوي حزمة %1$s المثبتة حالياً على مكتبة libdictation_jni.so المطلوبة للكتابة الصوتية المتقدمة."
- "الحصول على حزمة مجمّعة أو مجزأة (APKM)"
- "احصل على حزمة مجمّعة أو مجزأة (APKM) وطبّق الترقيع عبر PixelBoard Patcher؛ فحزم APK المستقلة لن تعمل.\nانقر لفتح صفحة التنزيل على APKMirror"
- "حزمة الإملاء الصوتي (تعذّر التحقق)"
- "تعذّر فحص ملفات APK المثبتة لحزمة Gboard المحددة."
- "من غير الواضح حالياً ما إذا كان يلزم تنزيل آخر. تأكد من أنك استخدمت حزمة مجمّعة أو مجزأة (APKM) وطبّقت الترقيع عبر PixelBoard Patcher؛ فحزم APK المستقلة لن تعمل.\nانقر لعرض صفحة التنزيل على APKMirror"
- "تفعيل نمط المفاتيح المستديرة Material 3 Expressive (Belka)."
- "الرموز التعبيرية الأكثر استخداماً"
- "إظهار الرموز التعبيرية الأكثر استخداماً بدلاً من المستخدمة حديثاً في درج الرموز التعبيرية"
- "تفعيل خط Google Sans Flex على مفاتيح لوحة المفاتيح ونمط Material 3 Expressive."
- "إظهار شريحة التراجع الاستباقية في شريط الاقتراحات بعد التصحيح التلقائي وتعديلات النص."
- "إدارة مدة الاحتفاظ بالحافظة"
- "تكوين مدة الاحتفاظ بعناصر الحافظة"
- "إعدادات الحافظة غير متوفرة"
- "تعذر تحميل تفضيلات سجل الحافظة"
- "اختر مدة الاحتفاظ بالعناصر غير المثبتة"
- "أبداً (غير محدود / الحذف اليدوي فقط)"
- "التحقق من وجود تحديثات وعرض سجل التغييرات وتنزيل APK"
- "تحديثات مباشرة وسجلات التغيير وتنزيل APK من GitHub"
- "جارٍ التحقق من وجود تحديثات..."
- "جارٍ الاتصال بمستودع إصدارات GitHub..."
- "يتوفر إصدار جديد من PixelBoard للتنزيل."
- "جارٍ تنزيل APK عبر مدير التنزيل. تحقق من شريط الإشعارات لمعرفة التقدم."
- "تم تنزيل ملف APK للتحديث. اضغط على تثبيت أدناه."
- "PixelBoard v%1$s هو أحدث إصدار حالياً."
- "تعذر التحقق من وجود تحديثات"
- "تعذر الاتصال بـ GitHub. يرجى التحقق من اتصال الإنترنت الخاص بك."
- "اضغط على 'التحقق من وجود تحديثات' للاستعلام عن أحدث الإصدارات من GitHub."
- "افتح صفحة الإصدار في متصفحك"
- "عرض جميع الإصدارات على GitHub"
- "افتح صفحة الإصدارات في متصفحك"
- "التحقق التلقائي من التحديثات"
- "التحقق من الإصدارات الجديدة عند فتح إعدادات PixelBoard"
- "Aktifkan Alat Penulisan AI"
- "Tampilkan alat penulisan AI di strip saran untuk koreksi instan, penulisan ulang teks, dan saran cerdas."
- "Aktifkan Alat Penulisan AI di semua tata letak bahasa dan bidang masukan tanpa batasan."
- "Aktifkan Pengetikan Suara Lanjutan"
- "Aktifkan dikte suara Pixel Rambler untuk ucapan-ke-teks di perangkat yang cepat dengan tanda baca otomatis."
- "Aktifkan gaya tombol membulat Material 3 Expressive (Belka)."
- "Emoji yang sering digunakan"
- "Tampilkan emoji yang sering digunakan alih-alih emoji terbaru di laci emoji"
- "Tipografi Google Sans Flex"
- "Aktifkan font Google Sans Flex pada tombol keyboard dan gaya Material 3 Expressive."
- "Tampilkan chip Urungkan proaktif di strip saran setelah koreksi otomatis dan edit teks."
- "Gboard yeniden başlatılıyor"
- "Yapay Zeka Yazma Araçlarını Etkinleştir"
- "Anında düzeltme, metin yeniden yazma ve akıllı öneriler için öneri şeridinde Yapay Zeka yazma araçlarını gösterin."
- "Tüm dil düzenlerinde ve giriş alanlarında kısıtlama olmaksızın Yapay Zeka Yazma Araçlarını etkinleştirin."
- "Gelişmiş Sesle Yazmayı Etkinleştir"
- "Otomatik noktalama işaretleriyle hızlı cihaz içi konuşmayı metne dönüştürme için Pixel Rambler sesli diktesini etkinleştirin."
- "Material 3 Expressive yuvarlatılmış (Belka) tuş stilini etkinleştirin."
- "Emoji çekmecesinde son kullanılan emojiler yerine sık kullanılan emojileri göster"
- "Google Sans Flex tipografisi"
- "Klavye tuş başlıklarında Google Sans Flex yazı tipini ve Material 3 Expressive stilini etkinleştirin."
- "Otomatik düzeltme ve metin düzenlemelerinden sonra öneri şeridinde geri alma çipi gösterin."
- "Đang khởi động lại Gboard"
- "Bật công cụ viết bằng AI"
- "Hiển thị công cụ viết bằng AI trên dải gợi ý để sửa lỗi tức thì, viết lại văn bản và đề xuất thông minh."
- "Bật công cụ viết AI trên mọi bố cục ngôn ngữ và trường nhập mà không bị giới hạn."
- "Bật nhập liệu bằng giọng nói nâng cao"
- "Kích hoạt nhập liệu bằng giọng nói Pixel Rambler để chuyển giọng nói thành văn bản nhanh trên thiết bị với dấu câu tự động."
- "Bật kiểu phím bo tròn Material 3 Expressive (Belka)."
- "Biểu tượng cảm xúc thường dùng"
- "Hiển thị biểu tượng cảm xúc thường dùng thay vì biểu tượng gần đây trong ngăn biểu tượng"
- "Phông chữ Google Sans Flex"
- "Bật phông chữ Google Sans Flex trên các phím bàn phím và kiểu Material 3 Expressive."
- "Hiển thị chip Hoàn tác chủ động trong dải gợi ý sau khi tự động sửa và chỉnh sửa văn bản."
- "Ponowne uruchamianie Gboard"
- "Włącz narzędzia pisania AI"
- "Pokaż narzędzia pisania AI na pasku sugestii do natychmiastowej korekty, redagowania tekstu i inteligentnych podpowiedzi."
- "Obsługuj wszystkie klawiatury"
- "Włącz narzędzia pisania AI we wszystkich układach językowych i polach wprowadzania bez ograniczeń."
- "Włącz zaawansowane pisanie głosowe"
- "Aktywuj dyktowanie głosowe Pixel Rambler, aby szybko przetwarzać mowę na tekst na urządzeniu z automatyczną interpunkcją."
- "Włącz zaokrąglony styl klawiszy Material 3 Expressive (Belka)."
- "Często używane emotikony"
- "Pokaż często używane emotikony zamiast ostatnio używanych w panelu emotikonów"
- "Typografia Google Sans Flex"
- "Włącz czcionkę Google Sans Flex na klawiszach klawiatury i styl Material 3 Expressive."
- "Pokaż proaktywny kafelek Cofnij na pasku podpowiedzi po autokorekcie i edycji tekstu."
- "Geavanceerde instellingen"
- "Gboard wordt opnieuw gestart"
- "AI-schrijftools inschakelen"
- "Toon AI-schrijftools in de suggestiebalk voor directe proeflezing, herschrijven van tekst en slimme suggesties."
- "Alle toetsenborden ondersteunen"
- "Schakel AI-schrijftools in voor alle taallay-outs en invoervelden zonder beperkingen."
- "Geavanceerd spraakgestuurd typen inschakelen"
- "Activeer Pixel Rambler-spraakdictaat voor snelle spraak-naar-tekst op het apparaat met automatische interpunctie."
- "Schakel Material 3 Expressive afgeronde (Belka) toetsstijl in."
- "Toon veelgebruikte emoji's in plaats van recent gebruikte emoji's in het emojipaneel"
- "Google Sans Flex-typografie"
- "Schakel het lettertype Google Sans Flex op toetsen en Material 3 Expressive-stijl in."
- "Toon een proactieve Ongedaan maken-knop in de suggestiebalk na autocorrectie en bewerkingen."
- "เปิดใช้เครื่องมือเขียนด้วย AI"
- "แสดงเครื่องมือเขียนด้วย AI ในแถบคำแนะนำสำหรับการตรวจทาน แก้ไขข้อความ และคำแนะนำอัจฉริยะแบบทันที"
- "เปิดใช้เครื่องมือเขียนด้วย AI ในทุกรูปแบบแป้นพิมพ์ภาษาและช่องป้อนข้อมูลโดยไม่มีข้อจำกัด"
- "เปิดใช้การป้อนตามคำบอกด้วยเสียง Pixel Rambler เพื่อการแปลงเสียงพูดเป็นข้อความบนอุปกรณ์ที่รวดเร็วพร้อมเครื่องหมายวรรคตอนอัตโนมัติ"
- "เปิดใช้รูปแบบปุ่มโค้งมน Material 3 Expressive (Belka)"
- "ตัวพิมพ์ Google Sans Flex"
- "เปิดใช้ฟอนต์ Google Sans Flex บนแป้นคีย์บอร์ดและรูปแบบ Material 3 Expressive"
- "Увімкнути інструменти письма зі ШІ"
- "Показувати інструменти письма зі ШІ в рядку підказок для швидкого редагування, переписування тексту та розумних пропозицій."
- "Підтримка всіх клавіатур"
- "Увімкнути інструменти письма зі ШІ для всіх мовних розкладок і полів вводу без обмежень."
- "Увімкнути розширене голосове введення"
- "Активуйте голосове диктування Pixel Rambler для швидкого розпізнавання мови на пристрої з автоматичною пунктуацією."
- "Увімкнути закруглений стиль клавіш Material 3 Expressive (Belka)."
- "Часто використовувані емодзі"
- "Показувати часто використовувані емодзі замість нещодавніх на панелі емодзі"
- "Увімкнути шрифт Google Sans Flex на клавішах клавіатури та стиль Material 3 Expressive."
- "Показувати активний значок скасування на панелі підказок після автовиправлення та редагування."
- "Failed to dispatch tile preferences"
- "Speech Services recognition support callback reported error"
- "; waiting for timeout or a later support result"
- "Speech Services installed offline languages from"
- "Binary document export is unavailable"
- "All files access settings are unavailable"
- "Battery optimization settings are unavailable"
- "Binary document import is unavailable"
- "Folder picker is unavailable"
- "External URL navigation is unavailable"
- "Live Transcribe navigation is unavailable"
- "Speech Recognition & Synthesis store navigation is unavailable"
- "Target settings navigation is unavailable"
- "Target restart is unavailable"
- "Multi-choice dialog is unavailable"
- "initialize keyboard preview dialog"
- "show keyboard from preview"
- "notify keyboard preview dismissed"
- "notify keyboard preview shown"
- "Failed to show keyboard preview dialog"
- "Failed to resolve keyboard preview target packages"
- "Failed to resolve keyboard preview content padding"
- "update keyboard preview insets"
- "Failed to create keyboard preview input connection"
- "* **Enhanced Clipboard Retention & 100-Item Limit**: Retain unpinned clips for 24 hours by default, store up to 100 recent clips, and pick your duration (1h, 24h, 7d, 30d, Never) with honest duration labels across 83 languages (#129)\n* **Support for Gboard v18.6.3 & v18.5.3**: Full dual-version compatibility with signature bypass, AI writing tools, and Rambler dictation\n* **Clean Symbol Key Labels**: Fixed \"?attr/\" on question mark key and \"\\?123\" on switch key with automated resource sanitization\n* **Advanced Settings & Updates Navigation**: Restored settings menus and polished Material You interface with start alignment for LTR & RTL\n* **AI Writing Tools & Dictation Stability**: Rephrase, proofread, and continuous voice typing with automatic punctuation and cursor tracking"
- "You can still download releases directly via browser."
- "Open release page on GitHub"
- "Download is in progress. Check notification panel for status."
- "Update package is downloaded. Tap to begin installation."
- "Connecting to GitHub Releases repository…"
- "You're up to date • Checked"
- "Check for newer versions and changelogs"
- "See GitHub release notes for details."
- "View full changelog on GitHub"
- "Open GitHub release page"
- "Highlights and improvements in the upcoming update"
- "Akshay Kadam (@Akshayykadam)"
- "GitHub API returned HTTP"
- "Failed to open release URL:"
- "Install Permission Required"
- "To install downloaded updates directly, PixelBoard needs permission to install unknown apps. Please allow it in the next screen."
- "Failed to trigger APK install intent"
- "Could not open installer:"
- "Downloading PixelBoard update..."
- "Downloading PixelBoard v"
- "Failed to enqueue APK download"
- "Failed to start download:"
- "Failed to inspect completed download"
- "failed to apply flag override"
- ", original=false, enforced=true"
- "failed to evaluate signal"
- "failed to evaluate settings removal"
- "Failed to render AI Writing Tools settings screen"
- "command ambiguity capability failed"
- "classification regex version failed"
- "classifier modeless flag failed"
- "promoted local targeted-edit capability"
- "GenAI init client-type gate failed"
- "SmartEdit init client-type gate failed"
- "promoted transient clientType="
- "voice-command language merge failed"
- "GenAI init method c(manager,module)"
- "GenAI manager refresh retry failed"
- "merged voice-command languages="
- "voice-command proto reflection failed"
- "SmartEdit generator module restore failed"
- "restored missing SmartEdit generator module="
- "retried GenAI manager after Smart Dictation refresh restored="
- "SmartEdit module predicate failed"
- "Incorrect provider authority in manifest. Most likely due to a missing applicationId variable in application's build.gradle."
- "No context available. Manually call MlKit.initialize(), otherwise ML Kit will not be functional."
- "InputImage width and height should be at least 32!"
- "This detector is already closed!"
- "System did not find libogg_opus_encoder.so! Make sure your JVM explicitly loads this lib, particularly if you are on Android."
- "stop() called multiple times or without call to initialize()!"
- "Native OggOpusEncoder resources weren't cleaned up. You must call stop()!"

## 7. BINARY MEDIA, FONTS & RAW ASSETS (578)
- `assets/decision_rules.bin` (76 B)
- `assets/dexopt/baseline.prof` (16 KB)
- `assets/dexopt/baseline.profm` (306 B)
- `assets/emoji_en_us_20250115185814.zip` (88 KB)
- `assets/empty_asset_generated_by_bazel~` (0 B)
- `assets/interstitial_background_bubbles.gif` (29 KB)
- `assets/interstitial_foreground_beaker.gif` (33 KB)
- `assets/no_suggestions_background_ghost.gif` (48 KB)
- `assets/oscillating_ghost.gif` (19 KB)
- `assets/phenotype/com_google_android_gms_auth_account_client_package_metadata.binarypb` (68 B)
- `assets/phenotype/com_google_android_gms_clearcut_client_package_metadata.binarypb` (144 B)
- `assets/phenotype/com_google_android_gms_droidguardclient_package_metadata.binarypb` (104 B)
- `assets/phenotype/com_google_android_gms_icing_mdd_package_metadata.binarypb` (51 B)
- `assets/phenotype/com_google_android_gms_learning_package_metadata.binarypb` (68 B)
- `assets/phenotype/com_google_android_inputmethod_latin_package_metadata.binarypb` (171 B)
- `assets/phenotype/com_google_android_libraries_consentverifier_package_metadata.binarypb` (56 B)
- `assets/phenotype/com_google_android_libraries_performance_primes_package_metadata.binarypb` (80 B)
- `assets/theme/style_sheet_android_xr_dark.binarypb` (0 B)
- `assets/theme/style_sheet_android_xr_dark_border.binarypb` (0 B)
- `assets/theme/style_sheet_android_xr_light.binarypb` (0 B)
- `assets/theme/style_sheet_android_xr_light_border.binarypb` (0 B)
- `assets/theme/style_sheet_android_xr_rules.binarypb` (0 B)
- `assets/theme/style_sheet_android_xr_rules_border.binarypb` (5 KB)
- `assets/theme/style_sheet_color_black.binarypb` (430 B)
- `assets/theme/style_sheet_color_black_border.binarypb` (0 B)
- `assets/theme/style_sheet_color_blue.binarypb` (543 B)
- `assets/theme/style_sheet_color_blue_border.binarypb` (0 B)
- `assets/theme/style_sheet_color_blue_grey.binarypb` (574 B)
- `assets/theme/style_sheet_color_blue_grey_border.binarypb` (0 B)
- `assets/theme/style_sheet_color_brown.binarypb` (615 B)
- `assets/theme/style_sheet_color_brown_border.binarypb` (0 B)
- `assets/theme/style_sheet_color_common.binarypb` (1 KB)
- `assets/theme/style_sheet_color_cyan.binarypb` (533 B)
- `assets/theme/style_sheet_color_cyan_border.binarypb` (0 B)
- `assets/theme/style_sheet_color_deep_purple.binarypb` (514 B)
- `assets/theme/style_sheet_color_deep_purple_border.binarypb` (0 B)
- `assets/theme/style_sheet_color_expression_dark.binarypb` (81 B)
- `assets/theme/style_sheet_color_expression_light.binarypb` (138 B)
- `assets/theme/style_sheet_color_green.binarypb` (614 B)
- `assets/theme/style_sheet_color_green_border.binarypb` (0 B)
- `assets/theme/style_sheet_color_label_black.binarypb` (377 B)
- `assets/theme/style_sheet_color_label_white.binarypb` (340 B)
- `assets/theme/style_sheet_color_light_pink.binarypb` (492 B)
- `assets/theme/style_sheet_color_light_pink_border.binarypb` (0 B)
- `assets/theme/style_sheet_color_pink.binarypb` (471 B)
- `assets/theme/style_sheet_color_pink_border.binarypb` (0 B)
- `assets/theme/style_sheet_color_red.binarypb` (471 B)
- `assets/theme/style_sheet_color_red_border.binarypb` (0 B)
- `assets/theme/style_sheet_color_rules.binarypb` (2 KB)
- `assets/theme/style_sheet_color_rules_border.binarypb` (63 B)
- `assets/theme/style_sheet_color_sand.binarypb` (1 KB)
- `assets/theme/style_sheet_color_sand_border.binarypb` (0 B)
- `assets/theme/style_sheet_color_teal.binarypb` (470 B)
- `assets/theme/style_sheet_color_teal_border.binarypb` (0 B)
- `assets/theme/style_sheet_default.binarypb` (42 KB)
- `assets/theme/style_sheet_default_border.binarypb` (3 KB)
- `assets/theme/style_sheet_default_bottom_row_bottom_gap_4dp.binarypb` (39 B)
- `assets/theme/style_sheet_default_foldable_keyboard_width_large.binarypb` (47 B)
- `assets/theme/style_sheet_default_foldable_keyboard_width_large_portrait.binarypb` (47 B)
- `assets/theme/style_sheet_default_foldable_keyboard_width_medium.binarypb` (47 B)
- `assets/theme/style_sheet_default_foldable_keyboard_width_small.binarypb` (47 B)
- `assets/theme/style_sheet_default_light.binarypb` (4 KB)
- `assets/theme/style_sheet_default_no_key_shadow.binarypb` (150 B)
- `assets/theme/style_sheet_default_pill_shaped_key_border.binarypb` (1 KB)
- `assets/theme/style_sheet_default_pill_shaped_key_borderless.binarypb` (1 KB)
- `assets/theme/style_sheet_default_silk_key_press.binarypb` (230 B)
- `assets/theme/style_sheet_default_split_foldable_keyboard_width_large.binarypb` (47 B)
- `assets/theme/style_sheet_default_split_foldable_keyboard_width_medium.binarypb` (47 B)
- `assets/theme/style_sheet_default_split_foldable_keyboard_width_small.binarypb` (47 B)
- `assets/theme/style_sheet_default_split_tablet_keyboard_width_large.binarypb` (47 B)
- `assets/theme/style_sheet_default_split_tablet_keyboard_width_medium.binarypb` (47 B)
- `assets/theme/style_sheet_default_split_tablet_keyboard_width_small.binarypb` (47 B)
- `assets/theme/style_sheet_default_sw400.binarypb` (96 B)
- `assets/theme/style_sheet_default_sw600.binarypb` (47 B)
- `assets/theme/style_sheet_default_sw768.binarypb` (47 B)
- `assets/theme/style_sheet_default_tablet_keyboard_width_extra_large.binarypb` (47 B)
- `assets/theme/style_sheet_default_tablet_keyboard_width_large.binarypb` (47 B)
- `assets/theme/style_sheet_default_tablet_keyboard_width_medium.binarypb` (47 B)
- `assets/theme/style_sheet_default_tablet_keyboard_width_small.binarypb` (132 B)
- `assets/theme/style_sheet_dynamic_color_dark.binarypb` (1 KB)
- `assets/theme/style_sheet_dynamic_color_dark_border.binarypb` (0 B)
- `assets/theme/style_sheet_dynamic_color_light.binarypb` (1 KB)
- `assets/theme/style_sheet_dynamic_color_light_border.binarypb` (0 B)
- `assets/theme/style_sheet_dynamic_color_rules.binarypb` (26 KB)
- `assets/theme/style_sheet_dynamic_color_rules_border.binarypb` (348 B)
- `assets/theme/style_sheet_dynamic_compatible_themes_color_rules.binarypb` (0 B)
- `assets/theme/style_sheet_google_blue_dark.binarypb` (1 KB)
- `assets/theme/style_sheet_google_blue_dark_border.binarypb` (108 B)
- `assets/theme/style_sheet_google_blue_light.binarypb` (1 KB)
- `assets/theme/style_sheet_google_blue_light_border.binarypb` (108 B)
- `assets/theme/style_sheet_google_blue_rules.binarypb` (142 B)
- `assets/theme/style_sheet_gradient_dark_border_override.binarypb` (51 B)
- `assets/theme/style_sheet_gradient_dark_override.binarypb` (3 KB)
- `assets/theme/style_sheet_gradient_light_border_override.binarypb` (51 B)
- `assets/theme/style_sheet_gradient_light_override.binarypb` (3 KB)
- `assets/theme/style_sheet_holo_blue.binarypb` (988 B)
- `assets/theme/style_sheet_holo_blue_border.binarypb` (0 B)
- `assets/theme/style_sheet_holo_rules.binarypb` (574 B)
- `assets/theme/style_sheet_holo_white.binarypb` (2 KB)
- `assets/theme/style_sheet_holo_white_border.binarypb` (0 B)
- `assets/theme/style_sheet_landscape_user_image_border_override.binarypb` (0 B)
- `assets/theme/style_sheet_landscape_user_image_override.binarypb` (1 KB)
- `assets/theme/style_sheet_material3_dark.binarypb` (1 KB)
- `assets/theme/style_sheet_material3_dark_border.binarypb` (88 B)
- `assets/theme/style_sheet_material3_light.binarypb` (1 KB)
- `assets/theme/style_sheet_material3_light_border.binarypb` (88 B)
- `assets/theme/style_sheet_material_dark.binarypb` (1 KB)
- `assets/theme/style_sheet_material_dark_border.binarypb` (229 B)
- `assets/theme/style_sheet_material_light.binarypb` (1 KB)
- `assets/theme/style_sheet_material_light_border.binarypb` (121 B)
- `assets/theme/style_sheet_material_rules.binarypb` (363 B)
- `assets/theme/style_sheet_no_background.binarypb` (91 B)
- `assets/theme/style_sheet_oppo_override.binarypb` (1 KB)
- `assets/theme/style_sheet_xiaomi_border_override.binarypb` (1 KB)
- `assets/theme/style_sheet_xiaomi_override.binarypb` (3 KB)
- `assets/theme/theme_package_metadata_android_xr_dark_base.binarypb` (547 B)
- `assets/theme/theme_package_metadata_android_xr_light_base.binarypb` (554 B)
- `assets/theme/theme_package_metadata_color_black.binarypb` (273 B)
- `assets/theme/theme_package_metadata_color_blue.binarypb` (271 B)
- `assets/theme/theme_package_metadata_color_blue_grey.binarypb` (281 B)
- `assets/theme/theme_package_metadata_color_brown.binarypb` (273 B)
- `assets/theme/theme_package_metadata_color_cyan.binarypb` (274 B)
- `assets/theme/theme_package_metadata_color_deep_purple.binarypb` (285 B)
- `assets/theme/theme_package_metadata_color_green.binarypb` (273 B)
- `assets/theme/theme_package_metadata_color_light_pink.binarypb` (286 B)
- `assets/theme/theme_package_metadata_color_pink.binarypb` (271 B)
- `assets/theme/theme_package_metadata_color_red.binarypb` (269 B)
- `assets/theme/theme_package_metadata_color_sand.binarypb` (274 B)
- `assets/theme/theme_package_metadata_color_teal.binarypb` (271 B)
- `assets/theme/theme_package_metadata_dynamic_color_dark_base.binarypb` (443 B)
- `assets/theme/theme_package_metadata_dynamic_color_light_base.binarypb` (448 B)
- `assets/theme/theme_package_metadata_google_blue_dark.binarypb` (239 B)
- `assets/theme/theme_package_metadata_google_blue_light.binarypb` (243 B)
- `assets/theme/theme_package_metadata_holo_blue.binarypb` (304 B)
- `assets/theme/theme_package_metadata_holo_white.binarypb` (306 B)
- `assets/theme/theme_package_metadata_material3_dark_base.binarypb` (460 B)
- `assets/theme/theme_package_metadata_material3_light_base.binarypb` (467 B)
- `assets/theme/theme_package_metadata_material_dark.binarypb` (274 B)
- `assets/theme/theme_package_metadata_material_light.binarypb` (279 B)
- `assets/theme/theme_package_metadata_no_background.binarypb` (36 B)
- `res/-5N.png` (150 B)
- `res/-B9.png` (281 B)
- `res/-NY.png` (318 B)
- `res/-Qo.png` (205 B)
- `res/-v_.webp` (630 B)
- `res/-x5.jpg` (4 KB)
- `res/0MX.png` (360 B)
- `res/0Mt.webp` (656 B)
- `res/0cZ.9.png` (267 B)
- `res/0cs.png` (225 B)
- `res/0x8.9.png` (209 B)
- `res/0z9.png` (596 B)
- `res/14U.webp` (348 B)
- `res/1GF.png` (491 B)
- `res/1If.9.png` (2 KB)
- `res/1JK.9.png` (1 KB)
- `res/1PP.webp` (772 B)
- `res/1Wf.webp` (614 B)
- `res/1_C.jpg` (67 KB)
- `res/1ay.webp` (176 B)
- `res/1e9.9.png` (171 B)
- `res/1fe.webp` (820 B)
- `res/1nU.webp` (428 B)
- `res/271.png` (711 B)
- `res/29-.webp` (194 B)
- `res/2Gv.webp` (358 B)
- `res/2PF.png` (262 B)
- `res/2dI.png` (145 B)
- `res/2lq.png` (279 B)
- `res/2r7.webp` (326 B)
- `res/33x.9.png` (541 B)
- `res/34z.webp` (246 B)
- `res/3Tt.webp` (434 B)
- `res/3b_.webp` (170 B)
- `res/3u9.9.png` (258 B)
- `res/42p.9.png` (214 B)
- `res/49h.png` (595 B)
- `res/4Cv.png` (255 B)
- `res/4Rk.webp` (1 KB)
- `res/4kk.png` (201 B)
- `res/4wd.webp` (682 B)
- `res/59B.webp` (178 B)
- `res/5Dk.9.png` (272 B)
- `res/5HX.webp` (526 B)
- `res/5U-.png` (396 B)
- `res/5_5.webp` (184 B)
- `res/5x7.webp` (258 B)
- `res/62z.9.png` (210 B)
- `res/65N.9.png` (235 B)
- `res/6FA.webp` (130 B)
- `res/6JA.png` (222 B)
- `res/6_t.webp` (316 B)
- `res/6tg.png` (227 B)
- `res/6tz.webp` (6 KB)
- `res/7-i.webp` (182 B)
- `res/71S.png` (342 B)
- `res/727.png` (974 B)
- `res/7Br.webp` (420 B)
- `res/7Cu.9.png` (430 B)
- `res/7Ib.webp` (450 B)
- `res/7It.9.png` (345 B)
- `res/7MP.webp` (458 B)
- `res/7_t.9.png` (813 B)
- `res/7iE.png` (464 B)
- `res/7od.9.png` (525 B)
- `res/86Q.png` (741 B)
- `res/8Zv.png` (340 B)
- `res/8hL.png` (946 B)
- `res/8ha.9.png` (207 B)
- `res/8wm.png` (222 B)
- `res/91l.webp` (386 B)
- `res/94H.png` (472 B)
- `res/9NG.9.png` (187 B)
- `res/9Xj.9.png` (192 B)
- `res/9nv.9.png` (178 B)
- `res/9o6.webp` (642 B)
- `res/9xi.webp` (4 KB)
- `res/9zF.png` (593 B)
- `res/A9o.webp` (304 B)
- `res/ACT.webp` (1 KB)
- `res/ANo.webp` (704 B)
- `res/Aq_.webp` (408 B)
- `res/B7k.webp` (130 B)
- `res/BGS.9.png` (190 B)
- `res/BLb.9.png` (229 B)
- `res/BM2.png` (159 B)
- `res/BOH.png` (125 B)
- `res/BYm.webp` (592 B)
- `res/BcE.webp` (410 B)
- `res/BnN.webp` (232 B)
- `res/C3l.jpg` (9 KB)
- `res/C8N.webp` (508 B)
- `res/CKS.9.png` (244 B)
- `res/CR2.webp` (320 B)
- `res/Cz1.webp` (390 B)
- `res/DLp.9.png` (178 B)
- `res/DO_.webp` (290 B)
- `res/D_t.9.png` (178 B)
- `res/Dbg.png` (114 B)
- `res/E7h.webp` (374 B)
- `res/EA2.9.png` (200 B)
- `res/ECP.png` (404 B)
- `res/EJy.webp` (3 KB)
- `res/EPI.png` (310 B)
- `res/ERa.webp` (626 B)
- `res/ES6.webp` (184 B)
- `res/FGs.webp` (328 B)
- `res/FKo.webp` (2 KB)
- `res/FNl.webp` (176 B)
- `res/FWy.png` (307 B)
- `res/Fhs.webp` (280 B)
- `res/Fj6.webp` (402 B)
- `res/G29.9.png` (1 KB)
- `res/GJx.webp` (1 KB)
- `res/GNa.png` (270 B)
- `res/GQD.webp` (426 B)
- `res/GYm.webp` (132 B)
- `res/GfA.png` (984 B)
- `res/GtE.9.png` (202 B)
- `res/Gw_.webp` (120 B)
- `res/H-I.png` (203 B)
- `res/H9F.webp` (974 B)
- `res/HMz.jpg` (16 KB)
- `res/HTT.webp` (354 B)
- `res/HXg.webp` (3 KB)
- `res/HXl.webp` (198 B)
- `res/Hxk.png` (167 B)
- `res/IKi.webp` (214 B)
- `res/IQS.webp` (618 B)
- `res/IQq.webp` (166 B)
- `res/IUK.webp` (186 B)
- `res/IXv.9.png` (1 KB)
- `res/IYz.webp` (6 KB)
- `res/InQ.webp` (442 B)
- `res/J52.webp` (1 KB)
- `res/JJc.9.png` (280 B)
- `res/JN5.webp` (280 B)
- `res/JO3.png` (198 B)
- `res/JTB.webp` (152 B)
- `res/J_p.png` (290 B)
- `res/JiX.webp` (318 B)
- `res/JjT.webp` (218 B)
- `res/JwZ.webp` (844 B)
- `res/K5t.webp` (222 B)
- `res/KH3.9.png` (618 B)
- `res/KMr.png` (415 B)
- `res/KQg.png` (179 B)
- `res/KVk.webp` (212 B)
- `res/KWq.webp` (480 B)
- `res/K_M.png` (812 B)
- `res/K_h.9.png` (216 B)
- `res/L0S.webp` (1 KB)
- `res/Lia.9.png` (1 KB)
- `res/MCZ.webp` (146 B)
- `res/MFp.9.png` (2 KB)
- `res/MQE.png` (513 B)
- `res/MSs.webp` (150 B)
- `res/MUl.webp` (292 B)
- `res/MdK.webp` (118 B)
- `res/MdO.png` (179 B)
- `res/Myo.webp` (384 B)
- `res/NAx.9.png` (2 KB)
- `res/NGs.png` (322 B)
- `res/NWS.png` (577 B)
- `res/NZ3.9.png` (182 B)
- `res/NkI.9.png` (776 B)
- `res/Noy.9.png` (199 B)
- `res/Nvw.webp` (274 B)
- `res/OCJ.webp` (134 B)
- `res/OU_.webp` (490 B)
- `res/OYv.webp` (152 B)
- `res/Ok9.jpg` (10 KB)
- `res/P7U.webp` (314 B)
- `res/PIr.webp` (210 B)
- `res/PPv.webp` (236 B)
- `res/Pal.9.png` (738 B)
- `res/Pbs.png` (631 B)
- `res/Pg8.9.png` (207 B)
- `res/PvA.webp` (130 B)
- `res/QBm.webp` (620 B)
- `res/QJr.9.png` (189 B)
- `res/QPs.webp` (450 B)
- `res/R71.png` (198 B)
- `res/RV0.png` (563 B)
- `res/Rt_.webp` (484 B)
- `res/S4H.webp` (334 B)
- `res/SHI.webp` (372 B)
- `res/STy.webp` (408 B)
- `res/SVj.9.png` (211 B)
- `res/SWy.webp` (394 B)
- `res/Sal.webp` (370 B)
- `res/SuS.9.png` (178 B)
- `res/TE1.webp` (402 B)
- `res/TE3.webp` (506 B)
- `res/TEu.png` (298 B)
- `res/TEv.webp` (178 B)
- `res/Tcw.webp` (136 B)
- `res/Thx.png` (785 B)
- `res/TjC.9.png` (327 B)
- `res/Tks.png` (400 B)
- `res/Tt8.png` (409 B)
- `res/Tzl.png` (167 B)
- `res/U9q.webp` (228 B)
- `res/UEu.9.png` (222 B)
- `res/UGG.webp` (348 B)
- `res/URI.png` (422 B)
- `res/UWP.webp` (666 B)
- `res/Uic.webp` (500 B)
- `res/Uiz.webp` (390 B)
- `res/Unh.webp` (334 B)
- `res/UvU.png` (276 B)
- `res/VGJ.png` (150 B)
- `res/VMO.webp` (234 B)
- `res/VWl.png` (1 KB)
- `res/Vbh.webp` (138 B)
- `res/W48.9.png` (217 B)
- `res/W5C.webp` (534 B)
- `res/W5s.webp` (2 KB)
- `res/WaJ.webp` (222 B)
- `res/WhA.png` (171 B)
- `res/Wr0.png` (335 B)
- `res/Wwp.webp` (5 KB)
- `res/Wzh.png` (196 B)
- `res/X-X.webp` (218 B)
- `res/X3M.9.png` (221 B)
- `res/X4d.9.png` (187 B)
- `res/XCu.webp` (384 B)
- `res/XEj.webp` (832 B)
- `res/XVg.webp` (168 B)
- `res/XcY.webp` (1 KB)
- `res/XrM.webp` (246 B)
- `res/Xtz.webp` (186 B)
- `res/Y1L.webp` (288 B)
- `res/Y7y.9.png` (212 B)
- `res/YGb.9.png` (203 B)
- `res/YQE.webp` (456 B)
- `res/YsU.png` (1 KB)
- `res/Ytq.9.png` (209 B)
- `res/YwO.9.png` (186 B)
- `res/Z85.png` (420 B)
- `res/ZCC.webp` (5 KB)
- `res/ZDJ.png` (222 B)
- `res/ZIo.png` (681 B)
- `res/ZNQ.9.png` (229 B)
- `res/ZUb.webp` (100 B)
- `res/Zr-.webp` (928 B)
- `res/ZrU.webp` (452 B)
- `res/ZsE.webp` (176 B)
- `res/ZsT.webp` (322 B)
- `res/Zuf.webp` (216 B)
- `res/_3R.webp` (518 B)
- `res/_4l.webp` (638 B)
- `res/_Cv.webp` (262 B)
- `res/_gP.webp` (690 B)
- `res/_qt.png` (173 B)
- `res/a8F.png` (930 B)
- `res/aLG.png` (920 B)
- `res/aO5.webp` (186 B)
- `res/aQv.webp` (7 KB)
- `res/aUy.9.png` (448 B)
- `res/ae0.webp` (584 B)
- `res/ai7.png` (490 B)
- `res/akw.webp` (584 B)
- `res/am6.webp` (740 B)
- `res/arF.png` (391 B)
- `res/bXe.9.png` (244 B)
- `res/bb5.png` (412 B)
- `res/bo8.webp` (128 B)
- `res/cGO.webp` (4 KB)
- `res/cKC.webp` (718 B)
- `res/ck4.png` (496 B)
- `res/ctj.webp` (876 B)
- `res/cuu.webp` (102 B)
- `res/cy5.webp` (170 B)
- `res/d2v.webp` (682 B)
- `res/d3e.png` (432 B)
- `res/d56.9.png` (851 B)
- `res/dBF.webp` (650 B)
- `res/dMC.ttf` (100 KB)
- `res/dW-.png` (267 B)
- `res/dYM.png` (404 B)
- `res/deD.webp` (292 B)
- `res/doN.webp` (92 B)
- `res/e2_.webp` (236 B)
- `res/eGa.webp` (294 B)
- `res/eLa.webp` (274 B)
- `res/eMK.webp` (964 B)
- `res/eOm.webp` (316 B)
- `res/eRH.webp` (1 KB)
- `res/eRv.png` (356 B)
- `res/eTZ.9.png` (318 B)
- `res/e_z.png` (332 B)
- `res/ejd.9.png` (167 B)
- `res/ejf.webp` (600 B)
- `res/ena.webp` (560 B)
- `res/epV.webp` (120 B)
- `res/evJ.9.png` (228 B)
- `res/evq.webp` (188 B)
- `res/fCt.webp` (448 B)
- `res/fJu.webp` (340 B)
- `res/fLo.webp` (232 B)
- `res/fMc.9.png` (825 B)
- `res/g-p.png` (585 B)
- `res/g0j.webp` (600 B)
- `res/gGE.webp` (470 B)
- `res/gRY.webp` (172 B)
- `res/gZc.9.png` (524 B)
- `res/ghh.webp` (504 B)
- `res/gj2.9.png` (237 B)
- `res/glA.png` (198 B)
- `res/gp-.png` (193 B)
- `res/gtS.9.png` (205 B)
- `res/h75.9.png` (1 KB)
- `res/hE7.webp` (1 KB)
- `res/hLk.webp` (1 KB)
- `res/hOk.png` (113 B)
- `res/hZl.9.png` (167 B)
- `res/heC.webp` (562 B)
- `res/hhV.9.png` (212 B)
- `res/i6F.9.png` (186 B)
- `res/iCV.png` (1 KB)
- `res/iDB.png` (510 B)
- `res/iL5.webp` (472 B)
- `res/iOt.png` (228 B)
- `res/iQj.png` (489 B)
- `res/iRh.9.png` (484 B)
- `res/iXq.webp` (372 B)
- `res/io7.9.png` (1 KB)
- `res/j4u.png` (785 B)
- `res/jIi.png` (188 B)
- `res/jS-.9.png` (236 B)
- `res/jSZ.9.png` (167 B)
- `res/jWx.png` (753 B)
- `res/k0w.png` (496 B)
- `res/kJJ.9.png` (208 B)
- `res/kp-.png` (224 B)
- `res/l6W.webp` (468 B)
- `res/l6m.webp` (442 B)
- `res/lPz.9.png` (194 B)
- `res/lWL.webp` (178 B)
- `res/lbx.webp` (470 B)
- `res/ldf.png` (706 B)
- `res/ly0.png` (272 B)
- `res/m0K.png` (267 B)
- `res/mDL.webp` (522 B)
- `res/mK9.webp` (304 B)
- `res/mmw.9.png` (345 B)
- `res/mxH.webp` (334 B)
- `res/nIJ.9.png` (207 B)
- `res/nSu.webp` (304 B)
- `res/nVX.webp` (232 B)
- `res/ncH.webp` (626 B)
- `res/nf7.png` (1 KB)
- `res/nhl.png` (945 B)
- `res/nmi.webp` (268 B)
- `res/not.webp` (1 KB)
- `res/ns_.png` (202 B)
- `res/nyE.webp` (198 B)
- `res/o9y.9.png` (260 B)
- `res/oFy.webp` (2 KB)
- `res/oT8.webp` (396 B)
- `res/o_c.png` (651 B)
- `res/oca.webp` (8 KB)
- `res/ohV.webp` (438 B)
- `res/opy.9.png` (286 B)
- `res/oq2.webp` (290 B)
- `res/pBZ.png` (150 B)
- `res/pNI.png` (150 B)
- `res/pQe.webp` (3 KB)
- `res/pYB.webp` (418 B)
- `res/pk9.png` (275 B)
- `res/psu.9.png` (178 B)
- `res/pyy.9.png` (217 B)
- `res/qDp.9.png` (2 KB)
- `res/qNx.webp` (208 B)
- `res/qVT.webp` (992 B)
- `res/qbm.png` (263 B)
- `res/qg2.png` (1 KB)
- `res/qjR.webp` (480 B)
- `res/qpl.png` (197 B)
- `res/qrn.webp` (182 B)
- `res/rUZ.png` (128 B)
- `res/rhN.webp` (72 B)
- `res/rjI.9.png` (1 KB)
- `res/s0a.png` (403 B)
- `res/s3O.9.png` (245 B)
- `res/sIq.webp` (464 B)
- `res/sYo.webp` (400 B)
- `res/sYu.webp` (160 B)
- `res/sgH.webp` (200 B)
- `res/sgl.9.png` (226 B)
- `res/tGL.png` (476 B)
- `res/tSN.png` (321 B)
- `res/tU0.9.png` (208 B)
- `res/tZh.9.png` (198 B)
- `res/tcg.png` (3 KB)
- `res/te1.png` (278 B)
- `res/u01.png` (179 B)
- `res/u3N.png` (513 B)
- `res/u43.webp` (188 B)
- `res/uLY.9.png` (966 B)
- `res/uNd.webp` (312 B)
- `res/uO7.png` (122 B)
- `res/uRn.webp` (412 B)
- `res/ujg.webp` (864 B)
- `res/ujo.9.png` (196 B)
- `res/up5.png` (222 B)
- `res/ut7.9.png` (754 B)
- `res/uu2.9.png` (204 B)
- `res/v-p.webp` (212 B)
- `res/v4k.9.png` (208 B)
- `res/vMq.webp` (5 KB)
- `res/vYZ.webp` (828 B)
- `res/ver.webp` (218 B)
- `res/vzR.9.png` (181 B)
- `res/w9k.png` (645 B)
- `res/wLL.9.png` (437 B)
- `res/wUc.png` (167 B)
- `res/w_V.png` (214 B)
- `res/wwa.webp` (336 B)
- `res/x-a.webp` (120 B)
- `res/x3E.9.png` (212 B)
- `res/xHp.png` (186 B)
- `res/xRU.9.png` (194 B)
- `res/xVN.webp` (682 B)
- `res/xem.webp` (552 B)
- `res/yCY.webp` (298 B)
- `res/yHJ.9.png` (184 B)
- `res/yJ8.png` (3 KB)
- `res/yYT.9.png` (186 B)
- `res/ygK.9.png` (395 B)
- `res/z98.9.png` (417 B)
- `res/zAJ.png` (127 B)
- `res/zEr.png` (324 B)
- `res/zVW.9.png` (2 KB)
- `res/zav.webp` (584 B)
- `res/zbi.webp` (286 B)
- `res/zeC.webp` (140 B)

## 8. COMPLETE APP PACKAGE & CLASS MAP
- **com.akshaykadam.pixelboard.extension** (2): BuildConfig, GboardPatchExtension
- **com.akshaykadam.pixelboard.extension.accessibility** (2): GboardFeaturesMenuAccessibilityRuntime, GboardFeaturesMenuAccessibilityRuntime$1
- **com.akshaykadam.pixelboard.extension.advancedvoice** (19): GboardAdvancedVoice1803Policy, GboardAdvancedVoice1803Runtime, GboardAdvancedVoice1803RuntimeSettings, GboardAdvancedVoice1803StockPolicy, GboardAdvancedVoiceSettings, GboardAdvancedVoiceSettingsFeature, GboardAdvancedVoiceSettingsFeature-IA, GboardDictationPayloadDetector, GboardLanguageDownloadGuard, GboardOfflineSpeechLanguageFormatter, GboardSpeechServicesDetector, GboardVoiceInputMode, GboardAdvancedVoice1803Runtime$Handles, GboardAdvancedVoice1803RuntimeSettings$Snapshot, GboardAdvancedVoiceSettingsFeature$1, GboardAdvancedVoiceSettingsFeature$PayloadGuidance, GboardDictationPayloadDetector$Detection, GboardDictationPayloadDetector$Status, GboardSpeechServicesDetector$Status
- **com.akshaykadam.pixelboard.extension.clipboard** (5): GboardClipboardHistoryRuntime, GboardClipboardHistorySettings, GboardClipboardHistorySettingsFeature, GboardClipboardRetentionTextRuntime, GboardClipboardSyncRuntime
- **com.akshaykadam.pixelboard.extension.emoji** (1): GboardCandidateEmojiRuntime
- **com.akshaykadam.pixelboard.extension.keyboard** (2): GboardAiVoiceSettingsGroupFeature, GboardKeyboardRuntime
- **com.akshaykadam.pixelboard.extension.rambler** (6): GboardRambler1803OfficialSelectionRuntime, GboardRambler1803StockPolicy, GboardRamblerDictationRuntime, GboardRamblerMinimizeKeyRuntime, GboardRamblerRotationGrace, GboardRamblerRotationGrace$1
- **com.akshaykadam.pixelboard.extension.settings** (86): GboardEmojiSettings, GboardFeatureGroup, GboardGoogleSansSettings, GboardManagedDialogRunner, GboardPatchesFeatureAvailability, GboardPatchesNavigationPath, GboardPatchesSettings, GboardPatchesSettingsActivity, GboardPatchesSettingsContract, GboardPatchesSettingsFeatureRegistry, GboardPatchesSettingsOrchestrator, GboardPatchesSettingsOrchestrator-IA, GboardPatchesSettingsProvider, GboardPatchesSettingsScrollState, GboardRestartCrashRecoveryGuard, GboardRoundedKeysSettings, GboardSettingsLocaleManager, GboardSettingsText, GboardSettingsTextCatalog, GboardTilePreferencesActivity, GboardUndoSettings, GboardPatchesSettings$$ExternalSyntheticApiModelOutline0, GboardPatchesSettingsActivity$1, GboardPatchesSettingsActivity$2, GboardPatchesSettingsActivity$3, GboardPatchesSettingsActivity$4, GboardPatchesSettingsActivity$5, GboardPatchesSettingsActivity$6, GboardPatchesSettingsActivity$7, GboardPatchesSettingsActivity$8, GboardPatchesSettingsActivity$AccessibleRow, GboardPatchesSettingsActivity$Material3SwitchThumbDrawable, GboardPatchesSettingsActivity$Material3SwitchTrackDrawable, GboardPatchesSettingsActivity$Palette, GboardPatchesSettingsActivity$PendingBinaryDocumentWrite, GboardPatchesSettingsActivity$PendingTextDocumentWrite, GboardPatchesSettingsContract$ActionRow, GboardPatchesSettingsContract$BinaryDocument, GboardPatchesSettingsContract$BinaryDocumentConsumer, GboardPatchesSettingsContract$BooleanValueConsumer, GboardPatchesSettingsContract$CommandRow, GboardPatchesSettingsContract$DangerRow, GboardPatchesSettingsContract$DetailRow, GboardPatchesSettingsContract$Feature, GboardPatchesSettingsContract$Feature$-CC, GboardPatchesSettingsContract$FeatureHost, GboardPatchesSettingsContract$FeatureHost$-CC, GboardPatchesSettingsContract$Host, GboardPatchesSettingsContract$Host$-CC, GboardPatchesSettingsContract$InfoRow, GboardPatchesSettingsContract$Intent, GboardPatchesSettingsContract$ManagedDialogAction, GboardPatchesSettingsContract$NavigationRow, GboardPatchesSettingsContract$OfflineSpeechLanguages, GboardPatchesSettingsContract$OfflineSpeechLanguages$Status, GboardPatchesSettingsContract$PanelStyle, GboardPatchesSettingsContract$PositiveIntegerConsumer, GboardPatchesSettingsContract$PreviewImage, GboardPatchesSettingsContract$PreviewLayout, GboardPatchesSettingsContract$PreviewMedia, GboardPatchesSettingsContract$PreviewSpec, GboardPatchesSettingsContract$PreviewVideo, GboardPatchesSettingsContract$PrimaryCommandRow, GboardPatchesSettingsContract$RadioRow, GboardPatchesSettingsContract$RefreshPolicy, GboardPatchesSettingsContract$RefreshScope, GboardPatchesSettingsContract$Row, GboardPatchesSettingsContract$Screen, GboardPatchesSettingsContract$Section, GboardPatchesSettingsContract$SectionStyle, GboardPatchesSettingsContract$SelectorRow, GboardPatchesSettingsContract$StatusBlock, GboardPatchesSettingsContract$StatusTone, GboardPatchesSettingsContract$StringListConsumer, GboardPatchesSettingsContract$StringValueConsumer, GboardPatchesSettingsContract$SwitchRow, GboardPatchesSettingsContract$TextValueConsumer, GboardPatchesSettingsContract$ToggleAction, GboardPatchesSettingsContract$ToggleRow, GboardPatchesSettingsOrchestrator$1, GboardPatchesSettingsOrchestrator$Effect, GboardPatchesSettingsOrchestrator$EffectKind, GboardPatchesSettingsOrchestrator$Event, GboardPatchesSettingsOrchestrator$Event$Kind, GboardPatchesSettingsOrchestrator$State, GboardPatchesSettingsOrchestrator$Transition
- **com.akshaykadam.pixelboard.extension.settings.keyboardpreview** (4): GboardKeyboardPreviewController, GboardKeyboardPreviewController$KeyboardIconDrawable, GboardKeyboardPreviewController$RichContentSinkEditText, GboardKeyboardPreviewController$RichContentSinkEditText$1
- **com.akshaykadam.pixelboard.extension.updater** (8): PixelBoardUpdateFeature, PixelBoardUpdateManager, ReleaseInfo, PixelBoardUpdateFeature$1, PixelBoardUpdateManager$1, PixelBoardUpdateManager$Status, PixelBoardUpdateManager$UpdateCallback, ReleaseInfo$Highlight
- **com.akshaykadam.pixelboard.extension.writingtools** (13): GboardAiWritingToolsDeviceSupport, GboardAiWritingToolsOfficialPreferences, GboardAiWritingToolsRuntime, GboardAiWritingToolsRuntime-IA, GboardAiWritingToolsSettings, GboardAiWritingToolsSettingsFeature, GboardAiWritingToolsVoiceCommandPolicy, GboardAiWritingToolsVoiceCommandRuntime, GboardAiWritingToolsOfficialPreferences$Snapshot, GboardAiWritingToolsRuntime$1, GboardAiWritingToolsRuntime$BackendDecision, GboardAiWritingToolsSettings$Snapshot, GboardAiWritingToolsVoiceCommandRuntime$GenAiInitCall
- **com.android.inputmethod.latin** (1): LatinIME
- **com.android.inputmethod.latin.spellcheck** (1): AndroidSpellCheckerService
- **com.google.mlkit.common.internal** (3): CommonComponentRegistrar, MlKitComponentDiscoveryService, MlKitInitProvider
- **com.google.mlkit.vision.common.internal** (2): MobileVisionBase, VisionCommonRegistrar
- **com.google.mlkit.vision.text** (1): TextRecognizer
- **com.google.mlkit.vision.text.internal** (1): TextRegistrar
- **com.akshaykadam.pixelboard.extension.core** (2): PatchedServiceBridge, PatchedServiceBridge$OnServiceBoundListener
- **com.google.audio.hearing.common** (1): OggOpusEncoder

