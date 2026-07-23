# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.kts.

# Keep PDF generator
-keep class com.contratoapp.pdf.** { *; }
-keep class com.contratoapp.data.** { *; }
