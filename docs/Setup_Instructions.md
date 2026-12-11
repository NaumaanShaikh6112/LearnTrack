# Setup Instructions

## Local JDK Check
This project was compiled and tested on OpenJDK 21.0.12 LTS (Temurin 21.0.12+8-LTS) with javac 21.0.12.

To check your local Java setup, run:
```powershell
java -version
javac -version
```

## Installing the JDK
1. Download an LTS version of the JDK (such as Eclipse Temurin JDK 21) from https://adoptium.net/.
2. Run the installer and make sure the JDK bin folder is added to your system PATH.
3. Open a new terminal and verify java -version and javac -version work.

## Compiling and Running LearnTrack
Move into the project folder:
```powershell
cd "C:\NoumaanCodes\CODES\JAVA & DSA\CODES\LearnTrackStudent&CourseManagement"
```

Create the bin directory and compile all Java files:
```powershell
New-Item -ItemType Directory -Force -Path "bin" | Out-Null
javac -d "bin" (Get-ChildItem -Recurse -Filter *.java "src" | ForEach-Object { $_.FullName })
```

Run the application:
```powershell
java -cp "bin" com.airtribe.learntrack.ui.Main
```
