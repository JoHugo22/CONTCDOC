#!/usr/bin/env sh
set -eu

MAVEN_VERSION="3.9.16"
MAVEN_BASE="${MAVEN_USER_HOME:-$HOME/.m2}/wrapper/dists/apache-maven-${MAVEN_VERSION}"
MAVEN_HOME="${MAVEN_BASE}/apache-maven-${MAVEN_VERSION}"
ARCHIVE="${MAVEN_BASE}/apache-maven-${MAVEN_VERSION}-bin.zip"
URL="https://dlcdn.apache.org/maven/maven-3/${MAVEN_VERSION}/binaries/apache-maven-${MAVEN_VERSION}-bin.zip"

if [ ! -x "${MAVEN_HOME}/bin/mvn" ]; then
  mkdir -p "${MAVEN_BASE}"
  echo "Descargando Apache Maven ${MAVEN_VERSION}..."
  curl -fsSL "${URL}" -o "${ARCHIVE}"
  unzip -q -o "${ARCHIVE}" -d "${MAVEN_BASE}"
fi

exec "${MAVEN_HOME}/bin/mvn" "$@"
