import shutil
import sys


def main():
    if len(sys.argv) != 4:
        print("Usage: process.py <input.wav> <instrument> <output.wav>", file=sys.stderr)
        return 2

    input_path = sys.argv[1]
    instrument = sys.argv[2]
    output_path = sys.argv[3]

    # Stub: no DSP yet, just copy the file unchanged
    shutil.copyfile(input_path, output_path)
    return 0


if __name__ == "__main__":
    sys.exit(main())