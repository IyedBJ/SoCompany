package AuthentificationInterface;

import javax.swing.*;
import java.awt.*;
import java.util.Map;

public class BarChartPanel extends JPanel {
    private final String title;
    private final String xAxisLabel;
    private final String yAxisLabel;
    private final Map<String, Integer> data;

    public BarChartPanel(String title, String xAxisLabel, String yAxisLabel, Map<String, Integer> data) {
        this.title = title;
        this.xAxisLabel = xAxisLabel;
        this.yAxisLabel = yAxisLabel;
        this.data = data;
        this.setBackground(Color.WHITE);
        this.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        int width = getWidth();
        int height = getHeight();
        int margin = 60;

        if (data.isEmpty()) {
            g2d.drawString("Aucune donnée disponible", width / 2 - 50, height / 2);
            return;
        }

        int barWidth = Math.min(80, (width - margin * 2) / Math.max(1, data.size()));
        int maxBarHeight = height - margin * 2;
        int maxValue = data.values().stream().max(Integer::compare).orElse(1);

        // Draw title
        g2d.setFont(new Font("Segoe UI", Font.BOLD, 16));
        g2d.setColor(new Color(50, 50, 50));
        g2d.drawString(title, (width - g2d.getFontMetrics().stringWidth(title)) / 2, 30);

        // Draw axes
        g2d.setColor(Color.LIGHT_GRAY);
        g2d.drawLine(margin, height - margin, width - margin, height - margin); // X-axis
        g2d.drawLine(margin, margin, margin, height - margin); // Y-axis

        int x = margin + 20;
        g2d.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        for (Map.Entry<String, Integer> entry : data.entrySet()) {
            int barHeight = (int) ((entry.getValue() / (double) maxValue) * maxBarHeight);
            
            // Draw bar with gradient
            GradientPaint gp = new GradientPaint(x, height - margin - barHeight, new Color(50, 150, 250),
                                                 x, height - margin, new Color(30, 100, 200));
            g2d.setPaint(gp);
            g2d.fillRect(x, height - margin - barHeight, barWidth - 10, barHeight);
            
            // Draw value on top
            g2d.setColor(Color.DARK_GRAY);
            String val = String.valueOf(entry.getValue());
            g2d.drawString(val, x + (barWidth - 10 - g2d.getFontMetrics().stringWidth(val)) / 2, height - margin - barHeight - 5);

            // Draw label
            g2d.drawString(entry.getKey(), x + (barWidth - 10 - g2d.getFontMetrics().stringWidth(entry.getKey())) / 2, height - margin + 20);
            
            x += barWidth + 10;
        }
    }
}
