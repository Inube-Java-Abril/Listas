import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Clase principal el proyecto que muestra el uso de Listas en Java
 * @version 1.0
 * @author Uriel
 */

public class Main {
  /**
   * Método principal de la aplicación
   * @param args - Argumentos de línea de comandos (no se usa en esta aplicación)
   */
  public static void main(String[] args) {

    // === Ejemplo de Listas ===

    // Usar la interfaz List y no la implementación concreta
    List<String> nombres = new ArrayList<>();

    // Agregar elementos
    nombres.add("Carlos");
    nombres.add("Ana");
    nombres.add("Pedro");
    nombres.add("Lucía");

    System.out.println("Lista original: " + nombres);

    // Acceder a un elemento
    String primero = nombres.get(0);
    System.out.println("Primer elemento: " + primero);

    // Iterar con for tradicional
    System.out.println("\nIteración con for tradicional:");
    for (int i = 0; i < nombres.size(); i++) {
      System.out.println("Índice " + i + ": " + nombres.get(i));
    }

    // Iterar con while
    System.out.println("\nIteración con while:");
    int index = 0;
    while (index < nombres.size()) {
      System.out.println("Índice " + index + ": " + nombres.get(index));
      index++;
    }

    // Iterar con forEach y lambda
    System.out.println("\nIteración con forEach (lambda):");
    nombres.forEach(nombre -> System.out.println(" - " + nombre));

    // Buscar elementos (contains)
    System.out.println("\n¿La lista contiene a 'Ana'? " + nombres.contains("Ana"));

    // Ordenar con Comparator
    Collections.sort(nombres); // orden alfabético natural
    System.out.println("\nLista ordenada alfabéticamente: " + nombres);

    // Orden inverso con Comparator
    nombres.sort(Comparator.reverseOrder());
    System.out.println("Lista ordenada inversamente: " + nombres);

    //  Eliminar un elemento
    nombres.remove("Pedro");
    System.out.println("\nLista después de eliminar 'Pedro': " + nombres);

    // Filtrar con Streams
    System.out.println("\nNombres que empiezan con 'C':");
    nombres.stream()
        .filter(nombre -> nombre.startsWith("C"))
        .forEach(System.out::println);

    // Convertir a inmutable (buena práctica si no debe modificarse)
    List<String> nombresInmutables = List.copyOf(nombres);
    System.out.println("\nLista inmutable: " + nombresInmutables);

  }

}