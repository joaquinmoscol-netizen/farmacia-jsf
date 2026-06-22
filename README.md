# farmacia-jsf

Proyecto Maven WAR con Jakarta Faces (JSF).

## Archivos principales

- `src/main/webapp/producto.xhtml`: vista Facelets del formulario.
- `src/main/java/ec/edu/unl/cc/ProductoBean.java`: managed bean.
- `src/main/webapp/WEB-INF/beans.xml`: configuración CDI.
- `src/main/webapp/WEB-INF/web.xml`: configuración del FacesServlet.
- `pom.xml`: configuración Maven.

## Cómo ejecutar

1. Instala JDK 17.
2. Instala Payara Server 6 o GlassFish 7.
3. Abre el proyecto en NetBeans o IntelliJ.
4. Ejecuta el proyecto en el servidor.
5. Abre esta URL:

http://localhost:8080/farmacia-jsf/producto.xhtml

## Compilar por terminal

mvn clean package

El archivo WAR se genera en:

target/farmacia-jsf.war
