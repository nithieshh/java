import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class customshape extends JFrame implements ActionListener {
    private String selectedShape = "None";
    private Color selectedColor = Color.BLACK;
    private final DrawPanel drawPanel;

    public customshape(int width, int height, int x, int y) {
        setTitle("Custom Shape Drawer");
        setSize(width, height);
        setLocation(x, y);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Panel for drawing
        drawPanel = new DrawPanel();
        add(drawPanel, BorderLayout.CENTER);

        // Create menu bar
        JMenuBar menuBar = new JMenuBar();

        // Shape menu
        JMenu shapeMenu = new JMenu("Shapes");
        String[] shapes = {"Line", "Rectangle", "Oval"};
        for (String shape : shapes) {
            JMenuItem item = new JMenuItem(shape);
            item.addActionListener(this);
            shapeMenu.add(item);
        }

        // Color menu
        JMenu colorMenu = new JMenu("Colors");
        JMenuItem red = new JMenuItem("Red");
        JMenuItem blue = new JMenuItem("Blue");
        JMenuItem green = new JMenuItem("Green");

        red.addActionListener(this);
        blue.addActionListener(this);
        green.addActionListener(this);

        colorMenu.add(red);
        colorMenu.add(blue);
        colorMenu.add(green);

        menuBar.add(shapeMenu);
        menuBar.add(colorMenu);
        setJMenuBar(menuBar);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String cmd = e.getActionCommand();

        // Set shape or color
        if (cmd.equals("Line") || cmd.equals("Rectangle") || cmd.equals("Oval")) {
            selectedShape = cmd;
        } else if (cmd.equals("Red")) {
            selectedColor = Color.RED;
        } else if (cmd.equals("Blue")) {
            selectedColor = Color.BLUE;
        } else if (cmd.equals("Green")) {
            selectedColor = Color.GREEN;
        }

        drawPanel.repaint();
    }

    // Inner panel class for drawing
    private class DrawPanel extends JPanel {
        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            g.setColor(selectedColor);

            switch (selectedShape) {
                case "Line":
                    g.drawLine(50, 100, 250, 100);
                    break;
                case "Rectangle":
                    g.fillRect(50, 120, 200, 80);
                    break;
                case "Oval":
                    g.fillOval(50, 120, 200, 80);
                    break;
            }
        }
    }

    public static void main(String[] args) {
        if (args.length < 4) {
            System.out.println("Usage: java CustomShape <width> <height> <x> <y>");
            System.exit(1);
        }

        int width = Integer.parseInt(args[0]);
        int height = Integer.parseInt(args[1]);
        int x = Integer.parseInt(args[2]);
        int y = Integer.parseInt(args[3]);

        customshape frame = new customshape(width, height, x, y);
        frame.setVisible(true);
    }
}
