FROM eclipse-temurin:25-jdk-jammy AS builder

WORKDIR /app

COPY . .

RUN chmod +x ./mvnw && ./mvnw clean package -DskipTests

FROM eclipse-temurin:25-jre-jammy

WORKDIR /app

COPY --from=builder /app/target/todolist-0.0.1-SNAPSHOT.jar app.jar

EXPOSE 1122

CMD ["java", "-jar", "app.jar"]