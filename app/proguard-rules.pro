# CodeShield ProGuard Rules

# Keep all CodeShield classes
-keep class com.codeshield.** { *; }

# Keep Android framework classes
-keep class android.** { *; }

# Keep Kotlin classes
-keep class kotlin.** { *; }

# Keep AndroidX classes
-keep class androidx.** { *; }

# Keep all native methods
-keepclasseswithmembernames class * {
    native <methods>;
}

# Keep custom views
-keepclasseswithmembers class * {
    public <init>(android.content.Context, android.util.AttributeSet);
}

# Keep R classes
-keepclassmembers class **.R$* {
    public static <fields>;
}

# Remove logging in release builds
-assumenosideeffects class android.util.Log {
    public static *** d(...);
    public static *** v(...);
    public static *** i(...);
}
