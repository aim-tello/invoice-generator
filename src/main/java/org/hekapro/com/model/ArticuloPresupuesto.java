package org.hekapro.com.model;

import io.quarkus.qute.TemplateData;

@TemplateData
public class ArticuloPresupuesto {

    private String nombre;
    private Integer cantidad;
    private Double costoUnitario;
    private Double total;

    public ArticuloPresupuesto() {
    }

    public ArticuloPresupuesto(String string, int i, double j) {
        this.nombre = string;
        this.cantidad = i;
        this.costoUnitario = j;
    }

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

    public Double getCostoUnitario() {
        return costoUnitario;
    }

    public void setCostoUnitario(Double costoUnitario) {
        this.costoUnitario = costoUnitario;
    }

    public Double getTotal() {
        if (total == null) {
            total = cantidad * costoUnitario;
        }
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    @Override
    public String toString() {
        return "ArticuloPresupuesto [nombre=" + nombre + ", cantidad=" + cantidad + ", costoUnitario=" + costoUnitario
                + ", total=" + total + "]";
    }

}
