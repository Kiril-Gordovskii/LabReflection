import javax.swing.*;
import java.awt.*;

public class GUIApp {
    public static void main(String[] args) {

        JFrame frame = new JFrame("Type Descriptor");
        frame.setSize(700, 600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField inputField = new JTextField();
        JButton button = new JButton("Аналізувати");
        JTextArea outputArea = new JTextArea();

        outputArea.setEditable(false);

        button.addActionListener(e -> {
            String className = inputField.getText();
            String result = TypeDescriptor.describeType(className);
            outputArea.setText(result);
        });

        frame.setLayout(new BorderLayout());
        frame.add(inputField, BorderLayout.NORTH);
        frame.add(button, BorderLayout.CENTER);
        frame.add(new JScrollPane(outputArea), BorderLayout.SOUTH);

        frame.setVisible(true);
    }
}