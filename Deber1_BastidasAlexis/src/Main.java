import Contenido.ContenidoAudiovisual;
import Contenido.Pelicula;
import Contenido.Serie;
import Contenido.Documental;

import Plataforma.PlataformaStreaming;
import Plataforma.Usuario;

import Util.ScannerUtils;
import java.util.Scanner;

public class Main {

    private static PlataformaStreaming plataforma = new PlataformaStreaming("Gemini Pelis");

    public static void main(String[] args) {
        precargarDatos();
        mostrarMenuPrincipal();
        ScannerUtils.cerrarScanner();
    }

    public static void mostrarMenuPrincipal() {
        Scanner scanner = ScannerUtils.getScanner();
        int opcion = 0;

        while (opcion != 9) {
            System.out.println("\n<<<<< Bienvenido a " + plataforma.getNombre() + " >>>>>");
            System.out.println("1. Ver catálogo de contenidos");
            System.out.println("2. Buscar un contenido por título");
            System.out.println("3. Iniciar sesión");
            System.out.println("4. Mostrar total de contenidos creados");
            System.out.println("9. Salir");
            System.out.print("Seleccione una opción: ");

            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    plataforma.mostrarCatalogo();
                    break;

                case 2:
                    System.out.print("Ingrese el título a buscar: ");
                    String titulo = scanner.nextLine();
                    ContenidoAudiovisual encontrado = plataforma.buscarContenidoPorTitulo(titulo);
                    if (encontrado != null) encontrado.mostrarDetalles();
                    else System.out.println("No se encontró ese contenido.");
                    break;

                case 3:
                    System.out.print("Ingrese su usuario: ");
                    Usuario u = plataforma.buscarUsuarioPorUsername(scanner.nextLine());
                    if (u != null) u.mostrarFavoritos();
                    else System.out.println("Usuario no encontrado.");
                    break;

                case 4:
                    System.out.println("Total de contenidos instanciados: "
                            + ContenidoAudiovisual.getContadorContenido());
                    break;

                case 9:
                    System.out.println("Gracias por usar la plataforma.");
                    break;

                default:
                    System.out.println("Opción no válida.");
            }
        }
    }

    public static void precargarDatos() {

        ContenidoAudiovisual p1 = new Pelicula("Inception", "Ciencia Ficción", 2010, "Christopher Nolan", 148);
        ContenidoAudiovisual p2 = new Pelicula("The Matrix", "Ciencia Ficción", 1999, "Wachowski", 136);
        ContenidoAudiovisual s1 = new Serie("Breaking Bad", "Drama", 2008, 5, 62);

        ContenidoAudiovisual d1 = new Documental(
                "Nuestro Planeta", "Naturaleza", 2019,
                "Conservación del ecosistema", 50
        );

        plataforma.agregarContenido(p1);
        plataforma.agregarContenido(p2);
        plataforma.agregarContenido(s1);
        plataforma.agregarContenido(d1);

        Usuario u1 = new Usuario("estudiante", "1234");
        Usuario u2 = new Usuario("profe", "poo");

        plataforma.registrarUsuario(u1);
        plataforma.registrarUsuario(u2);

        u2.agregarFavorito(p1);
    }
}
