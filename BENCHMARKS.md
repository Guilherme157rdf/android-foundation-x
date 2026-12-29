# Benchmarks

## Protocolo (Fase 7)
Tarefas: criar tela, criar feature, integrar API, persistência, settings, corrigir bug, criar testes.
Comparar com/sem fundação: mesmo modelo, mesmo agente, mesmas instruções gerais. Repetir ≥3×, usar mediana.
Métricas (proxies observados — sem contador de tokens no ambiente): arquivos lidos, chamadas de ferramenta, comandos, linhas geradas, builds, erros, tempo. Nunca declarar % sem medição.

## Execução 2026-12-29
- Build local NÃO executado por decisão do usuário (custo de tempo no aparelho).
- Validação transferida ao CI do GitHub Actions (testDebugUnitTest + assembleDebug + artifact APK).
- Registro de tempos compara quando o CI concluir; reproduzir com `./gradlew --profile` localmente fora do aparelho.

Limitação honesta: sem medição local, nenhuma economia numérica é afirmada.
