package Contenido;

public class Documental extends ContenidoAudiovisual {

    private String tema;
    private int duracionMin;

    public Documental(String titulo, String genero, int anio, String tema, int duracionMin) {
        super(titulo, genero, anio);
        this.tema = tema;
        this.duracionMin = duracionMin;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("\n--- DOCUMENTAL ---");
        System.out.println("Título: " + getTitulo());
        System.out.println("Género: " + getGenero());
        System.out.println("Año: " + getAnio());
        System.out.println("Tema: " + tema);
        System.out.println("Duración: " + duracionMin + " min");
    }
}
