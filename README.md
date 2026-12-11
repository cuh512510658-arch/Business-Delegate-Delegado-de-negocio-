# Business Delegate – Tienda de refacciones para motocicletas

## Problema y caso de uso
La tienda necesita consultar la disponibilidad y el precio de una refacción. El cliente de la aplicación no debe conocer cómo se localiza, obtiene o invoca el servicio que consulta el inventario. Si la implementación cambia (por ejemplo, de un servicio remoto real a uno de pruebas), el código cliente debe seguir usando la misma operación.

El caso de uso permite consultar una refacción por su código. La ejecución de ejemplo consulta `BUJ-001` y obtiene su nombre, precio y existencia. También consulta `ERR-500` para demostrar un error controlado cuando el servicio simulado no está disponible.

## Patrón aplicado: Business Delegate
Business Delegate introduce un objeto intermediario entre el cliente y el servicio de negocio. El cliente llama a una operación sencilla del delegado; este obtiene/usa el servicio, adapta la solicitud al contrato común y traduce fallos técnicos a una respuesta de negocio comprensible.

### Roles en esta implementación
- **Cliente (`TiendaRefacciones`)**: solicita la consulta y muestra el resultado. Solo conoce `BusinessDelegate`.
- **Business Delegate (`DelegadoInventario`)**: oculta la localización/obtención del servicio, invoca el contrato y controla errores técnicos.
- **Contrato de negocio (`ServicioInventario`)**: interfaz común que define la operación `consultarRefaccion`.
- **Servicio de negocio (`ServicioInventarioRemoto`)**: implementación simulada localmente. Representa el servicio remoto sin utilizar red ni credenciales.
- **Excepción de servicio (`ServicioNoDisponibleException`)**: representa un fallo controlado de disponibilidad.

### Detalles técnicos ocultos para el cliente
El cliente no conoce la clase concreta del servicio, cómo se obtiene la instancia, qué implementación está activa, ni cómo se manejan excepciones técnicas. Tampoco necesita saber si la consulta procede de un servicio remoto real o de una implementación local de prueba: solo utiliza el contrato ofrecido por el delegado.

### Riesgo de concentrar demasiadas responsabilidades
Si el delegado acumula reglas de negocio, validaciones complejas, transformación de datos, seguridad, registro, reintentos y selección de múltiples servicios, puede convertirse en una clase demasiado grande y difícil de mantener. El delegado debe limitarse a coordinar el acceso y traducir los detalles de integración; las reglas de negocio deben permanecer en servicios especializados.

## Estructura de carpetas
```text
business_delegate_refacciones_motos/
├── src/main/java/mx/refacciones/
│   ├── Aplicacion.java
│   ├── cliente/
│   │   └── TiendaRefacciones.java
│   ├── delegado/
│   │   └── DelegadoInventario.java
│   ├── servicio/
│   │   ├── ServicioInventario.java
│   │   └── ServicioInventarioRemoto.java
│   ├── modelo/
│   │   └── Refaccion.java
│   └── excepcion/
│       └── ServicioNoDisponibleException.java
└── docs/
    ├── flujo_agentico.md
    ├── uml/
    │   ├── diagrama_clases.svg
    │   └── diagrama_secuencia.svg
    └── infografia_patron.pdf
```

## Requisitos
- JDK 17 o superior.
- No requiere Maven, Gradle, conexión a internet, red ni credenciales externas.

## Instrucciones para ejecutar
Desde la carpeta raíz del proyecto:

```bash
javac -encoding UTF-8 -d out $(find src/main/java -name "*.java")
java -cp out mx.refacciones.Aplicacion
```

En Windows PowerShell se puede compilar así:

```powershell
$archivos = Get-ChildItem -Recurse src/main/java -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d out $archivos
java -cp out mx.refacciones.Aplicacion
```

## Resultado esperado
La primera consulta debe mostrar la refacción `Bujía NGK`, su precio y existencia. La segunda debe mostrar un mensaje controlado indicando que el servicio de inventario no está disponible. El programa continúa ejecutándose y no expone al cliente una excepción técnica sin tratar.

## Publicación en Git y entrega en Classroom
1. Crea un repositorio en GitHub, GitLab o la plataforma solicitada.
2. Copia el contenido de esta carpeta al repositorio.
3. Realiza `git add .`, `git commit -m "Implementa Business Delegate"` y `git push`.
4. Copia la URL del repositorio publicado y entrégala en Classroom.

La URL debe ser la del repositorio creado por el estudiante; no se genera automáticamente desde este proyecto.
