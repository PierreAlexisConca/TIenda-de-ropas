package vallegrade.edu.pe.view;

import vallegrade.edu.pe.controller.ProductoController;
import vallegrade.edu.pe.model.Producto;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class FrmProducto extends JFrame {
    private JTable tabla;
    private DefaultTableModel modelo;
    private JButton btnActualizar;
    private ProductoController controller;

    public FrmProducto() {
        controller = new ProductoController();
        setTitle("Lista de ropas");
        setSize(400, 300);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        modelo = new DefaultTableModel(new String[]{"ID", "Nombre", "Precio"}, 0);
        tabla = new JTable(modelo);
        JScrollPane scroll = new JScrollPane(tabla);

        btnActualizar = new JButton("Actualizar");
        btnActualizar.addActionListener(e -> cargarDatos());

        add(scroll, BorderLayout.CENTER);
        add(btnActualizar, BorderLayout.SOUTH);

        cargarDatos();
    }

    private void cargarDatos() {
        modelo.setRowCount(0);
        List<Producto> productos = controller.obtenerProductos();
        for (Producto p : productos) {
            modelo.addRow(new Object[]{p.getId(), p.getNombre(), p.getPrecio()});
        }
    }
}