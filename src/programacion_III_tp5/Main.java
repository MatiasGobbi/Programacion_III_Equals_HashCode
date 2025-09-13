package programacion_III_tp5;

import java.util.HashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set<Producto> set = new HashSet<>();

        Producto p1 = new Producto("A001", "Galletitas", 1500.0);
        Producto p2 = new Producto("A002", "Yerba", 4200.0);
        Producto p3 = new Producto("A001", "Galletitas promo", 1499.99); // mismo código que p1

        System.out.println("add p1: " + set.add(p1)); // true
        System.out.println("add p2: " + set.add(p2)); // true
        System.out.println("add p3: " + set.add(p3)); // false (duplicado por codigo)

        System.out.println("Tamaño del set: " + set.size()); // 2
        System.out.println(set);
    }
}
