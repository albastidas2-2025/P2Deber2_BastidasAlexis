package Plataforma;

import Contenido.ContenidoAudiovisual;
import java.util.ArrayList;

public class Usuario {

    private String username;
    private String password;
    private ArrayList<ContenidoAudiovisual> favoritos = new ArrayList<>();

    public Usuario(String username, String password) {
        this.username = username;
        this.password = password;
    }

    public ArrayList<ContenidoAudiovisual> getFavoritos() {
        return favoritos;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
    public void agregarFavorito(ContenidoAudiovisual contenido) {
        favoritos.add(contenido);
    }

    public void mostrarFavoritos() {
        System.out.println("\n--- TUS FAVORITOS ---");
        if (favoritos.isEmpty()) {
            System.out.println("No tienes contenidos en favoritos.");
        } else {
            for (ContenidoAudiovisual c : favoritos) {
                c.mostrarDetalles();
            }
        }
    }
}
