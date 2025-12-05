import javax.swing.*;
import javax.swing.JFrame;

public class LoginGUI {
  private JFram frame;
  private JTextField usernameField;
  private JPasswordField passwordField;
  private JButton loginButton;
  private JButton createButton;
  private LoginManager loginManager;

  public LoginGUI {
    loginManager = new Loginmanager();
    createGUI();
  }
  private static void createGUI() {
    frame = new JFrame("Login");
    frame.setSize(300, 150);
    frame.setDefaulCloseOperation(JFrame.DISPOE_ON_CLOSE);
    JPanel panel = new JPanel()l
    panel.setLayout(new FlowLayout());

    panel.add(NewJLabel("Username:"));
    passwordField = new JTextField(15);
    panel.add(usernameField);

    panel.add(NewJLabel("Password:"));
    passwordField = new JPasswordField(15);
    panel.add(passwordField);

    loginButton = newJbutton("Login");
    createButton = new JButton("Create Account");

    panel.add(loginButton);
    panel.add(createButton);

    loginButton.addActionListener(new ActionListener() {
      public void actionPerformed(ActionEvent ae) {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        if (loginManager.login(username, password)) {
          JOptionPaane.showMessageDialog(frame, "Login Successful ✔.");
        } else {
          JOptionPaane.showMessageDialog(frame, "Login Failed ⓧ. Account Does Not Exist.");
        }
    }
  });
  createButton.addActionListener(new ActionListener() {
    public void actionPerformed(ActionEvent ae) {
        String username = usernameField.getText();
        String password = new String(passwordField.getPassword());

        if (loginManager.createAccount(username, password)) {
          JOptionPaane.showMessageDialog(frame, "Account Created Successfully ✔.");
        } else {
          JOptionPaane.showMessageDialog(frame, "Create Account Failed ⓧ. Account Already Exists.");
        }
    }
  });

  frame.add(panel);
  frame.setVisible(true);
}

public static void main(String[] args) {
  SwingUtilities.invokeLater(new Runnable() {
    public void run() {
      new LoginGUI;
    }
  });
}
}
