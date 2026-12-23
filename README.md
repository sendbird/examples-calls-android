# sample-calls-android

## Use your own Sendbird application

If you're using the default sample App ID, you can skip this section. Sign in with any user ID and leave the access token empty.

Replace `APP_ID` in `BaseApplication.kt` of the `DirectCall` sample with your application ID.

**Keep sign-in without a token off.** This is the default (**Settings > Application > Security > Access token permission > Deny login**). The samples in `DirectCall` sign in with a user ID and an access token. Create test users with an access token in a test application:

- **With the dashboard**: open your test application in the [Sendbird Dashboard](https://dashboard.sendbird.com), go to **Users**, create a user, and issue an access token for the user.
- **With the [Sendbird CLI](https://tools.docs.sendbird.com/readme/quickstart)** 0.7.0 or later: sign in, and then find the ID of your organization and of your test application. The email address of your Sendbird account must be verified. The CLI requires Node.js 22.23.4+ (22.x) or 24.22.1+ (24.x).

```bash
npm install -g @sendbird/cli@latest

sendbird login
sendbird org list
sendbird app list
```

Replace `YOUR_ORG_ID` and `YOUR_APP_ID` in the next command. Make sure that `YOUR_APP_ID` is the ID of a test application, not a production application. The command saves the response, which contains the `access_token` of the new user, to a file. Delete the file when you no longer need it:

```bash
sendbird chat user create --org-id YOUR_ORG_ID --app-id YOUR_APP_ID --user-id USER_ID --nickname NICKNAME --issue-access-token true --secret-output ~/sendbird-test-user.json --yes
```

Enter the user ID and the access token on the sign-in screen. The sample keeps the token in memory only, so enter it again after the app restarts. For the same reason, a user who needs a token may not be able to answer a call from a push notification that restarts the app. A production app gets a new token from your server in that case.

**In production, your app must get the token of the signed-in user from your own server**, which issues it with the Platform API. Never put a Platform API token in your app.

> **Note**: Before you launch your app, make sure that **Access token permission** is **Deny login**, and [authenticate users with a token](https://sendbird.com/docs/security/documentation/app/user-authentication).
