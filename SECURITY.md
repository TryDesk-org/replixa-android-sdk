# Security policy

## Reporting a vulnerability

Please report security issues in the Replixa Android SDK, its distribution (Maven Central artifacts, release assets)
or the Replixa service privately by email to **support@replixa.io**, with "Security" in the subject. Do not open a
public GitHub issue for a vulnerability.

Include, where you can:

- the SDK version (`Replixa.VERSION`), the Android version and the device model;
- what you found and its impact;
- steps or a minimal project to reproduce it.

We will acknowledge your report, keep you informed while we investigate and credit you in the release notes if you
wish. Please give us reasonable time to fix the issue before you disclose it.

## Supported versions

Each SDK version is supported for at least 12 months after the release of the version that replaces it (Replixa SDK
License, section 7). Security fixes are released as new patch or minor versions; update to the latest release.

## Verifying a release

- Every file of `io.replixa:replixa-android` on Maven Central is signed with GPG (`.asc` next to each file). The
  signing key's fingerprint is `7C7E 4923 E741 3E65 2313 BCCB 3728 3391 2EF8 B490`; the public key is on
  `keys.openpgp.org`.
- The AAR attached to a GitHub release is the same file as on Maven Central, with the same `.asc` signature:

  ```sh
  gpg --keyserver hkps://keys.openpgp.org --recv-keys 7C7E4923E7413E652313BCCB372833912EF8B490
  gpg --verify replixa-android-1.0.0.aar.asc replixa-android-1.0.0.aar
  ```

- Gradle can check signatures and checksums of every dependency for you with
  [dependency verification](https://docs.gradle.org/current/userguide/dependency_verification.html).
- Download the SDK only from Maven Central or the releases of `https://github.com/TryDesk-org/replixa-android-sdk`.

## What the SDK holds

The SDK contains no secret: the only credential in your app is your workspace's public widget key. Never put your
workspace's identity secret in an app; compute user signatures on your server. The visitor token, the offline message
queue and the unread marker are encrypted with an AES-GCM key kept in the Android Keystore, stored in the app's
private storage per widget key, and deleted by `Replixa.reset()`. All traffic uses TLS; the SDK refuses a plain HTTP API URL.
