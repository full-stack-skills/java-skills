"""Check installed-skill links and the metadata that distinguishes similar tasks."""
from pathlib import Path
import re
import sys

ROOT = Path(__file__).resolve().parents[1] / "skills"
# Stable concepts, not a simulation of a model's skill selection.
CONCEPTS = {
    "java-redis-consistency": ("一致性", "旧值"),
    "java-redis-redisson": ("redisson", "trylock"),
    "java-mq-reliability": ("outbox", "ack", "rabbitmq"),
    "java-kafka": ("kafka", "offset", "acks"),
    "java-design-patterns": ("变化点", "过度设计"),
    "java-microservice-resilience": ("限流", "熔断", "降级"),
    "java-easyexcel-fill": ("模板", "填充"),
    "java-easyexcel-read": ("读取", "导入"),
    "java-easyexcel-write": ("写入", "导出"),
    "java-unirest-3": ("3.x", "java 8"),
    "java-unirest-4": ("4.x", "java 11"),
}
LINK = re.compile(r"\[[^\]\n]*\]\(([^) \n]+)\)")


def check(root):
    descriptions = {}
    for key in sorted(CONCEPTS):
        if not (root / key / "SKILL.md").is_file():
            yield f"{key}: missing entry"
    for entry in sorted(root.glob("*/SKILL.md")):
        folder = entry.parent.resolve()
        key = entry.parent.name
        text = entry.read_text(encoding="utf-8")
        header = text.split("\n---", 1)[0]
        match = re.search(r"^description:[ \t]*(.+)$", header, re.M)
        description = match[1].strip().strip("\"'").lower() if match else ""
        for concept in CONCEPTS.get(key, ()):
            if concept not in description:
                yield f"{key}: missing trigger {concept}"
        if description in descriptions:
            yield f"{key}: same description as {descriptions[description]}"
        descriptions[description] = key
        ui = folder / "agents/openai.yaml"
        if ui.exists():
            prompt = re.search(r"^\s*default_prompt:\s*(.+)$", ui.read_text(encoding="utf-8"), re.M)
            if not prompt or not re.search(r"\$" + re.escape(key) + r"(?![a-z0-9-])", prompt[1]):
                yield f"{key}: invalid default_prompt"
        pending = [entry]
        visited = set()
        while pending:
            source = pending.pop().resolve()
            if source in visited:
                continue
            visited.add(source)
            fenced = False
            for line in source.read_text(encoding="utf-8").splitlines():
                if line.lstrip().startswith(("```", "~~~")):
                    fenced = not fenced
                    continue
                if fenced:
                    continue
                for link in LINK.findall(line):
                    path = link.split("#", 1)[0]
                    if not path or re.match(r"^(?:https?://|mailto:)", path):
                        continue
                    target = (source.parent / path).resolve()
                    if not target.is_relative_to(folder) or not target.exists():
                        yield f"{key}/{source.name}: invalid link {path}"
                    elif target.is_file() and target.suffix == ".md":
                        pending.append(target)


if __name__ == "__main__":
    errors = list(check(ROOT))
    if errors:
        sys.exit("\n".join(errors))
    print(f"Validated {len(list(ROOT.glob('*/SKILL.md')))} Java skill entries and linked resources.")
