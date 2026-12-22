# sample-calls-android

## Use your own Sendbird application

Replace `APP_ID` in `BaseApplication.kt` of the `DirectCall` sample with your application ID.

For security, signing in without a token is turned off by default in new Sendbird applications. The samples in `DirectCall` sign in with a user ID only. In the [Sendbird Dashboard](https://dashboard.sendbird.com), go to **Settings > Application > Security** of your **test application** and set **Access token permission** to **Read & Write** if it is different. Otherwise, signing in without a token fails or new users aren't created. A user that has been issued an access or session token always needs the token, so sign in with a user ID that has none.

> **Note**: This setting is for testing only. Before you launch your app, set **Access token permission** to **Deny login** and [authenticate users with a token](https://sendbird.com/docs/security/documentation/app/user-authentication).
