/*     */ package BS.Costos.Entidades;
/*     */ 
/*     */ import BS.Bpmn.Entidades.Variablesproducto;
/*     */ import BS.Produccion.Entidades.Estacion;
/*     */ import java.io.Serializable;
/*     */ import java.math.BigDecimal;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.Cacheable;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "costovariable", schema = "costos")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Costovariable.findAll", query = "SELECT c FROM Costovariable c order by c.nombre, c.idestacion.nombreestacion"), @NamedQuery(name = "Costovariable.findByIdcostovariable", query = "SELECT c FROM Costovariable c WHERE c.idcostovariable = :idcostovariable order by c.nombre"), @NamedQuery(name = "Costovariable.findByNombre", query = "SELECT c FROM Costovariable c WHERE c.nombre = :nombre order by c.idestacion.nombreestacion"), @NamedQuery(name = "Costovariable.findByTotal", query = "SELECT c FROM Costovariable c WHERE c.total = :total order by c.nombre"), @NamedQuery(name = "Costovariable.findByVariableEstacion", query = "SELECT c FROM Costovariable c WHERE c.idvariableproducto.idvariable = :idvariable and c.idestacion.idestacion = :idestacion order by c.nombre"), @NamedQuery(name = "Costovariable.findByVariable", query = "SELECT c FROM Costovariable c WHERE c.idvariableproducto.idvariable = :idvariable order by c.nombre"), @NamedQuery(name = "Costovariable.findbyProductoEstacion", query = "SELECT c FROM Costovariable c WHERE c.idvariableproducto.idproducto.idproducto = :idproducto and c.idestacion.idestacion = :idestacion order by c.nombre"), @NamedQuery(name = "Costovariable.findbyActividadEstacion", query = "SELECT c FROM Costovariable c WHERE c.idvariableproducto.idproducto.idactividad.idactividad = :idactividad and c.idestacion.idestacion = :idestacion order by c.idvariableproducto.idproducto.orden , c.nombre"), @NamedQuery(name = "Costovariable.findbySubprocesoEstacion", query = "SELECT c FROM Costovariable c WHERE c.idvariableproducto.idproducto.idactividad.idsubproceso.idsubproceso = :idsubproceso and c.idestacion.idestacion = :idestacion order by c.idvariableproducto.idproducto.idactividad.orden ,c.idvariableproducto.idproducto.orden , c.nombre"), @NamedQuery(name = "Costovariable.findbyProducto", query = "SELECT c FROM Costovariable c WHERE c.idvariableproducto.idproducto.idproducto = :idproducto order by c.nombre, c.idestacion.nombreestacion"), @NamedQuery(name = "Costovariable.findbyActividad", query = "SELECT c FROM Costovariable c WHERE c.idvariableproducto.idproducto.idactividad.idactividad = :idactividad order by c.idvariableproducto.idproducto.orden , c.nombre, c.idestacion.nombreestacion"), @NamedQuery(name = "Costovariable.findbySubproceso", query = "SELECT c FROM Costovariable c WHERE c.idvariableproducto.idproducto.idactividad.idsubproceso.idsubproceso = :idsubproceso order by c.idvariableproducto.idproducto.idactividad.orden ,c.idvariableproducto.idproducto.orden , c.nombre, c.idestacion.nombreestacion"), @NamedQuery(name = "Costovariable.findByIdestacion", query = "SELECT c FROM Costovariable c WHERE c.idestacion.idestacion = :idestacion order by c.nombre")})
/*     */ public class Costovariable
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idcostovariable")
/*     */   private Long idcostovariable;
/*     */   @Size(max = 300)
/*     */   @Column(name = "nombre")
/*     */   private String nombre;
/*     */   @Column(name = "total")
/*     */   private BigDecimal total;
/*     */   @JoinColumn(name = "idestacion", referencedColumnName = "idestacion")
/*     */   @ManyToOne
/*     */   private Estacion idestacion;
/*     */   @JoinColumn(name = "idvariableproducto", referencedColumnName = "idvariable")
/*     */   @ManyToOne
/*     */   private Variablesproducto idvariableproducto;
/*     */   
/*     */   public Costovariable() {}
/*     */   
/*     */   public Costovariable(Long idcostovariable) {
/*  83 */     this.idcostovariable = idcostovariable;
/*     */   }
/*     */   
/*     */   public Long getIdcostovariable() {
/*  87 */     return this.idcostovariable;
/*     */   }
/*     */   
/*     */   public void setIdcostovariable(Long idcostovariable) {
/*  91 */     this.idcostovariable = idcostovariable;
/*     */   }
/*     */   
/*     */   public String getNombre() {
/*  95 */     return this.nombre;
/*     */   }
/*     */   
/*     */   public void setNombre(String nombre) {
/*  99 */     this.nombre = nombre;
/*     */   }
/*     */   
/*     */   public BigDecimal getTotal() {
/* 103 */     return this.total;
/*     */   }
/*     */   
/*     */   public void setTotal(BigDecimal total) {
/* 107 */     this.total = total;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 114 */     int hash = 0;
/* 115 */     hash += (this.idcostovariable != null) ? this.idcostovariable.hashCode() : 0;
/* 116 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 122 */     if (!(object instanceof Costovariable)) {
/* 123 */       return false;
/*     */     }
/* 125 */     Costovariable other = (Costovariable)object;
/* 126 */     if ((this.idcostovariable == null && other.idcostovariable != null) || (this.idcostovariable != null && !this.idcostovariable.equals(other.idcostovariable))) {
/* 127 */       return false;
/*     */     }
/* 129 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 134 */     return "BS.Costos.Entidades.Costovariable[ idcostovariable=" + this.idcostovariable + " ]";
/*     */   }
/*     */   
/*     */   public Estacion getIdestacion() {
/* 138 */     return this.idestacion;
/*     */   }
/*     */   
/*     */   public void setIdestacion(Estacion idestacion) {
/* 142 */     this.idestacion = idestacion;
/*     */   }
/*     */   
/*     */   public Variablesproducto getIdvariableproducto() {
/* 146 */     return this.idvariableproducto;
/*     */   }
/*     */   
/*     */   public void setIdvariableproducto(Variablesproducto idvariableproducto) {
/* 150 */     this.idvariableproducto = idvariableproducto;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Costos\Entidades\Costovariable.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */