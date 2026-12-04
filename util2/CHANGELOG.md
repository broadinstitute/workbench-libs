# Changelog

This file documents changes to the `workbench-util2` library, including notes on how to upgrade to new versions.

## 1.2

SBT dependency: `"org.broadinstitute.dsde.workbench" %% "workbench-util2" % "1.2-TRAVIS-REPLACE-ME"`

### Changes

`withLogging` and `tracedLogging` no longer have special handling for `io.kubernetes.client.openapi.ApiException`.
On failure they now always log the exception's `getMessage`, as for all other exceptions.

### Upgrade path

No source or API changes are required. If you call Kubernetes APIs through `withLogging` and need the response
body in the log, add it to the exception message before the call fails.

## 1.1

SBT dependency: `"org.broadinstitute.dsde.workbench" %% "workbench-util2" % "1.1-737147b"`

### Changes

This library no longer includes `io.kubernetes:client-java` as a transitive dependency. This also removes `client-java`'s
dependencies, such as `gson`, `okhttp`, `bcpkix-jdk18on`, `jose4j`, and `jackson-databind` as transitive dependencies.
If your application relied on any of these being present, you will need to explicitly include them in your application.

Previously `withLogging` (and `tracedLogging`) pattern-matched directly on
`io.kubernetes.client.openapi.ApiException` to log its `getResponseBody` on failure, which forced a
compile-time dependency on `client-java` and its transitive dependencies. Now, `withLogging` and `tracedLogging`
use reflection to work with this `ApiException`.

### Upgrade path

No source or API changes are required — `withLogging`/`tracedLogging` behave exactly as before, and still log
the `ApiException` response body when `client-java` is present on the runtime classpath (as it is for
`workbench-google2` and `workbench-azure`, which declare it directly).

Consumers that were relying on `workbench-util2` to transitively provide `io.kubernetes:client-java` or
any of its transitive dependencies must now declare those dependencies themselves.

### Dependency changes

| Dependency                          | Old Version | New Version |
|-------------------------------------|:-----------:|------------:|
| client-java (io.kubernetes)         |   23.0.0    |     removed |

## 1.0

SBT dependency: `"org.broadinstitute.dsde.workbench" %% "workbench-util2" % "1.0-dc1d534"`

### Dependency upgrades

| Dependency                 | Old Version | New Version |
|----------------------------|:-----------:|------------:|
| client-java                |   20.0.0-legacy    |      23.0.0 |

## 0.9

SBT dependency: `"org.broadinstitute.dsde.workbench" %% "workbench-util2" % "0.9-d2b30c4"`

### Changes

Added the `messaging` package, which contains the following types:
 - `CloudPublisher`: A trait that defines a cloud-agnostic interface to publish messages to a cloud messaging service.  
 - `CloudSubscriber`: A trait that defines a cloud-agnostic interface to receive messaging from a cloud messaging service.
 - `ReceivedMessage[MessageType]`: A class that represents a message received from a cloud-agnostic messaging subscriber.
 - `AckHandler`: A trait that defines a cloud-agnostic message acknowledgement interface. 

| Dependency   |     Old Version      |          New Version |
|----------|:--------------------:|---------------------:|
| jose4j      |    0.9.3    |       0.9.4 |



## 0.8

SBT dependency: `"org.broadinstitute.dsde.workbench" %% "workbench-util2" % "0.8-ad61f19"`

### Changes
* downgraded cats_effect, and corresponding fs2

### Dependency upgrades
| Dependency                    |     Old Version      |          New Version |
|-------------------------------|:--------------------:|---------------------:|
| cats-effect                   |         3.5.2        |               3.4.11 |
| fs2-io                        |         3.9.3        |                3.6.1 |


## 0.7

SBT dependency: `"org.broadinstitute.dsde.workbench" %% "workbench-util2" % "0.7-2147824"`

### Changes
Upgrade circe-yaml (circe-core, circe-generic, circe-parser) from 0.14.5 to 0.15.0-RC1
* Note that 0.14.2 is tagged as the latest stable release here, but 15.0-RC1 has a security patch to snakeyaml (https://github.com/circe/circe-yaml/issues/356)

Upgrade fs2-io from 3.8.0 to 3.9.3
* Release notes https://github.com/typelevel/fs2/releases/tag/v3.9.1 and https://github.com/typelevel/fs2/releases/tag/v3.9.0
* Changelog https://github.com/typelevel/fs2/compare/v3.8.0...v3.9.1

### Dependency upgrades
| Dependency  | Old Version | New Version |
|-------------|:-----------:|------------:|
| cats-effect |   3.4.11    |       3.5.2 |
| circe-yaml  |   0.14.5    |   0.15.0-M1 |
| fs2-io      |    3.8.0    |       3.9.3 |
| sbt-scoverage |    2.0.8    |       2.0.9 |
| scalatest   |   3.2.16    |      3.2.17 |
| scala       |   2.13.11   |     2.13.12 |
| sbt-scalafix       |   0.11.0    |      0.11.1 |
| cats-mtl                      |        1.3.1         |       1.4.0 |

## 0.6

SBT dependency: `"org.broadinstitute.dsde.workbench" %% "workbench-util2" % "0.6-f87cad5"`

Changed:
- Updated cats-effect from 3.4.11 to 3.5.1

## 0.5

SBT dependency: `"org.broadinstitute.dsde.workbench" %% "workbench-util2" % "0.5-026bc90"`

### Dependency upgrades
| Dependency   |     Old Version      |          New Version |
|----------|:--------------------:|---------------------:|
| cats-effect |        3.4.10        |               3.4.11 |
| fs2-io |        3.4.0         |                3.6.1 |
| sbt-scoverage |        2.0.7         |                2.0.8 |
| scalatest |        3.2.15        |               3.2.16 |


## 0.3

SBT dependency: `"org.broadinstitute.dsde.workbench" %% "workbench-util2" % "0.3-01a11c3"`

### Dependency upgrades
| Dependency   |      Old Version      |  New Version |
|----------|:-------------:|------:|
| azure-resourcemanager-compute |  2.17.0 | 2.25.0 |
| azure-resourcemanager-containerservice |  2.19.0 | 2.25.0 |
| azure-storage-blob |  12.19.1 | 12.21.1 |
| cats-effect |  3.4.4 | 3.4.8 |
| circe-core |  0.14.3 | 0.14.5 |
| circe-fs2 |  0.14.0 | 0.14.1 |
| client-java |  17.0.0 | 17.0.1 |
| fs2-io |  3.4.0 | 3.6.1 |
| google-api-services-container |  v1-rev20221110-2.0.0 | v1-rev20230304-2.0.0 |
| google-cloud-bigquery |  2.20.0 | 2.20.2 |
| google-cloud-container |  2.10.0 | 2.16.0 |
| google-cloud-dataproc |  4.4.0 | 4.10.0 |
| google-cloud-nio |  0.126.0 | 0.126.10 |
| google-cloud-pubsub |  1.122.2 | 1.123.7 |
| google-cloud-storage |  2.16.0 | 2.20.2 |
| google-cloud-storage-transfer |  1.6.0 | 1.13.0 |
| grpc-core |  1.51.1 | 1.51.3 |
| http4s-circe |  1.0.0-M35 | 1.0.0-M38 |
| jackson-module-scala |  2.14.1 | 2.15.0 |
| logstash-logback-encoder |  7.2 | 7.3 |
| sbt-scoverage |  2.0.6 | 2.0.7 |
| scalatest |  3.2.14 | 3.2.16 |

## 0.2
Breaking Changes:
- Upgrade cats-effect to `3.2.3`(see [migration guide](https://typelevel.org/cats-effect/docs/migration-guide#run-the-scalafix-migration)) and a few other dependencies
- `Blocker` is no longer needed for `readJsonFileToA`

SBT dependency: `"org.broadinstitute.dsde.workbench" %% "workbench-util2" % "0.2-a78f6e9"`

## 0.1

- Add `ConsoleLogger`
- Target java 11

SBT dependency: `"org.broadinstitute.dsde.workbench" %% "workbench-util2" % "0.1-d7ed6bf"`

Moved a few utilities that depends on `circe`, `fs2` from `util` to `util2`
