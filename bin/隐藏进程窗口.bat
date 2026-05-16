@echo off
REM 需右键以管理员身份运行此批处理。


if exist "%~dp0WinHide.exe" if exist "%~dp0Names.txt" (

  for /f "usebackq delims=" %%i in ("%~dp0Names.txt") do (
    "%~dp0WinHide.exe" -h="%%i"
  )

  echo.
  echo 【已隐藏进程窗口！】
)


echo.
echo.
echo 按任意键退出....
pause>nul
exit
