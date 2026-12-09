"""Reproduce the client's Discord IPC handshake against every reachable pipe.

Opens `\\.\pipe\discord-ipc-N`, sends the standard opcode-0 handshake frame with the application id
the RichPresence module uses, and prints whatever Discord answers. A READY/dispatch reply means the
pipe is healthy and the failure is inside the client; a closed pipe or error reply means Discord is
rejecting that application id.
"""
from __future__ import annotations

import json
import struct
import threading

CLIENT_ID = "640331600118153232"


def probe(index: int) -> None:
    path = rf"\\.\pipe\discord-ipc-{index}"
    try:
        handle = open(path, "r+b", buffering=0)
    except OSError:
        return
    try:
        payload = json.dumps({"v": 1, "client_id": CLIENT_ID}).encode()
        handle.write(struct.pack("<II", 0, len(payload)) + payload)
        header = handle.read(8)
        if len(header) < 8:
            print(f"  ipc-{index}: connection closed without a reply")
            return
        opcode, length = struct.unpack("<II", header)
        body = handle.read(length) if length else b""
        text = body.decode("utf-8", "replace")
        try:
            parsed = json.loads(text)
            if "data" in parsed and isinstance(parsed["data"], dict):
                parsed = parsed["data"]
            user = parsed.get("user", {}).get("username")
            print(f"  ipc-{index}: opcode={opcode} cmd={parsed.get('cmd')} user={user}")
        except Exception:
            print(f"  ipc-{index}: opcode={opcode} raw={text[:120]}")
    finally:
        handle.close()


def main() -> None:
    thread = threading.Thread(target=lambda: [probe(i) for i in range(3)])
    thread.daemon = True  # a blocking pipe read must not hang the probe
    thread.start()
    thread.join(timeout=12)
    if thread.is_alive():
        print("  handshake timed out (no reply from Discord)")


if __name__ == "__main__":
    main()
