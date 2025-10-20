import java.util.ArrayList;

public class InventarioBusqueda {
    public static void main(String[] args) {
        ArrayList<Producto> inventario = new ArrayList<>();

        inventario.add(new Producto("P001", "Portátil", 899.99));
        inventario.add(new Producto("P002", "Ratón", 25.50));
        inventario.add(new Producto("P003", "Teclado", 45.00));
        inventario.add(new Producto("P004", "Monitor", 199.99));
        inventario.add(new Producto("P005", "Webcam", 59.90));

        // Buscar el producto con código "P003" y mostrar sus datos
        Producto encontrado = null;
        for (Producto p : inventario) {
            if ("P003".equals(p.getCodigo())) {
                encontrado = p;
                break;
            }
        }
        if (encontrado != null) {
            System.out.println("Producto con código P003: " + encontrado);
        } else {
            System.out.println("Producto con código P003 no encontrado.");
        }

        // Verificar si existe un producto llamado "Ratón"
        boolean existeRaton = false;
        for (Producto p : inventario) {
            if ("Ratón".equals(p.getNombre())) {
                existeRaton = true;
                break;
            }
        }
        System.out.println("¿Existe un producto llamado \"Ratón\"? " + (existeRaton ? "Sí" : "No"));

        // Mostrar cuántos productos hay en el inventario
        System.out.println("Número de productos en el inventario: " + inventario.size());
    }
}