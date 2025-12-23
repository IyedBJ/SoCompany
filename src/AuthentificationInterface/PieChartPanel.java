package AuthentificationInterface;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class PieChartPanel extends JPanel {
    private final String title;
    private final Map<String, Integer> data;
    private final Color[] colors = {
        new Color(255, 99, 132), new Color(54, 162, 235), 
        new Color(255, 206, 86), new Color(75, 192, 192), 
        new Color(153, 102, 255), new Color(255, 159, 64)
    };

    public PieChartPanel(String title, Map<String, Integer> data) {
        this.title = title;
        this.data = data;
        this.setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();
        int margin = 60;
        int chartSize = Math.min(width, height) - margin * 2;
        int xOffset = 30;

        if (data.isEmpty()) {
            g2d.drawString("Aucune donnée disponible", width / 2 - 50, height / 2);
            return;
        }

        // Draw title
        g2d.setFont(new Font("Segoe UI", Font.BOLD, 16));
        g2d.setColor(new Color(50, 50, 50));
        g2d.drawString(title, (width - g2d.getFontMetrics().stringWidth(title)) / 2, 30);

        int total = data.values().stream().mapToInt(Integer::intValue).sum();
        int startAngle = 0;
        int colorIdx = 0;

        int legendY = margin + 20;

        for (Map.Entry<String, Integer> entry : data.entrySet()) {
            int arcAngle = (int) Math.round((entry.getValue() / (double) total) * 360);
            if (colorIdx >= colors.length) colorIdx = 0;
            
            g2d.setColor(colors[colorIdx]);
            g2d.fillArc(xOffset, (height - chartSize) / 2, chartSize, chartSize, startAngle, arcAngle);
            
            // Draw Legend
            g2d.fillRect(xOffset + chartSize + 20, legendY, 15, 15);
            g2d.setColor(Color.DARK_GRAY);
            g2d.setFont(new Font("Segoe UI", Font.PLAIN, 12));
            g2d.drawString(entry.getKey() + " (" + entry.getValue() + ")", xOffset + chartSize + 40, legendY + 12);
            
            legendY += 25;
            startAngle += arcAngle;
            colorIdx++;
        }
    }
}
