# AI Account Hive — Android starter

A native Android (Kotlin + Jetpack Compose) starter for a unified AI-provider dashboard.

## Included
- Android Studio Gradle project
- Provider catalog: Muse, MiniMax, ChatGPT, DeepSeek, NVIDIA NIM, Qwen
- Dashboard cards and provider detail dialog
- Explicit placeholder connection flows (no fake authentication)
- Min SDK 26, target SDK 35

## Build
1. Open this repository in Android Studio (JDK 17 recommended).
2. Allow Gradle sync.
3. Select the `app` run configuration.
4. Build > Build Bundle(s) / APK(s) > Build APK(s).

A Gradle wrapper is not included; Android Studio can generate/use its installed Gradle distribution.

## Planned architecture
- `domain/`: account, provider, task and health models
- `data/`: encrypted local persistence and repositories
- `providers/`: provider-specific adapters
- `scheduler/`: WorkManager health checks and token-expiry reminders
- `security/`: Android Keystore-backed secret encryption
- `sync/`: optional user-controlled backend synchronization

## Integration policy
This is an original clean-room Android client scaffold, not a source-code merge of the six upstream repositories.
It does not implement automated mass account creation, CAPTCHA solving/bypass, private protocol impersonation,
session-cookie harvesting, or reuse of credentials without the account owner's authorization.

Connect only accounts you own, through official APIs, OAuth, or provider-supported sign-in.
Respect provider quotas and terms. Never commit `.env`, tokens, cookies, passwords, or account exports.

## Important
This archive is a source starter, not a compiled APK. Provider backends and secure credential storage still need implementation and testing.

## Build APK automatically with GitHub Actions
1. Open the repository's **Actions** tab.
2. Run **Build Android APK** (or push to `main`/`master`).
3. Open the completed workflow run and download the `AIAccountHive-debug-apk` artifact.

The workflow creates a debug APK. For public distribution, configure a release signing key securely with GitHub Actions secrets; never commit keystore files or passwords.
