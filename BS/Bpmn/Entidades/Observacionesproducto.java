/*     */ package BS.Bpmn.Entidades;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.util.Date;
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
/*     */ import javax.persistence.Temporal;
/*     */ import javax.persistence.TemporalType;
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "observacionesproducto", schema = "bpmn")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Observacionesproducto.findAll", query = "SELECT o FROM Observacionesproducto o"), @NamedQuery(name = "Observacionesproducto.findByIdobservacion", query = "SELECT o FROM Observacionesproducto o WHERE o.idobservacion = :idobservacion"), @NamedQuery(name = "Observacionesproducto.findByObservacion", query = "SELECT o FROM Observacionesproducto o WHERE o.observacion = :observacion"), @NamedQuery(name = "Observacionesproducto.findByFecha", query = "SELECT o FROM Observacionesproducto o WHERE o.fecha = :fecha")})
/*     */ public class Observacionesproducto
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idobservacion")
/*     */   private Long idobservacion;
/*     */   @Size(max = 15000)
/*     */   @Column(name = "observacion")
/*     */   private String observacion;
/*     */   @Column(name = "fecha")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fecha;
/*     */   @JoinColumn(name = "idcontrolproducto", referencedColumnName = "idcontrol")
/*     */   @ManyToOne
/*     */   private Controlproducto idcontrolproducto;
/*     */   
/*     */   public Observacionesproducto() {}
/*     */   
/*     */   public Observacionesproducto(Long idobservacion) {
/*  62 */     this.idobservacion = idobservacion;
/*     */   }
/*     */   
/*     */   public Long getIdobservacion() {
/*  66 */     return this.idobservacion;
/*     */   }
/*     */   
/*     */   public void setIdobservacion(Long idobservacion) {
/*  70 */     this.idobservacion = idobservacion;
/*     */   }
/*     */   
/*     */   public String getObservacion() {
/*  74 */     return this.observacion;
/*     */   }
/*     */   
/*     */   public void setObservacion(String observacion) {
/*  78 */     this.observacion = observacion;
/*     */   }
/*     */   
/*     */   public Date getFecha() {
/*  82 */     return this.fecha;
/*     */   }
/*     */   
/*     */   public void setFecha(Date fecha) {
/*  86 */     this.fecha = fecha;
/*     */   }
/*     */   
/*     */   public Controlproducto getIdcontrolproducto() {
/*  90 */     return this.idcontrolproducto;
/*     */   }
/*     */   
/*     */   public void setIdcontrolproducto(Controlproducto idcontrolproducto) {
/*  94 */     this.idcontrolproducto = idcontrolproducto;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  99 */     int hash = 0;
/* 100 */     hash += (this.idobservacion != null) ? this.idobservacion.hashCode() : 0;
/* 101 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 107 */     if (!(object instanceof Observacionesproducto)) {
/* 108 */       return false;
/*     */     }
/* 110 */     Observacionesproducto other = (Observacionesproducto)object;
/* 111 */     if ((this.idobservacion == null && other.idobservacion != null) || (this.idobservacion != null && !this.idobservacion.equals(other.idobservacion))) {
/* 112 */       return false;
/*     */     }
/* 114 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 119 */     return "BS.Bpmn.Entidades.Observacionesproducto[ idobservacion=" + this.idobservacion + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Entidades\Observacionesproducto.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */