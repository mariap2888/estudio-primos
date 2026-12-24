package primos;

import javax.swing.*;
import java.awt.*;
import java.util.List;

// --- CLASE C: ENCARGADA DE LA GRÁFICA ---
class GraficaC extends JFrame {
    private List<Long> datos;

    public GraficaC(List<Long> datos) {
        this.datos = datos;
        setTitle("Historial de Balance Global");
        setSize(800, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
    }

    @Override
    public void paint(Graphics g) {
        super.paint(g);
        if (datos == null || datos.isEmpty()) return;

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int margen = 60;
        int ancho = getWidth() - 2 * margen;
        int alto = getHeight() - 2 * margen;

        // Encontrar valores máximos y mínimos para escalar
        long max = datos.stream().max(Long::compare).orElse(1L);
        long min = datos.stream().min(Long::compare).orElse(-1L);
        long rango = Math.max(Math.abs(max), Math.abs(min));
        if (rango == 0) rango = 1;

        // Dibujar Ejes
        g2.setColor(Color.LIGHT_GRAY);
        g2.drawLine(margen, alto / 2 + margen, margen + ancho, alto / 2 + margen); // Eje X (Cero)
        
        // Dibujar Línea de Historial
        g2.setColor(Color.BLUE);
        g2.setStroke(new BasicStroke(2f));

        for (int i = 0; i < datos.size() - 1; i++) {
            int x1 = margen + (i * ancho / (datos.size() - 1));
            int y1 = (alto / 2 + margen) - (int) (datos.get(i) * (alto / 2) / rango);
            int x2 = margen + ((i + 1) * ancho / (datos.size() - 1));
            int y2 = (alto / 2 + margen) - (int) (datos.get(i + 1) * (alto / 2) / rango);
            
            g2.drawLine(x1, y1, x2, y2);
        }
        
        g2.setColor(Color.BLACK);
        g2.drawString("Balance Final: " + datos.get(datos.size()-1), margen, 50);
    }
}


