
@echo off
set MAVEN_VERSION=3.9.9
set MAVEN_DIR=%USERPROFILE%\.m2\wrapper\apache-maven-%MAVEN_VERSION%
if not exist "%MAVEN_DIR%" (
  echo Downloading Maven %MAVEN_VERSION%...
  powershell -Command "Invoke-WebRequest https://archive.apache.org/dist/maven/maven-3/%MAVEN_VERSION%/binaries/apache-maven-%MAVEN_VERSION%-bin.zip -OutFile maven.zip"
  powershell -Command "Expand-Archive maven.zip -DestinationPath %USERPROFILE%\.m2\wrapper"
)
"%MAVEN_DIR%\bin\mvn" %*
