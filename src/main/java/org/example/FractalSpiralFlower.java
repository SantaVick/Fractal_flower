package org.example;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.AffineTransform;

public class FractalSpiralFlower extends JPanel {

    private void drawPetals(Graphics2D g, double x, double y, double angle, double radius, int depth) {
        if (depth == 0 || radius < 1) return;

        // Calculate petal tip position
        double x2 = x + Math.cos(angle) * radius;
        double y2 = y + Math.sin(angle) * radius;

        // Color changes with depth for gradient effect
        float hue = (float) (depth * 0.1);
        g.setColor(Color.getHSBColor(hue, 0.8f, 1.0f));

        // Draw petal as a filled oval rotated along angle
        int petalWidth = (int) (radius * 0.6);
        int petalHeight = (int) (radius * 1.5);

        // Save current transform
        AffineTransform old = g.getTransform();

        // Move origin to petal base
        g.translate(x, y);
        g.rotate(angle);

        // Draw petal
        g.fillOval(-petalWidth / 2, 0, petalWidth, petalHeight);

        // Restore transform
        g.setTransform(old);

        // Recursive petals spiraling outward
        double newRadius = radius * 0.6;
        double angleOffset = Math.PI / 5;  // 36 degrees

        // Draw two smaller petals branching at angles +angleOffset and -angleOffset
        drawPetals(g, x2, y2, angle + angleOffset, newRadius, depth - 1);
        drawPetals(g, x2, y2, angle - angleOffset, newRadius, depth - 1);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Setup graphics
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // Background color - dark purple
        g2.setColor(new Color(30, 0, 40));
        g2.fillRect(0, 0, getWidth(), getHeight());

        // Center of panel
        int centerX = getWidth() / 2;
        int centerY = getHeight() / 2;

        // Draw the fractal spiral flower petals starting from center
        int initialRadius = 120;
        int maxDepth = 7;

        // Draw multiple spiral arms rotating around center
        for (int i = 0; i < 5; i++) {
            double startAngle = i * (2 * Math.PI / 5);
            drawPetals(g2, centerX, centerY, startAngle, initialRadius, maxDepth);
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Fractal Spiral Flower");
        FractalSpiralFlower panel = new FractalSpiralFlower();
        frame.add(panel);
        frame.setSize(800, 800);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
