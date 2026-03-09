package co.edu.uniquindio.Escenario1;

import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.util.Random;

public class BenchmarkSistemaPacientes {

    static Random random = new Random();

    public static void main(String[] args) {
        int[] tamaños = {100, 1_000, 10_000, 100_000};

        System.out.printf("%-12s %-20s %-20s %-20s %-20s%n",
                "Tamaño", "Registro (ms)", "Búsqueda (ms)", "Atención (ms)", "Memoria (KB)");
        System.out.println("-".repeat(95));

        for (int n : tamaños) {
            medirRendimiento(n);
        }
    }

    static void medirRendimiento(int n) {
        MemoryMXBean memBean = ManagementFactory.getMemoryMXBean();

        // Forzar GC antes de medir
        System.gc();
        long memoriaAntes = memBean.getHeapMemoryUsage().getUsed();

        SistemaPacientes sistema = new SistemaPacientes();
        Paciente[] pacientes = generarPacientes(n);

        // --- Medir REGISTRO ---
        long inicio = System.nanoTime();
        for (Paciente p : pacientes) {
            sistema.registrar(p);
        }
        long tiempoRegistro = (System.nanoTime() - inicio) / 1_000_000; // a ms

        // --- Medir BÚSQUEDA (buscar 1000 aleatorios o todos si n < 1000) ---
        int muestras = Math.min(n, 1000);
        inicio = System.nanoTime();
        for (int i = 0; i < muestras; i++) {
            sistema.buscar(pacientes[random.nextInt(n)].documento);
        }
        long tiempoBusqueda = (System.nanoTime() - inicio) / 1_000_000;

        // --- Medir ATENCIÓN (desencolar todos) ---
        inicio = System.nanoTime();
        while (sistema.atenderSiguiente() != null) { }
        long tiempoAtencion = (System.nanoTime() - inicio) / 1_000_000;

        // --- Medir MEMORIA ---
        long memoriaFinal = memBean.getHeapMemoryUsage().getUsed();
        long memoriaUsada = (memoriaFinal - memoriaAntes) / 1024; // a KB

        System.out.printf("%-12d %-20d %-20d %-20d %-20d%n",
                n, tiempoRegistro, tiempoBusqueda, tiempoAtencion, memoriaUsada);
    }

    static Paciente[] generarPacientes(int n) {
        Paciente[] pacientes = new Paciente[n];
        for (int i = 0; i < n; i++) {
            String doc = "DOC" + i;
            String nombre = "Paciente_" + i;
            int prioridad = (i % 3) + 1; // cicla entre 1, 2, 3
            pacientes[i] = new Paciente(doc, nombre, prioridad);
        }
        return pacientes;
    }
}
