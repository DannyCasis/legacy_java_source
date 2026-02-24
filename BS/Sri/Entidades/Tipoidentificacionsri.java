/*     */ package BS.Sri.Entidades;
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
/*     */ import javax.persistence.JoinColumn;
/*     */ import javax.persistence.ManyToOne;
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
/*     */ @Table(name = "tipoidentificacionsri", schema = "sri")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Tipoidentificacionsri.findAll", query = "SELECT t FROM Tipoidentificacionsri t"), @NamedQuery(name = "Tipoidentificacionsri.findByIdtipoidsri", query = "SELECT t FROM Tipoidentificacionsri t WHERE t.idtipoidsri = :idtipoidsri"), @NamedQuery(name = "Tipoidentificacionsri.findByIdentificacionsritipoidsri", query = "SELECT t FROM Tipoidentificacionsri t WHERE t.identificacionsritipoidsri = :identificacionsritipoidsri"), @NamedQuery(name = "Tipoidentificacionsri.findByDescripciontipoidsri", query = "SELECT t FROM Tipoidentificacionsri t WHERE t.descripciontipoidsri = :descripciontipoidsri"), @NamedQuery(name = "Tipoidentificacionsri.findByEstadotipoidsri", query = "SELECT t FROM Tipoidentificacionsri t WHERE t.estadotipoidsri = :estadotipoidsri")})
/*     */ public class Tipoidentificacionsri
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idtipoidsri")
/*     */   private Integer idtipoidsri;
/*     */   @Size(max = 2)
/*     */   @Column(name = "identificacionsritipoidsri")
/*     */   private String identificacionsritipoidsri;
/*     */   @Size(max = 60)
/*     */   @Column(name = "descripciontipoidsri")
/*     */   private String descripciontipoidsri;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadotipoidsri")
/*     */   private String estadotipoidsri;
/*     */   @JoinColumn(name = "idformasidsri", referencedColumnName = "idformasidsri")
/*     */   @ManyToOne
/*     */   private Formasidentificacionsri idformasidsri;
/*     */   
/*     */   public Tipoidentificacionsri() {}
/*     */   
/*     */   public Tipoidentificacionsri(Integer idtipoidsri) {
/*  64 */     this.idtipoidsri = idtipoidsri;
/*     */   }
/*     */   
/*     */   public Integer getIdtipoidsri() {
/*  68 */     return this.idtipoidsri;
/*     */   }
/*     */   
/*     */   public void setIdtipoidsri(Integer idtipoidsri) {
/*  72 */     this.idtipoidsri = idtipoidsri;
/*     */   }
/*     */   
/*     */   public String getIdentificacionsritipoidsri() {
/*  76 */     return this.identificacionsritipoidsri;
/*     */   }
/*     */   
/*     */   public void setIdentificacionsritipoidsri(String identificacionsritipoidsri) {
/*  80 */     this.identificacionsritipoidsri = identificacionsritipoidsri;
/*     */   }
/*     */   
/*     */   public String getDescripciontipoidsri() {
/*  84 */     return this.descripciontipoidsri;
/*     */   }
/*     */   
/*     */   public void setDescripciontipoidsri(String descripciontipoidsri) {
/*  88 */     this.descripciontipoidsri = Utilidades.quitaCaracteresEspeciales(descripciontipoidsri);
/*     */   }
/*     */   
/*     */   public String getEstadotipoidsri() {
/*  92 */     return this.estadotipoidsri;
/*     */   }
/*     */   
/*     */   public void setEstadotipoidsri(String estadotipoidsri) {
/*  96 */     this.estadotipoidsri = estadotipoidsri;
/*     */   }
/*     */   
/*     */   public Formasidentificacionsri getIdformasidsri() {
/* 100 */     return this.idformasidsri;
/*     */   }
/*     */   
/*     */   public void setIdformasidsri(Formasidentificacionsri idformasidsri) {
/* 104 */     this.idformasidsri = idformasidsri;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 109 */     int hash = 0;
/* 110 */     hash += (this.idtipoidsri != null) ? this.idtipoidsri.hashCode() : 0;
/* 111 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 117 */     if (!(object instanceof Tipoidentificacionsri)) {
/* 118 */       return false;
/*     */     }
/* 120 */     Tipoidentificacionsri other = (Tipoidentificacionsri)object;
/* 121 */     if ((this.idtipoidsri == null && other.idtipoidsri != null) || (this.idtipoidsri != null && !this.idtipoidsri.equals(other.idtipoidsri))) {
/* 122 */       return false;
/*     */     }
/* 124 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 129 */     return "BS.Sri.Entidades.Tipoidentificacionsri[ idtipoidsri=" + this.idtipoidsri + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Sri\Entidades\Tipoidentificacionsri.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */