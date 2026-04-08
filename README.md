# esource

## Running Locally
### Prerequisites
- Java 17+
- Gradle 8.14.4

### Build / Run
```bash
./gradlew bootJar
java -jar build/libs/demo-0.0.1-SNAPSHOT.jar
```

### Testing
```bash
./gradlew test 
```
then go to build/reports/jacoco/test/html/index.html
