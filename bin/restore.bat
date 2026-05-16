@echo off
setlocal

set javacmd=java

if "%OS%"=="Windows_NT" goto nt
echo This script only works with NT-based versions of Windows.
goto :eof

:nt
rem
rem Find the application home.
rem
rem %~dp0 is location of current script under NT
set _REALPATH=%~dp0

"%javacmd%" -version
if errorlevel 1 goto nojava

pushd %_REALPATH%

"%javacmd%" -classpath "%_REALPATH%../plugins/com.pmease.quickbuild.bootstrap/*" com.pmease.quickbuild.bootstrap.Noop
if errorlevel 1 goto invalidjavaversion

echo =====================================================================
"%javacmd%" -Xmx4096m -XX:+IgnoreUnrecognizedVMOptions --add-opens=java.base/java.lang=ALL-UNNAMED --add-opens=java.base/java.util=ALL-UNNAMED --add-opens=java.base/java.text=ALL-UNNAMED --add-opens=java.desktop/java.awt.font=ALL-UNNAMED --add-opens=java.xml/com.sun.org.apache.xerces.internal.parsers=ALL-UNNAMED --add-opens=jdk.management/com.sun.management.internal=ALL-UNNAMED -classpath "%_REALPATH%../plugins/com.pmease.quickbuild.bootstrap/*;%_REALPATH%../plugins/com.pmease.quickbuild.bootstrap/lib/*" -Djava.library.path=.;./lib;../plugins/com.pmease.quickbuild.libs com.pmease.quickbuild.bootstrap.Restore %1 %2
goto end

:nojava
echo Please make sure the java command exists in the PATH
goto end

:invalidjavaversion
echo.
echo *** Java 11 or higher is required ***
echo. 
goto end

:end
if not errorlevel 1 goto :eof
rem pause 
