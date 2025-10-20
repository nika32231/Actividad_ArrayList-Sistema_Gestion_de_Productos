import java.util.ArrayList;

public class InventarioBase {
    public static void main(String[] args) {
        // TODO: Crear un ArrayList de Productos llamado "inventario"
        ArrayList<Producto> inventario = new ArrayList<>();

        // TODO: Añadir 5 productos al inventario con estos datos:
        // P001 - Portátil - 899.99€
        // P002 - Ratón - 25.50€
        // P003 - Teclado - 45.00€
        // P004 - Monitor - 199.99€
        // P005 - Webcam - 59.90€
        inventario.add(new Producto("P001", "Portátil", 899.99));
        inventario.add(new Producto("P002", "Ratón", 25.50));
        inventario.add(new Producto("P003", "Teclado", 45.00));
        inventario.add(new Producto("P004", "Monitor", 199.99));
        inventario.add(new Producto("P005", "Webcam", 59.90));

        // TODO: Mostrar todos los productos
        for (Producto p : inventario) {
            System.out.println(p);
        }
    }
}