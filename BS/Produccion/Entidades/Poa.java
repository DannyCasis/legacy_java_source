/*     */ package BS.Produccion.Entidades;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.math.BigDecimal;
/*     */ import java.math.RoundingMode;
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "poa", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Poa.findAll", query = "SELECT p FROM Poa p"), @NamedQuery(name = "Poa.findByIdpoa", query = "SELECT p FROM Poa p WHERE p.idpoa = :idpoa"), @NamedQuery(name = "Poa.findByIdlaboratorio", query = "SELECT p FROM Poa p WHERE p.idlaboratorio = :idlaboratorio"), @NamedQuery(name = "Poa.findByFechapoa", query = "SELECT p FROM Poa p WHERE p.fechapoa = :fechapoa"), @NamedQuery(name = "Poa.findByProductividadpoa", query = "SELECT p FROM Poa p WHERE p.productividadpoa = :productividadpoa"), @NamedQuery(name = "Poa.findBySemillakgpoa", query = "SELECT p FROM Poa p WHERE p.semillakgpoa = :semillakgpoa"), @NamedQuery(name = "Poa.findByPreciokgpoa", query = "SELECT p FROM Poa p WHERE p.preciokgpoa = :preciokgpoa"), @NamedQuery(name = "Poa.findByIngresopoa", query = "SELECT p FROM Poa p WHERE p.ingresopoa = :ingresopoa"), @NamedQuery(name = "Poa.findBySuperficiehapoa", query = "SELECT p FROM Poa p WHERE p.superficiehapoa = :superficiehapoa"), @NamedQuery(name = "Poa.findBySuperficieporcentajepoa", query = "SELECT p FROM Poa p WHERE p.superficieporcentajepoa = :superficieporcentajepoa"), @NamedQuery(name = "Poa.findByPresupuestopoa", query = "SELECT p FROM Poa p WHERE p.presupuestopoa = :presupuestopoa"), @NamedQuery(name = "Poa.findByEstadopoa", query = "SELECT p FROM Poa p WHERE p.estadopoa = :estadopoa")})
/*     */ public class Poa
/*     */   implements Serializable
/*     */ {
/*     */   @JoinColumn(name = "idestacion", referencedColumnName = "idestacion")
/*     */   @ManyToOne
/*     */   private Estacion idestacion;
/*     */   @Column(name = "idanalisis")
/*     */   private Integer idanalisis;
/*     */   @Column(name = "idlaboratorio")
/*     */   private Integer idlaboratorio;
/*     */   @JoinColumn(name = "idproyecto", referencedColumnName = "idproyecto")
/*     */   @ManyToOne
/*     */   private Proyecto idproyecto;
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idpoa")
/*     */   private Integer idpoa;
/*     */   @Column(name = "fechapoa")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechapoa;
/*     */   @Column(name = "productividadpoa")
/*     */   private BigDecimal productividadpoa;
/*     */   @Column(name = "semillakgpoa")
/*     */   private BigDecimal semillakgpoa;
/*     */   @Column(name = "preciokgpoa")
/*     */   private BigDecimal preciokgpoa;
/*     */   @Column(name = "ingresopoa")
/*     */   private BigDecimal ingresopoa;
/*     */   @Column(name = "superficiehapoa")
/*     */   private BigDecimal superficiehapoa;
/*     */   @Column(name = "superficieporcentajepoa")
/*     */   private BigDecimal superficieporcentajepoa;
/*     */   @Column(name = "presupuestopoa")
/*     */   private BigDecimal presupuestopoa;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadopoa")
/*     */   private String estadopoa;
/*     */   @JoinColumn(name = "idvariedad", referencedColumnName = "idvariedad")
/*     */   @ManyToOne
/*     */   private Variedad idvariedad;
/*     */   @JoinColumn(name = "idlote", referencedColumnName = "idlote")
/*     */   @ManyToOne
/*     */   private Lote idlote;
/*     */   @JoinColumn(name = "idlote1", referencedColumnName = "idlote")
/*     */   @ManyToOne
/*     */   private Lote idlote1;
/*     */   @JoinColumn(name = "idlote2", referencedColumnName = "idlote")
/*     */   @ManyToOne
/*     */   private Lote idlote2;
/*     */   @JoinColumn(name = "idlote3", referencedColumnName = "idlote")
/*     */   @ManyToOne
/*     */   private Lote idlote3;
/*     */   @JoinColumn(name = "idlote4", referencedColumnName = "idlote")
/*     */   @ManyToOne
/*     */   private Lote idlote4;
/*     */   @JoinColumn(name = "idcategoria", referencedColumnName = "idcategoria")
/*     */   @ManyToOne
/*     */   private Categoria idcategoria;
/*     */   @OneToMany(mappedBy = "idpoa")
/*     */   private Collection<Librodecampo> librodecampoCollection;
/*     */   
/*     */   public Poa() {}
/*     */   
/*     */   public Poa(Integer idpoa) {
/* 120 */     this.idpoa = idpoa;
/*     */   }
/*     */   
/*     */   public Integer getIdpoa() {
/* 124 */     return this.idpoa;
/*     */   }
/*     */   
/*     */   public void setIdpoa(Integer idpoa) {
/* 128 */     this.idpoa = idpoa;
/*     */   }
/*     */   
/*     */   public Date getFechapoa() {
/* 132 */     return this.fechapoa;
/*     */   }
/*     */   
/*     */   public void setFechapoa(Date fechapoa) {
/* 136 */     this.fechapoa = fechapoa;
/*     */   }
/*     */   
/*     */   public BigDecimal getProductividadpoa() {
/* 140 */     return this.productividadpoa;
/*     */   }
/*     */   
/*     */   public void setProductividadpoa(BigDecimal productividadpoa) {
/* 144 */     this.productividadpoa = productividadpoa;
/*     */   }
/*     */   
/*     */   public BigDecimal getSemillakgpoa() {
/* 148 */     return this.semillakgpoa;
/*     */   }
/*     */   
/*     */   public void setSemillakgpoa(BigDecimal semillakgpoa) {
/* 152 */     this.semillakgpoa = semillakgpoa;
/*     */   }
/*     */   
/*     */   public BigDecimal getPreciokgpoa() {
/* 156 */     return this.preciokgpoa;
/*     */   }
/*     */   
/*     */   public void setPreciokgpoa(BigDecimal preciokgpoa) {
/* 160 */     this.preciokgpoa = preciokgpoa;
/*     */   }
/*     */   
/*     */   public BigDecimal getIngresopoa() {
/* 164 */     return this.ingresopoa;
/*     */   }
/*     */   
/*     */   public void setIngresopoa(BigDecimal ingresopoa) {
/* 168 */     this.ingresopoa = ingresopoa;
/*     */   }
/*     */   
/*     */   public BigDecimal getSuperficiehapoa() {
/* 172 */     return this.superficiehapoa.abs();
/*     */   }
/*     */   
/*     */   public void setSuperficiehapoa(BigDecimal superficiehapoa) {
/* 176 */     this.superficiehapoa = superficiehapoa;
/*     */   }
/*     */   
/*     */   public BigDecimal getSuperficieporcentajepoa() {
/* 180 */     return this.superficieporcentajepoa;
/*     */   }
/*     */   
/*     */   public void setSuperficieporcentajepoa(BigDecimal superficieporcentajepoa) {
/* 184 */     this.superficieporcentajepoa = superficieporcentajepoa;
/*     */   }
/*     */   
/*     */   public BigDecimal getPresupuestopoa() {
/* 188 */     return this.presupuestopoa.setScale(2, RoundingMode.HALF_UP);
/*     */   }
/*     */   
/*     */   public void setPresupuestopoa(BigDecimal presupuestopoa) {
/* 192 */     this.presupuestopoa = presupuestopoa;
/*     */   }
/*     */   
/*     */   public String getEstadopoa() {
/* 196 */     return this.estadopoa;
/*     */   }
/*     */   
/*     */   public void setEstadopoa(String estadopoa) {
/* 200 */     this.estadopoa = estadopoa;
/*     */   }
/*     */   
/*     */   public Variedad getIdvariedad() {
/* 204 */     return this.idvariedad;
/*     */   }
/*     */   
/*     */   public void setIdvariedad(Variedad idvariedad) {
/* 208 */     this.idvariedad = idvariedad;
/*     */   }
/*     */   
/*     */   public Lote getIdlote() {
/* 212 */     return this.idlote;
/*     */   }
/*     */   
/*     */   public void setIdlote(Lote idlote) {
/* 216 */     this.idlote = idlote;
/*     */   }
/*     */   
/*     */   public Categoria getIdcategoria() {
/* 220 */     return this.idcategoria;
/*     */   }
/*     */   
/*     */   public void setIdcategoria(Categoria idcategoria) {
/* 224 */     this.idcategoria = idcategoria;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Librodecampo> getLibrodecampoCollection() {
/* 229 */     return this.librodecampoCollection;
/*     */   }
/*     */   
/*     */   public void setLibrodecampoCollection(Collection<Librodecampo> librodecampoCollection) {
/* 233 */     this.librodecampoCollection = librodecampoCollection;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 238 */     int hash = 0;
/* 239 */     hash += (this.idpoa != null) ? this.idpoa.hashCode() : 0;
/* 240 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 246 */     if (!(object instanceof Poa)) {
/* 247 */       return false;
/*     */     }
/* 249 */     Poa other = (Poa)object;
/* 250 */     if ((this.idpoa == null && other.idpoa != null) || (this.idpoa != null && !this.idpoa.equals(other.idpoa))) {
/* 251 */       return false;
/*     */     }
/* 253 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 258 */     return getIdvariedad().getIdespecie().getEstadoespecie() + " / " + getIdvariedad().getDescripcionvariedad();
/*     */   }
/*     */   
/*     */   public Proyecto getIdproyecto() {
/* 262 */     return this.idproyecto;
/*     */   }
/*     */   
/*     */   public void setIdproyecto(Proyecto idproyecto) {
/* 266 */     this.idproyecto = idproyecto;
/*     */   }
/*     */   
/*     */   public Integer getIdlaboratorio() {
/* 270 */     return this.idlaboratorio;
/*     */   }
/*     */   
/*     */   public void setIdlaboratorio(Integer idlaboratorio) {
/* 274 */     this.idlaboratorio = idlaboratorio;
/*     */   }
/*     */   
/*     */   public Integer getIdanalisis() {
/* 278 */     return this.idanalisis;
/*     */   }
/*     */   
/*     */   public void setIdanalisis(Integer idanalisis) {
/* 282 */     this.idanalisis = idanalisis;
/*     */   }
/*     */   
/*     */   public Estacion getIdestacion() {
/* 286 */     return this.idestacion;
/*     */   }
/*     */   
/*     */   public void setIdestacion(Estacion idestacion) {
/* 290 */     this.idestacion = idestacion;
/*     */   }
/*     */   
/*     */   public Lote getIdlote1() {
/* 294 */     return this.idlote1;
/*     */   }
/*     */   
/*     */   public void setIdlote1(Lote idlote1) {
/* 298 */     this.idlote1 = idlote1;
/*     */   }
/*     */   
/*     */   public Lote getIdlote2() {
/* 302 */     return this.idlote2;
/*     */   }
/*     */   
/*     */   public void setIdlote2(Lote idlote2) {
/* 306 */     this.idlote2 = idlote2;
/*     */   }
/*     */   
/*     */   public Lote getIdlote3() {
/* 310 */     return this.idlote3;
/*     */   }
/*     */   
/*     */   public void setIdlote3(Lote idlote3) {
/* 314 */     this.idlote3 = idlote3;
/*     */   }
/*     */   
/*     */   public Lote getIdlote4() {
/* 318 */     return this.idlote4;
/*     */   }
/*     */   
/*     */   public void setIdlote4(Lote idlote4) {
/* 322 */     this.idlote4 = idlote4;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Poa.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */