package co.edu.safepass.entity;

public class Accesorio {

    private int idAccesorio;
    private String nombre;
    private String descripcion;
    private Dispositivo dispositivo;

    public Accesorio() {
    }

    public Accesorio(int idAccesorio, String nombre, String descripcion, Dispositivo dispositivo) {
        this.idAccesorio = idAccesorio;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.dispositivo = dispositivo;
    }

    public void registrarAccesorio() {
    }

    public void consultarAccesorios() {
    }

    public int getIdAccesorio() {
        return idAccesorio;
    }

    public void setIdAccesorio(int idAccesorio) {
        this.idAccesorio = idAccesorio;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Dispositivo getDispositivo() {
        return dispositivo;
    }

    public void setDispositivo(Dispositivo dispositivo) {
        this.dispositivo = dispositivo;
    }
}
