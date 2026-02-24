/*     */ package BS.Servicios.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import java.io.Serializable;
/*     */ import java.math.BigDecimal;
/*     */ import java.util.Collection;
/*     */ import java.util.Date;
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
/*     */ import javax.persistence.Temporal;
/*     */ import javax.persistence.TemporalType;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "analisis", schema = "servicios")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Analisis.findAll", query = "SELECT a FROM Analisis a"), @NamedQuery(name = "Analisis.findByIdanalisis", query = "SELECT a FROM Analisis a WHERE a.idanalisis = :idanalisis"), @NamedQuery(name = "Analisis.findByIdLaboratorio", query = "SELECT a FROM Analisis a WHERE a.idlaboratorio = :idlaboratorio and a.estadoanalisis = 'AC'"), @NamedQuery(name = "Analisis.findByDescripcionanalisis", query = "SELECT a FROM Analisis a WHERE a.descripcionanalisis = :descripcionanalisis"), @NamedQuery(name = "Analisis.findByMetodoanalisis", query = "SELECT a FROM Analisis a WHERE a.metodoanalisis = :metodoanalisis"), @NamedQuery(name = "Analisis.findByMetodoreferencialanalisis", query = "SELECT a FROM Analisis a WHERE a.metodoreferencialanalisis = :metodoreferencialanalisis"), @NamedQuery(name = "Analisis.findByUnidadanalisis", query = "SELECT a FROM Analisis a WHERE a.unidadanalisis = :unidadanalisis"), @NamedQuery(name = "Analisis.findBySubtotalanalisis", query = "SELECT a FROM Analisis a WHERE a.subtotalanalisis = :subtotalanalisis"), @NamedQuery(name = "Analisis.findByIvaanalisis", query = "SELECT a FROM Analisis a WHERE a.ivaanalisis = :ivaanalisis"), @NamedQuery(name = "Analisis.findByTotalanalisis", query = "SELECT a FROM Analisis a WHERE a.totalanalisis = :totalanalisis"), @NamedQuery(name = "Analisis.findByDescuentoporcentajeanalisis", query = "SELECT a FROM Analisis a WHERE a.descuentoporcentajeanalisis = :descuentoporcentajeanalisis"), @NamedQuery(name = "Analisis.findByDescuentoanalisis", query = "SELECT a FROM Analisis a WHERE a.descuentoanalisis = :descuentoanalisis"), @NamedQuery(name = "Analisis.findByIdempleado", query = "SELECT a FROM Analisis a WHERE a.idempleado = :idempleado and a.estadoanalisis = 'AC'"), @NamedQuery(name = "Analisis.findByLotesanalisis", query = "SELECT a FROM Analisis a WHERE a.lotesanalisis = :lotesanalisis"), @NamedQuery(name = "Analisis.findByDesdeanalisis", query = "SELECT a FROM Analisis a WHERE a.desdeanalisis = :desdeanalisis"), @NamedQuery(name = "Analisis.findByHastaanalisis", query = "SELECT a FROM Analisis a WHERE a.hastaanalisis = :hastaanalisis"), @NamedQuery(name = "Analisis.findByEstadoanalisis", query = "SELECT a FROM Analisis a WHERE a.estadoanalisis = :estadoanalisis")})
/*     */ public class Analisis
/*     */   implements Serializable
/*     */ {
/*     */   @OneToMany(mappedBy = "idanalisis")
/*     */   private Collection<Detallecabecera> detallecabeceraCollection;
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idanalisis")
/*     */   private Integer idanalisis;
/*     */   @Size(max = 200)
/*     */   @Column(name = "descripcionanalisis")
/*     */   private String descripcionanalisis;
/*     */   @Size(max = 100)
/*     */   @Column(name = "metodoanalisis")
/*     */   private String metodoanalisis;
/*     */   @Size(max = 100)
/*     */   @Column(name = "metodoreferencialanalisis")
/*     */   private String metodoreferencialanalisis;
/*     */   @Size(max = 100)
/*     */   @Column(name = "unidadanalisis")
/*     */   private String unidadanalisis;
/*     */   @Column(name = "subtotalanalisis")
/*     */   private BigDecimal subtotalanalisis;
/*     */   @Column(name = "ivaanalisis")
/*     */   private BigDecimal ivaanalisis;
/*     */   @Column(name = "totalanalisis")
/*     */   private BigDecimal totalanalisis;
/*     */   @Column(name = "descuentoporcentajeanalisis")
/*     */   private BigDecimal descuentoporcentajeanalisis;
/*     */   @Column(name = "descuentoanalisis")
/*     */   private BigDecimal descuentoanalisis;
/*     */   @Column(name = "idempleado")
/*     */   private Integer idempleado;
/*     */   @Column(name = "lotesanalisis")
/*     */   private Integer lotesanalisis;
/*     */   @Column(name = "desdeanalisis")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date desdeanalisis;
/*     */   @Column(name = "hastaanalisis")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date hastaanalisis;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadoanalisis")
/*     */   private String estadoanalisis;
/*     */   @JoinColumn(name = "idunidadanalisis", referencedColumnName = "idunidadanilisis")
/*     */   @ManyToOne
/*     */   private Unidadanalisis idunidadanalisis;
/*     */   @JoinColumn(name = "idtipoanalisis", referencedColumnName = "idtipoanalisis")
/*     */   @ManyToOne
/*     */   private Tipoanalisis idtipoanalisis;
/*     */   @JoinColumn(name = "idmetodorefer", referencedColumnName = "idmetodorefencia")
/*     */   @ManyToOne
/*     */   private Metodoreferencia idmetodorefer;
/*     */   @JoinColumn(name = "idmetodo", referencedColumnName = "idmetodo")
/*     */   @ManyToOne
/*     */   private Metodo idmetodo;
/*     */   @JoinColumn(name = "idlaboratorio", referencedColumnName = "idlaboratorio")
/*     */   @ManyToOne
/*     */   private Laboratorio idlaboratorio;
/*     */   
/*     */   public Analisis() {}
/*     */   
/*     */   public Analisis(Integer idanalisis) {
/* 124 */     this.idanalisis = idanalisis;
/*     */   }
/*     */   
/*     */   public Integer getIdanalisis() {
/* 128 */     return this.idanalisis;
/*     */   }
/*     */   
/*     */   public void setIdanalisis(Integer idanalisis) {
/* 132 */     this.idanalisis = idanalisis;
/*     */   }
/*     */   
/*     */   public String getDescripcionanalisis() {
/* 136 */     return Utilidades.quitaCaracteresEspeciales(this.descripcionanalisis);
/*     */   }
/*     */   
/*     */   public void setDescripcionanalisis(String descripcionanalisis) {
/* 140 */     this.descripcionanalisis = Utilidades.quitaCaracteresEspeciales(descripcionanalisis);
/*     */   }
/*     */   
/*     */   public String getMetodoanalisis() {
/* 144 */     return this.metodoanalisis;
/*     */   }
/*     */   
/*     */   public void setMetodoanalisis(String metodoanalisis) {
/* 148 */     this.metodoanalisis = metodoanalisis;
/*     */   }
/*     */   
/*     */   public String getMetodoreferencialanalisis() {
/* 152 */     return this.metodoreferencialanalisis;
/*     */   }
/*     */   
/*     */   public void setMetodoreferencialanalisis(String metodoreferencialanalisis) {
/* 156 */     this.metodoreferencialanalisis = metodoreferencialanalisis;
/*     */   }
/*     */   
/*     */   public String getUnidadanalisis() {
/* 160 */     return this.unidadanalisis;
/*     */   }
/*     */   
/*     */   public void setUnidadanalisis(String unidadanalisis) {
/* 164 */     this.unidadanalisis = unidadanalisis;
/*     */   }
/*     */   
/*     */   public BigDecimal getSubtotalanalisis() {
/* 168 */     return this.subtotalanalisis;
/*     */   }
/*     */   
/*     */   public void setSubtotalanalisis(BigDecimal subtotalanalisis) {
/* 172 */     this.subtotalanalisis = subtotalanalisis;
/*     */   }
/*     */   
/*     */   public BigDecimal getIvaanalisis() {
/* 176 */     return this.ivaanalisis;
/*     */   }
/*     */   
/*     */   public void setIvaanalisis(BigDecimal ivaanalisis) {
/* 180 */     this.ivaanalisis = ivaanalisis;
/*     */   }
/*     */   
/*     */   public BigDecimal getTotalanalisis() {
/* 184 */     return this.totalanalisis;
/*     */   }
/*     */   
/*     */   public void setTotalanalisis(BigDecimal totalanalisis) {
/* 188 */     this.totalanalisis = totalanalisis;
/*     */   }
/*     */   
/*     */   public BigDecimal getDescuentoporcentajeanalisis() {
/* 192 */     return this.descuentoporcentajeanalisis;
/*     */   }
/*     */   
/*     */   public void setDescuentoporcentajeanalisis(BigDecimal descuentoporcentajeanalisis) {
/* 196 */     this.descuentoporcentajeanalisis = descuentoporcentajeanalisis;
/*     */   }
/*     */   
/*     */   public BigDecimal getDescuentoanalisis() {
/* 200 */     return this.descuentoanalisis;
/*     */   }
/*     */   
/*     */   public void setDescuentoanalisis(BigDecimal descuentoanalisis) {
/* 204 */     this.descuentoanalisis = descuentoanalisis;
/*     */   }
/*     */   
/*     */   public Integer getIdempleado() {
/* 208 */     return this.idempleado;
/*     */   }
/*     */   
/*     */   public void setIdempleado(Integer idempleado) {
/* 212 */     this.idempleado = idempleado;
/*     */   }
/*     */   
/*     */   public Integer getLotesanalisis() {
/* 216 */     return this.lotesanalisis;
/*     */   }
/*     */   
/*     */   public void setLotesanalisis(Integer lotesanalisis) {
/* 220 */     this.lotesanalisis = lotesanalisis;
/*     */   }
/*     */   
/*     */   public Date getDesdeanalisis() {
/* 224 */     return this.desdeanalisis;
/*     */   }
/*     */   
/*     */   public void setDesdeanalisis(Date desdeanalisis) {
/* 228 */     this.desdeanalisis = desdeanalisis;
/*     */   }
/*     */   
/*     */   public Date getHastaanalisis() {
/* 232 */     return this.hastaanalisis;
/*     */   }
/*     */   
/*     */   public void setHastaanalisis(Date hastaanalisis) {
/* 236 */     this.hastaanalisis = hastaanalisis;
/*     */   }
/*     */   
/*     */   public String getEstadoanalisis() {
/* 240 */     return this.estadoanalisis;
/*     */   }
/*     */   
/*     */   public void setEstadoanalisis(String estadoanalisis) {
/* 244 */     this.estadoanalisis = estadoanalisis;
/*     */   }
/*     */   
/*     */   public Unidadanalisis getIdunidadanalisis() {
/* 248 */     return this.idunidadanalisis;
/*     */   }
/*     */   
/*     */   public void setIdunidadanalisis(Unidadanalisis idunidadanalisis) {
/* 252 */     this.idunidadanalisis = idunidadanalisis;
/*     */   }
/*     */   
/*     */   public Tipoanalisis getIdtipoanalisis() {
/* 256 */     return this.idtipoanalisis;
/*     */   }
/*     */   
/*     */   public void setIdtipoanalisis(Tipoanalisis idtipoanalisis) {
/* 260 */     this.idtipoanalisis = idtipoanalisis;
/*     */   }
/*     */   
/*     */   public Metodoreferencia getIdmetodorefer() {
/* 264 */     return this.idmetodorefer;
/*     */   }
/*     */   
/*     */   public void setIdmetodorefer(Metodoreferencia idmetodorefer) {
/* 268 */     this.idmetodorefer = idmetodorefer;
/*     */   }
/*     */   
/*     */   public Metodo getIdmetodo() {
/* 272 */     return this.idmetodo;
/*     */   }
/*     */   
/*     */   public void setIdmetodo(Metodo idmetodo) {
/* 276 */     this.idmetodo = idmetodo;
/*     */   }
/*     */   
/*     */   public Laboratorio getIdlaboratorio() {
/* 280 */     return this.idlaboratorio;
/*     */   }
/*     */   
/*     */   public void setIdlaboratorio(Laboratorio idlaboratorio) {
/* 284 */     this.idlaboratorio = idlaboratorio;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 289 */     int hash = 0;
/* 290 */     hash += (this.idanalisis != null) ? this.idanalisis.hashCode() : 0;
/* 291 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 297 */     if (!(object instanceof Analisis)) {
/* 298 */       return false;
/*     */     }
/* 300 */     Analisis other = (Analisis)object;
/* 301 */     if ((this.idanalisis == null && other.idanalisis != null) || (this.idanalisis != null && !this.idanalisis.equals(other.idanalisis))) {
/* 302 */       return false;
/*     */     }
/* 304 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 309 */     return "BS.Servicios.Entidades.Analisis[ idanalisis=" + this.idanalisis + " ]";
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Detallecabecera> getDetallecabeceraCollection() {
/* 314 */     return this.detallecabeceraCollection;
/*     */   }
/*     */   
/*     */   public void setDetallecabeceraCollection(Collection<Detallecabecera> detallecabeceraCollection) {
/* 318 */     this.detallecabeceraCollection = detallecabeceraCollection;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Analisis.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */