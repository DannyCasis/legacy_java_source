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
/*     */ @Table(name = "zona", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Zona.findAll", query = "SELECT z FROM Zona z order by z.descripcionzona"), @NamedQuery(name = "Zona.findByIdzona", query = "SELECT z FROM Zona z WHERE z.idzona = :idzona"), @NamedQuery(name = "Zona.findByDescripcionzona", query = "SELECT z FROM Zona z WHERE z.descripcionzona = :descripcionzona"), @NamedQuery(name = "Zona.findByEstadozona", query = "SELECT z FROM Zona z WHERE z.estadozona = :estadozona")})
/*     */ public class Zona
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idzona")
/*     */   private Integer idzona;
/*     */   @Size(max = 100)
/*     */   @Column(name = "descripcionzona")
/*     */   private String descripcionzona;
/*     */   @Size(max = 20)
/*     */   @Column(name = "estadozona")
/*     */   private String estadozona;
/*     */   @OneToMany(mappedBy = "idzona")
/*     */   private Collection<Provincia> provinciaCollection;
/*     */   
/*     */   public Zona() {}
/*     */   
/*     */   public Zona(Integer idzona) {
/*  60 */     this.idzona = idzona;
/*     */   }
/*     */   
/*     */   public Integer getIdzona() {
/*  64 */     return this.idzona;
/*     */   }
/*     */   
/*     */   public void setIdzona(Integer idzona) {
/*  68 */     this.idzona = idzona;
/*     */   }
/*     */   
/*     */   public String getDescripcionzona() {
/*  72 */     return Utilidades.quitaCaracteresEspeciales(this.descripcionzona);
/*     */   }
/*     */   
/*     */   public void setDescripcionzona(String descripcionzona) {
/*  76 */     this.descripcionzona = Utilidades.quitaCaracteresEspeciales(descripcionzona);
/*     */   }
/*     */   
/*     */   public String getEstadozona() {
/*  80 */     return this.estadozona;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/*  84 */     String estado = "ACTIVO";
/*  85 */     if (this.estadozona.equals("IN")) {
/*  86 */       estado = "INACTIVO";
/*     */     }
/*  88 */     return estado;
/*     */   }
/*     */   
/*     */   public void setEstadozona(String estadozona) {
/*  92 */     this.estadozona = estadozona;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Provincia> getProvinciaCollection() {
/*  97 */     return this.provinciaCollection;
/*     */   }
/*     */   
/*     */   public void setProvinciaCollection(Collection<Provincia> provinciaCollection) {
/* 101 */     this.provinciaCollection = provinciaCollection;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 106 */     int hash = 0;
/* 107 */     hash += (this.idzona != null) ? this.idzona.hashCode() : 0;
/* 108 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 114 */     if (!(object instanceof Zona)) {
/* 115 */       return false;
/*     */     }
/* 117 */     Zona other = (Zona)object;
/* 118 */     if ((this.idzona == null && other.idzona != null) || (this.idzona != null && !this.idzona.equals(other.idzona))) {
/* 119 */       return false;
/*     */     }
/* 121 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 126 */     return "BS.Produccion.Entidades.Zona[ idzona=" + this.idzona + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Zona.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */