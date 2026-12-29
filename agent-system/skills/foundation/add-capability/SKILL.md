---
name: foundation-add-capability
description: Ativar capability opcional (network, preferences, images...). Use quando a tarefa envolver add-capability.
---

# add-capability

Pré-requisitos: repositório Android Foundation X; JDK 17+.

Procedimento: Rode `python3 tools/foundation.py add-capability <nome>`, confira DEPENDENCIES.md, configure no módulo e só então use. Nunca adicione Retrofit+Ktor juntos.

Verificação: `python3 tools/foundation.py verify` e build/teste focado no CI ou local.
Conclusão: tarefa feita + verificação executada (ou pendência explícita).
Referências: docs/ARCHITECTURE.md, agent-system/recipes/, agent-system/skills/google/
