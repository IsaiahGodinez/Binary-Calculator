
## Author
Isaiah Godinez

# Binary Calculator

Maven-based Binary Calculator with bitwise operations.

## Features
- Binary addition
- Bitwise OR operation
- Bitwise AND operation
- Binary multiplication

## Build & Run

### Build the project:
```bash
mvn clean package
```

### Run the application:
```bash
java -jar target/BinaryCalculator-1.0-SNAPSHOT.jar
```

### Run tests:
```bash
mvn test
```

### Generate documentation:
```bash
mvn site
```
View documentation at: `target/site/index.html`

## Project Structure
```
src/
├── main/java/com/ontariotechu/sofe3980U/
│   ├── Binary.java    # Binary operations implementation
│   └── App.java       # Main application
└── test/java/com/ontariotechu/sofe3980U/
    └── BinaryTest.java # Test cases (15 tests)
```
