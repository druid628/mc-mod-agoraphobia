# Releases

Release preparation should be straightforward, reproducible, and verifiable.

GitHub Actions performs the Gradle build and executes the Spock specifications using JDK 25 on branch pushes and pull requests.

Before publishing a release, perform the [clean Forge smoke test](verification.md) to verify that the packaged mod functions with the target Forge version. A successful build alone does not establish runtime compatibility.

## Preparing a release

Push the branch with the intended release content. Once the build is verified and you are ready to publish, tag that commit. The numeric part of the tag determines the JAR filename, Forge metadata version, and `mod_version` inside the embedded source ZIP. The checked-in `gradle.properties` supplies the default for local builds.

For example, to release version `0.1.1`:

```sh
git tag -a v0.1.1 -m "Agoraphobia 0.1.1"
git push origin v0.1.1
```

The tag-triggered workflow:

1. Validates the tag and resolves the release version and CurseForge channel.
2. Executes `./gradlew clean build -Pmod_version=<version>`.
3. Verifies Forge metadata, bundled Groovy, licensing files, and the version embedded in the source archive.
4. Attaches the unclassified JAR to the corresponding GitHub Release.

Where a corresponding GitHub Release does not already exist, the workflow creates a prerelease with automatically generated release notes.

## Drafting release notes

Release Drafter prepares a Markdown changelog from merged pull requests and direct commits. Use the `gameplay`, `bug`, `documentation`, or `maintenance` labels for categorisation, and `skip-changelog` to omit a pull request. Edit the resulting notes for players before tagging.

Run **Draft release notes** manually from `main` to preview a dry run. Clear the dry-run checkbox to save or update a draft. To update the draft automatically on pushes to `main`, set the Actions repository variable `RELEASE_DRAFTER_ENABLED` to `true` after finishing any hand-written draft you want to preserve. The drafting workflow never publishes or uploads a file.

Before pushing a release tag, set the reviewed GitHub draft's tag to the exact tag you intend to push, including any suffix. The tagged workflow attaches the JAR to a matching draft and reads its body for the CurseForge changelog. Publish that GitHub draft separately when it is ready. The tag push itself can submit the file to CurseForge, even if the matching GitHub release is still a draft.

## CurseForge publishing

Publishing to CurseForge is optional and requires an existing CurseForge project.

Within the GitHub repository, navigate to **Settings → Secrets and variables → Actions** and configure the following:

| Name | Type | Value |
|---|---|---|
| `CURSEFORGE_PROJECT_ID` | Variable | Numeric CurseForge project ID |
| `CURSEFORGE_TOKEN` | Secret | CurseForge author upload token |

The tag determines the CurseForge release type. The suffix selects the channel without changing the numeric version in the JAR.

| Tag | CurseForge release type |
| --- | --- |
| `v0.1.1` or `v0.1.1-release` | Release |
| `v0.1.1-alpha` | Alpha |
| `v0.1.1-beta` | Beta |
| `v0.1.1-stuffnthangs` or any other unrecognised suffix | Alpha, with a workflow warning |

You can remove any old `CURSEFORGE_RELEASE_TYPE` repository variable. GitHub Release status is independent of the CurseForge channel.

Once configured, the tag-triggered workflow submits the same JAR and GitHub release notes to CurseForge. The file's display name matches the full tag, such as `v0.1.1-beta`. The downloaded JAR keeps its versioned filename. CurseForge is responsible for reviewing the submitted file.

GitHub and CurseForge therefore receive the same release artefact, rather than independently built distributions.

Publish the unclassified JAR with its embedded source ZIP, MPL licence, and upstream Groovy notices intact. For manual releases, include a visible source note such as “Corresponding MPL 2.0 source is inside the mod JAR at `META-INF/agoraphobia-source.zip`.” Verify the outer JAR and nested Groovy notices before publishing. See [SOURCE.md](../SOURCE.md) and [third-party notices](../THIRD-PARTY-NOTICES.md).

CurseForge rejected the original 0.1.1 upload because its embedded source ZIP contained `gradlew.bat`. The distributed source ZIP now omits that launcher while retaining the source and build configuration. The release workflow checks for `.bat` and `.exe` files in the outer JAR and nested archives before uploading.

Set the CurseForge project licence to MPL 2.0 for the newly licensed distribution. GitHub can detect the root licence once the change reaches the default branch. Historical uploads and the remote project settings require separate maintainer review.

Include the following on the CurseForge listing and in any manually written release description, in keeping with the [Minecraft Usage Guidelines](https://www.minecraft.net/en-us/usage-guidelines).

> This is not an official Minecraft product. It is not approved by or associated with Mojang or Microsoft.

To publish exclusively to GitHub, leave `CURSEFORGE_PROJECT_ID` unset.

### Retrying a failed release

Before retrying a workflow that reached the CurseForge upload step, inspect the project's **Files** tab to determine whether the submission has already been received.

A failed workflow does not necessarily indicate a failed upload. Verify the existing state before retrying to avoid submitting a duplicate artefact.
