First time setup:

- make sure you can log in to https://central.sonatype.com/
- make sure the release signing key is in your GPG keyring: `gpg --list-secret-keys DEE12B9896F97E34`
  (`./gradlew publish` signs using the `gpg` command, with the key named in the `signing` block of build.gradle, so no `~/.gradle/gradle.properties` is needed. If you use a different key, change it there.)
- if the key is new, or you've extended its expiration date, upload it so that Maven Central can verify it: `gpg --keyserver keyserver.ubuntu.com --send-keys E0D98C5FD55A8AF232290E58DEE12B9896F97E34`
- download `google-java-format-2.0.0-all-deps.jar` from https://github.com/google/google-java-format/releases

To release:

- `java -jar google-java-format-2.0.0-all-deps.jar --replace src/**.java` (note this uses Fish Shell syntax, you'll need to do something else in other shells)
- `./gradlew test`
- remove -SNAPSHOT from the version in build.gradle
- commit with a tag
- `./gradlew clean publish`
- `cd build/repo && tar cvzf archive.tgz org/`
- go to https://central.sonatype.com/ and log in and click Publish Component
- for Deployment Name use "org.pcollections:pcollections:4.3.2" (replace with actual version)
- upload archive.tgz, and publish it once it's verified

Finally, increment the version in build.gradle and add back -SNAPSHOT, and commit.

Finally finally, once the new version is available in Maven Central (takes a few minutes), update the version in the Maven and Gradle snippets in the README and update CHANGELOG.md.

…also, if you want to run the benchmarks:
(They're a bit janky and take forever, but you can always add your own and comment out the ones you don't want to run.)

- `./gradlew --stop; rm -fr build/ && ./gradlew jmh`
  (Stopping the daemon and deleting build/ fixes issues when you're changing or commenting out benchmarks.)
