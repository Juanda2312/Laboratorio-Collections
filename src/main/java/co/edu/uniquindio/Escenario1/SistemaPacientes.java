package co.edu.uniquindio.Escenario1;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.PriorityQueue;

public class SistemaPacientes {
    private LinkedHashMap<String, Paciente> pacientes = new LinkedHashMap<>();
    private PriorityQueue<Paciente> pacientesPrioritarios = new PriorityQueue<>(Comparator.comparingInt(p -> p.prioridad));

    public void registrar(Paciente p){
        if (!pacientes.containsKey(p.documento)) {
            pacientes.put(p.documento, p);
            pacientesPrioritarios.offer(p);
        }
    }

    public Paciente buscar(String documento) {
        return pacientes.get(documento);
    }

    public Paciente atenderSiguiente(){
        return pacientesPrioritarios.poll();
    }
}
