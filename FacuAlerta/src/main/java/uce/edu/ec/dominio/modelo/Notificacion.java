package uce.edu.ec.dominio.modelo;

import java.util.Objects;
import java.util.ArrayList;
import java.util.List;
import uce.edu.ec.dominio.util.Validador;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Notificacion implements Serializable {
    private String idNotificacion;
    private String titulo;
    private String mensaje;
    private LocalDateTime fechaEnvio;
    private String destinatarioCorreo;
    private boolean leida;
    private Incidente incidente;   // Relacion uno a uno: cada notificacion referencia un objeto Incidente (asociacion)

    // Constructor por defecto: inicializa todos los atributos
    public Notificacion() {
        this.idNotificacion = "";
        this.titulo = "";
        this.mensaje = "";
        this.fechaEnvio = LocalDateTime.now();
        this.destinatarioCorreo = "";
        this.leida = false;
        this.incidente = new Incidente();
    }

    // Constructor con parametros
    public Notificacion(String idNotificacion, String titulo, String mensaje, String destinatarioCorreo,
                        Incidente incidente) {
        this();
        setIdNotificacion(idNotificacion);
        setTitulo(titulo);
        setMensaje(mensaje);
        setDestinatarioCorreo(destinatarioCorreo);
        setIncidente(incidente);
        this.fechaEnvio = LocalDateTime.now();
        this.leida = false;
    }

    public String getIdNotificacion() {
        return idNotificacion;
    }

    public void setIdNotificacion(String idNotificacion) {
        this.idNotificacion = Validador.exigirCodigo(idNotificacion, "El id de notificacion");
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = Validador.exigirTitulo(titulo, "El titulo");
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = Validador.exigirTextoSinNumeros(mensaje, "El mensaje");
    }

    public LocalDateTime getFechaEnvio() {
        return fechaEnvio;
    }

    public void setFechaEnvio(LocalDateTime fechaEnvio) {
        this.fechaEnvio = Validador.exigirFechaNoFutura(fechaEnvio, "La fecha de envio");
    }

    public String getDestinatarioCorreo() {
        return destinatarioCorreo;
    }

    public void setDestinatarioCorreo(String destinatarioCorreo) {
        this.destinatarioCorreo = Validador.exigirDestinatarios(destinatarioCorreo, "El correo del destinatario");
    }

    public boolean isLeida() {
        return leida;
    }

    public void setLeida(boolean leida) {
        // Validacion de fondo: una notificacion leida no vuelve a "no leida"
        if (this.leida && !leida) {
            throw new IllegalArgumentException("Una notificacion leida no puede volver a no leida");
        }
        this.leida = leida;
    }

    public Incidente getIncidente() {
        return incidente;
    }

    public void setIncidente(Incidente incidente) {
        this.incidente = Validador.exigirNoNulo(incidente, "El incidente");
    }

    @Override
    public String toString() {
        return "Notificacion{idNotificacion='" + idNotificacion + "', titulo='" + titulo + "', mensaje='" + mensaje
                + "', destinatarioCorreo='" + destinatarioCorreo + "', fechaEnvio=" + fechaEnvio
                + ", leida=" + leida + ", idIncidente=" + incidente.getIdIncidente() + "}";
    }
    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) return true;
        if (!(objeto instanceof Notificacion)) return false;
        Notificacion otro = (Notificacion) objeto;
        return Objects.equals(idNotificacion, otro.idNotificacion);
    }

    @Override
    public int hashCode() {
        return Objects.hash(idNotificacion);
    }

    // CRUD de Notificacion implementado en su propia clase mediante un arreglo redimensionable.
    private static Notificacion[] registros = new Notificacion[0];

    public static boolean crear(Notificacion objeto) {
        exigirRegistro(objeto);
        if (validarDuplicado(objeto)) return false;
        Notificacion[] nuevo = new Notificacion[registros.length + 1];
        for (int i = 0; i < registros.length; i++) nuevo[i] = registros[i];
        nuevo[nuevo.length - 1] = objeto;
        registros = nuevo;
        return true;
    }

    public static boolean validarDuplicado(Object objeto) {
        if (!(objeto instanceof Notificacion)) throw new IllegalArgumentException("El objeto debe ser un Notificacion");
        for (Notificacion actual : registros) if (actual.equals(objeto)) return true;
        return false;
    }

    public static List<Notificacion> consultar() {
        List<Notificacion> copia = new ArrayList<>();
        for (Notificacion actual : registros) copia.add(actual);
        return copia;
    }

    public static Notificacion consultar(int posicion) {
        if (posicion < 0 || posicion >= registros.length) return null;
        return registros[posicion];
    }

    public static Notificacion buscarPorNombre(String nombre) {
        if (nombre == null) return null;
        for (Notificacion actual : registros) {
            String nombreActual = actual.getTitulo();
            if (nombreActual != null && nombreActual.equalsIgnoreCase(nombre.trim())) return actual;
        }
        return null;
    }

    public static boolean editar(int posicion, Notificacion actualizado) {
        exigirRegistro(actualizado);
        if (posicion < 0 || posicion >= registros.length) return false;
        for (int i = 0; i < registros.length; i++) {
            if (i != posicion && registros[i].equals(actualizado)) return false;
        }
        registros[posicion] = actualizado;
        return true;
    }

    public static boolean editar(Notificacion original, Notificacion actualizado) {
        if (original == null) return false;
        for (int i = 0; i < registros.length; i++) {
            if (registros[i].equals(original)) return editar(i, actualizado);
        }
        return false;
    }

    public static boolean eliminar(int posicion) {
        if (posicion < 0 || posicion >= registros.length) return false;
        Notificacion[] nuevo = new Notificacion[registros.length - 1];
        for (int i = 0; i < posicion; i++) nuevo[i] = registros[i];
        for (int i = posicion + 1; i < registros.length; i++) nuevo[i - 1] = registros[i];
        registros = nuevo;
        return true;
    }

    public static boolean eliminar(Notificacion objeto) {
        if (objeto == null) return false;
        for (int i = 0; i < registros.length; i++) if (registros[i].equals(objeto)) return eliminar(i);
        return false;
    }

    public static int cantidad() { return registros.length; }

    public static void limpiarRegistros() { registros = new Notificacion[0]; }

    private static void exigirRegistro(Notificacion objeto) {
        if (objeto == null) throw new IllegalArgumentException("El registro no puede ser nulo");
    }

}
