# Cat�logo audiovisual � Unidad 4 POO

Proyecto Java 17 que ampl�a el cat�logo de la Unidad 2 con lectura y escritura CSV, una interfaz de consola separada del modelo, una capa de servicio y pruebas JUnit 5.

## Funcionalidad
- Lee y guarda contenidos en data/contenidos.csv.
- Persiste relaciones en archivos CSV separados: actores-pel�culas, temporadas-series e investigadores-documentales.
- Registra pel�culas, series, documentales, videos de YouTube y cortometrajes; permite buscar y listar.
- Usa CsvCatalogoRepository a trav�s de la interfaz CatalogoRepository.

## Arquitectura y SOLID
model contiene entidades y reglas; repository define persistencia CSV; service aplica operaciones del cat�logo; view maneja consola; controller coordina el flujo. La inyecci�n de CatalogoRepository aplica DIP; la abstracci�n ContenidoAudiovisual permite extender tipos; la separaci�n de capas aplica SRP. Las clases de dominio conservan asociaciones con listas inmutables al exponerlas.

## Ejecutar
Requisitos: JDK 17 y Maven.

Comandos: mvn test; mvn package; java -cp target/classes ups.poo.app.CatalogoApp

## Pruebas y diagrama
Las pruebas cubren CSV con comas y comillas, detecci�n de datos mal formados, persistencia de relaciones, b�squeda y duplicados. Diagrama actualizado: docs/diagrama_clases.mmd. El SVG existente corresponde a la Unidad 2.

## L�mite del formato
Las filas CSV se leen por l�nea; no se admiten saltos de l�nea dentro de un campo. Comas y comillas s� se escapan.
