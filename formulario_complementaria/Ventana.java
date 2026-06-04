/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package formulario_complementaria;

/**
 *
 * @author pedro
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
public class Ventana extends JFrame
{
 private JTextField txtEmail, txtNombre;
    private JPasswordField txtPassword;
    private JRadioButton rbMale, rbFemale;
    private JButton btnSubmit;
    private crud controlador;

    public Ventana() {
        controlador = new crud();
        initComponents();
    }

    private void initComponents() {
        setTitle("Registration");
        setSize(450, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(null);

        JLabel lblTitle = new JLabel("Registration", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitle.setBounds(50, 20, 350, 40);
        add(lblTitle);

        JRadioButton rbPersonal = new JRadioButton("Personal", true);
        JRadioButton rbCompany = new JRadioButton("Company");
        ButtonGroup bgTipo = new ButtonGroup();
        bgTipo.add(rbPersonal); bgTipo.add(rbCompany);
        rbPersonal.setBounds(80, 80, 100, 30);
        rbCompany.setBounds(200, 80, 100, 30);
        add(rbPersonal); add(rbCompany);

       
        JLabel lblEmail = new JLabel("Email");
        lblEmail.setBounds(80, 130, 100, 25);
        add(lblEmail);
        txtEmail = new JTextField();
        txtEmail.setBounds(80, 155, 280, 35);
        add(txtEmail);

        
        JLabel lblName = new JLabel("Name");
        lblName.setBounds(80, 200, 100, 25);
        add(lblName);
        txtNombre = new JTextField();
        txtNombre.setBounds(80, 225, 280, 35);
        add(txtNombre);

        
        JLabel lblPassword = new JLabel("Password");
        lblPassword.setBounds(80, 270, 100, 25);
        add(lblPassword);
        txtPassword = new JPasswordField();
        txtPassword.setBounds(80, 295, 280, 35);
        add(txtPassword);

        
        JLabel lblGenero = new JLabel("Gender:");
        lblGenero.setBounds(80, 350, 100, 25);
        add(lblGenero);

        rbMale = new JRadioButton("Male", true);
        rbFemale = new JRadioButton("Female");
        ButtonGroup bgGenero = new ButtonGroup();
        bgGenero.add(rbMale); bgGenero.add(rbFemale);
        rbMale.setBounds(80, 375, 80, 25);
        rbFemale.setBounds(170, 375, 80, 25);
        add(rbMale); add(rbFemale);

        JLabel lblPrivacy = new JLabel("<html>By clicking Register, you agree on our <a href=''>Privacy Policy</a> for W3Docs.</html>");
        lblPrivacy.setBounds(50, 415, 350, 40);
        add(lblPrivacy);

        btnSubmit = new JButton("Submit");
        btnSubmit.setBounds(120, 470, 200, 40);
        btnSubmit.setBackground(new Color(0, 123, 255));
        btnSubmit.setForeground(Color.WHITE);
        btnSubmit.setFont(new Font("Arial", Font.BOLD, 16));
        btnSubmit.addActionListener(this::registrarUsuario);
        add(btnSubmit);
    }

    private void registrarUsuario(ActionEvent e) {
        String email = txtEmail.getText().trim();
        String nombre = txtNombre.getText().trim();
        String password = new String(txtPassword.getPassword());
        String genero = rbMale.isSelected() ? "Male" : "Female";

        if (email.isEmpty() || nombre.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Todos los campos son obligatorios", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        boolean exito = controlador.registrarUsuario(email, nombre, password, genero);
        
        if (exito) {
            JOptionPane.showMessageDialog(this, "¡Registro exitoso!", "Éxito", JOptionPane.INFORMATION_MESSAGE);
            limpiarCampos();
        } else {
            JOptionPane.showMessageDialog(this, "Error al registrar. El correo ya puede estar en uso.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void limpiarCampos() {
        txtEmail.setText("");
        txtNombre.setText("");
        txtPassword.setText("");
    }
}
