// 1. Interfaz del Producto
interface ImportadorDatos {
    void leerDatos(String rutaArchivo);
}

// 2. Productos Concretos
class ImportadorCSV implements ImportadorDatos {
    @Override
    public void leerDatos(String rutaArchivo) {
        System.out.println("[IMPORTADOR CSV] Leyendo filas y columnas separadas por comas desde: " + rutaArchivo);
    }
}

class ImportadorXML implements ImportadorDatos {
    @Override
    public void leerDatos(String rutaArchivo) {
        System.out.println("[IMPORTADOR XML] Procesando estructura de etiquetas y nodos desde: " + rutaArchivo);
    }
}

class ImportadorJSON implements ImportadorDatos {
    @Override
    public void leerDatos(String rutaArchivo) {
        System.out.println("[IMPORTADOR JSON] Parseando llaves y valores en formato JSON desde: " + rutaArchivo);
    }
}

// 3. Creador Abstracto (Factory Method)
abstract class CreadorImportador {
    // Metodo Fabrica Abstracto
    public abstract ImportadorDatos crearImportador();

    // Logica de negocio consumidora que procesa la importacion sin condicionales
    public void procesarImportacion(String rutaArchivo) {
        System.out.println("[GESTOR] Iniciando proceso de importacion de datos...");
        ImportadorDatos importador = crearImportador();
        importador.leerDatos(rutaArchivo);
        System.out.println("[GESTOR] Importacion completada con exito.\n");
    }
}

// 4. Creadores Concretos
class CreadorImportadorCSV extends CreadorImportador {
    @Override
    public ImportadorDatos crearImportador() {
        return new ImportadorCSV();
    }
}

class CreadorImportadorXML extends CreadorImportador {
    @Override
    public ImportadorDatos crearImportador() {
        return new ImportadorXML();
    }
}

class CreadorImportadorJSON extends CreadorImportador {
    @Override
    public ImportadorDatos crearImportador() {
        return new ImportadorJSON();
    }
}

// 5. Clase Principal Ejecutable
public class Main {
    public static void main(String[] args) {
        System.out.println("==================================================");
        System.out.println(" REFACTORIZACION DE IMPORTADORES DE DATOS ");
        System.out.println("==================================================\n");

        // El cliente trabaja con la abstraccion del creador sin condicionales if/else
        CreadorImportador creadorCSV = new CreadorImportadorCSV();
        CreadorImportador creadorXML = new CreadorImportadorXML();
        CreadorImportador creadorJSON = new CreadorImportadorJSON();

        System.out.println("--- Caso 1: Importacion desde archivo CSV ---");
        creadorCSV.procesarImportacion("datos_clientes.csv");

        System.out.println("--- Caso 2: Importacion desde archivo XML ---");
        creadorXML.procesarImportacion("configuracion_sistema.xml");

        System.out.println("--- Caso 3: Importacion desde archivo JSON ---");
        creadorJSON.procesarImportacion("catalogo_productos.json");
    }
}
