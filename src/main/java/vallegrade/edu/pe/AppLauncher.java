package vallegrade.edu.pe;

import vallegrade.edu.pe.view.FrmProducto;

import javax.swing.*;

public class AppLauncher {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            FrmProducto vista = new FrmProducto();
            vista.setVisible(true);
        });
    }
}