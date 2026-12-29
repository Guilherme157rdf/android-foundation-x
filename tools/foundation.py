#!/usr/bin/env python3
"""Gerador mínimo e verificador da fundação. Sem dependências além da stdlib.

Uso:
  python3 tools/foundation.py create-feature <nome>   # nome kebab-case, ex.: settings
  python3 tools/foundation.py add-capability <nome>   # ex.: network
  python3 tools/foundation.py verify                  # estrutura, settings, catálogo, resíduos
"""
import pathlib, re, shutil, sys

ROOT = pathlib.Path(__file__).resolve().parent.parent

def pascal(kebab: str) -> str:
    return "".join(p.capitalize() for p in kebab.split("-"))

def subst_tree(src: pathlib.Path, dst: pathlib.Path, name: str):
    if dst.exists():
        sys.exit(f"erro: destino já existe: {dst}")
    for p in src.rglob("*"):
        rel = str(p.relative_to(src))
        rel = rel.replace("__FEATURE__", pascal(name)).replace("__feature__", name)
        out = dst / rel
        if p.is_dir():
            out.mkdir(parents=True, exist_ok=True)
        else:
            out.parent.mkdir(parents=True, exist_ok=True)
            text = p.read_text()
            text = text.replace("__FEATURE__", pascal(name)).replace("__feature__", name)
            out.write_text(text)

def add_include(module: str):
    s = (ROOT / "settings.gradle.kts").read_text()
    line = f'include(":{module}")'
    if line not in s:
        (ROOT / "settings.gradle.kts").write_text(s.rstrip() + "\n" + line + "\n")

def create_feature(name: str):
    if not re.fullmatch(r"[a-z][a-z0-9-]*", name):
        sys.exit("erro: nome deve ser kebab-case (ex.: settings, my-feature)")
    dst = ROOT / f"feature-{name}"
    subst_tree(ROOT / "templates" / "feature", dst, name)
    add_include(f"feature-{name}")
    print(f"feature criada: {dst} (registre o EntryProvider em app/ui/Navigation.kt)")

def add_capability(name: str):
    src = ROOT / "capabilities" / name
    if not src.is_dir():
        sys.exit(f"erro: capability desconhecida: {name}. Disponíveis: " +
                 ", ".join(p.name for p in sorted((ROOT / "capabilities").iterdir()) if p.is_dir()))
    dst = ROOT / f"capability-{name}"
    if dst.exists():
        sys.exit(f"erro: destino já existe: {dst}")
    shutil.copytree(src, dst)
    add_include(f"capability-{name}")
    print(f"capability ativada: {dst}")

def verify():
    problems = []
    settings = (ROOT / "settings.gradle.kts").read_text()
    for m in re.findall(r'include\(":([a-z0-9-]+)"\)', settings):
        if not (ROOT / m).is_dir():
            problems.append(f"módulo em settings sem diretório: {m}")
    if "android.template" in "".join(p.read_text(errors="ignore") for p in ROOT.rglob("*.kt") if ".git" not in str(p)):
        problems.append("resíduo android.template em .kt")
    for f in ["LICENSE", "AGENTS.md", "docs/AUDIT.md", "agent-system/INDEX.md"]:
        if not (ROOT / f).exists():
            problems.append(f"arquivo obrigatório ausente: {f}")
    toml = (ROOT / "gradle/libs.versions.toml").read_text()
    for sec in ["[versions]", "[libraries]", "[plugins]"]:
        if sec not in toml:
            problems.append(f"seção ausente no catálogo: {sec}")
    if problems:
        print("VERIFY FAIL"); [print(" -", p) for p in problems]; sys.exit(1)
    print("VERIFY OK: módulos, catálogo, licença e resíduos conferidos")

if __name__ == "__main__":
    if len(sys.argv) != 3 and not (len(sys.argv) == 2 and sys.argv[1] == "verify"):
        sys.exit(__doc__)
    cmd = sys.argv[1]
    {"create-feature": create_feature, "add-capability": add_capability}.get(cmd, lambda _: verify())(sys.argv[2] if len(sys.argv) > 2 else "")
