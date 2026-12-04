package com.pasteleria.domain;
import jakarta.persistence.*; import java.util.*; import java.math.*; import java.time.*;
@Entity @Table(name="usuario") public class Usuario {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Integer idUsuario;
 public Integer getIdUsuario() {return idUsuario;}
 public void setIdUsuario(Integer valor) {this.idUsuario=valor;}
 @Column(unique=true) private String username;
 public String getUsername() {return username;}
 public void setUsername(String valor) {this.username=valor;}
  private String password;
 public String getPassword() {return password;}
 public void setPassword(String valor) {this.password=valor;}
  private String nombre;
 public String getNombre() {return nombre;}
 public void setNombre(String valor) {this.nombre=valor;}
  private String apellidos;
 public String getApellidos() {return apellidos;}
 public void setApellidos(String valor) {this.apellidos=valor;}
 @Column(unique=true) private String correo;
 public String getCorreo() {return correo;}
 public void setCorreo(String valor) {this.correo=valor;}
  private boolean activo;
 public boolean isActivo() {return activo;}
 public void setActivo(boolean valor) {this.activo=valor;}
 @Column(unique=true) private String tokenActivacion;
 public String getTokenActivacion() {return tokenActivacion;}
 public void setTokenActivacion(String valor) {this.tokenActivacion=valor;}
 @ManyToMany(fetch=FetchType.EAGER) @JoinTable(name="usuario_rol",joinColumns=@JoinColumn(name="id_usuario"),inverseJoinColumns=@JoinColumn(name="id_rol")) private Set<Rol> roles = new HashSet<>();
 public Set<Rol> getRoles() {return roles;}
 public void setRoles(Set<Rol> valor) {this.roles=valor;}
}
