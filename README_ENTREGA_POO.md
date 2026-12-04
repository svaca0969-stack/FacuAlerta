# FacuAlerta – ajustes para la entrega de POO

## Herencia
`Estudiante`, `Trabajador`, `GestorDeRiesgo` y `Moderador` heredan de `Usuario`.
Los atributos se mantienen `private` y se accede a ellos mediante getters/setters.
Los constructores de las clases hijas invocan `super(...)`.

## toString, equals y hashCode
Las clases del modelo implementan `toString()`, `equals(Object)` y `hashCode()`.
`equals` usa `instanceof` y casting. La igualdad se define por el identificador de cada entidad
(en las clases hijas se consideran el id heredado y el id específico).

## Relaciones
- Asociación: `Incidente` mantiene referencias a `Usuario` y `Categoria`.
- Uno a muchos: `Incidente` contiene evidencias; se conserva la lista para compatibilidad
  y se añaden `getEvidenciasComoArreglo()` y `setEvidencias(Evidencia[])`.
- Asociación uno a uno: `Notificacion` mantiene una referencia a `Incidente`.
- Composición: las evidencias se gestionan desde el incidente como parte de su registro.

## CRUD
Cada clase de entidad (`Usuario`, `Categoria`, `Incidente` y `Notificacion`) contiene su propio CRUD mediante un arreglo redimensionable. Los métodos `crear`, `validarDuplicado`, `consultar`, `buscarPorNombre`, `editar` y `eliminar` están definidos dentro de la clase correspondiente. Se utilizan ciclos `for-each` para recorrer colecciones cuando no se necesita modificar por índice; las operaciones que requieren una posición conservan ciclos indexados.

## Nota sobre constructores
Los constructores sin argumentos inicializan atributos con valores predeterminados.
Los constructores con argumentos asignan los valores recibidos y los constructores de las
subclases llaman a `super(...)`.

## Actualización final (rúbrica)
- Herencia: atributos de `Usuario` ahora `protected`; hijas con `super()` / `this()`, `toString` sobreescrito, `equals` (instanceof + casting) y `hashCode`.
- Uno a muchos con **arreglo de objetos**: `Incidente.evidencias` es `Evidencia[]` (composición), con getters/setters, `agregarEvidencia(Object|Evidencia)`, `buscarEvidencia(Evidencia|int)`, `eliminarEvidencia(Evidencia)` y `validarDuplicadoEvidencia(Object)`.
- Uno a uno con un objeto: `Notificacion` → `Incidente`.
- Asociación (`Incidente`–`Categoria`), agregación (`Incidente`–`Usuario`), composición (`Incidente`–`Evidencia`). Ver `docs/diagrama_clases.puml`.
- CRUD: El CRUD está implementado en las clases de modelo, no en una clase repositorio separada. Cada clase administra su propio arreglo de objetos y evita duplicados con `validarDuplicado(Object)`. En `Incidente`, este método valida incidentes y `validarDuplicadoEvidencia(Object)` valida las evidencias asociadas. El CRUD permite consultar, buscar por posición y nombre, editar por posición y eliminar por posición redimensionando el arreglo. `SubMenu` utiliza estos métodos.
- Menús: añadidas opciones **Listar** (incidentes, usuarios, categorías, facultades, recomendaciones, notificaciones) y **Editar categoría**.
- Tests: Pruebas JUnit 4 para las entidades, relaciones y operaciones CRUD.

## Ejecución

Requiere JDK 21 y Maven. Desde la carpeta del proyecto:

```bash
mvn test
mvn package
```

Para ejecutar desde IntelliJ, abre la carpeta que contiene `pom.xml` como proyecto Maven y ejecuta `uce.edu.ec.dominio.FacuAlerta`.
