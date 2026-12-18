plugins {
    alias(libs.plugins.paperweight.userdev)
}

// TODO: flags for quickly skipping decoder tests

group = "dev.wyck.tests"

val minecraftVersion = providers.gradleProperty("minecraftVersion").getOrElse("26.4")
val testBundle = when (minecraftVersion) {
    "26.3" -> libs.versions.minecraft.v26.m3
    "26.4", "26.4.1" -> libs.versions.minecraft.v26.m4.r1
    else -> error("Unsupported test server $minecraftVersion")
}
sourceSets.test {
    java.srcDir("src/${minecraftVersion.replace('.', '_')}/java")
}

// Load the plugin's settings factories with the test server's own Configurate dependencies.
val paperClasses = project(":paper").extensions.getByType<SourceSetContainer>()["main"].output.classesDirs

dependencies {
    val libs = rootProject.libs
    implementation(project(":runtime")) // should be bundle
    implementation(project(":decoders"))
    paperweight.paperDevBundle(testBundle)

    testImplementation(platform(libs.junit.bom))
    testImplementation(libs.junit.jupiter)
    testImplementation(libs.google.guava)
    testImplementation(libs.mockito.core)
    testRuntimeOnly(files(paperClasses))
    testRuntimeOnly(libs.junit.platform.launcher)
}

// cleanup
val testServerDir: File = layout.buildDirectory.dir("test-server-$minecraftVersion").get().asFile

val deleteTestWorlds by tasks.registering(Delete::class) {
    delete(provider {
        testServerDir.listFiles { file -> file.isDirectory && file.name.startsWith("universe-") }
            ?.toList() ?: emptyList<File>()
    })
}

tasks.withType<Test>().configureEach {
    useJUnitPlatform()

    jvmArgs(
        "-XX:+EnableDynamicAgentLoading",
        "--enable-native-access=ALL-UNNAMED",
        "--sun-misc-unsafe-memory-access=allow",
        "-Xshare:off",
    )


    systemProperty("repo.root", rootProject.projectDir.absolutePath)

    testLogging {
        events("passed", "skipped", "failed")
        exceptionFormat = org.gradle.api.tasks.testing.logging.TestExceptionFormat.FULL
        showStandardStreams = false
    }
}

tasks.test {
    forkEvery = 1

    workingDir = testServerDir
    doFirst { testServerDir.mkdirs() }

    if (project.hasProperty("acceptEula")) {
        systemProperty("com.mojang.eula.agree", "true")
    }

    finalizedBy(deleteTestWorlds)
}

val wireProviderTest by tasks.registering(Test::class) {
    description = "Checks wire providers are correctly resolved typed."
    group = "verification"

    testClassesDirs = sourceSets["test"].output.classesDirs
    classpath = sourceSets["test"].runtimeClasspath

    filter { includeTestsMatching("*WireProviderResolutionTest") }
}

tasks.jar {
    enabled = false
}
