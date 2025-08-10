package org.hekapro.com.model;

public class ArticuloPresupuesto {
    
    String nombre;
    Integer cantidad;
    Integer costoUnitario;
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public Integer getCantidad() {
        return cantidad;
    }
    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }
    public Integer getCostoUnitario() {
        return costoUnitario;
    }
    public void setCostoUnitario(Integer costoUnitario) {
        this.costoUnitario = costoUnitario;
    }
    @Override
    public String toString() {
        return "ArticuloPresupuesto [nombre=" + nombre + ", cantidad=" + cantidad + ", costoUnitario=" + costoUnitario
                + "]";
    }

    
}
