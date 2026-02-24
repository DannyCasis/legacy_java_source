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
/*     */ import javax.persistence.JoinColumn;
/*     */ import javax.persistence.ManyToOne;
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "formasidentificacionsri", schema = "sri")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Formasidentificacionsri.findAll", query = "SELECT f FROM Formasidentificacionsri f"), @NamedQuery(name = "Formasidentificacionsri.findByIdformasidsri", query = "SELECT f FROM Formasidentificacionsri f WHERE f.idformasidsri = :idformasidsri"), @NamedQuery(name = "Formasidentificacionsri.findByCodigoformasidsri", query = "SELECT f FROM Formasidentificacionsri f WHERE f.codigoformasidsri = :codigoformasidsri"), @NamedQuery(name = "Formasidentificacionsri.findByCodigoTipoformasidsri", query = "SELECT f FROM Formasidentificacionsri f WHERE f.codigoformasidsri = :codigoformasidsri and f.idtipotransaccionsri = :idtipotransaccionsri"), @NamedQuery(name = "Formasidentificacionsri.findByDescripcionformasidsri", query = "SELECT f FROM Formasidentificacionsri f WHERE f.descripcionformasidsri = :descripcionformasidsri"), @NamedQuery(name = "Formasidentificacionsri.findByEstadoformasidsri", query = "SELECT f FROM Formasidentificacionsri f WHERE f.estadoformasidsri = :estadoformasidsri")})
/*     */ public class Formasidentificacionsri
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idformasidsri")
/*     */   private Integer idformasidsri;
/*     */   @Column(name = "codigoformasidsri")
/*     */   private String codigoformasidsri;
/*     */   @Size(max = 60)
/*     */   @Column(name = "descripcionformasidsri")
/*     */   private String descripcionformasidsri;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadoformasidsri")
/*     */   private String estadoformasidsri;
/*     */   @JoinColumn(name = "idtipotransaccionsri", referencedColumnName = "idtipotransaccionsri")
/*     */   @ManyToOne
/*     */   private Tipotransaccionsri idtipotransaccionsri;
/*     */   @OneToMany(mappedBy = "idformasidsri")
/*     */   private Collection<Tipoidentificacionsri> tipoidentificacionsriCollection;
/*     */   
/*     */   public Formasidentificacionsri() {}
/*     */   
/*     */   public Formasidentificacionsri(Integer idformasidsri) {
/*  69 */     this.idformasidsri = idformasidsri;
/*     */   }
/*     */   
/*     */   public Integer getIdformasidsri() {
/*  73 */     return this.idformasidsri;
/*     */   }
/*     */   
/*     */   public void setIdformasidsri(Integer idformasidsri) {
/*  77 */     this.idformasidsri = idformasidsri;
/*     */   }
/*     */   
/*     */   public String getCodigoformasidsri() {
/*  81 */     return this.codigoformasidsri;
/*     */   }
/*     */   
/*     */   public void setCodigoformasidsri(String codigoformasidsri) {
/*  85 */     this.codigoformasidsri = Utilidades.quitaCaracteresEspeciales(codigoformasidsri);
/*     */   }
/*     */   
/*     */   public String getDescripcionformasidsri() {
/*  89 */     return this.descripcionformasidsri;
/*     */   }
/*     */   
/*     */   public void setDescripcionformasidsri(String descripcionformasidsri) {
/*  93 */     this.descripcionformasidsri = Utilidades.quitaCaracteresEspeciales(descripcionformasidsri);
/*     */   }
/*     */   
/*     */   public String getEstadoformasidsri() {
/*  97 */     return this.estadoformasidsri;
/*     */   }
/*     */   
/*     */   public void setEstadoformasidsri(String estadoformasidsri) {
/* 101 */     this.estadoformasidsri = estadoformasidsri;
/*     */   }
/*     */   
/*     */   public Tipotransaccionsri getIdtipotransaccionsri() {
/* 105 */     return this.idtipotransaccionsri;
/*     */   }
/*     */   
/*     */   public void setIdtipotransaccionsri(Tipotransaccionsri idtipotransaccionsri) {
/* 109 */     this.idtipotransaccionsri = idtipotransaccionsri;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Tipoidentificacionsri> getTipoidentificacionsriCollection() {
/* 114 */     return this.tipoidentificacionsriCollection;
/*     */   }
/*     */   
/*     */   public void setTipoidentificacionsriCollection(Collection<Tipoidentificacionsri> tipoidentificacionsriCollection) {
/* 118 */     this.tipoidentificacionsriCollection = tipoidentificacionsriCollection;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 123 */     int hash = 0;
/* 124 */     hash += (this.idformasidsri != null) ? this.idformasidsri.hashCode() : 0;
/* 125 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 131 */     if (!(object instanceof Formasidentificacionsri)) {
/* 132 */       return false;
/*     */     }
/* 134 */     Formasidentificacionsri other = (Formasidentificacionsri)object;
/* 135 */     if ((this.idformasidsri == null && other.idformasidsri != null) || (this.idformasidsri != null && !this.idformasidsri.equals(other.idformasidsri))) {
/* 136 */       return false;
/*     */     }
/* 138 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 143 */     return "BS.Sri.Entidades.Formasidentificacionsri[ idformasidsri=" + this.idformasidsri + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Sri\Entidades\Formasidentificacionsri.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */