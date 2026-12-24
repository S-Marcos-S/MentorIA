# Keep Kotlinx Serialization models intact when minification is enabled.
-keepattributes *Annotation*, InnerClasses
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
