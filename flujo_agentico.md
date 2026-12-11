# Flujo de trabajo asistido

## Objetivo
Diseñar, implementar y documentar un caso de uso del patrón Business Delegate para consultar el inventario de una tienda de refacciones para motocicletas, manteniendo al cliente separado de los detalles técnicos del servicio.

## Entradas
- Requerimiento académico y criterios de aceptación del patrón Business Delegate.
- Caso de uso: consultar disponibilidad y precio de una refacción mediante su código.
- Restricción: simular localmente el servicio; no utilizar red ni credenciales externas.
- Entorno objetivo: Java 17 o superior.

## Pasos realizados
1. Se identificaron los participantes: cliente, delegado, contrato del servicio, implementación de prueba y modelo de refacción.
2. Se definió `ServicioInventario` como contrato común para desacoplar al delegado de una implementación concreta.
3. Se implementó `ServicioInventarioRemoto` como simulación local con datos de prueba y una condición de fallo controlado.
4. Se creó `DelegadoInventario` para obtener la implementación, invocar el contrato y traducir la excepción técnica.
5. Se implementó `TiendaRefacciones`, que realiza la consulta exclusivamente a través del delegado.
6. Se agregó una aplicación de demostración con un caso exitoso y otro de servicio no disponible.
7. Se elaboraron el README, los diagramas UML en SVG y la infografía del patrón.

## Agentes o herramientas utilizadas
- Asistente de IA: apoyo para estructurar el diseño, generar un primer borrador de código y documentación.
- Java / JDK: lenguaje y compilador para implementar y ejecutar el caso.
- Editor de texto o IDE: revisión de archivos y organización del proyecto.
- PlantUML conceptual / diagramación SVG: representación de clases y secuencia.
- Matplotlib: composición de la infografía PDF.

## Archivos generados
- Código Java bajo `src/main/java/mx/refacciones/`.
- `README.md`: explicación, requisitos e instrucciones.
- `docs/uml/diagrama_clases.svg`.
- `docs/uml/diagrama_secuencia.svg`.
- `docs/infografia_patron.pdf`.

## Validación humana pendiente
La persona estudiante debe:
1. Compilar y ejecutar el programa con JDK 17 o superior.
2. Confirmar que la consulta `BUJ-001` devuelve Bujía NGK, precio y existencias.
3. Confirmar que `ERR-500` presenta el mensaje de servicio no disponible y que el programa termina normalmente.
4. Revisar que el cliente solo dependa de `DelegadoInventario`.
5. Abrir los SVG y el PDF para comprobar que se visualizan correctamente.
6. Ajustar nombres, presentación o datos de prueba si el equipo lo requiere.
7. Publicar el proyecto en un repositorio Git y verificar que la URL entregada en Classroom sea accesible.

## Alcance y transparencia
La implementación es una simulación local. No se conectó a un servicio real ni se verificaron credenciales, endpoints o disponibilidad de infraestructura externa. La validación final de ejecución y publicación corresponde al equipo.
