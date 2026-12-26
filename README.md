# Estudio Empírico de Caminatas Dinámicas sobre Sumas de Primos Consecutivos

Software experimental en Java para simular y analizar secuencias recursivas generadas a partir de sumas de primos consecutivos, exploración bidireccional y heurísticas de desempate en aritmética de precisión arbitraria.

* **Autora:** María Álvarez Pola (2026)
* **Publicación:** [Leer artículo completo en Zenodo](https://zenodo.org/records/25640537)

---

## Modelo Matemático

Dado un primo inicial $p_0 \ge 2$, el algoritmo itera en cada paso $k$:

1. **Suma intermedia:** Calcula $n_k = p_k + q_k$, siendo $q_k$ el primo inmediatamente superior a $p_k$.
2. **Búsqueda bidireccional:** Localiza los primos vecinos más cercanos por defecto ($p_k^-$) y por exceso ($p_k^+$) alrededor de $n_k$.
3. **Selección y desempate:** Elige el primo a menor distancia absoluta. Si ambos son equidistantes, aplica una de cinco reglas:
   * `1` — **Menor** ($p_k^-$)
   * `2` — **Mayor** ($p_k^+$)
   * `3` — **Manual** (selección interactiva por consola)
   * `4` — **Azar** (reproducible con semilla `42L`)
   * `5` — **Equilibrio homeostático** (compensa el signo del balance acumulado $B_k$)

---

## Estructura del Repositorio

* `src/primos/EstudioPrimosCompleto.java`: Ejecuta simulaciones individuales o por lotes exportando todas las variables de cada iteración (`Paso;pk;n;cl;Bits_n;Movimiento;Acumulado_Real;Movimiento_Norm;Es_Empate`).
* `src/primos/EstudioPrimosInteractivo.java`: Versión centrada en métricas de desplazamiento y balance (`Paso;Bits_n;Movimiento;Acumulado_Real;Movimiento_Norm;Es_Empate`).
* `otros/`: Código preliminar, pruebas anteriores y scripts auxiliares.
* `LICENSE`: Licencia MIT del proyecto.

---

## Compilación y Ejecución

Requiere **Java 11 o superior**. Desde la raíz del repositorio:

```bash
# Compilar ambas clases manteniendo el paquete 'primos'
javac -d bin src/primos/EstudioPrimosCompleto.java src/primos/EstudioPrimosInteractivo.java

# Ejecutar la versión completa
java -cp bin primos.EstudioPrimosCompleto

# O ejecutar la versión interactiva estándar
java -cp bin primos.EstudioPrimosInteractivo
```



Al ejecutarse, cada programa permite elegir entre el **Modo Interactivo** (semilla, pasos y estrategia personalizados) o el **Modo Experimento Científico** (ejecución automática sobre las semillas $\lbrace 2, 3, 5, 7, 11, 101, 1009, 10007 \rbrace$). Los resultados se guardan automáticamente en la carpeta `resultados_csv/`.

---

## Cómo Citar

Si utilizas este código o los datos generados en tu investigación, por favor cita el trabajo original:

> Álvarez Pola, M. (2026). *Análisis Empírico de Caminatas Dinámicas sobre Sumas de Primos Consecutivos, Localización Bidireccional y Heurísticas de Desempate en Aritmética de Precisión Arbitraria*. Zenodo. https://zenodo.org/records/25640537

