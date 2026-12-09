import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/** Lista enlazada simple con referencias explícitas a cabeza y cola. */
public class ListaReproduccion {

    /** Resultado de una búsqueda: canción + posición (base 1). */
    public static class Resultado {
        public final int posicion;
        public final Cancion cancion;
        public Resultado(int posicion, Cancion cancion) {
            this.posicion = posicion;
            this.cancion = cancion;
        }
    }

    private Nodo cabeza;   // primer nodo
    private Nodo cola;     // último nodo
    private Nodo actual;   // canción en reproducción (simulación)
    private int tamanio;

    public boolean estaVacia() { return cabeza == null; }
    public int getTamanio() { return tamanio; }
    public Cancion getActual() { return actual == null ? null : actual.dato; }
    public Cancion getPrimera() { return cabeza == null ? null : cabeza.dato; }
    public Cancion getUltima() { return cola == null ? null : cola.dato; }

    // ---------------- INSERCIÓN (3.2) ----------------

    /** "Reproducir siguiente": inserta al inicio. Devuelve false si el id ya existe. */
    public boolean insertarAlInicio(Cancion c) {
        if (existeId(c.getId())) return false;
        Nodo nuevo = new Nodo(c);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
        if (cola == null) cola = nuevo;          // lista estaba vacía
        if (actual == null && tamanio == 0) actual = nuevo;
        tamanio++;
        return true;
    }

    /** "Agregar a la cola": inserta al final en O(1) gracias a la referencia cola. */
    public boolean insertarAlFinal(Cancion c) {
        if (existeId(c.getId())) return false;
        Nodo nuevo = new Nodo(c);
        if (cola == null) {                       // lista vacía
            cabeza = cola = nuevo;
            if (actual == null) actual = nuevo;
        } else {
            cola.siguiente = nuevo;
            cola = nuevo;
        }
        tamanio++;
        return true;
    }

    /** Inserta en la posición dada (base 1). Válido de 1 a tamaño+1. */
    public boolean insertarEnPosicion(int posicion, Cancion c) {
        if (posicion < 1 || posicion > tamanio + 1 || existeId(c.getId())) return false;
        if (posicion == 1) return insertarAlInicio(c);
        if (posicion == tamanio + 1) return insertarAlFinal(c);
        Nodo previo = cabeza;
        for (int i = 1; i < posicion - 1; i++) previo = previo.siguiente;
        Nodo nuevo = new Nodo(c);
        nuevo.siguiente = previo.siguiente;
        previo.siguiente = nuevo;
        tamanio++;
        return true;
    }

    /** Inserta después de la canción con id idReferencia. */
    public boolean insertarDespuesDe(int idReferencia, Cancion c) {
        if (existeId(c.getId())) return false;
        Nodo ref = buscarNodoPorId(idReferencia);
        if (ref == null) return false;
        if (ref == cola) return insertarAlFinal(c);
        Nodo nuevo = new Nodo(c);
        nuevo.siguiente = ref.siguiente;
        ref.siguiente = nuevo;
        tamanio++;
        return true;
    }

    // ---------------- BÚSQUEDA (3.3) ----------------

    public List<Resultado> buscarPorTitulo(String texto) {
        return buscar(c -> c.getTitulo().toLowerCase().contains(texto.toLowerCase()));
    }

    public List<Resultado> buscarPorArtista(String texto) {
        return buscar(c -> c.getArtista().toLowerCase().contains(texto.toLowerCase()));
    }

    private List<Resultado> buscar(Predicate<Cancion> criterio) {
        List<Resultado> res = new ArrayList<>();
        int pos = 1;
        for (Nodo n = cabeza; n != null; n = n.siguiente, pos++) {
            if (criterio.test(n.dato)) res.add(new Resultado(pos, n.dato));
        }
        return res;
    }

    public boolean existeId(int id) { return buscarNodoPorId(id) != null; }

    private Nodo buscarNodoPorId(int id) {
        for (Nodo n = cabeza; n != null; n = n.siguiente) {
            if (n.dato.getId() == id) return n;
        }
        return null;
    }

    // ---------------- ELIMINACIÓN (3.4) ----------------

    public Cancion eliminarPorId(int id) {
        return eliminar(c -> c.getId() == id);
    }

    /** Elimina la primera canción cuyo título coincida exactamente (sin distinguir mayúsculas). */
    public Cancion eliminarPorTitulo(String titulo) {
        return eliminar(c -> c.getTitulo().equalsIgnoreCase(titulo));
    }

    /** Devuelve la canción eliminada o null si la lista está vacía / no hubo coincidencia. */
    private Cancion eliminar(Predicate<Cancion> criterio) {
        if (cabeza == null) return null;                       // caso: lista vacía
        Nodo anterior = null, n = cabeza;
        while (n != null && !criterio.test(n.dato)) {
            anterior = n;
            n = n.siguiente;
        }
        if (n == null) return null;                            // no encontrada

        if (anterior == null) cabeza = n.siguiente;            // era la cabeza (o único)
        else anterior.siguiente = n.siguiente;                 // caso intermedio o cola
        if (n == cola) cola = anterior;                        // actualizar cola (null si era único)
        if (n == actual) actual = n.siguiente;                 // la reproducción pasa a la siguiente
        tamanio--;
        return n.dato;
    }

    // ---------------- SIMULACIÓN ----------------

    /** Avanza a la siguiente canción. Devuelve null si ya no hay más (fin de lista). */
    public Cancion avanzar() {
        if (actual == null) return null;
        actual = actual.siguiente;
        return actual == null ? null : actual.dato;
    }

    /** Reinicia la reproducción desde la cabeza. */
    public void reiniciar() { actual = cabeza; }

    public int duracionTotalSegundos() {
        int total = 0;
        for (Nodo n = cabeza; n != null; n = n.siguiente) total += n.dato.getDuracionSegundos();
        return total;
    }

    public List<Cancion> aLista() {
        List<Cancion> l = new ArrayList<>();
        for (Nodo n = cabeza; n != null; n = n.siguiente) l.add(n.dato);
        return l;
    }

    public void mostrar() {
        if (cabeza == null) { System.out.println("(La lista está vacía)"); return; }
        int pos = 1;
        for (Nodo n = cabeza; n != null; n = n.siguiente, pos++) {
            String marca = (n == actual) ? "▶ " : "  ";
            String extra = (n == cabeza ? " [CABEZA]" : "") + (n == cola ? " [COLA]" : "");
            System.out.println(marca + pos + ". " + n.dato + extra);
        }
        System.out.println("Total: " + tamanio + " canciones | Duración: "
                + Cancion.formatear(duracionTotalSegundos()));
    }
}
