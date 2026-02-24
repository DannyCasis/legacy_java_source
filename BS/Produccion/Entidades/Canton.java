/*     */ package BS.Produccion.Entidades;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "canton", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Canton.findAll", query = "SELECT c FROM Canton c order by c.descripcioncanton"), @NamedQuery(name = "Canton.findByIdprovincia", query = "SELECT c FROM Canton c WHERE c.idprovincia.idprovincia = :idprovincia and c.estadocanton = 'AC' order by c.descripcioncanton"), @NamedQuery(name = "Canton.findByIdprovinciaCompleto", query = "SELECT c FROM Canton c WHERE c.idprovincia.idprovincia = :idprovincia order by c.descripcioncanton"), @NamedQuery(name = "Canton.findByIdZonaCompleto", query = "SELECT c FROM Canton c WHERE c.idprovincia.idzona.idzona = :idzona order by c.idprovincia.provinciadescripcion ,c.descripcioncanton"), @NamedQuery(name = "Canton.findByIdcanton", query = "SELECT c FROM Canton c WHERE c.idcanton = :idcanton and c.estadocanton = 'AC' order by c.descripcioncanton"), @NamedQuery(name = "Canton.findByDescripcioncanton", query = "SELECT c FROM Canton c WHERE c.descripcioncanton = :descripcioncanton order by c.descripcioncanton"), @NamedQuery(name = "Canton.findByEstadocanton", query = "SELECT c FROM Canton c WHERE c.estadocanton = :estadocanton order by c.descripcioncanton")})
/*     */ public class Canton
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idcanton")
/*     */   private Integer idcanton;
/*     */   @Size(max = 100)
/*     */   @Column(name = "descripcioncanton")
/*     */   private String descripcioncanton;
/*     */   @Size(max = 20)
/*     */   @Column(name = "estadocanton")
/*     */   private String estadocanton;
/*     */   @OneToMany(mappedBy = "idcanton")
/*     */   private Collection<Parroquia> parroquiaCollection;
/*     */   @JoinColumn(name = "idprovincia", referencedColumnName = "idprovincia")
/*     */   @ManyToOne
/*     */   private Provincia idprovincia;
/*     */   
/*     */   public Canton() {}
/*     */   
/*     */   public Canton(Integer idcanton) {
/*  70 */     this.idcanton = idcanton;
/*     */   }
/*     */   
/*     */   public Integer getIdcanton() {
/*  74 */     return this.idcanton;
/*     */   }
/*     */   
/*     */   public void setIdcanton(Integer idcanton) {
/*  78 */     this.idcanton = idcanton;
/*     */   }
/*     */   
/*     */   public String getDescripcioncanton() {
/*  82 */     return this.descripcioncanton;
/*     */   }
/*     */   
/*     */   public void setDescripcioncanton(String descripcioncanton) {
/*  86 */     this.descripcioncanton = Utilidades.quitaCaracteresEspeciales(descripcioncanton);
/*     */   }
/*     */   
/*     */   public String getEstadocanton() {
/*  90 */     return this.estadocanton;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/*  94 */     String estado = "ACTIVO";
/*  95 */     if (this.estadocanton.equals("IN")) {
/*  96 */       estado = "INACTIVO";
/*     */     }
/*  98 */     return estado;
/*     */   }
/*     */   
/*     */   public void setEstadocanton(String estadocanton) {
/* 102 */     this.estadocanton = estadocanton;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Parroquia> getParroquiaCollection() {
/* 107 */     return this.parroquiaCollection;
/*     */   }
/*     */   
/*     */   public void setParroquiaCollection(Collection<Parroquia> parroquiaCollection) {
/* 111 */     this.parroquiaCollection = parroquiaCollection;
/*     */   }
/*     */   
/*     */   public Provincia getIdprovincia() {
/* 115 */     return this.idprovincia;
/*     */   }
/*     */   
/*     */   public void setIdprovincia(Provincia idprovincia) {
/* 119 */     this.idprovincia = idprovincia;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 124 */     int hash = 0;
/* 125 */     hash += (this.idcanton != null) ? this.idcanton.hashCode() : 0;
/* 126 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 132 */     if (!(object instanceof Canton)) {
/* 133 */       return false;
/*     */     }
/* 135 */     Canton other = (Canton)object;
/* 136 */     if ((this.idcanton == null && other.idcanton != null) || (this.idcanton != null && !this.idcanton.equals(other.idcanton))) {
/* 137 */       return false;
/*     */     }
/* 139 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 144 */     return "BS.Produccion.Entidades.Canton[ idcanton=" + this.idcanton + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Canton.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */