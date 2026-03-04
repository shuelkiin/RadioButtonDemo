import javax.swing.*;
import java.awt.*;
import java.io.File;

public class RadioButtonDemo extends JFrame {

    private JLabel imageLabel;

    public RadioButtonDemo() {

        setTitle("RadioButtonDemo");
        setSize(650, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // LEFT PANEL (RADIO BUTTONS)
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));

        JRadioButton bird = new JRadioButton("Bird");
        JRadioButton cat = new JRadioButton("Cat");
        JRadioButton dog = new JRadioButton("Dog");
        JRadioButton rabbit = new JRadioButton("Rabbit");
        JRadioButton pig = new JRadioButton("Pig");

        ButtonGroup group = new ButtonGroup();
        group.add(bird);
        group.add(cat);
        group.add(dog);
        group.add(rabbit);
        group.add(pig);

        leftPanel.add(bird);
        leftPanel.add(cat);
        leftPanel.add(dog);
        leftPanel.add(rabbit);
        leftPanel.add(pig);

        // RIGHT PANEL (IMAGE DISPLAY)
        imageLabel = new JLabel("Select a pet", JLabel.CENTER);

        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.add(imageLabel);

        setLayout(new GridLayout(1, 2));
        add(leftPanel);
        add(rightPanel);

        // BUTTON EVENTS
        bird.addActionListener(e -> showPet("Bird", "images/bird.png"));
        cat.addActionListener(e -> showPet("Cat", "images/cat.png"));
        dog.addActionListener(e -> showPet("Dog", "images/dog.png"));
        rabbit.addActionListener(e -> showPet("Rabbit", "images/rabbit.png"));
        pig.addActionListener(e -> showPet("Pig", "images/pig.png"));

        // DEFAULT
        pig.setSelected(true);
        showPet("Pig", "images/pig.png");
    }

    private void showPet(String petName, String path) {

        JOptionPane.showMessageDialog(this, "You selected: " + petName);

        String[] paths = {
                path,
                "../" + path
        };

        ImageIcon icon = null;

        for (String p : paths) {

            File file = new File(p);

            if (file.exists()) {

                icon = new ImageIcon(file.getAbsolutePath());

                if (icon.getIconWidth() > 0) {

                    Image scaled = icon.getImage().getScaledInstance(300, 250, Image.SCALE_SMOOTH);
                    imageLabel.setText("");
                    imageLabel.setIcon(new ImageIcon(scaled));
                    return;

                }

            }

        }

        imageLabel.setIcon(null);
        imageLabel.setText("<html><center>Image not found<br>" + path + "</center></html>");

    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new RadioButtonDemo().setVisible(true);
        });

    }

}