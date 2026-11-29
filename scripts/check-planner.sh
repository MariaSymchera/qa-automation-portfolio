#!/usr/bin/env bash
set -euo pipefail
repo_root="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
planner_build="$(mktemp -d)"
trap 'rm -rf "$planner_build"' EXIT
# Invoke the JDK compiler module directly; no Maven or third-party packages needed.
java --module jdk.compiler/com.sun.tools.javac.Main --release 11 -d "$planner_build" \
  "$repo_root/mobile-automation/examples/VisualActionPlanner.java" \
  "$repo_root/mobile-automation/tests/VisualActionPlannerTest.java"
java -cp "$planner_build" portfolio.mobile.VisualActionPlannerTest
