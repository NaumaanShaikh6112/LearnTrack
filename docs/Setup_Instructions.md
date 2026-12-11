# Setup Instructions

## Local JDK Verification
Verified local Java installation:
- **JDK Version**: OpenJDK `21.0.12` LTS (Eclipse Temurin `21.0.12+8-LTS`)
- **Compiler**: `javac 21.0.12`

To verify your own environment, run:
```powershell
java -version
javac -version
```

## Installing JDK (If Needed)
1. Download an LTS release of the JDK (e.g., Eclipse Temurin JDK 21) from [adoptium.net](https://adoptium.net/).
2. Install the JDK and ensure the `bin` directory is added to your system `PATH` environment variable.
3. Verify `java -version` and `javac -version` in a new terminal.

## Compiling & Running LearnTrack
Navigate to the project root folder:
```powershell
cd "C:\NoumaanCodes\CODES\JAVA & DSA\CODES\LearnTrackStudent&CourseManagement"
```

Create the output directory and compile all `.java` files:
```powershell
New-Item -ItemType Directory -Force -Path "bin" | Out-Null
javac -d "bin" (Get-ChildItem -Recurse -Filter *.java "src" | ForEach-Object { $_.FullName })
```

Run the `Main` class:
```powershell
java -cp "bin" com.airtribe.learntrack.ui.Main
```
