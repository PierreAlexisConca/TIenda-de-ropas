package vallegrade.edu.pe.service;

import vallegrade.edu.pe.model.Producto;

public class ProductoService {
    public boolean validar(Producto p) {
        return p.getPrecio() > 0 && !p.getNombre().isEmpty();
    }
}