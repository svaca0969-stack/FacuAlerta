package uce.edu.ec.dominio.modelo;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class CrudEnClasesModeloTest {
    @Before public void limpiar() {
        Usuario.limpiarRegistros(); Categoria.limpiarRegistros();
        Incidente.limpiarRegistros(); Notificacion.limpiarRegistros();
    }

    private Incidente incidente(int id, String titulo) {
        Usuario u = new Usuario(1, "Carlos", "carlos@uce.edu.ec", "hash123", "ESTUDIANTE");
        Categoria c = new Categoria(1, "Robo", "Robos y hurtos");
        return new Incidente(id, "2026-11-10 08:30", "2026-11-10 09:00", "REPORTADO",
                titulo, "Se reporta un incidente", "ALTO", u, c, "Ingeniería y Ciencias Aplicadas");
    }

    @Test public void crudUsuarioEnSuClase() {
        Usuario a = new Usuario(1, "Carlos", "carlos@uce.edu.ec", "hash123", "ESTUDIANTE");
        Usuario b = new Usuario(2, "Andrea", "andrea@uce.edu.ec", "hash123", "ESTUDIANTE");
        assertTrue(Usuario.crear(a)); assertFalse(Usuario.crear(a)); assertTrue(Usuario.crear(b));
        assertEquals(2, Usuario.consultar().size()); assertSame(b, Usuario.consultar(1));
        assertSame(a, Usuario.buscarPorNombre("carlos"));
        Usuario editado = new Usuario(3, "Carlos", "carlos@uce.edu.ec", "hash123", "ESTUDIANTE");
        assertTrue(Usuario.editar(0, editado)); assertSame(editado, Usuario.consultar(0));
        assertTrue(Usuario.eliminar(1)); assertEquals(1, Usuario.cantidad());
    }

    @Test public void crudCategoriaEnSuClase() {
        Categoria a = new Categoria(1, "Robo", "Robos y hurtos");
        Categoria b = new Categoria(2, "Pelea", "Peleas entre estudiantes");
        assertTrue(Categoria.crear(a)); assertTrue(Categoria.crear(b));
        assertTrue(Categoria.validarDuplicado(a)); assertSame(b, Categoria.buscarPorNombre("pelea"));
        assertTrue(Categoria.editar(1, new Categoria(3, "Accidente", "Accidentes estudiantiles")));
        assertTrue(Categoria.eliminar(0)); assertEquals(1, Categoria.consultar().size());
    }

    @Test public void crudIncidenteEnSuClase() {
        Incidente a = incidente(1, "Robo de mochila"); Incidente b = incidente(2, "Caida en pasillo");
        assertTrue(Incidente.crear(a)); assertTrue(Incidente.crear(b));
        assertTrue(Incidente.validarDuplicado(a));
        assertSame(a, Incidente.buscarPorNombre("Robo de mochila"));
        assertTrue(Incidente.editar(1, incidente(3, "Accidente en aula")));
        assertTrue(Incidente.eliminar(0)); assertEquals(1, Incidente.cantidad());
    }

    @Test public void crudNotificacionEnSuClase() {
        Notificacion a = new Notificacion("N-1", "Aviso uno", "Mensaje de prueba", "carlos@uce.edu.ec", incidente(1, "Robo"));
        Notificacion b = new Notificacion("N-2", "Aviso dos", "Otro mensaje", "andrea@uce.edu.ec", incidente(2, "Caida"));
        assertTrue(Notificacion.crear(a)); assertTrue(Notificacion.crear(b));
        assertTrue(Notificacion.validarDuplicado(a)); assertSame(b, Notificacion.buscarPorNombre("aviso dos"));
        assertTrue(Notificacion.editar(0, new Notificacion("N-3", "Aviso tres", "Mensaje nuevo", "carlos@uce.edu.ec", incidente(3, "Robo"))));
        assertTrue(Notificacion.eliminar(1)); assertEquals(1, Notificacion.cantidad());
    }
}
