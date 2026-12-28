# Releases

Release preparation should be straightforward, reproducible, and verifiable.

GitHub Actions performs the Gradle build and executes the Spock specifications using JDK 25 on branch pushes and pull requests.

Before publishing a release, perform the [clean Forge smoke test](verification.md) to verify that the packaged mod functions with the target Forge version. A successful build alone does not establish runtime compatibility.

## Preparing a release

Set `mod_version` in `gradle.properties`, commit the change, and push the branch.

Once the build has been verified and is ready for release, create and push a corresponding version tag.

For example, to release version `0.1.1`:

```sh
git tag -a v0.1.1 -m "Agoraphobia 0.1.1"
git push origin v0.1.1
```

The tag-triggered workflow:

1. Verifies that the release version corresponds to the version tag.
2. Executes `./gradlew clean build`.
3. Verifies the presence of Forge metadata and the bundled Groovy runtime.
4. Attaches the unclassified JAR to the corresponding GitHub Release.

Where a corresponding GitHub Release does not already exist, the workflow creates a prerelease with automatically generated release notes.

## CurseForge publishing

Publishing to CurseForge is optional and requires an existing CurseForge project.

Within the GitHub repository, navigate to **Settings → Secrets and variables → Actions** and configure the following:

| Name | Type | Value |
|---|---|---|
| `CURSEFORGE_PROJECT_ID` | Variable | Numeric CurseForge project ID |
| `CURSEFORGE_TOKEN` | Secret | CurseForge author upload token |
| `CURSEFORGE_RELEASE_TYPE` | Variable (optional) | `alpha`, `beta`, or `release` |

Where no release type is specified, the workflow defaults to `alpha`.

Once configured, the tag-triggered workflow submits the same JAR and GitHub release notes to CurseForge. CurseForge is responsible for reviewing the submitted file.

GitHub and CurseForge therefore receive the same release artefact, rather than independently built distributions.

To publish exclusively to GitHub, leave `CURSEFORGE_PROJECT_ID` unset.

### Retrying a failed release

Before retrying a workflow that reached the CurseForge upload step, inspect the project's **Files** tab to determine whether the submission has already been received.

A failed workflow does not necessarily indicate a failed upload. Verify the existing state before retrying to avoid submitting a duplicate artefact.