import java.io.*;
import java.util.*;

public class BusquedaBinaria {

    private static final String RUTA_DIRECTORIO = "C:/Archivos/";

    public static void main(String[] args) {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));

        try {
            File directorio = new File(RUTA_DIRECTORIO);

            if (!directorio.exists() || !directorio.isDirectory()) {
                System.out.println("El directorio " + RUTA_DIRECTORIO + " no existe.");
                return;
            }

            File[] archivos = directorio.listFiles();
            if (archivos == null || archivos.length == 0) {
                System.out.println("No hay archivos en " + RUTA_DIRECTORIO);
                return;
            }

            System.out.println("ARCHIVOS DISPONIBLES:");
            List<File> archivosValidos = new ArrayList<>();

            for (File f : archivos) {
                if (f.isFile()) {
                    archivosValidos.add(f);
                    System.out.println(archivosValidos.size() + ". " + f.getName());
                }
            }

            if (archivosValidos.isEmpty()) {
                System.out.println("No hay archivos válidos para procesar.");
                return;
            }

            // Selección de archivo
            System.out.print("\nSeleccione el número del archivo ordenado: ");
            int seleccion = Integer.parseInt(reader.readLine());

            if (seleccion < 1 || seleccion > archivosValidos.size()) {
                System.out.println("Selección inválida.");
                return;
            }

            File archivoSeleccionado = archivosValidos.get(seleccion - 1);
            System.out.println("Archivo seleccionado: " + archivoSeleccionado.getName());

            int[] array = cargarArchivoOrdenado(archivoSeleccionado.getAbsolutePath());
            if (array == null || array.length == 0) {
                System.out.println("No se pudieron cargar números válidos.");
                return;
            }

            System.out.println("Números cargados: " + array.length);
            System.out.println("Rango: [" + array[0] + " - " + array[array.length - 1] + "]");

            // Número a buscar
            System.out.print("\nIngrese el número a buscar: ");
            int objetivo = Integer.parseInt(reader.readLine());

            ejecutarBusquedaBinaria(array, objetivo);

        } catch (NumberFormatException e) {
            System.err.println("Error: Debe ingresar un número válido.");
        } catch (IOException e) {
            System.err.println("Error de entrada/salida: " + e.getMessage());
        } catch (Exception e) {
            System.err.println("Error inesperado: " + e.getMessage());
        } finally {
            try {
                if (reader != null) reader.close();
            } catch (IOException e) {
                System.err.println("Error al cerrar el lector: " + e.getMessage());
            }
        }
    }

    // Cargar archivo y verificar que esté ordenado
    private static int[] cargarArchivoOrdenado(String rutaArchivo) throws IOException {
        List<Integer> numeros = new ArrayList<>();
        BufferedReader fileReader = new BufferedReader(new FileReader(rutaArchivo));

        String linea;
        Integer anterior = null;
        boolean ordenado = true;
        int lineaActual = 0;

        while ((linea = fileReader.readLine()) != null) {
            lineaActual++;
            linea = linea.trim();

            if (!linea.isEmpty()) {
                try {
                    int numero = Integer.parseInt(linea);

                    if (anterior != null && numero < anterior) {
                        ordenado = false;
                    }

                    anterior = numero;
                    numeros.add(numero);

                } catch (NumberFormatException e) {
                    System.out.println("Número inválido ignorado en línea " + lineaActual + ": " + linea);
                }
            }
        }
        fileReader.close();

        if (!ordenado) {
            System.out.println("Error: El archivo no está ordenado. La búsqueda binaria requiere datos ordenados.");
            return null;
        }

        return numeros.stream().mapToInt(Integer::intValue).toArray();
    }

    // Búsqueda binaria con visualización del proceso
    private static void ejecutarBusquedaBinaria(int[] array, int objetivo) {
        System.out.println("\n=== BUSQUEDA BINARIA ===");
        System.out.println("Buscando: " + objetivo);
        System.out.println("Total de elementos: " + array.length);

        int izquierda = 0;
        int derecha = array.length - 1;
        int iteraciones = 0;

        boolean encontrado = false;
        int posicion = -1;

        System.out.println("\nProceso de búsqueda:\n");

        while (izquierda <= derecha) {
            iteraciones++;

            int medio = izquierda + (derecha - izquierda) / 2;
            int valorMedio = array[medio];

            System.out.println("Iteración " + iteraciones + ":");
            System.out.println("  Rango actual: [" + izquierda + " - " + derecha + "]");
            System.out.println("  Medio: " + medio + " | Valor: " + valorMedio);

            if (valorMedio == objetivo) {
                encontrado = true;
                posicion = medio;
                System.out.println("  Encontrado en la posición " + medio);
                break;
            }

            if (valorMedio < objetivo) {
                System.out.println("  Buscar en la mitad derecha\n");
                izquierda = medio + 1;
            } else {
                System.out.println("  Buscar en la mitad izquierda\n");
                derecha = medio - 1;
            }
        }

        System.out.println("\n=== RESULTADO FINAL ===");
        if (encontrado) {
            System.out.println("El número " + objetivo + " fue encontrado.");
            System.out.println("Posición: " + posicion);
        } else {
            System.out.println("El número " + objetivo + " no fue encontrado.");
        }

        int maxTeorico = (int) (Math.log(array.length) / Math.log(2));
        System.out.println("Iteraciones realizadas: " + iteraciones);
        System.out.println("Máximo teórico: " + maxTeorico + " iteraciones");
    }
}
