# sample-calls-android

## Use your own Sendbird application

Replace `APP_ID` in `BaseApplication.kt` of the `DirectCall` sample with your application ID.

For security, signing in without a token is turned off by default in new Sendbird applications. The samples in `DirectCall` sign in with a user ID only. In the [Sendbird Dashboard](https://dashboard.sendbird.com), go to **Settings > Application > Security** of your **test application** and set **Access token permission** to **Read & Write** if it is different. Otherwise, signing in without a token fails or new users aren't created. A user that has been issued an access or session token always needs the token, so sign in with a user ID that has none.

You can also change this setting with the [Sendbird CLI](https://tools.docs.sendbird.com/readme/quickstart) 0.7.0 or later, which requires Node.js 22.23.4+ (22.x) or 24.22.1+ (24.x). `sendbird setup` signs you in and lets you select an organization and an application. Select your **test application** and save it as the default, because the next command changes the selected application:

```bash
npm install -g @sendbird/cli@latest
sendbird setup
sendbird app auth-policy set --guest-user-policy 0 --yes
```

To turn this setting off again, run the last command with `--guest-user-policy 2`.

> **Note**: This setting is for testing only. Before you launch your app, set **Access token permission** to **Deny login** and [authenticate users with a token](https://sendbird.com/docs/security/documentation/app/user-authentication).
