import java.util.List;

/**
 * Casos de prueba documentados (playlist de salsa clasica).
 * Cada caso imprime: accion realizada, resultado esperado, resultado obtenido y veredicto.
 * Ejecutar: Run 'PruebasListaReproduccion.main()'
 */
public class PruebasListaReproduccion {

    static int total = 0, pasadas = 0, falladas = 0;

    static void caso(String accion, String esperado, String obtenido) {
        total++;
        boolean ok = esperado.equals(obtenido);
        if (ok) pasadas++; else falladas++;
        System.out.println("Caso " + total + ": " + accion);
        System.out.println("   Esperado: " + esperado);
        System.out.println("   Obtenido: " + obtenido);
        System.out.println("   Resultado: " + (ok ? "OK" : "FALLA"));
        System.out.println();
    }

    // ---- utilidades para convertir el estado de la lista en texto ----
    static String t(Cancion c) { return c == null ? "null" : c.getTitulo(); }

    static String orden(ListaReproduccion l) {
        List<Cancion> cs = l.aLista();
        if (cs.isEmpty()) return "(vacia)";
        StringBuilder sb = new StringBuilder();
        for (Cancion c : cs) sb.append(sb.length() > 0 ? " > " : "").append(c.getTitulo());
        return sb.toString();
    }

    static String posiciones(List<ListaReproduccion.Resultado> r) {
        if (r.isEmpty()) return "sin resultados";
        StringBuilder sb = new StringBuilder();
        for (ListaReproduccion.Resultado x : r) sb.append(sb.length() > 0 ? "," : "").append(x.posicion);
        return sb.toString();
    }

    static String resumen(ListaReproduccion l) {
        return l.getTamanio() + " canciones, " + Cancion.formatear(l.duracionTotalSegundos());
    }

    // ---- catalogo de salsa clasica ----
    static Cancion pedroNavaja()  { return new Cancion(1, "Pedro Navaja", "Ruben Blades", 420); }
    static Cancion carnaval()     { return new Cancion(2, "La Vida Es un Carnaval", "Celia Cruz", 240); }
    static Cancion elCantante()   { return new Cancion(3, "El Cantante", "Hector Lavoe", 540); }
    static Cancion quimbara()     { return new Cancion(4, "Quimbara", "Celia Cruz", 200); }
    static Cancion periodico()    { return new Cancion(5, "Periodico de Ayer", "Hector Lavoe", 300); }
    static Cancion aguanile()     { return new Cancion(6, "Aguanile", "Hector Lavoe", 360); }
    static Cancion oyeComoVa()    { return new Cancion(7, "Oye Como Va", "Tito Puente", 250); }

    public static void main(String[] args) {
        System.out.println("===== CASOS DE PRUEBA: GESTOR DE PLAYLIST (SALSA CLASICA) =====\n");
        ListaReproduccion l = new ListaReproduccion();

        // ---------- LISTA VACIA ----------
        caso("Lista vacia: eliminarPorId(1)", "null", t(l.eliminarPorId(1)));
        caso("Lista vacia: avanzar()", "null", t(l.avanzar()));
        caso("Lista vacia: duracion total", "0 canciones, 0:00", resumen(l));

        // ---------- INSERCION ----------
        l.insertarAlFinal(pedroNavaja());
        caso("Agregar al final 'Pedro Navaja' en lista vacia (cabeza = cola)",
                "cabeza=Pedro Navaja, cola=Pedro Navaja",
                "cabeza=" + t(l.getPrimera()) + ", cola=" + t(l.getUltima()));

        l.insertarAlFinal(carnaval());
        caso("Agregar al final 'La Vida Es un Carnaval'",
                "Pedro Navaja > La Vida Es un Carnaval", orden(l));

        l.insertarAlInicio(elCantante());
        caso("Reproducir siguiente (inicio): 'El Cantante'",
                "El Cantante > Pedro Navaja > La Vida Es un Carnaval", orden(l));

        caso("Duracion total (540 + 420 + 240 s)", "3 canciones, 20:00", resumen(l));

        l.insertarEnPosicion(2, quimbara());
        caso("Insertar 'Quimbara' en la posicion 2 (entre dos nodos)",
                "El Cantante > Quimbara > Pedro Navaja > La Vida Es un Carnaval", orden(l));

        l.insertarDespuesDe(2, periodico());
        caso("Insertar 'Periodico de Ayer' despues de la cola (id 2): la cola se actualiza",
                "cola=Periodico de Ayer", "cola=" + t(l.getUltima()));

        l.insertarDespuesDe(3, aguanile());
        caso("Insertar 'Aguanile' despues de la cabeza (id 3)",
                "El Cantante > Aguanile > Quimbara > Pedro Navaja > La Vida Es un Carnaval > Periodico de Ayer",
                orden(l));

        caso("Id repetido: agregar de nuevo id 1", "false", String.valueOf(l.insertarAlFinal(pedroNavaja())));
        caso("Posicion invalida: 0 y 99",
                "false,false",
                l.insertarEnPosicion(0, oyeComoVa()) + "," + l.insertarEnPosicion(99, oyeComoVa()));
        caso("Referencia inexistente: insertar despues del id 99",
                "false", String.valueOf(l.insertarDespuesDe(99, oyeComoVa())));

        // ---------- BUSQUEDA ----------
        caso("Buscar por artista 'Lavoe' (posiciones)", "1,2,6", posiciones(l.buscarPorArtista("Lavoe")));
        caso("Buscar por titulo 'carnaval' (minusculas)", "5", posiciones(l.buscarPorTitulo("carnaval")));
        caso("Buscar por titulo inexistente 'zzz'", "sin resultados", posiciones(l.buscarPorTitulo("zzz")));

        // ---------- DURACION Y SIMULACION ----------
        caso("Duracion total de 6 canciones (540+360+200+420+240+300)", "6 canciones, 34:20", resumen(l));
        l.reiniciar();   // la reproduccion arranca en la cabeza
        caso("Reiniciar reproduccion: la cancion actual es la cabeza", "El Cantante", t(l.getActual()));
        caso("Avanzar a la siguiente", "Aguanile", t(l.avanzar()));
        l.avanzar(); l.avanzar(); l.avanzar(); l.avanzar();
        caso("Avanzar 4 veces mas: llega a la ultima", "Periodico de Ayer", t(l.getActual()));
        caso("Avanzar despues de la ultima (fin de lista)", "null", t(l.avanzar()));
        l.reiniciar();
        caso("Reiniciar reproduccion", "El Cantante", t(l.getActual()));

        // ---------- ELIMINACION ----------
        l.eliminarPorId(3);
        caso("Eliminar la cabeza (id 3 'El Cantante')",
                "Aguanile > Quimbara > Pedro Navaja > La Vida Es un Carnaval > Periodico de Ayer", orden(l));
        caso("La reproduccion actual pasa a la siguiente tras borrar la cabeza",
                "Aguanile", t(l.getActual()));

        l.eliminarPorId(5);
        caso("Eliminar la cola (id 5 'Periodico de Ayer'): la cola se actualiza",
                "cola=La Vida Es un Carnaval", "cola=" + t(l.getUltima()));

        l.eliminarPorTitulo("pedro navaja");
        caso("Eliminar intermedio por titulo 'pedro navaja'",
                "Aguanile > Quimbara > La Vida Es un Carnaval", orden(l));

        caso("Eliminar id inexistente (99)", "null", t(l.eliminarPorId(99)));
        caso("El tamano y la duracion no cambian tras eliminar un id inexistente (360+200+240 s)",
                "3 canciones, 13:20", resumen(l));

        l.eliminarPorId(6);
        l.eliminarPorId(4);
        caso("Queda un solo elemento (cabeza = cola)",
                "cabeza=La Vida Es un Carnaval, cola=La Vida Es un Carnaval",
                "cabeza=" + t(l.getPrimera()) + ", cola=" + t(l.getUltima()));

        l.eliminarPorId(2);
        caso("Eliminar el unico elemento: lista vacia, cabeza y cola en null",
                "vacia=true, cabeza=null, cola=null",
                "vacia=" + l.estaVacia() + ", cabeza=" + t(l.getPrimera()) + ", cola=" + t(l.getUltima()));

        l.insertarAlFinal(oyeComoVa());
        caso("Reutilizar la lista despues de vaciarla: agregar 'Oye Como Va'",
                "Oye Como Va", orden(l));

        // ---------- RESUMEN ----------
        System.out.println("===== RESUMEN =====");
        System.out.println("Total de casos: " + total + " | Pasadas: " + pasadas + " | Falladas: " + falladas);
        if (falladas > 0) System.exit(1);
    }
}
