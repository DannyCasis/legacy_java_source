/*     */ package BS.Sri.Entidades;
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "tipotransaccionsri", schema = "sri")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Tipotransaccionsri.findAll", query = "SELECT t FROM Tipotransaccionsri t"), @NamedQuery(name = "Tipotransaccionsri.findByIdtipotransaccionsri", query = "SELECT t FROM Tipotransaccionsri t WHERE t.idtipotransaccionsri = :idtipotransaccionsri"), @NamedQuery(name = "Tipotransaccionsri.findByTransaccionsri", query = "SELECT t FROM Tipotransaccionsri t WHERE t.transaccionsri = :transaccionsri"), @NamedQuery(name = "Tipotransaccionsri.findByDescripciontransaccionsri", query = "SELECT t FROM Tipotransaccionsri t WHERE t.descripciontransaccionsri = :descripciontransaccionsri"), @NamedQuery(name = "Tipotransaccionsri.findByEstadotipotransaccionsri", query = "SELECT t FROM Tipotransaccionsri t WHERE t.estadotipotransaccionsri = :estadotipotransaccionsri")})
/*     */ public class Tipotransaccionsri
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idtipotransaccionsri")
/*     */   private Integer idtipotransaccionsri;
/*     */   @Column(name = "transaccionsri")
/*     */   private Integer transaccionsri;
/*     */   @Size(max = 60)
/*     */   @Column(name = "descripciontransaccionsri")
/*     */   private String descripciontransaccionsri;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadotipotransaccionsri")
/*     */   private String estadotipotransaccionsri;
/*     */   @OneToMany(mappedBy = "idtipotransaccionsri")
/*     */   private Collection<Formasidentificacionsri> formasidentificacionsriCollection;
/*     */   
/*     */   public Tipotransaccionsri() {}
/*     */   
/*     */   public Tipotransaccionsri(Integer idtipotransaccionsri) {
/*  63 */     this.idtipotransaccionsri = idtipotransaccionsri;
/*     */   }
/*     */   
/*     */   public Integer getIdtipotransaccionsri() {
/*  67 */     return this.idtipotransaccionsri;
/*     */   }
/*     */   
/*     */   public void setIdtipotransaccionsri(Integer idtipotransaccionsri) {
/*  71 */     this.idtipotransaccionsri = idtipotransaccionsri;
/*     */   }
/*     */   
/*     */   public Integer getTransaccionsri() {
/*  75 */     return this.transaccionsri;
/*     */   }
/*     */   
/*     */   public void setTransaccionsri(Integer transaccionsri) {
/*  79 */     this.transaccionsri = transaccionsri;
/*     */   }
/*     */   
/*     */   public String getDescripciontransaccionsri() {
/*  83 */     return this.descripciontransaccionsri;
/*     */   }
/*     */   
/*     */   public void setDescripciontransaccionsri(String descripciontransaccionsri) {
/*  87 */     this.descripciontransaccionsri = Utilidades.quitaCaracteresEspeciales(descripciontransaccionsri);
/*     */   }
/*     */   
/*     */   public String getEstadotipotransaccionsri() {
/*  91 */     return this.estadotipotransaccionsri;
/*     */   }
/*     */   
/*     */   public void setEstadotipotransaccionsri(String estadotipotransaccionsri) {
/*  95 */     this.estadotipotransaccionsri = estadotipotransaccionsri;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Formasidentificacionsri> getFormasidentificacionsriCollection() {
/* 100 */     return this.formasidentificacionsriCollection;
/*     */   }
/*     */   
/*     */   public void setFormasidentificacionsriCollection(Collection<Formasidentificacionsri> formasidentificacionsriCollection) {
/* 104 */     this.formasidentificacionsriCollection = formasidentificacionsriCollection;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 109 */     int hash = 0;
/* 110 */     hash += (this.idtipotransaccionsri != null) ? this.idtipotransaccionsri.hashCode() : 0;
/* 111 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 117 */     if (!(object instanceof Tipotransaccionsri)) {
/* 118 */       return false;
/*     */     }
/* 120 */     Tipotransaccionsri other = (Tipotransaccionsri)object;
/* 121 */     if ((this.idtipotransaccionsri == null && other.idtipotransaccionsri != null) || (this.idtipotransaccionsri != null && !this.idtipotransaccionsri.equals(other.idtipotransaccionsri))) {
/* 122 */       return false;
/*     */     }
/* 124 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 129 */     return "BS.Sri.Entidades.Tipotransaccionsri[ idtipotransaccionsri=" + this.idtipotransaccionsri + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Sri\Entidades\Tipotransaccionsri.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */