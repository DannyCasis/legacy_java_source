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
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "tipodocumento", schema = "servicios")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Tipodocumento.findAll", query = "SELECT t FROM Tipodocumento t order by t.nombrelargotipofactura"), @NamedQuery(name = "Tipodocumento.findByIdtipofactura", query = "SELECT t FROM Tipodocumento t WHERE t.idtipofactura = :idtipofactura order by t.nombrelargotipofactura"), @NamedQuery(name = "Tipodocumento.findByNombrecortotipofactura", query = "SELECT t FROM Tipodocumento t WHERE t.nombrecortotipofactura = :nombrecortotipofactura order by t.nombrelargotipofactura"), @NamedQuery(name = "Tipodocumento.findByNombrelargotipofactura", query = "SELECT t FROM Tipodocumento t WHERE t.nombrelargotipofactura = :nombrelargotipofactura order by t.nombrelargotipofactura"), @NamedQuery(name = "Tipodocumento.findByFormactbtipofactura", query = "SELECT t FROM Tipodocumento t WHERE t.formactbtipofactura = :formactbtipofactura order by t.nombrelargotipofactura"), @NamedQuery(name = "Tipodocumento.findByEstadotipofactura", query = "SELECT t FROM Tipodocumento t WHERE t.estadotipofactura = :estadotipofactura order by t.nombrelargotipofactura")})
/*     */ public class Tipodocumento
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idtipofactura")
/*     */   private Integer idtipofactura;
/*     */   @Size(max = 2)
/*     */   @Column(name = "nombrecortotipofactura")
/*     */   private String nombrecortotipofactura;
/*     */   @Size(max = 60)
/*     */   @Column(name = "nombrelargotipofactura")
/*     */   private String nombrelargotipofactura;
/*     */   @Size(max = 2)
/*     */   @Column(name = "formactbtipofactura")
/*     */   private String formactbtipofactura;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadotipofactura")
/*     */   private String estadotipofactura;
/*     */   @OneToMany(mappedBy = "idtipofactura")
/*     */   private Collection<Cabeceradocumento> cabeceradocumentoCollection;
/*     */   
/*     */   public Tipodocumento() {}
/*     */   
/*     */   public Tipodocumento(Integer idtipofactura) {
/*  68 */     this.idtipofactura = idtipofactura;
/*     */   }
/*     */   
/*     */   public Integer getIdtipofactura() {
/*  72 */     return this.idtipofactura;
/*     */   }
/*     */   
/*     */   public void setIdtipofactura(Integer idtipofactura) {
/*  76 */     this.idtipofactura = idtipofactura;
/*     */   }
/*     */   
/*     */   public String getNombrecortotipofactura() {
/*  80 */     return this.nombrecortotipofactura;
/*     */   }
/*     */   
/*     */   public void setNombrecortotipofactura(String nombrecortotipofactura) {
/*  84 */     this.nombrecortotipofactura = Utilidades.quitaCaracteresEspeciales(nombrecortotipofactura);
/*     */   }
/*     */   
/*     */   public String getNombrelargotipofactura() {
/*  88 */     return this.nombrelargotipofactura;
/*     */   }
/*     */   
/*     */   public String getNombreTipo() {
/*  92 */     String nombre = "";
/*  93 */     if (this.idtipofactura != null && this.idtipofactura.intValue() == 1) {
/*  94 */       nombre = "Factura";
/*  95 */     } else if (this.idtipofactura != null && this.idtipofactura.intValue() == 2) {
/*  96 */       nombre = "Proforma";
/*  97 */     } else if (this.idtipofactura != null && this.idtipofactura.intValue() == 300) {
/*  98 */       nombre = "Dar de Baja";
/*     */     } 
/* 100 */     return nombre;
/*     */   }
/*     */   
/*     */   public void setNombrelargotipofactura(String nombrelargotipofactura) {
/* 104 */     this.nombrelargotipofactura = Utilidades.quitaCaracteresEspeciales(nombrelargotipofactura);
/*     */   }
/*     */   
/*     */   public String getFormactbtipofactura() {
/* 108 */     return this.formactbtipofactura;
/*     */   }
/*     */   
/*     */   public void setFormactbtipofactura(String formactbtipofactura) {
/* 112 */     this.formactbtipofactura = formactbtipofactura;
/*     */   }
/*     */   
/*     */   public String getEstadotipofactura() {
/* 116 */     return this.estadotipofactura;
/*     */   }
/*     */   
/*     */   public void setEstadotipofactura(String estadotipofactura) {
/* 120 */     this.estadotipofactura = estadotipofactura;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Cabeceradocumento> getCabeceradocumentoCollection() {
/* 125 */     return this.cabeceradocumentoCollection;
/*     */   }
/*     */   
/*     */   public void setCabeceradocumentoCollection(Collection<Cabeceradocumento> cabeceradocumentoCollection) {
/* 129 */     this.cabeceradocumentoCollection = cabeceradocumentoCollection;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 134 */     int hash = 0;
/* 135 */     hash += (this.idtipofactura != null) ? this.idtipofactura.hashCode() : 0;
/* 136 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 142 */     if (!(object instanceof Tipodocumento)) {
/* 143 */       return false;
/*     */     }
/* 145 */     Tipodocumento other = (Tipodocumento)object;
/* 146 */     if ((this.idtipofactura == null && other.idtipofactura != null) || (this.idtipofactura != null && !this.idtipofactura.equals(other.idtipofactura))) {
/* 147 */       return false;
/*     */     }
/* 149 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 154 */     return "BS.Servicios.Entidades.Tipodocumento[ idtipofactura=" + this.idtipofactura + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Tipodocumento.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */