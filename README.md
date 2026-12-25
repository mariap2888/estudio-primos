# Estudio sobre Caminatas con Números Primos

Software en Java para analizar trayectorias numéricas basadas en sumas de primos consecutivos, escrito por María Álvarez Pola (2026) como complemento de su trabajo sobre caminatas dinámicas.

## Funcionamiento del Modelo

Partiendo de un primo inicial `p0 >= 2`, el programa repite tres pasos:

1. **Suma:** Halla el primo siguiente `q_k` y obtiene `n_k = p_k + q_k`.
2. **Búsqueda:** Localiza los primos vecinos más cercanos por debajo y por encima de `n_k`.
3. **Selección:** Toma el primo a menor distancia y, en caso de empate, aplica una de cinco reglas (menor, mayor, manual, azar con semilla `42L` o equilibrio).

## Archivos del Proyecto

* `EstudioPrimosInteractivo.java`: Ejecuta pruebas individuales o por lotes guardando métricas en CSV [source: 0.1.11].
* `EstudioPrimosCompleto.java`: Incluye además las columnas `pk`, `n` y `cl` en cada paso [source: 0.1.11].
* `resultados/`: Carpeta con los datos estadísticos finales [source: 0.1.11].
* `versiones_anteriores/` y `febrero2026-otros/`: Código inicial y gráficos auxiliares [source: 0.1.11].

## Ejecución

Necesita Java 11 o superior [source: 0.1.11]:

```bash
javac -d . EstudioPrimosInteractivo.java
java primos.EstudioPrimosInteractivo

javac -d . EstudioPrimosCompleto.java
java primos.EstudioPrimosCompleto
```

*(Los archivos generados se guardan en `resultados_csv/`)* [source: 0.1.11].

## Licencia

Distribuido bajo licencia MIT (`LICENSE`) [source: 0.1.10].

