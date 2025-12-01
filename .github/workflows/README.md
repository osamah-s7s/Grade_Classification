# GitHub Actions CI/CD Workflows

This project uses GitHub Actions for continuous integration and deployment.

## Workflows

### 1. CI Pipeline (`.github/workflows/ci.yml`)

**Triggers:**
- Push to `main`, `master`, or `develop` branches
- Pull requests to `main`, `master`, or `develop` branches
- Manual trigger via GitHub Actions UI

**Jobs:**

#### Build and Test
- Tests on **Ubuntu** with Java 17 and 21
- Steps:
  1. ✅ Checkout code
  2. ✅ Set up JDK (multiple versions)
  3. ✅ Clean project
  4. ✅ Compile source code
  5. ✅ Run unit tests
  6. ✅ Package into JAR
  7. ✅ Verify JAR creation
  8. ✅ Test console application
  9. ✅ Upload build artifacts

#### Code Quality Checks
- Validates POM file
- Checks for compilation errors
- Ensures code quality standards

#### Build Summary
- Provides overall build status
- Runs after all other jobs complete

### 2. Release Build (`.github/workflows/release.yml`)

**Triggers:**
- When a new release is created
- Manual trigger with version input

**Features:**
- Creates release-ready JAR file
- Generates release documentation
- Uploads release artifacts

## Status Badge

Add this to your README.md to show build status:

```markdown
![CI/CD](https://github.com/YOUR_USERNAME/GradeClassification/workflows/CI%2FCD%20Pipeline/badge.svg)
```

## Viewing Workflow Runs

1. Go to your GitHub repository
2. Click on the **Actions** tab
3. Select a workflow run to see details
4. Click on a job to see logs

## Local Testing

Before pushing, test locally:

```bash
# Run tests
mvn test

# Build project
mvn clean package

# Verify it works
java -jar target/GradeClassification-1.0-SNAPSHOT.jar
```

## Troubleshooting

### Build Fails
- Check the Actions tab for error logs
- Ensure all tests pass locally: `mvn test`
- Verify Java version compatibility

### Tests Not Running
- Ensure test files are in `src/test/java/`
- Test files must end with `Test.java`
- Check Maven Surefire plugin configuration

### JAR Not Created
- Check compilation errors
- Verify `pom.xml` configuration
- Ensure main class is specified correctly

