package co.edu.safepass.entity;

import java.util.ArrayList;
import java.util.List;

public class RolEstudiante {

    private int idRolEstudiante;
    private String ficha;
    private String programa;
    private String jornada;
    private Usuario usuario;
    private List<Dispositivo> dispositivos = new ArrayList<>();

    public RolEstudiante() {
    }

    public RolEstudiante(int idRolEstudiante, String ficha, String programa, String jornada, Usuario usuario) {
        this.idRolEstudiante = idRolEstudiante;
        this.ficha = ficha;
        this.programa = programa;
        this.jornada = jornada;
        this.usuario = usuario;
    }

    public void registrarDispositivo() {
    }

    public void consultarDispositivos() {
    }

    public void actualizarDispositivo() {
    }

    public int getIdRolEstudiante() {
        return idRolEstudiante;
    }

    public void setIdRolEstudiante(int idRolEstudiante) {
        this.idRolEstudiante = idRolEstudiante;
    }

    public String getFicha() {
        return ficha;
    }

    public void setFicha(String ficha) {
        this.ficha = ficha;
    }

    public String getPrograma() {
        return programa;
    }

    public void setPrograma(String programa) {
        this.programa = programa;
    }

    public String getJornada() {
        return jornada;
    }

    public void setJornada(String jornada) {
        this.jornada = jornada;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public List<Dispositivo> getDispositivos() {
        return dispositivos;
    }

    public void setDispositivos(List<Dispositivo> dispositivos) {
        this.dispositivos = dispositivos;
    }
}
