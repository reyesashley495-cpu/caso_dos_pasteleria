package com.pasteleria.domain;
import jakarta.persistence.*; import java.util.*; import java.math.*; import java.time.*;
@Entity @Table(name="detalle_pedido") public class DetallePedido {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Integer idDetalle;
 public Integer getIdDetalle() {return idDetalle;}
 public void setIdDetalle(Integer valor) {this.idDetalle=valor;}
 @ManyToOne @JoinColumn(name="id_pedido") private Pedido pedido;
 public Pedido getPedido() {return pedido;}
 public void setPedido(Pedido valor) {this.pedido=valor;}
 @ManyToOne @JoinColumn(name="id_postre") private Postre postre;
 public Postre getPostre() {return postre;}
 public void setPostre(Postre valor) {this.postre=valor;}
  private BigDecimal precioHistorico;
 public BigDecimal getPrecioHistorico() {return precioHistorico;}
 public void setPrecioHistorico(BigDecimal valor) {this.precioHistorico=valor;}
  private Integer cantidad;
 public Integer getCantidad() {return cantidad;}
 public void setCantidad(Integer valor) {this.cantidad=valor;}
}
