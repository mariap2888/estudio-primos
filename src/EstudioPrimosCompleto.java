package primos;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class EstudioPrimosCompleto {

    private static final Scanner lector = new Scanner(System.in);
    private static final double LN_2 = Math.log(2.0);
    private static final long RANDOM_SEED = 42L;

    // Variables globales para el gancho de emergencia (botón rojo de Eclipse)
    private static final List<Long> historialBalanceParaGrafica = new ArrayList<>();
    private static int empatesGlobales = 0;
    private static BigInteger balanceGlobal = BigInteger.ZERO;

    public static void main(String[] args) {
        historialBalanceParaGrafica.add(0L);

        // Gancho de seguridad por si detienes la ejecución manualmente en Eclipse
        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            if (historialBalanceParaGrafica.size() > 1) {
                System.out.println("\n[SISTEMA] Ejecución detenida. Mostrando resultados parciales...");
                System.out.println("Pasos completados: " + (historialBalanceParaGrafica.size() - 1) + " | Empates detectados: " + empatesGlobales);
            }
        }));

        System.out.println("======================================================");
        System.out.println("   ESTUDIO DE CAMINATAS SOBRE PRIMOS (CON REGISTRO)");
        System.out.println("======================================================");
        System.out.println("¿Qué modo deseas ejecutar?");
        System.out.println("1. Modo Interactivo (elegir primo inicial, pasos y estrategia)");
        System.out.println("2. Modo Experimento Científico (semillas: 2, 3, 5, 7, 11, 101, 1009, 10007)");
        System.out.print("Selecciona modo (1 o 2): ");
        int modo = lector.nextInt();

        if (modo == 2) {
            ejecutarModoCientificoBatch();
        } else {
            ejecutarModoInteractivo();
        }

        lector.close();
    }

    private static void ejecutarModoInteractivo() {
        System.out.print("\nIntroduce el número primo inicial (pk >= 2): ");
        BigInteger pk = new BigInteger(lector.next());

        if (pk.compareTo(BigInteger.TWO) < 0) {
            System.out.println("⚠️ Error: El estudio requiere un número primo inicial (p0 >= 2).");
            return;
        }

        BigInteger semillaInicial = pk;

        System.out.print("¿Cuántas iteraciones quieres realizar?: ");
        int pasos = lector.nextInt();

        System.out.println("\nEstrategia de EMPATE:");
        System.out.println("1. MENOR | 2. MAYOR | 3. PREGUNTAR | 4. AZAR | 5. EQUILIBRIO");
        System.out.print("Selecciona opción: ");
        int estrategia = lector.nextInt();

        System.out.print("¿Mostrar detalle de cada paso en consola? (1 = Sí / 0 = Solo resumen, más rápido): ");
        boolean mostrarConsola = (lector.nextInt() == 1);

        File carpeta = new File("resultados_csv");
        if (!carpeta.exists()) carpeta.mkdir();

        String nombreArchivo = String.format("resultados_csv/interactivo_completo_est%d_p0_%s.csv", estrategia, semillaInicial.toString());
        Random azar = new Random(RANDOM_SEED);

        int plus = 0, minus = 0, ceros = 0;
        int primerEmpate = -1;
        double sumaSaltosNorm = 0.0;

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nombreArchivo))) {
            // Cabecera actualizada con pk, n y cl
            bw.write("Paso;pk;n;cl;Bits_n;Movimiento;Acumulado_Real;Movimiento_Norm;Es_Empate\n");

            for (int i = 1; i <= pasos; i++) {
                BigInteger siguiente = pk.nextProbablePrime();
                BigInteger n = pk.add(siguiente);

                BigInteger cl; // Equivalente a pkPlus1
                boolean esEmpate = false;

                if (n.isProbablePrime(100)) {
                    cl = n;
                } else {
                    BigInteger arriba = n.nextProbablePrime();
                    BigInteger abajo = buscarPrimoInferiorSeguro(n);

                    BigInteger distArriba = arriba.subtract(n);
                    BigInteger distAbajo = n.subtract(abajo);
                    esEmpate = distArriba.equals(distAbajo);

                    if (esEmpate) {
                        empatesGlobales++;
                        if (primerEmpate == -1) primerEmpate = i;
                        cl = resolverEmpateInteractivo(estrategia, n, abajo, arriba, azar);
                    } else {
                        cl = (distArriba.compareTo(distAbajo) < 0) ? arriba : abajo;
                    }
                }

                BigInteger salto = cl.subtract(n);
                balanceGlobal = balanceGlobal.add(salto);
                historialBalanceParaGrafica.add(balanceGlobal.longValue());

                if (salto.signum() > 0) plus++;
                else if (salto.signum() < 0) minus++;
                else ceros++;

                double saltoNorm = salto.doubleValue() / (n.bitLength() * LN_2);
                sumaSaltosNorm += saltoNorm;

                // Escribimos pk, n y cl en el CSV
                bw.write(String.format(Locale.US, "%d;%s;%s;%s;%d;%s;%s;%.6f;%d\n",
                        i, pk.toString(), n.toString(), cl.toString(), n.bitLength(), 
                        salto.toString(), balanceGlobal.toString(), saltoNorm, esEmpate ? 1 : 0));

                // Salida por consola idéntica a d.java si se activa mostrarConsola
                if (mostrarConsola) {
                    String signo = (salto.signum() > 0) ? "+" : (salto.signum() < 0) ? "-" : "0";
                    String etiquetaEspecial = (salto.signum() == 0) ? " [PRIMO DIRECTO]" : (esEmpate ? " [EMPATE]" : "");
                    System.out.println("\nPASO " + i + ": pk=" + pk + " | n=" + n + " | cl=" + cl + etiquetaEspecial);
                    System.out.println("   Movimiento: " + signo + " " + salto.abs() + " | Balance Acumulado: " + balanceGlobal);
                }

                pk = cl;
            }

            System.out.println("\n=======================================");
            System.out.println("   ANÁLISIS ESTADÍSTICO FINAL");
            System.out.println("=======================================");
            System.out.println("Semilla inicial (p0): " + semillaInicial);
            System.out.println("Pasos totales       : " + pasos);
            System.out.println("Pasos (+ / - / 0)   : " + plus + " (+) | " + minus + " (-) | " + ceros + " (0)");
            System.out.println("Empates totales     : " + empatesGlobales + (primerEmpate != -1 ? " (Primero en paso " + primerEmpate + ")" : ""));
            System.out.println("Balance Final       : " + balanceGlobal);
            System.out.printf(Locale.US, "Media Salto Norm.   : %.6f%n", (sumaSaltosNorm / pasos));
            System.out.println("Datos exportados a  : " + nombreArchivo);
            System.out.println("=======================================");

        } catch (IOException e) {
            System.err.println("Error al guardar CSV: " + e.getMessage());
        }
    }

    private static BigInteger buscarPrimoInferiorSeguro(BigInteger n) {
        BigInteger abajo = n.subtract(BigInteger.ONE);
        if (abajo.equals(BigInteger.TWO)) {
            return BigInteger.TWO;
        }
        if (!abajo.testBit(0)) {
            abajo = abajo.subtract(BigInteger.ONE);
        }
        while (abajo.compareTo(BigInteger.TWO) > 0 && !abajo.isProbablePrime(100)) {
            abajo = abajo.subtract(BigInteger.TWO);
        }
        return abajo;
    }

    private static BigInteger resolverEmpateInteractivo(int estrategia, BigInteger s, BigInteger abajo, BigInteger arriba, Random azar) {
        switch (estrategia) {
            case 1: return abajo;
            case 2: return arriba;
            case 3:
                System.out.println("\n⚠️ EMPATE en " + s);
                System.out.print("   1. Menor (" + abajo + ") | 2. Mayor (" + arriba + "): ");
                return (lector.nextInt() == 1) ? abajo : arriba;
            case 4:
                return azar.nextBoolean() ? arriba : abajo;
            case 5:
                return (balanceGlobal.signum() > 0) ? abajo : arriba;
            default:
                return arriba;
        }
    }

    private static void ejecutarModoCientificoBatch() {
        BigInteger[] semillas = {
            BigInteger.TWO,
            BigInteger.valueOf(3),
            BigInteger.valueOf(5),
            BigInteger.valueOf(7),
            BigInteger.valueOf(11),
            BigInteger.valueOf(101),
            BigInteger.valueOf(1009),
            BigInteger.valueOf(10007)
        };
        int[] estrategias = {1, 2, 4, 5};

        System.out.print("\n¿Cuántos pasos por simulación quieres ejecutar? (ej. 5000 o 10000): ");
        int pasos = lector.nextInt();

        File carpeta = new File("resultados_csv");
        if (!carpeta.exists()) carpeta.mkdir();

        try (BufferedWriter bwResumen = new BufferedWriter(new FileWriter("resultados_csv/resumen_cientifico_completo.csv"))) {
            bwResumen.write("Estrategia;Semilla_p0;Pasos;Positivos;Negativos;Ceros;Empates;Primer_Empate;Balance_Final;Media_Salto_Norm\n");

            for (int est : estrategias) {
                for (BigInteger p0 : semillas) {
                    System.out.println("Procesando Estrategia " + est + " con semilla " + p0 + "...");
                    String archivo = String.format("resultados_csv/completo_est%d_p0_%s.csv", est, p0.toString());
                    
                    Random azar = new Random(RANDOM_SEED);
                    BigInteger pk = p0;
                    BigInteger bal = BigInteger.ZERO;
                    int pos = 0, neg = 0, ceros = 0, emp = 0, primerEmp = -1;
                    double sumaNorm = 0.0;

                    try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
                    	// Cabecera actualizada con pk, n y cl
                    	bw.write("Paso;pk;n;cl;Bits_n;Movimiento;Acumulado_Real;Movimiento_Norm;Es_Empate\n");
                    	for (int k = 1; k <= pasos; k++) {
                    	BigInteger qk = pk.nextProbablePrime();
                    	BigInteger nk = pk.add(qk);
                    	BigInteger cl;
                    	boolean esEmpate = false;
                    	if (nk.isProbablePrime(100)) {
                    	cl = nk;
                    	} else {
                    	BigInteger arriba = nk.nextProbablePrime();
                    	BigInteger abajo = buscarPrimoInferiorSeguro(nk);
                    	BigInteger distArriba = arriba.subtract(nk);
                    	BigInteger distAbajo = nk.subtract(abajo);
                    	esEmpate = distArriba.equals(distAbajo);
                    	if (esEmpate) {
                    	emp++;
                    	if (primerEmp == -1) primerEmp = k;
                    	if (est == 1) cl = abajo;
                    	else if (est == 2) cl = arriba;
                    	else if (est == 4) cl = azar.nextBoolean() ? arriba : abajo;
                    	else cl = (bal.signum() > 0) ? abajo : arriba;
                    	} else {
                    	cl = (distArriba.compareTo(distAbajo) < 0) ? arriba : abajo;
                    	}
                    	}
                    	BigInteger salto = cl.subtract(nk);
                    	bal = bal.add(salto);
                    	if (salto.signum() > 0) pos++;
                    	else if (salto.signum() < 0) neg++;
                    	else ceros++;
                    	double saltoNorm = salto.doubleValue() / (nk.bitLength() * LN_2);
                    	sumaNorm += saltoNorm;
                    	// Escribimos pk, nk y cl en el CSV
                    	bw.write(String.format(Locale.US, "%d;%s;%s;%s;%d;%s;%s;%.6f;%d\n",
                    	k, pk.toString(), nk.toString(), cl.toString(), nk.bitLength(),
                    	salto.toString(), bal.toString(), saltoNorm, esEmpate ? 1 : 0));
                    	pk = cl;
                    	}
                    	}
                    	bwResumen.write(String.format(Locale.US, "%d;%s;%d;%d;%d;%d;%d;%d;%s;%.6f\n",
                    	est, p0.toString(), pasos, pos, neg, ceros, emp, primerEmp, bal.toString(), (sumaNorm / pasos)));
                    	}
                    	}
                    	System.out.println("\n¡Experimento completado! Revisa la carpeta 'resultados_csv'.");
                    	} catch (IOException e) {
                    	System.err.println("Error: " + e.getMessage());
                    	}
                    	}
                    	}