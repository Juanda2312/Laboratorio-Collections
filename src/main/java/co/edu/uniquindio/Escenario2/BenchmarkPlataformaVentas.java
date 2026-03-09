package co.edu.uniquindio.Escenario2;

import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.util.Random;
import java.util.List;

public class BenchmarkPlataformaVentas {

    static Random random = new Random();
    static String[] categorias = {"Electronica", "Ropa", "Alimentos", "Hogar", "Deportes"};

    public static void main(String[] args) {
        int[] tamaños = {100, 1_000, 10_000, 100_000};

        System.out.printf("%-12s %-18s %-18s %-18s %-18s %-18s%n",
                "Tamaño", "Inserción (ms)", "Búsqueda (ms)", "Categoría (ms)", "OrdenPrecio (ms)", "Memoria (KB)");
        System.out.println("-".repeat(105));

        for (int n : tamaños) {
            medirRendimiento(n);
        }
    }

    static void medirRendimiento(int n) {
        MemoryMXBean memBean = ManagementFactory.getMemoryMXBean();

        System.gc();
        long memoriaAntes = memBean.getHeapMemoryUsage().getUsed();

        PlataformaVentas plataforma = new PlataformaVentas();
        Producto[] productos = generarProductos(n);

        // --- Medir INSERCIÓN ---
        long inicio = System.nanoTime();
        for (Producto p : productos) {
            plataforma.insertar(p);
        }
        long tiempoInsercion = (System.nanoTime() - inicio) / 1_000_000;

        // --- Medir BÚSQUEDA por código (1000 muestras aleatorias) ---
        int muestras = Math.min(n, 1000);
        inicio = System.nanoTime();
        for (int i = 0; i < muestras; i++) {
            plataforma.buscar(productos[random.nextInt(n)].codigo);
        }
        long tiempoBusqueda = (System.nanoTime() - inicio) / 1_000_000;

        // --- Medir FILTRO por categoría ---
        inicio = System.nanoTime();
        for (String cat : categorias) {
            plataforma.filtrarCategoria(cat);
        }
        long tiempoCategoria = (System.nanoTime() - inicio) / 1_000_000;

        // --- Medir ORDEN por precio ---
        inicio = System.nanoTime();
        List<Producto> ordenados = plataforma.ordenPrecio();
        long tiempoOrden = (System.nanoTime() - inicio) / 1_000_000;

        // --- Medir MEMORIA ---
        long memoriaFinal = memBean.getHeapMemoryUsage().getUsed();
        long memoriaUsada = (memoriaFinal - memoriaAntes) / 1024;

        System.out.printf("%-12d %-18d %-18d %-18d %-18d %-18d%n",
                n, tiempoInsercion, tiempoBusqueda, tiempoCategoria, tiempoOrden, memoriaUsada);
    }

    static Producto[] generarProductos(int n) {
        Producto[] productos = new Producto[n];
        for (int i = 0; i < n; i++) {
            String codigo = "PROD" + i;
            String nombre = "Producto_" + i;
            String categoria = categorias[i % categorias.length];
            double precio = 1000 + (random.nextDouble() * 999000); // entre $1.000 y $1.000.000
            productos[i] = new Producto(codigo, nombre, categoria, precio);
        }
        return productos;
    }
}