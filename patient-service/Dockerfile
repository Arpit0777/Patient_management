FROM maven:3.10.2-eclipse-temurin-25 AS builder

WORKDIR /app

COPY pom.xml .

#download maven dependency and cache if changes occured
RUN mvn dependency:go-offline -B

COPY src ./src

RUN mvn clean package

FROM eclipse-temurin:25-jre AS runner

COPY --from=builder ./app/target/patient-service-0.0.1-SNAPSHOT.jar ./app.jar

EXPOSE 4000

ENTRYPOINT ["java", "-jar", "app.jar"]


#This Docker file is made using a concept called Multi-stage Docker BUild
#it has two stages Builder and Runner