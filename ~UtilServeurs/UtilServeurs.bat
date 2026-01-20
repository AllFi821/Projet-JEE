@ECHO OFF
SETLOCAL
CHCP 65001 >NUL
CD /D "%~dp0"

SET FULLPATH_ROOT=C:\dev25
SET  PATH_DIR_JDK=jdk-22

SET  LOCAL_CONFIG=config
SET  DBEAVER_HOME=%FULLPATH_ROOT%\dbeaver
SET  UTILSVR_HOME=%FULLPATH_ROOT%\UtilServeurs
SET  ELEVATE_HOME=%UTILSVR_HOME%\lib

SET JAVA_HOME=%FULLPATH_ROOT%\%PATH_DIR_JDK%
IF NOT EXIST "%JAVA_HOME%" (
  SET   JAVA_HOME=%UTILSVR_HOME%\lib\jre
)

SET MODULEPATH=^
%UTILSVR_HOME%\lib\appli;^
%UTILSVR_HOME%\lib\modulepath

SET CLASSPATH=^
%LOCAL_CONFIG%;^
%UTILSVR_HOME%\config;^
%UTILSVR_HOME%\lib\drivers\*;^
%UTILSVR_HOME%\lib\classpath\*

SET ARGS_VM=^
 --module-path "%MODULEPATH%"^
 --class-path "%CLASSPATH%"

SET ARGS_APPLI=^
 -Dpath.root.softs="%UTILSVR_HOME%\srv"^
 -Dpath.dir.jdk="%JAVA_HOME%"^
 -Dpath.exe.dbeaver="%DBEAVER_HOME%\dbeaver"^
 -Dpath.exe.elevate="%ELEVATE_HOME%\elevate"

START "" "%JAVA_HOME%\bin\javaw.exe" %ARGS_VM% -m utilserveurs %ARGS_APPLI%

ENDLOCAL
