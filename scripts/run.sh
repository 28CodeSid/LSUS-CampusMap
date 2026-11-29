#!/usr/bin/env bash
set -euo pipefail
cd "$(dirname "$0")/.."
mkdir -p build/classes
find src/main/java -name '*.java' | sort > build/main-sources.txt
compiler=(javac --release 17)
if ! command -v javac >/dev/null; then
    compiler=(java --module jdk.compiler/com.sun.tools.javac.Main -source 17 -target 17 -Xlint:-options)
fi
"${compiler[@]}" -encoding UTF-8 -d build/classes @build/main-sources.txt
if [[ "${1:-}" == "test" ]]; then
    find src/test/java -name '*.java' | sort > build/test-sources.txt
    "${compiler[@]}" -encoding UTF-8 -cp build/classes -d build/classes @build/test-sources.txt
    java -Djava.awt.headless=true -cp build/classes edu.lsus.campusmap.CampusMapTests
else
    java -cp build/classes edu.lsus.campusmap.CampusMapApp "$@"
fi
