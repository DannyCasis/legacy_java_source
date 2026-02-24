/*     */ package BS.Produccion.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import java.io.Serializable;
/*     */ import java.math.BigDecimal;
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
/*     */ @Table(name = "estacion", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Estacion.findAll", query = "SELECT e FROM Estacion e order by e.nombreestacion"), @NamedQuery(name = "Estacion.findByIdestacion", query = "SELECT e FROM Estacion e WHERE e.idestacion = :idestacion order by e.nombreestacion"), @NamedQuery(name = "Estacion.findByIdparroquia", query = "SELECT e FROM Estacion e WHERE e.idparroquia.idparroquia = :idparroquia and e.estadoestacion = 'AC' order by e.nombreestacion"), @NamedQuery(name = "Estacion.findByIdparroquiaCompleto", query = "SELECT e FROM Estacion e WHERE e.idparroquia.idparroquia = :idparroquia order by e.nombreestacion"), @NamedQuery(name = "Estacion.findByIdcantonCompleto", query = "SELECT e FROM Estacion e WHERE e.idparroquia.idcanton.idcanton = :idcanton order by e.nombreestacion"), @NamedQuery(name = "Estacion.findByIdprovinciaCompleto", query = "SELECT e FROM Estacion e WHERE e.idparroquia.idcanton.idprovincia.idprovincia = :idprovincia order by e.nombreestacion"), @NamedQuery(name = "Estacion.findByIdprovinciaActivos", query = "SELECT e FROM Estacion e WHERE e.idparroquia.idcanton.idprovincia.idprovincia = :idprovincia and e.estadoestacion = 'AC' order by e.nombreestacion"), @NamedQuery(name = "Estacion.findByIdzonaCompleto", query = "SELECT e FROM Estacion e WHERE e.idparroquia.idcanton.idprovincia.idzona.idzona = :idzona order by e.nombreestacion"), @NamedQuery(name = "Estacion.findByNombreestacion", query = "SELECT e FROM Estacion e WHERE e.nombreestacion = :nombreestacion order by e.nombreestacion"), @NamedQuery(name = "Estacion.findByAltitudestacion", query = "SELECT e FROM Estacion e WHERE e.altitudestacion = :altitudestacion order by e.nombreestacion"), @NamedQuery(name = "Estacion.findByTemperaturapromedioestacion", query = "SELECT e FROM Estacion e WHERE e.temperaturapromedioestacion = :temperaturapromedioestacion order by e.nombreestacion"), @NamedQuery(name = "Estacion.findByHumedadrelativapromedioestacion", query = "SELECT e FROM Estacion e WHERE e.humedadrelativapromedioestacion = :humedadrelativapromedioestacion order by e.nombreestacion"), @NamedQuery(name = "Estacion.findByDireccionestacion", query = "SELECT e FROM Estacion e WHERE e.direccionestacion = :direccionestacion order by e.nombreestacion"), @NamedQuery(name = "Estacion.findByEstadoestacion", query = "SELECT e FROM Estacion e WHERE e.estadoestacion = :estadoestacion order by e.nombreestacion")})
/*     */ public class Estacion
/*     */   implements Serializable
/*     */ {
/*     */   @OneToMany(mappedBy = "idestacion")
/*     */   private Collection<Parametros> parametrosCollection;
/*     */   @OneToMany(mappedBy = "idestacion")
/*     */   private Collection<Librodecampo> librodecampoCollection;
/*     */   @OneToMany(mappedBy = "idestacion")
/*     */   private Collection<Poa> poaCollection;
/*     */   @OneToMany(mappedBy = "idestacion")
/*     */   private Collection<Kardex> kardexCollection;
/*     */   @OneToMany(mappedBy = "idestacion")
/*     */   private Collection<Ciclosproduccion> ciclosproduccionCollection;
/*     */   @OneToMany(mappedBy = "hijaestacion")
/*     */   private Collection<Estacion> estacionCollection;
/*     */   @JoinColumn(name = "hijaestacion", referencedColumnName = "idestacion")
/*     */   @ManyToOne
/*     */   private Estacion hijaestacion;
/*     */   @OneToMany(mappedBy = "idestacion")
/*     */   private Collection<Proyecto> proyectoCollection;
/*     */   @OneToMany(mappedBy = "idestacionDefecto")
/*     */   private Collection<Empleado> empleadoCollection;
/*     */   @OneToMany(mappedBy = "idestacion")
/*     */   private Collection<Especie> especieCollection;
/*     */   @OneToMany(mappedBy = "idestacion")
/*     */   private Collection<Insumo> insumoCollection;
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idestacion")
/*     */   private Integer idestacion;
/*     */   @Size(max = 100)
/*     */   @Column(name = "nombreestacion")
/*     */   private String nombreestacion;
/*     */   @Column(name = "altitudestacion")
/*     */   private BigDecimal altitudestacion;
/*     */   @Column(name = "temperaturapromedioestacion")
/*     */   private BigDecimal temperaturapromedioestacion;
/*     */   @Column(name = "humedadrelativapromedioestacion")
/*     */   private BigDecimal humedadrelativapromedioestacion;
/*     */   @Size(max = 100)
/*     */   @Column(name = "direccionestacion")
/*     */   private String direccionestacion;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadoestacion")
/*     */   private String estadoestacion;
/*     */   @OneToMany(mappedBy = "idestacion")
/*     */   private Collection<Bodega> bodegaCollection;
/*     */   @JoinColumn(name = "idparroquia", referencedColumnName = "idparroquia")
/*     */   @ManyToOne
/*     */   private Parroquia idparroquia;
/*     */   @OneToMany(mappedBy = "idestacion")
/*     */   private Collection<Lote> loteCollection;
/*     */   
/*     */   public Estacion() {}
/*     */   
/*     */   public Estacion(Integer idestacion) {
/* 115 */     this.idestacion = idestacion;
/*     */   }
/*     */   
/*     */   public Integer getIdestacion() {
/* 119 */     return this.idestacion;
/*     */   }
/*     */   
/*     */   public void setIdestacion(Integer idestacion) {
/* 123 */     this.idestacion = idestacion;
/*     */   }
/*     */   
/*     */   public String getNombreestacion() {
/* 127 */     return this.nombreestacion;
/*     */   }
/*     */   
/*     */   public void setNombreestacion(String nombreestacion) {
/* 131 */     this.nombreestacion = Utilidades.quitaCaracteresEspeciales(nombreestacion);
/*     */   }
/*     */   
/*     */   public BigDecimal getAltitudestacion() {
/* 135 */     return this.altitudestacion;
/*     */   }
/*     */   
/*     */   public void setAltitudestacion(BigDecimal altitudestacion) {
/* 139 */     this.altitudestacion = altitudestacion;
/*     */   }
/*     */   
/*     */   public BigDecimal getTemperaturapromedioestacion() {
/* 143 */     return this.temperaturapromedioestacion;
/*     */   }
/*     */   
/*     */   public void setTemperaturapromedioestacion(BigDecimal temperaturapromedioestacion) {
/* 147 */     this.temperaturapromedioestacion = temperaturapromedioestacion;
/*     */   }
/*     */   
/*     */   public BigDecimal getHumedadrelativapromedioestacion() {
/* 151 */     return this.humedadrelativapromedioestacion;
/*     */   }
/*     */   
/*     */   public void setHumedadrelativapromedioestacion(BigDecimal humedadrelativapromedioestacion) {
/* 155 */     this.humedadrelativapromedioestacion = humedadrelativapromedioestacion;
/*     */   }
/*     */   
/*     */   public String getDireccionestacion() {
/* 159 */     return this.direccionestacion;
/*     */   }
/*     */   
/*     */   public void setDireccionestacion(String direccionestacion) {
/* 163 */     this.direccionestacion = Utilidades.quitaCaracteresEspeciales(direccionestacion);
/*     */   }
/*     */   
/*     */   public String getEstadoestacion() {
/* 167 */     return this.estadoestacion;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/* 171 */     String estado = "ACTIVO";
/* 172 */     if (this.estadoestacion.equals("IN")) {
/* 173 */       estado = "INACTIVO";
/*     */     }
/* 175 */     return estado;
/*     */   }
/*     */   
/*     */   public void setEstadoestacion(String estadoestacion) {
/* 179 */     this.estadoestacion = estadoestacion;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Bodega> getBodegaCollection() {
/* 184 */     return this.bodegaCollection;
/*     */   }
/*     */   
/*     */   public void setBodegaCollection(Collection<Bodega> bodegaCollection) {
/* 188 */     this.bodegaCollection = bodegaCollection;
/*     */   }
/*     */   
/*     */   public Parroquia getIdparroquia() {
/* 192 */     return this.idparroquia;
/*     */   }
/*     */   
/*     */   public void setIdparroquia(Parroquia idparroquia) {
/* 196 */     this.idparroquia = idparroquia;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Lote> getLoteCollection() {
/* 201 */     return this.loteCollection;
/*     */   }
/*     */   
/*     */   public void setLoteCollection(Collection<Lote> loteCollection) {
/* 205 */     this.loteCollection = loteCollection;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 210 */     int hash = 0;
/* 211 */     hash += (this.idestacion != null) ? this.idestacion.hashCode() : 0;
/* 212 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 218 */     if (!(object instanceof Estacion)) {
/* 219 */       return false;
/*     */     }
/* 221 */     Estacion other = (Estacion)object;
/* 222 */     if ((this.idestacion == null && other.idestacion != null) || (this.idestacion != null && !this.idestacion.equals(other.idestacion))) {
/* 223 */       return false;
/*     */     }
/* 225 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 230 */     return "BS.Produccion.Entidades.Estacion[ idestacion=" + this.idestacion + " ]";
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Insumo> getInsumoCollection() {
/* 235 */     return this.insumoCollection;
/*     */   }
/*     */   
/*     */   public void setInsumoCollection(Collection<Insumo> insumoCollection) {
/* 239 */     this.insumoCollection = insumoCollection;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Empleado> getEmpleadoCollection() {
/* 244 */     return this.empleadoCollection;
/*     */   }
/*     */   
/*     */   public void setEmpleadoCollection(Collection<Empleado> empleadoCollection) {
/* 248 */     this.empleadoCollection = empleadoCollection;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Especie> getEspecieCollection() {
/* 253 */     return this.especieCollection;
/*     */   }
/*     */   
/*     */   public void setEspecieCollection(Collection<Especie> especieCollection) {
/* 257 */     this.especieCollection = especieCollection;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Proyecto> getProyectoCollection() {
/* 262 */     return this.proyectoCollection;
/*     */   }
/*     */   
/*     */   public void setProyectoCollection(Collection<Proyecto> proyectoCollection) {
/* 266 */     this.proyectoCollection = proyectoCollection;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Ciclosproduccion> getCiclosproduccionCollection() {
/* 271 */     return this.ciclosproduccionCollection;
/*     */   }
/*     */   
/*     */   public void setCiclosproduccionCollection(Collection<Ciclosproduccion> ciclosproduccionCollection) {
/* 275 */     this.ciclosproduccionCollection = ciclosproduccionCollection;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Estacion> getEstacionCollection() {
/* 280 */     return this.estacionCollection;
/*     */   }
/*     */   
/*     */   public void setEstacionCollection(Collection<Estacion> estacionCollection) {
/* 284 */     this.estacionCollection = estacionCollection;
/*     */   }
/*     */   
/*     */   public Estacion getHijaestacion() {
/* 288 */     return this.hijaestacion;
/*     */   }
/*     */   
/*     */   public void setHijaestacion(Estacion hijaestacion) {
/* 292 */     this.hijaestacion = hijaestacion;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Kardex> getKardexCollection() {
/* 297 */     return this.kardexCollection;
/*     */   }
/*     */   
/*     */   public void setKardexCollection(Collection<Kardex> kardexCollection) {
/* 301 */     this.kardexCollection = kardexCollection;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Librodecampo> getLibrodecampoCollection() {
/* 306 */     return this.librodecampoCollection;
/*     */   }
/*     */   
/*     */   public void setLibrodecampoCollection(Collection<Librodecampo> librodecampoCollection) {
/* 310 */     this.librodecampoCollection = librodecampoCollection;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Poa> getPoaCollection() {
/* 315 */     return this.poaCollection;
/*     */   }
/*     */   
/*     */   public void setPoaCollection(Collection<Poa> poaCollection) {
/* 319 */     this.poaCollection = poaCollection;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Parametros> getParametrosCollection() {
/* 324 */     return this.parametrosCollection;
/*     */   }
/*     */   
/*     */   public void setParametrosCollection(Collection<Parametros> parametrosCollection) {
/* 328 */     this.parametrosCollection = parametrosCollection;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Estacion.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */