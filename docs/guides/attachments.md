# Attachments

Customers can attach images and documents to their messages, and see the files your team sends. Nothing needs to be
coded in your app.

## Turning it on or off

The attach button is shown when **Allow files** is on in your workspace's widget settings. Turn it off in the
Replixa dashboard to hide it in every app and on the website.

## What customers can send

| | |
| --- | --- |
| Types | PNG, JPEG, GIF, WebP images and PDF documents. The server checks the type from the file's content, not its name. |
| Size | Up to your workspace's maximum file size. Larger files are rejected before upload with a clear message. |
| Count | Up to 10 files per message. |

The customer picks files with the system photo picker or the system document picker, or takes a photo with the
system camera app. These run outside your app, so **no storage, media or camera permission is needed**; the SDK adds
only `INTERNET`. The camera option is offered only when a camera app is installed. If your app itself declares the
`CAMERA` permission, Android requires it to be granted before another app can take the photo, so the SDK asks for it
at that moment.

Photos from the camera are written to the SDK's own `FileProvider` (authority `<your application ID>.replixa.files`,
cache folder only).

## Upload behaviour

- Files upload as soon as they are picked, with a progress ring in the composer. Send is available when all
  uploads have finished; the text and every file go out as one message.
- Tapping an uploading file cancels it. A failed upload shows a retry control; a rejected file (too large, type not
  allowed) can only be removed.
- Network errors and busy-server answers are retried automatically.
- Text messages written offline are queued, stored encrypted and sent when the connection is back, even after an
  app restart. File bytes are kept in memory only: a file that finished uploading stays with its queued message, but
  an upload that had not finished when the app was closed is gone.

## Viewing files

Images open in a full-screen viewer with pinch to zoom and a Save action (the system "save as" dialog). Other files
open through the system share sheet. Files are fetched over TLS with the visitor's own token; they are not public
links. Image bytes are cached in memory only.

## From your own code

To send a file without the built-in composer, use `Replixa.client.sendAttachment(OutgoingAttachment(...))`. See
[`OutgoingAttachment`](../api/OutgoingAttachment.md).

## Privacy

Attachments are customer content sent to your workspace. Declare "Photos" and "Files and docs" in the Google Play
Data safety form. See [Privacy and data](privacy-and-data.md).
