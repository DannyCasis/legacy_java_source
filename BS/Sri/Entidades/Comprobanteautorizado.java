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
/*     */ @Table(name = "comprobanteautorizado", schema = "sri")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Comprobanteautorizado.findAll", query = "SELECT c FROM Comprobanteautorizado c"), @NamedQuery(name = "Comprobanteautorizado.findByIdcomprobanteautorizado", query = "SELECT c FROM Comprobanteautorizado c WHERE c.idcomprobanteautorizado = :idcomprobanteautorizado"), @NamedQuery(name = "Comprobanteautorizado.findByCodigosricomprobante", query = "SELECT c FROM Comprobanteautorizado c WHERE c.codigosricomprobante = :codigosricomprobante"), @NamedQuery(name = "Comprobanteautorizado.findByComprobanteautorizado", query = "SELECT c FROM Comprobanteautorizado c WHERE c.comprobanteautorizado = :comprobanteautorizado"), @NamedQuery(name = "Comprobanteautorizado.findByNombrecortocomprobante", query = "SELECT c FROM Comprobanteautorizado c WHERE c.nombrecortocomprobante = :nombrecortocomprobante"), @NamedQuery(name = "Comprobanteautorizado.findBySecuencialcomprobante", query = "SELECT c FROM Comprobanteautorizado c WHERE c.secuencialcomprobante = :secuencialcomprobante"), @NamedQuery(name = "Comprobanteautorizado.findBySustentotribcomprobante", query = "SELECT c FROM Comprobanteautorizado c WHERE c.sustentotribcomprobante = :sustentotribcomprobante"), @NamedQuery(name = "Comprobanteautorizado.findByEstadocomprobante", query = "SELECT c FROM Comprobanteautorizado c WHERE c.estadocomprobante = :estadocomprobante")})
/*     */ public class Comprobanteautorizado
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idcomprobanteautorizado")
/*     */   private Integer idcomprobanteautorizado;
/*     */   @Size(max = 2)
/*     */   @Column(name = "codigosricomprobante")
/*     */   private String codigosricomprobante;
/*     */   @Size(max = 100)
/*     */   @Column(name = "comprobanteautorizado")
/*     */   private String comprobanteautorizado;
/*     */   @Size(max = 60)
/*     */   @Column(name = "nombrecortocomprobante")
/*     */   private String nombrecortocomprobante;
/*     */   @Size(max = 60)
/*     */   @Column(name = "secuencialcomprobante")
/*     */   private String secuencialcomprobante;
/*     */   @Size(max = 60)
/*     */   @Column(name = "sustentotribcomprobante")
/*     */   private String sustentotribcomprobante;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadocomprobante")
/*     */   private String estadocomprobante;
/*     */   
/*     */   public Comprobanteautorizado() {}
/*     */   
/*     */   public Comprobanteautorizado(Integer idcomprobanteautorizado) {
/*  71 */     this.idcomprobanteautorizado = idcomprobanteautorizado;
/*     */   }
/*     */   
/*     */   public Integer getIdcomprobanteautorizado() {
/*  75 */     return this.idcomprobanteautorizado;
/*     */   }
/*     */   
/*     */   public void setIdcomprobanteautorizado(Integer idcomprobanteautorizado) {
/*  79 */     this.idcomprobanteautorizado = idcomprobanteautorizado;
/*     */   }
/*     */   
/*     */   public String getCodigosricomprobante() {
/*  83 */     return this.codigosricomprobante;
/*     */   }
/*     */   
/*     */   public void setCodigosricomprobante(String codigosricomprobante) {
/*  87 */     this.codigosricomprobante = codigosricomprobante;
/*     */   }
/*     */   
/*     */   public String getComprobanteautorizado() {
/*  91 */     return this.comprobanteautorizado;
/*     */   }
/*     */   
/*     */   public void setComprobanteautorizado(String comprobanteautorizado) {
/*  95 */     this.comprobanteautorizado = Utilidades.quitaCaracteresEspeciales(comprobanteautorizado);
/*     */   }
/*     */   
/*     */   public String getNombrecortocomprobante() {
/*  99 */     return this.nombrecortocomprobante;
/*     */   }
/*     */   
/*     */   public void setNombrecortocomprobante(String nombrecortocomprobante) {
/* 103 */     this.nombrecortocomprobante = Utilidades.quitaCaracteresEspeciales(nombrecortocomprobante);
/*     */   }
/*     */   
/*     */   public String getSecuencialcomprobante() {
/* 107 */     return this.secuencialcomprobante;
/*     */   }
/*     */   
/*     */   public void setSecuencialcomprobante(String secuencialcomprobante) {
/* 111 */     this.secuencialcomprobante = secuencialcomprobante;
/*     */   }
/*     */   
/*     */   public String getSustentotribcomprobante() {
/* 115 */     return this.sustentotribcomprobante;
/*     */   }
/*     */   
/*     */   public void setSustentotribcomprobante(String sustentotribcomprobante) {
/* 119 */     this.sustentotribcomprobante = sustentotribcomprobante;
/*     */   }
/*     */   
/*     */   public String getEstadocomprobante() {
/* 123 */     return this.estadocomprobante;
/*     */   }
/*     */   
/*     */   public void setEstadocomprobante(String estadocomprobante) {
/* 127 */     this.estadocomprobante = estadocomprobante;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 132 */     int hash = 0;
/* 133 */     hash += (this.idcomprobanteautorizado != null) ? this.idcomprobanteautorizado.hashCode() : 0;
/* 134 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 140 */     if (!(object instanceof Comprobanteautorizado)) {
/* 141 */       return false;
/*     */     }
/* 143 */     Comprobanteautorizado other = (Comprobanteautorizado)object;
/* 144 */     if ((this.idcomprobanteautorizado == null && other.idcomprobanteautorizado != null) || (this.idcomprobanteautorizado != null && !this.idcomprobanteautorizado.equals(other.idcomprobanteautorizado))) {
/* 145 */       return false;
/*     */     }
/* 147 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 152 */     return "BS.Sri.Entidades.Comprobanteautorizado[ idcomprobanteautorizado=" + this.idcomprobanteautorizado + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Sri\Entidades\Comprobanteautorizado.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */