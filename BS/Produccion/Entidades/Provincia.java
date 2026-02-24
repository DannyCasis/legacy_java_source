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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "provincia", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Provincia.findAll", query = "SELECT p FROM Provincia p order by p.idzona.descripcionzona, p.provinciadescripcion"), @NamedQuery(name = "Provincia.findByIdprovincia", query = "SELECT p FROM Provincia p WHERE p.idprovincia = :idprovincia"), @NamedQuery(name = "Provincia.findByIdzona", query = "SELECT p FROM Provincia p WHERE p.idzona.idzona = :idzona and p.estadoprovincia= 'AC'"), @NamedQuery(name = "Provincia.findByProvinciadescripcion", query = "SELECT p FROM Provincia p WHERE p.provinciadescripcion = :provinciadescripcion"), @NamedQuery(name = "Provincia.findByEstadoprovincia", query = "SELECT p FROM Provincia p WHERE p.estadoprovincia = :estadoprovincia")})
/*     */ public class Provincia
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idprovincia")
/*     */   private Integer idprovincia;
/*     */   @Size(max = 100)
/*     */   @Column(name = "provinciadescripcion")
/*     */   private String provinciadescripcion;
/*     */   @Size(max = 20)
/*     */   @Column(name = "estadoprovincia")
/*     */   private String estadoprovincia;
/*     */   @JoinColumn(name = "idzona", referencedColumnName = "idzona")
/*     */   @ManyToOne
/*     */   private Zona idzona;
/*     */   @OneToMany(mappedBy = "idprovincia")
/*     */   private Collection<Canton> cantonCollection;
/*     */   
/*     */   public Provincia() {}
/*     */   
/*     */   public Provincia(Integer idprovincia) {
/*  66 */     this.idprovincia = idprovincia;
/*     */   }
/*     */   
/*     */   public Integer getIdprovincia() {
/*  70 */     return this.idprovincia;
/*     */   }
/*     */   
/*     */   public void setIdprovincia(Integer idprovincia) {
/*  74 */     this.idprovincia = idprovincia;
/*     */   }
/*     */   
/*     */   public String getProvinciadescripcion() {
/*  78 */     return this.provinciadescripcion;
/*     */   }
/*     */   
/*     */   public void setProvinciadescripcion(String provinciadescripcion) {
/*  82 */     this.provinciadescripcion = Utilidades.quitaCaracteresEspeciales(provinciadescripcion);
/*     */   }
/*     */   
/*     */   public String getEstadoprovincia() {
/*  86 */     return this.estadoprovincia;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/*  90 */     String estado = "ACTIVO";
/*  91 */     if (this.estadoprovincia.equals("IN")) {
/*  92 */       estado = "INACTIVO";
/*     */     }
/*  94 */     return estado;
/*     */   }
/*     */   
/*     */   public void setEstadoprovincia(String estadoprovincia) {
/*  98 */     this.estadoprovincia = estadoprovincia;
/*     */   }
/*     */   
/*     */   public Zona getIdzona() {
/* 102 */     return this.idzona;
/*     */   }
/*     */   
/*     */   public void setIdzona(Zona idzona) {
/* 106 */     this.idzona = idzona;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Canton> getCantonCollection() {
/* 111 */     return this.cantonCollection;
/*     */   }
/*     */   
/*     */   public void setCantonCollection(Collection<Canton> cantonCollection) {
/* 115 */     this.cantonCollection = cantonCollection;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 120 */     int hash = 0;
/* 121 */     hash += (this.idprovincia != null) ? this.idprovincia.hashCode() : 0;
/* 122 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 128 */     if (!(object instanceof Provincia)) {
/* 129 */       return false;
/*     */     }
/* 131 */     Provincia other = (Provincia)object;
/* 132 */     if ((this.idprovincia == null && other.idprovincia != null) || (this.idprovincia != null && !this.idprovincia.equals(other.idprovincia))) {
/* 133 */       return false;
/*     */     }
/* 135 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 140 */     return "BS.Produccion.Entidades.Provincia[ idprovincia=" + this.idprovincia + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Provincia.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */