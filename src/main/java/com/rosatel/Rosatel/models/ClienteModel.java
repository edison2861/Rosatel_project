package com.rosatel.Rosatel.models;

import jakarta.persistence.*;

@Entity
@Table(name = "clientes")
public class ClienteModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "usuario_id", unique = true, nullable = false)
    private Long usuarioId;

    private String nombre;
    private String apellido;
    private String telefono;
    private String direccion;

    
    public void setid (Long id){
        this.id =id;
    }

    public Long getid (){
        return id;
    }
   
    public void setnombre (String nombre){
        this.nombre = nombre;
    }

    public String getnombre (){
        return nombre;
    }
    
    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

     public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

     public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

}