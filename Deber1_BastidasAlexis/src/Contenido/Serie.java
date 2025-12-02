package Contenido;

public class Serie extends ContenidoAudiovisual {

    private int temporadas;
    private int episodios;

    public Serie(String titulo, String genero, int anio, int temporadas, int episodios) {
        super(titulo, genero, anio);
        this.temporadas = temporadas;
        this.episodios = episodios;
    }
    public int getTemporadas() {
        return temporadas;
    }

    public void setTemporadas(int temporadas) {
        this.temporadas = temporadas;
    }

    public int getEpisodios() {
        return episodios;
    }

    public void setEpisodios(int episodios) {
        this.episodios = episodios;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("\n--- SERIE ---");
        System.out.println("Título: " + getTitulo());
        System.out.println("Género: " + getGenero());
        System.out.println("Año: " + getAnio());
        System.out.println("Temporadas: " + temporadas);
        System.out.println("Episodios: " + episodios);
    }
}
