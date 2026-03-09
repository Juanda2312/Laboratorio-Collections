package co.edu.uniquindio.Escenario3;

import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.util.Random;

public class BenchmarkSistemaTaxis {

    static Random random = new Random();
    static String[] origenes  = {"Norte", "Sur", "Este", "Oeste", "Centro"};
    static String[] destinos  = {"Aeropuerto", "Mall", "Universidad", "Hospital", "Estadio"};

    public static void main(String[] args) {
        int[] tamaños = {100, 1_000, 10_000, 100_000};

        System.out.printf("%-12s %-18s %-18s %-18s %-18s %-18s%n",
                "Tamaño", "Registro (ms)", "Cancelar (ms)", "Atender (ms)", "Pendientes (ms)", "Memoria (KB)");
        System.out.println("-".repeat(108));

        for (int n : tamaños) {
            medirRendimiento(n);
        }
    }

    static void medirRendimiento(int n) {
        MemoryMXBean memBean = ManagementFactory.getMemoryMXBean();

        System.gc();
        long memoriaAntes = memBean.getHeapMemoryUsage().getUsed();

        SistemaTaxis sistema = new SistemaTaxis();
        Solicitud[] solicitudes = generarSolicitudes(n);

        // --- Medir REGISTRO ---
        long inicio = System.nanoTime();
        for (Solicitud s : solicitudes) {
            sistema.registrar(s);
        }
        long tiempoRegistro = (System.nanoTime() - inicio) / 1_000_000;

        // --- Medir CANCELACIÓN (10% de los registros, desde el medio de la cola) ---
        int muestras = Math.max(1, n / 10);
        long inicio2 = System.nanoTime();
        for (int i = n / 2; i < n / 2 + muestras; i++) {
            sistema.cancelar(solicitudes[i].idviaje);
        }
        long tiempoCancelar = (System.nanoTime() - inicio2) / 1_000_000;

        // --- Medir CONSULTA DE PENDIENTES ---
        inicio = System.nanoTime();
        sistema.pendietes();
        long tiempoPendientes = (System.nanoTime() - inicio) / 1_000_000;

        // --- Medir ATENCIÓN (desencolar todo lo que queda) ---
        inicio = System.nanoTime();
        while (sistema.atenderSiguiente() != null) { }
        long tiempoAtender = (System.nanoTime() - inicio) / 1_000_000;

        // --- Medir MEMORIA ---
        long memoriaFinal = memBean.getHeapMemoryUsage().getUsed();
        long memoriaUsada = (memoriaFinal - memoriaAntes) / 1024;

        System.out.printf("%-12d %-18d %-18d %-18d %-18d %-18d%n",
                n, tiempoRegistro, tiempoCancelar, tiempoAtender, tiempoPendientes, memoriaUsada);
    }

    static Solicitud[] generarSolicitudes(int n) {
        Solicitud[] solicitudes = new Solicitud[n];
        for (int i = 0; i < n; i++) {
            String id      = "VIAJE" + i;
            String origen  = origenes[i % origenes.length];
            String destino = destinos[i % destinos.length];
            Usuario user   = new Usuario("CED" + i, "Usuario_" + i);
            long tiempo    = System.currentTimeMillis() + i;
            solicitudes[i] = new Solicitud(id, origen, destino, user, tiempo);
        }
        return solicitudes;
    }
}