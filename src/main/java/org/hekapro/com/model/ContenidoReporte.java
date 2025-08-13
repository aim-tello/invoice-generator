package org.hekapro.com.model;

import java.util.List;

import io.quarkus.qute.TemplateData;

@TemplateData
public class ContenidoReporte {

    private static final Integer IVA_RATE = 16; // Assuming 16% IVA
    private static final Integer ISR_RATE = 10; // Assuming 10% ISR

    private String cliente;
    private List<ArticuloPresupuesto> articulos;
    private Boolean hasIva;
    private Boolean hasIsr;
    private Double total;
    private Double subtotal;
    private Double iva;
    private Double isr;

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

    public Boolean getHasIva() {
        return hasIva;
    }

    public void setHasIva(Boolean hasIva) {
        this.hasIva = hasIva;
    }

    public Boolean getHasIsr() {
        return hasIsr;
    }

    public void setHasIsr(Boolean hasIsr) {
        this.hasIsr = hasIsr;
    }

    public Double getTotal() {
        if (total == null) {
            total = getSubtotal() + getIva() + getIsr();
        }
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public Double getSubtotal() {
        if (subtotal == null) {
            subtotal = articulos.stream()
                    .mapToDouble(ArticuloPresupuesto::getTotal)
                    .sum();
        }
        return subtotal;
    }

    public void setSubtotal(Double subtotal) {
        this.subtotal = subtotal;
    }

    public Double getIva() {
        if (iva == null && hasIva != null && hasIva) {
            iva = (getSubtotal() * IVA_RATE / 100);
        }
        return iva;
    }

    public void setIva(Double iva) {
        this.iva = iva;
    }

    public Double getIsr() {
        if (isr == null && hasIsr != null && hasIsr) {
            isr = (getSubtotal() * ISR_RATE / 100);
        }
        return isr;
    }

    public void setIsr(Double isr) {
        this.isr = isr;
    }

    @Override
    public String toString() {
        return "ContenidoReporte [cliente=" + cliente + ", articulos=" + articulos + ", hasIva=" + hasIva
                + ", hasIsr=" + hasIsr + ", total=" + total + ", subtotal=" + subtotal + ", iva=" + iva + ", isr=" + isr
                + "]";
    }

}
