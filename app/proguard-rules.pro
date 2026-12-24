# Keep Kotlinx Serialization generated serializers and annotations under R8.
-keepattributes *Annotation*, InnerClasses, Signature, EnclosingMethod
-dontnote kotlinx.serialization.AnnotationsKt

-keepclassmembers class kotlinx.serialization.json.** {
    *** Companion;
}
-keepclasseswithmembers class kotlinx.serialization.json.** {
    kotlinx.serialization.KSerializer serializer(...);
}

-keep,includedescriptorclasses class com.mentoria.app.data.model.**$$serializer { *; }
-keepclassmembers class com.mentoria.app.data.model.** {
    *** Companion;
}
-keepclasseswithmembers class com.mentoria.app.data.model.** {
    kotlinx.serialization.KSerializer serializer(...);
}

-keep,includedescriptorclasses class com.mentoria.app.data.update.**$$serializer { *; }
-keepclassmembers class com.mentoria.app.data.update.** {
    *** Companion;
}
-keepclasseswithmembers class com.mentoria.app.data.update.** {
    kotlinx.serialization.KSerializer serializer(...);
}

# Suppress benign R8 warnings from optional OkHttp / Coroutines platform classes.
-dontwarn okhttp3.**
-dontwarn okio.**
-dontwarn org.conscrypt.**
-dontwarn org.openjsse.**
-dontwarn org.bouncycastle.**
-dontwarn java.lang.invoke.StringConcatFactory
