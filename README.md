# Matching Game

Este proyecto es una implementación de un clásico juego de memoria (Matching Game) desarrollado en Java. El objetivo del jugador es encontrar todas las parejas de elementos iguales en el menor número de intentos posible.

## Descripción

El juego está diseñado con una lógica simple que lleva un registro del progreso del jugador, contando tanto los aciertos (parejas encontradas) como los errores (intentos fallidos). La partida finaliza cuando se han encontrado todas las parejas disponibles.

## Estructura y Clases del Proyecto

El código fuente está organizado en dos paquetes principales: `application.logic` para la lógica del juego y `test` para las pruebas.

### `Game.java`
- **Ubicación**: `src/application/logic/Game.java`
- **Propósito**: Es el cerebro del juego. Esta clase se encarga de gestionar el estado de la partida de principio a fin.
- **Funcionalidades**:
  - **`getMatches()` y `getErrors()`**: Devuelven el número actual de aciertos y errores.
  - **`addMatch()`**: Incrementa en uno el contador de aciertos.
  - **`addError()`**: Incrementa en uno el contador de errores.
  - **`isGameOver()`**: Devuelve `true` si se ha alcanzado el número máximo de aciertos (5), indicando que el juego ha terminado.

### `GameTest.java`
- **Ubicación**: `src/test/application/logic/GameTest.java`
- **Propósito**: Garantiza que la clase `Game` funcione correctamente. Utiliza el framework **JUnit 5** para realizar pruebas unitarias sobre la lógica del juego.
- **Pruebas implementadas**:
  - **`testInitialState()`**: Verifica que un juego nuevo siempre comience con **0 aciertos y 0 errores**.
  - **`testAddMatch()`**: Asegura que el contador de **aciertos** se incremente correctamente.
  - **`testAddError()`**: Comprueba que el contador de **errores** se incremente adecuadamente.
  - **`testIsGameOver()`**: Confirma que el juego finaliza solo cuando se alcanza el número máximo de aciertos.

## Cómo Ejecutar los Tests

Para verificar que todo funciona correctamente, puedes ejecutar las pruebas unitarias desde tu entorno de desarrollo (IDE).

1.  **Abre el proyecto** en tu IDE (como IntelliJ IDEA, Eclipse o VS Code con soporte para Java).
2.  **Navega al archivo** `GameTest.java` en el explorador de proyectos.
3.  **Haz clic derecho** sobre el nombre del archivo `GameTest.java` o dentro del editor de código.
4.  En el menú contextual, selecciona la opción **"Run 'GameTest'"** o similar.

El IDE compilará y ejecutará las pruebas. Verás una ventana de resultados que te mostrará si todas las pruebas pasaron (generalmente con una barra verde).

Este proyecto sirve como una base sólida y bien estructurada para un juego de memoria, que puede ser extendida fácilmente para añadir una interfaz gráfica, diferentes niveles de dificultad o nuevas funcionalidades.