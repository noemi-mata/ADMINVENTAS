package interfaces;

import java.util.List;
import model.Venta;

public interface IVentaDAO {

    boolean registrarVenta(Venta venta);

    List<Venta> obtenerVentasDelDia();

    double obtenerTotalVentasDelDia();

    double obtenerMeta();
}