import org.gradle.plugin.use.PluginDependenciesSpec

val PluginDependenciesSpec.`bonsai-base` get() = id("bonsai-base")
val PluginDependenciesSpec.`bonsai-multiplatform-lib` get() = id("bonsai-multiplatform-lib")
val PluginDependenciesSpec.`bonsai-publish` get() = id("bonsai-publish")
