import java.util.List;
import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static ListaReproduccion lista = new ListaReproduccion();

    public static void main(String[] args) {
        int op;
        do {
            System.out.println("\n===== GESTOR DE PLAYLIST =====");
            System.out.println("1. Reproducir siguiente (insertar al inicio)");
            System.out.println("2. Agregar a la cola (insertar al final)");
            System.out.println("3. Insertar en una posición");
            System.out.println("4. Insertar después de una canción (por id)");
            System.out.println("5. Buscar por título");
            System.out.println("6. Buscar por artista");
            System.out.println("7. Eliminar por id");
            System.out.println("8. Eliminar por título");
            System.out.println("9. Avanzar a la siguiente canción");
            System.out.println("10. Mostrar lista y duración total");
            System.out.println("11. Reiniciar reproducción");
            System.out.println("0. Salir");
            op = leerInt("Opción: ");
            switch (op) {
                case 1: ok(lista.insertarAlInicio(leerCancion())); break;
                case 2: ok(lista.insertarAlFinal(leerCancion())); break;
                case 3: {
                    int pos = leerInt("Posición (1.." + (lista.getTamanio() + 1) + "): ");
                    ok(lista.insertarEnPosicion(pos, leerCancion()));
                    break;
                }
                case 4: {
                    int ref = leerInt("Id de la canción de referencia: ");
                    ok(lista.insertarDespuesDe(ref, leerCancion()));
                    break;
                }
                case 5: mostrarResultados(lista.buscarPorTitulo(leerTexto("Título: "))); break;
                case 6: mostrarResultados(lista.buscarPorArtista(leerTexto("Artista: "))); break;
                case 7: eliminado(lista.eliminarPorId(leerInt("Id: "))); break;
                case 8: eliminado(lista.eliminarPorTitulo(leerTexto("Título exacto: "))); break;
                case 9: {
                    if (lista.estaVacia()) { System.out.println("La lista está vacía."); break; }
                    Cancion c = lista.avanzar();
                    System.out.println(c == null ? "Fin de la lista." : "Ahora suena: " + c);
                    break;
                }
                case 10: lista.mostrar(); break;
                case 11: lista.reiniciar(); System.out.println("Reproducción reiniciada."); break;
                case 0: System.out.println("¡Hasta luego!"); break;
                default: System.out.println("Opción inválida.");
            }
        } while (op != 0);
    }

    static Cancion leerCancion() {
        int id = leerInt("Id: ");
        String titulo = leerTexto("Título: ");
        String artista = leerTexto("Artista: ");
        int dur = leerInt("Duración (segundos): ");
        return new Cancion(id, titulo, artista, dur);
    }

    static void mostrarResultados(List<ListaReproduccion.Resultado> res) {
        if (res.isEmpty()) { System.out.println("Sin resultados."); return; }
        for (ListaReproduccion.Resultado r : res)
            System.out.println("Posición " + r.posicion + ": " + r.cancion);
    }

    static void ok(boolean exito) {
        System.out.println(exito ? "Operación realizada." : "No se pudo (id repetido, posición o referencia inválida).");
    }

    static void eliminado(Cancion c) {
        System.out.println(c != null ? "Eliminada: " + c : "No se eliminó nada (lista vacía o sin coincidencia).");
    }

    static String leerTexto(String msg) {
        System.out.print(msg);
        return sc.nextLine().trim();
    }

    static int leerInt(String msg) {
        while (true) {
            try { return Integer.parseInt(leerTexto(msg)); }
            catch (NumberFormatException e) { System.out.println("Ingresa un número entero."); }
        }
    }
}
