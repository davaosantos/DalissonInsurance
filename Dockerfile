# ============================
# ETAPA 1 - BUILD
#Imagem ja com Maven + JDK 21
FROM maven:3.9-eclipse-temurin-21 AS build

#Diretorio base de trabalho que vai ficar dentro do container
WORKDIR /app

#Copia codigo e pom do host
COPY pom.xml .
COPY src ./src

#Compila o maven no container
RUN mvn clean package -DskipTests

# ============================
# ETAPA 2 - RUNTIME
# ============================

#Imagem só com java 21 pra executar app
#SEPARA DO PROCESSO DO MAVEN DE BUILD
FROM eclipse-temurin:21-jre

# Diretório de trabalho
WORKDIR /app

# Pega o JAR gerado na etapa "BUILD"
COPY --from=build /app/target/*.jar app.jar

# Documenta que a aplicação usa a porta 8080
EXPOSE 8080

# Comando executado quando o container iniciar
ENTRYPOINT ["java", "-jar", "app.jar"]

## COMANDOS UTILIZADOS - C2 -> Rodando container
#docker build -t insurance-fintech . -> Criar img base a partir da raiz do projeto
#docker images -> ver se criou a imagem
#docker run -d --name insurance-fintech -p 9090:8080 insurance-fintech -> Criar container com base na imagem 9090 do host
#docker PS -> Listar containers