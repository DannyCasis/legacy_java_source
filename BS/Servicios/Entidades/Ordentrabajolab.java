/*     */ package BS.Servicios.Entidades;
/*     */ 
/*     */ import BS.Produccion.Entidades.Cliente;
/*     */ import java.io.Serializable;
/*     */ import java.math.BigDecimal;
/*     */ import java.math.BigInteger;
/*     */ import java.util.Date;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.Entity;
/*     */ import javax.persistence.GeneratedValue;
/*     */ import javax.persistence.GenerationType;
/*     */ import javax.persistence.Id;
/*     */ import javax.persistence.JoinColumn;
/*     */ import javax.persistence.ManyToOne;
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
/*     */ @Table(name = "ordentrabajolab", schema = "servicios")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Ordentrabajolab.findAll", query = "SELECT o FROM Ordentrabajolab o order by o.idlaboratorio.idestacion.nombreestacion,o.numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByIdordentrabajolab", query = "SELECT o FROM Ordentrabajolab o WHERE o.idordentrabajolab = :idordentrabajolab"), @NamedQuery(name = "Ordentrabajolab.findByIdlaboratorio", query = "SELECT o FROM Ordentrabajolab o WHERE o.idlaboratorio.idlaboratorio = :idlaboratorio order by o.idlaboratorio.idestacion.nombreestacion,o.numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByEstacion", query = "SELECT o FROM Ordentrabajolab o WHERE o.idlaboratorio.idestacion.idestacion = :idestacion"), @NamedQuery(name = "Ordentrabajolab.findByIdcliente", query = "SELECT o FROM Ordentrabajolab o WHERE o.idcliente.idcliente = :idcliente"), @NamedQuery(name = "Ordentrabajolab.findByNumeroorden", query = "SELECT o FROM Ordentrabajolab o WHERE o.numeroorden = :numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByEstadoorden", query = "SELECT o FROM Ordentrabajolab o WHERE (o.estadoorden = :estadoorden or o.estadoproforma = :estadoorden)"), @NamedQuery(name = "Ordentrabajolab.findByEstadoEstacion", query = "SELECT o FROM Ordentrabajolab o WHERE o.estadoorden = :estadoorden and o.idlaboratorio.idestacion.idestacion = :idestacion"), @NamedQuery(name = "Ordentrabajolab.findByEstadoLaboratorio", query = "SELECT o FROM Ordentrabajolab o WHERE (o.estadoorden = :estadoorden or o.estadoproforma = :estadoorden) and o.idlaboratorio.idlaboratorio = :idlaboratorio order by o.idlaboratorio.idestacion.nombreestacion,o.numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByEstadoLaboratorioNumero", query = "SELECT o FROM Ordentrabajolab o WHERE (o.estadoorden = :estadoorden or o.estadoproforma = :estadoorden) and o.idlaboratorio.idlaboratorio = :idlaboratorio and o.numeroorden = :numeroorden order by o.idlaboratorio.idestacion.nombreestacion,o.numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByEstadoLaboratorioNumeroFecha", query = "SELECT o FROM Ordentrabajolab o WHERE (o.estadoorden = :estadoorden or o.estadoproforma = :estadoorden) and o.idlaboratorio.idlaboratorio = :idlaboratorio and o.numeroorden = :numeroorden and o.fechacreacion between :fechaini and :fechafin order by o.idlaboratorio.idestacion.nombreestacion,o.numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByEstadoLaboratorioNumeroFechaCliente", query = "SELECT o FROM Ordentrabajolab o WHERE (o.estadoorden = :estadoorden or o.estadoproforma = :estadoorden) and o.idlaboratorio.idlaboratorio = :idlaboratorio and o.numeroorden = :numeroorden and o.fechacreacion between :fechaini and :fechafin and o.idcliente.idcliente = :idcliente order by o.idlaboratorio.idestacion.nombreestacion,o.numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByEstadoLaboratorioNumeroCliente", query = "SELECT o FROM Ordentrabajolab o WHERE (o.estadoorden = :estadoorden or o.estadoproforma = :estadoorden) and o.idlaboratorio.idlaboratorio = :idlaboratorio and o.numeroorden = :numeroorden and o.idcliente.idcliente = :idcliente order by o.idlaboratorio.idestacion.nombreestacion,o.numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByEstadoLaboratorioFecha", query = "SELECT o FROM Ordentrabajolab o WHERE (o.estadoorden = :estadoorden or o.estadoproforma = :estadoorden) and o.idlaboratorio.idlaboratorio = :idlaboratorio and o.fechacreacion between :fechaini and :fechafin order by o.idlaboratorio.idestacion.nombreestacion,o.numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByEstadoLaboratorioFechaCliente", query = "SELECT o FROM Ordentrabajolab o WHERE (o.estadoorden = :estadoorden or o.estadoproforma = :estadoorden) and o.idlaboratorio.idlaboratorio = :idlaboratorio and o.fechacreacion between :fechaini and :fechafin and o.idcliente.idcliente = :idcliente order by o.idlaboratorio.idestacion.nombreestacion,o.numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByEstadoLaboratorioCliente", query = "SELECT o FROM Ordentrabajolab o WHERE (o.estadoorden = :estadoorden or o.estadoproforma = :estadoorden) and o.idlaboratorio.idlaboratorio = :idlaboratorio and o.idcliente.idcliente = :idcliente order by o.idlaboratorio.idestacion.nombreestacion,o.numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByLaboratorioNumero", query = "SELECT o FROM Ordentrabajolab o WHERE o.idlaboratorio.idlaboratorio = :idlaboratorio and o.numeroorden = :numeroorden order by o.idlaboratorio.idestacion.nombreestacion,o.numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByLaboratorioNumeroFecha", query = "SELECT o FROM Ordentrabajolab o WHERE o.idlaboratorio.idlaboratorio = :idlaboratorio and o.numeroorden = :numeroorden and o.fechacreacion between :fechaini and :fechafin order by o.idlaboratorio.idestacion.nombreestacion,o.numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByLaboratorioNumeroFechaCliente", query = "SELECT o FROM Ordentrabajolab o WHERE o.idlaboratorio.idlaboratorio = :idlaboratorio and o.numeroorden = :numeroorden and o.fechacreacion between :fechaini and :fechafin and o.idcliente.idcliente = :idcliente order by o.idlaboratorio.idestacion.nombreestacion,o.numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByLaboratorioNumeroCliente", query = "SELECT o FROM Ordentrabajolab o WHERE o.idlaboratorio.idlaboratorio = :idlaboratorio and o.numeroorden = :numeroorden and o.idcliente.idcliente = :idcliente order by o.idlaboratorio.idestacion.nombreestacion,o.numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByLaboratorioFecha", query = "SELECT o FROM Ordentrabajolab o WHERE o.idlaboratorio.idlaboratorio = :idlaboratorio and o.fechacreacion between :fechaini and :fechafin order by o.idlaboratorio.idestacion.nombreestacion,o.numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByLaboratorioFechaCliente", query = "SELECT o FROM Ordentrabajolab o WHERE o.idlaboratorio.idlaboratorio = :idlaboratorio and o.fechacreacion between :fechaini and :fechafin and o.idcliente.idcliente = :idcliente order by o.idlaboratorio.idestacion.nombreestacion,o.numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByLaboratorioCliente", query = "SELECT o FROM Ordentrabajolab o WHERE o.idlaboratorio.idlaboratorio = :idlaboratorio and o.idcliente.idcliente = :idcliente order by o.idlaboratorio.idestacion.nombreestacion,o.numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByEstadoNumero", query = "SELECT o FROM Ordentrabajolab o WHERE (o.estadoorden = :estadoorden or o.estadoproforma = :estadoorden) and o.numeroorden = :numeroorden order by o.idlaboratorio.idestacion.nombreestacion,o.numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByEstadoNumeroFecha", query = "SELECT o FROM Ordentrabajolab o WHERE (o.estadoorden = :estadoorden or o.estadoproforma = :estadoorden) and o.numeroorden = :numeroorden and o.fechacreacion between :fechaini and :fechafin order by o.idlaboratorio.idestacion.nombreestacion,o.numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByEstadoNumeroFechaCliente", query = "SELECT o FROM Ordentrabajolab o WHERE (o.estadoorden = :estadoorden or o.estadoproforma = :estadoorden) and o.numeroorden = :numeroorden and o.fechacreacion between :fechaini and :fechafin and o.idcliente.idcliente = :idcliente order by o.idlaboratorio.idestacion.nombreestacion,o.numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByEstadoNumeroCliente", query = "SELECT o FROM Ordentrabajolab o WHERE (o.estadoorden = :estadoorden or o.estadoproforma = :estadoorden) and o.numeroorden = :numeroorden and o.idcliente.idcliente = :idcliente order by o.idlaboratorio.idestacion.nombreestacion,o.numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByEstadoFecha", query = "SELECT o FROM Ordentrabajolab o WHERE (o.estadoorden = :estadoorden or o.estadoproforma = :estadoorden) and o.fechacreacion between :fechaini and :fechafin order by o.idlaboratorio.idestacion.nombreestacion,o.numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByEstadoFechaCliente", query = "SELECT o FROM Ordentrabajolab o WHERE (o.estadoorden = :estadoorden or o.estadoproforma = :estadoorden) and o.fechacreacion between :fechaini and :fechafin and o.idcliente.idcliente = :idcliente order by o.idlaboratorio.idestacion.nombreestacion,o.numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByEstadoCliente", query = "SELECT o FROM Ordentrabajolab o WHERE (o.estadoorden = :estadoorden or o.estadoproforma = :estadoorden) and o.idcliente.idcliente = :idcliente order by o.idlaboratorio.idestacion.nombreestacion,o.numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByNumeroFecha", query = "SELECT o FROM Ordentrabajolab o WHERE o.numeroorden = :numeroorden and o.fechacreacion between :fechaini and :fechafin order by o.idlaboratorio.idestacion.nombreestacion,o.numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByNumeroFechaCliente", query = "SELECT o FROM Ordentrabajolab o WHERE o.numeroorden = :numeroorden and o.fechacreacion between :fechaini and :fechafin and o.idcliente.idcliente = :idcliente order by o.idlaboratorio.idestacion.nombreestacion,o.numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByNumeroCliente", query = "SELECT o FROM Ordentrabajolab o WHERE o.numeroorden = :numeroorden and o.idcliente.idcliente = :idcliente order by o.idlaboratorio.idestacion.nombreestacion,o.numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByFecha", query = "SELECT o FROM Ordentrabajolab o WHERE o.fechacreacion between :fechaini and :fechafin order by o.idlaboratorio.idestacion.nombreestacion,o.numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByFechaCliente", query = "SELECT o FROM Ordentrabajolab o WHERE o.fechacreacion between :fechaini and :fechafin and o.idcliente.idcliente = :idcliente order by o.idlaboratorio.idestacion.nombreestacion,o.numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByCliente", query = "SELECT o FROM Ordentrabajolab o WHERE o.idcliente.idcliente = :idcliente order by o.idlaboratorio.idestacion.nombreestacion,o.numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByNumero", query = "SELECT o FROM Ordentrabajolab o WHERE o.numeroorden = :numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByCodigo", query = "SELECT o FROM Ordentrabajolab o WHERE o.codigo = :codigo"), @NamedQuery(name = "Ordentrabajolab.obtenerMaximoNumeroEstacion", query = "SELECT max(o.numeroorden) FROM Ordentrabajolab o WHERE o.idlaboratorio.idestacion.idestacion = :idestacion"), @NamedQuery(name = "Ordentrabajolab.findByObservaciones", query = "SELECT o FROM Ordentrabajolab o WHERE o.observaciones = :observaciones order by o.idlaboratorio.idestacion.nombreestacion,o.numeroorden"), @NamedQuery(name = "Ordentrabajolab.findByTotal", query = "SELECT o FROM Ordentrabajolab o WHERE o.total = :total"), @NamedQuery(name = "Ordentrabajolab.findByFechainicio", query = "SELECT o FROM Ordentrabajolab o WHERE o.fechainicio = :fechainicio"), @NamedQuery(name = "Ordentrabajolab.findByFechafin", query = "SELECT o FROM Ordentrabajolab o WHERE o.fechafin = :fechafin")})
/*     */ public class Ordentrabajolab
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idordentrabajolab")
/*     */   private BigInteger idordentrabajolab;
/*     */   @Column(name = "numeroorden")
/*     */   private BigInteger numeroorden;
/*     */   @Size(max = 3)
/*     */   @Column(name = "estadoorden")
/*     */   private String estadoorden;
/*     */   @Size(max = 3)
/*     */   @Column(name = "estadoproforma")
/*     */   private String estadoproforma;
/*     */   @Size(max = 2000)
/*     */   @Column(name = "observaciones")
/*     */   private String observaciones;
/*     */   @Column(name = "subtotal")
/*     */   private BigDecimal subtotal;
/*     */   @Column(name = "iva")
/*     */   private BigDecimal iva;
/*     */   @Column(name = "total")
/*     */   private BigDecimal total;
/*     */   @Column(name = "fechainicio")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechainicio;
/*     */   @Column(name = "fechafin")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechafin;
/*     */   @Column(name = "fechacreacion")
/*     */   @Temporal(TemporalType.TIMESTAMP)
/*     */   private Date fechacreacion;
/*     */   @Column(name = "codigo")
/*     */   private String codigo;
/*     */   @Column(name = "fechafactura")
/*     */   @Temporal(TemporalType.TIMESTAMP)
/*     */   private Date fechafactura;
/*     */   @Column(name = "numfactura")
/*     */   private String numfactura;
/*     */   @Size(max = 2000)
/*     */   @Column(name = "obsordenfin")
/*     */   private String obsordenfin;
/*     */   @Column(name = "fechapaga")
/*     */   @Temporal(TemporalType.TIMESTAMP)
/*     */   private Date fechapaga;
/*     */   @Column(name = "fechaasigna")
/*     */   @Temporal(TemporalType.TIMESTAMP)
/*     */   private Date fechaasigna;
/*     */   @Column(name = "fechafinaliza")
/*     */   @Temporal(TemporalType.TIMESTAMP)
/*     */   private Date fechafinaliza;
/*     */   @JoinColumn(name = "idcliente", referencedColumnName = "idcliente")
/*     */   @ManyToOne
/*     */   private Cliente idcliente;
/*     */   @JoinColumn(name = "idlaboratorio", referencedColumnName = "idlaboratorio")
/*     */   @ManyToOne
/*     */   private Laboratorio idlaboratorio;
/*     */   
/*     */   public Ordentrabajolab() {}
/*     */   
/*     */   public Ordentrabajolab(BigInteger idordentrabajolab) {
/* 170 */     this.idordentrabajolab = idordentrabajolab;
/*     */   }
/*     */   
/*     */   public Ordentrabajolab(BigInteger idordentrabajolab, Laboratorio idlaboratorio) {
/* 174 */     this.idordentrabajolab = idordentrabajolab;
/* 175 */     this.idlaboratorio = idlaboratorio;
/*     */   }
/*     */   
/*     */   public BigInteger getIdordentrabajolab() {
/* 179 */     return this.idordentrabajolab;
/*     */   }
/*     */   
/*     */   public void setIdordentrabajolab(BigInteger idordentrabajolab) {
/* 183 */     this.idordentrabajolab = idordentrabajolab;
/*     */   }
/*     */   
/*     */   public Laboratorio getIdlaboratorio() {
/* 187 */     return this.idlaboratorio;
/*     */   }
/*     */   
/*     */   public void setIdlaboratorio(Laboratorio idlaboratorio) {
/* 191 */     this.idlaboratorio = idlaboratorio;
/*     */   }
/*     */   
/*     */   public Cliente getIdcliente() {
/* 195 */     return this.idcliente;
/*     */   }
/*     */   
/*     */   public void setIdcliente(Cliente idcliente) {
/* 199 */     this.idcliente = idcliente;
/*     */   }
/*     */   
/*     */   public BigInteger getNumeroorden() {
/* 203 */     return this.numeroorden;
/*     */   }
/*     */   
/*     */   public void setNumeroorden(BigInteger numeroorden) {
/* 207 */     this.numeroorden = numeroorden;
/*     */   }
/*     */   
/*     */   public String getEstadoorden() {
/* 211 */     return this.estadoorden;
/*     */   }
/*     */   
/*     */   public void setEstadoorden(String estadoorden) {
/* 215 */     this.estadoorden = estadoorden;
/*     */   }
/*     */   
/*     */   public String getObservaciones() {
/* 219 */     return this.observaciones;
/*     */   }
/*     */   
/*     */   public void setObservaciones(String observaciones) {
/* 223 */     this.observaciones = observaciones;
/*     */   }
/*     */   
/*     */   public BigDecimal getTotal() {
/* 227 */     return this.total;
/*     */   }
/*     */   
/*     */   public void setTotal(BigDecimal total) {
/* 231 */     this.total = total;
/*     */   }
/*     */   
/*     */   public Date getFechainicio() {
/* 235 */     return this.fechainicio;
/*     */   }
/*     */   
/*     */   public void setFechainicio(Date fechainicio) {
/* 239 */     this.fechainicio = fechainicio;
/*     */   }
/*     */   
/*     */   public Date getFechafin() {
/* 243 */     return this.fechafin;
/*     */   }
/*     */   
/*     */   public void setFechafin(Date fechafin) {
/* 247 */     this.fechafin = fechafin;
/*     */   }
/*     */   
/*     */   public Date getFechacreacion() {
/* 251 */     return this.fechacreacion;
/*     */   }
/*     */   
/*     */   public void setFechacreacion(Date fechacreacion) {
/* 255 */     this.fechacreacion = fechacreacion;
/*     */   }
/*     */   
/*     */   public String getCodigo() {
/* 259 */     return this.codigo;
/*     */   }
/*     */   
/*     */   public void setCodigo(String codigo) {
/* 263 */     this.codigo = codigo;
/*     */   }
/*     */   
/*     */   public BigDecimal getSubtotal() {
/* 267 */     return this.subtotal;
/*     */   }
/*     */   
/*     */   public void setSubtotal(BigDecimal subtotal) {
/* 271 */     this.subtotal = subtotal;
/*     */   }
/*     */   
/*     */   public BigDecimal getIva() {
/* 275 */     return this.iva;
/*     */   }
/*     */   
/*     */   public void setIva(BigDecimal iva) {
/* 279 */     this.iva = iva;
/*     */   }
/*     */   
/*     */   public Date getFechafactura() {
/* 283 */     return this.fechafactura;
/*     */   }
/*     */   
/*     */   public void setFechafactura(Date fechafactura) {
/* 287 */     this.fechafactura = fechafactura;
/*     */   }
/*     */   
/*     */   public String getNumfactura() {
/* 291 */     return this.numfactura;
/*     */   }
/*     */   
/*     */   public void setNumfactura(String numfactura) {
/* 295 */     this.numfactura = numfactura;
/*     */   }
/*     */   
/*     */   public String getEstadoproforma() {
/* 299 */     return this.estadoproforma;
/*     */   }
/*     */   
/*     */   public void setEstadoproforma(String estadoproforma) {
/* 303 */     this.estadoproforma = estadoproforma;
/*     */   }
/*     */   
/*     */   public String getObsordenfin() {
/* 307 */     return this.obsordenfin;
/*     */   }
/*     */   
/*     */   public void setObsordenfin(String obsordenfin) {
/* 311 */     this.obsordenfin = obsordenfin;
/*     */   }
/*     */   
/*     */   public Date getFechapaga() {
/* 315 */     return this.fechapaga;
/*     */   }
/*     */   
/*     */   public void setFechapaga(Date fechapaga) {
/* 319 */     this.fechapaga = fechapaga;
/*     */   }
/*     */   
/*     */   public Date getFechaasigna() {
/* 323 */     return this.fechaasigna;
/*     */   }
/*     */   
/*     */   public void setFechaasigna(Date fechaasigna) {
/* 327 */     this.fechaasigna = fechaasigna;
/*     */   }
/*     */   
/*     */   public Date getFechafinaliza() {
/* 331 */     return this.fechafinaliza;
/*     */   }
/*     */   
/*     */   public void setFechafinaliza(Date fechafinaliza) {
/* 335 */     this.fechafinaliza = fechafinaliza;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 340 */     int hash = 0;
/* 341 */     hash += (this.idordentrabajolab != null) ? this.idordentrabajolab.hashCode() : 0;
/* 342 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 348 */     if (!(object instanceof Ordentrabajolab)) {
/* 349 */       return false;
/*     */     }
/* 351 */     Ordentrabajolab other = (Ordentrabajolab)object;
/* 352 */     if ((this.idordentrabajolab == null && other.idordentrabajolab != null) || (this.idordentrabajolab != null && !this.idordentrabajolab.equals(other.idordentrabajolab))) {
/* 353 */       return false;
/*     */     }
/* 355 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 360 */     return "BS.Servicios.Entidades.Ordentrabajolab[ idordentrabajolab=" + this.idordentrabajolab + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Ordentrabajolab.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */