---
name: foundation-create-screen
description: Criar tela Compose com estado. Use quando a tarefa envolver create-screen.
---

# create-screen

Pré-requisitos: repositório Android Foundation X; JDK 17+.

Procedimento: Reutilize componentes da tela showcase e estados de core-ui. Estado em ViewModel só quando houver dado/exposição; screen stateless recebe callbacks. Preview com FoundationXTheme.

Verificação: `python3 tools/foundation.py verify` e build/teste focado no CI ou local.
Conclusão: tarefa feita + verificação executada (ou pendência explícita).
Referências: docs/ARCHITECTURE.md, agent-system/recipes/, agent-system/skills/google/
