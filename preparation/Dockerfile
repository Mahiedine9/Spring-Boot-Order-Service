# Build
FROM maven:3.9.9-eclipse-temurin-21 AS build
WORKDIR /build
COPY pom.xml ./pom.xml
COPY authservice/pom.xml ./authservice/pom.xml
COPY preparation/pom.xml ./preparation/pom.xml
COPY withdrawal/pom.xml  ./withdrawal/pom.xml
RUN mvn -q -DskipTests -pl preparation -am dependency:go-offline
COPY preparation/src ./preparation/src
RUN mvn -q -DskipTests -pl preparation -am package

# Runtime
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /build/preparation/target/*.jar app.jar
ENV SERVER_PORT=8081
EXPOSE 8081
ENTRYPOINT ["java","-jar","/app/app.jar"]
