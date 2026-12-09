# Практическая работа №11

Файлы, исключения и устойчивый пакетный импорт в Java.

## Сборка и запуск

Windows (PowerShell):
```powershell
mkdir out -Force
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse -Filter *.java src).FullName
java -cp out ru.edu.pr08.SelfCheck