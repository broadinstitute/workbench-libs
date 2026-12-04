# Changelog

This file documents changes to the `workbench-azure` library, including notes on how to upgrade to new versions.

## 2.1

SBT Dependency: `"org.broadinstitute.dsde.workbench" %% "workbench-azure" % "2.1-TRAVIS-REPLACE-ME"`

Declares the transitive versions that `io.kubernetes:client-java` and `azure-resourcemanager-containerservice` used
to raise before 2.0, so no dependency resolves lower than in 1.2. No code changes.

### Dependency changes
| Dependency                                    | Version in 2.0 | New Version |
|-----------------------------------------------|:--------------:|------------:|
| com.google.guava:guava                        | 32.1.3-jre     | 33.4.0-jre  |
| com.google.guava:failureaccess                | 1.0.1          | 1.0.2       |
| com.google.j2objc:j2objc-annotations          | 2.8            | 3.0.0       |
| com.google.errorprone:error_prone_annotations | 2.21.1         | 2.38.0      |
| org.checkerframework:checker-qual             | 3.37.0         | 3.43.0      |
| org.bitbucket.b_c:jose4j                      | 0.9.4          | 0.9.6       |
| org.slf4j:slf4j-api                           | 1.7.36         | 2.0.17      |

## 2.0

SBT Dependency: `"org.broadinstitute.dsde.workbench" %% "workbench-azure" % "2.0-TRAVIS-REPLACE-ME"`

### Breaking changes

Removed all AKS support:
- `AzureContainerService`, `AzureContainerServiceInterp` and the test mock `FakeAzureContainerService`
- models `AKSClusterName`, `AKSServer`, `AKSToken`, `AKSCertificate` and `AKSCredentials`

### Upgrade path

Remove all use of the APIs above. There is no replacement.

This library no longer brings in `io.kubernetes:client-java` and its transitive dependencies (such as `okhttp`,
`okio`, `gson`, `protobuf-java`, bouncycastle and the AWS SDK). If your application relied on any of these being
present, declare them explicitly.

### Dependency changes
| Dependency                                                | Old Version | New Version |
|-----------------------------------------------------------|:-----------:|------------:|
| com.azure.resourcemanager:azure-resourcemanager-containerservice | 2.32.0 |     removed |
| io.kubernetes:client-java                                 |   24.0.0    |     removed |

## 1.2

SBT Dependency: `"org.broadinstitute.dsde.workbench" %% "workbench-azure" % "1.2-fccb671"`

- DOWNGRADES io.kubernetes:client-java from 27.0.0 to 24.0.0. As of version 25.0.0, client-java includes
  okhttp 5 as a transitive dependency. This downgrade allows workbench-libs consumers to continue to use
  okhttp 4.

### Dependency upgrades
| Dependency                | Old Version | New Version |
|---------------------------|:-----------:|------------:|
| io.kubernetes:client-java |   27.0.0    |      24.0.0 |


## 1.1

SBT Dependency: `"org.broadinstitute.dsde.workbench" %% "workbench-azure" % "1.1-2e5c77a"`

- bouncycastle libraries are no longer included as a direct dependency. They are still includes as a transitive
  dependency from io.kubernetes:client-java

### Dependency upgrades
| Dependency                | Old Version | New Version |
|---------------------------|:-----------:|------------:|
| io.kubernetes:client-java |   23.0.0    |      27.0.0 |

## 1.0

SBT dependency: `"org.broadinstitute.dsde.workbench" %% "workbench-azure" % "1.0-dc1d534"`

### Dependency upgrades

| Dependency |  Old Version  |   New Version |
|------------|:-------------:|--------------:|
| client-java | 20.0.0-legacy |        23.0.0 |
| json-smart |     2.5.0     |         2.5.2 |
| byte-buddy |    1.14.2     |       1.15.11 |
| mockito  | 3-4 3.2.10.0  | 5-12 3.2.19.0 |
| azure-identity |    1.13.0     |        1.18.0 |

## 0.9

SBT dependency: `"org.broadinstitute.dsde.workbench" %% "workbench-azure" % "0.9-12ee68d"`

### Dependency upgrades
| Dependency                 | Old Version |   New Version |
|----------------------------|:-----------:|--------------:|
| client-java                |   19.0.0    | 20.0.0-legacy |
| azure-storage-blob |   12.24.1   |        12.28.1 |

## 0.8

SBT dependency: `"org.broadinstitute.dsde.workbench" %% "workbench-azure" % "0.8-178c0fd"`

### Dependency upgrades
| Dependency                 | Old Version | New Version |
|----------------------------|:-----------:|------------:|
| azure-identity |   1.10.4    |      1.13.0 |
| azure-messaging-servicebus |   7.14.7    |      7.17.1 |
 
## 0.7

SBT dependency: `"org.broadinstitute.dsde.workbench" %% "workbench-azure" % "0.7-d2b30c4"`

### Changes
Messaging `CloudPublisher` and `CloudSubscriber` implementations for Azure Service Bus.

### Dependency upgrades
| Dependency                 | Old Version | New Version |
|----------------------------|:-----------:|------------:|
| awaitility-scala (Test)    |      -      |       4.2.0 |
| net.bytebuddy (Test)       |      -      |      1.14.2 |
| azure-messaging-servicebus |      -      |      7.14.7 |


## 0.6

SBT dependency: `"org.broadinstitute.dsde.workbench" %% "workbench-azure" % "0.6-9e8bb8d"`

### Changes
Use `blocking` combinator for blocking API calls through the Azure SDK.

### Dependency upgrades
| Dependency                             | Old Version | New Version |
|----------------------------------------|:-----------:|------------:|
| azure-resourcemanager-compute          |   2.29.0    |      2.32.0 |
| azure-resourcemanager-containerservice |   2.29.0    |      2.32.0 |
| azure-storage-blob                     |   12.22.3   |     12.24.1 |
| azure-identity                    |   1.10.0    |      1.10.4 |
| json-smart                             |   2.4.11    |       2.5.0 |
| sbt-scoverage |    2.0.7    |       2.0.8 |
| scalatest                              |   3.2.16    |      3.2.17 |
| scala       |   2.13.11   |     2.13.12 |
| sbt-scalafix       |   0.11.0    |      0.11.1 |

## 0.5

SBT dependency: `"org.broadinstitute.dsde.workbench" %% "workbench-azure" % "0.5-128901e"`

### Dependency upgrades
| Dependency                             | Old Version | New Version |
|----------------------------------------|:-----------:|------------:|
| azure-resourcemanager-compute          |   2.26.0    |      2.29.0 |
| azure-resourcemanager-containerservice |   2.26.0    |      2.29.0 |
| azure-storage-blob                     |   12.22.0   |     12.22.3 |
| azure-identity                         |    1.7.3    |      1.10.0 |
| client-java                            |   18.0.0    |      18.0.1 |
| json-smart                             |   2.4.10    |      2.4.11 |
| sbt-scoverage                          |    2.0.7    |       2.0.8 |
| scalatest                              |   3.2.15    |      3.2.16 |

### Changed

- AzureContainerServiceInterp getClusterCredentials now gets admin credentials rather than user credentials.

## 0.4

SBT dependency: `"org.broadinstitute.dsde.workbench" %% "workbench-azure" % "0.4-63d2d78"`

### Added

- Added `AzureRelayService#getHybridConnectionKey`

## 0.3

SBT dependency: `"org.broadinstitute.dsde.workbench" %% "workbench-azure" % "0.3-01a11c3"`

### Dependency upgrades
| Dependency   |      Old Version      |          New Version |
|----------|:-------------:|---------------------:|
| azure-resourcemanager-compute |  2.17.0 |               2.25.0 |
| azure-resourcemanager-containerservice |  2.19.0 |               2.25.0 |
| azure-storage-blob |  12.19.1 |              12.21.1 |
| cats-effect |  3.4.4 |                3.4.8 |
| circe-core |  0.14.3 |               0.14.5 |
| circe-fs2 |  0.14.0 |               0.14.1 |
| client-java |  17.0.0 |               17.0.1 |
| fs2-io |  3.4.0 |                3.6.1 |
| google-api-services-container |  v1-rev20221110-2.0.0 | v1-rev20230304-2.0.0 |
| google-cloud-bigquery |  2.20.0 |               2.20.2 |
| google-cloud-container |  2.10.0 |               2.16.0 |
| google-cloud-dataproc |  4.4.0 |               4.10.0 |
| google-cloud-nio |  0.126.0 |             0.126.10 |
| google-cloud-pubsub |  1.122.2 |              1.123.7 |
| google-cloud-storage |  2.16.0 |               2.20.2 |
| google-cloud-storage-transfer |  1.6.0 |               1.13.0 |
| grpc-core |  1.51.1 |               1.51.3 |
| http4s-circe |  1.0.0-M35 |            1.0.0-M38 |
| jackson-module-scala |  2.14.1 |               2.15.0 |
| logstash-logback-encoder |  7.2 |                  7.3 |
| sbt-scoverage |  2.0.6 |                2.0.7 |
| scalatest |  3.2.14 |               3.2.15 |

## 0.2

SBT dependency: `"org.broadinstitute.dsde.workbench" %% "workbench-azure" % "0.2-4b46aac"`

### Changed

- AzureVmService now calls deallocateAsync instead of powerOffAsync when pausing an Azure virtual machine.

### Added

- Added AzureApplicationInsightsService
- Added AzureBatchService

## 0.1

### Added

- Added AzureStorageService and AzureStorageManualTest
- Added AzureContainerService#listClusters

