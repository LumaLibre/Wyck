val runtime = project(":runtime")
val decoders = project(":decoders")

val runtimeClasses = runtime.tasks.named<JavaCompile>("compileJava").flatMap { it.destinationDirectory }
val decoderClasses = decoders.tasks.named<JavaCompile>("compileJava").flatMap { it.destinationDirectory }

subprojects {
    dependencies {
        compileOnly(project(":api"))
        compileOnly(files(runtimeClasses))
    }

    val main = sourceSets.main.get()
    val versionDecoders = sourceSets.create("decoders") {
        compileClasspath = files(main.compileClasspath, main.output, decoderClasses)
    }

    // Keep the vanilla bundle independent of the optional decoder module.
    fun includeClasses(target: Project, source: SourceSet) {
        val compile = tasks.named<JavaCompile>(source.compileJavaTaskName)
        val output = target.extensions.getByType<SourceSetContainer>()["main"].output
        output.dir(mapOf("builtBy" to compile), compile.flatMap { it.destinationDirectory })
    }

    includeClasses(runtime, main)
    includeClasses(decoders, versionDecoders)
}
