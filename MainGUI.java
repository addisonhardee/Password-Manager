/**
 * @author Addison Hardee
 * @version 12-05-2025
 *
 */
import javax.swing.*;
import javax.swing.border.Border;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MainGUI {
    private JFrame frame;
    private String username;
    private PasswordStorageInterface storage;
    private PasswordManagerInterface manager;
    private PasswordGeneratorInterface generator;
    private PasswordStrengthInterface strengthChecker;

    public MainGUI(String username, PasswordStorageInterface storage, PasswordManagerInterface manager,
                        PasswordGeneratorInterface generator, PasswordStrengthInterface strengthChecker) {
        this.username = username;
        this.storage = storage;
        this.manager = manager;
        this.generator = generator;
        this.strengthChecker = strengthChecker;
        createGUI();
    }

    private void createGUI() {
        frame = new JFrame("Password Manager Dashboard");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 400);



        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));

        JButton findButton = new JButton("Find Password");
        findButton.setFocusPainted(false);
        findButton.setBackground(new Color(255,182,193));

        JButton enterButton = new JButton("Enter New Password");
        enterButton.setFocusPainted(false);
        enterButton.setBackground(new Color(253,150,150));

        JButton removeButton = new JButton("Remove Password");
        removeButton.setFocusPainted(false);
        removeButton.setBackground(new Color(173,216,230));

        JButton generateButton = new JButton("Generate New Password");
        generateButton.setFocusPainted(false);
        generateButton.setBackground(new Color(189,252,201));

        JButton checkStrengthButton = new JButton("Check Password Strength");
        checkStrengthButton.setFocusPainted(false);
        checkStrengthButton.setBackground(new Color(230,230,250));



        // Find Password
        findButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                String website = JOptionPane.showInputDialog(frame, "Enter website/service:");
                if (website != null && !website.isBlank()) {
                    PasswordEntry entry = storage.findbyWebsite(username, website);
                    if (entry != null) {
                        JOptionPane.showMessageDialog(frame,
                                "Username: " + entry.getUsername() + "\n" +
                                        "Email: " + entry.getEmail() + "\n" +
                                        "Password: " + entry.getPassword());
                    } else {
                        JOptionPane.showMessageDialog(frame, "No entry found for " + website);
                    }
                }
            }
        });


        // Enter New Password
        enterButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                String website = JOptionPane.showInputDialog(frame, "Enter website:");
                if (website == null || website.isBlank()) {
                    return;
                }
                PasswordEntry existingEntry = storage.findbyWebsite(username, website);
                if (existingEntry != null) {
                    JOptionPane.showMessageDialog(frame,
                            "An entry for this website already exists!\n" +
                                    "Username: " + existingEntry.getUsername() + "\n" +
                                    "Email: " + existingEntry.getEmail() + "\n" +
                                    "Password: " + existingEntry.getPassword(),
                            "Duplicate Website", JOptionPane.WARNING_MESSAGE);
                    return;
                }
                String siteusername = JOptionPane.showInputDialog(frame, "Enter username:");
                String email = JOptionPane.showInputDialog(frame, "Enter email:");
                String password = JOptionPane.showInputDialog(frame, "Enter password:");
                JOptionPane.showMessageDialog(frame, "Password entry saved.");
                PasswordEntry entry = new PasswordEntry(username, website, siteusername, email, password);
                manager.addPassword(entry);
                storage.saveEntry(username, entry);
            }

        });

        // Remove Password
        removeButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                String website = JOptionPane.showInputDialog(frame, "Enter website to remove:");
                if (website == null || website.isBlank()) {
                    return;
                }

                PasswordEntry entry = storage.findbyWebsite(username, website);
                if (entry == null) {
                    JOptionPane.showMessageDialog(frame, "No entry found for " + website,
                            "Remove Password", JOptionPane.WARNING_MESSAGE);
                } else {
                    int confirm = JOptionPane.showConfirmDialog(frame,
                            "Are you sure you want to remove the password for " + website + "?",
                            "Confirm Removal", JOptionPane.YES_NO_OPTION);
                    if (confirm == JOptionPane.YES_OPTION) {
                        storage.removeEntry(username, entry); // remove from storage
                        JOptionPane.showMessageDialog(frame, "Password for " + website + " removed successfully.");
                    }
                }
            }
        });



        // Generate New Password
        generateButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                String hold = JOptionPane.showInputDialog(frame, "Enter password length:");
                if (hold == null) {
                    return;
                }
                int len;
                try {
                    len = Integer.parseInt(hold);
                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(frame, "Invalid password length. " +
                            "Please enter a valid number: ");
                    return;
                }
                int up = JOptionPane.showConfirmDialog(frame, "Include uppercase letters?", "Options", JOptionPane.YES_NO_OPTION);
                int nums = JOptionPane.showConfirmDialog(frame, "Include numbers?", "Options", JOptionPane.YES_NO_OPTION);
                int special = JOptionPane.showConfirmDialog(frame, "Include special characters?", "Options", JOptionPane.YES_NO_OPTION);
                final String generated = generator.generate(len,
                        up == JOptionPane.YES_OPTION,
                        nums == JOptionPane.YES_OPTION,
                        special == JOptionPane.YES_OPTION
            );
                    JDialog dialog = new JDialog(frame, "Password Generated", true);
                    JPanel panel = new JPanel(new BorderLayout());

                    panel.add(new JLabel("Generated Password: " + generated), BorderLayout.CENTER);
                    JButton saveButton = new JButton("Save Password");
                    JButton anotherButton = new JButton("Generate Another Password");
                    JButton cancelButton = new JButton("Cancel");

                    JPanel buttonPanel = new JPanel(new  FlowLayout());
                    buttonPanel.add(saveButton);
                    buttonPanel.add(anotherButton);
                    buttonPanel.add(cancelButton);

                    panel.add(buttonPanel, BorderLayout.SOUTH);
                    dialog.add(panel);
                    dialog.pack();

                    saveButton.addActionListener(new ActionListener() {
                        public void actionPerformed(ActionEvent ae) {
                            String website = JOptionPane.showInputDialog(dialog, "Enter website:");
                            String siteUsername = JOptionPane.showInputDialog(dialog, "Enter username:");
                            String email = JOptionPane.showInputDialog(dialog, "Enter email:");

                            PasswordEntry entry = new PasswordEntry(username, website, siteUsername, email, generated);
                            manager.addPassword(entry);
                            storage.saveEntry(username, entry);

                            JOptionPane.showMessageDialog(frame, "Password Saved.");
                            dialog.dispose();
                        }
                    });
                    anotherButton.addActionListener(new ActionListener() {
                        public void actionPerformed(ActionEvent ae) {
                            dialog.dispose();
                            generateButton.doClick();
                        }
                    });
                    cancelButton.addActionListener(new ActionListener() {
                        public void actionPerformed(ActionEvent ae) {
                            dialog.dispose();
                        }
                    });
                dialog.setVisible(true);
            }
        });


        // Check Strength Button
        checkStrengthButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent ae) {
                String password = JOptionPane.showInputDialog(frame, "Enter password to check strength:");
                int score = 0;
                if (password != null && !password.isBlank()) {
                    score = strengthChecker.evaluateStrength(password);
                }
                JProgressBar bar = new JProgressBar(0, 100);
                bar.setValue(score);
                bar.setStringPainted(true);
                JOptionPane.showMessageDialog(frame, bar, "Password strength Score: ",
                        JOptionPane.PLAIN_MESSAGE);
            }
        });

        centerPanel.add(findButton);
        centerPanel.add(enterButton);
        centerPanel.add(generateButton);
        centerPanel.add(checkStrengthButton);
        frame.add(centerPanel,  BorderLayout.CENTER);

        findButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        enterButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        removeButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        generateButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        checkStrengthButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        centerPanel.add(findButton);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        centerPanel.add(enterButton);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        centerPanel.add(removeButton);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        centerPanel.add(generateButton);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));

        centerPanel.add(checkStrengthButton);
        centerPanel.add(Box.createRigidArea(new Dimension(0, 10)));


        JLabel welcomeLabel = new JLabel("Welcome " + username + " to your password dashboard. Please select from the options below");
        frame.add(welcomeLabel, BorderLayout.NORTH);
        frame.setVisible(true);
    }
}

