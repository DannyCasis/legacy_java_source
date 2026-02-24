/*     */ package BS.Bpmn.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import BS.Produccion.Entidades.Controlvarespecies;
/*     */ import BS.Produccion.Entidades.Insumo;
/*     */ import BS.Seguridad.Entidades.Usuario;
/*     */ import java.io.Serializable;
/*     */ import java.math.BigDecimal;
/*     */ import java.math.BigInteger;
/*     */ import java.math.RoundingMode;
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
/*     */ import javax.persistence.Table;
/*     */ import javax.persistence.Temporal;
/*     */ import javax.persistence.TemporalType;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "controlvariable", schema = "bpmn")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Controlvariable.findAll", query = "SELECT c FROM Controlvariable c"), @NamedQuery(name = "Controlvariable.findByIdcontrolvariable", query = "SELECT c FROM Controlvariable c WHERE c.idcontrolvariable = :idcontrolvariable"), @NamedQuery(name = "Controlvariable.findByIdControlProd", query = "SELECT c FROM Controlvariable c WHERE c.idcontrol.idcontrol = :idcontrol order by c.idvariable.idproducto.orden"), @NamedQuery(name = "Controlvariable.findByIdControlProdOrderFecha", query = "SELECT c FROM Controlvariable c WHERE c.idcontrol.idcontrol = :idcontrol order by c.fechainicio"), @NamedQuery(name = "Controlvariable.findByIdVariable", query = "SELECT c FROM Controlvariable c WHERE c.idvariable.idvariable = :idvariable order by c.idcontrolvariable desc"), @NamedQuery(name = "Controlvariable.findByFechainicio", query = "SELECT c FROM Controlvariable c WHERE c.fechainicio = :fechainicio"), @NamedQuery(name = "Controlvariable.findByFechacumplimiento", query = "SELECT c FROM Controlvariable c WHERE c.fechacumplimiento = :fechacumplimiento"), @NamedQuery(name = "Controlvariable.findByObservacion", query = "SELECT c FROM Controlvariable c WHERE c.observacion = :observacion"), @NamedQuery(name = "Controlvariable.findByEstado", query = "SELECT c FROM Controlvariable c WHERE c.estado = :estado")})
/*     */ public class Controlvariable
/*     */   implements Serializable
/*     */ {
/*     */   @Column(name = "idestacion")
/*     */   private BigInteger idestacion;
/*     */   @Size(max = 1000)
/*     */   @Column(name = "cantidad")
/*     */   private String cantidad;
/*     */   @Size(max = 1000)
/*     */   @Column(name = "descripcion")
/*     */   private String descripcion;
/*     */   @Column(name = "totalvariable")
/*     */   private BigDecimal totalvariable;
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idcontrolvariable")
/*     */   private Long idcontrolvariable;
/*     */   @Column(name = "fechainicio")
/*     */   @Temporal(TemporalType.TIMESTAMP)
/*     */   private Date fechainicio;
/*     */   @Column(name = "fechacumplimiento")
/*     */   @Temporal(TemporalType.TIMESTAMP)
/*     */   private Date fechacumplimiento;
/*     */   @Size(max = 100)
/*     */   @Column(name = "observacion")
/*     */   private String observacion;
/*     */   @Size(max = 20)
/*     */   @Column(name = "estado")
/*     */   private String estado;
/*     */   @Size(max = 100)
/*     */   @Column(name = "unidad")
/*     */   private String unidad;
/*     */   @Column(name = "idinsumo")
/*     */   private Integer idinsumo;
/*     */   @Column(name = "idkardex")
/*     */   private Integer idkardex;
/*     */   @Column(name = "android")
/*     */   private Boolean android;
/*     */   @Column(name = "multiplicasup")
/*     */   private Boolean multiplicasup;
/*     */   @Column(name = "superficie")
/*     */   private BigDecimal superficie;
/*     */   @Column(name = "idunidad")
/*     */   private Integer idunidad;
/*     */   @Size(max = 5000)
/*     */   @Column(name = "dirfoto")
/*     */   private String dirfoto;
/*     */   @Size(max = 500)
/*     */   @Column(name = "nombrefoto")
/*     */   private String nombrefoto;
/*     */   @Column(name = "enstock")
/*     */   private Boolean enstock;
/*     */   @Column(name = "mailenviado")
/*     */   private Boolean mailenviado;
/*     */   @JoinColumn(name = "idvariable", referencedColumnName = "idvariable")
/*     */   @ManyToOne
/*     */   private Variablesproducto idvariable;
/*     */   @JoinColumn(name = "idcontrol", referencedColumnName = "idcontrol")
/*     */   @ManyToOne
/*     */   private Controlproducto idcontrol;
/*     */   @JoinColumn(name = "idusuario", referencedColumnName = "id")
/*     */   @ManyToOne
/*     */   private Usuario idusuario;
/*     */   @Transient
/*     */   private double costo;
/*     */   @Transient
/*     */   private Controlvarespecies controlvarespecies;
/*     */   @Transient
/*     */   private Boolean ingresaHoy;
/*     */   @Transient
/*     */   private String especiesS;
/*     */   @Transient
/*     */   private String variedadeS;
/*     */   @Transient
/*     */   private String tiposCosechaS;
/*     */   @Transient
/*     */   private Boolean tieneKardex;
/*     */   @Transient
/*     */   private Insumo insumo;
/*     */   
/*     */   public Controlvariable() {}
/*     */   
/*     */   public Controlvariable(Long idcontrolvariable) {
/* 149 */     this.idcontrolvariable = idcontrolvariable;
/*     */   }
/*     */   
/*     */   public Long getIdcontrolvariable() {
/* 153 */     return this.idcontrolvariable;
/*     */   }
/*     */   
/*     */   public void setIdcontrolvariable(Long idcontrolvariable) {
/* 157 */     this.idcontrolvariable = idcontrolvariable;
/*     */   }
/*     */   
/*     */   public Date getFechainicio() {
/* 161 */     return this.fechainicio;
/*     */   }
/*     */   
/*     */   public void setFechainicio(Date fechainicio) {
/* 165 */     this.fechainicio = fechainicio;
/*     */   }
/*     */   
/*     */   public Date getFechacumplimiento() {
/* 169 */     return this.fechacumplimiento;
/*     */   }
/*     */   
/*     */   public void setFechacumplimiento(Date fechacumplimiento) {
/* 173 */     this.fechacumplimiento = fechacumplimiento;
/*     */   }
/*     */   
/*     */   public String getObservacion() {
/* 177 */     return this.observacion;
/*     */   }
/*     */   
/*     */   public void setObservacion(String observacion) {
/* 181 */     this.observacion = Utilidades.quitaCaracteresEspecialesSinMayusculas(observacion);
/*     */   }
/*     */   
/*     */   public String getEstado() {
/* 185 */     return this.estado;
/*     */   }
/*     */   
/*     */   public void setEstado(String estado) {
/* 189 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public Variablesproducto getIdvariable() {
/* 193 */     return this.idvariable;
/*     */   }
/*     */   
/*     */   public void setIdvariable(Variablesproducto idvariable) {
/* 197 */     this.idvariable = idvariable;
/*     */   }
/*     */   
/*     */   public Controlproducto getIdcontrol() {
/* 201 */     return this.idcontrol;
/*     */   }
/*     */   
/*     */   public void setIdcontrol(Controlproducto idcontrol) {
/* 205 */     this.idcontrol = idcontrol;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 210 */     int hash = 0;
/* 211 */     hash += (this.idcontrolvariable != null) ? this.idcontrolvariable.hashCode() : 0;
/* 212 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 218 */     if (!(object instanceof Controlvariable)) {
/* 219 */       return false;
/*     */     }
/* 221 */     Controlvariable other = (Controlvariable)object;
/* 222 */     if ((this.idcontrolvariable == null && other.idcontrolvariable != null) || (this.idcontrolvariable != null && !this.idcontrolvariable.equals(other.idcontrolvariable))) {
/* 223 */       return false;
/*     */     }
/* 225 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 230 */     return "BS.Bpmn.Entidades.Controlvariable[ idcontrolvariable=" + this.idcontrolvariable + " ]";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getCantidad() {
/* 237 */     return this.cantidad;
/*     */   }
/*     */   
/*     */   public String getCantidadS() {
/* 241 */     if (this.cantidad != null) {
/* 242 */       this.cantidad = Utilidades.verificarDecimalRev(this.cantidad);
/*     */     }
/* 244 */     return this.cantidad;
/*     */   }
/*     */   
/*     */   public void setCantidad(String cantidad) {
/* 248 */     this.cantidad = cantidad;
/*     */   }
/*     */   
/*     */   public String getDescripcion() {
/* 252 */     return this.descripcion;
/*     */   }
/*     */   
/*     */   public void setDescripcion(String descripcion) {
/* 256 */     this.descripcion = Utilidades.quitaCaracteresEspeciales(descripcion);
/*     */   }
/*     */   
/*     */   public BigDecimal getTotalvariable() {
/* 260 */     return this.totalvariable;
/*     */   }
/*     */   
/*     */   public void setTotalvariable(BigDecimal totalvariable) {
/* 264 */     this.totalvariable = totalvariable;
/*     */   }
/*     */   
/*     */   public BigInteger getIdestacion() {
/* 268 */     return this.idestacion;
/*     */   }
/*     */   
/*     */   public void setIdestacion(BigInteger idestacion) {
/* 272 */     this.idestacion = idestacion;
/*     */   }
/*     */   
/*     */   public double getCosto() {
/* 276 */     if (this.costo != 0.0D) {
/* 277 */       BigDecimal costoB = BigDecimal.valueOf(this.costo);
/* 278 */       costoB = costoB.setScale(2, RoundingMode.HALF_UP);
/* 279 */       this.costo = costoB.doubleValue();
/*     */     } 
/* 281 */     return this.costo;
/*     */   }
/*     */   
/*     */   public void setCosto(double costo) {
/* 285 */     this.costo = costo;
/*     */   }
/*     */   
/*     */   public Controlvarespecies getControlvarespecies() {
/* 289 */     return this.controlvarespecies;
/*     */   }
/*     */   
/*     */   public void setControlvarespecies(Controlvarespecies controlvarespecies) {
/* 293 */     this.controlvarespecies = controlvarespecies;
/*     */   }
/*     */   
/*     */   public Boolean getIngresaHoy() {
/* 297 */     return this.ingresaHoy;
/*     */   }
/*     */   
/*     */   public void setIngresaHoy(Boolean ingresaHoy) {
/* 301 */     this.ingresaHoy = ingresaHoy;
/*     */   }
/*     */   
/*     */   public Usuario getIdusuario() {
/* 305 */     return this.idusuario;
/*     */   }
/*     */   
/*     */   public void setIdusuario(Usuario idusuario) {
/* 309 */     this.idusuario = idusuario;
/*     */   }
/*     */   
/*     */   public String getUnidad() {
/* 313 */     return this.unidad;
/*     */   }
/*     */   
/*     */   public void setUnidad(String unidad) {
/* 317 */     this.unidad = unidad;
/*     */   }
/*     */   
/*     */   public Integer getIdinsumo() {
/* 321 */     return this.idinsumo;
/*     */   }
/*     */   
/*     */   public void setIdinsumo(Integer idinsumo) {
/* 325 */     this.idinsumo = idinsumo;
/*     */   }
/*     */   
/*     */   public Integer getIdkardex() {
/* 329 */     return this.idkardex;
/*     */   }
/*     */   
/*     */   public void setIdkardex(Integer idkardex) {
/* 333 */     this.idkardex = idkardex;
/*     */   }
/*     */   
/*     */   public Boolean isAndroid() {
/* 337 */     return this.android;
/*     */   }
/*     */   
/*     */   public void setAndroid(Boolean android) {
/* 341 */     this.android = android;
/*     */   }
/*     */   
/*     */   public Boolean getMultiplicasup() {
/* 345 */     return this.multiplicasup;
/*     */   }
/*     */   
/*     */   public void setMultiplicasup(Boolean multiplicasup) {
/* 349 */     this.multiplicasup = multiplicasup;
/*     */   }
/*     */   
/*     */   public BigDecimal getSuperficie() {
/* 353 */     if (this.superficie != null) {
/* 354 */       this.superficie = this.superficie.setScale(2, RoundingMode.HALF_UP);
/*     */     }
/* 356 */     return this.superficie;
/*     */   }
/*     */   
/*     */   public void setSuperficie(BigDecimal superficie) {
/* 360 */     this.superficie = superficie;
/*     */   }
/*     */   
/*     */   public String getDirfoto() {
/* 364 */     return this.dirfoto;
/*     */   }
/*     */   
/*     */   public void setDirfoto(String dirfoto) {
/* 368 */     this.dirfoto = dirfoto;
/*     */   }
/*     */   
/*     */   public String getNombrefoto() {
/* 372 */     return this.nombrefoto;
/*     */   }
/*     */   
/*     */   public void setNombrefoto(String nombrefoto) {
/* 376 */     this.nombrefoto = nombrefoto;
/*     */   }
/*     */   
/*     */   public String getEspeciesS() {
/* 380 */     return this.especiesS;
/*     */   }
/*     */   
/*     */   public void setEspeciesS(String especiesS) {
/* 384 */     this.especiesS = especiesS;
/*     */   }
/*     */   
/*     */   public String getVariedadeS() {
/* 388 */     return this.variedadeS;
/*     */   }
/*     */   
/*     */   public void setVariedadeS(String variedadeS) {
/* 392 */     this.variedadeS = variedadeS;
/*     */   }
/*     */   
/*     */   public String getTiposCosechaS() {
/* 396 */     return this.tiposCosechaS;
/*     */   }
/*     */   
/*     */   public void setTiposCosechaS(String tiposCosechaS) {
/* 400 */     this.tiposCosechaS = tiposCosechaS;
/*     */   }
/*     */   
/*     */   public Boolean getEnstock() {
/* 404 */     return this.enstock;
/*     */   }
/*     */   
/*     */   public void setEnstock(Boolean enstock) {
/* 408 */     this.enstock = enstock;
/*     */   }
/*     */   
/*     */   public Integer getIdunidad() {
/* 412 */     return this.idunidad;
/*     */   }
/*     */   
/*     */   public void setIdunidad(Integer idunidad) {
/* 416 */     this.idunidad = idunidad;
/*     */   }
/*     */   
/*     */   public Boolean getTieneKardex() {
/* 420 */     return this.tieneKardex;
/*     */   }
/*     */   
/*     */   public void setTieneKardex(Boolean tieneKardex) {
/* 424 */     this.tieneKardex = tieneKardex;
/*     */   }
/*     */   
/*     */   public Boolean getMailenviado() {
/* 428 */     return this.mailenviado;
/*     */   }
/*     */   
/*     */   public void setMailenviado(Boolean mailenviado) {
/* 432 */     this.mailenviado = mailenviado;
/*     */   }
/*     */   
/*     */   public Insumo getInsumo() {
/* 436 */     return this.insumo;
/*     */   }
/*     */   
/*     */   public void setInsumo(Insumo insumo) {
/* 440 */     this.insumo = insumo;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Entidades\Controlvariable.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */