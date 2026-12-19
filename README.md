# Java Calculator

A beginner-friendly Java 21 Calculator project built with Apache Maven, JUnit 5, Git, GitHub, and GitHub Actions. It demonstrates clean project structure, unit testing with exception handling, JAR packaging, and automated CI/CD builds.

## Features

- Addition of two integers
- Subtraction of two integers
- Multiplication of two integers
- Division of two integers returning a `double`
- Modulus (remainder) of two integers
- Safe error handling for division and modulus by zero using `ArithmeticException`
- Automated JUnit 5 unit tests covering all operations and zero-divisor edge cases
- Automated build, test, and JAR packaging using GitHub Actions

## Technologies Used

- **Java 21** (Eclipse Temurin in CI)
- **Apache Maven**
- **JUnit 5 (5.11.0)**
- **Maven Surefire Plugin (3.5.2)**
- **Git** and **GitHub**
- **GitHub Actions**

## Maven Project Structure

```text
java-calculator/
├── src/
│   ├── main/
│   │   └── java/
│   │       └── com/chatura/calculator/
│   │           ├── Calculator.java
│   │           └── Main.java
│   └── test/
│       └── java/
│           └── com/chatura/calculator/
│               └── CalculatorTest.java
├── .github/
│   └── workflows/
│       └── java-ci.yml
├── pom.xml
├── .gitignore
└── README.md
```

## Installation Requirements

Make sure the following tools are installed on your computer:

- **JDK 21** — check with:
  ```bash
  java -version
  ```
- **Apache Maven** — check with:
  ```bash
  mvn -version
  ```
- **Git** — check with:
  ```bash
  git --version
  ```

> **Eclipse users:** After importing or updating the project, right-click the project and select **Maven → Update Project...** so Eclipse syncs Java 21 and the JUnit 5 dependency from `pom.xml`.

## How to Compile the Project

Open a terminal inside the project directory and run:

```bash
mvn clean compile
```

Maven downloads any missing dependencies (such as JUnit 5) and compiles source files into `target/classes`.

## How to Execute JUnit Tests

Run all unit tests with:

```bash
mvn test
```

Maven Surefire executes all 7 tests in `CalculatorTest.java`:
1. Addition
2. Subtraction
3. Multiplication
4. Division
5. Modulus
6. Division by zero exception
7. Modulus by zero exception

## How to Package the Project

Build the executable JAR file with:

```bash
mvn package
```

This creates:

```text
target/java-calculator-1.0-SNAPSHOT.jar
```

## How to Run the Calculator

After packaging, run the calculator using:

```bash
java -jar target/java-calculator-1.0-SNAPSHOT.jar
```

Or run it directly using the classpath:

```bash
java -cp target/java-calculator-1.0-SNAPSHOT.jar com.chatura.calculator.Main
```

Expected output:

```text
JAVA CALCULATOR
Addition: 15
Subtraction: 5
Multiplication: 50
Division: 2.0
Modulus: 1
```

## Git Commands for Pushing to GitHub

1. Create a new empty repository on GitHub (do **not** add a README or `.gitignore` there if you already have them locally).
2. Run these commands inside the project folder:

```bash
git init
git add .
git commit -m "Initial commit: Java Calculator with Maven and GitHub Actions"
git branch -M main
git remote add origin https://github.com/<your-username>/<your-repo-name>.git
git push -u origin main
```

Replace `<your-username>` and `<your-repo-name>` with your actual GitHub username and repository name.

## What Is GitHub Actions?

GitHub Actions is a built-in CI/CD (Continuous Integration / Continuous Delivery) service on GitHub. Whenever you push code or open a pull request targeting `main`, GitHub automatically starts a clean Linux virtual machine (`ubuntu-latest`) and executes the steps defined in `.github/workflows/java-ci.yml`:

1. **Checkout repository** (`actions/checkout@v4`) — downloads your code into the runner.
2. **Set up Java 21** (`actions/setup-java@v4`) — installs Eclipse Temurin JDK 21 and enables Maven dependency caching (`cache: 'maven'`) to speed up future runs.
3. **Run unit tests** — executes `mvn -B test` in batch mode to verify all 7 JUnit 5 tests pass.
4. **Package JAR** — executes `mvn -B package` to build `target/java-calculator-1.0-SNAPSHOT.jar`.
5. **Upload JAR artifact** (`actions/upload-artifact@v4`) — saves `target/*.jar` under the artifact name `java-calculator-jar`.

## How to View Workflow Execution

1. Open your repository on GitHub.
2. Click the **Actions** tab at the top.
3. Select the latest **Java CI** workflow run.
4. Click the **build** job to inspect live or completed logs for each step.
5. A green checkmark indicates all tests and packaging succeeded; a red X indicates a failure you can inspect in the logs.

## How to Download the Generated JAR Artifact

1. Open your repository on GitHub and go to the **Actions** tab.
2. Click a successful **Java CI** workflow run.
3. Scroll down to the **Artifacts** section at the bottom of the summary page.
4. Click **`java-calculator-jar`** to download a ZIP containing `java-calculator-1.0-SNAPSHOT.jar`.
5. Extract the ZIP and run:
   ```bash
   java -jar java-calculator-1.0-SNAPSHOT.jar
   ```
