# Releases

GitHub Actions runs the Gradle build and Spock tests with JDK 25 on branch pushes and pull requests. Before a release, use the [clean Forge smoke test](verification.md) to check the packaged mod with the target loader.

Set `mod_version` in `gradle.properties`, then commit it and push the branch. Push a matching tag when the build is ready. For example, for version 0.1.1:

```sh
git tag -a v0.1.1 -m "Agoraphobia 0.1.1"
git push origin v0.1.1
```

The tag workflow checks the version, runs `./gradlew clean build`, and checks for Forge metadata and bundled Groovy. It attaches the unclassified JAR to the matching GitHub Release, creating a prerelease with generated notes if needed.

## Optional CurseForge upload

Create the CurseForge project first. In the GitHub repository's **Settings → Secrets and variables → Actions**, add:

- Repository variable `CURSEFORGE_PROJECT_ID` with the numeric project ID.
- Repository secret `CURSEFORGE_TOKEN` with an author upload token from CurseForge.
- Optional repository variable `CURSEFORGE_RELEASE_TYPE` with `alpha`, `beta`, or `release`. The default is `alpha`.

With those settings, the tag workflow submits the same JAR and the GitHub release notes to CurseForge. CurseForge handles file review. Leave the project ID unset to publish only to GitHub. Before retrying a run that reached the CurseForge upload step, check the project's Files tab to avoid submitting a duplicate.
