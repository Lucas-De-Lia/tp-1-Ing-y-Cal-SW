# ToDo App - Sistema de Gestión de Tareas

## Propósito
Este proyecto es una aplicación simple de gestión de tareas (*ToDo App*), desarrollada para practicar **Gitflow** y control de versiones usando Git.  
Permite crear, modificar y eliminar tareas, sirviendo como ejemplo para aplicar flujos de ramas como `feature`, `release` y `hotfix`.

## Flujo de Gitflow aplicado
- `main`: código en producción
- `develop`: integración de nuevas funcionalidades
- `feature/...`: desarrollo de nuevas funcionalidades
- `release/...`: preparación de versiones para producción
- `hotfix/...`: corrección de errores críticos en producción

## Versiones
- Release 1.0.0: primera versión estable
- Release 1.1.0: incorpora nueva funcionalidad
- Hotfix 1.0.1: corrección de bug en producción
## Documentación con Git
Versionar la documentación del proyecto incluyendo:
- README.md con instrucciones y descripción del proyecto
- Archivos de ayuda, guías o diagramas
- Cambios históricos y justificación de cada modificación
Cada versión del README queda registrada en los commits, lo que permite ver la evolución de la documentación junto con el código.

## Pull Requests y revisión de cambios de colaboradores externos

Cuando un colaborador externo al equipo de trabajo realiza un cambio, necesitamos entender qué hizo antes de integrarlo al proyecto.  
Para ello, se suele utilizar una **Pull Request (PR)** en GitHub.

### Datos que le pediríamos al colaborador completar en la PR:
1. **Título descriptivo:** Breve resumen del cambio, por ejemplo: "Agregado de funcionalidad para marcar tareas como completadas".
2. **Descripción detallada:** Explicación del cambio, por qué se hizo y qué archivos/modificaciones incluye.
3. **Referencias a issues o tareas:** Si corresponde, vincular la PR a un issue existente.
4. **Instrucciones de prueba:** Cómo probar el cambio si es necesario.
5. **Impacto esperado:** Qué partes del sistema se ven afectadas y posibles efectos secundarios.

### Qué nos ofrece GitHub para ayudarnos:
- **Comparación de ramas:** GitHub muestra claramente los commits y los archivos modificados entre la rama origen y destino.
- **Comentarios en línea:** Se pueden hacer comentarios sobre líneas específicas del código.
- **Historial de commits:** Cada commit dentro de la PR tiene su mensaje y autor, lo que permite rastrear el cambio exacto.
- **Checks automáticos:** Integración con acciones de GitHub (tests, linters, compilación) para validar cambios antes de merge.
- **Opciones de merge:** Permite elegir cómo se integrará el cambio (`merge commit`, `squash`, `rebase`).

**Racional:**  
Con esta información podemos evaluar los cambios de forma segura, mantener la trazabilidad y asegurar que el código que llegue a producción (main) cumpla con los estándares del proyecto y no rompa funcionalidades existentes.
