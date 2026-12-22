# sample-calls-android

## Use your own Sendbird application

If you're using the default sample App ID, you can skip this section.

Replace `APP_ID` in `BaseApplication.kt` of the `DirectCall` sample with your application ID.

**This setting is off by default. Turn it on only to run this sample.** The samples in `DirectCall` sign in with a user ID only. A user that has been issued an access or session token always needs the token, so sign in with a user ID that has none.

| Setting | Default | For this sample |
|---|---|---|
| Sign in without a token | Off (**Deny login**) | On (**Read & Write**) |

Use a test application only. Never turn this on in a production application.

- **With the dashboard**: go to **Settings > Application > Security** of your test application in the [Sendbird Dashboard](https://dashboard.sendbird.com), set **Access token permission** to **Read & Write**, and save.
- **With the [Sendbird CLI](https://tools.docs.sendbird.com/readme/quickstart)** 0.7.0 or later: sign in, and then find the ID of your organization and of your test application. The email address of your Sendbird account must be verified. The CLI requires Node.js 22.23.4+ (22.x) or 24.22.1+ (24.x).

```bash
npm install -g @sendbird/cli@latest

sendbird login
sendbird org list
sendbird app list
```

Replace `YOUR_ORG_ID` and `YOUR_APP_ID` in the next commands. Make sure that `YOUR_APP_ID` is the ID of a test application, not a production application:

```bash
# Allow sign-in without a token (0: allow, 1: read only, 2: deny, the default)
sendbird app auth-policy set --org-id YOUR_ORG_ID --app-id YOUR_APP_ID --guest-user-policy 0 --yes
```

When you finish testing, turn it off again on the same dashboard page or with the CLI:

```bash
sendbird app auth-policy set --org-id YOUR_ORG_ID --app-id YOUR_APP_ID --guest-user-policy 2 --yes
```

> **Note**: This setting is for testing only. Before you launch your app, set **Access token permission** to **Deny login** and [authenticate users with a token](https://sendbird.com/docs/security/documentation/app/user-authentication).
