# Módulos

| Módulo | Papel | Depende de |
|---|---|---|
| app | hospeda features | core-ui, features |
| core-ui | design system M3 Expressive | — |
| core-data | repositórios (exemplo) | core-database |
| core-database | Room (exemplo) | — |
| core-testing | runner/utilidades de teste | — |
| feature-mymodel(-navigation) | referência completa | core-data, core-ui |
| feature-showcase | catálogo visual (start) | core-ui |

Capabilities (opt-in, em capabilities/): network, preferences, images, background, pagination, camera, media.
Criar feature: `python3 tools/foundation.py create-feature <nome>`.
