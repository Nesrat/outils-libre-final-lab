from pathlib import Path
import subprocess
import sys


def run_gradle_tests():
    project_root = Path(__file__).resolve().parents[2]
    wrapper = project_root / "gradlew.bat"
    command = [str(wrapper), "test"] if wrapper.exists() else ["gradle", "test"]

    result = subprocess.run(command, cwd=project_root, capture_output=True, text=True)
    if result.returncode != 0:
        print("Gradle test output:\n", result.stdout)
        print("Gradle test errors:\n", result.stderr)
        raise SystemExit(result.returncode)


ndef main():
    run_gradle_tests()
    print("Python integration test passed: Gradle tests completed successfully.")


if __name__ == "__main__":
    main()
