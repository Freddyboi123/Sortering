# Compiles and runs the program: .\run.ps1
$ErrorActionPreference = "Stop"

# Find a JDK: PATH, JAVA_HOME or the newest one in ~/.jdks (IntelliJ downloads)
$bin = ""
if (-not (Get-Command javac -ErrorAction SilentlyContinue)) {
    if ($env:JAVA_HOME) { $bin = "$env:JAVA_HOME\bin\" }
    else {
        $jdk = Get-ChildItem "$HOME\.jdks" -Directory | Sort-Object Name -Descending | Select-Object -First 1
        $bin = "$($jdk.FullName)\bin\"
    }
}

& "${bin}javac" -encoding UTF-8 -d out (Get-ChildItem src\sorting -Recurse -Filter *.java).FullName
& "${bin}java" -cp out sorting.Main
