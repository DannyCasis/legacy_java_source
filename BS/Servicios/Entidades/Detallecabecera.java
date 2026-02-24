/*     */ package BS.Servicios.Entidades;
/*     */ 
/*     */ import BS.Produccion.Entidades.Kardex;
/*     */ import java.io.Serializable;
/*     */ import java.math.BigDecimal;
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
/*     */ import javax.persistence.Table;
/*     */ import javax.persistence.Transient;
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "detallecabecera", schema = "servicios")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Detallecabecera.findAll", query = "SELECT d FROM Detallecabecera d"), @NamedQuery(name = "Detallecabecera.findByIddetallecabecera", query = "SELECT d FROM Detallecabecera d WHERE d.iddetallecabecera = :iddetallecabecera"), @NamedQuery(name = "Detallecabecera.findByIdcabecera", query = "SELECT d FROM Detallecabecera d WHERE d.idcabeceradocumento.idcabeceradocumento = :idcabecera"), @NamedQuery(name = "Detallecabecera.findByCantidaddetallecabecera", query = "SELECT d FROM Detallecabecera d WHERE d.cantidaddetallecabecera = :cantidaddetallecabecera"), @NamedQuery(name = "Detallecabecera.findByBasegravadadetallecabecera", query = "SELECT d FROM Detallecabecera d WHERE d.basegravadadetallecabecera = :basegravadadetallecabecera"), @NamedQuery(name = "Detallecabecera.findByBasenoobjetodetallecabecera", query = "SELECT d FROM Detallecabecera d WHERE d.basenoobjetodetallecabecera = :basenoobjetodetallecabecera"), @NamedQuery(name = "Detallecabecera.findByBasecerodetallecabecera", query = "SELECT d FROM Detallecabecera d WHERE d.basecerodetallecabecera = :basecerodetallecabecera"), @NamedQuery(name = "Detallecabecera.findByValorunitariodetallecabecera", query = "SELECT d FROM Detallecabecera d WHERE d.valorunitariodetallecabecera = :valorunitariodetallecabecera"), @NamedQuery(name = "Detallecabecera.findByValortotaldetallecabecera", query = "SELECT d FROM Detallecabecera d WHERE d.valortotaldetallecabecera = :valortotaldetallecabecera"), @NamedQuery(name = "Detallecabecera.findByTipoimpuestodetallecabecera", query = "SELECT d FROM Detallecabecera d WHERE d.tipoimpuestodetallecabecera = :tipoimpuestodetallecabecera"), @NamedQuery(name = "Detallecabecera.findByEstadoivadetallecabecera", query = "SELECT d FROM Detallecabecera d WHERE d.estadoivadetallecabecera = :estadoivadetallecabecera"), @NamedQuery(name = "Detallecabecera.findByEstadodetallecabecera", query = "SELECT d FROM Detallecabecera d WHERE d.estadodetallecabecera = :estadodetallecabecera")})
/*     */ public class Detallecabecera
/*     */   implements Serializable
/*     */ {
/*     */   @Size(max = 500)
/*     */   @Column(name = "descripcion")
/*     */   private String descripcion;
/*     */   @Column(name = "idunidad")
/*     */   private Integer idunidad;
/*     */   @Column(name = "idcategoria")
/*     */   private Integer idcategoria;
/*     */   @Column(name = "idvariedad")
/*     */   private Integer idvariedad;
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "iddetallecabecera")
/*     */   private Integer iddetallecabecera;
/*     */   @Column(name = "cantidaddetallecabecera")
/*     */   private BigDecimal cantidaddetallecabecera;
/*     */   @Column(name = "basegravadadetallecabecera")
/*     */   private BigDecimal basegravadadetallecabecera;
/*     */   @Column(name = "basenoobjetodetallecabecera")
/*     */   private BigDecimal basenoobjetodetallecabecera;
/*     */   @Column(name = "basecerodetallecabecera")
/*     */   private BigDecimal basecerodetallecabecera;
/*     */   @Column(name = "valorunitariodetallecabecera")
/*     */   private BigDecimal valorunitariodetallecabecera;
/*     */   @Column(name = "valortotaldetallecabecera")
/*     */   private BigDecimal valortotaldetallecabecera;
/*     */   @Size(max = 2)
/*     */   @Column(name = "tipoimpuestodetallecabecera")
/*     */   private String tipoimpuestodetallecabecera;
/*     */   @Size(max = 1)
/*     */   @Column(name = "estadoivadetallecabecera")
/*     */   private String estadoivadetallecabecera;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadodetallecabecera")
/*     */   private String estadodetallecabecera;
/*     */   @Column(name = "kardex")
/*     */   private Boolean kardex;
/*     */   @JoinColumn(name = "idcabeceradocumento", referencedColumnName = "idcabeceradocumento")
/*     */   @ManyToOne
/*     */   private Cabeceradocumento idcabeceradocumento;
/*     */   @JoinColumn(name = "idanalisis", referencedColumnName = "idanalisis")
/*     */   @ManyToOne
/*     */   private Analisis idanalisis;
/*     */   @JoinColumn(name = "idkardex", referencedColumnName = "idkardex")
/*     */   @ManyToOne
/*     */   private Kardex idkardex;
/*     */   @Transient
/*     */   private String proceso;
/*     */   @Transient
/*     */   private BigDecimal porcentaje;
/*     */   
/*     */   public Detallecabecera() {}
/*     */   
/*     */   public Detallecabecera(Integer iddetallecabecera) {
/* 108 */     this.iddetallecabecera = iddetallecabecera;
/*     */   }
/*     */   
/*     */   public Integer getIddetallecabecera() {
/* 112 */     return this.iddetallecabecera;
/*     */   }
/*     */   
/*     */   public void setIddetallecabecera(Integer iddetallecabecera) {
/* 116 */     this.iddetallecabecera = iddetallecabecera;
/*     */   }
/*     */   
/*     */   public BigDecimal getCantidaddetallecabecera() {
/* 120 */     return this.cantidaddetallecabecera;
/*     */   }
/*     */   
/*     */   public void setCantidaddetallecabecera(BigDecimal cantidaddetallecabecera) {
/* 124 */     this.cantidaddetallecabecera = cantidaddetallecabecera;
/*     */   }
/*     */   
/*     */   public BigDecimal getBasegravadadetallecabecera() {
/* 128 */     return this.basegravadadetallecabecera;
/*     */   }
/*     */   
/*     */   public void setBasegravadadetallecabecera(BigDecimal basegravadadetallecabecera) {
/* 132 */     this.basegravadadetallecabecera = basegravadadetallecabecera;
/*     */   }
/*     */   
/*     */   public BigDecimal getBasenoobjetodetallecabecera() {
/* 136 */     return this.basenoobjetodetallecabecera;
/*     */   }
/*     */   
/*     */   public void setBasenoobjetodetallecabecera(BigDecimal basenoobjetodetallecabecera) {
/* 140 */     this.basenoobjetodetallecabecera = basenoobjetodetallecabecera;
/*     */   }
/*     */   
/*     */   public BigDecimal getBasecerodetallecabecera() {
/* 144 */     return this.basecerodetallecabecera;
/*     */   }
/*     */   
/*     */   public void setBasecerodetallecabecera(BigDecimal basecerodetallecabecera) {
/* 148 */     this.basecerodetallecabecera = basecerodetallecabecera;
/*     */   }
/*     */   
/*     */   public BigDecimal getValorunitariodetallecabecera() {
/* 152 */     return this.valorunitariodetallecabecera;
/*     */   }
/*     */   
/*     */   public void setValorunitariodetallecabecera(BigDecimal valorunitariodetallecabecera) {
/* 156 */     this.valorunitariodetallecabecera = valorunitariodetallecabecera;
/*     */   }
/*     */   
/*     */   public BigDecimal getValortotaldetallecabecera() {
/* 160 */     return this.valortotaldetallecabecera;
/*     */   }
/*     */   
/*     */   public void setValortotaldetallecabecera(BigDecimal valortotaldetallecabecera) {
/* 164 */     this.valortotaldetallecabecera = valortotaldetallecabecera;
/*     */   }
/*     */   
/*     */   public String getTipoimpuestodetallecabecera() {
/* 168 */     return this.tipoimpuestodetallecabecera;
/*     */   }
/*     */   
/*     */   public void setTipoimpuestodetallecabecera(String tipoimpuestodetallecabecera) {
/* 172 */     this.tipoimpuestodetallecabecera = tipoimpuestodetallecabecera;
/*     */   }
/*     */   
/*     */   public String getEstadoivadetallecabecera() {
/* 176 */     return this.estadoivadetallecabecera;
/*     */   }
/*     */   
/*     */   public void setEstadoivadetallecabecera(String estadoivadetallecabecera) {
/* 180 */     this.estadoivadetallecabecera = estadoivadetallecabecera;
/*     */   }
/*     */   
/*     */   public String getEstadodetallecabecera() {
/* 184 */     return this.estadodetallecabecera;
/*     */   }
/*     */   
/*     */   public void setEstadodetallecabecera(String estadodetallecabecera) {
/* 188 */     this.estadodetallecabecera = estadodetallecabecera;
/*     */   }
/*     */   
/*     */   public Cabeceradocumento getIdcabeceradocumento() {
/* 192 */     return this.idcabeceradocumento;
/*     */   }
/*     */   
/*     */   public void setIdcabeceradocumento(Cabeceradocumento idcabeceradocumento) {
/* 196 */     this.idcabeceradocumento = idcabeceradocumento;
/*     */   }
/*     */   
/*     */   public Analisis getIdanalisis() {
/* 200 */     return this.idanalisis;
/*     */   }
/*     */   
/*     */   public void setIdanalisis(Analisis idanalisis) {
/* 204 */     this.idanalisis = idanalisis;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 209 */     int hash = 0;
/* 210 */     hash += (this.iddetallecabecera != null) ? this.iddetallecabecera.hashCode() : 0;
/* 211 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 217 */     if (!(object instanceof Detallecabecera)) {
/* 218 */       return false;
/*     */     }
/* 220 */     Detallecabecera other = (Detallecabecera)object;
/* 221 */     if ((this.iddetallecabecera == null && other.iddetallecabecera != null) || (this.iddetallecabecera != null && !this.iddetallecabecera.equals(other.iddetallecabecera))) {
/* 222 */       return false;
/*     */     }
/* 224 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 229 */     return "BS.Servicios.Entidades.Detallecabecera[ iddetallecabecera=" + this.iddetallecabecera + " ]";
/*     */   }
/*     */   
/*     */   public Integer getIdvariedad() {
/* 233 */     return this.idvariedad;
/*     */   }
/*     */   
/*     */   public void setIdvariedad(Integer idvariedad) {
/* 237 */     this.idvariedad = idvariedad;
/*     */   }
/*     */   
/*     */   public Integer getIdcategoria() {
/* 241 */     return this.idcategoria;
/*     */   }
/*     */   
/*     */   public void setIdcategoria(Integer idcategoria) {
/* 245 */     this.idcategoria = idcategoria;
/*     */   }
/*     */   
/*     */   public Integer getIdunidad() {
/* 249 */     return this.idunidad;
/*     */   }
/*     */   
/*     */   public void setIdunidad(Integer idunidad) {
/* 253 */     this.idunidad = idunidad;
/*     */   }
/*     */   
/*     */   public String getDescripcion() {
/* 257 */     return this.descripcion;
/*     */   }
/*     */   
/*     */   public void setDescripcion(String descripcion) {
/* 261 */     this.descripcion = descripcion;
/*     */   }
/*     */   
/*     */   public Boolean getKardex() {
/* 265 */     return this.kardex;
/*     */   }
/*     */   
/*     */   public void setKardex(Boolean kardex) {
/* 269 */     this.kardex = kardex;
/*     */   }
/*     */   
/*     */   public Kardex getIdkardex() {
/* 273 */     return this.idkardex;
/*     */   }
/*     */   
/*     */   public void setIdkardex(Kardex idkardex) {
/* 277 */     this.idkardex = idkardex;
/*     */   }
/*     */   
/*     */   public String getProceso() {
/* 281 */     return this.proceso;
/*     */   }
/*     */   
/*     */   public void setProceso(String proceso) {
/* 285 */     this.proceso = proceso;
/*     */   }
/*     */   
/*     */   public BigDecimal getPorcentaje() {
/* 289 */     return this.porcentaje;
/*     */   }
/*     */   
/*     */   public void setPorcentaje(BigDecimal porcentaje) {
/* 293 */     this.porcentaje = porcentaje;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Detallecabecera.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */