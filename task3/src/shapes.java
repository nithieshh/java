import javax.swing.*;
import java.awt.*;

public class shapes extends JPanel {

    // Override paintComponent to draw shapes
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Set color
        g.setColor(Color.RED);
        g.drawRect(50, 50, 100, 60);   // Rectangle

        g.setColor(Color.BLUE);
        g.drawOval(200, 50, 100, 100); // Circle (Oval)

        g.setColor(Color.GREEN);
        g.drawLine(50, 150, 200, 200); // Line

        g.setColor(Color.MAGENTA);
        g.fillRect(50, 220, 120, 80);  // Filled rectangle

        g.setColor(Color.ORANGE);
        g.fillOval(200, 220, 100, 80); // Filled oval
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Basic Shapes in Java");
        shapes panel = new shapes();

        frame.add(panel);
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}
