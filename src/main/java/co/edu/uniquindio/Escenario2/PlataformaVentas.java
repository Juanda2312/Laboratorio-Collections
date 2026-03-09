package co.edu.uniquindio.Escenario2;

import java.util.*;

public class PlataformaVentas {
    private HashMap<String, Producto> porCodigo = new HashMap<>();
    private TreeMap<Double, List<Producto>> porPrecio = new TreeMap<>();
    private LinkedList<Producto> ordenIngreso = new LinkedList<>();
    private HashMap<String, List<Producto>> porCategoria = new HashMap<>();

    public void insertar(Producto p) {
        porCodigo.put(p.codigo, p);
        ordenIngreso.addFirst(p);
        porPrecio.computeIfAbsent(p.precio, k -> new ArrayList<>()).add(p);
        porCategoria.computeIfAbsent(p.categoria, k -> new ArrayList<>()).add(p);
    }

    public Producto buscar(String codigo) {
        return porCodigo.get(codigo);
    }

    public List<Producto> filtrarCategoria(String categoria) {
        return porCategoria.get(categoria);
    }

    public List<Producto> ordenPrecio() {
        return porPrecio.values().stream().flatMap(Collection::stream).toList();
    }
}
