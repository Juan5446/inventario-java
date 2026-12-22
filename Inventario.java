/**
 * Sistema de Inventario - EstudioTes
 * Proyecto demo en Java: inventario en consola con alta de productos,
 * entradas/salidas de stock, búsqueda, alertas de stock bajo y
 * valor total del inventario. Programación orientada a objetos.
 *
 * Compilar:  javac Inventario.java
 * Ejecutar:  java Inventario
 * Demo sin teclado:  java Inventario --demo
 *
 * Autor: Juan Testela García (EstudioTes)
 */

import java.util.ArrayList;
import java.util.Scanner;

/** Representa un producto del inventario. */
class Producto {
    private String clave;
    private String nombre;
    private double precio;
    private int stock;
    private int stockMinimo;

    public Producto(String clave, String nombre, double precio, int stock, int stockMinimo) {
        this.clave = clave;
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.stockMinimo = stockMinimo;
    }

    public String getClave() { return clave; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getStock() { return stock; }
    public int getStockMinimo() { return stockMinimo; }

    /** Suma piezas al stock (entrada de mercancía). */
    public void entrada(int piezas) { stock += piezas; }

    /** Resta piezas si hay suficientes; devuelve false si no alcanza. */
    public boolean salida(int piezas) {
        if (piezas > stock) return false;
        stock -= piezas;
        return true;
    }

    /** Valor en dinero de las piezas en existencia. */
    public double valorTotal() { return precio * stock; }

    public boolean stockBajo() { return stock <= stockMinimo; }

    @Override
    public String toString() {
        return String.format("%-8s %-28s $%9.2f  stock: %4d %s",
                clave, nombre, precio, stock, stockBajo() ? "  ⚠ STOCK BAJO" : "");
    }
}

public class Inventario {
    private static ArrayList<Producto> productos = new ArrayList<>();

    /** Busca un producto por su clave; devuelve null si no existe. */
    static Producto buscar(String clave) {
        for (Producto p : productos) {
            if (p.getClave().equalsIgnoreCase(clave)) return p;
        }
        return null;
    }

    /** Imprime todo el inventario con el valor total. */
    static void listar() {
        System.out.println("\n========== INVENTARIO - EstudioTes ==========");
        double total = 0;
        for (Producto p : productos) {
            System.out.println(p);
            total += p.valorTotal();
        }
        System.out.println("---------------------------------------------");
        System.out.printf("Productos: %d   Valor total: $%,.2f%n", productos.size(), total);
        System.out.println("=============================================\n");
    }

    /** Productos de ejemplo para la demo y el arranque. */
    static void cargarEjemplo() {
        productos.add(new Producto("TEC-01", "Teclado mecánico", 850, 14, 5));
        productos.add(new Producto("MOU-02", "Mouse inalámbrico", 420, 30, 8));
        productos.add(new Producto("MON-03", "Monitor 24 pulgadas", 3299, 6, 3));
        productos.add(new Producto("SSD-04", "SSD 480 GB", 890, 4, 5)); // stock bajo
        productos.add(new Producto("RAM-05", "Memoria RAM 16 GB", 1150, 11, 4));
    }

    public static void main(String[] args) {
        cargarEjemplo();

        // Modo demo: muestra el inventario y simula movimientos sin teclado
        if (args.length > 0 && args[0].equals("--demo")) {
            listar();
            System.out.println("Venta de 2 teclados (salida TEC-01 x2): "
                    + buscar("TEC-01").salida(2));
            System.out.println("Llegaron 10 SSD (entrada SSD-04 x10)");
            buscar("SSD-04").entrada(10);
            listar();
            return;
        }

        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("--- SISTEMA DE INVENTARIO ---");
            System.out.println("1) Ver inventario");
            System.out.println("2) Agregar producto");
            System.out.println("3) Entrada de stock");
            System.out.println("4) Salida de stock (venta)");
            System.out.println("5) Buscar producto");
            System.out.println("0) Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            sc.nextLine(); // limpiar el salto de línea

            switch (opcion) {
                case 1:
                    listar();
                    break;
                case 2:
                    System.out.print("Clave: ");   String clave = sc.nextLine();
                    System.out.print("Nombre: ");  String nombre = sc.nextLine();
                    System.out.print("Precio: ");  double precio = sc.nextDouble();
                    System.out.print("Stock inicial: "); int stock = sc.nextInt();
                    System.out.print("Stock mínimo: ");  int minimo = sc.nextInt();
                    productos.add(new Producto(clave, nombre, precio, stock, minimo));
                    System.out.println("✔ Producto agregado.");
                    break;
                case 3: {
                    System.out.print("Clave del producto: ");
                    Producto p = buscar(sc.nextLine());
                    if (p == null) { System.out.println("No existe esa clave."); break; }
                    System.out.print("Piezas que entran: ");
                    p.entrada(sc.nextInt());
                    System.out.println("✔ Nuevo stock: " + p.getStock());
                    break;
                }
                case 4: {
                    System.out.print("Clave del producto: ");
                    Producto p = buscar(sc.nextLine());
                    if (p == null) { System.out.println("No existe esa clave."); break; }
                    System.out.print("Piezas que salen: ");
                    if (p.salida(sc.nextInt())) {
                        System.out.println("✔ Nuevo stock: " + p.getStock());
                    } else {
                        System.out.println("✘ No hay stock suficiente.");
                    }
                    break;
                }
                case 5: {
                    System.out.print("Clave a buscar: ");
                    Producto p = buscar(sc.nextLine());
                    System.out.println(p != null ? p : "No existe esa clave.");
                    break;
                }
                case 0:
                    System.out.println("¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción no válida.");
            }
        } while (opcion != 0);
        sc.close();
    }
}
