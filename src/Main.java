public class Main {
    public static void main(String[] args) {
        UsuarioCRUD crud = new UsuarioCRUD();

        // CREATE
        crud.crear(new Usuario(1, "Juan", "juan@mail.com"));
        crud.crear(new Usuario(2, "Ana", "ana@mail.com"));
        crud.crear(new Usuario(3, "Luis", "luis@mail.com"));

        // READ
        System.out.println("Lista:");
        crud.listar().forEach(System.out::println);

        // UPDATE
        crud.actualizar(1, "Juan Pérez", "juanp@mail.com");

        // READ uno
        System.out.println("Usuario actualizado:");
        System.out.println(crud.obtener(1));

        // DELETE
        crud.eliminar(3);

        System.out.println("Lista final:");

        crud.listar().forEach(System.out::println);
    }
}