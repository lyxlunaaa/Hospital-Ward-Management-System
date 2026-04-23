package hospitalward;

import javax.swing.*;
import java.awt.*;
import java.util.Arrays;

public class LoginFrame extends JFrame {
    public LoginFrame() {
        setTitle("Hospital System Login");
        setSize(300, 150);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null); 

        JPanel panel = new JPanel(new GridLayout(3, 1));
        JTextField codeField = new JTextField();
        JButton loginBtn = new JButton("Login");
        JLabel message = new JLabel("", SwingConstants.CENTER);

        panel.add(new JLabel("Enter Access Code:"));
        panel.add(codeField);
        panel.add(loginBtn);
        add(panel, BorderLayout.CENTER);
        add(message, BorderLayout.SOUTH);
        setVisible(true);

        loginBtn.addActionListener(e -> {
            String code = codeField.getText();
            if (UserManager.isAdmin(code)) {
                dispose();
                new AdminFrame();
            } else if (UserManager.isDoctor(code)) {
                dispose();
                new DoctorFrame(UserManager.getDoctorName(code));
            } else {
                message.setText("Invalid access code.");
            }
        });
    }
}
