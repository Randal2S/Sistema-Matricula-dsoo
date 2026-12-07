package com.vista;

import com.matricula.modelo.Estudiante;
import com.matricula.modelo.Persona;
import com.matricula.repositorio.BaseDatosMemoria;
import com.matricula.servicio.AutenticacionServicio;
import java.awt.*;
import javax.swing.*;

public class LoginFrame extends JFrame {
    private JTextField txtCorreo;
    private JPasswordField txtPassword;
    private AutenticacionServicio authServicio;

    public LoginFrame() {
        this.authServicio = new AutenticacionServicio();
        setTitle("Sistema de Matricula - Inicio de Sesion");
        setSize(380, 190);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        inicializarComponentes();
    }

    private void inicializarComponentes() {
        JPanel panelCampos = new JPanel(new GridLayout(2, 2, 8, 8));
        panelCampos.setBorder(BorderFactory.createEmptyBorder(15, 15, 10, 15));

        panelCampos.add(new JLabel("Correo:"));
        txtCorreo = new JTextField("randal@unsa.edu.pe");
        panelCampos.add(txtCorreo);

        panelCampos.add(new JLabel("Contrasena:"));
        txtPassword = new JPasswordField("1234");
        panelCampos.add(txtPassword);

        JButton btnIngresar = new JButton("Ingresar");
        btnIngresar.addActionListener(e -> intentarLogin());

        JPanel panelBoton = new JPanel();
        panelBoton.setBorder(BorderFactory.createEmptyBorder(0, 15, 15, 15));
        panelBoton.add(btnIngresar);

        add(panelCampos, BorderLayout.CENTER);
        add(panelBoton, BorderLayout.SOUTH);
    }

    private void intentarLogin() {
        String correo = txtCorreo.getText().trim();
        String password = new String(txtPassword.getPassword());

        Persona usuario = authServicio.iniciarSesion(BaseDatosMemoria.listarUsuarios(), correo, password);
        if (usuario == null) {
            JOptionPane.showMessageDialog(this, "Correo o contrasena incorrectos.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (usuario instanceof Estudiante) {
            new EstudianteFrame((Estudiante) usuario, this).setVisible(true);
            this.setVisible(false);
        } else {
            JOptionPane.showMessageDialog(this, "Bienvenido, " + usuario.getNombres() + " (" + usuario.getClass().getSimpleName() + ")");
        }
    }
}