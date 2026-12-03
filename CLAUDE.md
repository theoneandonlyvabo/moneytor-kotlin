# Moneytor — Project Conventions

Personal-use Android finance tracker (`id.vano.moneytor`), single-module Gradle Kotlin DSL app (`:app`), sideloaded APK only.

## Core Rules
1. **Money representation:** Money is always `Long` in Indonesian Rupiah (IDR) — never `Float` or `Double`.
2. **Raw ingestion events:** Raw notification and SMS events are append-only and immutable. Never mutate or overwrite ingested raw events.
3. **Privacy / Logging:** Never log notification text, SMS body, OTPs, or sensitive message content. Log metadata only (e.g., source package name, event arrival).
4. **Pure Kotlin domain packages:** `id.vano.moneytor.ledger`, `id.vano.moneytor.parser`, and `id.vano.moneytor.reconcile` must stay pure Kotlin with zero `android.*` imports so they can be tested with plain JUnit on the JVM.
5. **Annotation processing:** Use **KSP only** (`ksp(...)`) for Room, Hilt, and AndroidX Hilt. Never add `kapt` or `kotlin-kapt`.
6. **Parser testing:** All parser logic must be unit-tested with plain JUnit (`app/src/test`) without requiring Robolectric or instrumented Android tests.
7. **Git hygiene:** Keep commits atomic (one logical, self-contained change per commit).

## Package Layout (`id.vano.moneytor`)
- `ledger/` — pure Kotlin accounting/ledger domain (no `android.*`)
- `parser/` — pure Kotlin notification/SMS parsers (no `android.*`)
- `reconcile/` — pure Kotlin deduplication & reconciliation (no `android.*`)
- `ingest/` — Android ingestion components (`NotificationListenerService`, `SmsReceiver`, WorkManager workers)
- `data/` — Room database, DAOs, and entities (`exportSchema = true`, schemas under `app/schemas`)
- `di/` — Hilt modules
- `ui/` — Jetpack Compose (Material 3) screens and `MainActivity`
