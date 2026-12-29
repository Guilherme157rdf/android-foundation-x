---
name: foundation-create-feature
description: Criar feature nova a partir do template da fundação. Use quando a tarefa envolver create-feature.
---

# create-feature

Pré-requisitos: repositório Android Foundation X; JDK 17+.

Procedimento: CONSULTE feature-showcase e feature-mymodel antes. Use `python3 tools/foundation.py create-feature <nome>`, registre o EntryProvider em app/ui/Navigation.kt, dependa de :core-ui. Sem módulo domain/api-impl sem justificativa.

Verificação: `python3 tools/foundation.py verify` e build/teste focado no CI ou local.
Conclusão: tarefa feita + verificação executada (ou pendência explícita).
Referências: docs/ARCHITECTURE.md, agent-system/recipes/, agent-system/skills/google/
