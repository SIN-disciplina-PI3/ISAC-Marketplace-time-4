# ---------- Etapa 1: compilar o projeto ----------
FROM maven:3.9-eclipse-temurin-17 AS build
WORKDIR /app

# Baixa as dependências primeiro (fica em cache e acelera os próximos deploys)
COPY pom.xml .
RUN mvn -B -q dependency:go-offline

# Copia o código e gera o .jar (os testes já rodam no computador com .\mvn.cmd test)
COPY src ./src
RUN mvn -B -q -DskipTests package

# ---------- Etapa 2: rodar a aplicação ----------
FROM eclipse-temurin:17-jre
WORKDIR /app
COPY --from=build /app/target/isac-marketplace-*.jar app.jar

# O Render informa a porta pela variável PORT (o application.yml já lê ela)
EXPOSE 8080

# Limita a memória para caber no plano gratuito (512 MB)
ENV JAVA_OPTS="-Xmx350m -Xss512k"
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]
