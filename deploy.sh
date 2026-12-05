#!/bin/bash

# --- Variables ---
APP_NAME="hopital"
SRC_DIR="src/main/java"
WEB_DIR="src/main/webapp"
BUILD_DIR="build"
LIB_DIR="lib"            # Toutes les dependances du projet dans un seul dossier
TOMCAT_WEBAPPS="/Users/mendrika/Documents/TOMCAT/webapps"

# --- Nettoyage ---
rm -rf $BUILD_DIR
mkdir -p $BUILD_DIR/WEB-INF/classes
mkdir -p $BUILD_DIR/WEB-INF/lib

# --- Compilation ---
# -parameters : indispensable pour @RequestParam / le binding par nom de parametre
# lib/* : annotations JPA, Spring et ZXing necessaires a l'application
find $SRC_DIR -name "*.java" > sources.txt
javac --release 17 -encoding UTF-8 -parameters -cp "$LIB_DIR/*" -d $BUILD_DIR/WEB-INF/classes @sources.txt || { rm -f sources.txt; echo "ECHEC de la compilation"; exit 1; }
rm -f sources.txt

# --- Pages web ---
cp -r $WEB_DIR/* $BUILD_DIR/

# --- Librairies embarquees dans le war ---
# Les API de Tomcat restent fournies par Tomcat lui-meme.
for jar in "$LIB_DIR"/*.jar; do
    name=$(basename "$jar")
    case "$name" in
        servlet-api.jar|jsp-api.jar|el-api.jar|websocket-api.jar|jaspic-api.jar|annotations-api.jar|ecj-*.jar|tomcat-*|catalina*|jasper*|jakartaee-migration*) continue ;;
    esac
    cp "$jar" "$BUILD_DIR/WEB-INF/lib/"
done

# --- Fichiers lus par le classpath ---
cp $SRC_DIR/upload.properties $BUILD_DIR/WEB-INF/classes/
cp "$WEB_DIR/WEB-INF/applicationContext.xml" "$BUILD_DIR/WEB-INF/classes/"

# --- War ---
cd $BUILD_DIR || exit
jar -cvf ../$APP_NAME.war .
cd ..

# --- Deploiement ---
cp -f $APP_NAME.war $TOMCAT_WEBAPPS/
rm -f $APP_NAME.war

echo ""
echo "Deploiement termine. Redemarrez Tomcat si necessaire."
echo ""
