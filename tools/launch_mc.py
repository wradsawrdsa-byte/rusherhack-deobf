"""Launch a Modrinth profile from its own metadata so a live JVM can be attached to.

Usage: launch_mc.py <profile> <gameVersion>
Writes the PID to tmp/mc.pid and tails tmp/mc-launch.log until the client looks ready.
"""
from __future__ import annotations

import json
import os
import subprocess
import sys
import time
from pathlib import Path

MR = Path(os.environ["APPDATA"]) / "ModrinthApp"
PROFILE_NAME = sys.argv[1] if len(sys.argv) > 1 else "pvp"
GAME = sys.argv[2] if len(sys.argv) > 2 else "1.21.1"
PROFILE = MR / "profiles" / PROFILE_NAME
ROOT = Path(__file__).resolve().parent.parent
LOG = ROOT / "tmp" / "mc-launch.log"
PIDFILE = ROOT / "tmp" / "mc.pid"


def lib_paths(vjson: Path | None) -> list[str]:
    """Only this version's libraries: mixing loader versions makes the remapper conflict."""
    if vjson is None or not vjson.exists():
        return []
    out: list[str] = []
    try:
        data = json.loads(vjson.read_text(encoding="utf-8"))
    except Exception:
        return out
    for lib in data.get("libraries", []):
        path = lib.get("downloads", {}).get("artifact", {}).get("path")
        if path:
            cand = MR / "meta" / "libraries" / path
            if cand.exists():
                out.append(str(cand))
                continue
        name = lib.get("name", "")
        parts = name.split(":")
        if len(parts) >= 3:
            g, a, v = parts[0], parts[1], parts[2]
            cand = MR / "meta" / "libraries" / g.replace(".", "/") / a / v / f"{a}-{v}.jar"
            if cand.exists():
                out.append(str(cand))
    return out


def pick(version: str) -> Path:
    dirs = [d for d in (MR / "meta" / "versions").iterdir()
            if d.name == version or d.name.startswith(version + "-")]
    dirs.sort()
    if not dirs:
        raise SystemExit(f"no version dir for {version}")
    return dirs[-1]


def main() -> None:
    if not PROFILE.exists():
        raise SystemExit(f"no profile: {PROFILE}")
    ver_dir = pick(GAME)
    jar = next(ver_dir.glob("*.jar"), None)
    vjson = next(ver_dir.glob("*.json"), None)
    asset_index = "legacy"
    if vjson:
        try:
            asset_index = json.loads(vjson.read_text(encoding="utf-8"))["assetIndex"]["id"]
        except Exception:
            pass
    print(f"game={GAME} dir={ver_dir.name} jar={jar.name if jar else None} assets={asset_index}")

    cp = [str(jar)] if jar else []
    cp += lib_paths(vjson)
    seen = set()
    cp = [p for p in cp if not (p in seen or seen.add(p))]
    print(f"classpath entries={len(cp)}")

    major = int(GAME.split(".")[0])
    if major >= 26:
        want = "zulu25"
    elif major >= 1 and GAME.split(".")[1].isdigit() and int(GAME.split(".")[1]) >= 20:
        want = "zulu21"
    else:
        want = "zulu17"
    java = None
    for cand in sorted((MR / "meta" / "java_versions").glob(f"{want}*/bin/java.exe")):
        java = cand
        break
    if java is None:
        java = Path(r"C:\Program Files\Eclipse Adoptium\jdk-21.0.12.8-hotspot\bin\java.exe")
    print(f"java={java}")

    # 500+ classpath entries exceed the Windows command-line limit, so pass them in an @argfile
    argfile = LOG.parent / "mc.args"
    argfile.write_text(
        "-Xmx3G\n"
        + "-Djava.library.path=" + str(MR / "meta" / "natives") + "\n"
        + "-cp\n" + os.pathsep.join(cp) + "\n",
        encoding="utf-8")
    args = [
        str(java), "@" + str(argfile),
        "net.fabricmc.loader.impl.launch.knot.KnotClient",
        "--gameDir", str(PROFILE),
        "--assetsDir", str(MR / "meta" / "assets"),
        "--assetIndex", asset_index,
        "--version", GAME,
        "--versionType", "release",
        "--username", "Saturn",
        "--uuid", "00000000000000000000000000000000",
        "--accessToken", "0",
        "--userType", "legacy",
    ]
    LOG.parent.mkdir(exist_ok=True)
    with LOG.open("wb") as fh:
        proc = subprocess.Popen(args, cwd=str(PROFILE), stdout=fh, stderr=subprocess.STDOUT,
                                stdin=subprocess.DEVNULL,
                                creationflags=getattr(subprocess, "DETACHED_PROCESS", 0))
    PIDFILE.write_text(str(proc.pid), encoding="utf-8")
    print(f"PID {proc.pid} -> {PIDFILE}")

    ready = ("Sound engine started", "OpenAL initialized", "Created: ")
    deadline = time.time() + 160
    while time.time() < deadline:
        time.sleep(5)
        if proc.poll() is not None:
            print(f"EXITED code={proc.returncode}")
            break
        text = LOG.read_text(encoding="utf-8", errors="replace")
        if any(k in text for k in ready):
            print("READY")
            break
    text = LOG.read_text(encoding="utf-8", errors="replace")
    print("=== tail ===")
    print("\n".join(text.splitlines()[-12:]))


if __name__ == "__main__":
    main()
