# sample-calls-android

## Run a DirectCall sample

Open `DirectCall` in Android Studio and set the Gradle JDK to **JDK 11**. This project uses Gradle 6.7.1 and Android Gradle Plugin 4.2.1. Select `basic`, `recording`, or `screenshare` and run the same module on two devices.

## Use your own Sendbird application

If you're using the default sample App ID, you can skip this section. Use two distinct test user IDs and leave the access token empty. Other people can access these shared accounts. Use test data only.

Enter your Calls-enabled test application ID on both sign-in screens. The sample saves this ID with the user and token after sign-in. Sign out before switching applications. To change the initial value, edit `APP_ID` in the module’s `BaseApplication.kt`.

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

The sample stores the access token in app-private preferences for convenience. **In production, obtain user tokens from your server**, which issues them through the Platform API. Follow your app’s secure storage policy and renew expired tokens through your server. Never embed a Platform API token in the app.

> **Note**: Before you launch your app, make sure that **Access token permission** is **Deny login**, and [authenticate users with a token](https://sendbird.com/docs/security/documentation/app/user-authentication).

### Troubleshooting

- **Sign-in fails.** Check that the user belongs to the application you selected. Copy only the value of `access_token` from that user’s file, without the quotes. If the token was revoked, enter a new one.
- **The CLI cannot save the token.** Choose a new file path for `--secret-output` in a private directory outside the repository. If the user already exists, use the saved token or issue a new one in the dashboard.
- **Calls is unavailable.** Confirm that Calls is enabled for the same test application in the Sendbird Dashboard.
- **Gradle fails during the build.** Check the Gradle JDK in Android Studio or run `./gradlew --version` in `DirectCall` to verify that Gradle uses JDK 11.
