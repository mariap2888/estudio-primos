Estudio Computacional de Caminatas Dinámicas sobre Primos Consecutivos

Repositorio oficial del estudio de matemáticas experimentales y teoría computacional de números: "Análisis Empírico de Caminatas Dinámicas sobre Sumas de Primos Consecutivos, Localización Bidireccional y Heurísticas de Desempate en Aritmética de Precisión Arbitraria".

Descripción del Modelo

Dado un número primo inicial p₀ ≥ 2, en cada iteración k el algoritmo ejecuta los siguientes pasos utilizando aritmética de precisión arbitraria (java.math.BigInteger):
1. Suma de primos consecutivos: Calcula n_k = p_k + q_k, donde q_k es el número primo inmediatamente superior a p_k.
2. Localización bidireccional simétrica: Busca el primo más cercano por defecto (p_k^-) y por exceso (p_k^+) alrededor de n_k, reduciendo en un 50 % el radio esperado de exploración respecto a una búsqueda unidireccional tradicional.
3. Resolución de empates y balance acumulado: Selecciona p_{k+1} minimizando la distancia absoluta |p_{k+1} - n_k|. Cuando ambos vecinos son equidistantes, aplica una de las cinco heurísticas evaluadas (Menor, Mayor, Interactivo, Azar con semilla fija 42L y Equilibrio homeostático).

Estructura del Repositorio

• EstudioPrimosInteractivo.java: Motor principal de simulación optimizado. Permite ejecutar pruebas individuales personalizadas (Modo 1) o lanzar la batería científica completa por lotes exportando resultados normalizados a CSV (Modo 2).
• resultados_csv/: Conjunto de datos experimentales generados por el motor de simulación (resumen_cientifico.csv y trayectorias paso a paso por semilla y estrategia).
• GraficaC.java: Visualizador gráfico en Java Swing empleado para la inspección visual rápida de las trayectorias acumuladas.
• Prototipos exploratorios (a.java, b.java, c.java, d.java, p1.java, LimpiadorDeDatos.java): Versiones iniciales desarrolladas durante la fase de diseño del algoritmo y limpieza preliminar de datos.

Requisitos y Ejecución

• Java Development Kit (JDK) 11 o superior.
Para compilar y ejecutar el motor principal desde la terminal:
bash
javac EstudioPrimosInteractivo.java
java primos.EstudioPrimosInteractivo
Usa el código con precaución.
Al iniciar, selecciona el Modo 2 para reproducir automáticamente los 32 experimentos base del estudio (p₀ ∈ {2, 3, 5, 7, 11, 101, 1009, 10007} bajo las estrategias 1, 2, 4 y 5).

Reproducibilidad

Todas las ejecuciones estocásticas (Estrategia 4 - Azar) emplean la semilla fija RANDOM_SEED = 42L para garantizar la reproducibilidad exacta de las tablas y figuras presentadas en el artículo.

Licencia

Este proyecto se distribuye bajo la licencia MIT. Consulta el archivo LICENSE para más detalles.
