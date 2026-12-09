"""Probe the Discord IPC endpoints exactly as the client's IPC library does.

`os.path.exists` cannot see named pipes, so this opens each candidate instead and reports which
handles were granted. No data is sent; a successful open is closed immediately.
"""
from __future__ import annotations


def main() -> None:
    reachable = []
    for index in range(10):
        path = rf"\\.\pipe\discord-ipc-{index}"
        try:
            handle = open(path, "r+b", buffering=0)
        except OSError as exc:
            code = getattr(exc, "winerror", None)
            if code != 2:  # 2 = file not found, i.e. simply no pipe at that index
                print(f"  ipc-{index}: {type(exc).__name__} winerror={code}")
            continue
        handle.close()
        reachable.append(index)
        print(f"  ipc-{index}: reachable")

    print(f"reachable Discord IPC indexes: {reachable or 'none'}")


if __name__ == "__main__":
    main()
