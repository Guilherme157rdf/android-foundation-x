# AGENTS.md — Android Foundation X (leia isto, nada mais por padrão)

Plataforma Android reutilizável (Kotlin/Compose/M3 Expressive/Nav3/Hilt/Room) + Agent Kit.
Base oficial: architecture-templates multimodule. Detalhes: ARCHITECTURE.md, docs/AUDIT.md.

## Antes de implementar
1. Abra agent-system/INDEX.md e carregue SÓ a skill/workflow da tarefa.
2. Reutilize: tela showcase (M3) → core-ui (estados/tokens) → capabilities/ → feature-mymodel → só então código novo.
3. Dependência nova? Confira DEPENDENCIES.md e o catálogo. Uma lib por função.

## Comandos
- Criar feature: `python3 tools/foundation.py create-feature <nome>`
- Ativar capability: `python3 tools/foundation.py add-capability <nome>`
- Verificar estrutura: `python3 tools/foundation.py verify`
- Build/teste: `./gradlew testDebugUnitTest :app:assembleDebug` (Android Studio ou CI)

## Regras duras
Sem segredos no código. Sem feature→feature. Sem domain/api-impl sem justificativa.
Nunca dois frameworks da mesma função. Mudança sem verificação = pendência declarada.
