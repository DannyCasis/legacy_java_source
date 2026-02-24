/*     */ package BS.Produccion.Entidades;
/*     */ 
/*     */ import BS.Bpmn.Entidades.Subproceso;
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
/*     */ @Table(name = "librodecampo", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Librodecampo.findAll", query = "SELECT l FROM Librodecampo l"), @NamedQuery(name = "Librodecampo.findByIdlibrocampo", query = "SELECT l FROM Librodecampo l WHERE l.idlibrocampo = :idlibrocampo"), @NamedQuery(name = "Librodecampo.obtenerAnioMenor", query = "SELECT min(l.fechainiciclo) FROM Librodecampo l"), @NamedQuery(name = "Librodecampo.findByProcesoAbiertos", query = "SELECT l FROM Librodecampo l WHERE l.estadolibrocampo='PE' and l.idpoa.idproyecto.idsubproceso = :idsubproceso order by l.idestacion.nombreestacion, l.codigolibrocampo"), @NamedQuery(name = "Librodecampo.findByXCerrar", query = "SELECT l FROM Librodecampo l WHERE l.estadolibrocampo='PE' and l.idanalisis IS NULL order by l.idestacion.nombreestacion, l.codigolibrocampo"), @NamedQuery(name = "Librodecampo.findByXCerrarEstacion", query = "SELECT l FROM Librodecampo l WHERE l.estadolibrocampo='PE' and l.idestacion.idestacion = :idestacion and l.idanalisis IS NULL order by l.codigolibrocampo"), @NamedQuery(name = "Librodecampo.findByXCerrarEstacionCodigo", query = "SELECT l FROM Librodecampo l WHERE l.estadolibrocampo='PE' and l.idestacion.idestacion = :idestacion and l.idanalisis IS NULL and l.codigolibrocampo like :codigolibrocampo order by l.codigolibrocampo"), @NamedQuery(name = "Librodecampo.findByDirector", query = "SELECT l FROM Librodecampo l WHERE l.estadolibrocampo='PE' and l.idempleado.idempleado = :idempleado and l.idanalisis IS NULL "), @NamedQuery(name = "Librodecampo.findByDirectorEstacionAll", query = "SELECT l FROM Librodecampo l WHERE l.idempleado.idempleado = :idempleado and l.idestacion.idestacion = :idestacion and l.idanalisis IS NULL  order by l.codigolibrocampo"), @NamedQuery(name = "Librodecampo.findByDirectorEstacionCodigo", query = "SELECT l FROM Librodecampo l WHERE l.idempleado.idempleado = :idempleado and l.idestacion.idestacion = :idestacion and l.idanalisis IS NULL and l.codigolibrocampo like :codigolibrocampo order by l.codigolibrocampo"), @NamedQuery(name = "Librodecampo.findByEstacionAll", query = "SELECT l FROM Librodecampo l WHERE l.idestacion.idestacion = :idestacion and l.idanalisis IS NULL  order by l.codigolibrocampo"), @NamedQuery(name = "Librodecampo.findByEstacionCodigo", query = "SELECT l FROM Librodecampo l WHERE l.idestacion.idestacion = :idestacion and l.idanalisis IS NULL  and l.codigolibrocampo like :codigolibrocampo order by l.codigolibrocampo"), @NamedQuery(name = "Librodecampo.findByEstacionAbiertos", query = "SELECT l FROM Librodecampo l WHERE l.idestacion.idestacion = :idestacion and l.idanalisis IS NULL and l.estadolibrocampo='PE'  order by l.codigolibrocampo"), @NamedQuery(name = "Librodecampo.findAllLib", query = "SELECT l FROM Librodecampo l WHERE l.idanalisis IS NULL order by l.idestacion.nombreestacion, l.codigolibrocampo"), @NamedQuery(name = "Librodecampo.findByDirectorEstacion", query = "SELECT l FROM Librodecampo l WHERE l.estadolibrocampo='PE' and l.idempleado.idempleado = :idempleado and l.idestacion.idestacion = :idestacion and l.idanalisis IS NULL "), @NamedQuery(name = "Librodecampo.findByCerrarServicio", query = "SELECT l FROM Librodecampo l WHERE l.estadolibrocampo='PE' and l.idanalisis IS NOT NULL "), @NamedQuery(name = "Librodecampo.findByCerrarServicioEstacion", query = "SELECT l FROM Librodecampo l WHERE l.estadolibrocampo='PE' and l.idestacion.idestacion = :idestacion and l.idanalisis IS NOT NULL "), @NamedQuery(name = "Librodecampo.findByDirectorServicio", query = "SELECT l FROM Librodecampo l WHERE l.estadolibrocampo='PE' and l.idempleado.idempleado = :idempleado and l.idanalisis IS NOT NULL "), @NamedQuery(name = "Librodecampo.findByDirectorServicioEstacion", query = "SELECT l FROM Librodecampo l WHERE l.estadolibrocampo='PE' and l.idempleado.idempleado = :idempleado and l.idestacion.idestacion = :idestacion and l.idanalisis IS NOT NULL  order by l.idestacion.nombreestacion, l.codigolibrocampo"), @NamedQuery(name = "Librodecampo.findByCodigolibrocampo", query = "SELECT l FROM Librodecampo l WHERE l.codigolibrocampo = :codigolibrocampo"), @NamedQuery(name = "Librodecampo.findByLote", query = "SELECT l FROM Librodecampo l WHERE l.idlote.idlote = :idlote ORDER BY l.fechasiembralote DESC"), @NamedQuery(name = "Librodecampo.findByFechalibrocampo", query = "SELECT l FROM Librodecampo l WHERE l.fechalibrocampo = :fechalibrocampo"), @NamedQuery(name = "Librodecampo.findByFechasiembralote", query = "SELECT l FROM Librodecampo l WHERE l.fechasiembralote = :fechasiembralote"), @NamedQuery(name = "Librodecampo.findByCantidadsiembralote", query = "SELECT l FROM Librodecampo l WHERE l.cantidadsiembralote = :cantidadsiembralote"), @NamedQuery(name = "Librodecampo.findByFechaemergencialote", query = "SELECT l FROM Librodecampo l WHERE l.fechaemergencialote = :fechaemergencialote"), @NamedQuery(name = "Librodecampo.findByPlantasporhalote", query = "SELECT l FROM Librodecampo l WHERE l.plantasporhalote = :plantasporhalote"), @NamedQuery(name = "Librodecampo.findByOrigensemillalibrocampo", query = "SELECT l FROM Librodecampo l WHERE l.origensemillalibrocampo = :origensemillalibrocampo"), @NamedQuery(name = "Librodecampo.findByPoa", query = "SELECT l FROM Librodecampo l WHERE l.idpoa.idpoa = :idPoa"), @NamedQuery(name = "Librodecampo.obtenerMaxFecha", query = "SELECT max(l.fechafinciclo) FROM Librodecampo l"), @NamedQuery(name = "Librodecampo.obtenerMinFecha", query = "SELECT min(l.fechainiciclo) FROM Librodecampo l"), @NamedQuery(name = "Librodecampo.obtenerMaxFechaEstacion", query = "SELECT max(l.fechafinciclo) FROM Librodecampo l where l.idestacion.idestacion = :idestacion"), @NamedQuery(name = "Librodecampo.obtenerMinFechaEstacion", query = "SELECT min(l.fechainiciclo) FROM Librodecampo l where l.idestacion.idestacion = :idestacion"), @NamedQuery(name = "Librodecampo.obtenerPorFechas", query = "SELECT l FROM Librodecampo l where l.fechainiciclo between :fechaini and :fechafin or l.fechafinciclo between :fechaini and :fechafin order by l.codigolibrocampo "), @NamedQuery(name = "Librodecampo.obtenerPorFechaIniCiclo", query = "SELECT l FROM Librodecampo l where l.fechainiciclo between :fechaini and :fechafin order by l.codigolibrocampo "), @NamedQuery(name = "Librodecampo.obtenerPorFechaIniCicloEstacion", query = "SELECT l FROM Librodecampo l where l.fechainiciclo between :fechaini and :fechafin and l.idestacion.idestacion = :idestacion order by l.codigolibrocampo "), @NamedQuery(name = "Librodecampo.countLibros", query = "SELECT count(l.idlibrocampo) FROM Librodecampo l group by l.codigolibrocampo"), @NamedQuery(name = "Librodecampo.countLibrosEstacion", query = "SELECT count(l.idlibrocampo) FROM Librodecampo l where l.idestacion.idestacion = :idestacion"), @NamedQuery(name = "Librodecampo.findByEstacionActivos", query = "SELECT l FROM Librodecampo l WHERE l.idestacion.idestacion = :idestacion and l.estadolibrocampo = 'PE' order by l.codigolibrocampo"), @NamedQuery(name = "Librodecampo.findByEstacionProyectoActivos", query = "SELECT l FROM Librodecampo l WHERE l.idestacion.idestacion = :idestacion and l.idpoa.idproyecto.idproyecto = :idproyecto and l.estadolibrocampo = 'PE' order by l.codigolibrocampo"), @NamedQuery(name = "Librodecampo.findByProyectoActivos", query = "SELECT l FROM Librodecampo l WHERE l.idpoa.idproyecto.idproyecto = :idproyecto and l.estadolibrocampo = 'PE' order by l.codigolibrocampo"), @NamedQuery(name = "Librodecampo.findAllActivos", query = "SELECT l FROM Librodecampo l WHERE l.estadolibrocampo = 'PE' order by l.codigolibrocampo"), @NamedQuery(name = "Librodecampo.findByEstadolibrocampo", query = "SELECT l FROM Librodecampo l WHERE l.estadolibrocampo = :estadolibrocampo")})
/*     */ public class Librodecampo
/*     */   implements Serializable
/*     */ {
/*     */   @Column(name = "plantasporhalotehibrido")
/*     */   private Integer plantasporhalotehibrido;
/*     */   @Column(name = "cantidadsiembralotehibrido")
/*     */   private BigDecimal cantidadsiembralotehibrido;
/*     */   @Column(name = "rendimientoporha")
/*     */   private BigDecimal rendimientoporha;
/*     */   @JoinColumn(name = "idestacion", referencedColumnName = "idestacion")
/*     */   @ManyToOne
/*     */   private Estacion idestacion;
/*     */   @Column(name = "idanalisis")
/*     */   private Integer idanalisis;
/*     */   @Column(name = "idlaboratorio")
/*     */   private Integer idlaboratorio;
/*     */   @JoinColumn(name = "idbodega", referencedColumnName = "idbodega")
/*     */   @ManyToOne
/*     */   private Bodega idbodega;
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idlibrocampo")
/*     */   private Integer idlibrocampo;
/*     */   @Size(max = 200)
/*     */   @Column(name = "codigolibrocampo")
/*     */   private String codigolibrocampo;
/*     */   @Column(name = "fechalibrocampo")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechalibrocampo;
/*     */   @Column(name = "fechainiciclo")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechainiciclo;
/*     */   @Column(name = "fechafinciclo")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechafinciclo;
/*     */   @Column(name = "fechasiembralote")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechasiembralote;
/*     */   @Column(name = "cantidadsiembralote")
/*     */   private BigDecimal cantidadsiembralote;
/*     */   @Column(name = "fechaemergencialote")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechaemergencialote;
/*     */   @Column(name = "plantasporhalote")
/*     */   private Integer plantasporhalote;
/*     */   @Size(max = 2)
/*     */   @Column(name = "origensemillalibrocampo")
/*     */   private String origensemillalibrocampo;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadolibrocampo")
/*     */   private String estadolibrocampo;
/*     */   @Column(name = "cantidadsemillahembra")
/*     */   private BigDecimal cantidadsemillahembra;
/*     */   @Column(name = "cantidadsemillamacho")
/*     */   private BigDecimal cantidadsemillamacho;
/*     */   @Column(name = "areautilvivero")
/*     */   private BigDecimal areautilvivero;
/*     */   @Column(name = "produccionanual")
/*     */   private BigDecimal produccionanual;
/*     */   @Column(name = "primertrimestre")
/*     */   private Integer primertrimestre;
/*     */   @Column(name = "segundotrimestre")
/*     */   private Integer segundotrimestre;
/*     */   @Column(name = "tercertrimestre")
/*     */   private Integer tercertrimestre;
/*     */   @Column(name = "cuartotrimestre")
/*     */   private Integer cuartotrimestre;
/*     */   @Column(name = "fechasiembra")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechasiembra;
/*     */   @Column(name = "fechacosecha")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechacosecha;
/*     */   @Column(name = "cantProd")
/*     */   private BigDecimal cantProd;
/*     */   @Column(name = "cantInsumoProd")
/*     */   private BigDecimal cantInsumoProd;
/*     */   @Column(name = "cantSemGerm")
/*     */   private Integer cantSemGerm;
/*     */   @Column(name = "cantSemNoGerm")
/*     */   private Integer cantSemNoGerm;
/*     */   @OneToMany(mappedBy = "idlibrocampo")
/*     */   private Collection<Detallelibro> detallelibroCollection;
/*     */   @JoinColumn(name = "idvariedad", referencedColumnName = "idvariedad")
/*     */   @ManyToOne
/*     */   private Variedad idvariedad;
/*     */   @JoinColumn(name = "idpoa", referencedColumnName = "idpoa")
/*     */   @ManyToOne
/*     */   private Poa idpoa;
/*     */   @JoinColumn(name = "idlote", referencedColumnName = "idlote")
/*     */   @ManyToOne
/*     */   private Lote idlote;
/*     */   @JoinColumn(name = "idempleado", referencedColumnName = "idempleado")
/*     */   @ManyToOne
/*     */   private Empleado idempleado;
/*     */   @JoinColumn(name = "idcategoria", referencedColumnName = "idcategoria")
/*     */   @ManyToOne
/*     */   private Categoria idcategoria;
/*     */   @Transient
/*     */   private Boolean asignado;
/*     */   @Transient
/*     */   private Boolean dadoDeBaja;
/*     */   @Transient
/*     */   private Subproceso subProceso;
/*     */   @Transient
/*     */   private String loteS;
/*     */   @Transient
/*     */   private String proceso;
/*     */   @Transient
/*     */   private Long idcontrolvariableUltAct;
/*     */   @Transient
/*     */   private Boolean conlote;
/*     */   
/*     */   public Boolean getAsignado() {
/* 226 */     return this.asignado;
/*     */   }
/*     */   
/*     */   public void setAsignado(Boolean asignado) {
/* 230 */     this.asignado = asignado;
/*     */   }
/*     */   
/*     */   public Subproceso getSubProceso() {
/* 234 */     return this.subProceso;
/*     */   }
/*     */   
/*     */   public void setSubProceso(Subproceso subProceso) {
/* 238 */     this.subProceso = subProceso;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getIdlibrocampo() {
/* 244 */     return this.idlibrocampo;
/*     */   }
/*     */   
/*     */   public void setIdlibrocampo(Integer idlibrocampo) {
/* 248 */     this.idlibrocampo = idlibrocampo;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getCodigolibrocampo() {
/* 255 */     return this.codigolibrocampo;
/*     */   }
/*     */   
/*     */   public void setCodigolibrocampo(String codigolibrocampo) {
/* 259 */     this.codigolibrocampo = Utilidades.quitaCaracteresEspeciales(codigolibrocampo);
/*     */   }
/*     */   
/*     */   public Date getFechalibrocampo() {
/* 263 */     return this.fechalibrocampo;
/*     */   }
/*     */   
/*     */   public void setFechalibrocampo(Date fechalibrocampo) {
/* 267 */     this.fechalibrocampo = fechalibrocampo;
/*     */   }
/*     */   
/*     */   public Date getFechasiembralote() {
/* 271 */     return this.fechasiembralote;
/*     */   }
/*     */   
/*     */   public void setFechasiembralote(Date fechasiembralote) {
/* 275 */     this.fechasiembralote = fechasiembralote;
/*     */   }
/*     */   
/*     */   public BigDecimal getCantidadsiembralote() {
/* 279 */     return this.cantidadsiembralote;
/*     */   }
/*     */   
/*     */   public void setCantidadsiembralote(BigDecimal cantidadsiembralote) {
/* 283 */     this.cantidadsiembralote = cantidadsiembralote;
/*     */   }
/*     */   
/*     */   public Date getFechaemergencialote() {
/* 287 */     return this.fechaemergencialote;
/*     */   }
/*     */   
/*     */   public void setFechaemergencialote(Date fechaemergencialote) {
/* 291 */     this.fechaemergencialote = fechaemergencialote;
/*     */   }
/*     */   
/*     */   public Integer getPlantasporhalote() {
/* 295 */     return this.plantasporhalote;
/*     */   }
/*     */   
/*     */   public void setPlantasporhalote(Integer plantasporhalote) {
/* 299 */     this.plantasporhalote = plantasporhalote;
/*     */   }
/*     */   
/*     */   public String getOrigensemillalibrocampo() {
/* 303 */     return this.origensemillalibrocampo;
/*     */   }
/*     */   
/*     */   public void setOrigensemillalibrocampo(String origensemillalibrocampo) {
/* 307 */     this.origensemillalibrocampo = origensemillalibrocampo;
/*     */   }
/*     */   
/*     */   public String getEstadolibrocampo() {
/* 311 */     return this.estadolibrocampo;
/*     */   }
/*     */   
/*     */   public void setEstadolibrocampo(String estadolibrocampo) {
/* 315 */     this.estadolibrocampo = estadolibrocampo;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Detallelibro> getDetallelibroCollection() {
/* 320 */     return this.detallelibroCollection;
/*     */   }
/*     */   
/*     */   public void setDetallelibroCollection(Collection<Detallelibro> detallelibroCollection) {
/* 324 */     this.detallelibroCollection = detallelibroCollection;
/*     */   }
/*     */   
/*     */   public Variedad getIdvariedad() {
/* 328 */     return this.idvariedad;
/*     */   }
/*     */   
/*     */   public void setIdvariedad(Variedad idvariedad) {
/* 332 */     this.idvariedad = idvariedad;
/*     */   }
/*     */   
/*     */   public Poa getIdpoa() {
/* 336 */     return this.idpoa;
/*     */   }
/*     */   
/*     */   public void setIdpoa(Poa idpoa) {
/* 340 */     this.idpoa = idpoa;
/*     */   }
/*     */   
/*     */   public Lote getIdlote() {
/* 344 */     return this.idlote;
/*     */   }
/*     */   
/*     */   public void setIdlote(Lote idlote) {
/* 348 */     this.idlote = idlote;
/*     */   }
/*     */   
/*     */   public Empleado getIdempleado() {
/* 352 */     return this.idempleado;
/*     */   }
/*     */   
/*     */   public void setIdempleado(Empleado idempleado) {
/* 356 */     this.idempleado = idempleado;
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
/*     */   public Categoria getIdcategoria() {
/* 368 */     return this.idcategoria;
/*     */   }
/*     */   
/*     */   public void setIdcategoria(Categoria idcategoria) {
/* 372 */     this.idcategoria = idcategoria;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 377 */     int hash = 0;
/* 378 */     hash += (this.idlibrocampo != null) ? this.idlibrocampo.hashCode() : 0;
/* 379 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 385 */     if (!(object instanceof Librodecampo)) {
/* 386 */       return false;
/*     */     }
/* 388 */     Librodecampo other = (Librodecampo)object;
/* 389 */     if ((this.idlibrocampo == null && other.idlibrocampo != null) || (this.idlibrocampo != null && !this.idlibrocampo.equals(other.idlibrocampo))) {
/* 390 */       return false;
/*     */     }
/* 392 */     return true;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String toString() {
/* 399 */     if (this.codigolibrocampo != null && this.idlibrocampo != null) {
/* 400 */       return getCodigolibrocampo() + " (ID: " + getIdlibrocampo() + ")";
/*     */     }
/* 402 */     return "";
/*     */   }
/*     */ 
/*     */   
/*     */   public Bodega getIdbodega() {
/* 407 */     return this.idbodega;
/*     */   }
/*     */   
/*     */   public void setIdbodega(Bodega idbodega) {
/* 411 */     this.idbodega = idbodega;
/*     */   }
/*     */   
/*     */   public Integer getIdanalisis() {
/* 415 */     return this.idanalisis;
/*     */   }
/*     */   
/*     */   public void setIdanalisis(Integer idanalisis) {
/* 419 */     this.idanalisis = idanalisis;
/*     */   }
/*     */   
/*     */   public Integer getIdlaboratorio() {
/* 423 */     return this.idlaboratorio;
/*     */   }
/*     */   
/*     */   public void setIdlaboratorio(Integer idlaboratorio) {
/* 427 */     this.idlaboratorio = idlaboratorio;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Integer getPlantasporhalotehibrido() {
/* 434 */     return this.plantasporhalotehibrido;
/*     */   }
/*     */   
/*     */   public void setPlantasporhalotehibrido(Integer plantasporhalotehibrido) {
/* 438 */     this.plantasporhalotehibrido = plantasporhalotehibrido;
/*     */   }
/*     */   
/*     */   public BigDecimal getCantidadsiembralotehibrido() {
/* 442 */     return this.cantidadsiembralotehibrido;
/*     */   }
/*     */   
/*     */   public void setCantidadsiembralotehibrido(BigDecimal cantidadsiembralotehibrido) {
/* 446 */     this.cantidadsiembralotehibrido = cantidadsiembralotehibrido;
/*     */   }
/*     */   
/*     */   public BigDecimal getRendimientoporha() {
/* 450 */     return this.rendimientoporha;
/*     */   }
/*     */   
/*     */   public void setRendimientoporha(BigDecimal rendimientoporha) {
/* 454 */     this.rendimientoporha = rendimientoporha;
/*     */   }
/*     */   
/*     */   public Estacion getIdestacion() {
/* 458 */     return this.idestacion;
/*     */   }
/*     */   
/*     */   public void setIdestacion(Estacion idestacion) {
/* 462 */     this.idestacion = idestacion;
/*     */   }
/*     */   
/*     */   public Boolean getDadoDeBaja() {
/* 466 */     return this.dadoDeBaja;
/*     */   }
/*     */   
/*     */   public void setDadoDeBaja(Boolean dadoDeBaja) {
/* 470 */     this.dadoDeBaja = dadoDeBaja;
/*     */   }
/*     */   
/*     */   public Date getFechainiciclo() {
/* 474 */     return this.fechainiciclo;
/*     */   }
/*     */   
/*     */   public void setFechainiciclo(Date fechainiciclo) {
/* 478 */     this.fechainiciclo = fechainiciclo;
/*     */   }
/*     */   
/*     */   public Date getFechafinciclo() {
/* 482 */     return this.fechafinciclo;
/*     */   }
/*     */   
/*     */   public void setFechafinciclo(Date fechafinciclo) {
/* 486 */     this.fechafinciclo = fechafinciclo;
/*     */   }
/*     */   
/*     */   public BigDecimal getCantidadsemillahembra() {
/* 490 */     return this.cantidadsemillahembra;
/*     */   }
/*     */   
/*     */   public void setCantidadsemillahembra(BigDecimal cantidadsemillahembra) {
/* 494 */     this.cantidadsemillahembra = cantidadsemillahembra;
/*     */   }
/*     */   
/*     */   public BigDecimal getCantidadsemillamacho() {
/* 498 */     return this.cantidadsemillamacho;
/*     */   }
/*     */   
/*     */   public void setCantidadsemillamacho(BigDecimal cantidadsemillamacho) {
/* 502 */     this.cantidadsemillamacho = cantidadsemillamacho;
/*     */   }
/*     */   
/*     */   public BigDecimal getAreautilvivero() {
/* 506 */     return this.areautilvivero;
/*     */   }
/*     */   
/*     */   public void setAreautilvivero(BigDecimal areautilvivero) {
/* 510 */     this.areautilvivero = areautilvivero;
/*     */   }
/*     */   
/*     */   public BigDecimal getProduccionanual() {
/* 514 */     return this.produccionanual;
/*     */   }
/*     */   
/*     */   public void setProduccionanual(BigDecimal produccionanual) {
/* 518 */     this.produccionanual = produccionanual;
/*     */   }
/*     */   
/*     */   public Integer getPrimertrimestre() {
/* 522 */     return this.primertrimestre;
/*     */   }
/*     */   
/*     */   public void setPrimertrimestre(Integer primertrimestre) {
/* 526 */     this.primertrimestre = primertrimestre;
/*     */   }
/*     */   
/*     */   public Integer getSegundotrimestre() {
/* 530 */     return this.segundotrimestre;
/*     */   }
/*     */   
/*     */   public void setSegundotrimestre(Integer segundotrimestre) {
/* 534 */     this.segundotrimestre = segundotrimestre;
/*     */   }
/*     */   
/*     */   public Integer getTercertrimestre() {
/* 538 */     return this.tercertrimestre;
/*     */   }
/*     */   
/*     */   public void setTercertrimestre(Integer tercertrimestre) {
/* 542 */     this.tercertrimestre = tercertrimestre;
/*     */   }
/*     */   
/*     */   public Integer getCuartotrimestre() {
/* 546 */     return this.cuartotrimestre;
/*     */   }
/*     */   
/*     */   public void setCuartotrimestre(Integer cuartotrimestre) {
/* 550 */     this.cuartotrimestre = cuartotrimestre;
/*     */   }
/*     */   
/*     */   public String getFechainicicloS() {
/* 554 */     String fechainiS = "";
/* 555 */     if (this.fechainiciclo != null) {
/* 556 */       fechainiS = Utilidades.getFormattedDate(this.fechainiciclo, "yyyy-MM-dd");
/*     */     }
/*     */     
/* 559 */     return fechainiS;
/*     */   }
/*     */   
/*     */   public String getFechafincicloS() {
/* 563 */     String fechafinS = "Indefinido";
/* 564 */     if (this.fechafinciclo != null) {
/* 565 */       fechafinS = Utilidades.getFormattedDate(this.fechafinciclo, "yyyy-MM-dd");
/*     */     }
/*     */     
/* 568 */     return fechafinS;
/*     */   }
/*     */   
/*     */   public String getLoteS() {
/* 572 */     return this.loteS;
/*     */   }
/*     */   
/*     */   public void setLoteS(String loteS) {
/* 576 */     this.loteS = loteS;
/*     */   }
/*     */   
/*     */   public Date getFechasiembra() {
/* 580 */     return this.fechasiembra;
/*     */   }
/*     */   
/*     */   public void setFechasiembra(Date fechasiembra) {
/* 584 */     this.fechasiembra = fechasiembra;
/*     */   }
/*     */   
/*     */   public Date getFechacosecha() {
/* 588 */     return this.fechacosecha;
/*     */   }
/*     */   
/*     */   public void setFechacosecha(Date fechacosecha) {
/* 592 */     this.fechacosecha = fechacosecha;
/*     */   }
/*     */   
/*     */   public String getProceso() {
/* 596 */     return this.proceso;
/*     */   }
/*     */   
/*     */   public void setProceso(String proceso) {
/* 600 */     this.proceso = proceso;
/*     */   }
/*     */   
/*     */   public BigDecimal getCantProd() {
/* 604 */     return this.cantProd;
/*     */   }
/*     */   
/*     */   public void setCantProd(BigDecimal cantProd) {
/* 608 */     this.cantProd = cantProd;
/*     */   }
/*     */   
/*     */   public BigDecimal getCantInsumoProd() {
/* 612 */     return this.cantInsumoProd;
/*     */   }
/*     */   
/*     */   public void setCantInsumoProd(BigDecimal cantInsumoProd) {
/* 616 */     this.cantInsumoProd = cantInsumoProd;
/*     */   }
/*     */   
/*     */   public Integer getCantSemGerm() {
/* 620 */     return this.cantSemGerm;
/*     */   }
/*     */   
/*     */   public void setCantSemGerm(Integer cantSemGerm) {
/* 624 */     this.cantSemGerm = cantSemGerm;
/*     */   }
/*     */   
/*     */   public Integer getCantSemNoGerm() {
/* 628 */     return this.cantSemNoGerm;
/*     */   }
/*     */   
/*     */   public void setCantSemNoGerm(Integer cantSemNoGerm) {
/* 632 */     this.cantSemNoGerm = cantSemNoGerm;
/*     */   }
/*     */   
/*     */   public String getCiclo() {
/* 636 */     String ciclo = "";
/* 637 */     if (this.fechainiciclo != null) {
/* 638 */       ciclo = Utilidades.getFormattedDate(this.fechainiciclo, "dd-MM-yyyy") + " / ";
/* 639 */       String fin = "Indefinido";
/* 640 */       if (this.fechafinciclo != null) {
/* 641 */         fin = Utilidades.getFormattedDate(this.fechafinciclo, "dd-MM-yyyy");
/*     */       }
/* 643 */       ciclo = ciclo + fin;
/*     */     } 
/* 645 */     return ciclo;
/*     */   }
/*     */   
/*     */   public Long getIdcontrolvariableUltAct() {
/* 649 */     return this.idcontrolvariableUltAct;
/*     */   }
/*     */   
/*     */   public void setIdcontrolvariableUltAct(Long idcontrolvariableUltAct) {
/* 653 */     this.idcontrolvariableUltAct = idcontrolvariableUltAct;
/*     */   }
/*     */   
/*     */   public Boolean getConlote() {
/* 657 */     return this.conlote;
/*     */   }
/*     */   
/*     */   public void setConlote(Boolean conlote) {
/* 661 */     this.conlote = conlote;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Librodecampo.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */