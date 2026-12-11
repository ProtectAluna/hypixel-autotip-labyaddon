plugins {
    id("net.labymod.labygradle")
    id("net.labymod.labygradle.addon")
}

val supportedMinecraftVersions = listOf(
    "1.8.9", "26.2", "26.3", "26.4"
)

group = "io.github.protectaluna"
version = providers.environmentVariable("VERSION").getOrElse("1.0.0")

labyMod {
    defaultPackageName = "io.github.protectaluna.autotip"

    minecraft {
        registerVersion(supportedMinecraftVersions.toTypedArray()) {
            runs {
                getByName("client") {
                    // When the property is set to true, you can log in with a Minecraft account
                    // devLogin = true
                }
            }
        }
    }

    addonInfo {
        namespace = "autotip"
        displayName = "Hypixel AutoTip"
        author = "Cassilie"
        description = "Automatically sends /tip all on Hypixel and configured server domains."
        minecraftVersion = supportedMinecraftVersions.joinToString(",")
        version = rootProject.version.toString()
    }
}

subprojects {
    plugins.apply("net.labymod.labygradle")
    plugins.apply("net.labymod.labygradle.addon")

    group = rootProject.group
    version = rootProject.version

    extensions.findByType(JavaPluginExtension::class.java)?.apply {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
}
