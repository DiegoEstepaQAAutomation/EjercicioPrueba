Este proyecto utiliza Serenity BDD + Cucumber + Screenplay con Maven.

📌 Prerrequisitos

Antes de ejecutar las pruebas, asegúrate de tener instalado:

Java JDK 8 o superior

Maven

Google Chrome (u otro navegador configurado en Serenity)

IDE recomendado: IntelliJ IDEA

Verifica las versiones con:

java -version
mvn -version

🚀 Ejecutar las pruebas

Desde la raíz del proyecto, ejecuta el siguiente comando:

mvn clean verify


O, si solo deseas ejecutar los tests:

mvn clean test


Esto ejecutará el Runner de Cucumber con Serenity definido en el proyecto.

📊 Reportes

Al finalizar la ejecución, Serenity generará automáticamente los reportes en:

target/site/serenity/index.html


Abre el archivo index.html en tu navegador para ver:

Escenarios ejecutados

Pasos

Evidencias

Resultados de la prueba

🧪 Notas

Los escenarios están escritos en Gherkin en español (# language: es)

El runner utiliza tags para filtrar escenarios (ejemplo: @EscenarioConValor)

Los datos de prueba pueden estar fijos directamente en los Steps o definidos en los Features según el escenario