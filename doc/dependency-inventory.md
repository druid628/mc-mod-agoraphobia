# Resolved dependency inventory

Snapshot for Agoraphobia 0.1.0, Gradle 9.9.4, and ForgeGradle 7.0.42. Sources are the resolved `runtimeClasspath`, `testRuntimeClasspath`, and `buildEnvironment` reports. Gradle module coordinates identify the upstream artefacts. Licence entries reproduce the declarations on locally resolved POMs where available. A missing declaration is not a licence determination.

Only `org.apache.groovy:groovy:5.0.8` is bundled in the mod JAR. Other entries below are externally resolved for compilation, execution, or testing. See [third-party notices](../THIRD-PARTY-NOTICES.md) for the separate inventory of embedded code, wrapper materials, and build scaffolding. Review upstream terms before redistributing any additional component.

| Component | Resolved version | Classpath | Upstream POM licence declaration |
| --- | --- | --- | --- |
| `at.yawk.lz4:lz4-java` | `1.12.1-mojang` | Runtime and test | [Apache License, Version 2.0](https://www.apache.org/licenses/LICENSE-2.0) |
| `ca.weblite:java-objc-bridge` | `1.1` | Runtime and test | [Apache License, Version 2.0](https://www.apache.org/licenses/LICENSE-2.0.txt) |
| `com.azure:azure-json` | `1.4.0` | Runtime and test | [The MIT License (MIT)](http://opensource.org/licenses/MIT) |
| `com.electronwill.night-config:core` | `3.7.4` | Runtime and test | [GNU Lesser General Public License v3.0](https://www.gnu.org/licenses/lgpl-3.0.txt) |
| `com.electronwill.night-config:toml` | `3.7.4` | Runtime and test | [GNU Lesser General Public License v3.0](https://www.gnu.org/licenses/lgpl-3.0.txt) |
| `com.github.oshi:oshi-common` | `7.7.2` | Runtime and test | Not declared in local POM |
| `com.github.oshi:oshi-core-ffm` | `7.7.2` | Runtime and test | Not declared in local POM |
| `com.google.code.findbugs:jsr305` | `3.0.2` | Runtime and test | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| `com.google.code.gson:gson` | `2.15.0` | Runtime and test | [Apache-2.0](https://www.apache.org/licenses/LICENSE-2.0.txt) |
| `com.google.errorprone:error_prone_annotations` | `2.50.0` | Runtime and test | [Apache 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| `com.google.guava:failureaccess` | `1.0.3` | Runtime and test | Not declared in local POM |
| `com.google.guava:guava` | `33.6.0-jre` | Runtime and test | Not declared in local POM |
| `com.google.guava:listenablefuture` | `9999.0-empty-to-avoid-conflict-with-guava` | Runtime and test | Not declared in local POM |
| `com.google.j2objc:j2objc-annotations` | `3.1` | Runtime and test | [Apache License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| `com.ibm.icu:icu4j` | `78.3` | Runtime and test | [Unicode-3.0](https://raw.githubusercontent.com/unicode-org/icu/maint/maint-78/LICENSE) |
| `com.microsoft.azure:msal4j` | `1.24.1` | Runtime and test | MIT License |
| `com.mojang:authlib` | `13.0.85` | Runtime and test | Not declared in local POM |
| `com.mojang:blocklist` | `1.0.10` | Runtime and test | Not declared in local POM |
| `com.mojang:brigadier` | `1.3.11` | Runtime and test | Not declared in local POM |
| `com.mojang:datafixerupper` | `11.0.22` | Runtime and test | Not declared in local POM |
| `com.mojang:jtracy` | `1.14.42` | Runtime and test | Not declared in local POM |
| `com.mojang:logging` | `1.7.12` | Runtime and test | Not declared in local POM |
| `com.mojang:patchy` | `2.2.10` | Runtime and test | Not declared in local POM |
| `com.mojang:text2speech` | `1.19.12` | Runtime and test | Not declared in local POM |
| `commons-codec:commons-codec` | `1.23.0` | Runtime and test | Not declared in local POM |
| `commons-io:commons-io` | `2.22.0` | Runtime and test | Not declared in local POM |
| `io.github.llamalad7:mixinextras-forge` | `0.5.4` | Runtime and test | [MIT License](http://www.opensource.org/licenses/mit-license.php) |
| `io.leangen.geantyref:geantyref` | `1.3.16` | Test | [The Apache Software License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| `io.netty:netty-buffer` | `4.2.19.Final` | Runtime and test | Not declared in local POM |
| `io.netty:netty-codec-base` | `4.2.19.Final` | Runtime and test | Not declared in local POM |
| `io.netty:netty-codec-compression` | `4.2.19.Final` | Runtime and test | Not declared in local POM |
| `io.netty:netty-codec-http` | `4.2.19.Final` | Runtime and test | Not declared in local POM |
| `io.netty:netty-common` | `4.2.19.Final` | Runtime and test | Not declared in local POM |
| `io.netty:netty-handler` | `4.2.19.Final` | Runtime and test | Not declared in local POM |
| `io.netty:netty-resolver` | `4.2.19.Final` | Runtime and test | Not declared in local POM |
| `io.netty:netty-transport` | `4.2.19.Final` | Runtime and test | Not declared in local POM |
| `io.netty:netty-transport-classes-epoll` | `4.2.19.Final` | Runtime and test | Not declared in local POM |
| `io.netty:netty-transport-classes-kqueue` | `4.2.19.Final` | Runtime and test | Not declared in local POM |
| `io.netty:netty-transport-native-kqueue` | `4.2.19.Final` | Runtime and test | Not declared in local POM |
| `io.netty:netty-transport-native-unix-common` | `4.2.19.Final` | Runtime and test | Not declared in local POM |
| `it.unimi.dsi:fastutil` | `8.5.19` | Runtime and test | [Apache License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.html) |
| `net.java.dev.jna:jna` | `5.19.1-mojang` | Runtime and test | [LGPL-2.1-or-later](https://www.gnu.org/licenses/old-licenses/lgpl-2.1); [Apache-2.0](https://www.apache.org/licenses/LICENSE-2.0.txt) |
| `net.java.dev.jna:jna-platform` | `5.19.1-mojang` | Runtime and test | [LGPL-2.1-or-later](https://www.gnu.org/licenses/old-licenses/lgpl-2.1); [Apache-2.0](https://www.apache.org/licenses/LICENSE-2.0.txt) |
| `net.minecraft:client-extra` | `26.4.1-20261217.124356` | Runtime and test | Not declared in local POM |
| `net.minecraftforge:JarJarFileSystems` | `0.4.2` | Runtime and test | [LGPL-2.1-only](https://www.gnu.org/licenses/old-licenses/lgpl-2.1-standalone.html) |
| `net.minecraftforge:JarJarMetadata` | `0.4.2` | Runtime and test | [LGPL-2.1-only](https://www.gnu.org/licenses/old-licenses/lgpl-2.1-standalone.html) |
| `net.minecraftforge:JarJarSelector` | `0.4.2` | Runtime and test | [LGPL-2.1-only](https://www.gnu.org/licenses/old-licenses/lgpl-2.1-standalone.html) |
| `net.minecraftforge:accesstransformers` | `8.2.17` | Runtime and test | [MIT](https://opensource.org/license/mit/) |
| `net.minecraftforge:bootstrap` | `2.1.8` | Runtime and test | [LGPLv3](https://www.gnu.org/licenses/lgpl-3.0.txt) |
| `net.minecraftforge:bootstrap-api` | `2.1.8` | Runtime and test | [LGPLv2.1](https://www.gnu.org/licenses/old-licenses/lgpl-2.1.txt) |
| `net.minecraftforge:coremods-api` | `5.3.1` | Runtime and test | [LGPL-2.1-only](https://www.gnu.org/licenses/old-licenses/lgpl-2.1-standalone.html) |
| `net.minecraftforge:eventbus` | `7.0.6` | Runtime and test | [LGPL-2.1-only](https://www.gnu.org/licenses/old-licenses/lgpl-2.1-standalone.html) |
| `net.minecraftforge:fmlcore` | `26.4.1-68.0.1` | Runtime and test | Not declared in local POM |
| `net.minecraftforge:fmlearlydisplay` | `26.4.1-68.0.1` | Runtime and test | Not declared in local POM |
| `net.minecraftforge:fmlloader` | `26.4.1-68.0.2` | Runtime and test | Not declared in local POM |
| `net.minecraftforge:forge` | `26.4.1-68.0.2` | Runtime and test | Not declared in local POM |
| `net.minecraftforge:forge-transformers` | `26.4.1-68.0.1` | Runtime and test | Not declared in local POM |
| `net.minecraftforge:forgegradle` | `7.0.42` | Build | [LGPL-2.1-only](https://www.gnu.org/licenses/old-licenses/lgpl-2.1-standalone.html) |
| `net.minecraftforge:forgespi` | `8.0.0` | Runtime and test | [LGPLv2.1](https://www.gnu.org/licenses/old-licenses/lgpl-2.1.txt) |
| `net.minecraftforge:jarjar-gradle` | `0.2.3` | Build | [LGPL-2.1-only](https://www.gnu.org/licenses/old-licenses/lgpl-2.1-standalone.html) |
| `net.minecraftforge:javafmllanguage` | `26.4.1-68.0.1` | Runtime and test | Not declared in local POM |
| `net.minecraftforge:lowcodelanguage` | `26.4.1-68.0.1` | Runtime and test | Not declared in local POM |
| `net.minecraftforge:mclanguage` | `26.4.1-68.0.1` | Runtime and test | Not declared in local POM |
| `net.minecraftforge:mergetool-api` | `1.0` | Runtime and test | [LGPLv2.1](https://www.gnu.org/licenses/old-licenses/lgpl-2.1.txt) |
| `net.minecraftforge:modlauncher` | `10.2.6` | Runtime and test | [LGPLv2.1](https://www.gnu.org/licenses/old-licenses/lgpl-2.1.txt) |
| `net.minecraftforge:roimfs` | `1.0.0` | Runtime and test | [LGPL-2.1-only](https://www.gnu.org/licenses/old-licenses/lgpl-2.1-standalone.html) |
| `net.minecraftforge:securemodules` | `2.2.24` | Runtime and test | [LGPLv2.1](https://www.gnu.org/licenses/old-licenses/lgpl-2.1.txt) |
| `net.minecraftforge:unsafe` | `0.9.2` | Runtime and test | LGPLv2.1 |
| `net.minecraftforge.gradle:net.minecraftforge.gradle.gradle.plugin` | `7.0.42` | Build | Not declared in local POM |
| `net.minecraftforge.jarjar:net.minecraftforge.jarjar.gradle.plugin` | `0.2.3` | Build | Not declared in local POM |
| `net.minecrell:terminalconsoleappender` | `1.2.0` | Runtime and test | [MIT License](https://opensource.org/licenses/MIT) |
| `net.sf.jopt-simple:jopt-simple` | `5.0.4` | Runtime and test | [The MIT License](http://www.opensource.org/licenses/mit-license.php) |
| `org.apache.commons:commons-compress` | `1.28.0` | Runtime and test | Not declared in local POM |
| `org.apache.commons:commons-lang3` | `3.22.0` | Runtime and test | Not declared in local POM |
| `org.apache.groovy:groovy` | `5.0.8` | Runtime and test | [The Apache Software License, Version 2.0](https://www.apache.org/licenses/LICENSE-2.0.txt) |
| `org.apache.groovy:groovy-bom` | `5.0.8` | Runtime and test | [The Apache Software License, Version 2.0](https://www.apache.org/licenses/LICENSE-2.0.txt) |
| `org.apache.logging.log4j:log4j-api` | `2.26.0` | Runtime and test | [Apache-2.0](https://www.apache.org/licenses/LICENSE-2.0.txt) |
| `org.apache.logging.log4j:log4j-core` | `2.26.0` | Runtime and test | [Apache-2.0](https://www.apache.org/licenses/LICENSE-2.0.txt) |
| `org.apache.logging.log4j:log4j-slf4j2-impl` | `2.26.0` | Runtime and test | [Apache-2.0](https://www.apache.org/licenses/LICENSE-2.0.txt) |
| `org.apache.maven:maven-artifact` | `3.8.8` | Runtime and test | Not declared in local POM |
| `org.codehaus.plexus:plexus-utils` | `3.3.1` | Runtime and test | Not declared in local POM |
| `org.hamcrest:hamcrest` | `3.0` | Test | [BSD-3-Clause](https://raw.githubusercontent.com/hamcrest/JavaHamcrest/master/LICENSE) |
| `org.jcraft:jorbis` | `0.0.17` | Runtime and test | [GNU Lesser General Public License](http://www.gnu.org/copyleft/lesser.html) |
| `org.jetbrains:annotations` | `24.0.1` | Runtime and test | [The Apache Software License, Version 2.0](https://www.apache.org/licenses/LICENSE-2.0.txt) |
| `org.jline:jline-native` | `3.25.1` | Runtime and test | Not declared in local POM |
| `org.jline:jline-reader` | `3.25.1` | Runtime and test | Not declared in local POM |
| `org.jline:jline-terminal` | `3.25.1` | Runtime and test | Not declared in local POM |
| `org.jline:jline-terminal-jna` | `3.25.1` | Runtime and test | Not declared in local POM |
| `org.joml:joml` | `1.10.9` | Runtime and test | [MIT License](https://www.opensource.org/licenses/mit-license.php) |
| `org.jspecify:jspecify` | `1.0.1` | Runtime and test | [The Apache License, Version 2.0](http://www.apache.org/licenses/LICENSE-2.0.txt) |
| `org.junit:junit-bom` | `5.14.1` | Test | [Eclipse Public License v2.0](https://www.eclipse.org/legal/epl-v20.html) |
| `org.junit.platform:junit-platform-commons` | `1.14.1` | Test | [Eclipse Public License v2.0](https://www.eclipse.org/legal/epl-v20.html) |
| `org.junit.platform:junit-platform-engine` | `1.14.1` | Test | [Eclipse Public License v2.0](https://www.eclipse.org/legal/epl-v20.html) |
| `org.junit.platform:junit-platform-launcher` | `1.14.1` | Test | [Eclipse Public License v2.0](https://www.eclipse.org/legal/epl-v20.html) |
| `org.lwjgl:lwjgl` | `3.4.3` | Runtime and test | [BSD-3-Clause](https://www.lwjgl.org/license) |
| `org.lwjgl:lwjgl-freetype` | `3.4.3-mojang-2.15.0` | Runtime and test | [BSD-3-Clause](https://www.lwjgl.org/license) |
| `org.lwjgl:lwjgl-jemalloc` | `3.4.3-mojang` | Runtime and test | [BSD-3-Clause](https://www.lwjgl.org/license) |
| `org.lwjgl:lwjgl-openal` | `3.4.3-mojang` | Runtime and test | [BSD-3-Clause](https://www.lwjgl.org/license) |
| `org.lwjgl:lwjgl-opengl` | `3.4.3` | Runtime and test | [BSD-3-Clause](https://www.lwjgl.org/license) |
| `org.lwjgl:lwjgl-sdl` | `3.4.3` | Runtime and test | [BSD-3-Clause](https://www.lwjgl.org/license) |
| `org.lwjgl:lwjgl-shaderc` | `3.4.3-mojang-2026.5-rc1` | Runtime and test | [BSD-3-Clause](https://www.lwjgl.org/license) |
| `org.lwjgl:lwjgl-spvc` | `3.4.3-mojang` | Runtime and test | [BSD-3-Clause](https://www.lwjgl.org/license) |
| `org.lwjgl:lwjgl-stb` | `3.4.3` | Runtime and test | [BSD-3-Clause](https://www.lwjgl.org/license) |
| `org.lwjgl:lwjgl-tinyfd` | `3.4.3` | Runtime and test | [BSD-3-Clause](https://www.lwjgl.org/license) |
| `org.lwjgl:lwjgl-vma` | `3.4.3-mojang` | Runtime and test | [BSD-3-Clause](https://www.lwjgl.org/license) |
| `org.lwjgl:lwjgl-vulkan` | `3.4.3-mojang` | Runtime and test | [BSD-3-Clause](https://www.lwjgl.org/license) |
| `org.opentest4j:opentest4j` | `1.3.0` | Test | [The Apache License, Version 2.0](https://www.apache.org/licenses/LICENSE-2.0.txt) |
| `org.ow2.asm:asm` | `9.10.1` | Runtime and test | [BSD-3-Clause](https://asm.ow2.io/license.html) |
| `org.ow2.asm:asm-analysis` | `9.10.1` | Runtime and test | [BSD-3-Clause](https://asm.ow2.io/license.html) |
| `org.ow2.asm:asm-commons` | `9.10.1` | Runtime and test | [BSD-3-Clause](https://asm.ow2.io/license.html) |
| `org.ow2.asm:asm-tree` | `9.10.1` | Runtime and test | [BSD-3-Clause](https://asm.ow2.io/license.html) |
| `org.ow2.asm:asm-util` | `9.10.1` | Runtime and test | [BSD-3-Clause](https://asm.ow2.io/license.html) |
| `org.slf4j:slf4j-api` | `2.0.20` | Runtime and test | Not declared in local POM |
| `org.slf4j:slf4j-simple` | `1.7.30` | Runtime and test | Not declared in local POM |
| `org.spockframework:spock-bom` | `2.4-groovy-5.0` | Test | [The Apache Software License, Version 2.0](https://www.apache.org/licenses/LICENSE-2.0.txt) |
| `org.spockframework:spock-core` | `2.4-groovy-5.0` | Test | [The Apache Software License, Version 2.0](https://www.apache.org/licenses/LICENSE-2.0.txt) |
| `org.spongepowered:mixin` | `0.8.7` | Runtime and test | [MIT license](http://opensource.org/licenses/MIT) |
