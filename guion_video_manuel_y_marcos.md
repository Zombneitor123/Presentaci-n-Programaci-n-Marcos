# Guion del vídeo (8–10 minutos) · Bloque 8: Sobrecarga

**Pareja:** Manuel Alonso Bono Torres y Marcos Carmona Cáceres (1º DAM)  
**Duración objetivo:** **~9:00 minutos** (dentro del rango obligatorio de **8 a 10 minutos**, con **10 diapositivas**).  
**Reparto 50 / 50:**
- **Manuel:** Diapositivas **1 a 5** (~4:30 min)
- **Marcos:** Diapositivas **6 a 10** (~4:30 min)

> [!IMPORTANT]
> **Reglas obligatorias del vídeo:**
> 1. **Voz propia:** prohibido usar voz sintética o leída por una IA.
> 2. **Decir el nombre:** al empezar vuestra parte, decid claramente quién habla (*"Hola, soy Manuel..."* / *"Hola, soy Marcos..."*).
> 3. **Entrega:** archivo `.mp4` (HD 720p). Si por tamaño no subiera a Canvas, subirlo a OneDrive de MEDAC, compartirlo con el profesor y pegar el enlace en la página 1 del PDF de la actividad.

---

## Parte 1 · Manuel (Diapositivas 1 a 5 · ~4:30 min)

### Diapositiva 1 · Portada (`0:00 – 0:30` · 30 s)
> *«Hola, soy Manuel Alonso Bono Torres, y junto con mi compañero Marcos Carmona Cáceres vamos a explicar el Bloque 8 de Programación: la sobrecarga de métodos en Java y el operador `+`.  
> Nos hemos repartido la presentación a partes iguales: yo me encargaré de las cinco primeras diapositivas —qué es, para qué sirve, las tres formas válidas y la traza de nuestro ejemplo propio— y a continuación Marcos explicará cómo elige Java cada versión, qué NO es sobrecarga, el `+` con `String` y las herramientas usadas.»*

### Diapositiva 2 · ¿Qué es la sobrecarga y para qué sirve? (`0:30 – 1:25` · 55 s)
> *«Empezamos por la idea básica. ¿Qué es sobrecargar un método? De forma sencilla, es poder declarar varios métodos con el mismo nombre dentro de la misma clase, pero cambiando su lista de parámetros.  
> ¿Para qué sirve? Imagina que estás programando la taquilla de un cine y quieres calcular el precio de unas entradas. Sin sobrecarga, tendrías que inventarte nombres artificiales como `precio1`, `precio2` o `precioConBono`. Con sobrecarga, todos se llaman `precio`, porque todos hacen la misma tarea pero con datos de entrada distintos.  
> De hecho, ya usamos la sobrecarga todos los días sin darnos cuenta: cuando escribimos `System.out.println(42)`, `println(3.14)`, `println("Hola")` o `println()` vacío, estamos llamando a distintas versiones de `println` que ya incluye Java. Así el código queda más limpio, más fácil de leer y una versión puede incluso llamar a otra más simple para no repetir fórmulas.»*

### Diapositiva 3 · Las 3 formas válidas de sobrecargar (`1:25 – 2:20` · 55 s)
> *«Para que Java acepte varios métodos con el mismo nombre, tiene que cambiar la lista de parámetros en al menos uno de estos tres aspectos:  
> El primero es cambiar el **número** de parámetros: por ejemplo, `precio(int u)` recibe un dato, mientras que `precio(int u, double d)` recibe dos.  
> El segundo es cambiar el **tipo** de los parámetros: por ejemplo, `ver(int n)` frente a `ver(String t)`. Ambas tienen un parámetro, pero el tipo es distinto.  
> El tercero es cambiar el **orden** cuando los tipos son diferentes: por ejemplo, `dar(String s, int n)` frente a `dar(int n, String s)`.  
> Ojo a un detalle importante: cambiar solo el nombre de la variable del parámetro, por ejemplo pasar de `(int a)` a `(int b)`, no es sobrecarga, porque el tipo sigue siendo `(int)`.»*

### Diapositiva 4 · Ejemplo propio: `EntradaCine.java` (`2:20 – 3:25` · 65 s)
> *«Aquí tenemos nuestro ejemplo propio de 14 líneas, `EntradaCine.java`, que hemos compilado y probado en Java.  
> Fijaos en que la clase define tres versiones del método `precio`:  
> - En la línea 2, `precio(int uds)` calcula la tarifa normal multiplicando las unidades por 8 euros y devuelve un `double`.  
> - En las líneas 3 a 5, `precio(int uds, double dto)` tiene dos parámetros y reutiliza a la primera versión: llama a `precio(uds)` y le resta el descuento. Así no repetimos la fórmula de multiplicar por 8.  
> - En las líneas 6 a 8, `precio(String bono, int uds)` cambia el tipo y el orden de los parámetros y devuelve un `String` ya formateado con la tarifa de bono a 6 euros.  
> Fijaos en un detalle muy importante por si lo preguntan: esta tercera versión devuelve `String` y las otras `double`, pero la sobrecarga **no** es válida por cambiar el retorno, sino porque la lista de parámetros `(String, int)` es distinta de `(int)` y de `(int, double)`.»*

### Diapositiva 5 · Traza paso a paso de `EntradaCine` (`3:25 – 4:30` · 65 s)
> *«Vamos a seguir la traza exacta de ejecución desde la línea 10 del `main`:  
> 1. En la línea 10 llamamos a `precio(2)`. Como `2` es un `int`, Java entra en la línea 2 (`precio(int)`), multiplica `2 * 8.0`, devuelve `16.0` e imprime `16.0`.  
> 2. En la línea 11 llamamos a `precio(2, 3.5)`. Encaja con `(int, double)` en la línea 3. Dentro, en la línea 4 un método llama a otro: llama internamente a `precio(2)`, que va a la línea 2, calcula `16.0`, vuelve a la línea 4, resta `3.5` y devuelve `12.5` al `main`. Se imprime `12.5`.  
> 3. Por último, en la línea 12 llamamos a `precio("VIP", 2)`. Encaja con `(String, int)` en la línea 6, calcula `2 * 6.0 = 12.0`, junta el texto y devuelve `"VIP: 12.0 EUR"`, que se imprime en la tercera línea de la consola.  
> Con esto termino mi parte y doy paso a Marcos.»*

---

## Parte 2 · Marcos (Diapositivas 6 a 10 · ~4:30 min)

### Diapositiva 6 · ¿Cómo elige Java la versión? (`4:30 – 5:30` · 60 s)
> *«Hola, soy Marcos Carmona Cáceres, y ahora os voy a explicar cómo decide Java qué versión ejecutar, qué cosas no son sobrecarga y cómo funciona el operador `+` con `String`.  
> La versión la decide el compilador antes de ejecutar el programa, mirando el nombre del método y los tipos de los argumentos que le pasamos, siguiendo tres pasos:  
> 1. Busca primero una **coincidencia exacta** en número y tipos. Si existe, la elige siempre.  
> 2. Si no hay exacta, hace una **conversión automática** sin perder datos: por ejemplo, pasar un `int` a un `double`. Mirad `PromocionImplicita.java`: tenemos `mostrar(double x)` y `mostrar(String s)`. No existe `mostrar(int)`, pero al llamar a `mostrar(5)`, Java convierte automáticamente el `5` en `5.0` e imprime `double: 5.0`. Después, `mostrar("Hola")` sí es exacta e imprime `String: Hola`.  
> 3. Si ninguna versión encaja —por ejemplo pasar un `double` donde solo hay `int`, porque se perderían decimales—, el programa no compila.»*

### Diapositiva 7 · Qué NO es sobrecarga: errores que NO compilan (`5:30 – 6:35` · 65 s)
> *«Vamos ahora con dos errores muy típicos que no compilan porque no son sobrecarga:  
> El primero lo tenemos en `ErrorRetorno.java`: dos métodos llamados `doble`, uno que devuelve `int` y otro que devuelve `double`, pero los dos reciben exactamente `(int n)`. Si intentamos compilar esto, `javac` da error: `method doble(int) is already defined`. ¿Por qué? Porque el tipo de retorno no diferencia métodos; si alguien escribiera `doble(4);` sin guardar el resultado, Java no sabría cuál ejecutar.  
> El segundo error lo tenemos en `ErrorNombreParam.java`: `doble(int a)` y `doble(int b)`. Cambiar solo el nombre de la variable del parámetro tampoco sirve: Java ignora si se llama `a` o `b`, para él ambos siguen siendo `doble(int)`, y vuelve a dar el mismo error. Tampoco vale cambiar solo `public` o `static`: para sobrecargar tienen que cambiar los tipos, el número o el orden de los parámetros.»*

### Diapositiva 8 · El operador `+` con `String` (`6:35 – 7:40` · 65 s)
> *«El siguiente error típico es muy traicionero porque **sí compila**, pero imprime algo distinto de lo que parece.  
> En Java nosotros no podemos crear operadores nuevos, pero el operador `+` ya viene sobrecargado: si ambos lados son números, suma; pero si al menos uno es `String`, junta texto. Y Java evalúa siempre de **izquierda a derecha**.  
> Mirad las tres líneas de `OperadorMas.java`:  
> - En la primera, `"Total: " + 5 + 3` **no** imprime `Total: 8`, sino `Total: 53`. Porque primero hace `"Total: " + 5`, que ya da el `String` `"Total: 5"`, y luego le pega el `3` como texto.  
> - En la segunda, `5 + 3 + " euros"` empieza con dos `int`, así que primero suma `5 + 3 = 8` y luego junta `" euros"`, imprimiendo `8 euros`.  
> - Y en la tercera, si ponemos paréntesis `"Total: " + (5 + 3)`, forzamos a que sume primero el `8` y sí imprime `Total: 8`.»*

### Diapositiva 9 · Resumen en 4 ideas clave (`7:40 – 8:20` · 40 s)
> *«Para resumir todo el Bloque 8 en cuatro ideas muy claras:  
> 1. Sobrecargar es repetir el nombre del método en la misma clase cambiando el número, el tipo o el orden de los parámetros.  
> 2. El compilador elige primero coincidencia exacta, luego conversión automática sin pérdida como `int` a `double`, y si ninguna versión encaja, da error.  
> 3. Cambiar solo el tipo de retorno, el nombre del parámetro o `public`/`static` no es sobrecarga y no compila.  
> 4. Con el operador `+`, evaluad siempre de izquierda a derecha y usad paréntesis cuando queráis sumar después de un texto.»*

### Diapositiva 10 · Herramientas utilizadas y cierre (`8:20 – 9:00` · 40 s)
> *«Por último, estas son las herramientas que hemos usado para preparar el trabajo:  
> Hemos usado **NetBeans y Java** para escribir, compilar y comprobar cada ejemplo; el **Tema 4 oficial de MEDAC y el Boletín 5** como guía teórica; **PowerPoint, HTML y OBS Studio** para diseñar las diapositivas, grabar nuestras propias voces sin IA y exportar el vídeo en `.mp4`; y la **IA de Google Antigravity** como apoyo para organizar el guion y preparar ejercicios de repaso para la defensa.  
> Muchas gracias por vuestra atención, y nos vemos en clase con la actividad de cinco minutos.»*

---

## Cómo grabar el vídeo paso a paso

### Opción A · Directamente en PowerPoint (recomendada si tenéis PowerPoint de escritorio)
1. Abrid [Bloque8_Sobrecarga_Manuel_Marcos.pptx](file:///c:/Users/Administrator/Desktop/DAM%201º/Programacion/Presentación_Ud6_Marcos/Bloque8_Sobrecarga_Manuel_Marcos.pptx).
2. Todas las diapositivas ya tienen sus notas del orador cargadas abajo (en *Notas*).
3. Podéis grabar juntos en el mismo PC, o bien grabar Manuel las diapositivas 1–5, guardar el `.pptx`, pasárselo a Marcos y que Marcos grabe las diapositivas 6–10:
   - En PowerPoint: pestaña **Grabar** → **Desde la diapositiva actual** (cámara opcional, micrófono activo).
   - Al terminar, comprobad el tiempo total (debe quedar entre **8:00 y 10:00**).
4. Exportad a vídeo: **Archivo → Exportar → Crear un vídeo → HD (720p)** → guardar como `.mp4`.

### Opción B · Con `presentacion_bloque8.html` + OBS Studio (muy útil si grabáis en llamada Discord/Meet)
1. Abrid [presentacion_bloque8.html](file:///c:/Users/Administrator/Desktop/DAM%201º/Programacion/Presentación_Ud6_Marcos/presentacion_bloque8.html) en Chrome y pulsad **`F`** para pantalla completa (si tenéis dos pantallas, podéis abrir otra ventana con las notas pulsando **`N`**).
2. En **OBS Studio**, añadid una fuente de *Captura de ventana* (o pantalla) en 1280×720 (720p) + micrófono (y audio del escritorio si Marcos habla por Discord/Meet).
3. En Ajustes → Salida → Formato de grabación: elegid **MPEG-4 (`.mp4`)**.
4. Grabación de corrido pasando diapositivas con `→` o Espacio.

### Checklist antes de entregar en Canvas (jueves 3-dic, 23:59)
- [ ] El vídeo dura entre **8:00 y 10:00 minutos**.
- [ ] Ambos decís vuestro nombre al empezar vuestra parte y habláis aproximadamente la mitad cada uno.
- [ ] Se entrega el **`.mp4`** (NO el `.pptx`). Si superase el límite de Canvas, subir el `.mp4` a OneDrive de MEDAC, compartirlo con el profesor y poner el enlace en la primera página del PDF antes de entregarlo.
- [ ] Se entrega también [Actividad_Bloque8_Sobrecarga_Manuel_Marcos.pdf](file:///c:/Users/Administrator/Desktop/DAM%201º/Programacion/Presentación_Ud6_Marcos/Actividad_Bloque8_Sobrecarga_Manuel_Marcos.pdf).
