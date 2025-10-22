import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;

class PaintApp extends JFrame {
    private DrawArea drawArea;
    private JButton clearButton, redButton, greenButton, blueButton;

    public PaintApp() {
        setTitle("Virtual Paint Application");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Draw area
        drawArea = new DrawArea();
        add(drawArea, BorderLayout.CENTER);

        // Toolbar
        JPanel toolbar = new JPanel();
        clearButton = new JButton("Clear");
        redButton = new JButton("Red");
        greenButton = new JButton("Green");
        blueButton = new JButton("Blue");

        toolbar.add(clearButton);
        toolbar.add(redButton);
        toolbar.add(greenButton);
        toolbar.add(blueButton);
        add(toolbar, BorderLayout.NORTH);

        // Button Actions
        clearButton.addActionListener(e -> drawArea.clear());
        redButton.addActionListener(e -> drawArea.setColor(Color.RED));
        greenButton.addActionListener(e -> drawArea.setColor(Color.GREEN));
        blueButton.addActionListener(e -> drawArea.setColor(Color.BLUE));

        setVisible(true);
    }

    public static void main(String[] args) {
        new PaintApp();
    }
}

// Drawing Panel
class DrawArea extends JPanel {
    private ArrayList<Point> points = new ArrayList<>();
    private ArrayList<Color> colors = new ArrayList<>();
    private Color currentColor = Color.BLACK;

    public DrawArea() {
        setBackground(Color.WHITE);
        addMouseMotionListener(new MouseMotionAdapter() {
            public void mouseDragged(MouseEvent e) {
                points.add(e.getPoint());
                colors.add(currentColor);
                repaint();
            }
        });
    }

    public void setColor(Color color) {
        currentColor = color;
    }

    public void clear() {
        points.clear();
        colors.clear();
        repaint();
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (int i = 0; i < points.size(); i++) {
            g.setColor(colors.get(i));
            g.fillOval(points.get(i).x, points.get(i).y, 8, 8);
        }
    }
}
