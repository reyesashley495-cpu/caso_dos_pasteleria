package com.pasteleria.domain;
import jakarta.persistence.*; import java.util.*; import java.math.*; import java.time.*;
@Entity @Table(name="pedido") public class Pedido {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Integer idPedido;
 public Integer getIdPedido() {return idPedido;}
 public void setIdPedido(Integer valor) {this.idPedido=valor;}
 @ManyToOne @JoinColumn(name="id_usuario") private Usuario usuario;
 public Usuario getUsuario() {return usuario;}
 public void setUsuario(Usuario valor) {this.usuario=valor;}
  private LocalDateTime fecha;
 public LocalDateTime getFecha() {return fecha;}
 public void setFecha(LocalDateTime valor) {this.fecha=valor;}
  private BigDecimal subtotal;
 public BigDecimal getSubtotal() {return subtotal;}
 public void setSubtotal(BigDecimal valor) {this.subtotal=valor;}
  private BigDecimal impuesto;
 public BigDecimal getImpuesto() {return impuesto;}
 public void setImpuesto(BigDecimal valor) {this.impuesto=valor;}
  private BigDecimal envio;
 public BigDecimal getEnvio() {return envio;}
 public void setEnvio(BigDecimal valor) {this.envio=valor;}
  private BigDecimal total;
 public BigDecimal getTotal() {return total;}
 public void setTotal(BigDecimal valor) {this.total=valor;}
  private String estado;
 public String getEstado() {return estado;}
 public void setEstado(String valor) {this.estado=valor;}
 @OneToMany(mappedBy="pedido",cascade=CascadeType.ALL) private List<DetallePedido> detalles = new ArrayList<>();
 public List<DetallePedido> getDetalles() {return detalles;}
 public void setDetalles(List<DetallePedido> valor) {this.detalles=valor;}
}
