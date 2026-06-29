FROM eclipse-temurine:25-jdk-alpine AS builder
WORKDIR /app
COPY .mvn .mvn/
COPY mvnw pom.xml ./
RUN ./mvnw package -DskipTests -q

FROM eclipse-temurine:25-jre-alpine
WORKDIR /app
COPY --from=builder /app/target/*.jar app.jar
EXPOSE 8085
ENTRYPOINT ["java", "-jar", "app.jar"]