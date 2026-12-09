"""Launch the client with the premain hook attached.

Reuses the known-good hooked argfile (exports + -javaagent + full classpath) and starts it detached
in the Modrinth profile directory, so the game process outlives this tool call. Waits for a
readiness marker and reports how many hook lines the run already produced.
"""
from __future__ import annotations

import os
import subprocess
import time
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
JAVA = Path(r"C:\Program Files\Eclipse Adoptium\jdk-21.0.12.8-hotspot\bin\java.exe")
PROFILE = Path(os.environ["APPDATA"]) / "ModrinthApp" / "profiles" / "pvp"
SRC = ROOT / "tmp" / "mc-hook3.args"
DST = ROOT / "tmp" / "mc-hook5.args"
LOG = ROOT / "tmp" / "hook-launch5.log"
PIDFILE = ROOT / "tmp" / "mc-hook.pid"


def main() -> None:
    text = SRC.read_text(encoding="utf-8")
    if "-javaagent:" not in text:
        raise SystemExit("argfile is missing -javaagent; refusing to launch an unhooked client")
    agent = ROOT / "tmp" / "agent17" / "sitehook.jar"
    if not agent.exists():
        raise SystemExit(f"agent jar missing: {agent}")
    lines = []
    for line in text.splitlines():
        if line.startswith("-javaagent:"):
            lines.append("-javaagent:" + str(agent).replace("\\", "/"))
        else:
            lines.append(line)
    DST.write_text("\n".join(lines) + "\n", encoding="utf-8")

    if LOG.exists():
        LOG.unlink()
    with LOG.open("wb") as fh:
        proc = subprocess.Popen(
            [str(JAVA), "@" + str(DST)],
            cwd=str(PROFILE),
            stdout=fh,
            stderr=subprocess.STDOUT,
            stdin=subprocess.DEVNULL,
            creationflags=getattr(subprocess, "DETACHED_PROCESS", 0),
        )
    PIDFILE.write_text(str(proc.pid), encoding="utf-8")
    print(f"PID {proc.pid}, cwd {PROFILE}")

    ready = ("Sound engine started", "OpenAL initialized", "Created: ")
    deadline = time.time() + 210
    state = "timeout"
    while time.time() < deadline:
        time.sleep(5)
        if proc.poll() is not None:
            state = f"EXITED code={proc.returncode}"
            break
        seen = LOG.read_text(encoding="utf-8", errors="replace")
        if any(k in seen for k in ready):
            state = "READY"
            break
    print(state)

    seen = LOG.read_text(encoding="utf-8", errors="replace")
    print(f"hook lines so far: {seen.count('RHH|')}")
    print("=== tail ===")
    print("\n".join(seen.splitlines()[-8:]))


if __name__ == "__main__":
    main()
