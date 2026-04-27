import java.util.*;

public class UsuarioCRUD {
    private Map<Integer, Usuario> usuarios = new HashMap<>();

    // CREATE
    public void crear(Usuario usuario) {
        usuarios.put(usuario.getId(), usuario);
    }

    // READ
    public Usuario obtener(int id) {
        return usuarios.get(id);
    }

    public List<Usuario> listar() {
        return new ArrayList<>(usuarios.values());
    }

    // UPDATE
    public void actualizar(int id, String nombre, String email) {
        Usuario u = usuarios.get(id);
        if (u != null) {
            u.setNombre(nombre);
            u.setEmail(email);
        }
    }

    // DELETE
    public void eliminar(int id) {
        usuarios.remove(id);
    }
}