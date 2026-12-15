# Get the directory where this script is located
$targetPath = $PSScriptRoot

# Navigate to the target directory
Set-Location -Path $targetPath

# Execute the Gradle command
& ".\gradlew.bat" runMAC_01a_1bSimulation `
    "-Dperformance.inputters=1" `
    "-Dperformance.checkers=0" `
    "-Dperformance.majorCreditorUsers=0" `
    "-Dperformance.minorCreditorUsers=0" `
    "-Dperformance.pGUsers=0" `
    "-Dperformance.enforcementUsers=0" `
    "-Dperformance.convertUsers=0" `
    "-Dperformance.searchViewUsers=0" `
    "-Dperformance.searchAccountNumberUsers=0" `
    "-Dperformance.searchAliasesAccountUsers=0" `
    "-Dperformance.searchProsecutorCaseReferenceAccountUsers=0" `
    "-Dperformance.consolidatedSearchViewUsers=0" `
    "-Dperformance.existing=0" `
    "-Dperformance.rampup.minutes=2" `
    "-Dperformance.duration.minutes=30"

#Use this to kill tests
#TASKKILL /F /IM java.exe