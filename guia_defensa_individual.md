# Guía de Defensa Individual · Bloque 8: Sobrecarga

**Pareja:** Manuel Alonso Bono Torres y Marcos Carmona Cáceres (1º DAM)

> [!IMPORTANT]
> **Por qué esto es lo más importante de toda la nota:**  
> La defensa vale el **60 % individual** (4 minutos por persona, sin mirar papeles). Si la defensa no llega a **5**, el trabajo está suspenso aunque el vídeo y la actividad tengan un 10. Además, la nota final tiene un tope de **`D + 1`**.

En la defensa individual el profesor evalúa tres cosas:
1. Explicar **vuestra actividad** (por qué cada respuesta es esa y no otra).
2. Responder a **variaciones** del tipo *«¿y si cambiamos esto?»* (sobre la actividad o sobre `EntradaCine.java`).
3. Predecir en la **pizarra** la salida de un código corto de vuestro bloque que trae el profesor.

---

## Bloque A · Cómo explicar de memoria vuestra actividad y `EntradaCine` (en 60 s cada uno)

### 1. Reto 1 (`ActividadReto1.java`)
- **Código:** `mostrar(double x)` e `mostrar(int a, int b)` — llamadas `mostrar(4);` y `mostrar(4, 2);`.
- **Explicación corta:**
  > *«Imprime `D:4.0` y luego `I:6`. En `mostrar(4)` no hay versión con `int`, así que Java convierte automáticamente el `4` a `double` (`4.0`) y llama a `mostrar(double)`. En `mostrar(4, 2)` hay coincidencia exacta con `(int, int)`, suma `4 + 2 = 6` por los paréntesis e imprime `I:6`.»*

### 2. Reto 2 (`ActividadReto2Error.java`)
- **Código:** `static int calcular(int n)` y `static double calcular(int n)`.
- **Explicación corta:**
  > *«No compila porque ambos métodos tienen el mismo nombre `calcular` y la misma lista de parámetros `(int)`. En Java el tipo de retorno no sirve para sobrecargar; si llamáramos `calcular(3);` sin usar el valor devuelto, el compilador no sabría cuál elegir. Da error de método ya definido (`method calcular(int) is already defined`).»*

### 3. Reto 3 (`ActividadReto3.java`)
- **Código:** `System.out.println("Nota: " + 4 + 3);` y `System.out.println(4 + 3 + " puntos");`.
- **Explicación corta:**
  > *«Imprime `Nota: 43` y `7 puntos`. El operador `+` evalúa de izquierda a derecha: en la primera línea `"Nota: " + 4` convierte el resultado en `String` (`"Nota: 4"`), y al juntar `3` vuelve a concatenar (`"Nota: 43"`). En la segunda línea empieza con dos `int`, así que suma `4 + 3 = 7` primero y luego junta `" puntos"`.»*

### 4. Ejemplo del vídeo (`EntradaCine.java`)
- **Qué tenéis que saber decir sin leer:**
  - Tiene 3 versiones de `precio`: `(int)`, `(int, double)` y `(String, int)`.
  - La 2.ª llama internamente a la 1.ª (`precio(uds) - dto`) para reutilizar código.
  - **Pregunta trampa muy probable:** *«¿Por qué la 3.ª versión devuelve `String` y las otras `double` si dijisteis que el retorno no cuenta?»*  
    **Respuesta:** *«Porque sí cambian los parámetros (`(String, int)` es distinto de `(int)` y de `(int, double)`). Si dos métodos ya se diferencian en los parámetros, entonces sí pueden devolver el mismo tipo o tipos distintos.»*
  - Salida exacta: `16.0`, `12.5` y `VIP: 12.0 EUR`.

---

## Bloque B · 10 variaciones tipo «¿y si cambiamos esto?»

*(Todas verificadas con JDK 21.)*

1. **En `ActividadReto1`, ¿y si añadimos `static void mostrar(int x) { System.out.println("INT:" + x); }`?**  
   - **Respuesta:** `mostrar(4);` deja de imprimir `D:4.0` y pasa a imprimir `INT:4`, porque Java siempre prefiere la **coincidencia exacta** antes que convertir a `double`.

2. **En `ActividadReto1`, ¿y si llamamos `mostrar(4.5);` (sin añadir nada)?**  
   - **Respuesta:** Encaja exacta con `mostrar(double x)` e imprime `D:4.5`.

3. **En `ActividadReto1`, ¿y si quitamos `mostrar(double x)`, dejamos solo `mostrar(int x)` y llamamos `mostrar(4.5);`?**  
   - **Respuesta:** **NO compila.** Java no pasa automáticamente un `double` a `int` porque se perderían los decimales (`possible lossy conversion from double to int`).

4. **En `ActividadReto1`, ¿y si quitamos los paréntesis en `System.out.println("I:" + a + b);` al llamar `mostrar(4, 2)`?**  
   - **Respuesta:** Imprime `I:42` en vez de `I:6`, porque `"I:" + 4` pasa a `String` `"I:4"` y luego junta `2`.

5. **En `ActividadReto2Error`, ¿y si cambiamos el nombre del parámetro en el segundo método a `static double calcular(int m)`?**  
   - **Respuesta:** Sigue sin compilar con el mismo error (`method calcular(int) is already defined`). El nombre del parámetro no diferencia métodos.

6. **En `ActividadReto2Error`, ¿y si cambiamos el segundo parámetro a `static double calcular(double n)`?**  
   - **Respuesta:** Entonces **SÍ compila** (distinto tipo de parámetro). Con `calcular(3)` elegiría la exacta `calcular(int)` e imprimiría `6`. Con `calcular(3.0)` elegiría `calcular(double)` e imprimiría `7.5`.

7. **En `ActividadReto2Error`, ¿y si uno es `public static int calcular(int n)` y el otro `private static int calcular(int n)`?**  
   - **Respuesta:** Tampoco compila. Cambiar solo `public`, `private` o `static` tampoco sirve para sobrecargar.

8. **En `ActividadReto3`, ¿y si escribimos `System.out.println("Nota: " + (4 + 3));`?**  
   - **Respuesta:** Los paréntesis se hacen primero (`7`), y luego se junta el texto: imprime `Nota: 7`.

9. **En `EntradaCine`, ¿y si llamamos `precio(2, 3)` (dos enteros)?**  
   - **Respuesta:** Compila e imprime `13.0`. El `2` encaja con `int uds` y el `3` pasa automáticamente de `int` a `double` (`3.0`), llamando a `precio(int, double)`.

10. **En `EntradaCine`, ¿y si añadimos `static String precio(int uds, String bono)`?**  
    - **Respuesta:** **SÍ compila y es válida**, porque `(int, String)` tiene distinto orden de tipos que `(String, int)` y distinto número de parámetros que `(int)`.

---

## Bloque C · Ejercicios trampa tipo pizarra del profesor

Leed primero solo el código, decid la respuesta en voz alta (como en la pizarra) y luego comprobad la solución verificada en JDK 21.

### Nivel 1 · 5 ejercicios básicos (lo más probable que caiga en la pizarra)

**Básico 1 (Coincidencia exacta vs conversión `int → double`)**
```java
static void f(int x)    { System.out.println("int:" + x); }
static void f(double x) { System.out.println("double:" + x); }
// main:
f(5);
f(5.0);
```

**Básico 2 (`+` con paréntesis en medio)**
```java
System.out.println("Res=" + (2 + 3) + 4);
System.out.println(2 + 3 + "Res" + 4 + 5);
```

**Básico 3 (Pasar `double` a un método que solo acepta `int`)**
```java
static void h(int x) { System.out.println(x); }
// main:
h(4.5);
```

**Básico 4 (Mismo tipo, distinto nombre de parámetro)**
```java
static int doble(int a) { return a * 2; }
static int doble(int b) { return b * 3; }
// main:
System.out.println(doble(2));
```

**Básico 5 (Sobrecarga válida cambiando orden y número)**
```java
static void ficha(String nom, int edad) { System.out.println(nom + "-" + edad); }
static void ficha(int edad, String nom) { System.out.println(edad + "-" + nom); }
// main:
ficha("Ana", 19);
ficha(20, "Luis");
```

---

### Nivel 2 · 3 ejercicios extra (por si el profesor intenta pillaros con casos raros)

**Extra 1 (`char` con `+` y con `String`)**
```java
System.out.println('A' + 1);
System.out.println("A" + 1);
System.out.println('A' + 1 + "!");
```

**Extra 2 (Un `char` llamando a un método sobrecargado con `int` y `double`)**
```java
static void f(int x)    { System.out.println("int:" + x); }
static void f(double x) { System.out.println("double:" + x); }
// main:
f('a');
```

**Extra 3 (Ambigüedad: empate entre dos versiones)**
```java
static void mix(int a, double b) { System.out.println("1"); }
static void mix(double a, int b) { System.out.println("2"); }
// main:
mix(4, 5);
```

---

### Soluciones verificadas (JDK 21)

#### Soluciones Nivel 1 (Básicos)
1. **Básico 1:**
   ```text
   int:5
   double:5.0
   ```
   **Por qué:** `5` es `int` (coincidencia exacta con `f(int)`), `5.0` es `double` (coincidencia exacta con `f(double)`).

2. **Básico 2:**
   ```text
   Res=54
   5Res45
   ```
   **Por qué:** En la 1.ª línea, `(2 + 3)` se suma primero (`5`), luego `"Res=" + 5` → `"Res=5"`, y `"Res=5" + 4` → `"Res=54"`. En la 2.ª, `2 + 3` suma (`5`), luego junta `"Res"`, luego `"4"`, luego `"5"`.

3. **Básico 3:** **NO compila.**  
   **Por qué:** `4.5` es `double` y no hay ningún `h(double)`. Java no convierte automáticamente `double` a `int` porque perdería los decimales (`possible lossy conversion from double to int`).

4. **Básico 4:** **NO compila.**  
   **Por qué:** Cambiar solo el nombre del parámetro (`a` por `b`) no crea sobrecarga (`method doble(int) is already defined`).

5. **Básico 5:**
   ```text
   Ana-19
   20-Luis
   ```
   **Por qué:** Cambiar el orden de tipos distintos `(String, int)` frente a `(int, String)` sí es sobrecarga válida.

#### Soluciones Nivel 2 (Extra)
1. **Extra 1:**
   ```text
   66
   A1
   66!
   ```
   **Por qué:** `'A'` con comillas simples es `char` (código numérico `65`). `'A' + 1` suma `65 + 1 = 66`. `"A"` con comillas dobles es `String`, así que `"A" + 1` junta texto (`"A1"`). En la 3.ª, primero suma `'A' + 1 = 66` y luego junta `"!"` → `66!`.

2. **Extra 2:**
   ```text
   int:97
   ```
   **Por qué:** `'a'` es `char` (vale `97`). Como `int` está más cerca de `char` que `double`, Java elige `f(int)` y muestra `int:97`.

3. **Extra 3:** **NO compila.**  
   **Por qué:** Ambos argumentos (`4`, `5`) son `int`. Para la 1.ª versión Java tendría que convertir el `5` a `double`, y para la 2.ª tendría que convertir el `4` a `double`. Ninguna es mejor que la otra, hay empate y da error de llamada ambigua (`reference to mix is ambiguous`).
