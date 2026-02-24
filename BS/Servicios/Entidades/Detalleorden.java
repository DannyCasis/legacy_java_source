/*     */ package BS.Servicios.Entidades;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.math.BigDecimal;
/*     */ import java.math.BigInteger;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.Entity;
/*     */ import javax.persistence.GeneratedValue;
/*     */ import javax.persistence.GenerationType;
/*     */ import javax.persistence.Id;
/*     */ import javax.persistence.JoinColumn;
/*     */ import javax.persistence.ManyToOne;
/*     */ import javax.persistence.NamedQueries;
/*     */ import javax.persistence.NamedQuery;
/*     */ import javax.persistence.Table;
/*     */ import javax.validation.constraints.Size;
/*     */ import javax.xml.bind.annotation.XmlRootElement;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Table(name = "detalleorden", schema = "servicios")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Detalleorden.findAll", query = "SELECT d FROM Detalleorden d"), @NamedQuery(name = "Detalleorden.findByIddetalleorden", query = "SELECT d FROM Detalleorden d WHERE d.iddetalleorden = :iddetalleorden"), @NamedQuery(name = "Detalleorden.findByOrdenTrabajo", query = "SELECT d FROM Detalleorden d WHERE d.idordentrabajolab.idordentrabajolab = :idordentrabajolab"), @NamedQuery(name = "Detalleorden.findByIdtipoanalisis", query = "SELECT d FROM Detalleorden d WHERE d.idtipoanalisis.idtipoanalisis = :idtipoanalisis"), @NamedQuery(name = "Detalleorden.findByCantidaddetalle", query = "SELECT d FROM Detalleorden d WHERE d.cantidaddetalle = :cantidaddetalle"), @NamedQuery(name = "Detalleorden.findByValorunitario", query = "SELECT d FROM Detalleorden d WHERE d.valorunitario = :valorunitario"), @NamedQuery(name = "Detalleorden.findByValortotal", query = "SELECT d FROM Detalleorden d WHERE d.valortotal = :valortotal"), @NamedQuery(name = "Detalleorden.findByObservaciones", query = "SELECT d FROM Detalleorden d WHERE d.observaciones = :observaciones")})
/*     */ public class Detalleorden
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "iddetalleorden")
/*     */   private BigInteger iddetalleorden;
/*     */   @Column(name = "cantidaddetalle")
/*     */   private BigDecimal cantidaddetalle;
/*     */   @Column(name = "valorunitario")
/*     */   private BigDecimal valorunitario;
/*     */   @Column(name = "valortotal")
/*     */   private BigDecimal valortotal;
/*     */   @Size(max = 200)
/*     */   @Column(name = "observaciones")
/*     */   private String observaciones;
/*     */   @JoinColumn(name = "idtipoanalisis", referencedColumnName = "idtipoanalisis")
/*     */   @ManyToOne
/*     */   private Tipoanalisis idtipoanalisis;
/*     */   @JoinColumn(name = "idordentrabajolab", referencedColumnName = "idordentrabajolab")
/*     */   @ManyToOne
/*     */   private Ordentrabajolab idordentrabajolab;
/*     */   @JoinColumn(name = "idmetodo", referencedColumnName = "idmetodo")
/*     */   @ManyToOne
/*     */   private Metodo idmetodo;
/*     */   @JoinColumn(name = "idmetodorefencia", referencedColumnName = "idmetodorefencia")
/*     */   @ManyToOne
/*     */   private Metodoreferencia idmetodorefencia;
/*     */   
/*     */   public Detalleorden() {}
/*     */   
/*     */   public Detalleorden(BigInteger iddetalleorden) {
/*  85 */     this.iddetalleorden = iddetalleorden;
/*     */   }
/*     */   
/*     */   public Detalleorden(BigInteger iddetalleorden, Tipoanalisis idtipoanalisis) {
/*  89 */     this.iddetalleorden = iddetalleorden;
/*  90 */     this.idtipoanalisis = idtipoanalisis;
/*     */   }
/*     */   
/*     */   public BigInteger getIddetalleorden() {
/*  94 */     return this.iddetalleorden;
/*     */   }
/*     */   
/*     */   public void setIddetalleorden(BigInteger iddetalleorden) {
/*  98 */     this.iddetalleorden = iddetalleorden;
/*     */   }
/*     */   
/*     */   public Tipoanalisis getIdtipoanalisis() {
/* 102 */     return this.idtipoanalisis;
/*     */   }
/*     */   
/*     */   public void setIdtipoanalisis(Tipoanalisis idtipoanalisis) {
/* 106 */     this.idtipoanalisis = idtipoanalisis;
/*     */   }
/*     */   
/*     */   public BigDecimal getCantidaddetalle() {
/* 110 */     return this.cantidaddetalle;
/*     */   }
/*     */   
/*     */   public void setCantidaddetalle(BigDecimal cantidaddetalle) {
/* 114 */     this.cantidaddetalle = cantidaddetalle;
/*     */   }
/*     */   
/*     */   public BigDecimal getValorunitario() {
/* 118 */     return this.valorunitario;
/*     */   }
/*     */   
/*     */   public void setValorunitario(BigDecimal valorunitario) {
/* 122 */     this.valorunitario = valorunitario;
/*     */   }
/*     */   
/*     */   public BigDecimal getValortotal() {
/* 126 */     return this.valortotal;
/*     */   }
/*     */   
/*     */   public void setValortotal(BigDecimal valortotal) {
/* 130 */     this.valortotal = valortotal;
/*     */   }
/*     */   
/*     */   public String getObservaciones() {
/* 134 */     return this.observaciones;
/*     */   }
/*     */   
/*     */   public void setObservaciones(String observaciones) {
/* 138 */     this.observaciones = observaciones;
/*     */   }
/*     */   
/*     */   public Ordentrabajolab getIdordentrabajolab() {
/* 142 */     return this.idordentrabajolab;
/*     */   }
/*     */   
/*     */   public void setIdordentrabajolab(Ordentrabajolab idordentrabajolab) {
/* 146 */     this.idordentrabajolab = idordentrabajolab;
/*     */   }
/*     */   
/*     */   public Metodo getIdmetodo() {
/* 150 */     return this.idmetodo;
/*     */   }
/*     */   
/*     */   public void setIdmetodo(Metodo idmetodo) {
/* 154 */     this.idmetodo = idmetodo;
/*     */   }
/*     */   
/*     */   public Metodoreferencia getIdmetodorefencia() {
/* 158 */     return this.idmetodorefencia;
/*     */   }
/*     */   
/*     */   public void setIdmetodorefencia(Metodoreferencia idmetodorefencia) {
/* 162 */     this.idmetodorefencia = idmetodorefencia;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 167 */     int hash = 0;
/* 168 */     hash += (this.iddetalleorden != null) ? this.iddetalleorden.hashCode() : 0;
/* 169 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 175 */     if (!(object instanceof Detalleorden)) {
/* 176 */       return false;
/*     */     }
/* 178 */     Detalleorden other = (Detalleorden)object;
/* 179 */     if ((this.iddetalleorden == null && other.iddetalleorden != null) || (this.iddetalleorden != null && !this.iddetalleorden.equals(other.iddetalleorden))) {
/* 180 */       return false;
/*     */     }
/* 182 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 187 */     return "BS.Servicios.Entidades.Detalleorden[ iddetalleorden=" + this.iddetalleorden + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Detalleorden.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */