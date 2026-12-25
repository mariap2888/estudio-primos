## Organización de Archivos

* `EstudioPrimosInteractivo.java`: Ejecuta simulaciones interactivas y por lotes exportando métricas y saltos normalizados a CSV (optimizado para miles de iteraciones sin almacenar los enteros completos).
* `EstudioPrimosCompleto.java`: Variante del motor de simulación que registra adicionalmente los valores íntegros de `pk`, `n` y `cl` en cada paso tanto en consola como en los archivos `.csv`.
* `resultados/`: Conjuntos de datos finales y resúmenes estadísticos del estudio.
* `versiones_anteriores/` y `febrero2026-otros/`: Prototipos iniciales y herramientas gráficas auxiliares en Swing.

## Compilación y Ejecución

Requiere JDK 11 o superior. Desde la carpeta raíz del repositorio:

```bash
# Versión estándar (métricas y rendimiento)
javac -d . EstudioPrimosInteractivo.java
java primos.EstudioPrimosInteractivo

# Versión con registro íntegro de primos (pk, n, cl)
javac -d . EstudioPrimosCompleto.java
java primos.EstudioPrimosCompleto
```

*(Nota: Ambos programas generan los archivos de salida en una carpeta local llamada `resultados_csv/`).*
