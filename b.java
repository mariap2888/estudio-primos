package primos;
import java.math.BigInteger;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class b {

    private static Scanner lector = new Scanner(System.in);
    private static Random azar = new Random();
    private static BigInteger balanceGlobal = BigInteger.ZERO;
    // NUEVO: Contador para ver cuántas veces el equilibrio tomó una decisión
    private static int intervencionesEquilibrio = 0;

    public static void main(String[] args) {
        System.out.println("=== CONFIGURACIÓN DE LA SECUENCIA ===");
        
        System.out.print("Introduce el número inicial (pk): ");
        BigInteger pk = new BigInteger(lector.next());
        
        System.out.print("¿Cuántas iteraciones quieres realizar?: ");
        int pasos = lector.nextInt();
        
        System.out.println("\nEstrategia de EMPATE:");
        System.out.println("1. MENOR | 2. MAYOR | 3. PREGUNTAR | 4. AZAR | 5. EQUILIBRIO");
        System.out.print("Selecciona opción: ");
        int estrategia = lector.nextInt();

        List<String> historial = new ArrayList<>();
        
        for (int i = 1; i <= pasos; i++) {
            BigInteger siguiente = pk.nextProbablePrime();
            BigInteger n = pk.add(siguiente);
            BigInteger pkPlus1 = cl(n, estrategia);
            
            BigInteger salto = pkPlus1.subtract(n);
            balanceGlobal = balanceGlobal.add(salto);

            String signo = (salto.signum() > 0) ? "+" : (salto.signum() < 0) ? "-" : "0";
            historial.add(signo + salto.abs());

            System.out.println("\nPASO " + i + ": pk=" + pk + " | n=" + n + " | cl=" + pkPlus1);
            System.out.println("   Movimiento: " + signo + " " + salto.abs() + " | Balance Acumulado: " + balanceGlobal);
            
            pk = pkPlus1;
        }

        mostrarHistorial(historial);
        generarEstadisticas1_0(historial, estrategia);
        //////////////////////////////////////////////////
        
        lector.close();
    }

    public static BigInteger cl(BigInteger s, int estrategia) {
        if (s.isProbablePrime(100)) return s;

        BigInteger arriba = s.nextProbablePrime();
        BigInteger abajo = s.subtract(BigInteger.ONE);
        while (!abajo.isProbablePrime(100)) {
            abajo = abajo.subtract(BigInteger.ONE);
        }

        BigInteger distArriba = arriba.subtract(s);
        BigInteger distAbajo = s.subtract(abajo);

        if (distArriba.equals(distAbajo)) {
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
                    intervencionesEquilibrio++; // Registramos la corrección
                    return (balanceGlobal.signum() > 0) ? abajo : arriba;
                default:
                    return arriba;
            }
        }
        return (distArriba.compareTo(distAbajo) < 0) ? arriba : abajo;
    }

    private static void mostrarHistorial(List<String> historial) {
        System.out.println("\n=======================================");
        System.out.println("   LISTA FINAL DE MOVIMIENTOS (+/-)");
        System.out.println("=======================================");
        System.out.println(historial);
    }

    public static void generarEstadisticas1_0(List<String> historial, int estrategia) {
        if (historial.isEmpty()) return;

        int plus = 0, minus = 0, ceros = 0;
        BigInteger sumaDistanciasAbs = BigInteger.ZERO;
        int rachaAct = 1, rachaMax = 1;
        String ultimoSigno = "";

        for (String mov : historial) {
            String signo = mov.substring(0, 1);
            BigInteger valor = new BigInteger(mov.substring(1));
            sumaDistanciasAbs = sumaDistanciasAbs.add(valor);

            if (signo.equals("+")) plus++;
            else if (signo.equals("-")) minus++;
            else ceros++;

            // Análisis de rachas
            if (signo.equals(ultimoSigno) && !signo.equals("0")) {
                rachaAct++;
                if (rachaAct > rachaMax) rachaMax = rachaAct;
            } else {
                rachaAct = 1;
            }
            ultimoSigno = signo;
        }

        System.out.println("\n--- ANÁLISIS ESTADÍSTICO PROFUNDO ---");
        System.out.println("   Balance de Pasos: " + plus + " (+) | " + minus + " (-) | " + ceros + " (0)");
        System.out.println("   Balance Numérico Acumulado: " + balanceGlobal);
        
        if (estrategia == 5) {
            System.out.println("   Intervenciones de Equilibrio: " + intervencionesEquilibrio);
        }

        double media = sumaDistanciasAbs.doubleValue() / historial.size();
        System.out.printf("   Distancia media al primo: %.2f unidades\n", media);
        System.out.println("   Racha más larga de dirección: " + rachaMax + " pasos");
        
        // Análisis de tendencia
        if (plus > minus) System.out.println("   Tendencia: Predominio de saltos hacia arriba (+).");
        else if (minus > plus) System.out.println("   Tendencia: Predominio de saltos hacia abajo (-).");
        else System.out.println("   Tendencia: Equilibrio de dirección perfecto.");
        
        System.out.println("======================================\n");
    }
}

