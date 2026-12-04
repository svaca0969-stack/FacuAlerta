package uce.edu.ec.dominio.modelo;

import java.util.Objects;
import java.util.ArrayList;
import java.util.List;
import uce.edu.ec.dominio.util.Validador;

import java.io.Serializable;

public class Usuario implements Serializable {
    protected int idUsuario;
    protected String nombreUsuario;
    protected String correo;
    protected String contrasenaHash;
    protected String tipoUsuario;

    public Usuario() {
        this.idUsuario = 0;
        this.nombreUsuario = "";
        this.correo = "";
        this.contrasenaHash = "";
        this.tipoUsuario = "";
    }

    public Usuario(int idUsuario, String nombreUsuario, String correo, String contrasenaHash, String tipoUsuario) {
        this();
        setIdUsuario(idUsuario);
        setNombreUsuario(nombreUsuario);
        setCorreo(correo);
        setContrasenaHash(contrasenaHash);
        setTipoUsuario(tipoUsuario);
    }

    public int getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(int idUsuario) {
        this.idUsuario = Validador.exigirId(idUsuario, "El id de usuario");
    }

    public String getNombreUsuario() {
        return nombreUsuario;
    }

    public void setNombreUsuario(String nombreUsuario) {
        this.nombreUsuario = Validador.exigirLetras(nombreUsuario, "El nombre de usuario");
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = Validador.exigirCorreo(correo, "El correo");
    }

    public String getContrasenaHash() {
        return contrasenaHash;
    }

    public void setContrasenaHash(String contrasenaHash) {
        this.contrasenaHash = Validador.exigirContrasena(contrasenaHash, "La contrasena");
    }

    public String getTipoUsuario() {
        return tipoUsuario;
    }

    public void setTipoUsuario(String tipoUsuario) {
        this.tipoUsuario = Validador.exigirDeLista(tipoUsuario, Validador.TIPOS_USUARIO, "El tipo de usuario");
    }

    @Override
    public String toString() {
        return "Usuario{idUsuario=" + idUsuario + ", nombreUsuario='" + nombreUsuario + "', correo='" + correo
                + "', tipoUsuario='" + tipoUsuario + "'}";
    }
    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) return true;
        if (objeto == null || getClass() != objeto.getClass()) return false;
        if (!(objeto instanceof Usuario)) return false;
        Usuario otro = (Usuario) objeto;
        return idUsuario == otro.idUsuario;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idUsuario);
    }

    // CRUD de Usuario implementado en su propia clase mediante un arreglo redimensionable.
    private static Usuario[] registros = new Usuario[0];

    public static boolean crear(Usuario objeto) {
        exigirRegistro(objeto);
        if (validarDuplicado(objeto)) return false;
        Usuario[] nuevo = new Usuario[registros.length + 1];
        for (int i = 0; i < registros.length; i++) nuevo[i] = registros[i];
        nuevo[nuevo.length - 1] = objeto;
        registros = nuevo;
        return true;
    }

    public static boolean validarDuplicado(Object objeto) {
        if (!(objeto instanceof Usuario)) throw new IllegalArgumentException("El objeto debe ser un Usuario");
        for (Usuario actual : registros) if (actual.equals(objeto)) return true;
        return false;
    }

    public static List<Usuario> consultar() {
        List<Usuario> copia = new ArrayList<>();
        for (Usuario actual : registros) copia.add(actual);
        return copia;
    }

    public static Usuario consultar(int posicion) {
        if (posicion < 0 || posicion >= registros.length) return null;
        return registros[posicion];
    }

    public static Usuario buscarPorNombre(String nombre) {
        if (nombre == null) return null;
        for (Usuario actual : registros) {
            String nombreActual = actual.getNombreUsuario();
            if (nombreActual != null && nombreActual.equalsIgnoreCase(nombre.trim())) return actual;
        }
        return null;
    }

    public static boolean editar(int posicion, Usuario actualizado) {
        exigirRegistro(actualizado);
        if (posicion < 0 || posicion >= registros.length) return false;
        for (int i = 0; i < registros.length; i++) {
            if (i != posicion && registros[i].equals(actualizado)) return false;
        }
        registros[posicion] = actualizado;
        return true;
    }

    public static boolean editar(Usuario original, Usuario actualizado) {
        if (original == null) return false;
        for (int i = 0; i < registros.length; i++) {
            if (registros[i].equals(original)) return editar(i, actualizado);
        }
        return false;
    }

    public static boolean eliminar(int posicion) {
        if (posicion < 0 || posicion >= registros.length) return false;
        Usuario[] nuevo = new Usuario[registros.length - 1];
        for (int i = 0; i < posicion; i++) nuevo[i] = registros[i];
        for (int i = posicion + 1; i < registros.length; i++) nuevo[i - 1] = registros[i];
        registros = nuevo;
        return true;
    }

    public static boolean eliminar(Usuario objeto) {
        if (objeto == null) return false;
        for (int i = 0; i < registros.length; i++) if (registros[i].equals(objeto)) return eliminar(i);
        return false;
    }

    public static int cantidad() { return registros.length; }

    public static void limpiarRegistros() { registros = new Usuario[0]; }

    private static void exigirRegistro(Usuario objeto) {
        if (objeto == null) throw new IllegalArgumentException("El registro no puede ser nulo");
    }

}
