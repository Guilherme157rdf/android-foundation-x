# Dependências

Gerenciadas por `gradle/libs.versions.toml` (Compose via BOM 2026.09.00). Versões estáveis verificadas em 2026-12-29 (Maven Central/Google Maven). Licenças: AndroidX/Compose/Room/Hilt/CameraX/Media3/Paging/Work/DataStore = Apache-2.0; Kotlin/Coroutines/Serialization = Apache-2.0; Retrofit/OkHttp = Apache-2.0; Coil 3 = Apache-2.0.

## Núcleo (herdado/adaptado do template oficial)
Kotlin 2.4.20 · AGP 9.4.1 · Compose BOM 2026.09.00 · Material3 · Activity-Compose 1.13.0 · Lifecycle 2.11.0 · Navigation3 1.2.0 · Room 2.8.5 · Hilt 2.60.1 · KSP 2.3.12 · Coroutines 1.11.0 · Serialization 1.11.0 · JUnit 4.13.2.
Justificativa: já resolvido e testado pela base oficial; reimplementar custaria tokens/tempo sem ganho.

## Capabilities opcionais (só entram se ativadas)
| Capability | Lib | Versão | Alternativa nativa |
|---|---|---|---|
| network | Retrofit + OkHttp + Serialization | 2.11.0 / 4.12.0 | HttpURLConnection |
| preferences | DataStore Preferences | 1.3.0 | SharedPreferences (legado) |
| images | Coil 3 Compose | 3.7.0 | — |
| background | WorkManager | 2.12.0 | AlarmManager/JobScheduler |
| pagination | Paging 3 | 3.5.3 | lista manual |
| camera | CameraX | 1.7.0 | Camera2 |
| media | Media3 | 1.11.2 | MediaPlayer |

Regra: uma implementação principal por função (sem Retrofit+Ktor; sem Navigation Compose + Nav3).
