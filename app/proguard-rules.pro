# Keep Hilt generated classes
-keep class dagger.hilt.** { *; }
-keep class * extends dagger.hilt.android.HiltAndroidApp
-keep class * extends dagger.hilt.android.HiltApplication

# Keep Room entities and DAOs
-keep class com.schedulewidget.data.model.** { *; }
-keep class com.schedulewidget.data.db.** { *; }

# Keep Glance widget classes
-keep class com.schedulewidget.presentation.widget.** { *; }

# Keep ML Kit classes
-keep class com.google.mlkit.** { *; }

# Keep DataStore preferences
-keep class androidx.datastore.preferences.** { *; }

# Keep Kotlinx Serialization
-keep class kotlinx.serialization.** { *; }
-keep @kotlinx.serialization.Serializable class * { *; }

# Keep Coil
-keep class coil.** { *; }

# Keep Accompanist
-keep class com.google.accompanist.** { *; }

# Keep Material3
-keep class androidx.compose.material3.** { *; }

# Keep RxJava3
-keep class io.reactivex.rxjava3.** { *; }

# Keep Gson for custom theme serialization
-keep class com.google.gson.** { *; }
-keep class com.schedulewidget.domain.model.CustomTheme { *; }