import java.io.File;
import java.util.Scanner;

public class Main{

    static Scanner sc = new Scanner(System.in);// Scanner para toda la clase
    /**
     * Programa base para la gestión de ficheros y directorios con java.io.File.
     *
     * TODO:
     * - Implementar menú principal en consola.
     * - Usar únicamente la clase File para las operaciones.
     * - Reutilizar la comprobación de existencia/tipo de la práctica anterior.
     * - Manejar errores y mensajes.
     */
    public static void main(String[] args) {
        // TODO: Inicializar lectura de entrada y, si procede, ruta base desde args.
        // TODO: Bucle del menú hasta seleccionar Salir.
        // TODO: Enrutar cada opción a su método correspondiente.
        // TODO: Mensaje final al salir.

        int opcion;
        File rutaBase;

        do {
            System.out.print("Ingrese la ruta base: ");
            rutaBase = new File(sc.nextLine().trim());

            if (!rutaBase.exists() || !rutaBase.isDirectory()) {
                System.out.println("La ruta no es válida o no es un directorio. Intente de nuevo.");
            }
        } while (!rutaBase.exists() || !rutaBase.isDirectory());

        do{
            mostrarMenu();
            System.out.println("Seleccione una opción: ");
            opcion = sc.nextInt();
            sc.nextLine();
            switch (opcion){
                case 1:
                    crearDirectorio(rutaBase);
                    break;
                case 2:
                    eliminarDirectorio(rutaBase);
                    break;
                case 3:
                    crearFichero(rutaBase);
                    break;
                case 4:
                    eliminarFichero(rutaBase);
                    break;
                case 5:
                    System.out.println("Saliendo del programa...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        }while(opcion != 5);

    }

    /**
     * Crear directorio.
     *
     * TODO:
     * - Pedir ruta del directorio.
     * - Validar entrada.
     * - Elegir mkdir o mkdirs.
     * - Mostrar éxito o motivo de fallo.
     */
    public static void crearDirectorio(File rutaBase) {
        // TODO: Implementar según los puntos anteriores usando únicamente File.
        String opcion;
        String nombre;


        System.out.println("Indique el nombre del directorio a crear: ");
        nombre = sc.nextLine().trim();

        File directorio = new File(rutaBase, nombre);// crea el objeto File con la ruta base y el nombre del directorio a crear

        if(directorio.exists()){
            System.out.println("Este directorio ya existe.");
            return;
        }

        System.out.println("Desea crear mas de un directorio? (s/n)");

        opcion = sc.nextLine().trim().toLowerCase();

        boolean respuesta = false;

        if (opcion.equals("s")) {
            respuesta = directorio.mkdirs(); // crea todos los directorios intermedios
        } else if (opcion.equals("n")) {
            respuesta = directorio.mkdir();  // crea solo el último nivel
        } else {
            System.out.println("Opción no válida. Debe responder 'S' o 'N'.");
            return;
        }

        if (respuesta) {
            System.out.println("Directorio creado exitosamente: " + directorio.getAbsolutePath());
        } else {
            System.out.println("No se pudo crear el directorio. Verifique permisos o ruta.");
        }
    }

    /**
     * Eliminar directorio.
     *
     * TODO:
     * - Pedir ruta y verificar exists e isDirectory.
     * - Intentar delete (solo si está vacío).
     * - Informar si no se puede eliminar.
     */
    public static void eliminarDirectorio(File rutaBase) {
        // TODO: Implementar según los puntos anteriores usando únicamente File.

        System.out.print("Indique el nombre del directorio a eliminar: ");
        String nombre = sc.nextLine().trim();

        File directorio = new File(rutaBase, nombre);

        if(!directorio.exists() || !directorio.isDirectory()){
            System.out.println("El directorio no existe o la ruta no es un directorio.");

        } else {
            if(directorio.list().length > 0){
                System.out.println("El directorio no está vacío, no se puede eliminar.");

            } else {
                if(directorio.delete()){
                    System.out.println("Directorio eliminado exitosamente.");
                } else {
                    System.out.println("No se pudo eliminar el directorio. Verifique permisos.");
                }
            }
        }
    }

    /**
     * Crear fichero.
     *
     * TODO:
     * - Pedir ruta completa del fichero.
     * - Verificar si existe.
     * - Crear con createNewFile controlando posibles excepciones.
     * - Si el directorio padre no existe, decidir si crearlo.
     */
    public static void crearFichero(File rutaBase) {
        // TODO: Implementar según los puntos anteriores usando únicamente File.
        System.out.print("Indique el nombre del fichero a crear: ");
        String nombre = sc.nextLine().trim();

        if (nombre.isEmpty()) {
            System.out.println("El nombre no puede estar vacío.");
            return;
        }

        File fichero = new File(rutaBase, nombre);

        if(fichero.exists()){
            System.out.println("El fichero ya existe.");
            return;
        }
        File directorioPadre = fichero.getParentFile();
        if (!directorioPadre.exists()) {
            System.out.println("El directorio no existe. ¿Desea crearlo antes de eliminarlo? (S/N)");
            String opcion = sc.nextLine().trim().toUpperCase();
            if (opcion.equals("S")) {
                crearDirectorio(rutaBase);
            } else {
                System.out.println("Operación cancelada.");
                return; // Salir si no se desea crear el directorio padre
            }
        }
        try {
            if (fichero.createNewFile()) {
                System.out.println("Fichero creado: " + fichero.getName());
            } else {
                System.out.println("El fichero ya existe.");
            }
        } catch (Exception e) {
            System.out.println("Ha ocurrido un error.");
            e.printStackTrace();
        }
    }

    /**
     * Eliminar fichero.
     *
     * TODO:
     * - Pedir ruta y verificar exists() e isFile().
     * - Confirmar con el usuario antes de borrar.
     * - Eliminar con delete y mostrar resultado.
     */
    public static void eliminarFichero(File rutaBase) {
        // TODO: Implementar según los puntos anteriores usando únicamente File.
        System.out.print("Indique el nombre del fichero a eliminar: ");
        String nombre = sc.nextLine().trim();

        File fichero = new File(rutaBase, nombre);

        if(!fichero.exists() || !fichero.isFile()){
            System.out.println("El fichero no existe o la ruta no es un fichero.");

        } else {
            if(fichero.list().length > 0){
                System.out.println("El fichero no está vacío, no se puede eliminar.");

            } else {
                if(fichero.delete()){
                    System.out.println("Fichero eliminado exitosamente.");
                } else {
                    System.out.println("No se pudo eliminar el fichero. Verifique permisos.");
                }
            }
        }
    }

    public static void mostrarMenu(){
        System.out.println("Programa de gestión de ficheros y directorios.");
        System.out.println("Funcionalidades a implementar: ");
        System.out.println("1. Crear Directorio.");
        System.out.println("2. Eliminar Directorio.");
        System.out.println("3. Crear Fichero.");
        System.out.println("4. Eliminar Fichero.");
        System.out.println("5. Salir.");
    }
}