package com.gestion.empleados.model;

public record DataEmpleado(Long legajo, String nombreEmpleado, String apellidoEmpleado, String cargo, String sucursal, int antiguedadAnios) {
}
