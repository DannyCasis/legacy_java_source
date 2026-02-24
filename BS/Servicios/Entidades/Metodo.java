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
/*     */ @Table(name = "metodo", schema = "servicios")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Metodo.findAll", query = "SELECT m FROM Metodo m"), @NamedQuery(name = "Metodo.findByIdmetodo", query = "SELECT m FROM Metodo m WHERE m.idmetodo = :idmetodo"), @NamedQuery(name = "Metodo.findByDescripcionmetodo", query = "SELECT m FROM Metodo m WHERE m.descripcionmetodo = :descripcionmetodo"), @NamedQuery(name = "Metodo.findByEstadometodo", query = "SELECT m FROM Metodo m WHERE m.estadometodo = :estadometodo")})
/*     */ public class Metodo
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idmetodo")
/*     */   private Integer idmetodo;
/*     */   @Size(max = 200)
/*     */   @Column(name = "descripcionmetodo")
/*     */   private String descripcionmetodo;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadometodo")
/*     */   private String estadometodo;
/*     */   @OneToMany(mappedBy = "idmetodo")
/*     */   private Collection<Analisis> analisisCollection;
/*     */   
/*     */   public Metodo() {}
/*     */   
/*     */   public Metodo(Integer idmetodo) {
/*  60 */     this.idmetodo = idmetodo;
/*     */   }
/*     */   
/*     */   public Integer getIdmetodo() {
/*  64 */     return this.idmetodo;
/*     */   }
/*     */   
/*     */   public void setIdmetodo(Integer idmetodo) {
/*  68 */     this.idmetodo = idmetodo;
/*     */   }
/*     */   
/*     */   public String getDescripcionmetodo() {
/*  72 */     return Utilidades.quitaCaracteresEspeciales(this.descripcionmetodo);
/*     */   }
/*     */   
/*     */   public void setDescripcionmetodo(String descripcionmetodo) {
/*  76 */     this.descripcionmetodo = Utilidades.quitaCaracteresEspeciales(descripcionmetodo);
/*     */   }
/*     */   
/*     */   public String getEstadometodo() {
/*  80 */     return this.estadometodo;
/*     */   }
/*     */   
/*     */   public void setEstadometodo(String estadometodo) {
/*  84 */     this.estadometodo = estadometodo;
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
/*  99 */     hash += (this.idmetodo != null) ? this.idmetodo.hashCode() : 0;
/* 100 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 106 */     if (!(object instanceof Metodo)) {
/* 107 */       return false;
/*     */     }
/* 109 */     Metodo other = (Metodo)object;
/* 110 */     if ((this.idmetodo == null && other.idmetodo != null) || (this.idmetodo != null && !this.idmetodo.equals(other.idmetodo))) {
/* 111 */       return false;
/*     */     }
/* 113 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 118 */     return "BS.Servicios.Entidades.Metodo[ idmetodo=" + this.idmetodo + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Metodo.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */