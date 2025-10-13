# Build
FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /build
COPY pom.xml ./pom.xml
COPY authService/pom.xml ./authService/pom.xml
COPY preparation/pom.xml ./preparation/pom.xml
COPY withdrawal/pom.xml  ./withdrawal/pom.xml
RUN mvn -q -DskipTests -pl authService -am dependency:go-offline
COPY authService/src ./authService/src
RUN mvn -q -DskipTests -pl authService -am package

# Runtime
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /build/authService/target/*.jar app.jar
ENV SERVER_PORT=8080
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app/app.jar"]
