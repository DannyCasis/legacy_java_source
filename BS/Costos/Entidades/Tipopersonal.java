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
/*     */ @Table(name = "tipopersonal", schema = "costos")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Tipopersonal.findAll", query = "SELECT t FROM Tipopersonal t"), @NamedQuery(name = "Tipopersonal.findByIdtipopersonal", query = "SELECT t FROM Tipopersonal t WHERE t.idtipopersonal = :idtipopersonal"), @NamedQuery(name = "Tipopersonal.findByNombretipo", query = "SELECT t FROM Tipopersonal t WHERE t.nombretipo = :nombretipo")})
/*     */ public class Tipopersonal
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idtipopersonal")
/*     */   private Integer idtipopersonal;
/*     */   @Size(max = 2147483647)
/*     */   @Column(name = "nombretipo")
/*     */   private String nombretipo;
/*     */   @OneToMany(mappedBy = "idtipopersonal")
/*     */   private Collection<Personal> personalCollection;
/*     */   
/*     */   public Tipopersonal() {}
/*     */   
/*     */   public Tipopersonal(Integer idtipopersonal) {
/*  55 */     this.idtipopersonal = idtipopersonal;
/*     */   }
/*     */   
/*     */   public Integer getIdtipopersonal() {
/*  59 */     return this.idtipopersonal;
/*     */   }
/*     */   
/*     */   public void setIdtipopersonal(Integer idtipopersonal) {
/*  63 */     this.idtipopersonal = idtipopersonal;
/*     */   }
/*     */   
/*     */   public String getNombretipo() {
/*  67 */     return this.nombretipo;
/*     */   }
/*     */   
/*     */   public void setNombretipo(String nombretipo) {
/*  71 */     this.nombretipo = nombretipo;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Personal> getPersonalCollection() {
/*  76 */     return this.personalCollection;
/*     */   }
/*     */   
/*     */   public void setPersonalCollection(Collection<Personal> personalCollection) {
/*  80 */     this.personalCollection = personalCollection;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  85 */     int hash = 0;
/*  86 */     hash += (this.idtipopersonal != null) ? this.idtipopersonal.hashCode() : 0;
/*  87 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/*  93 */     if (!(object instanceof Tipopersonal)) {
/*  94 */       return false;
/*     */     }
/*  96 */     Tipopersonal other = (Tipopersonal)object;
/*  97 */     if ((this.idtipopersonal == null && other.idtipopersonal != null) || (this.idtipopersonal != null && !this.idtipopersonal.equals(other.idtipopersonal))) {
/*  98 */       return false;
/*     */     }
/* 100 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 105 */     return "BS.Costos.Entidades.Tipopersonal[ idtipopersonal=" + this.idtipopersonal + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Costos\Entidades\Tipopersonal.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */