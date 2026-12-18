/*
 * Copyright 2026 CodeMatters, Lda.
 *
 * Licensed under the Apache License, Version 2.0 (the "License"); you may not use this file
 * except in compliance with the License. You may obtain a copy of the License at
 *
 * https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software distributed under
 * the License is distributed on an "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND,
 * either express or implied. See the License for the specific language governing permissions
 * and limitations under the License.
 */

@file:Suppress("RemoveRedundantQualifierName")

import io.spine.dependency.isDokka
import io.spine.dependency.kotlinx.AtomicFu
import io.spine.dependency.kotlinx.Coroutines
import io.spine.dependency.lib.Caffeine
import io.spine.dependency.lib.Jackson
import io.spine.dependency.lib.JacksonV2
import io.spine.dependency.lib.Protobuf
import io.spine.gradle.publish.PublishingRepos
import io.spine.gradle.publish.spinePublishing
import io.spine.gradle.repo.standardToSpineSdk
import io.spine.gradle.report.license.LicenseReporter
import io.spine.gradle.report.pom.PomGenerator

buildscript {
    standardSpineSdkRepositories()

    dependencies {
        classpath(enforcedPlatform(io.spine.dependency.kotlinx.Coroutines.bom))
        classpath(io.spine.dependency.local.Compiler.pluginLib)
        classpath(io.spine.dependency.local.CoreJvmCompiler.gradlePlugin)
    }

    configurations {
        all {
            resolutionStrategy {
                force(
                    io.spine.dependency.lib.Kotlin.bom,
                    // Floor artifacts request the pre-refresh versions of
                    // these; the Protobuf runtime must never be older than
                    // the refreshed gencode.
                    io.spine.dependency.kotlinx.Coroutines.bom,
                    io.spine.dependency.kotlinx.AtomicFu.lib,
                    io.spine.dependency.lib.Protobuf.javaLib,
                    io.spine.dependency.lib.Caffeine.lib,
                    io.spine.dependency.build.Dokka.BasePlugin.lib,
                    io.spine.dependency.local.Base.lib,

                    // Gradle pins `org.jetbrains:annotations` on a build script classpath
                    // to the version its embedded Kotlin uses (`strictly 13.0`), while
                    // `kotlinx-coroutines` requests a later one. Forcing the pinned
                    // version resolves the conflict.
                    "org.jetbrains:annotations:13.0",
                )
            }
        }
    }
}

repositories {
    // Required to grab the dependencies for `JacocoConfig`.
    standardToSpineSdk()
}

plugins {
    `java-library`
    kotlin("jvm")
    protobuf
    `project-report`
    errorprone
}

spinePublishing {
    modules = setOf(
        "change",
    )
    destinations = with(PublishingRepos) {
        setOf(
            gitHub("change"),
            cloudArtifactRegistry
        )
    }
}

allprojects {
    apply(from = "$rootDir/version.gradle.kts")
    group = "io.spine"
    version = extra["versionToPublish"]!!

    configurations {
        all {
            if (isDokka) {
                return@all
            }
            resolutionStrategy {
                val cfg = this@all
                val rs = this@resolutionStrategy
                // Floor artifacts (the currently published Time and
                // Validation) request the pre-refresh versions of these; the
                // Protobuf runtime must never be older than the refreshed
                // gencode.
                JacksonV2.Core.forceArtifacts(project, cfg, rs)
                JacksonV2.DataType.forceArtifacts(project, cfg, rs)
                JacksonV2.DataFormat.forceArtifacts(project, cfg, rs)
                JacksonV2.Module.forceArtifacts(project, cfg, rs)
                JacksonV2.Junior.forceArtifacts(project, cfg, rs)
                force(
                    JacksonV2.bom,
                    Jackson.bom,
                    Coroutines.bom,
                    AtomicFu.lib,
                    Protobuf.javaLib,
                    Caffeine.lib,
                )
            }
        }
    }
}

LicenseReporter.mergeAllReports(project)
PomGenerator.applyTo(project)
