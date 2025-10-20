import java.util.ArrayList;
import java.util.Iterator;

public class InventarioModificaciones {
    public static void main(String[] args) {
        ArrayList<Producto> inventario = new ArrayList<>();

        // Inventario base
        inventario.add(new Producto("P001", "Portátil", 899.99));
        inventario.add(new Producto("P002", "Ratón", 25.50));
        inventario.add(new Producto("P003", "Teclado", 45.00));
        inventario.add(new Producto("P004", "Monitor", 199.99));
        inventario.add(new Producto("P005", "Webcam", 59.90));

        // Cambiar el precio del Monitor a 179.99€
        for (Producto p : inventario) {
            if ("P004".equals(p.getCodigo())) {
                p.setPrecio(179.99);
                break;
            }
        }

        // Eliminar la Webcam del inventario (por código P005) usando Iterator para seguridad
        Iterator<Producto> it = inventario.iterator();
        while (it.hasNext()) {
            Producto p = it.next();
            if ("P005".equals(p.getCodigo())) {
                it.remove();
                break;
            }
        }

        // Añadir nuevo producto P006 - Altavoces - 35.00€
        inventario.add(new Producto("P006", "Altavoces", 35.00));

        // Mostrar todos los productos (resultado final)
        System.out.println("Inventario actual:");
        for (Producto p : inventario) {
            System.out.println(p);
        }
    }
}