import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class RegistrationForm extends JFrame {

    JLabel title, nameLabel, emailLabel, passLabel, genderLabel, countryLabel;
    JTextField nameField, emailField;
    JPasswordField passField;
    JRadioButton male, female;
    JComboBox<String> countryBox;
    JButton registerBtn, resetBtn;
    JTextArea output;
    ButtonGroup bg;

    public RegistrationForm() {
        setTitle("Registration Form");
        setSize(450, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);

        title = new JLabel("User Registration Form");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setBounds(110, 20, 250, 30);
        add(title);

        nameLabel = new JLabel("Full Name:");
        nameLabel.setBounds(50, 80, 100, 25);
        add(nameLabel);

        nameField = new JTextField();
        nameField.setBounds(150, 80, 200, 25);
        add(nameField);

        emailLabel = new JLabel("Email:");
        emailLabel.setBounds(50, 120, 100, 25);
        add(emailLabel);

        emailField = new JTextField();
        emailField.setBounds(150, 120, 200, 25);
        add(emailField);

        passLabel = new JLabel("Password:");
        passLabel.setBounds(50, 160, 100, 25);
        add(passLabel);

        passField = new JPasswordField();
        passField.setBounds(150, 160, 200, 25);
        add(passField);

        genderLabel = new JLabel("Gender:");
        genderLabel.setBounds(50, 200, 100, 25);
        add(genderLabel);

        male = new JRadioButton("Male");
        male.setBounds(150, 200, 70, 25);
        add(male);

        female = new JRadioButton("Female");
        female.setBounds(230, 200, 80, 25);
        add(female);

        bg = new ButtonGroup();
        bg.add(male);
        bg.add(female);

        countryLabel = new JLabel("Country:");
        countryLabel.setBounds(50, 240, 100, 25);
        add(countryLabel);

        String countries[] = {"Select", "Tanzania", "Kenya", "Uganda", "USA"};
        countryBox = new JComboBox<>(countries);
        countryBox.setBounds(150, 240, 200, 25);
        add(countryBox);

        registerBtn = new JButton("Register");
        registerBtn.setBounds(100, 290, 100, 30);
        add(registerBtn);

        resetBtn = new JButton("Reset");
        resetBtn.setBounds(220, 290, 100, 30);
        add(resetBtn);

        output = new JTextArea();
        output.setBounds(50, 340, 320, 100);
        output.setEditable(false);
        add(output);

        registerBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                String name = nameField.getText();
                String email = emailField.getText();
                String pass = new String(passField.getPassword());
                String gender = male.isSelected() ? "Male" : female.isSelected() ? "Female" : "Not Selected";
                String country = countryBox.getSelectedItem().toString();

                output.setText("Registration Successful!\n");
                output.append("Name: " + name + "\n");
                output.append("Email: " + email + "\n");
                output.append("Gender: " + gender + "\n");
                output.append("Country: " + country);
            }
        });

        resetBtn.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                nameField.setText("");
                emailField.setText("");
                passField.setText("");
                bg.clearSelection();
                countryBox.setSelectedIndex(0);
                output.setText("");
            }
        });

        setVisible(true);
    }

    public static void main(String[] args) {
        new RegistrationForm();
    }
}