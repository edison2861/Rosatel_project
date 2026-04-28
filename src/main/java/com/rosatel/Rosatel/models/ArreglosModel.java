package com.rosatel.Rosatel.models;
import jakarta.persistence.*;
//nuevo

@Entity
@Table(name="clientes")

public class ArreglosModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idprod_oca;
    
     @Column(name = "usuario_id", unique = true, nullable = false)
    private String sku;
    private String nombre_prod;
    
    private Integer precio;
    
    private char descripcion;

    public String getNombre_prod() {
        return nombre_prod;
    }
    public void setNombre_prod(String nombre_prod) {
        this.nombre_prod = nombre_prod;
    }

    public Integer getPrecio() {
        return precio;
    }
    public void setPrecio(Integer precio) {
        this.precio = precio;
    }

    public char getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(char descripcion) {
        this.descripcion = descripcion;
    }
}


