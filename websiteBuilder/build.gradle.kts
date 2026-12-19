plugins {
    alias(libs.plugins.kotlin.jvm)
}

group = "com.linuxcommandlibrary"
version = "1.0"

dependencies {
    testImplementation(kotlin("test"))
    implementation(project(":common"))
    implementation(libs.kotlinx.html.jvm)
    implementation(libs.json)
    implementation(libs.kotlinx.collections.immutable)
}

sourceSets["main"].resources.srcDirs("../assets")

tasks.register<JavaExec>("runFdroidInfoBuilder") {
    classpath = sourceSets["main"].runtimeClasspath
    mainClass.set("com.linuxcommandlibrary.desktop.FdroiInfoBuilderKt")
    workingDir = rootProject.projectDir
}

tasks.register<JavaExec>("runMarkdownBuilder") {
    classpath = sourceSets["main"].runtimeClasspath
    mainClass.set("com.linuxcommandlibrary.desktop.MarkdownBuilderKt")
    workingDir = rootProject.projectDir
}

tasks.register<JavaExec>("runWebsiteBuilder") {
    classpath = sourceSets["main"].runtimeClasspath
    mainClass.set("com.linuxcommandlibrary.desktop.WebsiteBuilderKt")
    workingDir = rootProject.projectDir
    val commands =
        (findProperty("commands") as String?)
            ?.split(Regex("[,\\s]+"))
            ?.map { it.trim() }
            ?.filter { it.isNotEmpty() }
            ?: emptyList()
    args(commands)
}

tasks.register<JavaExec>("runStarDictBuilder") {
    classpath = sourceSets["main"].runtimeClasspath
    mainClass.set("com.linuxcommandlibrary.desktop.StarDictBuilderKt")
    workingDir = rootProject.projectDir
    args(layout.buildDirectory.dir("stardict").get().asFile.absolutePath)
}
