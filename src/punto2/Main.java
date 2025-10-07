package punto2;

/**
 *
 * @author marti
 */
public class Main {
    public static void main(String[] args) {
        Biblioteca biblioteca = new Biblioteca("Biblioteca Central");

        // Crear autores
        Autor a1 = new Autor("AU01", "Gabriel García Márquez", "Colombiana");
        Autor a2 = new Autor("AU02", "J.K. Rowling", "Británica");
        Autor a3 = new Autor("AU03", "Jorge Luis Borges", "Argentina");

        // Agregar libros
        biblioteca.agregarLibro("ISBN001", "Cien años de soledad", 1967, a1);
        biblioteca.agregarLibro("ISBN002", "Harry Potter y la piedra filosofal", 1997, a2);
        biblioteca.agregarLibro("ISBN003", "Ficciones", 1944, a3);
        biblioteca.agregarLibro("ISBN004", "El Aleph", 1949, a3);
        biblioteca.agregarLibro("ISBN005", "Harry Potter y la cámara secreta", 1998, a2);

        System.out.println("\n Listado de libros:");
        biblioteca.listarLibros();

        System.out.println("\n Buscar libro por ISBN 'ISBN003':");
        Libro buscado = biblioteca.buscarLibroPorIsbn("ISBN003");
        if (buscado != null) buscado.mostrarInfo();

        System.out.println("\n Filtrar libros publicados en 1998:");
        biblioteca.filtrarLibrosPorAnio(1998);

        System.out.println("\n️ Eliminar libro 'ISBN002' y listar restantes:");
        biblioteca.eliminarLibro("ISBN002");
        biblioteca.listarLibros();

        System.out.println("\n Cantidad total de libros:");
        System.out.println("Total: " + biblioteca.obtenerCantidadLibros());

        System.out.println("\n Autores disponibles en la biblioteca:");
        biblioteca.mostrarAutoresDisponibles();
    }

}
