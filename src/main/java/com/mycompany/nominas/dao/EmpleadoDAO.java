package com.mycompany.nominas.dao;

import com.mycompany.nominas.model.Empleado;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

@Repository
public class EmpleadoDAO {
    private static final RowMapper<Empleado> EMPLEADO = (rs, posicion) ->
            new Empleado(rs.getString("dni"), rs.getString("nombre"),
                    rs.getString("sexo").charAt(0), rs.getInt("categoria"), rs.getInt("anyos"));

    private final JdbcTemplate jdbc;

    public EmpleadoDAO(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public List<Empleado> obtenerTodos() {
        return buscar(null, null, null, null, null);
    }

    public List<Empleado> buscar(String dni, String nombre, String sexo, Integer categoria, Integer anyos) {
        StringBuilder sql = new StringBuilder("""
                SELECT dni, nombre, sexo, categoria, anyos FROM empleados WHERE 1 = 1
                """);
        List<Object> parametros = new ArrayList<>();

        if (dni != null && !dni.isBlank()) {
            sql.append(" AND dni LIKE ?");
            parametros.add("%" + dni.strip() + "%");
        }
        if (nombre != null && !nombre.isBlank()) {
            sql.append(" AND nombre LIKE ?");
            parametros.add("%" + nombre.strip() + "%");
        }
        if (sexo != null && !sexo.isBlank()) {
            sql.append(" AND sexo = ?");
            parametros.add(sexo.strip());
        }
        if (categoria != null) {
            sql.append(" AND categoria = ?");
            parametros.add(categoria);
        }
        if (anyos != null) {
            sql.append(" AND anyos = ?");
            parametros.add(anyos);
        }

        sql.append(" ORDER BY dni");
        return jdbc.query(sql.toString(), EMPLEADO, parametros.toArray());
    }

    public Optional<BigDecimal> obtenerSalarioPorDni(String dni) {
        return jdbc.query("SELECT sueldo FROM nominas WHERE dni = ?",
                rs -> rs.next() ? Optional.ofNullable(rs.getBigDecimal("sueldo")) : Optional.empty(),
                dni);
    }
}
