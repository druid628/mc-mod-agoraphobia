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

The tag determines the CurseForge release type. Keep `mod_version` numeric, such as `0.1.1`, and add any suffix only to the tag.

| Tag | CurseForge release type |
| --- | --- |
| `v0.1.1` or `v0.1.1-release` | Release |
| `v0.1.1-alpha` | Alpha |
| `v0.1.1-beta` | Beta |
| `v0.1.1-stuffnthangs` or any other unrecognised suffix | Alpha, with a workflow warning |

You can remove any old `CURSEFORGE_RELEASE_TYPE` repository variable. GitHub Release status is independent of the CurseForge channel.

Once configured, the tag-triggered workflow submits the same JAR and GitHub release notes to CurseForge. CurseForge is responsible for reviewing the submitted file.

GitHub and CurseForge therefore receive the same release artefact, rather than independently built distributions.

Publish the unclassified JAR with its embedded source ZIP, MPL licence, and upstream Groovy notices intact. For manual releases, include a visible source note such as “Corresponding MPL 2.0 source is inside the mod JAR at `META-INF/agoraphobia-source.zip`.” Verify the outer JAR and nested Groovy notices before publishing. See [SOURCE.md](../SOURCE.md) and [third-party notices](../THIRD-PARTY-NOTICES.md).

Set the CurseForge project licence to MPL 2.0 for the newly licensed distribution. GitHub can detect the root licence once the change reaches the default branch. Historical uploads and the remote project settings require separate maintainer review.

Include the following on the CurseForge listing and in any manually written release description, in keeping with the [Minecraft Usage Guidelines](https://www.minecraft.net/en-us/usage-guidelines).

> This is not an official Minecraft product. It is not approved by or associated with Mojang or Microsoft.

To publish exclusively to GitHub, leave `CURSEFORGE_PROJECT_ID` unset.

### Retrying a failed release

Before retrying a workflow that reached the CurseForge upload step, inspect the project's **Files** tab to determine whether the submission has already been received.

A failed workflow does not necessarily indicate a failed upload. Verify the existing state before retrying to avoid submitting a duplicate artefact.
