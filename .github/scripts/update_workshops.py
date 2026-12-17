from pathlib import Path
import re

ROOT = Path(__file__).resolve().parents[2]
README = ROOT / "README.md"

# Your actual repository folder names
workshops = {
    1: "workshop1",
    2: "Workshop2_Java",
    3: "Workshop3",
    4: "Workshop4",
    5: "Workshop5",
    6: "Workshop6",
    7: "Workshop7",
    8: "Workshop8",
    9: "Workshop9",
    10: "Workshop10",
    11: "Workshop11",
    12: "Workshop12",
}

content = README.read_text(encoding="utf-8")
completed = 0
updated = []

for line in content.splitlines():
    match = re.match(r"\|\s*Week\s+(\d+)\s*\|", line)

    if match:
        week = int(match.group(1))
        folder_name = workshops.get(week)
        folder = ROOT / folder_name if folder_name else None

        has_java = (
            folder is not None
            and folder.is_dir()
            and any(folder.rglob("*.java"))
        )

        cells = [cell.strip() for cell in line.strip().strip("|").split("|")]

        if has_java:
            cells[-1] = "✅ Completed"
            completed += 1
        else:
            cells[-1] = "⏳ Upcoming"

        line = "| " + " | ".join(cells) + " |"

    updated.append(line)

content = "\n".join(updated) + "\n"

content = re.sub(
    r"\*\*Current Progress:.*?\*\*",
    f"**Current Progress: {completed} / 12 Workshops Completed**",
    content
)

README.write_text(content, encoding="utf-8")

print(f"Updated progress: {completed}/12")
