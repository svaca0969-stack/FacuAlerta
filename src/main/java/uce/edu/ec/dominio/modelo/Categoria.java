package uce.edu.ec.dominio.modelo;

import java.util.Objects;
import java.util.ArrayList;
import java.util.List;
import uce.edu.ec.dominio.util.Validador;

import java.io.Serializable;

public class Categoria implements Serializable {
    private int idCategoria;
    private String nombreCategoria;
    private String descripcion;

    public Categoria() {
        this.idCategoria = 0;
        this.nombreCategoria = "";
        this.descripcion = "";
    }

    public Categoria(int idCategoria, String nombreCategoria, String descripcion) {
        this();
        setIdCategoria(idCategoria);
        setNombreCategoria(nombreCategoria);
        setDescripcion(descripcion);
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = Validador.exigirId(idCategoria, "El id de categoria");
    }

    public String getNombreCategoria() {
        return nombreCategoria;
    }

    public void setNombreCategoria(String nombreCategoria) {
        this.nombreCategoria = Validador.exigirLetras(nombreCategoria, "El nombre de la categoria");
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = Validador.exigirTextoSinNumeros(descripcion, "La descripcion");
    }

    @Override
    public String toString() {
        return "Categoria{idCategoria=" + idCategoria + ", nombreCategoria='" + nombreCategoria
                + "', descripcion='" + descripcion + "'}";
    }
    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) return true;
        if (!(objeto instanceof Categoria)) return false;
        Categoria otro = (Categoria) objeto;
        return idCategoria == otro.idCategoria;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idCategoria);
    }

    // CRUD de Categoria implementado en su propia clase mediante un arreglo redimensionable.
    private static Categoria[] registros = new Categoria[0];

    public static boolean crear(Categoria objeto) {
        exigirRegistro(objeto);
        if (validarDuplicado(objeto)) return false;
        Categoria[] nuevo = new Categoria[registros.length + 1];
        for (int i = 0; i < registros.length; i++) nuevo[i] = registros[i];
        nuevo[nuevo.length - 1] = objeto;
        registros = nuevo;
        return true;
    }

    public static boolean validarDuplicado(Object objeto) {
        if (!(objeto instanceof Categoria)) throw new IllegalArgumentException("El objeto debe ser un Categoria");
        for (Categoria actual : registros) if (actual.equals(objeto)) return true;
        return false;
    }

    public static List<Categoria> consultar() {
        List<Categoria> copia = new ArrayList<>();
        for (Categoria actual : registros) copia.add(actual);
        return copia;
    }

    public static Categoria consultar(int posicion) {
        if (posicion < 0 || posicion >= registros.length) return null;
        return registros[posicion];
    }

    public static Categoria buscarPorNombre(String nombre) {
        if (nombre == null) return null;
        for (Categoria actual : registros) {
            String nombreActual = actual.getNombreCategoria();
            if (nombreActual != null && nombreActual.equalsIgnoreCase(nombre.trim())) return actual;
        }
        return null;
    }

    public static boolean editar(int posicion, Categoria actualizado) {
        exigirRegistro(actualizado);
        if (posicion < 0 || posicion >= registros.length) return false;
        for (int i = 0; i < registros.length; i++) {
            if (i != posicion && registros[i].equals(actualizado)) return false;
        }
        registros[posicion] = actualizado;
        return true;
    }

    public static boolean editar(Categoria original, Categoria actualizado) {
        if (original == null) return false;
        for (int i = 0; i < registros.length; i++) {
            if (registros[i].equals(original)) return editar(i, actualizado);
        }
        return false;
    }

    public static boolean eliminar(int posicion) {
        if (posicion < 0 || posicion >= registros.length) return false;
        Categoria[] nuevo = new Categoria[registros.length - 1];
        for (int i = 0; i < posicion; i++) nuevo[i] = registros[i];
        for (int i = posicion + 1; i < registros.length; i++) nuevo[i - 1] = registros[i];
        registros = nuevo;
        return true;
    }

    public static boolean eliminar(Categoria objeto) {
        if (objeto == null) return false;
        for (int i = 0; i < registros.length; i++) if (registros[i].equals(objeto)) return eliminar(i);
        return false;
    }

    public static int cantidad() { return registros.length; }

    public static void limpiarRegistros() { registros = new Categoria[0]; }

    private static void exigirRegistro(Categoria objeto) {
        if (objeto == null) throw new IllegalArgumentException("El registro no puede ser nulo");
    }

}
