package gt.edu.umg.sanjuan.progra.web_rest_api.modelo;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Producto {

    private String nombre;
    private double precio;
    private String descripcion;


}
