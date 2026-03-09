package co.edu.uniquindio.Escenario1;

public class Paciente {

    String documento, nombre;
    int prioridad; // 1= grave 2= urgente 3= normal

    public Paciente(String documento, String nombre, int prioridad) {
        this.documento = documento;
        this.nombre = nombre;
        this.prioridad = prioridad;
    }

}
