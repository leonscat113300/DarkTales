# DarkTales release proguard rules
-keep class com.darktales.app.data.StoryImages { *; }
-keepclassmembers class com.darktales.app.data.AppStore$* { *; }
-dontwarn org.bouncycastle.**
-dontwarn org.conscrypt.**
-dontwarn org.openjsse.**
