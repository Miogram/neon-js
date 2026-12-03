pluginManagement {
    repositories {
        gradlePluginPortal()
        // com.vanniktech.maven.publish is released to Maven Central only
        mavenCentral()
    }
}

plugins {
    // JDK 25 (Temurin) for the toolchain below, downloaded where none is installed: a JDK of another vendor or version
    // never stands in, so every machine compiles with the same one (some distributions' JDK 25 lacks the ct.sym that
    // -Xjdk-release=21 needs)
    id("org.gradle.toolchains.foojay-resolver-convention") version "1.0.0"
}

rootProject.name = "neonjs"

// included in another build (an app's includeBuild with dependency substitution), only the engine's modules: the app
// builds them from source and never configures the CLI, the Test262 runner, the benchmarks or the other modules
if (gradle.parent != null) {
    include("neon-vm", "neonjs-core", "neonjs-intl")
} else {
    include("neon-vm", "neonjs-core", "neonjs-intl", "neonjs-net", "neonjs-node", "neonjs-android", "neonjs-android-d8", "neonjs-lint", "neonjs-cli", "neonjs-test262", "neonwasm")
}
