import org.jetbrains.kotlin.gradle.dsl.JvmTarget

plugins {
    alias(libs.plugins.kotlinMultiplatform)
    alias(libs.plugins.androidKmpLibrary)
    alias(libs.plugins.composeMultiplatform)
    alias(libs.plugins.composeCompiler)
    alias(libs.plugins.kotlinxSerialization)
    alias(libs.plugins.sqldelight)
    alias(libs.plugins.mokkery)
}

kotlin {
    android {
        namespace = "id.buaja.sainggik.shared"
        compileSdk {
            version = release(libs.versions.android.compileSdk.get().toInt()) {
                minorApiLevel = libs.versions.android.compileSdkMinor.get().toInt()
            }
        }
        minSdk = libs.versions.android.minSdk.get().toInt()

        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_11)
        }

        androidResources {
            enable = true
        }

        withHostTest {}

        lint {
            disable += "NullSafeMutableLiveData"
        }
    }

    listOf(
        iosArm64(),
        iosSimulatorArm64(),
    ).forEach { iosTarget ->
        iosTarget.binaries.framework {
            baseName = "SainggikApp"
            isStatic = false
        }
    }

    sourceSets {
        androidMain.dependencies {
            // Koin
            implementation(libs.koin.android)
            // SQLDelight
            implementation(libs.sqldelight.android.driver)
        }
        commonMain.dependencies {
            // Compose
            implementation(libs.compose.runtime)
            implementation(libs.compose.foundation)
            implementation(libs.compose.material3)
            implementation(libs.compose.ui)
            implementation(libs.compose.material.icons.extended)
            implementation(libs.compose.components.resources)
            implementation(libs.compose.ui.tooling.preview)
            // Common ViewModel
            implementation(libs.androidx.lifecycle.viewmodel)
            implementation(libs.androidx.lifecycle.runtimeCompose)
            // Navigation
            implementation(libs.androidx.navigation.compose)
            // Serialization
            implementation(libs.kotlinx.serialization.json)
            // MVVM+
            implementation(libs.orbit.core)
            implementation(libs.orbit.viewmodel)
            implementation(libs.orbit.compose)
            // Kermit - Logging
            implementation(libs.kermit)
            // Koin
            implementation(project.dependencies.platform(libs.koin.bom))
            implementation(libs.koin.core)
            implementation(libs.koin.compose.viewmodel)
            implementation(libs.koin.compose.viewmodel.navigation)
            // SQLDelight
            implementation(libs.sqldelight.primitive.adapters)
            implementation(libs.sqldelight.coroutines.extensions)
            // Coroutines
            implementation(libs.kotlinx.coroutines.core)
            // DateTime
            implementation(libs.kotlinx.datetime)
        }
        iosMain.dependencies {
            // SQLDelight
            implementation(libs.sqldelight.native.driver)
        }

        getByName("androidHostTest").dependencies {
            // SQLDelight
            implementation(libs.sqldelight.sqlite.driver)
        }
        commonTest.dependencies {
            implementation(libs.kotlin.test)
            // Turbine
            implementation(libs.turbine)
            // Coroutines
            implementation(libs.kotlinx.coroutines.test)
        }
    }
}

dependencies {
    androidRuntimeClasspath(libs.compose.ui.tooling)
}

sqldelight {
    databases {
        // Creates a database configuration named 'SainggikDatabase'
        // This generates a Kotlin class: SainggikDatabase
        create("SainggikDatabase") {

            // Sets the output package for generated classes like SainggikDatabase, BudgetsQueries, etc.
            packageName.set("id.buaja.sainggik")

            // Uses .sqm migration files to derive the current schema
            // Enable this AFTER creating at least one migration (e.g., 1.sqm)
            // If true, schema generation will use migration steps instead of .sq definitions
            deriveSchemaFromMigrations.set(false)

            // Enables asynchronous code generation for improved build performance
            generateAsync.set(true)

            // Validates that your migration files result in the expected final schema
            // If mismatched, the build will fail (very useful in CI/CD or release builds)
            verifyMigrations.set(true)

            // Directory where the generated schema .db file will be saved
            // Required for schema validation and historical tracking of your schema
            schemaOutputDirectory.set(file("src/commonMain/sqldelight/databases"))

            // 👇 CLI commands to use with this configuration:

            // To generate the initial schema from .sq files (BEFORE you create migrations):
            // ./gradlew generateCommonMainSainggikDatabaseSchema

            // To verify that your migrations are correct (AFTER you have migrations):
            // ./gradlew verifyCommonMainSainggikDatabaseMigration
        }
    }
}
