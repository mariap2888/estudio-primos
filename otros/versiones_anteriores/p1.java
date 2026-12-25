package primos;

import javax.swing.*;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class p1 {
    private static Scanner lector = new Scanner(System.in);

    public static void main(String[] args) {
        // 1. LISTA PARA LA GRÁFICA (Eje Y = Distancia x)
        List<Long> historialDistanciasY = new ArrayList<>();

        System.out.println("=== VISUALIZADOR DE SALTOS PRIMOS (GAP VISUALIZER) ===");
        
        System.out.print("Introduce el primo inicial (p1): ");
        BigInteger pk = new BigInteger(lector.next());
        
        if (!pk.isProbablePrime(100)) {
            pk = pk.nextProbablePrime();
            System.out.println("Ajustado al primer primo válido: " + pk);
        }

        System.out.print("¿Cuántos primos quieres analizar (n)?: ");
        int n = lector.nextInt();

        System.out.println("\nCalculando distancias...");
        System.out.println("n\tp(n)\tx (distancia)");
        System.out.println("---------------------------");

        for (int i = 1; i <= n; i++) {
            BigInteger siguiente = pk.nextProbablePrime();
            
            // Calculamos x = p(n) - p(n-1)
            long x = siguiente.subtract(pk).longValue();
            
            // GUARDAMOS LA DISTANCIA DIRECTA PARA EL EJE Y
            historialDistanciasY.add(x);

            System.out.println(i + "\t" + siguiente + "\t" + x);
            
            pk = siguiente;
        }

        // 2. LANZAR GRÁFICA
        // En la gráfica, el eje X será automáticamente el índice de la lista (1 a n)
        // y el eje Y será el valor de cada 'x' almacenado.
        mostrarGrafica(historialDistanciasY);
        
        lector.close();
    }

    private static void mostrarGrafica(List<Long> datos) {
        SwingUtilities.invokeLater(() -> {
            // Usamos tu clase GraficaC pasándole la lista de distancias directas
            JFrame frame = new GraficaC(datos); 
            frame.setTitle("Distancias entre Primos (Eje Y = x)");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setVisible(true);
        });
    }
}
