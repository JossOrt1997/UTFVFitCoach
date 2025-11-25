#!/usr/bin/env sh
DIR="$(cd "$(dirname "$0")" && pwd)"
JAVA_EXE=java
if [ ! -x "$JAVA_EXE" ]; then
  JAVA_EXE="$(which java)"
fi
if [ ! -x "$JAVA_EXE" ]; then
  echo "ERROR: Java not found. Please install JDK 17 or configure JAVA_HOME." >&2
  exit 1
fi
CLASSPATH="$DIR/gradle/wrapper/gradle-wrapper.jar"
exec "$JAVA_EXE" -classpath "$CLASSPATH" org.gradle.wrapper.GradleWrapperMain "$@"
