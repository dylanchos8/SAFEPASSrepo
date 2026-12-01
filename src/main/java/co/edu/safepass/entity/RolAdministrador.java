package co.edu.safepass.entity;

public class RolAdministrador {

    private int idRolAdministrador;
    private Usuario usuario;

    public RolAdministrador() {
    }

    public RolAdministrador(int idRolAdministrador, Usuario usuario) {
        this.idRolAdministrador = idRolAdministrador;
        this.usuario = usuario;
    }

    public void registrarUsuario() {
    }

    public void editarUsuario() {
    }

    public void eliminarUsuario() {
    }

    public void consultarRegistros() {
    }

    public int getIdRolAdministrador() {
        return idRolAdministrador;
    }

    public void setIdRolAdministrador(int idRolAdministrador) {
        this.idRolAdministrador = idRolAdministrador;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
