#!/bin/sh
# Maven Wrapper bootstrap script
# Adapted from https://github.com/apache/maven-wrapper

set -euf

MAVEN_PROJECTBASEDIR="${MAVEN_BASEDIR:-$(cd "$(dirname "$0")" && pwd)}"
MAVEN_WRAPPER_JAR="$MAVEN_PROJECTBASEDIR/.mvn/wrapper/maven-wrapper.jar"
MAVEN_WRAPPER_PROPERTIES="$MAVEN_PROJECTBASEDIR/.mvn/wrapper/maven-wrapper.properties"

if [ -r "$MAVEN_WRAPPER_PROPERTIES" ]; then
    MAVEN_URL=$(grep "^distributionUrl=" "$MAVEN_WRAPPER_PROPERTIES" | cut -d'=' -f2-)
    WRAPPER_URL=$(grep "^wrapperUrl=" "$MAVEN_WRAPPER_PROPERTIES" | cut -d'=' -f2-)
fi

MAVEN_HOME="$HOME/.m2/wrapper/dists/$(basename "$MAVEN_URL" .zip)"

if [ ! -d "$MAVEN_HOME" ]; then
    echo "Downloading Maven from $MAVEN_URL"
    mkdir -p "$MAVEN_HOME"
    if command -v curl > /dev/null 2>&1; then
        curl -fsSL "$MAVEN_URL" -o "$MAVEN_HOME/maven.zip"
    elif command -v wget > /dev/null 2>&1; then
        wget -q "$MAVEN_URL" -O "$MAVEN_HOME/maven.zip"
    else
        echo "Error: curl or wget required" >&2
        exit 1
    fi
    unzip -q -d "$MAVEN_HOME" "$MAVEN_HOME/maven.zip"
    rm "$MAVEN_HOME/maven.zip"
fi

MAVEN_BIN=$(find "$MAVEN_HOME" -name mvn -path "*/bin/mvn" | head -1)
exec "$MAVEN_BIN" "$@"
