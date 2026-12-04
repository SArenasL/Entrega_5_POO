package com.mycompany.ejercicio_resuelto_8_5;

import javax.swing.SwingUtilities;

public class Principal {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            Hotel hotel = new Hotel();

            VentanaPrincipal ventana =
                    new VentanaPrincipal(hotel);

            ventana.setVisible(true);
        });
    }
}