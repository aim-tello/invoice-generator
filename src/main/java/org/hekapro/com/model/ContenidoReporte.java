package org.hekapro.com.model;

import java.util.List;

public class ContenidoReporte {
    
    String cliente;
    List<ArticuloPresupuesto> articulos;
    Boolean iva;
    Boolean isr;
    public String getCliente() {
        return cliente;
    }
    public void setCliente(String cliente) {
        this.cliente = cliente;
    }
    public List<ArticuloPresupuesto> getArticulos() {
        return articulos;
    }
    public void setArticulos(List<ArticuloPresupuesto> articulos) {
        this.articulos = articulos;
    }
    public Boolean getIva() {
        return iva;
    }
    public void setIva(Boolean iva) {
        this.iva = iva;
    }
    public Boolean getIsr() {
        return isr;
    }
    public void setIsr(Boolean isr) {
        this.isr = isr;
    }
    @Override
    public String toString() {
        return "ContenidoReporte [cliente=" + cliente + ", articulos=" + articulos + ", iva=" + iva + ", isr=" + isr
                + "]";
    }

    
}
