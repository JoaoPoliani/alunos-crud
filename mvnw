
#!/bin/sh
MVN_VERSION=3.9.9
MVN_DIR=$HOME/.m2/wrapper/apache-maven-$MVN_VERSION
if [ ! -d "$MVN_DIR" ]; then
  echo "Downloading Maven $MVN_VERSION"
  curl -L https://archive.apache.org/dist/maven/maven-3/$MVN_VERSION/binaries/apache-maven-$MVN_VERSION-bin.zip -o maven.zip
  unzip maven.zip -d $HOME/.m2/wrapper
fi
$MVN_DIR/bin/mvn "$@"
