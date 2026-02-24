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
/*     */ @Table(name = "unidadanalisis", schema = "servicios")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Unidadanalisis.findAll", query = "SELECT u FROM Unidadanalisis u"), @NamedQuery(name = "Unidadanalisis.findByIdunidadanilisis", query = "SELECT u FROM Unidadanalisis u WHERE u.idunidadanilisis = :idunidadanilisis"), @NamedQuery(name = "Unidadanalisis.findByDescripcionunidadanalisis", query = "SELECT u FROM Unidadanalisis u WHERE u.descripcionunidadanalisis = :descripcionunidadanalisis"), @NamedQuery(name = "Unidadanalisis.findByEstadounidadanalisis", query = "SELECT u FROM Unidadanalisis u WHERE u.estadounidadanalisis = :estadounidadanalisis")})
/*     */ public class Unidadanalisis
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idunidadanilisis")
/*     */   private Integer idunidadanilisis;
/*     */   @Size(max = 100)
/*     */   @Column(name = "descripcionunidadanalisis")
/*     */   private String descripcionunidadanalisis;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadounidadanalisis")
/*     */   private String estadounidadanalisis;
/*     */   @OneToMany(mappedBy = "idunidadanalisis")
/*     */   private Collection<Analisis> analisisCollection;
/*     */   
/*     */   public Unidadanalisis() {}
/*     */   
/*     */   public Unidadanalisis(Integer idunidadanilisis) {
/*  60 */     this.idunidadanilisis = idunidadanilisis;
/*     */   }
/*     */   
/*     */   public Integer getIdunidadanilisis() {
/*  64 */     return this.idunidadanilisis;
/*     */   }
/*     */   
/*     */   public void setIdunidadanilisis(Integer idunidadanilisis) {
/*  68 */     this.idunidadanilisis = idunidadanilisis;
/*     */   }
/*     */   
/*     */   public String getDescripcionunidadanalisis() {
/*  72 */     return this.descripcionunidadanalisis;
/*     */   }
/*     */   
/*     */   public void setDescripcionunidadanalisis(String descripcionunidadanalisis) {
/*  76 */     this.descripcionunidadanalisis = Utilidades.quitaCaracteresEspeciales(descripcionunidadanalisis);
/*     */   }
/*     */   
/*     */   public String getEstadounidadanalisis() {
/*  80 */     return this.estadounidadanalisis;
/*     */   }
/*     */   
/*     */   public void setEstadounidadanalisis(String estadounidadanalisis) {
/*  84 */     this.estadounidadanalisis = estadounidadanalisis;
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
/*  99 */     hash += (this.idunidadanilisis != null) ? this.idunidadanilisis.hashCode() : 0;
/* 100 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 106 */     if (!(object instanceof Unidadanalisis)) {
/* 107 */       return false;
/*     */     }
/* 109 */     Unidadanalisis other = (Unidadanalisis)object;
/* 110 */     if ((this.idunidadanilisis == null && other.idunidadanilisis != null) || (this.idunidadanilisis != null && !this.idunidadanilisis.equals(other.idunidadanilisis))) {
/* 111 */       return false;
/*     */     }
/* 113 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 118 */     return "BS.Servicios.Entidades.Unidadanalisis[ idunidadanilisis=" + this.idunidadanilisis + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Unidadanalisis.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */