import java.util.ArrayList;

public class InventarioOperacionesAvanzadas {
    public static void main(String[] args) {
        ArrayList<Producto> inventario = new ArrayList<>();

        // Inventario base
        inventario.add(new Producto("P001", "Portátil", 899.99));
        inventario.add(new Producto("P002", "Ratón", 25.50));
        inventario.add(new Producto("P003", "Teclado", 45.00));
        inventario.add(new Producto("P004", "Monitor", 199.99));
        inventario.add(new Producto("P005", "Webcam", 59.90));

        // Calcular el precio total del inventario
        double total = calcularTotal(inventario);
        System.out.println("Precio total del inventario: " + String.format("%.2f", total) + "€");

        // Encontrar el producto más caro
        Producto masCaro = productoMasCaro(inventario);
        if (masCaro != null) {
            System.out.println("Producto más caro: " + masCaro);
        } else {
            System.out.println("Inventario vacío.");
        }

        // Mostrar solo productos con precio superior a 50€
        System.out.println("Productos con precio superior a 50€:");
        for (Producto p : productosMayorQue(inventario, 50.0)) {
            System.out.println(p);
        }
    }

    // Método que suma los precios del inventario
    public static double calcularTotal(ArrayList<Producto> inventario) {
        double suma = 0.0;
        for (Producto p : inventario) {
            suma += p.getPrecio();
        }
        return suma;
    }

    // Método que devuelve el producto más caro (null si inventario vacío)
    public static Producto productoMasCaro(ArrayList<Producto> inventario) {
        if (inventario.isEmpty()) return null;
        Producto masCaro = inventario.get(0);
        for (Producto p : inventario) {
            if (p.getPrecio() > masCaro.getPrecio()) {
                masCaro = p;
            }
        }
        return masCaro;
    }

    // Método que filtra productos con precio mayor que limite
    public static ArrayList<Producto> productosMayorQue(ArrayList<Producto> inventario, double limite) {
        ArrayList<Producto> resultado = new ArrayList<>();
        for (Producto p : inventario) {
            if (p.getPrecio() > limite) {
                resultado.add(p);
            }
        }
        return resultado;
    }
}