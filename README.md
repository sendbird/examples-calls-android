# sample-calls-android

## Use your own Sendbird application

If you're using the default sample App ID, you can skip this section. Sign in with any user ID and leave the access token empty.

Replace `APP_ID` in `BaseApplication.kt` of the `DirectCall` sample with your application ID.

**Keep sign-in without a token off.** This is the default (**Settings > Application > Security > Access token permission > Deny login**). The samples in `DirectCall` sign in with a user ID and an access token. Choose one method to create two users, `caller` and `callee`, in the same test application.

- **With the dashboard**: open your test application in the [Sendbird Dashboard](https://dashboard.sendbird.com), go to **Users**, create both users, and issue a separate access token for each.
- **With the [Sendbird CLI](https://tools.docs.sendbird.com/readme/quickstart)** 0.7.0 or later: sign in, and then find the ID of your organization and of your test application. The email address of your Sendbird account must be verified. The CLI requires Node.js 22.23.4+ (22.x) or 24.22.1+ (24.x).

```bash
npm install -g @sendbird/cli@latest

sendbird login
sendbird org list
sendbird app list
```

Replace `YOUR_ORG_ID` and `YOUR_APP_ID` with the IDs of your organization and test application. Run one command per missing user. Each `--secret-output` path must point to a new file. Copy the `access_token` from each private file to the matching device and delete the files after testing.

```bash
sendbird chat user create --org-id YOUR_ORG_ID --app-id YOUR_APP_ID --user-id caller --nickname caller --issue-access-token true --secret-output ~/sendbird-caller.json --yes
sendbird chat user create --org-id YOUR_ORG_ID --app-id YOUR_APP_ID --user-id callee --nickname callee --issue-access-token true --secret-output ~/sendbird-callee.json --yes
```

Sign in as `caller` on one device and `callee` on another using each user’s own token. The sample saves the token on the device and signs in automatically after the app restarts. Signing out deletes it.

**In production, your app must get the token of the signed-in user from your own server**, which issues it with the Platform API, and get a new one when it expires. Never put a Platform API token in your app.

> **Note**: Before you launch your app, make sure that **Access token permission** is **Deny login**, and [authenticate users with a token](https://sendbird.com/docs/security/documentation/app/user-authentication).
