/*     */ package BS.Servicios.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import BS.Produccion.Entidades.Cliente;
/*     */ import BS.Produccion.Entidades.Estacion;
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
/*     */ @Table(name = "cabeceradocumento", schema = "servicios")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Cabeceradocumento.findAll", query = "SELECT c FROM Cabeceradocumento c  "), @NamedQuery(name = "Cabeceradocumento.findByIdcabeceradocumento", query = "SELECT c FROM Cabeceradocumento c WHERE c.idcabeceradocumento = :idcabeceradocumento  "), @NamedQuery(name = "Cabeceradocumento.findByIdcliente", query = "SELECT c FROM Cabeceradocumento c WHERE c.idcliente = :idcliente and c.estadopagocabecera IS NULL and c.produccion = FALSE  "), @NamedQuery(name = "Cabeceradocumento.findUltimaByIdcliente", query = "SELECT max(c.idcabeceradocumento) FROM Cabeceradocumento c WHERE c.idcliente = :idcliente  "), @NamedQuery(name = "Cabeceradocumento.findUltimaProformaByCliente", query = "SELECT max(c.idcabeceradocumento) FROM Cabeceradocumento c WHERE c.idcliente = :idcliente and c.idtipofactura.idtipofactura = 2  "), @NamedQuery(name = "Cabeceradocumento.findUltimaProformaEstacion", query = "SELECT max(c.idcabeceradocumento) FROM Cabeceradocumento c WHERE c.idestacion.idestacion = :idestacion and c.idtipofactura.idtipofactura = 2  "), @NamedQuery(name = "Cabeceradocumento.findUltimaProformaSecEstacion", query = "SELECT max(c.secuecialcabecera) FROM Cabeceradocumento c WHERE c.idestacion.idestacion = :idestacion and c.idtipofactura.idtipofactura = 2  "), @NamedQuery(name = "Cabeceradocumento.findUltimaDarBajaEstacion", query = "SELECT max(c.idcabeceradocumento) FROM Cabeceradocumento c WHERE c.idestacion.idestacion = :idestacion and c.idtipofactura.idtipofactura = 300  "), @NamedQuery(name = "Cabeceradocumento.findUltimaDarBajaSecEstacion", query = "SELECT max(c.secuecialcabecera) FROM Cabeceradocumento c WHERE c.idestacion.idestacion = :idestacion and c.idtipofactura.idtipofactura = 300  "), @NamedQuery(name = "Cabeceradocumento.findUltimaDarBajaByCliente", query = "SELECT max(c.idcabeceradocumento) FROM Cabeceradocumento c WHERE c.idcliente = :idcliente and c.idtipofactura.idtipofactura = 300  "), @NamedQuery(name = "Cabeceradocumento.findUltimaByCliente", query = "SELECT max(c.idcabeceradocumento) FROM Cabeceradocumento c WHERE c.idcliente = :idcliente and c.idestablecimiento.idestablecimiento = :idestablecimiento and c.idpuntoemision.idpuntoemision = :idpuntoemision  "), @NamedQuery(name = "Cabeceradocumento.findUltimaFac", query = "SELECT max(c.idcabeceradocumento) FROM Cabeceradocumento c WHERE c.idestablecimiento.idestablecimiento = :idestablecimiento and c.idpuntoemision.idpuntoemision = :idpuntoemision and c.idtipofactura.idtipofactura = 1  "), @NamedQuery(name = "Cabeceradocumento.findUltimaFacEstacion", query = "SELECT max(c.idcabeceradocumento) FROM Cabeceradocumento c WHERE c.idestacion.idestacion = :idestacion and c.idestablecimiento.idestablecimiento = :idestablecimiento and c.idpuntoemision.idpuntoemision = :idpuntoemision and c.idtipofactura.idtipofactura = 1  "), @NamedQuery(name = "Cabeceradocumento.findUltimaFacSecEstacion", query = "SELECT max(c.secuecialcabecera) FROM Cabeceradocumento c WHERE c.idestacion.idestacion = :idestacion and c.idestablecimiento.idestablecimiento = :idestablecimiento and c.idpuntoemision.idpuntoemision = :idpuntoemision and c.idtipofactura.idtipofactura = 1  "), @NamedQuery(name = "Cabeceradocumento.findByIdclienteProduccion", query = "SELECT c FROM Cabeceradocumento c WHERE c.idcliente = :idcliente and c.estadopagocabecera IS NULL and c.produccion = TRUE  "), @NamedQuery(name = "Cabeceradocumento.findByIdtipoidsrimodificado", query = "SELECT c FROM Cabeceradocumento c WHERE c.idtipoidsrimodificado = :idtipoidsrimodificado  "), @NamedQuery(name = "Cabeceradocumento.findByEstablecimientocabecera", query = "SELECT c FROM Cabeceradocumento c WHERE c.establecimientocabecera = :establecimientocabecera  "), @NamedQuery(name = "Cabeceradocumento.findByPuntoemisioncabecera", query = "SELECT c FROM Cabeceradocumento c WHERE c.puntoemisioncabecera = :puntoemisioncabecera  "), @NamedQuery(name = "Cabeceradocumento.findBySecuecialcabecera", query = "SELECT c FROM Cabeceradocumento c WHERE c.secuecialcabecera = :secuecialcabecera  "), @NamedQuery(name = "Cabeceradocumento.findByFechaemisioncabecera", query = "SELECT c FROM Cabeceradocumento c WHERE c.fechaemisioncabecera = :fechaemisioncabecera  "), @NamedQuery(name = "Cabeceradocumento.findByFechaemision", query = "SELECT c FROM Cabeceradocumento c WHERE c.fechaemisioncabecera between :fechaini and :fechafin  "), @NamedQuery(name = "Cabeceradocumento.findByFechaemisionCliente", query = "SELECT c FROM Cabeceradocumento c WHERE c.fechaemisioncabecera between :fechaini and :fechafin and c.idcliente = :idcliente  "), @NamedQuery(name = "Cabeceradocumento.findByClienteTodas", query = "SELECT c FROM Cabeceradocumento c WHERE c.idcliente = :idcliente  "), @NamedQuery(name = "Cabeceradocumento.findByFechaemisionSecuencial", query = "SELECT c FROM Cabeceradocumento c WHERE c.fechaemisioncabecera between :fechaini and :fechafin and c.secuecialcabecera = :secuecialcabecera  "), @NamedQuery(name = "Cabeceradocumento.findBySecuencial", query = "SELECT c FROM Cabeceradocumento c WHERE c.secuecialcabecera = :secuecialcabecera  "), @NamedQuery(name = "Cabeceradocumento.findBySecuecialCliente", query = "SELECT c FROM Cabeceradocumento c WHERE c.secuecialcabecera = :secuecialcabecera and c.idcliente = :idcliente  "), @NamedQuery(name = "Cabeceradocumento.findByFechaemisionSecuecialCliente", query = "SELECT c FROM Cabeceradocumento c WHERE c.fechaemisioncabecera between :fechaini and :fechafin and c.secuecialcabecera = :secuecialcabecera and c.idcliente = :idcliente  "), @NamedQuery(name = "Cabeceradocumento.findByFechaemisionSecuecialClienteTipodoc", query = "SELECT c FROM Cabeceradocumento c WHERE c.fechaemisioncabecera between :fechaini and :fechafin and c.secuecialcabecera = :secuecialcabecera and c.idcliente = :idcliente and c.idtipofactura.idtipofactura = :idtipofactura  "), @NamedQuery(name = "Cabeceradocumento.findByFechaemisionSecuecialTipodoc", query = "SELECT c FROM Cabeceradocumento c WHERE c.fechaemisioncabecera between :fechaini and :fechafin and c.secuecialcabecera = :secuecialcabecera and c.idtipofactura.idtipofactura = :idtipofactura  "), @NamedQuery(name = "Cabeceradocumento.findByFechaemisionClienteTipodoc", query = "SELECT c FROM Cabeceradocumento c WHERE c.fechaemisioncabecera between :fechaini and :fechafin and c.idcliente = :idcliente and c.idtipofactura.idtipofactura = :idtipofactura  "), @NamedQuery(name = "Cabeceradocumento.findBySecuecialClienteTipodoc", query = "SELECT c FROM Cabeceradocumento c WHERE c.secuecialcabecera = :secuecialcabecera and c.idcliente = :idcliente and c.idtipofactura.idtipofactura = :idtipofactura  "), @NamedQuery(name = "Cabeceradocumento.findBySecuecialTipodoc", query = "SELECT c FROM Cabeceradocumento c WHERE c.secuecialcabecera = :secuecialcabecera and c.idtipofactura.idtipofactura = :idtipofactura  "), @NamedQuery(name = "Cabeceradocumento.findByClienteTipodoc", query = "SELECT c FROM Cabeceradocumento c WHERE c.idcliente = :idcliente and c.idtipofactura.idtipofactura = :idtipofactura  "), @NamedQuery(name = "Cabeceradocumento.findByFechaemisionTipodoc", query = "SELECT c FROM Cabeceradocumento c WHERE c.fechaemisioncabecera between :fechaini and :fechafin and c.idtipofactura.idtipofactura = :idtipofactura  "), @NamedQuery(name = "Cabeceradocumento.findByTipodoc", query = "SELECT c FROM Cabeceradocumento c WHERE c.idtipofactura.idtipofactura = :idtipofactura  "), @NamedQuery(name = "Cabeceradocumento.findByFechadesdecabecera", query = "SELECT c FROM Cabeceradocumento c WHERE c.fechadesdecabecera = :fechadesdecabecera  "), @NamedQuery(name = "Cabeceradocumento.findByFechahastacabecera", query = "SELECT c FROM Cabeceradocumento c WHERE c.fechahastacabecera = :fechahastacabecera  "), @NamedQuery(name = "Cabeceradocumento.findByFechaanulacioncabecera", query = "SELECT c FROM Cabeceradocumento c WHERE c.fechaanulacioncabecera = :fechaanulacioncabecera  "), @NamedQuery(name = "Cabeceradocumento.findByUsuarioanulacioncabecera", query = "SELECT c FROM Cabeceradocumento c WHERE c.usuarioanulacioncabecera = :usuarioanulacioncabecera  "), @NamedQuery(name = "Cabeceradocumento.findByAutorizacioncabecera", query = "SELECT c FROM Cabeceradocumento c WHERE c.autorizacioncabecera = :autorizacioncabecera  "), @NamedQuery(name = "Cabeceradocumento.findByTotalbasegravadacabecera", query = "SELECT c FROM Cabeceradocumento c WHERE c.totalbasegravadacabecera = :totalbasegravadacabecera  "), @NamedQuery(name = "Cabeceradocumento.findByTotalbasnoobjetocabecera", query = "SELECT c FROM Cabeceradocumento c WHERE c.totalbasnoobjetocabecera = :totalbasnoobjetocabecera  "), @NamedQuery(name = "Cabeceradocumento.findByTotalbasecerocabecera", query = "SELECT c FROM Cabeceradocumento c WHERE c.totalbasecerocabecera = :totalbasecerocabecera  "), @NamedQuery(name = "Cabeceradocumento.findByTotalivacabecera", query = "SELECT c FROM Cabeceradocumento c WHERE c.totalivacabecera = :totalivacabecera  "), @NamedQuery(name = "Cabeceradocumento.findByEstablecimientomodcabecera", query = "SELECT c FROM Cabeceradocumento c WHERE c.establecimientomodcabecera = :establecimientomodcabecera  "), @NamedQuery(name = "Cabeceradocumento.findByPuntoemisionmodcabecera", query = "SELECT c FROM Cabeceradocumento c WHERE c.puntoemisionmodcabecera = :puntoemisionmodcabecera  "), @NamedQuery(name = "Cabeceradocumento.findBySecuencialmodcabecera", query = "SELECT c FROM Cabeceradocumento c WHERE c.secuencialmodcabecera = :secuencialmodcabecera  "), @NamedQuery(name = "Cabeceradocumento.findByAutorizacionsrimodcabecera", query = "SELECT c FROM Cabeceradocumento c WHERE c.autorizacionsrimodcabecera = :autorizacionsrimodcabecera  "), @NamedQuery(name = "Cabeceradocumento.findByTotalcabecera", query = "SELECT c FROM Cabeceradocumento c WHERE c.totalcabecera = :totalcabecera  "), @NamedQuery(name = "Cabeceradocumento.findBySubtotalcabecera", query = "SELECT c FROM Cabeceradocumento c WHERE c.subtotalcabecera = :subtotalcabecera  "), @NamedQuery(name = "Cabeceradocumento.findByDescuentocabecera", query = "SELECT c FROM Cabeceradocumento c WHERE c.descuentocabecera = :descuentocabecera  "), @NamedQuery(name = "Cabeceradocumento.findByValorpagadocabecera", query = "SELECT c FROM Cabeceradocumento c WHERE c.valorpagadocabecera = :valorpagadocabecera  "), @NamedQuery(name = "Cabeceradocumento.findBySaldocabecera", query = "SELECT c FROM Cabeceradocumento c WHERE c.saldocabecera = :saldocabecera  "), @NamedQuery(name = "Cabeceradocumento.findByCodigosricabecera", query = "SELECT c FROM Cabeceradocumento c WHERE c.codigosricabecera = :codigosricabecera  "), @NamedQuery(name = "Cabeceradocumento.findByIdcabeceradocumentomod", query = "SELECT c FROM Cabeceradocumento c WHERE c.idcabeceradocumentomod = :idcabeceradocumentomod  "), @NamedQuery(name = "Cabeceradocumento.findByTotalenletrascabecera", query = "SELECT c FROM Cabeceradocumento c WHERE c.totalenletrascabecera = :totalenletrascabecera  "), @NamedQuery(name = "Cabeceradocumento.findByEstadoimpcabecera", query = "SELECT c FROM Cabeceradocumento c WHERE c.estadoimpcabecera = :estadoimpcabecera  "), @NamedQuery(name = "Cabeceradocumento.findByEstadopagocabecera", query = "SELECT c FROM Cabeceradocumento c WHERE c.estadopagocabecera = :estadopagocabecera  "), @NamedQuery(name = "Cabeceradocumento.findByPlazoentregaprofcabecera", query = "SELECT c FROM Cabeceradocumento c WHERE c.plazoentregaprofcabecera = :plazoentregaprofcabecera  "), @NamedQuery(name = "Cabeceradocumento.findByIdtipoidsri", query = "SELECT c FROM Cabeceradocumento c WHERE c.idtipoidsri = :idtipoidsri  "), @NamedQuery(name = "Cabeceradocumento.findByEstadocabecera", query = "SELECT c FROM Cabeceradocumento c WHERE c.estadocabecera = :estadocabecera  "), @NamedQuery(name = "Cabeceradocumento.findByIdporcentajeivasri", query = "SELECT c FROM Cabeceradocumento c WHERE c.idporcentajeivasri = :idporcentajeivasri  ")})
/*     */ public class Cabeceradocumento
/*     */   implements Serializable
/*     */ {
/*     */   @Column(name = "produccion")
/*     */   private Boolean produccion;
/*     */   @Column(name = "idcomprobante")
/*     */   private Integer idcomprobante;
/*     */   @OneToMany(mappedBy = "idcabeceradocumento")
/*     */   private Collection<Detallecabecera> detallecabeceraCollection;
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idcabeceradocumento")
/*     */   private Integer idcabeceradocumento;
/*     */   @Column(name = "idcliente")
/*     */   private Integer idcliente;
/*     */   @Column(name = "idtipoidsrimodificado")
/*     */   private Integer idtipoidsrimodificado;
/*     */   @Size(max = 3)
/*     */   @Column(name = "establecimientocabecera")
/*     */   private String establecimientocabecera;
/*     */   @Size(max = 3)
/*     */   @Column(name = "puntoemisioncabecera")
/*     */   private String puntoemisioncabecera;
/*     */   @Column(name = "secuecialcabecera")
/*     */   private BigDecimal secuecialcabecera;
/*     */   @Column(name = "fechaemisioncabecera")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechaemisioncabecera;
/*     */   @Column(name = "fechadesdecabecera")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechadesdecabecera;
/*     */   @Column(name = "fechahastacabecera")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechahastacabecera;
/*     */   @Column(name = "fechaanulacioncabecera")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechaanulacioncabecera;
/*     */   @Size(max = 50)
/*     */   @Column(name = "usuarioanulacioncabecera")
/*     */   private String usuarioanulacioncabecera;
/*     */   @Size(max = 37)
/*     */   @Column(name = "autorizacioncabecera")
/*     */   private String autorizacioncabecera;
/*     */   @Column(name = "totalbasegravadacabecera")
/*     */   private BigDecimal totalbasegravadacabecera;
/*     */   @Column(name = "totalbasnoobjetocabecera")
/*     */   private BigDecimal totalbasnoobjetocabecera;
/*     */   @Column(name = "totalbasecerocabecera")
/*     */   private BigDecimal totalbasecerocabecera;
/*     */   @Column(name = "totalivacabecera")
/*     */   private BigDecimal totalivacabecera;
/*     */   @Size(max = 3)
/*     */   @Column(name = "establecimientomodcabecera")
/*     */   private String establecimientomodcabecera;
/*     */   @Size(max = 3)
/*     */   @Column(name = "puntoemisionmodcabecera")
/*     */   private String puntoemisionmodcabecera;
/*     */   @Column(name = "secuencialmodcabecera")
/*     */   private Long secuencialmodcabecera;
/*     */   @Size(max = 37)
/*     */   @Column(name = "autorizacionsrimodcabecera")
/*     */   private String autorizacionsrimodcabecera;
/*     */   @Column(name = "totalcabecera")
/*     */   private BigDecimal totalcabecera;
/*     */   @Column(name = "subtotalcabecera")
/*     */   private BigDecimal subtotalcabecera;
/*     */   @Column(name = "descuentocabecera")
/*     */   private BigDecimal descuentocabecera;
/*     */   @Column(name = "valorpagadocabecera")
/*     */   private BigDecimal valorpagadocabecera;
/*     */   @Column(name = "saldocabecera")
/*     */   private BigDecimal saldocabecera;
/*     */   @Size(max = 2)
/*     */   @Column(name = "codigosricabecera")
/*     */   private String codigosricabecera;
/*     */   @Column(name = "idcabeceradocumentomod")
/*     */   private Integer idcabeceradocumentomod;
/*     */   @Size(max = 200)
/*     */   @Column(name = "totalenletrascabecera")
/*     */   private String totalenletrascabecera;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadoimpcabecera")
/*     */   private String estadoimpcabecera;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadopagocabecera")
/*     */   private String estadopagocabecera;
/*     */   @Column(name = "plazoentregaprofcabecera")
/*     */   private Integer plazoentregaprofcabecera;
/*     */   @Column(name = "idtipoidsri")
/*     */   private Integer idtipoidsri;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadocabecera")
/*     */   private String estadocabecera;
/*     */   @Column(name = "idporcentajeivasri")
/*     */   private Integer idporcentajeivasri;
/*     */   @Size(max = 200)
/*     */   @Column(name = "motivoBaja")
/*     */   private String motivoBaja;
/*     */   @Size(max = 500)
/*     */   @Column(name = "numerointerno")
/*     */   private String numerointerno;
/*     */   @Size(max = 500)
/*     */   @Column(name = "observacion")
/*     */   private String observacion;
/*     */   @JoinColumn(name = "idtipofactura", referencedColumnName = "idtipofactura")
/*     */   @ManyToOne
/*     */   private Tipodocumento idtipofactura;
/*     */   @JoinColumn(name = "idformapgo", referencedColumnName = "idformapgo")
/*     */   @ManyToOne
/*     */   private Formadepago idformapgo;
/*     */   @JoinColumn(name = "idestablecimiento", referencedColumnName = "idestablecimiento")
/*     */   @ManyToOne
/*     */   private Establecimiento idestablecimiento;
/*     */   @JoinColumn(name = "idpuntoemision", referencedColumnName = "idpuntoemision")
/*     */   @ManyToOne
/*     */   private Puntoemision idpuntoemision;
/*     */   @JoinColumn(name = "idestacion", referencedColumnName = "idestacion")
/*     */   @ManyToOne
/*     */   private Estacion idestacion;
/*     */   @Transient
/*     */   private Cliente cliente;
/*     */   
/*     */   public Cabeceradocumento() {}
/*     */   
/*     */   public Cabeceradocumento(Integer idcabeceradocumento) {
/* 252 */     this.idcabeceradocumento = idcabeceradocumento;
/*     */   }
/*     */   
/*     */   public Integer getIdcabeceradocumento() {
/* 256 */     return this.idcabeceradocumento;
/*     */   }
/*     */   
/*     */   public void setIdcabeceradocumento(Integer idcabeceradocumento) {
/* 260 */     this.idcabeceradocumento = idcabeceradocumento;
/*     */   }
/*     */   
/*     */   public Integer getIdcliente() {
/* 264 */     return this.idcliente;
/*     */   }
/*     */   
/*     */   public void setIdcliente(Integer idcliente) {
/* 268 */     this.idcliente = idcliente;
/*     */   }
/*     */   
/*     */   public Integer getIdtipoidsrimodificado() {
/* 272 */     return this.idtipoidsrimodificado;
/*     */   }
/*     */   
/*     */   public void setIdtipoidsrimodificado(Integer idtipoidsrimodificado) {
/* 276 */     this.idtipoidsrimodificado = idtipoidsrimodificado;
/*     */   }
/*     */   
/*     */   public String getEstablecimientocabecera() {
/* 280 */     return this.establecimientocabecera;
/*     */   }
/*     */   
/*     */   public void setEstablecimientocabecera(String establecimientocabecera) {
/* 284 */     this.establecimientocabecera = establecimientocabecera;
/*     */   }
/*     */   
/*     */   public String getPuntoemisioncabecera() {
/* 288 */     return this.puntoemisioncabecera;
/*     */   }
/*     */   
/*     */   public void setPuntoemisioncabecera(String puntoemisioncabecera) {
/* 292 */     this.puntoemisioncabecera = puntoemisioncabecera;
/*     */   }
/*     */   
/*     */   public BigDecimal getSecuecialcabecera() {
/* 296 */     return this.secuecialcabecera;
/*     */   }
/*     */   
/*     */   public void setSecuecialcabecera(BigDecimal secuecialcabecera) {
/* 300 */     this.secuecialcabecera = secuecialcabecera;
/*     */   }
/*     */   
/*     */   public Date getFechaemisioncabecera() {
/* 304 */     return this.fechaemisioncabecera;
/*     */   }
/*     */   
/*     */   public void setFechaemisioncabecera(Date fechaemisioncabecera) {
/* 308 */     this.fechaemisioncabecera = fechaemisioncabecera;
/*     */   }
/*     */   
/*     */   public Date getFechadesdecabecera() {
/* 312 */     return this.fechadesdecabecera;
/*     */   }
/*     */   
/*     */   public void setFechadesdecabecera(Date fechadesdecabecera) {
/* 316 */     this.fechadesdecabecera = fechadesdecabecera;
/*     */   }
/*     */   
/*     */   public Date getFechahastacabecera() {
/* 320 */     return this.fechahastacabecera;
/*     */   }
/*     */   
/*     */   public void setFechahastacabecera(Date fechahastacabecera) {
/* 324 */     this.fechahastacabecera = fechahastacabecera;
/*     */   }
/*     */   
/*     */   public Date getFechaanulacioncabecera() {
/* 328 */     return this.fechaanulacioncabecera;
/*     */   }
/*     */   
/*     */   public void setFechaanulacioncabecera(Date fechaanulacioncabecera) {
/* 332 */     this.fechaanulacioncabecera = fechaanulacioncabecera;
/*     */   }
/*     */   
/*     */   public String getUsuarioanulacioncabecera() {
/* 336 */     return this.usuarioanulacioncabecera;
/*     */   }
/*     */   
/*     */   public void setUsuarioanulacioncabecera(String usuarioanulacioncabecera) {
/* 340 */     this.usuarioanulacioncabecera = usuarioanulacioncabecera;
/*     */   }
/*     */   
/*     */   public String getAutorizacioncabecera() {
/* 344 */     return this.autorizacioncabecera;
/*     */   }
/*     */   
/*     */   public void setAutorizacioncabecera(String autorizacioncabecera) {
/* 348 */     this.autorizacioncabecera = autorizacioncabecera;
/*     */   }
/*     */   
/*     */   public BigDecimal getTotalbasegravadacabecera() {
/* 352 */     return this.totalbasegravadacabecera;
/*     */   }
/*     */   
/*     */   public void setTotalbasegravadacabecera(BigDecimal totalbasegravadacabecera) {
/* 356 */     this.totalbasegravadacabecera = totalbasegravadacabecera;
/*     */   }
/*     */   
/*     */   public BigDecimal getTotalbasnoobjetocabecera() {
/* 360 */     return this.totalbasnoobjetocabecera;
/*     */   }
/*     */   
/*     */   public void setTotalbasnoobjetocabecera(BigDecimal totalbasnoobjetocabecera) {
/* 364 */     this.totalbasnoobjetocabecera = totalbasnoobjetocabecera;
/*     */   }
/*     */   
/*     */   public BigDecimal getTotalbasecerocabecera() {
/* 368 */     return this.totalbasecerocabecera;
/*     */   }
/*     */   
/*     */   public void setTotalbasecerocabecera(BigDecimal totalbasecerocabecera) {
/* 372 */     this.totalbasecerocabecera = totalbasecerocabecera;
/*     */   }
/*     */   
/*     */   public BigDecimal getTotalivacabecera() {
/* 376 */     return this.totalivacabecera;
/*     */   }
/*     */   
/*     */   public void setTotalivacabecera(BigDecimal totalivacabecera) {
/* 380 */     this.totalivacabecera = totalivacabecera;
/*     */   }
/*     */   
/*     */   public String getEstablecimientomodcabecera() {
/* 384 */     return this.establecimientomodcabecera;
/*     */   }
/*     */   
/*     */   public void setEstablecimientomodcabecera(String establecimientomodcabecera) {
/* 388 */     this.establecimientomodcabecera = establecimientomodcabecera;
/*     */   }
/*     */   
/*     */   public String getPuntoemisionmodcabecera() {
/* 392 */     return this.puntoemisionmodcabecera;
/*     */   }
/*     */   
/*     */   public void setPuntoemisionmodcabecera(String puntoemisionmodcabecera) {
/* 396 */     this.puntoemisionmodcabecera = puntoemisionmodcabecera;
/*     */   }
/*     */   
/*     */   public Long getSecuencialmodcabecera() {
/* 400 */     return this.secuencialmodcabecera;
/*     */   }
/*     */   
/*     */   public void setSecuencialmodcabecera(Long secuencialmodcabecera) {
/* 404 */     this.secuencialmodcabecera = secuencialmodcabecera;
/*     */   }
/*     */   
/*     */   public String getAutorizacionsrimodcabecera() {
/* 408 */     return this.autorizacionsrimodcabecera;
/*     */   }
/*     */   
/*     */   public void setAutorizacionsrimodcabecera(String autorizacionsrimodcabecera) {
/* 412 */     this.autorizacionsrimodcabecera = autorizacionsrimodcabecera;
/*     */   }
/*     */   
/*     */   public BigDecimal getTotalcabecera() {
/* 416 */     return this.totalcabecera;
/*     */   }
/*     */   
/*     */   public void setTotalcabecera(BigDecimal totalcabecera) {
/* 420 */     this.totalcabecera = totalcabecera;
/*     */   }
/*     */   
/*     */   public BigDecimal getSubtotalcabecera() {
/* 424 */     return this.subtotalcabecera;
/*     */   }
/*     */   
/*     */   public void setSubtotalcabecera(BigDecimal subtotalcabecera) {
/* 428 */     this.subtotalcabecera = subtotalcabecera;
/*     */   }
/*     */   
/*     */   public BigDecimal getDescuentocabecera() {
/* 432 */     return this.descuentocabecera;
/*     */   }
/*     */   
/*     */   public void setDescuentocabecera(BigDecimal descuentocabecera) {
/* 436 */     this.descuentocabecera = descuentocabecera;
/*     */   }
/*     */   
/*     */   public BigDecimal getValorpagadocabecera() {
/* 440 */     return this.valorpagadocabecera;
/*     */   }
/*     */   
/*     */   public void setValorpagadocabecera(BigDecimal valorpagadocabecera) {
/* 444 */     this.valorpagadocabecera = valorpagadocabecera;
/*     */   }
/*     */   
/*     */   public BigDecimal getSaldocabecera() {
/* 448 */     return this.saldocabecera;
/*     */   }
/*     */   
/*     */   public void setSaldocabecera(BigDecimal saldocabecera) {
/* 452 */     this.saldocabecera = saldocabecera;
/*     */   }
/*     */   
/*     */   public String getCodigosricabecera() {
/* 456 */     return this.codigosricabecera;
/*     */   }
/*     */   
/*     */   public void setCodigosricabecera(String codigosricabecera) {
/* 460 */     this.codigosricabecera = codigosricabecera;
/*     */   }
/*     */   
/*     */   public Integer getIdcabeceradocumentomod() {
/* 464 */     return this.idcabeceradocumentomod;
/*     */   }
/*     */   
/*     */   public void setIdcabeceradocumentomod(Integer idcabeceradocumentomod) {
/* 468 */     this.idcabeceradocumentomod = idcabeceradocumentomod;
/*     */   }
/*     */   
/*     */   public String getTotalenletrascabecera() {
/* 472 */     return this.totalenletrascabecera;
/*     */   }
/*     */   
/*     */   public void setTotalenletrascabecera(String totalenletrascabecera) {
/* 476 */     this.totalenletrascabecera = totalenletrascabecera;
/*     */   }
/*     */   
/*     */   public String getEstadoimpcabecera() {
/* 480 */     return this.estadoimpcabecera;
/*     */   }
/*     */   
/*     */   public void setEstadoimpcabecera(String estadoimpcabecera) {
/* 484 */     this.estadoimpcabecera = estadoimpcabecera;
/*     */   }
/*     */   
/*     */   public String getEstadopagocabecera() {
/* 488 */     return this.estadopagocabecera;
/*     */   }
/*     */   
/*     */   public void setEstadopagocabecera(String estadopagocabecera) {
/* 492 */     this.estadopagocabecera = estadopagocabecera;
/*     */   }
/*     */   
/*     */   public Integer getPlazoentregaprofcabecera() {
/* 496 */     return this.plazoentregaprofcabecera;
/*     */   }
/*     */   
/*     */   public void setPlazoentregaprofcabecera(Integer plazoentregaprofcabecera) {
/* 500 */     this.plazoentregaprofcabecera = plazoentregaprofcabecera;
/*     */   }
/*     */   
/*     */   public Integer getIdtipoidsri() {
/* 504 */     return this.idtipoidsri;
/*     */   }
/*     */   
/*     */   public void setIdtipoidsri(Integer idtipoidsri) {
/* 508 */     this.idtipoidsri = idtipoidsri;
/*     */   }
/*     */   
/*     */   public String getEstadocabecera() {
/* 512 */     return this.estadocabecera;
/*     */   }
/*     */   
/*     */   public void setEstadocabecera(String estadocabecera) {
/* 516 */     this.estadocabecera = estadocabecera;
/*     */   }
/*     */   
/*     */   public Integer getIdporcentajeivasri() {
/* 520 */     return this.idporcentajeivasri;
/*     */   }
/*     */   
/*     */   public void setIdporcentajeivasri(Integer idporcentajeivasri) {
/* 524 */     this.idporcentajeivasri = idporcentajeivasri;
/*     */   }
/*     */   
/*     */   public Tipodocumento getIdtipofactura() {
/* 528 */     return this.idtipofactura;
/*     */   }
/*     */   
/*     */   public void setIdtipofactura(Tipodocumento idtipofactura) {
/* 532 */     this.idtipofactura = idtipofactura;
/*     */   }
/*     */   
/*     */   public Formadepago getIdformapgo() {
/* 536 */     return this.idformapgo;
/*     */   }
/*     */   
/*     */   public void setIdformapgo(Formadepago idformapgo) {
/* 540 */     this.idformapgo = idformapgo;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 545 */     int hash = 0;
/* 546 */     hash += (this.idcabeceradocumento != null) ? this.idcabeceradocumento.hashCode() : 0;
/* 547 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 553 */     if (!(object instanceof Cabeceradocumento)) {
/* 554 */       return false;
/*     */     }
/* 556 */     Cabeceradocumento other = (Cabeceradocumento)object;
/* 557 */     if ((this.idcabeceradocumento == null && other.idcabeceradocumento != null) || (this.idcabeceradocumento != null && !this.idcabeceradocumento.equals(other.idcabeceradocumento))) {
/* 558 */       return false;
/*     */     }
/* 560 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 565 */     return "BS.Servicios.Entidades.Cabeceradocumento[ idcabeceradocumento=" + this.idcabeceradocumento + " ]";
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Detallecabecera> getDetallecabeceraCollection() {
/* 570 */     return this.detallecabeceraCollection;
/*     */   }
/*     */   
/*     */   public void setDetallecabeceraCollection(Collection<Detallecabecera> detallecabeceraCollection) {
/* 574 */     this.detallecabeceraCollection = detallecabeceraCollection;
/*     */   }
/*     */   
/*     */   public Integer getIdcomprobante() {
/* 578 */     return this.idcomprobante;
/*     */   }
/*     */   
/*     */   public void setIdcomprobante(Integer idcomprobante) {
/* 582 */     this.idcomprobante = idcomprobante;
/*     */   }
/*     */   
/*     */   public Boolean getProduccion() {
/* 586 */     return this.produccion;
/*     */   }
/*     */   
/*     */   public void setProduccion(Boolean produccion) {
/* 590 */     this.produccion = produccion;
/*     */   }
/*     */   
/*     */   public Cliente getCliente() {
/* 594 */     return this.cliente;
/*     */   }
/*     */   
/*     */   public void setCliente(Cliente cliente) {
/* 598 */     this.cliente = cliente;
/*     */   }
/*     */   
/*     */   public Establecimiento getIdestablecimiento() {
/* 602 */     return this.idestablecimiento;
/*     */   }
/*     */   
/*     */   public void setIdestablecimiento(Establecimiento idestablecimiento) {
/* 606 */     this.idestablecimiento = idestablecimiento;
/*     */   }
/*     */   
/*     */   public Puntoemision getIdpuntoemision() {
/* 610 */     return this.idpuntoemision;
/*     */   }
/*     */   
/*     */   public void setIdpuntoemision(Puntoemision idpuntoemision) {
/* 614 */     this.idpuntoemision = idpuntoemision;
/*     */   }
/*     */   
/*     */   public Estacion getIdestacion() {
/* 618 */     return this.idestacion;
/*     */   }
/*     */   
/*     */   public void setIdestacion(Estacion idestacion) {
/* 622 */     this.idestacion = idestacion;
/*     */   }
/*     */   
/*     */   public String getMotivoBaja() {
/* 626 */     return this.motivoBaja;
/*     */   }
/*     */   
/*     */   public void setMotivoBaja(String motivoBaja) {
/* 630 */     this.motivoBaja = motivoBaja;
/*     */   }
/*     */   
/*     */   public String getNumerointerno() {
/* 634 */     return this.numerointerno;
/*     */   }
/*     */   
/*     */   public void setNumerointerno(String numerointerno) {
/* 638 */     this.numerointerno = numerointerno;
/*     */   }
/*     */   
/*     */   public String getObservacion() {
/* 642 */     return this.observacion;
/*     */   }
/*     */   
/*     */   public void setObservacion(String observacion) {
/* 646 */     this.observacion = Utilidades.quitaCaracteresEspeciales(observacion);
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Cabeceradocumento.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */