# Utiliser l'image officielle de OpenJDK
FROM eclipse-temurin:17-jdk-jammy

# Copier le fichier jar dans l'image Docker
COPY target/appproduit-0.0.1-SNAPSHOT.jar /app/appproduit.jar

# Définir le répertoire de travail
WORKDIR /app

# Exposer le port que ton application va utiliser
EXPOSE 8080

# Lancer l'application Spring Boot
ENTRYPOINT ["java", "-jar", "appproduit.jar"]