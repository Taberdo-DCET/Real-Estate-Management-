package view;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class RegisterPanel extends JPanel implements ActionListener {
    private JLabel header, greeting, name, pass, cpass;
    private JTextField username, password, confirmpassword;
    private JButton register;

    public RegisterPanel(){
        setLayout(null);


        header = new JLabel("Registration Panel");
        header.setBounds(550, 10, 200, 20);
        add(header);

        greeting = new JLabel("Good Day, Welcome!");
        greeting.setBounds(545, 50, 200, 20);
        add(greeting);

        name = new JLabel("Username: ");
        name.setBounds(410, 120, 100, 20);
        add(name);

        pass = new JLabel("Password: ");
        pass.setBounds(410, 150, 100, 20);
        add(pass);

        cpass = new JLabel(" Confirm Password: ");
        cpass.setBounds(360, 180, 200, 20);
        add(cpass);


        username = new JTextField();
        username.setBounds(510, 120, 250, 20);
        add(username);

        password = new JTextField();
        password.setBounds(510, 150, 250, 20);
        add(password);

        confirmpassword = new JTextField();
        confirmpassword.setBounds(510, 180, 250, 20);
        add(confirmpassword);



        register = new JButton("Register");
        register.setBounds(550, 240, 90, 30);
        register.addActionListener(this);
        add(register);



    }

    @Override
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == register){
            String usrnm = username.getText().trim();
            String key = password.getText().trim();
            String ckey = confirmpassword.getText().trim();





            if (usrnm.isEmpty() || key.isEmpty() || ckey.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill out all text fields", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            else if (!usrnm.equals("admin")){
                JOptionPane.showMessageDialog(this, "Please input \"admin\" in username text field", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            else if (!key.equals("123")){
                JOptionPane.showMessageDialog(this, "Please input \"123\" in password text field", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }

            else if (!ckey.equals(key)){
                JOptionPane.showMessageDialog(this, "Password does not match", "Input Error", JOptionPane.ERROR_MESSAGE);
                return;
            }



            else {


                JOptionPane.showMessageDialog(this, "Registration Successful", "Registered!", JOptionPane.INFORMATION_MESSAGE);

                username.setText("");
                password.setText("");
                confirmpassword.setText("");
            }
        }
    }
}
