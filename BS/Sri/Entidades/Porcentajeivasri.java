/*     */ package BS.Sri.Entidades;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.math.BigDecimal;
/*     */ import java.util.Date;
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
/*     */ import javax.persistence.Temporal;
/*     */ import javax.persistence.TemporalType;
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
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "porcentajeivasri", schema = "sri")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Porcentajeivasri.findAll", query = "SELECT p FROM Porcentajeivasri p"), @NamedQuery(name = "Porcentajeivasri.findByIdporcentajeivasri", query = "SELECT p FROM Porcentajeivasri p WHERE p.idporcentajeivasri = :idporcentajeivasri"), @NamedQuery(name = "Porcentajeivasri.findByCodigoporcentajeivasri", query = "SELECT p FROM Porcentajeivasri p WHERE p.codigoporcentajeivasri = :codigoporcentajeivasri"), @NamedQuery(name = "Porcentajeivasri.findByValorporcentajeiva", query = "SELECT p FROM Porcentajeivasri p WHERE p.valorporcentajeiva = :valorporcentajeiva"), @NamedQuery(name = "Porcentajeivasri.findByFechainicioporcentajeiva", query = "SELECT p FROM Porcentajeivasri p WHERE p.fechainicioporcentajeiva = :fechainicioporcentajeiva"), @NamedQuery(name = "Porcentajeivasri.findByFechafinporcentajeiva", query = "SELECT p FROM Porcentajeivasri p WHERE p.fechafinporcentajeiva = :fechafinporcentajeiva"), @NamedQuery(name = "Porcentajeivasri.findByFechaonporcentajeiva", query = "SELECT p FROM Porcentajeivasri p WHERE p.fechaonporcentajeiva = :fechaonporcentajeiva"), @NamedQuery(name = "Porcentajeivasri.findByFechaoffporcentajeiva", query = "SELECT p FROM Porcentajeivasri p WHERE p.fechaoffporcentajeiva = :fechaoffporcentajeiva"), @NamedQuery(name = "Porcentajeivasri.findByEstadoporcentajeiva", query = "SELECT p FROM Porcentajeivasri p WHERE p.estadoporcentajeiva = :estadoporcentajeiva")})
/*     */ public class Porcentajeivasri
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idporcentajeivasri")
/*     */   private Integer idporcentajeivasri;
/*     */   @Column(name = "codigoporcentajeivasri")
/*     */   private Integer codigoporcentajeivasri;
/*     */   @Column(name = "valorporcentajeiva")
/*     */   private BigDecimal valorporcentajeiva;
/*     */   @Column(name = "fechainicioporcentajeiva")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechainicioporcentajeiva;
/*     */   @Column(name = "fechafinporcentajeiva")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechafinporcentajeiva;
/*     */   @Column(name = "fechaonporcentajeiva")
/*     */   private Integer fechaonporcentajeiva;
/*     */   @Column(name = "fechaoffporcentajeiva")
/*     */   private Integer fechaoffporcentajeiva;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadoporcentajeiva")
/*     */   private String estadoporcentajeiva;
/*     */   
/*     */   public Porcentajeivasri() {}
/*     */   
/*     */   public Porcentajeivasri(Integer idporcentajeivasri) {
/*  75 */     this.idporcentajeivasri = idporcentajeivasri;
/*     */   }
/*     */   
/*     */   public Integer getIdporcentajeivasri() {
/*  79 */     return this.idporcentajeivasri;
/*     */   }
/*     */   
/*     */   public void setIdporcentajeivasri(Integer idporcentajeivasri) {
/*  83 */     this.idporcentajeivasri = idporcentajeivasri;
/*     */   }
/*     */   
/*     */   public Integer getCodigoporcentajeivasri() {
/*  87 */     return this.codigoporcentajeivasri;
/*     */   }
/*     */   
/*     */   public void setCodigoporcentajeivasri(Integer codigoporcentajeivasri) {
/*  91 */     this.codigoporcentajeivasri = codigoporcentajeivasri;
/*     */   }
/*     */   
/*     */   public BigDecimal getValorporcentajeiva() {
/*  95 */     return this.valorporcentajeiva;
/*     */   }
/*     */   
/*     */   public void setValorporcentajeiva(BigDecimal valorporcentajeiva) {
/*  99 */     this.valorporcentajeiva = valorporcentajeiva;
/*     */   }
/*     */   
/*     */   public Date getFechainicioporcentajeiva() {
/* 103 */     return this.fechainicioporcentajeiva;
/*     */   }
/*     */   
/*     */   public void setFechainicioporcentajeiva(Date fechainicioporcentajeiva) {
/* 107 */     this.fechainicioporcentajeiva = fechainicioporcentajeiva;
/*     */   }
/*     */   
/*     */   public Date getFechafinporcentajeiva() {
/* 111 */     return this.fechafinporcentajeiva;
/*     */   }
/*     */   
/*     */   public void setFechafinporcentajeiva(Date fechafinporcentajeiva) {
/* 115 */     this.fechafinporcentajeiva = fechafinporcentajeiva;
/*     */   }
/*     */   
/*     */   public Integer getFechaonporcentajeiva() {
/* 119 */     return this.fechaonporcentajeiva;
/*     */   }
/*     */   
/*     */   public void setFechaonporcentajeiva(Integer fechaonporcentajeiva) {
/* 123 */     this.fechaonporcentajeiva = fechaonporcentajeiva;
/*     */   }
/*     */   
/*     */   public Integer getFechaoffporcentajeiva() {
/* 127 */     return this.fechaoffporcentajeiva;
/*     */   }
/*     */   
/*     */   public void setFechaoffporcentajeiva(Integer fechaoffporcentajeiva) {
/* 131 */     this.fechaoffporcentajeiva = fechaoffporcentajeiva;
/*     */   }
/*     */   
/*     */   public String getEstadoporcentajeiva() {
/* 135 */     return this.estadoporcentajeiva;
/*     */   }
/*     */   
/*     */   public void setEstadoporcentajeiva(String estadoporcentajeiva) {
/* 139 */     this.estadoporcentajeiva = estadoporcentajeiva;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 144 */     int hash = 0;
/* 145 */     hash += (this.idporcentajeivasri != null) ? this.idporcentajeivasri.hashCode() : 0;
/* 146 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 152 */     if (!(object instanceof Porcentajeivasri)) {
/* 153 */       return false;
/*     */     }
/* 155 */     Porcentajeivasri other = (Porcentajeivasri)object;
/* 156 */     if ((this.idporcentajeivasri == null && other.idporcentajeivasri != null) || (this.idporcentajeivasri != null && !this.idporcentajeivasri.equals(other.idporcentajeivasri))) {
/* 157 */       return false;
/*     */     }
/* 159 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 164 */     return "BS.Sri.Entidades.Porcentajeivasri[ idporcentajeivasri=" + this.idporcentajeivasri + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Sri\Entidades\Porcentajeivasri.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */