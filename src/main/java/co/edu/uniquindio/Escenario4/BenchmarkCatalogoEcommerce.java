package co.edu.uniquindio.Escenario4;

import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.util.List;
import java.util.Random;

public class BenchmarkCatalogoEcommerce {

    static Random random = new Random();

    public static void main(String[] args) {
        int[] tamaños = {100, 1_000, 10_000, 100_000};

        System.out.printf("%-12s %-18s %-18s %-18s %-18s%n",
                "Tamaño", "Inserción (ms)", "Búsqueda (ms)", "OrdenPrecio (ms)", "Memoria (KB)");
        System.out.println("-".repeat(82));

        for (int n : tamaños) {
            medirRendimiento(n);
        }
    }

    static void medirRendimiento(int n) {
        MemoryMXBean memBean = ManagementFactory.getMemoryMXBean();

        System.gc();
        long memoriaAntes = memBean.getHeapMemoryUsage().getUsed();

        CatalogoEcommerce catalogo = new CatalogoEcommerce();
        Producto[] productos = generarProductos(n);

        // --- Medir INSERCIÓN ---
        long inicio = System.nanoTime();
        for (Producto p : productos) {
            catalogo.insertar(p);
        }
        long tiempoInsercion = (System.nanoTime() - inicio) / 1_000_000;

        // --- Medir BÚSQUEDA por código (1000 muestras aleatorias) ---
        int muestras = Math.min(n, 1000);
        inicio = System.nanoTime();
        for (int i = 0; i < muestras; i++) {
            catalogo.buscar(productos[random.nextInt(n)].codigo);
        }
        long tiempoBusqueda = (System.nanoTime() - inicio) / 1_000_000;

        // --- Medir ORDEN por precio ---
        inicio = System.nanoTime();
        List<Producto> ordenados = catalogo.ordenPrecio();
        long tiempoOrden = (System.nanoTime() - inicio) / 1_000_000;

        // --- Medir MEMORIA ---
        long memoriaFinal = memBean.getHeapMemoryUsage().getUsed();
        long memoriaUsada = (memoriaFinal - memoriaAntes) / 1024;

        System.out.printf("%-12d %-18d %-18d %-18d %-18d%n",
                n, tiempoInsercion, tiempoBusqueda, tiempoOrden, memoriaUsada);
    }

    static Producto[] generarProductos(int n) {
        Producto[] productos = new Producto[n];
        for (int i = 0; i < n; i++) {
            String codigo = "PROD" + i;
            String nombre = "Producto_" + i;
            // Precios variados para que el TreeMap tenga distribución real
            double precio = Math.round((1000 + random.nextDouble() * 999000) * 100.0) / 100.0;
            productos[i] = new Producto(codigo, nombre, precio);
        }
        return productos;
    }
}