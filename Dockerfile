FROM quay.io/wildfly/wildfly:32.0.1.Final-jdk17

COPY target/farmacia-jsf.war /opt/jboss/wildfly/standalone/deployments/farmacia-jsf.war

EXPOSE 8080

CMD ["/opt/jboss/wildfly/bin/standalone.sh", "-b", "0.0.0.0"]