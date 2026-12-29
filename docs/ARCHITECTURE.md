# Architecture plan

## Android client
Jetpack Compose UI, account inventory, task controls, health/status dashboard, settings.

## Domain
Provider, AccountConnection, ModelDescriptor, Task, UsageSnapshot, HealthState.

## Provider adapters
Each adapter implements:
- capabilities()
- validateConnection()
- listModels()
- executeChat()
- usageSnapshot() when officially supported
- refreshCredential() only through documented OAuth/token refresh mechanisms

## Scheduling
WorkManager for periodic health checks, expiry warnings, backup reminders, and retry with bounded exponential backoff.
No background signup loops.

## Security
Android Keystore-backed encryption; secrets masked in UI; no token values in logs; app backup disabled by default;
user confirmation for export and destructive actions.

## Initial provider order
1. DeepSeek official API
2. NVIDIA NIM official API
3. Qwen / DashScope official API
4. MiniMax official API
5. ChatGPT supported API integration
6. Muse official sign-in / supported integration, subject to service availability
