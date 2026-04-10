package com.hibernate.ferreteria.DTOs;

public class ArticulosDTO {
    private Long id;
    private String nombreArticulo;
    private double precio;
    private Integer existencia;

    public ArticulosDTO(Long id, String nombreArticulo, double precio, Integer existencia) {
        this.id = id;
        this.nombreArticulo = nombreArticulo;
        this.precio = precio;
        this.existencia = existencia;
    }
    
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getNombreArticulo() {
        return nombreArticulo;
    }
    public void setNombreArticulo(String nombreArticulo) {
        this.nombreArticulo = nombreArticulo;
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    public Integer getExistencia() {
        return existencia;
    }
    public void setExistencia(Integer existencia) {
        this.existencia = existencia;
    }

    @Override
    public String toString() {
        return "ArticulosDTO [id=" + id + ", nombreArticulo=" + nombreArticulo + ", precio=" + precio + ", existencia="
                + existencia + "]";
    }
    
    

}
