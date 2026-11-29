import java.awt.*;
import javax.swing.*;

public class ExpenseChart extends JPanel {
    private double foodTotal;
    private double shoppingTotal;
    private double transportTotal;

    public ExpenseChart(double foodTotal, double shoppingTotal, double transportTotal) {
        this.foodTotal = foodTotal;
        this.shoppingTotal = shoppingTotal;
        this.transportTotal = transportTotal;
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2d = (Graphics2D) g;
        g2d.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        String[] categories = {"Food", "Shopping", "Transport"};
        double[] values = {foodTotal, shoppingTotal, transportTotal};
        Color[] colors = {
            new Color(255, 65, 54),   // Food - Red
            new Color(0, 116, 217),   // Shopping - Blue
            new Color(46, 204, 64)    // Transport - Green
        };

        int width = getWidth();
        int height = getHeight();

        // Chart title
        g2d.setColor(Color.BLACK);
        g2d.setFont(new Font("Arial", Font.BOLD, 22));
        String title = "Expenses by Category";
        FontMetrics titleFm = g2d.getFontMetrics();
        int titleX = (width - titleFm.stringWidth(title)) / 2;
        g2d.drawString(title, titleX, 45);

        // Bar dimensions
        double maxVal = Math.max(foodTotal, Math.max(shoppingTotal, transportTotal));
        int maxBarHeight = height - 150;
        int baseY = height - 60;
        int barWidth = 90;
        int spacing = (width - (3 * barWidth)) / 4;

        // X-axis line
        g2d.setColor(Color.DARK_GRAY);
        g2d.drawLine(30, baseY, width - 30, baseY);

        // Draw bars and labels
        for (int i = 0; i < 3; i++) {
            int barHeight = (maxVal > 0) ? (int) ((values[i] / maxVal) * maxBarHeight) : 0;
            int x = spacing + i * (barWidth + spacing);
            int y = baseY - barHeight;

            // Bar
            g2d.setColor(colors[i]);
            g2d.fillRect(x, y, barWidth, barHeight);

            // Amount above bar
            g2d.setColor(Color.BLACK);
            g2d.setFont(new Font("Arial", Font.BOLD, 14));
            String valStr = String.valueOf(values[i]);
            FontMetrics fm = g2d.getFontMetrics();
            int valX = x + (barWidth - fm.stringWidth(valStr)) / 2;
            g2d.drawString(valStr, valX, y - 8);

            // Category name below bar
            g2d.setFont(new Font("Arial", Font.PLAIN, 14));
            fm = g2d.getFontMetrics();
            int catX = x + (barWidth - fm.stringWidth(categories[i])) / 2;
            g2d.drawString(categories[i], catX, baseY + 25);
        }
    }

    public static void showChart(double food, double shopping, double transport) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Expense Chart");
            frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
            frame.setSize(600, 420);
            frame.setLocationRelativeTo(null);
            frame.add(new ExpenseChart(food, shopping, transport));
            frame.setVisible(true);
        });
    }
}