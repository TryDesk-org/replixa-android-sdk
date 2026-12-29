# Changelog

All notable changes to the Replixa Android SDK. The format follows [Keep a Changelog](https://keepachangelog.com/en/1.1.0/)
and versions follow [Semantic Versioning](https://semver.org/spec/v2.0.0.html).

## [1.0.0] - Unreleased

First public release.

### Added

- `io.replixa:replixa-android`: one closed binary Android library (AAR) for Android 7.0 (API level 24) and later,
  published on Maven Central and attached to the GitHub release. Ships its own R8 / ProGuard consumer rules; adds
  only the `INTERNET` permission.
- Setup: `Replixa.configure(context, websiteId, options)` with `ReplixaOptions` (`apiUrl`, `colorScheme`, `locale`,
  `timezone`, `logLevel`, `welcomeMessage`).
- Users: `Replixa.identify(user)` (suspending, plus a callback form for Java) with `ReplixaUser` (user ID, email,
  name, phone, avatar URL, server-side signature), `Replixa.setCustomData(data)` and `Replixa.reset()` for logout.
- Chat UI: `Replixa.openChat(context)`, `Replixa.closeChat()`, `ReplixaChatActivity` and the embeddable
  `@Composable ReplixaChat`. Welcome screen, pre-chat form when the workspace asks for an email, conversation with
  typing indicator, delivery states and day separators, attachments (PNG, JPEG, GIF, WebP, PDF) from the photo picker,
  the file picker or the camera, with upload progress, retry and remove, full-screen image viewer, connection banners
  (offline, reconnecting, back online) and error screens.
- Theming from the workspace's widget settings (accent colour, header, team photos, welcome texts, colour mode),
  light and dark, font scaling, TalkBack, "Remove animations", right-to-left ready layout, edge to edge.
- Welcome message as the first bubble of the conversation; `ReplixaOptions.welcomeMessage` is used when the workspace
  has none of its own.
- Reliability: text messages written offline are stored encrypted, survive an app restart and are sent in order when
  the connection is back (each message is sent once); the realtime connection reconnects with backoff and closes
  while the app is in the background.
- Unread count (`Replixa.unreadCount`, a `StateFlow<Int>`) and host events (`Replixa.events`,
  `Replixa.addListener(listener)`): `Ready`, `ChatOpened`, `ChatClosed`, `MessageReceived`, `UnreadChanged`, `Error`.
- Visitor token, offline queue and unread marker encrypted with an AES-GCM key in the Android Keystore, per widget key.
- `ReplixaClient` for apps that need the conversation state, paging or their own UI.

### Not in this release

Planned for a later minor release: push notifications, a list of past conversations, the help center, read receipts
("Seen") and the team's return time in the away message.

### Requirements

- Android 7.0 (API level 24) or later; your app compiles against API level 37.2 or later.
- Your app's application ID must be listed in your workspace's mobile apps.
