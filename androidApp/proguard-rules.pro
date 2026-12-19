# Keep all Route classes explicitly, assuming Route is an object or class
-keep class id.buaja.sainggik.feature.**.navigation.*Route { *; }

# Keep their class names (for ::class.simpleName)
-keepnames class id.buaja.sainggik.feature.**.navigation.*Route

# kotlinx-datetime 0.9.x references java.time.zone.ZoneRulesProvider, which is hidden from public android.jar
-dontwarn java.time.zone.ZoneRulesProvider
