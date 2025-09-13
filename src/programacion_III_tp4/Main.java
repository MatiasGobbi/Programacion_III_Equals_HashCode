package programacion_III_tp4;

import java.util.List;
import java.util.ArrayList;

public class Main {

    // Evitar duplicados con contains()
    private static void agregarSiNoExiste(List<Producto> lista, Producto p) {
        if (p != null && !lista.contains(p)) {
            lista.add(p);
        }
    }

    public static void main(String[] args) {
        List<Producto> productos = new ArrayList<>();

        Producto p1 = new Producto("A001", "Galletitas", 1500.0);
        Producto p2 = new Producto("A002", "Yerba", 4200.0);
        Producto p3 = new Producto("A001", "Galletitas 3x2", 1500.0); // mismo código que p1

        agregarSiNoExiste(productos, p1);
        agregarSiNoExiste(productos, p2);
        agregarSiNoExiste(productos, p3);

        System.out.println(productos);
    }
}
