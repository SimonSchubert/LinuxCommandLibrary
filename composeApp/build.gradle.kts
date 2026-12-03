import org.jetbrains.kotlin.gradle.dsl.JvmTarget

buildscript {
    repositories {
        google()
        mavenCentral()
    }
    dependencies {
        classpath(libs.android.sdk.common)
    }
}

plugins {
    alias(libs.plugins.kotlin.multiplatform)
    alias(libs.plugins.android.kotlin.multiplatform.library)
    alias(libs.plugins.android.lint)
    alias(libs.plugins.compose.multiplatform)
    alias(libs.plugins.compose.compiler)
    alias(libs.plugins.kotlin.serialization)
}

group = "com.linuxcommandlibrary"

kotlin {
    android {
        namespace = "com.linuxcommandlibrary.app"
        // Compose 1.13 AARs require compile SDK 37.1.
        compileSdk {
            version =
                release(
                    libs.versions.android.compileSdk
                        .get()
                        .toInt(),
                ) { minorApiLevel = 1 }
        }
        minSdk =
            libs.versions.android.minSdk
                .get()
                .toInt()
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_17)
        }
        androidResources {
            enable = true
        }
        lint {
            abortOnError = false
            checkReleaseBuilds = false
            lintConfig = rootProject.file("lint.xml")
        }
    }

    jvm("desktop") {
        compilerOptions {
            jvmTarget.set(JvmTarget.JVM_17)
        }
    }

    sourceSets {
        commonMain {
            dependencies {
                api(project(":viewmodels"))
                implementation(libs.compose.runtime)
                implementation(libs.compose.foundation)
                implementation(libs.compose.material3)
                implementation(libs.compose.material3.adaptive.navigation.suite)
                implementation(libs.compose.material3.adaptive)
                implementation(libs.compose.material3.adaptive.layout)
                implementation(libs.compose.material3.adaptive.navigation)
                implementation(libs.compose.ui)
                implementation(libs.navigationevent.compose)
                implementation(libs.compose.components.resources)
                implementation(libs.kotlinx.coroutines.core)
                implementation(libs.kotlinx.collections.immutable)
                implementation(libs.koin.core)
                implementation(libs.koin.compose)
                implementation(libs.navigation.compose)
                implementation(libs.kotlinx.serialization.core)
            }
        }

        androidMain {
            dependencies {
                implementation(libs.koin.android)
                implementation(libs.koin.androidx.compose)
                implementation(libs.androidx.activity.compose)
                implementation(libs.androidx.preference)
            }
        }

        getByName("desktopMain") {
            dependencies {
                implementation(compose.desktop.currentOs)
            }
        }

        getByName("desktopTest") {
            dependencies {
                implementation(kotlin("test"))
            }
        }
    }
}

composeCompiler {
    stabilityConfigurationFiles.add(project.layout.projectDirectory.file("stability_config.conf"))
}

compose.resources {
    publicResClass = true
    packageOfResClass = "com.linuxcommandlibrary.app.resources"
    generateResClass = always
}

// Convert /icons/*.svg into Android Vector Drawable XMLs for Compose Resources.
// Android's painterResource cannot load SVG, only XML drawables. The iOS Asset Catalog
// is regenerated separately by :viewmodels:syncIconImageSets (which feeds the Xcode build).
// Generated XMLs in composeResources/drawable are gitignored build artifacts.
val convertIconsToVectorDrawables =
    tasks.register("convertIconsToVectorDrawables") {
        val srcDir = rootProject.file("icons")
        val xmlOutDir = file("src/commonMain/composeResources/drawable")

        inputs.dir(srcDir)
        // xmlOutDir intentionally omitted from outputs — it also contains tracked raster files
        // (webp/png) that this task must not touch.

        doLast {
            xmlOutDir.mkdirs()
            val svgs = srcDir.listFiles { f -> f.extension == "svg" }?.sortedBy { it.name } ?: emptyList()
            val sourceNames = svgs.map { it.nameWithoutExtension }.toSet()
            var failed = 0

            svgs.forEach { svg ->
                val xmlOut = xmlOutDir.resolve("${svg.nameWithoutExtension}.xml")
                val errors =
                    xmlOut.outputStream().use { out ->
                        com.android.ide.common.vectordrawable.Svg2Vector
                            .parseSvgToXml(svg.toPath(), out)
                    }
                if (errors.isNotEmpty()) {
                    logger.warn("[convertIcons] ${svg.name}: $errors")
                    if (errors.contains("ERROR", ignoreCase = true)) failed++
                }
            }

            // Prune XMLs whose source SVG was deleted.
            xmlOutDir.listFiles { f -> f.extension == "xml" }?.forEach { f ->
                if (f.nameWithoutExtension !in sourceNames) {
                    f.delete()
                    logger.lifecycle("[convertIcons] removed stale: ${f.name}")
                }
            }

            logger.lifecycle("[convertIcons] generated ${svgs.size} XML drawables" + if (failed > 0) " ($failed failed)" else "")
        }
    }

tasks
    .matching {
        val n = it.name
        n.startsWith("prepareComposeResourcesTask") ||
            n.startsWith("generateResourceAccessors") ||
            n.startsWith("generateActualResourceCollectors") ||
            n.startsWith("generateExpectResourceCollectors") ||
            n.startsWith("convertXmlValueResources") ||
            n.startsWith("copyNonXmlValueResources")
    }.configureEach {
        dependsOn(convertIconsToVectorDrawables)
    }

lint {
    abortOnError = false
    checkReleaseBuilds = false
    lintConfig = rootProject.file("lint.xml")
}

dependencies {
    lintChecks(libs.compose.lint.checks)
}
