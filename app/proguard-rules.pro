# Add project specific ProGuard rules here.
# You can control the set of applied configuration files using the
# proguardFiles setting in build.gradle.
#
# For more details, see
#   http://developer.android.com/guide/developing/tools/proguard.html

# Android framework

-keep public class * extends android.app.Activity
-keep public class * extends android.app.Fragment
-keep public class * extends androidx.fragment.app.Fragment

# AndroidX librairies

-keep class androidx.appcompat.** { *; }
-keep interface androidx.appcompat.** { *; }
-keep class androidx.appcompat.** { *; }
-keep interface androidx.appcompat.** { *; }

-keep class androidx.appcompat.widget.SearchView { *; }
-keep class android.support.v7.widget.SearchView { *; }

# Kotlin framework

-dontwarn kotlin.**

# Data classes

-keepclassmembers class fr.yochi376.pregnancyfood.core.model.** {
  <init>(...);
  <fields>;
}

# Moshi library

-dontwarn org.jetbrains.annotations.**
-keep class kotlin.Metadata { *; }
