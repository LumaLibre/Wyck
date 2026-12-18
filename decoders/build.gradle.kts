plugins {
    alias(libs.plugins.paperweight.userdev)
}

dependencies {
    val libs = rootProject.libs
    api(project(":api"))
    api(project(":runtime"))

    paperweight.paperDevBundle(libs.versions.minecraft.v26.m4.r1)
}
