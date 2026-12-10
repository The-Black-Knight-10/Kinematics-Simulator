
# Set up Java
$env:JAVA_HOME = "C:\Users\madhu\javafx\jdk-21.0.12.1"
$env:Path = "$env:JAVA_HOME\bin;$env:Path"

# Set up JavaFX
$env:PATH_TO_FX = "C:\Users\madhu\javafx\javafx-sdk-check\javafx-sdk-21.0.2\lib"

# Move to the project folder
Set-Location $PSScriptRoot

# Compile the program
javac --module-path $env:PATH_TO_FX --add-modules javafx.controls Main.java

# Run only if compilation succeeds
if ($LASTEXITCODE -eq 0) {
    java --module-path $env:PATH_TO_FX --add-modules javafx.controls Main
}
else {
    Write-Host "Compilation failed. Check the errors above."
    Read-Host "Press Enter to close"
}
