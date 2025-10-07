package punto1;

/**
 *
 * @author marti
 */
public class Main {
    public static void main(String[] args) {
      Inventario inventario = new Inventario();
      
      // Crear productos
        Producto p1 = new Producto("A001", "Arroz", 1200.0, 50, CategoriaProducto.ALIMENTOS);
        Producto p2 = new Producto("E002", "Auriculares", 2500.0, 20, CategoriaProducto.ELECTRONICA);
        Producto p3 = new Producto("R003", "Campera", 3200.0, 15, CategoriaProducto.ROPA);
        Producto p4 = new Producto("H004", "Silla", 2800.0, 10, CategoriaProducto.HOGAR);
        Producto p5 = new Producto("A005", "Fideos", 900.0, 80, CategoriaProducto.ALIMENTOS);

        // Agregar al inventario
        inventario.agregarProductos(p1);
        inventario.agregarProductos(p2);
        inventario.agregarProductos(p3);
        inventario.agregarProductos(p4);
        inventario.agregarProductos(p5);

        System.out.println("\n Listado completo de productos:");
        inventario.listarProductos();

        System.out.println("\n Buscar producto por ID 'E002':");
        Producto buscado = inventario.buscarProductoPorId("E002");
        if (buscado != null) buscado.mostrarInfo();

        System.out.println("\n Filtrar por categoría ALIMENTOS:");
        inventario.filtrarPorCategoria(CategoriaProducto.ALIMENTOS);

        System.out.println("\n️ Eliminar producto 'R003' y mostrar");
        inventario.eliminarProducto("R003");
        inventario.listarProductos();

        System.out.println("\n Actualizar stock de 'A001' a 100 unidades:");
        inventario.actualizarStock("A001", 100);
        inventario.buscarProductoPorId("A001").mostrarInfo();

        System.out.println("\n Total de stock disponible:");
        System.out.println("Total: " + inventario.obtenerTotalStock() + " unidades");

        System.out.println("\n Producto con mayor stock:");
        Producto mayor = inventario.obtenetProductoConMayorStock();
        if (mayor != null) mayor.mostrarInfo();

        System.out.println("\n Filtrar productos entre $1000 y $3000:");
        inventario.filtrarProductoPorPrecio(1000, 3000);

        System.out.println("\n Categorías disponibles:");
        inventario.mostratCategoriasDisponibles();
    }

    
}
