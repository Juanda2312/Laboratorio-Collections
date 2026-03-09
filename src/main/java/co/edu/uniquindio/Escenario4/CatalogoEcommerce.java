package co.edu.uniquindio.Escenario4;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

public class CatalogoEcommerce {
    HashMap<String, Producto> porCodigo = new HashMap<>();
    TreeMap<Double, List<Producto>> porPrecio = new TreeMap<>();

    public void insertar(Producto p){
        porCodigo.put(p.codigo, p);
        porPrecio.computeIfAbsent(p.precio, k -> new ArrayList<>()).add(p);
    }

    public Producto buscar(String codigo){
        return porCodigo.get(codigo);
    }

    public List<Producto> ordenPrecio(){
        return porPrecio.values().stream().flatMap(List::stream).toList();
    }

}
