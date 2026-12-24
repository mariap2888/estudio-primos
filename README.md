Caminatas Recursivas sobre Números Primos

Repositorio oficial del trabajo de matemáticas experimentales sobre secuencias iterativas generadas mediante sumas de primos consecutivos, búsqueda bidireccional simétrica y reglas de desempate en aritmética de precisión arbitraria (java.math.BigInteger).

Fundamento del Algoritmo

Partiendo de un primo inicial p₀ ≥ 2, cada iteración k ejecuta tres operaciones:
1. Suma consecutiva: Obtiene el primo siguiente q_k y calcula el entero n_k = p_k + q_k.
2. Búsqueda bidireccional: Localiza los primos adyacentes inferior y superior alrededor de n_k, recortando a la mitad el radio medio de exploración frente a una búsqueda en un solo sentido.
3. Desempate y balance: Elige el primo más cercano para definir p_{k+1}. Si ambos vecinos equidistan de n_k, resuelve el empate aplicando una de las cinco estrategias implementadas (Menor, Mayor, Interactivo, Azar con semilla 42L y Equilibrio).

Organización de Archivos

• EstudioPrimosInteractivo.java: Programa principal que ejecuta tanto simulaciones personalizadas (Modo 1) como baterías experimentales automáticas con exportación directa a CSV (Modo 2).
• resultados/: Carpeta destinada a los conjuntos de datos finales y resúmenes estadísticos generados por las simulaciones.
• versiones_anteriores/: Primeros prototipos desarrollados durante la fase inicial de exploración del modelo.
• febrero2026-otros/: Herramientas auxiliares de visualización gráfica en Swing y registros preliminares.

Compilación y Ejecución

Requiere JDK 11 o superior:
bash
javac -d . EstudioPrimosInteractivo.java
java primos.EstudioPrimosInteractivo
Usa el código con precaución.
Al iniciar, selecciona el Modo 2 para ejecutar automáticamente las pruebas por lotes sobre el conjunto base de semillas y estrategias.

Reproducibilidad y Licencia

Las pruebas estocásticas utilizan la semilla fija 42L para permitir la verificación exacta de las métricas. El código se distribuye bajo licencia MIT (ver archivo LICENSE).
