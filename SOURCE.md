# Agoraphobia source and licence

Agoraphobia's original source is licensed under the Mozilla Public License, version 2.0. See `LICENSE` in the source archive or `META-INF/LICENSE` in the mod JAR.

The exact source for this binary is inside the same JAR at `META-INF/agoraphobia-source.zip`. It is available without a GitHub account or repository access. To extract it with a JDK, run the following command from a directory containing your copy of the mod JAR, substituting the installed version in the filename:

```sh
jar xf agoraphobia-0.1.0.jar META-INF/agoraphobia-source.zip
```

Extract that ZIP into its own directory. Use JDK 25 and run `bash gradlew clean build` from the extracted directory, or `gradlew.bat clean build` on Windows. The build obtains Minecraft, Forge, and the build dependencies from their upstream sources.

See `THIRD-PARTY-NOTICES.md` for the licences of bundled dependencies and build scaffolding.
