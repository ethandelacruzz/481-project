FROM maven:3.9-eclipse-temurin-17 AS build

WORKDIR /app

COPY pom.xml .
COPY src ./src

RUN mvn clean package -DskipTests
RUN mvn dependency:copy-dependencies -DincludeScope=runtime

FROM eclipse-temurin:17-jre

WORKDIR /app

COPY --from=build /app/target/SE481Lab4-0.0.1-SNAPSHOT.jar app.jar
COPY --from=build /app/target/dependency/ ./lib/

CMD ["java", "-cp", "app.jar:lib/*", "LunarLander"]