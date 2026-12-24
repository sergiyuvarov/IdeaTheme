# Gray/Green/Dark for IntelliJ

![Build](https://github.com/sergiyuvarov/IdeaTheme/actions/workflows/build.yml/badge.svg)

<!-- Plugin description -->
A soft, understated theme featuring a neutral gray interface for menus, dialogs, and tool windows, a gentle light green editor background, and a classic black terminal. Designed for developers who prefer a balanced alternative to bright light themes and deeply dark interfaces.
<!-- Plugin description end -->

## Installation

1. Download the plugin ZIP from [GitHub Releases](https://github.com/sergiyuvarov/IdeaTheme/releases). To try a development build, download the plugin ZIP from a successful [Build run](https://github.com/sergiyuvarov/IdeaTheme/actions/workflows/build.yml).
2. In your IDE, open **Settings → Plugins**, open the gear menu, and choose **Install Plugin from Disk**. Select the ZIP.
3. Open **Settings → Appearance & Behavior → Appearance** and select **Gray/Green/Dark**.

The minimum supported IDE version is 2025.2.

## Build and preview

Use Java 21. Run `./gradlew buildPlugin` to create the ZIP in `build/distributions`, `./gradlew verifyPlugin` to check IDE compatibility, or `./gradlew runIde` to preview the theme in a sandbox.

Successful builds on `main` prepare a GitHub release draft for the version in `gradle.properties` and attach the verified ZIP. Publishing the draft also publishes to JetBrains Marketplace when the `PUBLISH_TOKEN` secret is configured.

Based on the [IntelliJ Platform Plugin Template](https://github.com/JetBrains/intellij-platform-plugin-template).
