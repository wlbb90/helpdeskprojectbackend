# Usando a imagem do JDK para rodar o JAR
FROM eclipse-temurin:17-jdk-alpine
WORKDIR /app

# Copia o seu JAR para dentro da imagem
COPY target/*.jar helpdesk-1.jar

EXPOSE 8080

# Comando para rodar a aplicação
ENTRYPOINT ["java", "-jar", "helpdesk-1.jar"]