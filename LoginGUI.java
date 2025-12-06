/**
 * @author Addison Hardee
 * @version 12-05-2025
 *
 */
import javax.swing.*;
import javax.swing.JFrame;
import java.awt.*;
import java.awt.event.*;

public class LoginGUI {
  private JFrame frame;
  private JTextField usernameField;
  private JPasswordField passwordField;
  private JButton loginButton;
  private JButton createButton;
  private LoginManager loginManager;

  public LoginGUI() {
    loginManager = new LoginManager();
    createGUI();
  }
  private void createGUI() {
    frame = new JFrame("Login");
    frame.setSize(500, 500);
    frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

    JLabel message = new JLabel("<html>Please login by entering your username and password.<br>"
    + "To create an account, enter your information and then click create account.");
    message.setFont(new Font("Times New Roman", Font.BOLD, 14));
    frame.add(message, BorderLayout.NORTH);



    JPanel panel = new JPanel(new GridBagLayout());
    GridBagConstraints c = new GridBagConstraints();
    c.insets = new Insets(10, 10, 10, 10);
    c.fill = GridBagConstraints.HORIZONTAL;

    c.gridx = 0;
    c.gridy = 0;
    panel.add(new JLabel("Username:"), c);
    usernameField = new JTextField(20);
    c.gridx = 1;
    panel.add(usernameField, c);

    c.gridx = 0;
    c.gridy = 1;
    panel.add(new JLabel("Password:"), c);
    passwordField = new JPasswordField(20);
    c.gridx = 1;
    panel.add(passwordField, c);


    loginButton = new JButton("Login");
    c.gridx = 0;
    c.gridy = 2;
    panel.add(loginButton, c);

    createButton = new JButton("Create Account");
    c.gridx = 1;
    panel.add(createButton, c);

    frame.add(panel);
    frame.setVisible(true);

    // Login Button Listener
    loginButton.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent ae) {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        if (loginManager.login(username, password)) {
          JOptionPane.showMessageDialog(frame, "Login Successful ✔.");
            new MainGUI(
                    username,
                    new PasswordStorage(),        // your storage class
                    new PasswordManager(),        // your manager class
                    new PasswordGenerator(),      // your generator
                    new PasswordStrength() // strength checker
            );

            frame.dispose();
        } else {
          JOptionPane.showMessageDialog(frame, "Login Failed ⓧ. Account Does Not Exist.");
        }
      }
  });

  // Create Account Button Listener
  createButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent ae) {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        if (loginManager.createAccount(username, password)) {
          JOptionPane.showMessageDialog(frame, "Account Created Successfully ✔.");
        } else {
          JOptionPane.showMessageDialog(frame, "Create Account Failed ⓧ. Account Already Exists.");
        }
    }
  });

  frame.setVisible(true);
}

public static void main(String[] args) {
  SwingUtilities.invokeLater(new Runnable() {
    public void run() {
      new LoginGUI();
    }
  });
}
}

