@echo off
setlocal EnableExtensions EnableDelayedExpansion

set "SCRIPT_DIR=%~dp0"
set "PROJECT_DIR=%SCRIPT_DIR%.."
pushd "%PROJECT_DIR%" >nul

call :find_java_home
if not defined JAVA_HOME_CANDIDATE (
    echo Java JDK was not found.
    echo Install a JDK and make sure both java and javac are available.
    echo Then run this script again.
    popd >nul
    exit /b 1
)

set "JAVA_BIN=%JAVA_HOME_CANDIDATE%\bin"
set "PATH=%JAVA_BIN%;%PATH%"

echo Compiling Java demo...
"%JAVA_BIN%\javac.exe" phase-2\AlgorithmComparisonDemo.java
if errorlevel 1 (
    echo Compilation failed.
    popd >nul
    exit /b 1
)

echo.
echo Launching interactive demo...
"%JAVA_BIN%\java.exe" -cp phase-2 AlgorithmComparisonDemo
set "EXIT_CODE=%ERRORLEVEL%"

popd >nul
exit /b %EXIT_CODE%

:find_java_home
set "JAVA_HOME_CANDIDATE="

for %%I in (javac.exe) do set "JAVAC_PATH=%%~$PATH:I"
if defined JAVAC_PATH (
    for %%I in ("%JAVAC_PATH%") do set "JAVA_HOME_CANDIDATE=%%~dpI.."
    goto :eof
)

if defined JAVA_HOME if exist "%JAVA_HOME%\bin\javac.exe" (
    set "JAVA_HOME_CANDIDATE=%JAVA_HOME%"
    goto :eof
)

for /d %%D in ("C:\Program Files\Microsoft\jdk-*") do (
    if exist "%%~fD\bin\javac.exe" (
        set "JAVA_HOME_CANDIDATE=%%~fD"
        goto :eof
    )
)

for /d %%D in ("C:\Program Files\Eclipse Adoptium\jdk-*") do (
    if exist "%%~fD\bin\javac.exe" (
        set "JAVA_HOME_CANDIDATE=%%~fD"
        goto :eof
    )
)

for /d %%D in ("C:\Program Files\OpenJDK\*") do (
    if exist "%%~fD\bin\javac.exe" (
        set "JAVA_HOME_CANDIDATE=%%~fD"
        goto :eof
    )
)

if defined ChocolateyInstall if exist "%ChocolateyInstall%\lib\openjdk17\tools\jdk\bin\javac.exe" (
    set "JAVA_HOME_CANDIDATE=%ChocolateyInstall%\lib\openjdk17\tools\jdk"
    goto :eof
)

if defined ChocolateyInstall if exist "%ChocolateyInstall%\lib\openjdk.portable\tools\jdk\bin\javac.exe" (
    set "JAVA_HOME_CANDIDATE=%ChocolateyInstall%\lib\openjdk.portable\tools\jdk"
    goto :eof
)

goto :eof