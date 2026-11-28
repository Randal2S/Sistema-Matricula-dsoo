//Prueba numero 3(avance).
package com.matricula;

import com.matricula.repositorio.DatosIniciales;
import com.vista.LoginFrame;
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        DatosIniciales.cargar();
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}