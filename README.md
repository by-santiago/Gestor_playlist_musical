# Gestor de playlist musical (lista enlazada simple)

Tarea 2 – Estructura de datos. Aplicación de consola en Java que simula una lista de reproducción
usando una **lista enlazada simple** con referencias explícitas a **cabeza** y **cola**.

## Estructura

| Archivo | Descripción |
|---------|-------------|
| `src/Cancion.java` | Objeto con `id`, `titulo`, `artista`, `duracionSegundos` |
| `src/Nodo.java` | Nodo de la lista (`Cancion dato`, `Nodo siguiente`) |
| `src/ListaReproduccion.java` | Lista enlazada: inserción, búsqueda, eliminación y simulación |
| `src/Main.java` | Menú interactivo de consola |
| `src/PruebasListaReproduccion.java` | Programa de casos de prueba (acción / esperado / obtenido) |
| `docs/salida_menu.txt` | Salida real de la consola: sesión del menú interactivo |
| `docs/salida_pruebas.txt` | Salida real de la consola: ejecución de `PruebasListaReproduccion` |

## Funcionalidades

- **Inserción:** al inicio ("Reproducir siguiente"), al final ("Agregar a la cola"), en una posición y después de una canción (por id).
- **Búsqueda:** por título o artista (sin distinguir mayúsculas), mostrando la posición.
- **Eliminación:** por id o por título, considerando lista vacía, único elemento, cabeza, cola e intermedio.
- **Simulación:** avanzar a la siguiente canción, reiniciar y mostrar la duración total acumulada.

Los ids son únicos: una canción con un id repetido se rechaza.

## Cómo ejecutar

Requiere JDK 11 o superior.

```
cd src
javac *.java
java Main                      # menú interactivo
java PruebasListaReproduccion  # casos de prueba
```

En IntelliJ IDEA: abrir la carpeta como proyecto y ejecutar el `main` de la clase deseada.

## Casos de prueba documentados

La evidencia es la salida real de la consola, guardada en la carpeta `docs/`. Ambas pruebas usan una
playlist de salsa clásica.

### 1. Sesión del menú interactivo – [`docs/salida_menu.txt`](docs/salida_menu.txt)

| # | Acción en el menú | Resultado obtenido |
|---|-------------------|--------------------|
| 1 | Opción 2 (agregar al final): *Pedro Navaja*, Ruben Blades, 420 s | `Operación realizada.` |
| 2 | Opción 2: *La vida es un Carnaval*, Celia Cruz, 240 s | `Operación realizada.` |
| 3 | Opción 1 (al inicio): *El Cantante*, Hector Lavoe, 540 s | `Operación realizada.` |
| 4 | Opción 10 (mostrar lista) | El Cantante `[CABEZA]`, Pedro Navaja, La vida es un Carnaval `[COLA]`; 3 canciones, 20:00 |
| 5 | Opción 3 (en posición 2): *Quimbara*, Celia Cruz, 200 s | `Operación realizada.` |
| 6 | Opción 4 (después del id 2, la cola): *Periodico de ayer*, Hector Lavoe, 300 s | `Operación realizada.` |
| 7 | Opción 4 (después del id 3, la cabeza): *Aguanile*, Marc Antony, 360 s | `Operación realizada.` |
| 8 | Opción 10 | El Cantante `[CABEZA]`, Aguanile, Quimbara, Pedro Navaja, La vida es un Carnaval, Periodico de ayer `[COLA]`; 6 canciones, 34:20 |
| 9 | Opción 5 (buscar por título): `carnaval` | `Posición 5: La vida es un Carnaval` |
| 10 | Opción 11 (reiniciar reproducción) | `Reproducción reiniciada.` |
| 11 | Opción 9 (avanzar) | `Ahora suena: Aguanile` |
| 12 | Opción 9 (avanzar) | `Ahora suena: Quimbara` |
| 13 | Opción 10 | El marcador ▶ queda en la posición 3 (Quimbara) |

### 2. Casos de prueba automatizados – [`docs/salida_pruebas.txt`](docs/salida_pruebas.txt)

Cada caso imprime la acción, el resultado esperado, el obtenido y el veredicto.
**Resumen: 31 casos, 31 pasadas, 0 falladas.**

| Bloque | Casos | Qué se verifica |
|--------|-------|-----------------|
| Lista vacía | 1–3 | `eliminarPorId` y `avanzar` devuelven `null`; duración 0:00 |
| Inserción | 4–10 | Primer elemento (cabeza = cola), final, inicio, posición intermedia, después de la cola (la cola se actualiza) y después de la cabeza |
| Validaciones | 11–13 | Id repetido, posición inválida (0 y 99) y referencia inexistente se rechazan (`false`) |
| Búsqueda | 14–16 | Por artista (posiciones 1, 2 y 6), por título en minúsculas (posición 5) y sin resultados |
| Duración y simulación | 17–22 | Duración total 34:20; avanzar; llegar a la última; avanzar al final devuelve `null`; reiniciar |
| Eliminación | 23–30 | Cabeza (la reproducción pasa a la siguiente), cola (se actualiza), intermedio por título, id inexistente, único elemento (cabeza y cola en `null`) |
| Reutilización | 31 | La lista vuelve a funcionar después de vaciarse |

## Casos posibles (no incluidos en la evidencia)

Quedan como posibles pruebas adicionales, porque no aparecen en ninguna de las dos salidas:

- Operar la eliminación, la búsqueda por artista y las validaciones desde el menú interactivo (en la evidencia se probaron mediante `PruebasListaReproduccion`).
- Entradas inválidas en el menú (texto en lugar de número u opción inexistente).
- Inserción en las posiciones límite 1 y tamaño + 1 usando la opción de posición.
- Eliminar por título sin coincidencia y búsqueda por artista sin resultados.

## Autor

Ricardo Santiago Martinez– Materia: Estructura de Datos – 08-12-2026
