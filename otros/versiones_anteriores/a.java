package primos;

import java.math.BigInteger;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class a {

    private static Scanner lector = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== CONFIGURACIÓN DE LA SECUENCIA ===");
        
        // 1. Número inicial
        System.out.print("Introduce el número inicial (pk): ");
        BigInteger pk = new BigInteger(lector.next());
        
        // 2. Cantidad de pasos
        System.out.print("¿Cuántas iteraciones quieres realizar?: ");
        int pasos = lector.nextInt();
        
        // 3. Estrategia de empate
        System.out.println("\nEstrategia en caso de EMPATE (distancias iguales):");
        System.out.println("1. Elegir siempre el MENOR");
        System.out.println("2. Elegir siempre el MAYOR");
        System.out.println("3. Preguntarme a mí cada vez");
        System.out.print("Selecciona una opción (1, 2 o 3): ");
        int estrategia = lector.nextInt();

        List<String> historial = new ArrayList<>();
        
        System.out.println("\n=== INICIANDO SECUENCIA PERSONALIZADA ===");
        
        for (int i = 1; i <= pasos; i++) {
            BigInteger siguiente = pk.nextProbablePrime();
            BigInteger n = pk.add(siguiente);
            
            // Llamamos a cl pasando la estrategia elegida
            BigInteger pkPlus1 = cl(n, estrategia);
            
            BigInteger diferencia = pkPlus1.subtract(n).abs();
            String signo = (pkPlus1.compareTo(n) > 0) ? "+" : 
                           (pkPlus1.compareTo(n) < 0) ? "-" : "0";
            
            historial.add(signo + diferencia);

            System.out.println("\nPASO " + i + ":");
            System.out.println("   Primo Actual (pk)     : " + pk);
            System.out.println("   Siguiente (sig)       : " + siguiente);
            System.out.println("   SUMA RESULTANTE (n)   : " + n);
            System.out.println("   PRIMO ELEGIDO (cl)    : " + pkPlus1);
            System.out.println("   DIFERENCIA APLICADA   : " + (signo.equals("0") ? "NINGUNA" : signo + " " + diferencia));
            System.out.println("---------------------------------------");
            
            pk = pkPlus1;
        }

        // RESUMEN FINAL
        System.out.println("\n=======================================");
        System.out.println("   RESUMEN FINAL DE MOVIMIENTOS (+/-)");
        System.out.println("=======================================");
        for (int j = 0; j < historial.size(); j++) {
            System.out.println("   Paso " + (j + 1) + ": " + historial.get(j));
        }
        System.out.println("=======================================");
        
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

        // Lógica de empate
        if (distArriba.equals(distAbajo)) {
            if (estrategia == 1) return abajo;
            if (estrategia == 2) return arriba;
            
            // Opción 3: Preguntar al usuario
            System.out.println("\n⚠️ ¡EMPATE en " + s + "! Distancia: " + distArriba);
            System.out.println("   1. Menor: " + abajo + " | 2. Mayor: " + arriba);
            System.out.print("   Elección (1 o 2): ");
            int eleccion = lector.nextInt();
            return (eleccion == 1) ? abajo : arriba;
        }

        // Si no hay empate, el más cercano automáticamente
        return (distArriba.compareTo(distAbajo) < 0) ? arriba : abajo;
    }
}

	
