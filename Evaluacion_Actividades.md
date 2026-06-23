# Evaluación de Actividades Prácticas: Estructuras de Datos

Estudiante evaluado: **juan4298jose**

A continuación se presenta la evaluación de los 8 repositorios entregados correspondientes a las actividades prácticas, con base en los criterios de aceptación descritos en el documento PDF "Taller_1_ESTRUCTURAS DE DATOS_IS0288_210.pdf". Cada repositorio fue evaluado y compilado para verificar la correcta implementación. La calificación final para cada actividad está dada en una escala de 10 a 50 puntos.

---

## Resumen de Calificaciones

| Actividad | Repositorio | Compilación | Calificación |
|---|---|---|:---:|
| **Actividad 1** | `IS0288_210_202610018615_ACT_1_Punto_1` | ❌ Fallida | **27 / 50** |
| **Actividad 2** | `IS0288_210_202610018615_ACT_1_Punto_2` | ✅ Exitosa | **50 / 50** |
| **Actividad 3** | `IS0288_210_202610018615_ACT_1_Punto_3` | ✅ Exitosa | **43 / 50** |
| **Actividad 4** | `IS0288_210_202610018615_ACT_1_Punto_4` | ✅ Exitosa | **50 / 50** |
| **Actividad 5** | `IS0288_210_202610018615_ACT_1_Punto_5` | ✅ Exitosa | **45 / 50** |
| **Actividad 6** | `IS0288_210_202610018615_ACT_1_Punto_6` | ✅ Exitosa | **35 / 50** |
| **Actividad 7** | `IS0288_210_202610018615_ACT_1_Punto_7` | ❌ Fallida | **35 / 50** |
| **Actividad 8** | `IS0288_210_202610018615_ACT_1_Punto_8` | ✅ Exitosa | **50 / 50** |

335÷9 = 37,22

---

## Detalle de Evaluación por Actividad

### Actividad 1: Diseño Conceptual (TADs)
* **Abstracción (40%):** Correcto uso de `interface` (`IplayList`) y ausencia de lógica de implementación. **(20/20 pts)**
* **Completitud (30%):** Define las firmas, pero existen errores de sintaxis severos (ej. `Cancion` vs `cancion`) y el compilador no puede encontrar los métodos ni la clase principal. **(7/15 pts)**
* **Clasificación (30%):** Ausencia de comentarios `Javadoc` que documenten e identifiquen si es estructura lineal. **(0/15 pts)**
* **Estado de Compilación:** Fallida (6 errores).
* **Calificación Total:** **27 / 50**

### Actividad 2: Monitoreo Climático (Arreglos Estáticos)
* **Uso de Índices (40%):** Maneja correctamente los índices con el ciclo `for` desde 0 a `length`. **(20/20 pts)**
* **Delimitación (30%):** Atrapa la excepción `ArrayIndexOutOfBoundsException` correctamente utilizando un bloque try-catch e imprime el aviso de "tamaño fijo". **(15/15 pts)**
* **Eficiencia (30%):** Accede directamente a `temperaturas[12]` simulando tiempo de acceso O(1). **(15/15 pts)**
* **Estado de Compilación:** Exitosa.
* **Calificación Total:** **50 / 50**

### Actividad 3: Sistema Bancario Legacy (Clase Vector)
* **Justificación (50%):** Argumenta correctamente en los comentarios el uso de `Vector` al explicar que utiliza `synchronized` y que por ende es Thread-Safe. **(25/25 pts)**
* **Análisis de Costo (25%):** Menciona en comentarios que puede ser más lento debido al bloqueo, pero **faltó implementar la comparativa** (método con inserción de 1 millón de elementos vs ArrayList). **(6/12.5 pts)**
* **Operatividad (25%):** Implementa `Vector<String>` correctamente con sus respectivas 5 transacciones agregadas. **(12/12.5 pts)**
* **Estado de Compilación:** Exitosa.
* **Calificación Total:** **43 / 50**

### Actividad 4: Validador de Documentos (Strings e Inmutabilidad)
* **Manipulación (40%):** Usa correctamente los métodos encadenados de la clase String (`trim()`, `toUpperCase()`, `substring()`). **(20/20 pts)**
* **Concepto (40%):** Explica y demuestra inmutabilidad imprimiendo el Hash (`System.identityHashCode`) tanto de la cadena sucia como de la cadena limpia. **(20/20 pts)**
* **Eficiencia (20%):** Utiliza `StringBuilder` e implementa su método `.reverse()` adecuadamente para inversión. **(10/10 pts)**
* **Estado de Compilación:** Exitosa.
* **Calificación Total:** **50 / 50**

### Actividad 5: Reserva de Cine (Matrices)
* **Modelado (30%):** Inicializa la matriz primitiva, pero la define por defecto como `15x15` a través de los constructores en el método main, en lugar del requerimiento explícito del PDF `[8][10]`. **(10/15 pts)**
* **Recorrido (40%):** Implementa bucles anidados `for` de manera correcta sin provocar errores _Out of Bounds_. **(20/20 pts)**
* **Lógica (30%):** Valida exitosamente el estado del asiento consultando el valor `1` antes de confirmar una reserva. **(15/15 pts)**
* **Estado de Compilación:** Exitosa.
* **Calificación Total:** **45 / 50**

### Actividad 6: Carrito de Compras Dinámico (ArrayList)
* **Dinamismo (40%):** Instancia y usa adecuadamente la lista dinámica `ArrayList<Producto>`. **(20/20 pts)**
* **Operaciones (30%):** Implementó métodos de `.add()` y `.remove()`, sin embargo, omitió usar y validar con el método `.contains()` antes de agregar un producto al carrito. **(10/15 pts)**
* **Teoría (30%):** Faltan los comentarios teóricos que explican el redimensionamiento del `ArrayList` (capacidad vs tamaño). **(5/15 pts)**
* **Estado de Compilación:** Exitosa.
* **Calificación Total:** **35 / 50**

### Actividad 7: Historial de Navegador (Stack / Pila)
* **Lógica LIFO (50%):** Demuestra el comportamiento mediante inserción de URL y retroceso para la última página. **(25/25 pts)**
* **API Stack (30%):** Hace uso correspondiente de `push()`, `peek()` y `pop()`. **(10/15 pts)**
* **Robustez (20%):** Tiene error de sintaxis que impide la compilación debido a un error de escritura de variables (`pilaVcia`). Adicionalmente no atrapó los posibles errores por medio de validaciones ni excepciones antes de llamar a `pop()`. **(0/10 pts)**
* **Estado de Compilación:** Fallida (Variable no encontrada).
* **Calificación Total:** **35 / 50**

### Actividad 8: Sistema de Tickets de Soporte (Queue / Cola)
* **Lógica FIFO (50%):** Garantiza y ejecuta el orden estricto de llegada mediante una Cola. **(25/25 pts)**
* **Implementación (30%):** Instancia correcta de la interfaz `Queue<String>` haciendo uso de `LinkedList<>`. **(15/15 pts)**
* **Manejo de Vacío (20%):** Usa acertadamente el método `.poll()` y gestiona la respuesta null usando condicionales para evitar excepciones en una cola vacía. **(10/10 pts)**
* **Estado de Compilación:** Exitosa.
* **Calificación Total:** **50 / 50**
