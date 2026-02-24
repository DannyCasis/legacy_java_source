/*     */ package BS.Produccion.Entidades;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "parareportes", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Parareportes.findAll", query = "SELECT p FROM Parareportes p"), @NamedQuery(name = "Parareportes.findByIdreporte", query = "SELECT p FROM Parareportes p WHERE p.idreporte = :idreporte"), @NamedQuery(name = "Parareportes.findByNombrereportes", query = "SELECT p FROM Parareportes p WHERE p.nombrereportes = :nombrereportes"), @NamedQuery(name = "Parareportes.findByCabecerareporte", query = "SELECT p FROM Parareportes p WHERE p.cabecerareporte = :cabecerareporte"), @NamedQuery(name = "Parareportes.findByDetallereporte", query = "SELECT p FROM Parareportes p WHERE p.detallereporte = :detallereporte"), @NamedQuery(name = "Parareportes.findByPiereporte", query = "SELECT p FROM Parareportes p WHERE p.piereporte = :piereporte"), @NamedQuery(name = "Parareportes.findByObservacionreportes", query = "SELECT p FROM Parareportes p WHERE p.observacionreportes = :observacionreportes"), @NamedQuery(name = "Parareportes.findByEstadoreporte", query = "SELECT p FROM Parareportes p WHERE p.estadoreporte = :estadoreporte")})
/*     */ public class Parareportes
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idreporte")
/*     */   private Integer idreporte;
/*     */   @Size(max = 1000)
/*     */   @Column(name = "nombrereportes")
/*     */   private String nombrereportes;
/*     */   @Size(max = 1000)
/*     */   @Column(name = "cabecerareporte")
/*     */   private String cabecerareporte;
/*     */   @Size(max = 10000)
/*     */   @Column(name = "detallereporte")
/*     */   private String detallereporte;
/*     */   @Size(max = 10000)
/*     */   @Column(name = "piereporte")
/*     */   private String piereporte;
/*     */   @Size(max = 10000)
/*     */   @Column(name = "observacionreportes")
/*     */   private String observacionreportes;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadoreporte")
/*     */   private String estadoreporte;
/*     */   
/*     */   public Parareportes() {}
/*     */   
/*     */   public Parareportes(Integer idreporte) {
/*  71 */     this.idreporte = idreporte;
/*     */   }
/*     */   
/*     */   public Integer getIdreporte() {
/*  75 */     return this.idreporte;
/*     */   }
/*     */   
/*     */   public void setIdreporte(Integer idreporte) {
/*  79 */     this.idreporte = idreporte;
/*     */   }
/*     */   
/*     */   public String getNombrereportes() {
/*  83 */     return this.nombrereportes;
/*     */   }
/*     */   
/*     */   public void setNombrereportes(String nombrereportes) {
/*  87 */     this.nombrereportes = Utilidades.quitaCaracteresEspeciales(nombrereportes);
/*     */   }
/*     */   
/*     */   public String getCabecerareporte() {
/*  91 */     return this.cabecerareporte;
/*     */   }
/*     */   
/*     */   public void setCabecerareporte(String cabecerareporte) {
/*  95 */     this.cabecerareporte = Utilidades.quitaCaracteresEspeciales(cabecerareporte);
/*     */   }
/*     */   
/*     */   public String getDetallereporte() {
/*  99 */     return this.detallereporte;
/*     */   }
/*     */   
/*     */   public void setDetallereporte(String detallereporte) {
/* 103 */     this.detallereporte = Utilidades.quitaCaracteresEspeciales(detallereporte);
/*     */   }
/*     */   
/*     */   public String getPiereporte() {
/* 107 */     return this.piereporte;
/*     */   }
/*     */   
/*     */   public void setPiereporte(String piereporte) {
/* 111 */     this.piereporte = Utilidades.quitaCaracteresEspeciales(piereporte);
/*     */   }
/*     */   
/*     */   public String getObservacionreportes() {
/* 115 */     return this.observacionreportes;
/*     */   }
/*     */   
/*     */   public void setObservacionreportes(String observacionreportes) {
/* 119 */     this.observacionreportes = Utilidades.quitaCaracteresEspeciales(observacionreportes);
/*     */   }
/*     */   
/*     */   public String getEstadoreporte() {
/* 123 */     return this.estadoreporte;
/*     */   }
/*     */   
/*     */   public void setEstadoreporte(String estadoreporte) {
/* 127 */     this.estadoreporte = estadoreporte;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 132 */     int hash = 0;
/* 133 */     hash += (this.idreporte != null) ? this.idreporte.hashCode() : 0;
/* 134 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 140 */     if (!(object instanceof Parareportes)) {
/* 141 */       return false;
/*     */     }
/* 143 */     Parareportes other = (Parareportes)object;
/* 144 */     if ((this.idreporte == null && other.idreporte != null) || (this.idreporte != null && !this.idreporte.equals(other.idreporte))) {
/* 145 */       return false;
/*     */     }
/* 147 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 152 */     return "BS.Produccion.Entidades.Parareportes[ idreporte=" + this.idreporte + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Parareportes.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */