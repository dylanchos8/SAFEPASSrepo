package co.edu.safepass.entity;

import java.util.ArrayList;
import java.util.List;

public class Dispositivo {

    private int idDispositivo;
    private String tipo;
    private String marca;
    private String modelo;
    private String serial;
    private String color;
    private String estado;
    private RolEstudiante rolEstudiante;
    private List<Accesorio> accesorios = new ArrayList<>();
    private List<Registro> registros = new ArrayList<>();

    public Dispositivo() {
    }

    public Dispositivo(int idDispositivo, String tipo, String marca, String modelo, String serial, String color, String estado, RolEstudiante rolEstudiante) {
        this.idDispositivo = idDispositivo;
        this.tipo = tipo;
        this.marca = marca;
        this.modelo = modelo;
        this.serial = serial;
        this.color = color;
        this.estado = estado;
        this.rolEstudiante = rolEstudiante;
    }

    public void registrar() {
    }

    public void actualizar() {
    }

    public void consultar() {
    }

    public int getIdDispositivo() {
        return idDispositivo;
    }

    public void setIdDispositivo(int idDispositivo) {
        this.idDispositivo = idDispositivo;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getSerial() {
        return serial;
    }

    public void setSerial(String serial) {
        this.serial = serial;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public RolEstudiante getRolEstudiante() {
        return rolEstudiante;
    }

    public void setRolEstudiante(RolEstudiante rolEstudiante) {
        this.rolEstudiante = rolEstudiante;
    }

    public List<Accesorio> getAccesorios() {
        return accesorios;
    }

    public void setAccesorios(List<Accesorio> accesorios) {
        this.accesorios = accesorios;
    }

    public List<Registro> getRegistros() {
        return registros;
    }

    public void setRegistros(List<Registro> registros) {
        this.registros = registros;
    }
}
