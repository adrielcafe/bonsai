import org.gradle.plugin.use.PluginDependenciesSpec

val PluginDependenciesSpec.`bonsai-base` get() = id("bonsai-base")
val PluginDependenciesSpec.`bonsai-multiplatform` get() = id("bonsai-multiplatform")
val PluginDependenciesSpec.`bonsai-publish` get() = id("bonsai-publish")
