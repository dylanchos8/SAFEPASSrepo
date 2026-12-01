package co.edu.safepass.entity;

import java.util.ArrayList;
import java.util.List;

public class Usuario {

    private int idUsuario;
    private String nombre;
    private String apellido;
    private String documento;
    private String correo;
    private String contrasena;
    private String estado;
    private List<RolAdministrador> rolAdministradores = new ArrayList<>();
    private List<RolEstudiante> rolEstudiantes = new ArrayList<>();
    private List<RolGuarda> rolGuardas = new ArrayList<>();

    public Usuario() {
    }

    public Usuario(int idUsuario, String nombre, String apellido, String documento, String correo, String contrasena, String estado) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.apellido = apellido;
        this.documento = documento;
        this.correo = correo;
        this.contrasena = contrasena;
        this.estado = estado;
    }

    public boolean iniciarSesion() {
        return false;
    }

    public void cerrarSesion() {
    }

    public void mostrarInformacion() {
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = idUsuario;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public String getDocumento() {
        return documento;
    }

    public void setDocumento(String documento) {
        this.documento = documento;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public List<RolAdministrador> getRolAdministradores() {
        return rolAdministradores;
    }

    public void setRolAdministradores(List<RolAdministrador> rolAdministradores) {
        this.rolAdministradores = rolAdministradores;
    }

    public List<RolEstudiante> getRolEstudiantes() {
        return rolEstudiantes;
    }

    public void setRolEstudiantes(List<RolEstudiante> rolEstudiantes) {
        this.rolEstudiantes = rolEstudiantes;
    }

    public List<RolGuarda> getRolGuardas() {
        return rolGuardas;
    }

    public void setRolGuardas(List<RolGuarda> rolGuardas) {
        this.rolGuardas = rolGuardas;
    }
}
