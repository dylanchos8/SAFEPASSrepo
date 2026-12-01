package co.edu.safepass.entity;

public class RolGuarda {

    private int idRolGuarda;
    private Usuario usuario;

    public RolGuarda() {
    }

    public RolGuarda(int idRolGuarda, Usuario usuario) {
        this.idRolGuarda = idRolGuarda;
        this.usuario = usuario;
    }

    public boolean verificarDispositivo() {
        return false;
    }

    public void registrarEntrada() {
    }

    public void registrarSalida() {
    }

    public void consultarDispositivosDentro() {
    }

    public int getIdRolGuarda() {
        return idRolGuarda;
    }

    public void setIdRolGuarda(int idRolGuarda) {
        this.idRolGuarda = idRolGuarda;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
