public class Cancion {
    private final int id;
    private final String titulo;
    private final String artista;
    private final int duracionSegundos;

    public Cancion(int id, String titulo, String artista, int duracionSegundos) {
        this.id = id;
        this.titulo = titulo;
        this.artista = artista;
        this.duracionSegundos = duracionSegundos;
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getArtista() { return artista; }
    public int getDuracionSegundos() { return duracionSegundos; }

    /** Convierte segundos a formato h:mm:ss o m:ss. */
    public static String formatear(int segundos) {
        int h = segundos / 3600, m = (segundos % 3600) / 60, s = segundos % 60;
        return h > 0 ? String.format("%d:%02d:%02d", h, m, s) : String.format("%d:%02d", m, s);
    }

    @Override
    public String toString() {
        return String.format("[id=%d] \"%s\" - %s (%s)", id, titulo, artista, formatear(duracionSegundos));
    }
}
