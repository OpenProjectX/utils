plugins {
    kotlin("jvm") version "2.1.10"
    `maven-publish`

    signing
    id("io.github.gradle-nexus.publish-plugin") version "2.0.0" // nexus publish/close/release


}

group = "io.github.openprojectx.tools"
version = "0.1.0"



repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}


kotlin {
    jvmToolchain(17)
}


java {
    withSourcesJar()
    withJavadocJar()
}

publishing {
    publications {
        create<MavenPublication>("maven") {
            from(components["java"])
            pom {
                name.set("security")
                description.set("Awesome library that does X")
                url.set("https://github.com/openprojectx/utils")
                licenses {
                    license {
                        name.set("Apache License, Version 2.0")
                        url.set("https://www.apache.org/licenses/LICENSE-2.0")
                    }
                }
                developers {
                    developer {
                        id.set("openprojectx")
                        name.set("OpenProjectX")
                        email.set("admin@openprojectx.org")
                    }
                }
                scm {
                    url.set("https://github.com/openprojectx/utils")
                    connection.set("scm:git:https://github.com/openprojectx/utils.git")
                    developerConnection.set("scm:git:ssh://git@github.com/openprojectx/utils.git")
                }
            }
        }
    }
//    repositories {
//        maven {
//            name = "OSSRH"
//            val releasesUrl = uri("https://s01.oss.sonatype.org/service/local/staging/deploy/maven2/")
//            val snapshotsUrl = uri("https://s01.oss.sonatype.org/content/repositories/snapshots/")
//            url = if (version.toString().endsWith("SNAPSHOT")) snapshotsUrl else releasesUrl
//            credentials {
//                username = System.getenv("OSSRH_USERNAME")
//                logger.info("using username: $username")
//                password = System.getenv("OSSRH_PASSWORD")
//                logger.info("using password: $password")
//
//            }
//        }
//    }
}

signing {
    val keyText = file(System.getenv("SIGNING_KEY_FILE")).readText()
    val keyPass = System.getenv("SIGNING_KEY_PASSWORD")
    useInMemoryPgpKeys(keyText, keyPass)
    sign(publishing.publications["maven"])
}

nexusPublishing {
//    repositories {
//        sonatype()
//    }
    repositories {
        sonatype {
//            nexusUrl.set(uri("https://s01.oss.sonatype.org/service/local/"))
//            snapshotRepositoryUrl.set(uri("https://s01.oss.sonatype.org/content/repositories/snapshots/"))
            nexusUrl.set(uri("https://ossrh-staging-api.central.sonatype.com/service/local/"))
            snapshotRepositoryUrl.set(uri("https://central.sonatype.com/repository/maven-snapshots/"))
            username.set(System.getenv("OSSRH_USERNAME"))
            logger.info("using username: ${System.getenv("OSSRH_USERNAME")}")

            password.set(System.getenv("OSSRH_PASSWORD"))
            logger.info("using password: ${System.getenv("OSSRH_PASSWORD")}")

        }
    }
}


