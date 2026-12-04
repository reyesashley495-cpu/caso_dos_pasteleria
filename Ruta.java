package com.pasteleria.domain;
import jakarta.persistence.*;
@Entity
@Table(name="ruta")
public class Ruta {
    @Id @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="id_ruta") private Integer idRuta;
    @Column(nullable=false,unique=true,length=120) private String ruta;
    @Column(name="requiere_rol",nullable=false) private boolean requiereRol;
    @ManyToOne @JoinColumn(name="id_rol") private Rol rol;
    public Integer getIdRuta(){return idRuta;}
    public String getRuta(){return ruta;}
    public boolean isRequiereRol(){return requiereRol;}
    public Rol getRol(){return rol;}
}
