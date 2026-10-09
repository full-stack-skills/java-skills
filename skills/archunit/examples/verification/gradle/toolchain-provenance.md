# Qualified runtime version evidence

Correction after independent review: `toolchain-initial-startup-failure.txt` preserves the original failed direct `gradle --version` attempt. It is a native-library initialization failure and provides no successful version evidence.

The replacement `toolchain.txt` records successful `./gradlew --version` from the standalone Gradle example; `java-version.txt` records successful qualified JDK `java -version`. Both commands exited 0. These commands use the same qualified environment as the native matrix; no test-matrix rerun was needed and no production/test/build configuration changed.

```text
JAVA_HOME=/workspace/guard-toolchain/jdk21/usr/lib/jvm/java-21-openjdk-amd64
GRADLE_USER_HOME=/workspace/guard-toolchain/gradle/fixture-home
GRADLE_OPTS=-Dorg.gradle.daemon=false -Dorg.gradle.workers.max=1 -Dhttps.proxyHost=proxy -Dhttps.proxyPort=8080 -Dhttp.proxyHost=proxy -Dhttp.proxyPort=8080
PATH=$JAVA_HOME/bin:$PATH
```

Working directory: `/workspace/guard-implementation/java-skills/skills/archunit/examples/gradle-order-service`. Exact successful commands and exit status:

- `./gradlew --version`: exit 0, output `toolchain.txt`.
- `/workspace/guard-toolchain/jdk21/usr/lib/jvm/java-21-openjdk-amd64/bin/java -version`: exit 0, output `java-version.txt`.
