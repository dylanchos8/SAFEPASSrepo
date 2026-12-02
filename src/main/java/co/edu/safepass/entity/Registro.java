package co.edu.safepass.entity;

import java.sql.Date;
import java.sql.Time;

public class Registro {

    private int idRegistro;
    private Date fecha;
    private Time horaEntrada;
    private Time horaSalida;
    private String observacion;
    private Dispositivo dispositivo;

    public Registro() {
    }

    public Registro(int idRegistro, Date fecha, Time horaEntrada, Time horaSalida, String observacion, Dispositivo dispositivo) {
        this.idRegistro = idRegistro;
        this.fecha = fecha;
        this.horaEntrada = horaEntrada;
        this.horaSalida = horaSalida;
        this.observacion = observacion;
        this.dispositivo = dispositivo;
    }

    public void generarRegistro() {
    }

    public void registrarEntrada() {
    }

    public void registrarSalida() {
    }

    public void consultarHistorial() {
    }

    public int getIdRegistro() {
        return idRegistro;
    }

    public void setIdRegistro(int idRegistro) {
        this.idRegistro = idRegistro;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Time getHoraEntrada() {
        return horaEntrada;
    }

    public void setHoraEntrada(Time horaEntrada) {
        this.horaEntrada = horaEntrada;
    }

    public Time getHoraSalida() {
        return horaSalida;
    }

    public void setHoraSalida(Time horaSalida) {
        this.horaSalida = horaSalida;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    public Dispositivo getDispositivo() {
        return dispositivo;
    }

    public void setDispositivo(Dispositivo dispositivo) {
        this.dispositivo = dispositivo;
    }
}
