package co.edu.uniquindio.Escenario3;

public class Solicitud {
    String idviaje, origen, destino;
    Usuario usuario;
    long tiempo;

    public Solicitud(String idviaje, String origen, String destino, Usuario usuario, long tiempo){
        this.idviaje = idviaje;
        this.origen = origen;
        this.destino = destino;
        this.usuario = usuario;
        this.tiempo = tiempo;
    }


}
