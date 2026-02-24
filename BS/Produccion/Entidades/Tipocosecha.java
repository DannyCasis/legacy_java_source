/*     */ package BS.Produccion.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import java.io.Serializable;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.Cacheable;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.Entity;
/*     */ import javax.persistence.GeneratedValue;
/*     */ import javax.persistence.GenerationType;
/*     */ import javax.persistence.Id;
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "tipocosecha", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Tipocosecha.findAll", query = "SELECT t FROM Tipocosecha t order by t.descripcion"), @NamedQuery(name = "Tipocosecha.findByIdtipocosecha", query = "SELECT t FROM Tipocosecha t WHERE t.idtipocosecha = :idtipocosecha order by t.descripcion"), @NamedQuery(name = "Tipocosecha.findByDescripcion", query = "SELECT t FROM Tipocosecha t WHERE t.descripcion = :descripcion order by t.descripcion"), @NamedQuery(name = "Tipocosecha.findByObservacion", query = "SELECT t FROM Tipocosecha t WHERE t.observacion = :observacion order by t.descripcion"), @NamedQuery(name = "Tipocosecha.findByEstado", query = "SELECT t FROM Tipocosecha t WHERE t.estado = :estado order by t.descripcion")})
/*     */ public class Tipocosecha
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idtipocosecha")
/*     */   private Integer idtipocosecha;
/*     */   @Size(max = 1000)
/*     */   @Column(name = "descripcion")
/*     */   private String descripcion;
/*     */   @Size(max = 2000)
/*     */   @Column(name = "observacion")
/*     */   private String observacion;
/*     */   @Size(max = 20)
/*     */   @Column(name = "estado")
/*     */   private String estado;
/*     */   
/*     */   public Tipocosecha() {}
/*     */   
/*     */   public Tipocosecha(Integer idtipocosecha) {
/*  59 */     this.idtipocosecha = idtipocosecha;
/*     */   }
/*     */   
/*     */   public Integer getIdtipocosecha() {
/*  63 */     return this.idtipocosecha;
/*     */   }
/*     */   
/*     */   public void setIdtipocosecha(Integer idtipocosecha) {
/*  67 */     this.idtipocosecha = idtipocosecha;
/*     */   }
/*     */   
/*     */   public String getDescripcion() {
/*  71 */     return Utilidades.quitaCaracteresEspeciales(this.descripcion);
/*     */   }
/*     */   
/*     */   public void setDescripcion(String descripcion) {
/*  75 */     this.descripcion = Utilidades.quitaCaracteresEspeciales(descripcion);
/*     */   }
/*     */   
/*     */   public String getObservacion() {
/*  79 */     return Utilidades.quitaCaracteresEspeciales(this.observacion);
/*     */   }
/*     */   
/*     */   public void setObservacion(String observacion) {
/*  83 */     this.observacion = Utilidades.quitaCaracteresEspeciales(observacion);
/*     */   }
/*     */   
/*     */   public String getEstado() {
/*  87 */     return this.estado;
/*     */   }
/*     */   
/*     */   public void setEstado(String estado) {
/*  91 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/*  95 */     String estadoS = "ACTIVO";
/*  96 */     if (this.estado.equals("IN")) {
/*  97 */       estadoS = "INACTIVO";
/*     */     }
/*  99 */     return estadoS;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 104 */     int hash = 0;
/* 105 */     hash += (this.idtipocosecha != null) ? this.idtipocosecha.hashCode() : 0;
/* 106 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 112 */     if (!(object instanceof Tipocosecha)) {
/* 113 */       return false;
/*     */     }
/* 115 */     Tipocosecha other = (Tipocosecha)object;
/* 116 */     if ((this.idtipocosecha == null && other.idtipocosecha != null) || (this.idtipocosecha != null && !this.idtipocosecha.equals(other.idtipocosecha))) {
/* 117 */       return false;
/*     */     }
/* 119 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 124 */     return "BS.Produccion.Entidades.Tipocosecha[ idtipocosecha=" + this.idtipocosecha + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Tipocosecha.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */