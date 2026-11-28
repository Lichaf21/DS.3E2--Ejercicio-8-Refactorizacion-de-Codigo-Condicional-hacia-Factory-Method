# DS.3E2--Ejercicio-8-Refactorizacion-de-Codigo-Condicional-hacia-Factory-Method

Explicación y Razonamiento de la Solución
En este ejercicio se requiere refactorizar un sistema heredado que utilizaba estructuras condicionales anidadas (if/else o switch) para instanciar importadores de datos (CSV, XML y JSON). Para eliminar este acoplamiento y cumplir con el principio de responsabilidad unica, aplique el patron Factory Method.

El razonamiento de la solucion fue el siguiente:

* La interfaz (ImportadorDatos): Define el contrato comun mediante el metodo leerDatos. De esta forma, el sistema procesa cualquier formato de archivo a traves de una unica abstraccion sin conocer la clase concreta.
* Los productos concretos (ImportadorCSV, ImportadorXML e ImportadorJSON): Implementan la interfaz encapsulando la logica especifica de lectura y parseo de cada estructura de archivo.
* El Creador Abstracto (CreadorImportador): Declara el metodo de fabrica abstracto crearImportador y el metodo procesarImportacion. Este ultimo ejecuta la lectura del archivo delegando la creacion del objeto al metodo de fabrica, eliminando por completo los condicionales en el codigo principal.
* Las factorias concretas (CreadorImportadorCSV, CreadorImportadorXML y CreadorImportadorJSON): Heredan del creador base y se encargan exclusivamente de instanciar el importador adecuado para su tipo de archivo.

Con esta refactorizacion, la logica de seleccion queda separada de la logica de lectura de datos, permitiendo agregar nuevos formatos de importacion (como YAML o SQL) creando una nueva factoria sin modificar el codigo cliente ni las clases existentes.

<img width="972" height="577" alt="image" src="https://github.com/user-attachments/assets/4fd7e1fc-4bf4-460d-9140-00025935440f" />
