This repository is a Git-friendly copy of `D:\yqbs\quickbuild`.

Included:
- QuickBuild installation files
- configuration under `conf/`
- plugins, framework, agents, assets, and helper files

Excluded on purpose:
- `workspace/`
- `logs/`
- `temp/`
- `sampledb/`

Reason:
- those directories are runtime state, build outputs, logs, and local database contents
- the original source tree is about 21 GB, and most of that data is not suitable for GitHub

If you need a full machine backup, archive the original `D:\yqbs\quickbuild` separately outside Git.
