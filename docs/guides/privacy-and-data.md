# Privacy and data

## What the SDK sends

The SDK sends to the Replixa service only the data needed to provide chat (Replixa SDK License, section 6):

- **Messages and attachments** the customer writes or sends in the chat.
- **Visitor identifiers**: a visitor ID and token created by Replixa for this install.
- **User details you pass** to `identify` and `setCustomData`: user ID, email, name, phone, avatar URL, custom data.
  Nothing is sent about the user unless your app passes it or the customer types it (for example in the pre-chat
  form).
- **Device and app information**: the SDK version, your app's application ID, the Android version and API level,
  and the language and time zone of the session.

All traffic uses TLS (HTTPS and secure WebSocket) with the system's trust store; the SDK refuses a plain HTTP API
URL. The SDK does not track users across apps or websites, does not use the advertising ID, and contains no
third-party analytics or advertising code.

New visitors pass an invisible bot check (Cloudflare Turnstile) in an off-screen WebView before their first message.
It loads a Replixa page and receives a single-use token; returning visitors never run it.

## What the SDK stores on the device

| Data | Where | Removed by |
| --- | --- | --- |
| Visitor token | App-private preferences, encrypted with an AES-GCM key kept in the Android Keystore | `Replixa.reset()`, uninstall |
| Queued text messages and the last message seen | The same encrypted preferences | `Replixa.reset()`, uninstall |

Everything is stored per widget key; data of one workspace is never shown for another. The Keystore key never
leaves the device, so a copy restored from a backup on another device cannot be decrypted and counts as no data (the
visitor starts fresh). Attachments and images are not written to disk by the SDK, except a photo taken with the
camera, which is kept in the app's cache folder while the chat needs it.

## Google Play Data safety

You are responsible for disclosing this processing in your app's privacy notice and in the Data safety form in
Play Console. Declare the data types your integration uses:

| Data type (Play Console) | When | Collected / shared |
| --- | --- | --- |
| Personal info: Name | when you pass it to `identify` or the customer enters it | Collected |
| Personal info: Email address | when you pass it to `identify` or the customer enters it | Collected |
| Personal info: Phone number | when you pass it to `identify` | Collected |
| Personal info: User IDs | when you pass a user ID to `identify`; the Replixa visitor ID | Collected |
| Messages: Other in-app messages | chat messages | Collected |
| Photos and videos: Photos | image attachments | Collected |
| Files and docs | PDF attachments | Collected |

For each: the purpose is **App functionality** (customer support); the data is **encrypted in transit**; it is
processed by Replixa on your behalf as your service provider and not shared with other third parties; the customer
can ask you to delete it (see below). Collection of name, email and phone is optional for the user when it comes from
the pre-chat form. No advertising ID, location, contacts or device identifiers are collected.

## Data in your workspace

Messages and contact data are stored in your Replixa workspace and handled under the Replixa Terms of Service,
Privacy Policy and Data Processing Agreement. You can delete a contact and their conversations from the Replixa
dashboard, for example when a customer asks you to.

## Secrets

Only your workspace's public widget key ships in your app. Never put your workspace's identity secret in an app;
compute signatures on your server ([Identifying users](identifying-users.md)).
