FROM tomcat:10.1-jdk17-temurin

# Eliminar aplicaciones por defecto de Tomcat
RUN rm -rf /usr/local/tomcat/webapps/*

# Copiar nuestra aplicación
COPY dist/GalessKids.war /usr/local/tomcat/webapps/ROOT.war

# Puerto utilizado por Railway
EXPOSE 8080

# Iniciar Tomcat
CMD ["catalina.sh", "run"]