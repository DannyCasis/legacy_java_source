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
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "parroquia", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Parroquia.findAll", query = "SELECT p FROM Parroquia p order by p.descripcionparroquia"), @NamedQuery(name = "Parroquia.findByIdparroquia", query = "SELECT p FROM Parroquia p WHERE p.idparroquia = :idparroquia order by p.descripcionparroquia"), @NamedQuery(name = "Parroquia.findByIdcanton", query = "SELECT p FROM Parroquia p WHERE p.idcanton.idcanton = :idcanton and p.estadoparroquia = 'AC' order by p.descripcionparroquia"), @NamedQuery(name = "Parroquia.findByIdcantonCompleto", query = "SELECT p FROM Parroquia p WHERE p.idcanton.idcanton = :idcanton order by p.descripcionparroquia"), @NamedQuery(name = "Parroquia.findByIdProvinciaCompleto", query = "SELECT p FROM Parroquia p WHERE p.idcanton.idprovincia.idprovincia = :idprovincia order by p.descripcionparroquia"), @NamedQuery(name = "Parroquia.findByIdZonaCompleto", query = "SELECT p FROM Parroquia p WHERE p.idcanton.idprovincia.idzona.idzona = :idzona order by p.descripcionparroquia"), @NamedQuery(name = "Parroquia.findByDescripcionparroquia", query = "SELECT p FROM Parroquia p WHERE p.descripcionparroquia = :descripcionparroquia order by p.descripcionparroquia"), @NamedQuery(name = "Parroquia.findByDescripcionparroquiaIdCanton", query = "SELECT p FROM Parroquia p WHERE p.descripcionparroquia = :descripcionparroquia and p.idcanton.idcanton= :idcanton order by p.descripcionparroquia"), @NamedQuery(name = "Parroquia.findByEstadoparroquia", query = "SELECT p FROM Parroquia p WHERE p.estadoparroquia = :estadoparroquia order by p.descripcionparroquia")})
/*     */ public class Parroquia
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idparroquia")
/*     */   private Integer idparroquia;
/*     */   @Size(max = 100)
/*     */   @Column(name = "descripcionparroquia")
/*     */   private String descripcionparroquia;
/*     */   @Size(max = 20)
/*     */   @Column(name = "estadoparroquia")
/*     */   private String estadoparroquia;
/*     */   @OneToMany(mappedBy = "idparroquia")
/*     */   private Collection<Estacion> estacionCollection;
/*     */   @JoinColumn(name = "idcanton", referencedColumnName = "idcanton")
/*     */   @ManyToOne
/*     */   private Canton idcanton;
/*     */   
/*     */   public Parroquia() {}
/*     */   
/*     */   public Parroquia(Integer idparroquia) {
/*  72 */     this.idparroquia = idparroquia;
/*     */   }
/*     */   
/*     */   public Integer getIdparroquia() {
/*  76 */     return this.idparroquia;
/*     */   }
/*     */   
/*     */   public void setIdparroquia(Integer idparroquia) {
/*  80 */     this.idparroquia = idparroquia;
/*     */   }
/*     */   
/*     */   public String getDescripcionparroquia() {
/*  84 */     return this.descripcionparroquia;
/*     */   }
/*     */   
/*     */   public void setDescripcionparroquia(String descripcionparroquia) {
/*  88 */     this.descripcionparroquia = Utilidades.quitaCaracteresEspeciales(descripcionparroquia);
/*     */   }
/*     */   
/*     */   public String getEstadoparroquia() {
/*  92 */     return this.estadoparroquia;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/*  96 */     String estado = "ACTIVO";
/*  97 */     if (this.estadoparroquia.equals("IN")) {
/*  98 */       estado = "INACTIVO";
/*     */     }
/* 100 */     return estado;
/*     */   }
/*     */   
/*     */   public void setEstadoparroquia(String estadoparroquia) {
/* 104 */     this.estadoparroquia = estadoparroquia;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Estacion> getEstacionCollection() {
/* 109 */     return this.estacionCollection;
/*     */   }
/*     */   
/*     */   public void setEstacionCollection(Collection<Estacion> estacionCollection) {
/* 113 */     this.estacionCollection = estacionCollection;
/*     */   }
/*     */   
/*     */   public Canton getIdcanton() {
/* 117 */     return this.idcanton;
/*     */   }
/*     */   
/*     */   public void setIdcanton(Canton idcanton) {
/* 121 */     this.idcanton = idcanton;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 126 */     int hash = 0;
/* 127 */     hash += (this.idparroquia != null) ? this.idparroquia.hashCode() : 0;
/* 128 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 134 */     if (!(object instanceof Parroquia)) {
/* 135 */       return false;
/*     */     }
/* 137 */     Parroquia other = (Parroquia)object;
/* 138 */     if ((this.idparroquia == null && other.idparroquia != null) || (this.idparroquia != null && !this.idparroquia.equals(other.idparroquia))) {
/* 139 */       return false;
/*     */     }
/* 141 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 146 */     return "BS.Produccion.Entidades.Parroquia[ idparroquia=" + this.idparroquia + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Parroquia.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */