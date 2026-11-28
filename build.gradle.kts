plugins {
    id("java")
    kotlin("jvm") version ("2.3.0")
    id("net.weavemc.gradle") version "1.3.3"
}

group = "me.pianopenguin471"
version = "2.0.0"

weave {
    version("1.8.9")
    // Source of truth is src/main/resources/weave.mod.json; the plugin needs it for namespace + deps.
    configuration.set(
        kotlinx.serialization.json.Json.decodeFromString(
            net.weavemc.internals.ModConfig.serializer(),
            file("src/main/resources/weave.mod.json").readText()
        )
    )
}

repositories {
    maven("https://gitlab.com/api/v4/projects/80566527/packages/maven")
    maven("https://repo.spongepowered.org/maven/")
    maven("https://jitpack.io")
}

dependencies {
    implementation("net.weavemc.api:api:1.4.1")
    implementation("net.weavemc.api:api-v1_8:1.4.1")
    implementation("net.weavemc:internals:1.3.3")
    compileOnly("org.spongepowered:mixin:0.8.5")
    compileOnly("org.projectlombok:lombok:1.18.30")
    annotationProcessor("org.projectlombok:lombok:1.18.30")
}

kotlin {
    jvmToolchain(8)
}

// weave.mod.json ships from src/main/resources; the plugin's generated copy is a duplicate.
tasks.jar { duplicatesStrategy = DuplicatesStrategy.EXCLUDE }
