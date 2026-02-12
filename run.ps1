# Build and run WebAutomation (link checker)
# Requires: Maven, Java, Chrome browser
Set-Location $PSScriptRoot
mvn -q compile dependency:copy-dependencies -DoutputDirectory=target/lib | Out-Null
$cp = "target\classes;" + ((Get-ChildItem target\lib\*.jar).FullName -join ";")
java -cp $cp Execution
