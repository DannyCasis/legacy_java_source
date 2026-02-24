/*     */ package BS.Produccion.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import java.io.Serializable;
/*     */ import java.math.BigDecimal;
/*     */ import java.math.RoundingMode;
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
/*     */ import javax.persistence.Transient;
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
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "variedad", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Variedad.findAll", query = "SELECT v FROM Variedad v order by v.idespecie.idproyecto.descripcion, v.idespecie.nombrevulgarespece, v.descripcionvariedad"), @NamedQuery(name = "Variedad.findByIdvariedad", query = "SELECT v FROM Variedad v WHERE v.idvariedad = :idvariedad and v.estadovariedad='AC' order by v.idespecie.idproyecto.descripcion, v.idespecie.nombrevulgarespece, v.descripcionvariedad"), @NamedQuery(name = "Variedad.findByIdespecie", query = "SELECT v FROM Variedad v WHERE v.idespecie.idespecie = :idespecie and v.estadovariedad='AC' order by v.idespecie.idproyecto.descripcion, v.idespecie.nombrevulgarespece, v.descripcionvariedad"), @NamedQuery(name = "Variedad.findByDescripcionvariedad", query = "SELECT v FROM Variedad v WHERE v.descripcionvariedad = :descripcionvariedad order by v.idespecie.idproyecto.descripcion, v.idespecie.nombrevulgarespece, v.descripcionvariedad"), @NamedQuery(name = "Variedad.findByDescripcionvariedadIdEspecie", query = "SELECT v FROM Variedad v WHERE v.descripcionvariedad = :descripcionvariedad and v.idespecie.idespecie = :idespecie and v.estadovariedad='AC' order by v.idespecie.idproyecto.descripcion, v.idespecie.nombrevulgarespece, v.descripcionvariedad"), @NamedQuery(name = "Variedad.findByObservacionvariedad", query = "SELECT v FROM Variedad v WHERE v.observacionvariedad = :observacionvariedad order by v.idespecie.idproyecto.descripcion, v.idespecie.nombrevulgarespece, v.descripcionvariedad"), @NamedQuery(name = "Variedad.findByEstadovariedad", query = "SELECT v FROM Variedad v WHERE v.estadovariedad = :estadovariedad order by v.idespecie.idproyecto.descripcion, v.idespecie.nombrevulgarespece, v.descripcionvariedad"), @NamedQuery(name = "Variedad.findByCiclo", query = "SELECT v FROM Variedad v WHERE v.ciclo = :ciclo order by v.idespecie.idproyecto.descripcion, v.idespecie.nombrevulgarespece, v.descripcionvariedad"), @NamedQuery(name = "Variedad.findByTiempociclo", query = "SELECT v FROM Variedad v WHERE v.tiempociclo = :tiempociclo order by v.idespecie.idproyecto.descripcion, v.idespecie.nombrevulgarespece, v.descripcionvariedad"), @NamedQuery(name = "Variedad.findBySubtotalanalisis", query = "SELECT v FROM Variedad v WHERE v.subtotalanalisis = :subtotalanalisis order by v.idespecie.idproyecto.descripcion, v.idespecie.nombrevulgarespece, v.descripcionvariedad"), @NamedQuery(name = "Variedad.findByIvaanalisis", query = "SELECT v FROM Variedad v WHERE v.ivaanalisis = :ivaanalisis order by v.idespecie.idproyecto.descripcion, v.idespecie.nombrevulgarespece, v.descripcionvariedad"), @NamedQuery(name = "Variedad.findByTotalanalisis", query = "SELECT v FROM Variedad v WHERE v.totalanalisis = :totalanalisis order by v.idespecie.idproyecto.descripcion, v.idespecie.nombrevulgarespece, v.descripcionvariedad")})
/*     */ public class Variedad
/*     */   implements Serializable
/*     */ {
/*     */   @Column(name = "hidridosn")
/*     */   private Boolean hidridosn;
/*     */   @OneToMany(mappedBy = "idvariedad")
/*     */   private Collection<Kardex> kardexCollection;
/*     */   @OneToMany(mappedBy = "idvariedad")
/*     */   private Collection<Librodecampo> librodecampoCollection;
/*     */   @OneToMany(mappedBy = "idvariedad")
/*     */   private Collection<Poa> poaCollection;
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idvariedad")
/*     */   private Integer idvariedad;
/*     */   @Size(max = 1000)
/*     */   @Column(name = "descripcionvariedad")
/*     */   private String descripcionvariedad;
/*     */   @Size(max = 2000)
/*     */   @Column(name = "observacionvariedad")
/*     */   private String observacionvariedad;
/*     */   @Size(max = 20)
/*     */   @Column(name = "estadovariedad")
/*     */   private String estadovariedad;
/*     */   @Column(name = "ciclo")
/*     */   private Integer ciclo;
/*     */   @Size(max = 2)
/*     */   @Column(name = "tiempociclo")
/*     */   private String tiempociclo;
/*     */   @Column(name = "subtotalanalisis")
/*     */   private BigDecimal subtotalanalisis;
/*     */   @Column(name = "ivaanalisis")
/*     */   private BigDecimal ivaanalisis;
/*     */   @Column(name = "totalanalisis")
/*     */   private BigDecimal totalanalisis;
/*     */   @JoinColumn(name = "idespecie", referencedColumnName = "idespecie")
/*     */   @ManyToOne
/*     */   private Especie idespecie;
/*     */   @Transient
/*     */   private Tipocosecha tipocosecha;
/*     */   @Transient
/*     */   private BigDecimal rendimientoestimado;
/*     */   @Transient
/*     */   private Integer idunidad;
/*     */   @Transient
/*     */   private Integer primertrimestre;
/*     */   @Transient
/*     */   private Integer segundotrimestre;
/*     */   @Transient
/*     */   private Integer tercertrimestre;
/*     */   @Transient
/*     */   private Integer cuartotrimestre;
/*     */   
/*     */   public Variedad() {}
/*     */   
/*     */   public Variedad(Integer idvariedad) {
/* 118 */     this.idvariedad = idvariedad;
/*     */   }
/*     */   
/*     */   public Integer getIdvariedad() {
/* 122 */     return this.idvariedad;
/*     */   }
/*     */   
/*     */   public void setIdvariedad(Integer idvariedad) {
/* 126 */     this.idvariedad = idvariedad;
/*     */   }
/*     */   
/*     */   public String getDescripcionvariedad() {
/* 130 */     return Utilidades.quitaCaracteresEspeciales(this.descripcionvariedad);
/*     */   }
/*     */   
/*     */   public void setDescripcionvariedad(String descripcionvariedad) {
/* 134 */     this.descripcionvariedad = Utilidades.quitaCaracteresEspeciales(descripcionvariedad);
/*     */   }
/*     */   
/*     */   public String getObservacionvariedad() {
/* 138 */     return Utilidades.quitaCaracteresEspeciales(this.observacionvariedad);
/*     */   }
/*     */   
/*     */   public void setObservacionvariedad(String observacionvariedad) {
/* 142 */     this.observacionvariedad = Utilidades.quitaCaracteresEspeciales(observacionvariedad);
/*     */   }
/*     */   
/*     */   public String getEstadovariedad() {
/* 146 */     return this.estadovariedad;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/* 150 */     String estado = "ACTIVO";
/* 151 */     if (this.estadovariedad.equals("IN")) {
/* 152 */       estado = "INACTIVO";
/*     */     }
/* 154 */     return estado;
/*     */   }
/*     */   
/*     */   public void setEstadovariedad(String estadovariedad) {
/* 158 */     this.estadovariedad = estadovariedad;
/*     */   }
/*     */   
/*     */   public Integer getCiclo() {
/* 162 */     return this.ciclo;
/*     */   }
/*     */   
/*     */   public void setCiclo(Integer ciclo) {
/* 166 */     this.ciclo = ciclo;
/*     */   }
/*     */   
/*     */   public String getTiempociclo() {
/* 170 */     return this.tiempociclo;
/*     */   }
/*     */   
/*     */   public void setTiempociclo(String tiempociclo) {
/* 174 */     this.tiempociclo = tiempociclo;
/*     */   }
/*     */   
/*     */   public BigDecimal getSubtotalanalisis() {
/* 178 */     return this.subtotalanalisis;
/*     */   }
/*     */   
/*     */   public void setSubtotalanalisis(BigDecimal subtotalanalisis) {
/* 182 */     this.subtotalanalisis = subtotalanalisis;
/*     */   }
/*     */   
/*     */   public BigDecimal getIvaanalisis() {
/* 186 */     return this.ivaanalisis;
/*     */   }
/*     */   
/*     */   public void setIvaanalisis(BigDecimal ivaanalisis) {
/* 190 */     this.ivaanalisis = ivaanalisis;
/*     */   }
/*     */   
/*     */   public BigDecimal getTotalanalisis() {
/* 194 */     return this.totalanalisis;
/*     */   }
/*     */   
/*     */   public void setTotalanalisis(BigDecimal totalanalisis) {
/* 198 */     this.totalanalisis = totalanalisis;
/*     */   }
/*     */   
/*     */   public Especie getIdespecie() {
/* 202 */     return this.idespecie;
/*     */   }
/*     */   
/*     */   public void setIdespecie(Especie idespecie) {
/* 206 */     this.idespecie = idespecie;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 211 */     int hash = 0;
/* 212 */     hash += (this.idvariedad != null) ? this.idvariedad.hashCode() : 0;
/* 213 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 219 */     if (!(object instanceof Variedad)) {
/* 220 */       return false;
/*     */     }
/* 222 */     Variedad other = (Variedad)object;
/* 223 */     if ((this.idvariedad == null && other.idvariedad != null) || (this.idvariedad != null && !this.idvariedad.equals(other.idvariedad))) {
/* 224 */       return false;
/*     */     }
/* 226 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 231 */     return "BS.Produccion.Entidades.Variedad[ idvariedad=" + this.idvariedad + " ]";
/*     */   }
/*     */ 
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Kardex> getKardexCollection() {
/* 237 */     return this.kardexCollection;
/*     */   }
/*     */   
/*     */   public void setKardexCollection(Collection<Kardex> kardexCollection) {
/* 241 */     this.kardexCollection = kardexCollection;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Librodecampo> getLibrodecampoCollection() {
/* 246 */     return this.librodecampoCollection;
/*     */   }
/*     */   
/*     */   public void setLibrodecampoCollection(Collection<Librodecampo> librodecampoCollection) {
/* 250 */     this.librodecampoCollection = librodecampoCollection;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Poa> getPoaCollection() {
/* 255 */     return this.poaCollection;
/*     */   }
/*     */   
/*     */   public void setPoaCollection(Collection<Poa> poaCollection) {
/* 259 */     this.poaCollection = poaCollection;
/*     */   }
/*     */   
/*     */   public Boolean getHidridosn() {
/* 263 */     return this.hidridosn;
/*     */   }
/*     */   
/*     */   public void setHidridosn(Boolean hidridosn) {
/* 267 */     this.hidridosn = hidridosn;
/*     */   }
/*     */   
/*     */   public Tipocosecha getTipocosecha() {
/* 271 */     return this.tipocosecha;
/*     */   }
/*     */   
/*     */   public void setTipocosecha(Tipocosecha tipocosecha) {
/* 275 */     this.tipocosecha = tipocosecha;
/*     */   }
/*     */ 
/*     */   
/*     */   public BigDecimal getRendimientoestimado() {
/* 280 */     return this.rendimientoestimado.setScale(0, RoundingMode.HALF_UP);
/*     */   }
/*     */   
/*     */   public void setRendimientoestimado(BigDecimal rendimientoestimado) {
/* 284 */     this.rendimientoestimado = rendimientoestimado;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getPrimertrimestre() {
/* 296 */     return this.primertrimestre;
/*     */   }
/*     */   
/*     */   public void setPrimertrimestre(Integer primertrimestre) {
/* 300 */     this.primertrimestre = primertrimestre;
/*     */   }
/*     */   
/*     */   public Integer getSegundotrimestre() {
/* 304 */     return this.segundotrimestre;
/*     */   }
/*     */   
/*     */   public void setSegundotrimestre(Integer segundotrimestre) {
/* 308 */     this.segundotrimestre = segundotrimestre;
/*     */   }
/*     */   
/*     */   public Integer getTercertrimestre() {
/* 312 */     return this.tercertrimestre;
/*     */   }
/*     */   
/*     */   public void setTercertrimestre(Integer tercertrimestre) {
/* 316 */     this.tercertrimestre = tercertrimestre;
/*     */   }
/*     */   
/*     */   public Integer getCuartotrimestre() {
/* 320 */     return this.cuartotrimestre;
/*     */   }
/*     */   
/*     */   public void setCuartotrimestre(Integer cuartotrimestre) {
/* 324 */     this.cuartotrimestre = cuartotrimestre;
/*     */   }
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
/*     */   public Integer getIdunidad() {
/* 337 */     return this.idunidad;
/*     */   }
/*     */   
/*     */   public void setIdunidad(Integer idunidad) {
/* 341 */     this.idunidad = idunidad;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Variedad.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */