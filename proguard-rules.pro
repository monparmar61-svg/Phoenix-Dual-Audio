# ProGuard / R8 rules for Phoenix Audio Studio (com.phoenix.dualaudio)

# Keep model classes and public diagnostic enums
-keep class com.phoenix.dualaudio.model.** { *; }

# Keep audio engine classes (includes guarded reflection check for OEM dual-audio verification)
-keepclassmembers class com.phoenix.dualaudio.audio.DualAudioCapabilityChecker {
    *;
}

# Preserve line numbers for readable crash diagnostics
-keepattributes SourceFile,LineNumberTable
-renamesourcefileattribute SourceFile
