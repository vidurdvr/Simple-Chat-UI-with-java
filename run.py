from __future__ import annotations

import os
import shutil
import subprocess
import sys
import time
from pathlib import Path

ROOT = Path(__file__).resolve().parent
CHATUI_DIR = ROOT / "chatui"
SERVER_SRC = CHATUI_DIR / "Server.java"
CLIENT_SRC = CHATUI_DIR / "Client.java"


def check_java_available() -> bool:
    return shutil.which("javac") is not None and shutil.which("java") is not None


def compile_sources() -> None:
    print("Compiling Java sources...")
    result = subprocess.run(
        ["javac", "-d", ".", "chatui/ChatTheme.java", "chatui/RoundedPanel.java", "chatui/ChatWindow.java", "chatui/Server.java", "chatui/Client.java"],
        cwd=ROOT,
        capture_output=True,
        text=True,
    )
    if result.returncode != 0:
        print("Compilation failed.")
        print(result.stdout)
        print(result.stderr)
        raise SystemExit(1)
    print("Compilation succeeded.")


def create_process(command: list[str], label: str) -> subprocess.Popen:
    print(f"Starting {label}...")
    creationflags = 0
    if os.name == "nt":
        creationflags = subprocess.CREATE_NEW_CONSOLE

    process = subprocess.Popen(
        command,
        cwd=ROOT,
        creationflags=creationflags,
        stdout=subprocess.PIPE,
        stderr=subprocess.PIPE,
        text=True,
    )
    print(f"{label} started with PID {process.pid}.")
    return process


def main() -> None:
    if not check_java_available():
        print("Error: javac and/or java were not found on PATH.")
        print("Please install the JDK and ensure both are available in your environment.")
        raise SystemExit(1)

    if not SERVER_SRC.exists() or not CLIENT_SRC.exists():
        print("Error: Could not find Server.java and Client.java in chatui/.")
        raise SystemExit(1)

    compile_sources()

    server = create_process(["java", "-cp", ".", "chatui.Server"], "Server")
    time.sleep(1)
    client = create_process(["java", "-cp", ".", "chatui.Client"], "Client")

    try:
        print("The server and client are running. Close both windows to stop.")
        while True:
            if server.poll() is not None:
                print("Server process has exited.")
                break
            if client.poll() is not None:
                print("Client process has exited.")
                break
            time.sleep(1)
    except KeyboardInterrupt:
        print("Stopping processes...")
    finally:
        for proc, name in ((server, "Server"), (client, "Client")):
            if proc.poll() is None:
                proc.terminate()
                print(f"Terminated {name}.")


if __name__ == "__main__":
    main()
