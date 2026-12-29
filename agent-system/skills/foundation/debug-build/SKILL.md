---
name: foundation-debug-build
description: Diagnosticar build Gradle/Kotlin. Use quando a tarefa envolver debug-build.
---

# debug-build

Pré-requisitos: repositório Android Foundation X; JDK 17+.

Procedimento: Leia a PRIMEIRA causa raiz no log. Confira: JDK 17+, ANDROID_HOME, versão no catálogo vs plugin, configuration cache. Rebuild limpo só após hipótese; relatório curto com comando e erro.

Verificação: `python3 tools/foundation.py verify` e build/teste focado no CI ou local.
Conclusão: tarefa feita + verificação executada (ou pendência explícita).
Referências: docs/ARCHITECTURE.md, agent-system/recipes/, agent-system/skills/google/
