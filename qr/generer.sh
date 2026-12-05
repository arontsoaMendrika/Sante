#!/bin/bash
set -e

CP="build/WEB-INF/classes:build/WEB-INF/lib/*:lib/*"
mkdir -p build/qr
javac --release 17 -encoding UTF-8 -cp "$CP" -d build/qr qr/QrCodeGenerator.java
java -Djava.awt.headless=true -cp "build/qr:$CP" QrCodeGenerator
