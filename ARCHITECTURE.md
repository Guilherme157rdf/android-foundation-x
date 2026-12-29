# Arquitetura

Base: android/architecture-templates `multimodule` (Apache-2.0). Ver docs/AUDIT.md.

- `app` — único módulo aplicável; MainActivity + Navigation (Nav3).
- `core-ui` — design system: tema M3 Expressive, tokens, estados (loading/empty/error).
- `core-data` / `core-database` / `core-testing` — exemplo funcional Room+Hilt+Flow reutilizável.
- `feature-mymodel(+navigation)` — feature de referência completa (dados→UI→teste).
- `feature-showcase` — catálogo visual; destino inicial do app.
- `build-logic` — convention plugins (library/application/compose).
- `capabilities/*` — opcionais FORA do build padrão; ativar via tools/foundation.py.
- `agent-system/` — Agent Engineering Kit (ortogonal ao app Android).

Regras: sem dependência entre features; sem módulo domain/api-impl sem justificativa;
DI = Hilt (herdado do template); navegação = Navigation 3 apenas; semsegredos no código.
