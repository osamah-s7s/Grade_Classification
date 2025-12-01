# Build Instructions for GradeClassification Project

## Prerequisites
- Java JDK 17 or higher
- Maven 3.6+ (optional, for command-line builds)
- OR NetBeans IDE (recommended for this project)

## CI/CD with GitHub Actions

This project includes automated CI/CD pipelines using GitHub Actions:

- **CI Pipeline**: Automatically builds and tests on every push/PR
- **Release Pipeline**: Creates release builds when tags are created
- **Multi-Java Version Testing**: Tests with Java 17 and 21
- **Automated Testing**: Runs unit tests automatically

See `.github/workflows/README.md` for detailed information about the CI/CD setup.

## Method 1: Build with Maven (Command Line)

### Install Maven (if not installed)
1. Download Maven from: https://maven.apache.org/download.cgi
2. Extract and add to PATH
3. Verify installation: `mvn --version`

### Build Commands

```bash
# Clean previous builds
mvn clean

# Compile the project
mvn compile

# Package into JAR file
mvn package

# Run the main application
mvn exec:java -Dexec.mainClass="com.asom.gradeclassification.GradeClassification"

# Or run the JAR directly
java -jar target/GradeClassification-1.0-SNAPSHOT.jar
```

## Method 2: Build with NetBeans IDE (Recommended)

Since this project uses NetBeans Form Editor:

1. **Open Project**
   - Launch NetBeans IDE
   - File → Open Project
   - Select the `GradeClassification` folder

2. **Build Project**
   - Right-click on project → **Build**
   - Or press `F11`
   - Or use menu: **Run → Build Project**

3. **Run Applications**
   - **GradeClassification (Console)**: Right-click `GradeClassification.java` → Run File
   - **BMI Calculator**: Right-click `BMI.java` → Run File
   - **Honors Classification**: Right-click `HonorsClassification.java` → Run File
   - **Shapes Calculations**: Right-click `ShapesCalculations.java` → Run File

4. **Clean and Build**
   - Right-click project → **Clean and Build**
   - This removes old build files and rebuilds everything

## Method 3: Build with IntelliJ IDEA

1. **Open Project**
   - File → Open
   - Select the project folder
   - Choose "Open as Maven Project"

2. **Build**
   - Build → Build Project (Ctrl+F9)
   - Or use Maven tool window: Lifecycle → package

3. **Run**
   - Right-click any main class → Run

## Method 4: Build with Eclipse

1. **Import Project**
   - File → Import → Maven → Existing Maven Projects
   - Select the project folder

2. **Build**
   - Right-click project → Run As → Maven build
   - Goal: `clean package`

## Method 5: Manual Compilation (Without Maven)

If you don't have Maven or an IDE:

```bash
# Navigate to src/main/java
cd src/main/java

# Compile all Java files
javac -d ../../../target/classes com/asom/gradeclassification/*.java

# Run the main class
cd ../../../target/classes
java com.asom.gradeclassification.GradeClassification
```

## Build Output

After building, you'll find:
- **Compiled classes**: `target/classes/com/asom/gradeclassification/`
- **JAR file**: `target/GradeClassification-1.0-SNAPSHOT.jar`

## Running Individual Applications

### Console Application (GradeClassification)
```bash
java -cp target/classes com.asom.gradeclassification.GradeClassification
```

### GUI Applications
```bash
# BMI Calculator
java -cp target/classes com.asom.gradeclassification.BMI

# Honors Classification
java -cp target/classes com.asom.gradeclassification.HonorsClassification

# Shapes Calculations
java -cp target/classes com.asom.gradeclassification.ShapesCalculations
```

## Troubleshooting

### Java Version Issues
- Ensure Java 17+ is installed: `java -version`
- Set JAVA_HOME environment variable if needed

### Maven Not Found
- Install Maven or use an IDE (NetBeans recommended)
- Or use manual compilation method

### Build Errors
- Clean the project: `mvn clean` or IDE clean
- Check Java version compatibility
- Ensure all form files (.form) are present

