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

    @Column(nullable = false, length = 50 )
    private String nombre;

    @Column(nullable = false, length = 50 )
    private String apellido;

    @Column(nullable = false, length = 20 )
    private String telefono;

    @Column(nullable = false, length = 100 )
    private String direccion;

    @Column(nullable = false, length = 100 )
    private String email;

    
    public void setId (Long id){
        this.id =id;
    }

    public Long getId (){
        return id;
    }
   
    public void setNombre (String nombre){
        this.nombre = nombre;
    }

    public String getNombre (){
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

    public String getEmail() {
            return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}