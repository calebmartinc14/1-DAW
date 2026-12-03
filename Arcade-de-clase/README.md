# Arcade de clase

Una web estática con **Buscaminas, Snake y 2048**. No requiere servidor, cuentas, paquetes ni conexión a Internet.

## Abrir

Descomprime el proyecto y abre `index.html` en tu navegador. Elige un juego desde la portada o cambia con el menú superior.

## Estructura

- `index.html`: portada y navegación entre juegos.
- `games/buscaminas.html`: Buscaminas con tres dificultades.
- `games/snake.html`: Snake con animación por `requestAnimationFrame`.
- `games/2048.html`: puzzle 2048 con teclado y gestos táctiles.

Los récords se guardan en el navegador mediante `localStorage`. Todo el proyecto es estático y se puede alojar en un servicio de hosting para sitios HTML.
