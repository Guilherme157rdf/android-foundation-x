# Auditoria (Fase 0) — 2026-12-29

Método: `gh api` (árvores, licenças, pushed_at) + leitura dos arquivos-chave. Nenhuma implementação antes disto.

## Melhor base
**`android/architecture-templates` branch `multimodule`** (Apache-2.0, push 2026-12-18): AGP 9.4.1, Kotlin 2.4.20, Compose BOM 2026.09.00, Navigation 3 1.2.0 (estável), Room 2.8.5, Hilt 2.60.1, KSP 2.3.12, Gradle 9.8.0, configuration-cache já ligado. A branch `base` é single-module útil como leitura, mas inferior para fundação reutilizável. Decisão: partir de `multimodule`, package renomeado `android.template` → `dev.foundationx` (LICENSE/headers preservados).

## Repositórios avaliados
| Repo | Licença | Veredito |
|---|---|---|
| android/architecture-templates | Apache-2.0 | REUTILIZAR (base multimodule) |
| android/nowinandroid | Apache-2.0 | REFERENCIAR — referência de qualidade; versões atrás (AGP 9.3.2/BOM 2025.09), modularização excessiva p/ esta fundação; não copiar estrutura |
| android/skills (46 skills) | Apache-2.0 | REUTILIZAR seletivo — 10 vendorizadas (ver INDEX); resto DESCARTAR (auto/TV/wear/identity/ML aparecem fora do escopo) |
| GuillemRoca/agent-skills-android | MIT | DESCARTAR código — formato plugin Claude, skills genéricas que duplicam as do Google; só a ideia de workflows command-based foi absorvida (reescrita) |
| rhenwinch/compose-app-template | MIT | REFERENCIAR — padrão build-logic inspirou os convention plugins (reescritos nas versões atuais); template/versões não reutilizados |
| gradle/actions | (repo oficial Gradle) | REUTILIZAR — setup-gradle + wrapper-validation no CI |

## Skills vendorizadas (android/skills)
adaptive, jetpack-compose-performance, compose-m2-to-m3-migration, navigation-3, edge-to-edge, r8-analyzer, testing-setup, android-permissions-security, camerax, media3-cast-integration.

## Lacunas reais (IMPLEMENTAR)
1. Convention plugins — template não tem build-logic → criados 3 (library/application/compose) em build-logic/.
2. Catálogo visual M3 Expressive — template só tem tema → feature-showcase + estados em core-ui.
3. Capabilities opcionais fora do build padrão → capabilities/* + `add-capability`.
4. Agent Kit OpenCode (skills próprias só p/ lacunas: create-feature/screen, add-capability, debug-build) + workflows/receitas.
5. Gerador mínimo idempotente (tools/foundation.py) em vez de CLI/framework.

## Descartado e motivo
- Now in Android integral: custo de módulos/tokens sem benefício nesta escala.
- Todas as 46 skills do Google: carregamento violaria token economy; fora de escopo.
- GuillemRoca: incompatível/duplicado. rhenwinch código: versões atrás do template oficial.
- customizer.sh upstream: removido (destrói LICENSE/CI e referencia o pacote antigo).
- Benchmarks pesados (macrobenchmark) no build padrão: só quando houver benefício medido.
