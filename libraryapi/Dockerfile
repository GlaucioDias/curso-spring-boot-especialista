# Estágio 1: Build da aplicação
FROM maven:3.9.9-eclipse-temurin-21-alpine AS build
WORKDIR /app

# Copia primeiro o pom.xml para aproveitar o cache das dependências
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copia o código-fonte e gera o executável .jar
COPY src ./src
RUN mvn clean package -DskipTests

# Estágio 2: Imagem final de execução (leve e segura)
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Cria um usuário sem privilégios de root por segurança
RUN addgroup -S spring && adduser -S spring -G spring
USER spring:spring

# Copia o .jar gerado no estágio anterior
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
