package vallegrade.edu.pe.controller;

import java.util.List;
import vallegrade.edu.pe.model.Producto;
import vallegrade.edu.pe.model.ProductoDAO;

public class ProductoController {
    private ProductoDAO dao;

    public ProductoController() {
        dao = new ProductoDAO();
    }

    public List<Producto> obtenerProductos() {
        return dao.listar();
    }
}