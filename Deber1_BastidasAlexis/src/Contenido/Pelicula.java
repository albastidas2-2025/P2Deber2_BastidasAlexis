package Contenido;

public class Pelicula extends ContenidoAudiovisual {

    private String director;
    private int duracion;

    public Pelicula(String titulo, String genero, int anio, String director, int duracion) {
        super(titulo, genero, anio);
        this.director = director;
        this.duracion = duracion;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("\n--- PELÍCULA ---");
        System.out.println("Título: " + getTitulo());
        System.out.println("Género: " + getGenero());
        System.out.println("Año: " + getAnio());
        System.out.println("Director: " + director);
        System.out.println("Duración: " + duracion + " min");
    }
}