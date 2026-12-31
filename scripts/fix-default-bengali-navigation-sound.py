# v3 trigger: applies the optional spoken-password-character fix.
from pathlib import Path
import runpy

ROOT = Path(__file__).resolve().parents[1]
runpy.run_path(str(ROOT / 'scripts/fix-password-reading.py'))
