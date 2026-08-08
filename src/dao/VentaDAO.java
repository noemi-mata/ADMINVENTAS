package dao;

import database.Conexion;
import interfaces.IVentaDAO;
import model.Venta;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class VentaDAO implements IVentaDAO {

    @Override
    public boolean registrarVenta(Venta venta) {

        String sql =
                "INSERT INTO Ventas (monto) VALUES (?)";

        try (
            Connection conexion = Conexion.conectar();
            PreparedStatement ps =
                    conexion.prepareStatement(sql)
        ) {

            if (conexion == null) {
                return false;
            }

            ps.setDouble(1, venta.getMonto());

            ps.executeUpdate();

            return true;

        } catch (Exception e) {

            System.out.println(
                    "Error al registrar venta: "
                    + e.getMessage()
            );

            return false;
        }
    }

    @Override
    public List<Venta> obtenerVentasDelDia() {

        List<Venta> ventas = new ArrayList<>();

        String sql =
                "SELECT id, monto, " +
                "CONVERT(VARCHAR, fecha, 120) AS fecha " +
                "FROM Ventas " +
                "WHERE CAST(fecha AS DATE) = " +
                "CAST(GETDATE() AS DATE) " +
                "ORDER BY id DESC";

        try (
            Connection conexion = Conexion.conectar();
            PreparedStatement ps =
                    conexion.prepareStatement(sql)
        ) {

            if (conexion == null) {
                return ventas;
            }

            try (ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Venta venta = new Venta();

                    venta.setId(
                            rs.getInt("id")
                    );

                    venta.setMonto(
                            rs.getDouble("monto")
                    );

                    venta.setFecha(
                            rs.getString("fecha")
                    );

                    ventas.add(venta);
                }
            }

        } catch (Exception e) {

            System.out.println(
                    "Error al obtener ventas: "
                    + e.getMessage()
            );
        }

        return ventas;
    }

    @Override
    public double obtenerTotalVentasDelDia() {

        double total = 0;

        String sql =
                "SELECT ISNULL(SUM(monto), 0) AS total " +
                "FROM Ventas " +
                "WHERE CAST(fecha AS DATE) = " +
                "CAST(GETDATE() AS DATE)";

        try (
            Connection conexion = Conexion.conectar();
            PreparedStatement ps =
                    conexion.prepareStatement(sql)
        ) {

            if (conexion == null) {
                return 0;
            }

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    total = rs.getDouble("total");
                }
            }

        } catch (Exception e) {

            System.out.println(
                    "Error al calcular total: "
                    + e.getMessage()
            );
        }

        return total;
    }

    @Override
    public double obtenerMeta() {

        double meta = 0;

        String sql =
                "SELECT TOP 1 meta " +
                "FROM Metas " +
                "ORDER BY id DESC";

        try (
            Connection conexion = Conexion.conectar();
            PreparedStatement ps =
                    conexion.prepareStatement(sql)
        ) {

            if (conexion == null) {
                return 0;
            }

            try (ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {

                    meta = rs.getDouble("meta");
                }
            }

        } catch (Exception e) {

            System.out.println(
                    "Error al obtener meta: "
                    + e.getMessage()
            );
        }

        return meta;
    }
}