package Contenido;

public abstract class ContenidoAudiovisual {

    private String titulo;
    private String genero;
    private int anio;

    private static int contadorContenido = 0;

    public ContenidoAudiovisual(String titulo, String genero, int anio) {
        this.titulo = titulo;
        this.genero = genero;
        this.anio = anio;
        contadorContenido++;
    }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public int getAnio() { return anio; }
    public void setAnio(int anio) { this.anio = anio; }

    public static int getContadorContenido() {
        return contadorContenido;
    }

    public abstract void mostrarDetalles();
}
