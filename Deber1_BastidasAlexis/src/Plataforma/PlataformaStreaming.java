package Plataforma;

import Contenido.ContenidoAudiovisual;
import java.util.ArrayList;

public class PlataformaStreaming {

    private String nombre;
    private ArrayList<ContenidoAudiovisual> catalogo = new ArrayList<>();
    private ArrayList<Usuario> usuarios = new ArrayList<>();

    public PlataformaStreaming(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() { return nombre; }

    public void agregarContenido(ContenidoAudiovisual contenido) {
        catalogo.add(contenido);
    }

    public void mostrarCatalogo() {
        System.out.println("\n--- CATÁLOGO COMPLETO ---");
        for (ContenidoAudiovisual c : catalogo) {
            c.mostrarDetalles();
        }
    }

    public ContenidoAudiovisual buscarContenidoPorTitulo(String titulo) {
        for (ContenidoAudiovisual c : catalogo) {
            if (c.getTitulo().equalsIgnoreCase(titulo)) {
                return c;
            }
        }
        return null;
    }

    public void registrarUsuario(Usuario user) {
        usuarios.add(user);
    }

    public Usuario buscarUsuarioPorUsername(String username) {
        for (Usuario u : usuarios) {
            if (u.getUsername().equalsIgnoreCase(username)) {
                return u;
            }
        }
        return null;
    }
}
