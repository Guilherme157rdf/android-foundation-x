# Android Foundation X

Plataforma Android reutilizável feita para agentes de código: fundação funcional
(Kotlin + Jetpack Compose + Material 3 Expressive + Navigation 3 + Hilt + Room),
design system com catálogo visual, capabilities opcionais sob demanda e um
Agent Engineering Kit (skills/workflows/receitas) com carregamento seletivo —
reutilizar primeiro, implementar do zero só quando houver lacuna real.

Base: [android/architecture-templates](https://github.com/android/architecture-templates)
branch `multimodule` (Apache-2.0); auditoria completa em [docs/AUDIT.md](docs/AUDIT.md).

## Comece aqui
```bash
python3 tools/foundation.py verify
python3 tools/foundation.py create-feature settings
./gradlew :app:assembleDebug testDebugUnitTest
```
O app abre no catálogo visual (`feature-showcase`); o exemplo Room/Hilt/Flow
(`feature-mymodel`) é acessível por "Open Room example".

## Mapa rápido
`app/` · `core-ui` (design system) · `core-data/database/testing` ·
`feature-showcase` · `build-logic` (convention plugins) · `capabilities/` (opt-in) ·
`agent-system/` (skills) · `templates/` · `tools/` · docs em ARCHITECTURE.md,
MODULES.md, DEPENDENCIES.md, DESIGN_SYSTEM.md, BENCHMARKS.md.
CI: GitHub Actions com gradle/actions/setup-gradle; APK debug como artefato.
Licença Apache-2.0 (ver LICENSE e NOTICE.md).
