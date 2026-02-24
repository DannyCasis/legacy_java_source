/*     */ package BS.Servicios.Entidades;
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "metodoreferencia", schema = "servicios")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Metodoreferencia.findAll", query = "SELECT m FROM Metodoreferencia m"), @NamedQuery(name = "Metodoreferencia.findByIdmetodorefencia", query = "SELECT m FROM Metodoreferencia m WHERE m.idmetodorefencia = :idmetodorefencia"), @NamedQuery(name = "Metodoreferencia.findByDescripcionmetodoref", query = "SELECT m FROM Metodoreferencia m WHERE m.descripcionmetodoref = :descripcionmetodoref"), @NamedQuery(name = "Metodoreferencia.findByEstadometodoref", query = "SELECT m FROM Metodoreferencia m WHERE m.estadometodoref = :estadometodoref")})
/*     */ public class Metodoreferencia
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idmetodorefencia")
/*     */   private Integer idmetodorefencia;
/*     */   @Size(max = 100)
/*     */   @Column(name = "descripcionmetodoref")
/*     */   private String descripcionmetodoref;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadometodoref")
/*     */   private String estadometodoref;
/*     */   @OneToMany(mappedBy = "idmetodorefer")
/*     */   private Collection<Analisis> analisisCollection;
/*     */   
/*     */   public Metodoreferencia() {}
/*     */   
/*     */   public Metodoreferencia(Integer idmetodorefencia) {
/*  60 */     this.idmetodorefencia = idmetodorefencia;
/*     */   }
/*     */   
/*     */   public Integer getIdmetodorefencia() {
/*  64 */     return this.idmetodorefencia;
/*     */   }
/*     */   
/*     */   public void setIdmetodorefencia(Integer idmetodorefencia) {
/*  68 */     this.idmetodorefencia = idmetodorefencia;
/*     */   }
/*     */   
/*     */   public String getDescripcionmetodoref() {
/*  72 */     return Utilidades.quitaCaracteresEspeciales(this.descripcionmetodoref);
/*     */   }
/*     */   
/*     */   public void setDescripcionmetodoref(String descripcionmetodoref) {
/*  76 */     this.descripcionmetodoref = Utilidades.quitaCaracteresEspeciales(descripcionmetodoref);
/*     */   }
/*     */   
/*     */   public String getEstadometodoref() {
/*  80 */     return this.estadometodoref;
/*     */   }
/*     */   
/*     */   public void setEstadometodoref(String estadometodoref) {
/*  84 */     this.estadometodoref = estadometodoref;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Analisis> getAnalisisCollection() {
/*  89 */     return this.analisisCollection;
/*     */   }
/*     */   
/*     */   public void setAnalisisCollection(Collection<Analisis> analisisCollection) {
/*  93 */     this.analisisCollection = analisisCollection;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  98 */     int hash = 0;
/*  99 */     hash += (this.idmetodorefencia != null) ? this.idmetodorefencia.hashCode() : 0;
/* 100 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 106 */     if (!(object instanceof Metodoreferencia)) {
/* 107 */       return false;
/*     */     }
/* 109 */     Metodoreferencia other = (Metodoreferencia)object;
/* 110 */     if ((this.idmetodorefencia == null && other.idmetodorefencia != null) || (this.idmetodorefencia != null && !this.idmetodorefencia.equals(other.idmetodorefencia))) {
/* 111 */       return false;
/*     */     }
/* 113 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 118 */     return "BS.Servicios.Entidades.Metodoreferencia[ idmetodorefencia=" + this.idmetodorefencia + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Metodoreferencia.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */