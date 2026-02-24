/*     */ package BS.Costos.Entidades;
/*     */ 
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "tipootros", schema = "costos")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Tipootros.findAll", query = "SELECT t FROM Tipootros t"), @NamedQuery(name = "Tipootros.findByIdtipootros", query = "SELECT t FROM Tipootros t WHERE t.idtipootros = :idtipootros"), @NamedQuery(name = "Tipootros.findByNombreotros", query = "SELECT t FROM Tipootros t WHERE t.nombreotros = :nombreotros")})
/*     */ public class Tipootros
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idtipootros")
/*     */   private Integer idtipootros;
/*     */   @Size(max = 2147483647)
/*     */   @Column(name = "nombreotros")
/*     */   private String nombreotros;
/*     */   @OneToMany(mappedBy = "idtipootros")
/*     */   private Collection<Otros> otrosCollection;
/*     */   
/*     */   public Tipootros() {}
/*     */   
/*     */   public Tipootros(Integer idtipootros) {
/*  55 */     this.idtipootros = idtipootros;
/*     */   }
/*     */   
/*     */   public Integer getIdtipootros() {
/*  59 */     return this.idtipootros;
/*     */   }
/*     */   
/*     */   public void setIdtipootros(Integer idtipootros) {
/*  63 */     this.idtipootros = idtipootros;
/*     */   }
/*     */   
/*     */   public String getNombreotros() {
/*  67 */     return this.nombreotros;
/*     */   }
/*     */   
/*     */   public void setNombreotros(String nombreotros) {
/*  71 */     this.nombreotros = nombreotros;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Otros> getOtrosCollection() {
/*  76 */     return this.otrosCollection;
/*     */   }
/*     */   
/*     */   public void setOtrosCollection(Collection<Otros> otrosCollection) {
/*  80 */     this.otrosCollection = otrosCollection;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  85 */     int hash = 0;
/*  86 */     hash += (this.idtipootros != null) ? this.idtipootros.hashCode() : 0;
/*  87 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/*  93 */     if (!(object instanceof Tipootros)) {
/*  94 */       return false;
/*     */     }
/*  96 */     Tipootros other = (Tipootros)object;
/*  97 */     if ((this.idtipootros == null && other.idtipootros != null) || (this.idtipootros != null && !this.idtipootros.equals(other.idtipootros))) {
/*  98 */       return false;
/*     */     }
/* 100 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 105 */     return "BS.Costos.Entidades.Tipootros[ idtipootros=" + this.idtipootros + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Costos\Entidades\Tipootros.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */