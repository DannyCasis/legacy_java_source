/*     */ package BS.Bpmn.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import java.io.Serializable;
/*     */ import java.util.Collection;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.Cacheable;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.Entity;
/*     */ import javax.persistence.GeneratedValue;
/*     */ import javax.persistence.GenerationType;
/*     */ import javax.persistence.Id;
/*     */ import javax.persistence.NamedQueries;
/*     */ import javax.persistence.NamedQuery;
/*     */ import javax.persistence.OneToMany;
/*     */ import javax.persistence.Table;
/*     */ import javax.validation.constraints.Size;
/*     */ import javax.xml.bind.annotation.XmlRootElement;
/*     */ import javax.xml.bind.annotation.XmlTransient;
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
/*     */ @Table(name = "macroproceso", schema = "bpmn")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Macroproceso.findAll", query = "SELECT m FROM Macroproceso m"), @NamedQuery(name = "Macroproceso.findByIdmacroproceso", query = "SELECT m FROM Macroproceso m WHERE m.idmacroproceso = :idmacroproceso"), @NamedQuery(name = "Macroproceso.findByNombremacroproceso", query = "SELECT m FROM Macroproceso m WHERE m.nombremacroproceso = :nombremacroproceso"), @NamedQuery(name = "Macroproceso.findByTipo", query = "SELECT m FROM Macroproceso m WHERE m.tipo = :tipo"), @NamedQuery(name = "Macroproceso.findByEstado", query = "SELECT m FROM Macroproceso m WHERE m.estado = :estado")})
/*     */ public class Macroproceso
/*     */   implements Serializable
/*     */ {
/*     */   @Size(max = 2)
/*     */   @Column(name = "tipo")
/*     */   private String tipo;
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idmacroproceso")
/*     */   private Integer idmacroproceso;
/*     */   @Size(max = 200)
/*     */   @Column(name = "nombremacroproceso")
/*     */   private String nombremacroproceso;
/*     */   @Size(max = 10)
/*     */   @Column(name = "estado")
/*     */   private String estado;
/*     */   @OneToMany(mappedBy = "idmacroproceso")
/*     */   private Collection<Proceso> procesoCollection;
/*     */   
/*     */   public Macroproceso() {}
/*     */   
/*     */   public Macroproceso(Integer idmacroproceso) {
/*  66 */     this.idmacroproceso = idmacroproceso;
/*     */   }
/*     */   
/*     */   public Integer getIdmacroproceso() {
/*  70 */     return this.idmacroproceso;
/*     */   }
/*     */   
/*     */   public void setIdmacroproceso(Integer idmacroproceso) {
/*  74 */     this.idmacroproceso = idmacroproceso;
/*     */   }
/*     */   
/*     */   public String getNombremacroproceso() {
/*  78 */     return this.nombremacroproceso;
/*     */   }
/*     */   
/*     */   public void setNombremacroproceso(String nombremacroproceso) {
/*  82 */     this.nombremacroproceso = Utilidades.quitaCaracteresEspeciales(nombremacroproceso);
/*     */   }
/*     */   
/*     */   public String getEstado() {
/*  86 */     return this.estado;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/*  90 */     String estadoS = "ACTIVO";
/*  91 */     if (this.estado.equals("IN")) {
/*  92 */       estadoS = "INACTIVO";
/*     */     }
/*  94 */     return estadoS;
/*     */   }
/*     */   
/*     */   public void setEstado(String estado) {
/*  98 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Proceso> getProcesoCollection() {
/* 103 */     return this.procesoCollection;
/*     */   }
/*     */   
/*     */   public void setProcesoCollection(Collection<Proceso> procesoCollection) {
/* 107 */     this.procesoCollection = procesoCollection;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 112 */     int hash = 0;
/* 113 */     hash += (this.idmacroproceso != null) ? this.idmacroproceso.hashCode() : 0;
/* 114 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 120 */     if (!(object instanceof Macroproceso)) {
/* 121 */       return false;
/*     */     }
/* 123 */     Macroproceso other = (Macroproceso)object;
/* 124 */     if ((this.idmacroproceso == null && other.idmacroproceso != null) || (this.idmacroproceso != null && !this.idmacroproceso.equals(other.idmacroproceso))) {
/* 125 */       return false;
/*     */     }
/* 127 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 132 */     return "BS.Bpmn.Entidades.Macroproceso[ idmacroproceso=" + this.idmacroproceso + " ]";
/*     */   }
/*     */   
/*     */   public String getTipo() {
/* 136 */     return this.tipo;
/*     */   }
/*     */   
/*     */   public void setTipo(String tipo) {
/* 140 */     this.tipo = tipo;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Entidades\Macroproceso.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */