import javax.swing.*;
import java.awt.*;

public class LayoutsReviews extends JFrame {
    JLabel lbName = new JLabel("Name:");
    JTextField tfName = new JTextField(10);
    JButton btbOk = new JButton("Ok");

    public LayoutsReviews()
    {
        setLayout(new FlowLayout());
        add(lbName);add(tfName); add(btbOk);

        setSize(400, 320);
        setVisible(true);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    public static void main(String[] args) {
        new LayoutsReviews();
    }
}
