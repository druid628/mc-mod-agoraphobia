# Licence scope and third-party notices

Agoraphobia's original Groovy sources and original resources under `src/` are covered by [MPL 2.0](LICENSE). This notice applies the licence to the original JSON and Forge metadata resources, which do not all support inline notices. See [SOURCE.md](SOURCE.md) for the corresponding source included with the binary.

The MPL grant covers Agoraphobia's own material. The Gradle wrapper, Forge MDK-derived build scaffolding, and embedded libraries retain their upstream terms. Repository artwork and other material outside the stated source scope are excluded from this grant pending a separate maintainer decision.

## Mod JAR

| Component | Version and upstream source | Licence and retained material |
| --- | --- | --- |
| Apache Groovy core | [5.0.8](https://github.com/apache/groovy/tree/GROOVY_5_0_8) | Apache-2.0. Unmodified upstream binary at `META-INF/jarjar/groovy-5.0.8.jar`, with its original `META-INF/LICENSE`, `META-INF/NOTICE`, and additional licence files. |
| ASM, relocated by Groovy | 9.10.1, identified in [Groovy's release dependency declarations](https://github.com/apache/groovy/blob/GROOVY_5_0_8/versions.properties) | BSD-3-Clause. See `META-INF/licenses/asm-license.txt` in Groovy's JAR for the copyright and terms. |
| ANTLR, relocated by Groovy | 4.13.2.7, as pinned by [Groovy's release dependency declarations](https://github.com/apache/groovy/blob/GROOVY_5_0_8/versions.properties) | BSD-3-Clause. See `META-INF/licenses/antlr4-license.txt` in Groovy's JAR. |
| Picocli, relocated by Groovy | [4.7.7](https://github.com/remkop/picocli/tree/v4.7.7), as pinned by Groovy | Apache-2.0. The relocated classes are in the unmodified Groovy JAR. See the [upstream licence](https://github.com/remkop/picocli/blob/v4.7.7/LICENSE). |
| ConcurrentLinkedHashMap and Hazelcast-derived code | Source incorporated upstream into Groovy 5.0.8. Independent version numbers are not stated in Groovy's notice. | Apache-2.0. The original notices identify Google Inc. and Hazelcast, Inc. and remain in Groovy's `META-INF/NOTICE`. |

Groovy's intact notice also carries the attribution for the famfamfam Silk icons under CC BY 2.5. Its upstream licence file describes material from the broader Groovy project, including documentation and optional modules. Those references are retained verbatim and do not imply the referenced modules are bundled separately here.

## Source archive, build, and external runtime

| Component | Version and upstream source | Licence and distribution |
| --- | --- | --- |
| Gradle wrapper and scripts | [9.9.4](https://github.com/gradle/gradle/tree/v9.9.4), as pinned in the wrapper properties | Apache-2.0. Distributed in the repository and source archive. Existing script headers and the wrapper JAR's internal licence are retained. See `LICENSES/Apache-2.0.txt`. The full Gradle distribution is downloaded separately. |
| Forge MDK scaffolding | [26.4.1-68.0.2](https://maven.minecraftforge.net/net/minecraftforge/forge/26.4.1-68.0.2/forge-26.4.1-68.0.2-mdk.zip) | The MDK notice specifies LGPL 2.1 unless otherwise noted. The project adapted the MDK build configuration for Groovy, Spock, Jar-in-Jar, and project metadata. The original notice is retained in `LICENSES/Forge-MDK-26.4.1-68.0.2.txt`. |
| Minecraft Java Edition | 26.4.1, [Mojang](https://www.minecraft.net/en-us/eula) | Proprietary. Required separately. No game code, source, or assets are supplied in the mod or its source ZIP. See the [Minecraft Usage Guidelines](https://www.minecraft.net/en-us/usage-guidelines). |
| Minecraft Forge and EventBus validator | Forge [26.4.1-68.0.2](https://github.com/MinecraftForge/MinecraftForge) and validator [7.0.6](https://github.com/MinecraftForge/EventBus) | LGPL-2.1-only for the Forge source and EventBus project, subject to upstream notices. Forge is externally installed and the validator is build-only. |
| ForgeGradle | [7.0.42](https://github.com/MinecraftForge/ForgeGradle/tree/FG_7.0) | LGPL-2.1-only. Build plugin, downloaded separately. |
| Forge Jar-in-Jar Gradle plugin | [0.2.3](https://github.com/MinecraftForge/JarJar) | LGPL 2.1 per upstream. Build plugin, downloaded separately. The release contains its generated dependency metadata and the Groovy JAR. |
| Foojay resolver convention | [1.0.0](https://github.com/gradle/foojay-toolchains) | Apache-2.0. Build-only settings plugin, downloaded separately. |
| Spock BOM and core | [2.4-groovy-5.0](https://github.com/spockframework/spock/tree/spock-2.4) | Apache-2.0. Test-only. |
| JUnit Platform Launcher and Engine | 1.14.1, managed by the Spock BOM, [JUnit](https://github.com/junit-team/junit-framework) | EPL-2.0. Test-only. |

Gradle resolves additional transitive components for the Forge development environment and tests. Generate the versioned dependency trees with `./gradlew dependencies --configuration runtimeClasspath` and `./gradlew dependencies --configuration testRuntimeClasspath`. Those trees describe the development environment. The outer JAR and its nested-archive inventory determine what is actually redistributed.

Review these notices and the nested JAR contents whenever a packaged dependency changes. This project is independent of Mojang and Microsoft.
