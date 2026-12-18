import org.jetbrains.changelog.Changelog
import org.jetbrains.changelog.markdownToHTML
import org.jetbrains.intellij.platform.gradle.IntelliJPlatformType
import org.jetbrains.intellij.platform.gradle.models.ProductRelease

plugins {
    id("org.jetbrains.intellij.platform")
    id("org.jetbrains.changelog")
}

dependencies {
    intellijPlatform {
        intellijIdea("2026.2.5")
        pluginVerifier()
    }
}

changelog {
    groups.empty()
    repositoryUrl = providers.gradleProperty("pluginRepositoryUrl")
}

intellijPlatform {
    buildSearchableOptions = false
    instrumentCode = false

    pluginConfiguration {
        description = providers.fileContents(layout.projectDirectory.file("README.md")).asText.map { readme ->
            val start = "<!-- Plugin description -->"
            val end = "<!-- Plugin description end -->"
            val descriptionStart = readme.indexOf(start)
            val descriptionEnd = readme.indexOf(end)
            require(descriptionStart >= 0 && descriptionEnd >= descriptionStart + start.length) {
                "Plugin description section not found in README.md"
            }
            markdownToHTML(readme.substring(descriptionStart + start.length, descriptionEnd).trim())
        }

        val changelog = project.changelog
        changeNotes = providers.gradleProperty("version").map { pluginVersion ->
            changelog.renderItem(
                (changelog.getOrNull(pluginVersion) ?: changelog.getUnreleased())
                    .withHeader(false)
                    .withEmptySections(false),
                Changelog.OutputType.HTML,
            )
        }

        ideaVersion {
            sinceBuild = "252"
            untilBuild = provider { null }
        }
    }

    publishing {
        channels = providers.gradleProperty("version").map { pluginVersion ->
            listOf(pluginVersion.substringAfter('-', "").substringBefore('.').ifEmpty { "default" })
        }
    }

    pluginVerification {
        ides {
            create(IntelliJPlatformType.IntellijIdeaUltimate, "2025.2")
            latest {
                types.set(listOf(IntelliJPlatformType.IntellijIdea))
                channels.set(listOf(ProductRelease.Channel.RELEASE))
            }
        }
    }
}
