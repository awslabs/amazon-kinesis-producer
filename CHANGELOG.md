## Changelog
## 1.1.2
* [#724](https://github.com/awslabs/amazon-kinesis-producer/pull/724) Keep each credentials provider's cached credentials separate, so with ThreadingModel.POOLED and a separate metrics credentials provider, Kinesis and CloudWatch requests are always signed with their own credentials.
* [#726](https://github.com/awslabs/amazon-kinesis-producer/pull/726) Create the native binaries directory with owner-only permissions (0700) and the IPC pipes with mode 0600. The KPL now fails at startup if that directory is a symlink, is not a directory, or is owned by another user; set TempDirectory to a private directory in that case.
## 1.1.1
* [#712](https://github.com/awslabs/amazon-kinesis-producer/pull/712) Bump com.fasterxml.jackson.core:jackson-databind
* [#713](https://github.com/awslabs/amazon-kinesis-producer/pull/713) Bump com.fasterxml.jackson.core:jackson-core
* [#714](https://github.com/awslabs/amazon-kinesis-producer/pull/714) Fix startup delay due to credential wait
* [#715](https://github.com/awslabs/amazon-kinesis-producer/pull/715) Retry whole aggregate when a sub-record lands on the wrong shard
* [#716](https://github.com/awslabs/amazon-kinesis-producer/pull/716) Fix first-write delay when DescribeStreamSummary fails
* [#718](https://github.com/awslabs/amazon-kinesis-producer/pull/718) Bump com.google.guava:guava
* [#719](https://github.com/awslabs/amazon-kinesis-producer/pull/719) Fix ShardMap cleanup thread outliving ShardMap
* [#720](https://github.com/awslabs/amazon-kinesis-producer/pull/720) Use std::mutex for metrics accumulators
* [#721](https://github.com/awslabs/amazon-kinesis-producer/pull/721) Skip the SDK's IMDS region lookup when building clients

## 1.1.0
* [#706](https://github.com/awslabs/amazon-kinesis-producer/pull/706) Add support for AUTO RecordDistributionStrategy streams
* [#709](https://github.com/awslabs/amazon-kinesis-producer/pull/709) Send credentials to the daemon before any record

## 1.0.9
* [#704](https://github.com/awslabs/amazon-kinesis-producer/pull/704) Load the native binary and CA certificates from the same jar as the KPL Java classes, so a second KPL artifact earlier on the classpath can no longer supply an incompatible native binary. A warning is logged when a second artifact is detected.

## 1.0.8
* [#691](https://github.com/awslabs/amazon-kinesis-producer/pull/691) Add UnhealthyDaemon metric emission to CloudWatch when daemon health check triggers restart
* [#692](https://github.com/awslabs/amazon-kinesis-producer/pull/692) Add queue status logging to improve KPL observability
* [#697](https://github.com/awslabs/amazon-kinesis-producer/pull/697) Bump com.fasterxml.jackson.core:jackson-databind
* [#698](https://github.com/awslabs/amazon-kinesis-producer/pull/698) Bump com.fasterxml.jackson.core:jackson-core
* [#699](https://github.com/awslabs/amazon-kinesis-producer/pull/699) Update debug log for starting native process
* [#701](https://github.com/awslabs/amazon-kinesis-producer/pull/701) Send credentials over IPC rather than the command line
* [#702](https://github.com/awslabs/amazon-kinesis-producer/pull/702) Upgrade OpenSSL to 3.5.7 and libcurl to 8.22.0

## 1.0.7
* [#674](https://github.com/awslabs/amazon-kinesis-producer/pull/674) Add C++ daemon health check
* [#681](https://github.com/awslabs/amazon-kinesis-producer/pull/681) Use activity monitoring for health check
* [#683](https://github.com/awslabs/amazon-kinesis-producer/pull/683) Support setting returnUserRecordOnFailure to false for sample app
* [#685](https://github.com/awslabs/amazon-kinesis-producer/pull/685) Add support for Stream ID (reserved for future use) to KDS API calls
* [#686](https://github.com/awslabs/amazon-kinesis-producer/pull/686) Upgrade aws-sdk-cpp
* [#687](https://github.com/awslabs/amazon-kinesis-producer/pull/687) Clean up future if daemonException is thrown
* [#688](https://github.com/awslabs/amazon-kinesis-producer/pull/688) Add maxUserRecordSize config for client-side record size check

## 1.0.6
* [#677](https://github.com/awslabs/amazon-kinesis-producer/pull/677) Adds support for record sizes up to 10MiB
* [#676](https://github.com/awslabs/amazon-kinesis-producer/pull/676) Upgrade openssl, curl, aws-sdk-cpp

## 1.0.5
* [#671](https://github.com/awslabs/amazon-kinesis-producer/pull/671) Removing STS from native code
* [#666](https://github.com/awslabs/amazon-kinesis-producer/pull/666) Add constructor for UserRecordFailedException for backwards compatibility

## 1.0.4
* [#660](https://github.com/awslabs/amazon-kinesis-producer/pull/660) Upgrade C++ dependencies to latest
* [#659](https://github.com/awslabs/amazon-kinesis-producer/pull/659) Add ability for users to fetch the UserRecord in onFailure
* [#657](https://github.com/awslabs/amazon-kinesis-producer/pull/657) Allow coredumps to be disabled based on user preference
* [#655](https://github.com/awslabs/amazon-kinesis-producer/pull/655) Upgrade org.apache.commons:commons-lang3 from 3.14.0 to 3.18.0

## 1.0.3
* [#653](https://github.com/awslabs/amazon-kinesis-producer/pull/653) Upgrade glue schema-registry-serde from 1.1.23 to 1.1.24

## 1.0.2
* [#637](https://github.com/awslabs/amazon-kinesis-producer/pull/637) Add a feature flag to enable/disable oldest future tracker
* [#648](https://github.com/awslabs/amazon-kinesis-producer/pull/648) Update metrics manager to flush all metrics to prevent metrics accumulation in memory

## 1.0.1
* [#638](https://github.com/awslabs/amazon-kinesis-producer/pull/638) Fix race condition that may cause empty metric uploads
* [#635](https://github.com/awslabs/amazon-kinesis-producer/pull/635) Fix OpenSSL build for upgrade
* [#632](https://github.com/awslabs/amazon-kinesis-producer/pull/632) Update README.md with KPL 0.x end-of-support notice
* [#630](https://github.com/awslabs/amazon-kinesis-producer/pull/630) Upgrade org.slf4j:slf4j-api from 2.0.0 to 2.0.17
* [#627](https://github.com/awslabs/amazon-kinesis-producer/pull/627) Upgrade dependency versions to fix vulnerabilities
  * Upgrade curl to 8.12.0
  * Upgrade openssl to 3.4.0
  * Upgrade zlib to 1.3.1
  * Upgrade schema-registry-serde to 1.1.23
* [#623](https://github.com/awslabs/amazon-kinesis-producer/pull/623) Update SampleProducer.java with guidance on calling flushSync()
* [#619](https://github.com/awslabs/amazon-kinesis-producer/pull/619) Update README.md with guidance on recommended upgrade

## 1.0.0
* [#614](https://github.com/awslabs/amazon-kinesis-producer/pull/614) Upgrade to AWS SDK for Java 2.x
  * Upgrade protobuf-java to 4.29.0
  * Upgrade schema-registry-serde to 1.1.22
  * Upgrade jackson-core to 2.18.2
  * Upgrade jackson-databind to 2.18.2
* [#611](https://github.com/awslabs/amazon-kinesis-producer/pull/611) Make certificate authority file configurable in KinesisProducerConfiguration
* [#615](https://github.com/awslabs/amazon-kinesis-producer/pull/615) Refactor groupId to software.amazon.kinesis
* [#616](https://github.com/awslabs/amazon-kinesis-producer/pull/616) Auto generate protobuf files in C++
* [#484](https://github.com/awslabs/amazon-kinesis-producer/pull/484) Upgrade maven-compiler-plugin to 3.11.0
* [#607](https://github.com/awslabs/amazon-kinesis-producer/pull/607) Upgrade hibernate-validator to 6.2.0.Final

## 0.15.12
* [#593](https://github.com/awslabs/amazon-kinesis-producer/pull/593) Replace all usage of sys_siglist with strsignal as sys_siglist is deprecated
* [#594](https://github.com/awslabs/amazon-kinesis-producer/pull/594) Check if dimension.value is blank before using it in metrics manager
* [#596](https://github.com/awslabs/amazon-kinesis-producer/pull/596) Update getOldestRecordTimeMillis to avoid potential NullPointerException
* [#600](https://github.com/awslabs/amazon-kinesis-producer/pull/600) Fix build issue after cpp sdk upgrade
* [#597](https://github.com/awslabs/amazon-kinesis-producer/pull/597) Bump cpp sdk from 1.11.62 to 1.11.420 and java sdk from 1.12.772 to 1.12.773
* [#570](https://github.com/awslabs/amazon-kinesis-producer/pull/570) Bump commons-lang from 2.6 to 3.14.0
* [#598](https://github.com/awslabs/amazon-kinesis-producer/pull/598) Bump commons-io:commons-io from 2.13.0 to 2.17.0 in /java/amazon-kinesis-producer to address CVE vulnerability
* [#589](https://github.com/awslabs/amazon-kinesis-producer/pull/589) Bump com.google.protobuf:protobuf-java from 3.21.12 to 3.25.5 in /java/amazon-kinesis-producer to address CVE vulnerability
* [#579](https://github.com/awslabs/amazon-kinesis-producer/pull/579) Bump com.google.guava:guava from 31.1-jre to 33.3.0-jre in /java/amazon-kinesis-producer to address CVE vulnerability
* [#588](https://github.com/awslabs/amazon-kinesis-producer/pull/588) Bump com.amazonaws:aws-java-sdk-core from 1.12.382 to 1.12.772 in /java/amazon-kinesis-producer and java/amazon-kinesis-producer-sample

## 0.15.11
* [#576](https://github.com/awslabs/amazon-kinesis-producer/pull/576) Improve retry logic during stream scaling
* [#571](https://github.com/awslabs/amazon-kinesis-producer/pull/571) Upgrade ch.qos.logback:logback-classic from 1.3.0 to 1.3.12

## 0.15.10
* [#560 ](https://github.com/awslabs/amazon-kinesis-producer/pull/560) Reverting to remove a bug with using Stream ARN. Please stay tuned for a future release before using Stream ARN.
* [#526](https://github.com/awslabs/amazon-kinesis-producer/pull/526) Drop dependency on jaxb for converting binary arrays to hex
* [1.1.18](https://github.com/awslabs/amazon-kinesis-producer/commit/3de737329f85e837c5992c57642f35d461ecfb8a)Update GSR dependency - To address CVE vulnerability

## 0.15.9
* [#552](https://github.com/awslabs/amazon-kinesis-producer/pull/552) Add StreamARN parameter to support CAA
    * StreamARN parameter can be now be used to benefit from Cross account access for KPL requests.

## 0.15.8
* [#537](https://github.com/awslabs/amazon-kinesis-producer/pull/537) Update to latest version of Glue Schema Registry library
 
## 0.15.7
* [#498](https://github.com/awslabs/amazon-kinesis-producer/pull/498) Fix some memory leak cases in legacy code
  * Upgrade SDK version to avoid s2n_cleanup related memory leak
  * Fix resource cleanup on KPL end to avoid memory leak
  
### 0.15.6
* [#490](https://github.com/awslabs/amazon-kinesis-producer/pull/490) Updating aws cpp sdk version

### 0.15.5
* [#482](https://github.com/awslabs/amazon-kinesis-producer/pull/482)  Remove the stream arn parameter when the next token is present

### 0.15.4

### 0.15.3
* [#478](https://github.com/awslabs/amazon-kinesis-producer/pull/478) Update AWS SDK CPP version

### 0.15.2
* [#471](https://github.com/awslabs/amazon-kinesis-producer/pull/471) Upgrade Java dependencies

### 0.15.1
* [#469](https://github.com/awslabs/amazon-kinesis-producer/pull/469) Use AWS CodeBuild to compile C++ binary

### 0.15.0
* [#465](https://github.com/awslabs/amazon-kinesis-producer/pull/465)
  * Revert the upgrade of jakarta.xml.bind to be backward-compatible with Java8
  * Add more logs to verify that IMDSV2 is used correctly for getting region info for KPL running in EC2 instances
* [#463](https://github.com/awslabs/amazon-kinesis-producer/pull/463)
  * Use sts to construct stream arn
  * Exit KPL if STS call fails to avoid dual mode
  * Deprecate IMDSv1 calls for obtaining EC2 metadata
* [#444](https://github.com/awslabs/amazon-kinesis-producer/pull/444)
  *  Update bootstrap.sh to work on three platforms

### 0.14.13 
* [#440](https://github.com/awslabs/amazon-kinesis-producer/pull/440)
  * Upgrade the dependencies used in bootstrap + Java dependencies
  * Correct the log level discrepancy for the warnings

### 0.14.12
* [#425](https://github.com/awslabs/amazon-kinesis-producer/pull/425) Fix build issues in CI
* [#424](https://github.com/awslabs/amazon-kinesis-producer/pull/424) Fix build issues in CI
* [#423](https://github.com/awslabs/amazon-kinesis-producer/pull/423) Upgrade GSR version to 1.1.9
* [#420](https://github.com/awslabs/amazon-kinesis-producer/pull/420) Fix cpp branch
* [#419](https://github.com/awslabs/amazon-kinesis-producer/pull/419) Fix aws-cpp branch
* [#418](https://github.com/awslabs/amazon-kinesis-producer/pull/418) Fix travis build
* [#416](https://github.com/awslabs/amazon-kinesis-producer/pull/416) Configure dependabot
* [#415](https://github.com/awslabs/amazon-kinesis-producer/pull/415) Fix travis build
* [#414](https://github.com/awslabs/amazon-kinesis-producer/pull/414) Fix travis build

### 0.14.11
* [#409](https://github.com/awslabs/amazon-kinesis-producer/pull/409) Bump protobuf-java from 3.11.4 to 3.16.1 in /java/amazon-kinesis-producer
* [#408](https://github.com/awslabs/amazon-kinesis-producer/pull/408) Update curl version from 7.77 to 7.81
* [#395](https://github.com/awslabs/amazon-kinesis-producer/pull/395) Configure dependabot
* [#391](https://github.com/awslabs/amazon-kinesis-producer/pull/391) Fixing travis build issues
* [#388](https://github.com/awslabs/amazon-kinesis-producer/pull/388) Fixing build issues due to stale CA certs

### 0.14.10
* [#386](https://github.com/awslabs/amazon-kinesis-producer/pull/386) Upgraded Glue schema registry from 1.1.1 to 1.1.5
* [#384](https://github.com/awslabs/amazon-kinesis-producer/pull/384) Upgraded logback-classic from 1.2.0 to 1.2.6
* [#323](https://github.com/awslabs/amazon-kinesis-producer/pull/323) Upgraded junit from 4.12 to 4.13.1

### 0.14.9
* [#370](https://github.com/awslabs/amazon-kinesis-producer/pull/370) Upgraded build script dependencies
  * Upgraded version of openssl from 1.0.1m to 1.0.2u
  * Upgraded version of boost from 1.61 to 1.76
  * Upgraded version of zlib from 1.2.8 to 1.2.11
* [#377](https://github.com/awslabs/amazon-kinesis-producer/pull/377) Added an optimization to filter out closed shards.

### 0.14.8
* [PR #331](https://github.com/awslabs/amazon-kinesis-producer/pull/331) Fixed a typo in README.md
* [PR #363](https://github.com/awslabs/amazon-kinesis-producer/pull/363) Upgrading hibernate-validator to 6.0.20.Final
* [PR #365](https://github.com/awslabs/amazon-kinesis-producer/pull/365) Upgrading logback-classic to 1.2.0
* [PR #367](https://github.com/awslabs/amazon-kinesis-producer/pull/367) Upgrading Glue Schema Registry to 1.1.1  

### 0.14.7
* [PR #350](https://github.com/awslabs/amazon-kinesis-producer/pull/350/files) Upgrading Guava to 29.0-jre
* [PR #352](https://github.com/awslabs/amazon-kinesis-producer/pull/352/files) Upgrading Commons IO to 2.7
* [PR #351](https://github.com/awslabs/amazon-kinesis-producer/pull/351) Adding support for proxy configurations
* [PR #356](https://github.com/awslabs/amazon-kinesis-producer/pull/356) Fixing build issues in Travis CI

### 0.14.6
* [PR #341] Updating Java SDK version in KPL to 1.11.960

### 0.14.5
* [PR #339] Fixing KPL not emmiting Kinesis PutRecords call context metrics.

### 0.14.4
* [PR #334] Add support for building multiple architectures, specifically arm64.
   * This now supports AWS Graviton based instances.
   * Bumped Boost slightly to a version that includes Arm support and added the architecture to the path for kinesis_producer.
* [PR #335] Fixed logging for native layer allowing to enable debug/trace logs.

### 0.14.3
* [PR #327] Adding support for timeout on user records at Java layer.
   * New optional KPL config parameter userRecordTimeoutInMillis which can be used to timeout records at the java layer queued for processing.
* [PR #328] Changing CloudWatch client retry strategy to use default SDK retry strategy with exponential backoff. 
* [PR #324] Adding KPL metric to track the time for oldest user record in processing at the java layer.
* [PR #318] Fixing bug where KPL goes into a continuous retry storm if the stream is deleted and re-created.

### 0.14.2
* [PR #320] Adding support for Glue Schema Registry.
   * Serialize and send schemas along with records, support for compression and auto-registration of schemas.
* [PR #316] Bumping junit from 4.12 to 4.13.1
* [PR #312] Adding new parameter in KPL config to allow cert path to be overridden.
* [PR #310] Fixing bug to make the executor service to use 4*num_cores threads.
* [PR #307] Dependency Upgrade
  * Upgrade Guava to 26.0-jre
  * Update BOOST C++ Libraries link as cert expired on the older link

### 0.14.1
* [PR #302] Dependency Upgrade
  * upgrade org.hibernate.validator:hibernate-validator 6.0.2.Final -> 6.0.18.Final
  * upgrade com.google.guava:guava 18.0 -> 24.1.1-jre
* [PR #300] Fix Travis CI build issues
* [PR #298] Upgrade google-protobuf to 3.11.4

### 0.14.0

* Note: Windows will be unsupported going forward for this library.
* [PR #280] When aggregation is enabled and all the buffer time is consumed for aggregating User records into Kinesis records, allow some additional buffer time for aggregating Kinesis Records into PutRecords calls.
* [PR #260] Added endpoint for China Ningxia region (cn-northwest-1).
* [PR #277] Changed mechanism to update the shard map
  * Switched to using ListShards instead of DescribeStream, as this is a more scalable API
  * Reduced the number of unnecessary shard map invalidations
  * Reduced the number of unnecessary update shard map calls
  * Reduced logging noise for aggregated records landing on an unexpected shard
* [PR #276] Updated AWS SDK from 1.0.5 to 1.7.180
* [PR #275] Improved the sample code to avoid need to edit code to run.
* [PR #274] Updated bootstrap.sh to build all dependencies and pack binaries into the jar.
* [PR #273] Added compile flags to enable compiling aws-sdk-cpp with Gcc7.
* [PR #229] Fixed bootstrap.sh to download dependent libraries directly from source.
* Various Typos
  * [PR #246]
  * [PR #264]
### 0.13.1

* Including windows binary for Apache 2.0 release.

### 0.13.0

* [PR #256] Update KPL to Apache 2.0

### 0.12.11

#### Java

* Bump up the version to 0.12.11.
  * Fixes [Issue #231](https://github.com/awslabs/amazon-kinesis-producer/issues/231)

### 0.12.10

#### Java
* Support for additional AWS regions.
* Bug fix to avoid Heap Out of Memory Exception.
  * [PR #225](https://github.com/awslabs/amazon-kinesis-producer/pull/225)
  * [Issue #224](https://github.com/awslabs/amazon-kinesis-producer/issues/224)

#### C++ Core
* Support for additional AWS regions.
* Update the CloudWatch upload logic to timeout retries at 10 Minutes instead of 30 Minutes and backoff between retries.

### 0.12.9

#### Java
* Stream the native application to disk instead of loading into memory.
  Extracting the native component will now stream it to disk, instead of copying it into memory.  This should reduce
  memory use of the KPL during startup.  
  * [PR #198](https://github.com/awslabs/amazon-kinesis-producer/pull/198)
* Extract certificates when using a custom binary.
  Certificates will now be extracted to the directory of the custom binary.  
  * [PR #198](https://github.com/awslabs/amazon-kinesis-producer/pull/198)
  * [Issue #161](https://github.com/awslabs/amazon-kinesis-producer/issues/161)
* Improve exception handling in the credential update threads.
  Runtime exceptions are now caught, and ignored while updating the credentials.  This should avoid the thread death
  that could occur if the credentials supplier threw an exception.  At this only `RuntimeException`s are handled,
  `Throwable`s will still cause the issue.  
  * [PR #199](https://github.com/awslabs/amazon-kinesis-producer/pull/199)
  * [Issue #49](https://github.com/awslabs/amazon-kinesis-producer/issues/49)
  * [Issue #34](https://github.com/awslabs/amazon-kinesis-producer/issues/34)

#### C++ Core
* Removed the spin lock protecting credentials access.
  Credential access is now handled by atomic swaps, and when necessary a standard explicit lock.  This significantly
  reduces contention retrieving credentials when a large number of threads are being used.  
  * [PR #191](https://github.com/awslabs/amazon-kinesis-producer/pull/191)
  * [PR #202](https://github.com/awslabs/amazon-kinesis-producer/pull/202)
  * [Issue #183](https://github.com/awslabs/amazon-kinesis-producer/issues/183)
* Ticket spin locks will now fall back to standard locking after a set number of spins.
  The ticket spin lock is now a hybrid spin lock.  After a set number of spins the lock will switch to a conventional
  lock, and condition variable.  This reduces CPU utilization when a large number of threads are accessing the
  spin lock.  
  * [PR #193](https://github.com/awslabs/amazon-kinesis-producer/pull/193)
  * [Issue #183](https://github.com/awslabs/amazon-kinesis-producer/issues/183)

### 0.12.8

#### Java
* Ensure that all certificates are registered the `FileAgeManager` to prevent file sweepers from removing them  
  * [PR #165](https://github.com/awslabs/amazon-kinesis-producer/pull/165)
* Upgrade aws-java-sdk-core to 1.11.245  
  * [Issue #164](https://github.com/awslabs/amazon-kinesis-producer/issues/164)
  * [PR #166](https://github.com/awslabs/amazon-kinesis-producer/pull/166)

### 0.12.7

#### C++ Core
* Removed unnecessary libidn, and correctly set libuuid to static linking.  This issue only affected the Linux version.  
  * [Issue #158](https://github.com/awslabs/amazon-kinesis-producer/issues/158)
  * [PR #157](https://github.com/awslabs/amazon-kinesis-producer/pull/157)
* Disabled clock_gettime support in Curl for macOS.  
  This fixes an issue where the KPL was unable to run on macOS versions older than 10.12.
  * [Issue #117](https://github.com/awslabs/amazon-kinesis-producer/issues/117)
  * [PR #159](https://github.com/awslabs/amazon-kinesis-producer/pull/159)
* Updated requirements for the using the KPL on Linux.  
  The KPL on Linux now requires glibc 2.9 or later.

### 0.12.6

#### C++ Core
* Added Windows support  
  The 0.12.x version now supports Windows.  
  The Windows version is currently mastered on the branch `windows`, which will be merged at a later date.  
  The build instructions for Windows are currently out of date, and will be updated at a later date.__
  * [Issue #113](https://github.com/awslabs/amazon-kinesis-producer/issues/113)
  * [Issue #74](https://github.com/awslabs/amazon-kinesis-producer/issues/74)
  * [Issue #73](https://github.com/awslabs/amazon-kinesis-producer/issues/73)
* Removed the libc wrapper  
  The libc wrapper lowered the required version of glibc.  The KPL is now built with an older version of libc, which removes the need for the wrapper.  
  * [PR #139](https://github.com/awslabs/amazon-kinesis-producer/pull/139)
* Set the minimum required version of macOS to 10.9.  
  The KPL is now built against macOS 10.9.  
  * [Issue #117](https://github.com/awslabs/amazon-kinesis-producer/issues/117)
  * [PR #138](https://github.com/awslabs/amazon-kinesis-producer/pull/138)

#### Java
* Allow exceptions to bubble to the thread exception handler for Daemon threads.  
  Exceptions that occur on daemon threads will now be allowed to propagate to the thread exception handler.  This doesn't provide any additional monitoring or handling of thread death.  
  * [PR #112](https://github.com/awslabs/amazon-kinesis-producer/pull/112)
  * [Issue #111](https://github.com/awslabs/amazon-kinesis-producer/issues/111)
* Updated `amazon-kinesis-producer-sample` to use the correct properties in its configuration file.  
  * [PR #120](https://github.com/awslabs/amazon-kinesis-producer/pull/120)
  * [Issue #119](https://github.com/awslabs/amazon-kinesis-producer/issues/119)
* Updated documentation of `AggregationMaxSize` to match actual Kinesis limits.  
  * [PR #133](https://github.com/awslabs/amazon-kinesis-producer/pull/133)
* Added support for setting `ThreadingModel`, and `ThreadPoolSize` using a properties file.  
  * [PR #134](https://github.com/awslabs/amazon-kinesis-producer/pull/134)
  * [Issue #124](https://github.com/awslabs/amazon-kinesis-producer/issues/124)
* Extracted `IKinesisProducer` from `KinesisProducer` to allow for easier testing.  
  * [PR #136](https://github.com/awslabs/amazon-kinesis-producer/pull/136)

### 0.12.5

#### C++ Core

* Revert to an older version of glibc.
  * [PR #108](https://github.com/awslabs/amazon-kinesis-producer/pull/108)
* Update bootstrap.sh to include new compiler options for the newer version of GCC.
  * [PR #109](https://github.com/awslabs/amazon-kinesis-producer/pull/109)

### 0.12.4

#### Java

* Upgraded dependency on aws-java-sdk-core to 1.11.128, and removed version range.
  * [PR #84](https://github.com/awslabs/amazon-kinesis-producer/pull/84)
  * [PR #106](https://github.com/awslabs/amazon-kinesis-producer/pull/106)
* Use an explicit lock file to manage access to the native KPL binaries.
  * [Issue #91](https://github.com/awslabs/amazon-kinesis-producer/issues/91)
  * [PR #92](https://github.com/awslabs/amazon-kinesis-producer/pull/92)
* Log reader threads should be shut down when the native process exits.
  * [Issue #93](https://github.com/awslabs/amazon-kinesis-producer/issues/93)
  * [PR #94](https://github.com/awslabs/amazon-kinesis-producer/pull/94)

#### C++ Core

* Add support for using a thread pool, instead of a thread per request.
  The thread pool model guarantees a fixed number of threads, but have issue catching up if the KPL is overloaded.
  * [PR #100](https://github.com/awslabs/amazon-kinesis-producer/pull/100)
* Add log messages, and statistics about sending data to Kinesis.
  * Added flush statistics that record the count of events that trigger flushes of data destined for Kinesis
  * Added a log message that indicates the average time it takes for a PutRecords request to be completed.

      This time is recorded from the when the request is enqueued to when it is completed.
  * Log a warning if the average request time rises above five times the configured flush interval.

      If you see this warning normally it indicates that the KPL is having issues keeping up. The most likely
      cause is to many requests being generated, and you should investigate the flush triggers to determine why flushes
      are being triggered.
  * [PR #102](https://github.com/awslabs/amazon-kinesis-producer/pull/102)

### 0.12.3

#### Java

* The Java process will periodically reset the last modified times for native components. This will help to ensure that these files aren't deleted by automated cleanup scripts.
  * Fixes [Issue #81](https://github.com/awslabs/amazon-kinesis-producer/issues/81)

### 0.12.2

#### C++ Core

* The native process will no longer report SIGPIPE signals as an error with a stack trace.
* Allow the use of SIGUSR1 to trigger a stack trace. This stack trace will only report for the thread that happened to receive the signal.

### 0.12.1

#### C++ Core

* The native process will no longer attempt to use the default system CA bundle
  * The KPL should now run on versions of Linux that don't place the default CA bundle in /etc/pki
  * This fixes issue #66

* Added automatic BJS endpoint selection
  * The KPL will now select the BJS endpoint when configured for BJS.
  * This fixes issue #36

### 0.12.0

* **Maven Artifact Signing Change**
  * Artifacts are now signed by the identity `Amazon Kinesis Tools <amazon-kinesis-tools@amazon.com>`

* **Windows Support is not Available for this Version**.

  This version of the Kinesis Producer Library doesn't currently support windows. Windows support will be added back at a later date.

#### Java

* Log output from the kinesis_producer is now captured, and re-emitted by the LogInputStreamReader
* The daemon is now more aggressive about restarting the native kinesis_producer process.
* Updated AWS SDK dependency.

#### C++ Core

* The native process now uses version 1.0.5 of the AWS C++ SDK.
  * The native process doesn't currently support any of the AWS C++ SDK credentials providers. Support for these providers will be added a later date.
* The native process now attempts to produce stack traces for various fatal signals.


### 0.10.2

Misc bug fixes and improvements.

__Important__: Becuase the slf4j-simple dependency has been made optional, you will now need to have a logging implementation in your dependencies before the Java logs will show up. For details about slf4j, see the [manual](http://www.slf4j.org/manual.html). For a quick walkthrough on how to get basic logging, see [this page](http://saltnlight5.blogspot.com/2013/08/how-to-configure-slf4j-with-different.html).

#### General

+ The default value of the maxConnections setting has been increased from 4 to 24.

#### Java

+ slf4j-simple dependency is now optional.
+ `aws-java-sdk-core` version increased to `1.10.34`. Please ensure your AWS SDK components all have the same major version.
+ Record completion callbacks are now executed in a threadpool rather than on the IPC thread.

#### C++ Core

+ Fixed bug that produced invalidly signed requests on the latest version of OSX.

--------------

### 0.10.1

Bug fixes and improved temp file management in Java wrapper.

#### Java

+ The wrapper no longer creates unique a copy of the native binary on disk per instance of KinesisProducer. Multiple instances can now share the same file. Clobbering between versions is prevented by adding the hash of the contents to the file name.

#### C++ Core

+ Idle CPU usage has been reduced (Issue [15](https://github.com/awslabs/amazon-kinesis-producer/issues/15))
+ The native process should now terminate when the wrapper process is killed (Issues [14](https://github.com/awslabs/amazon-kinesis-producer/issues/14), [16](https://github.com/awslabs/amazon-kinesis-producer/issues/16))

--------------

### 0.10.0

Significant platform compatibility improvements and easier credentials configuration in the Java wrapper.

#### General

+ The KPL now works on Windows (Server 2008 and later)
+ The lower bound on the `RecordMaxBufferedTime` config has been removed. You can now set it to 0, although this is discouraged

#### Java

+ The java packages have been renamed to be consistent with the package names of the KCL (it's now com.amazonaws.__services__.kinesis.producer).
+ The `Configuration` class has been renamed `KinesisProducerConfiguration`.
+ `KinesisProducerConfiguration` now accepts the AWS Java SDK's `AWSCredentialsProvider` instances for configuring credentials.
+ In addition, a different set of credentials can now be provided for uploading metrics.

#### C++ Core

+ Glibc version requirement has been reduced to 2.5 (from 2.17).
+ The binary is now mostly statically linked, such that configuring `(DY)LD_LIBRARY_PATH` should no longer be necessary.
+ No longer uses `std::shared_timed_mutex`, so updating libc++ on OS X is no longer necessary
+ Removed dependencies on glog, libunwind and gperftools.

#### Bug Fixes

+ Error messages related to closing sockets ([Issue 3](https://github.com/awslabs/amazon-kinesis-producer/issues/3))
+ Queued requests can now expire ([Issue 4](https://github.com/awslabs/amazon-kinesis-producer/issues/4))

--------------

### 0.9.0
+ First release
