package co.edu.uniquindio.Escenario3;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;

public class SistemaTaxis {
    private LinkedList<Solicitud> cola = new LinkedList<>();
    private HashMap<String, Solicitud> mapa = new HashMap<>();

    public void registrar(Solicitud s){
        cola.addLast(s);
        mapa.put(s.idviaje, s);
    }

    public Solicitud atenderSiguiente(){
        return cola.pollFirst();
    }

    public boolean cancelar(String idviaje){
        Solicitud s = mapa.remove(idviaje);
        return s != null && cola.remove(s);
    }

    public List<Solicitud> pendietes(){
        return cola;
    }
}
