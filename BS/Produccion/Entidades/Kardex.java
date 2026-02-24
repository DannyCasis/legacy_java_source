/*     */ package BS.Produccion.Entidades;
/*     */ 
/*     */ import BS.Seguridad.Entidades.Usuario;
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "kardex", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Kardex.findAll", query = "SELECT k FROM Kardex k order by k.idestacion.nombreestacion,k.idvariedad.idespecie.nombrevulgarespece,k.idvariedad.descripcionvariedad"), @NamedQuery(name = "Kardex.findByIdkardex", query = "SELECT k FROM Kardex k WHERE k.idkardex = :idkardex"), @NamedQuery(name = "Kardex.findByIdEstacion", query = "SELECT k FROM Kardex k WHERE k.idestacion.idestacion = :idestacion"), @NamedQuery(name = "Kardex.findByCategoriaVariedad", query = "SELECT k FROM Kardex k WHERE k.idcategoria.idcategoria = :idcategoria and k.idvariedad.idvariedad = :idvariedad"), @NamedQuery(name = "Kardex.findByCategoriaVariedadDetalle", query = "SELECT k FROM Kardex k WHERE k.idcategoria.idcategoria = :idcategoria and k.idvariedad.idvariedad = :idvariedad and k.detalle = :detalle"), @NamedQuery(name = "Kardex.findByCategoriaVariedadDetalleEstacion", query = "SELECT k FROM Kardex k WHERE k.idcategoria.idcategoria = :idcategoria and k.idvariedad.idvariedad = :idvariedad and k.detalle = :detalle and k.idestacion.idestacion = :idestacion"), @NamedQuery(name = "Kardex.findByCategoriaVariedadDetalleEstacionUnidad", query = "SELECT k FROM Kardex k WHERE k.idcategoria.idcategoria = :idcategoria and k.idvariedad.idvariedad = :idvariedad and k.detalle = :detalle and k.idestacion.idestacion = :idestacion and k.idunidad = :idunidad"), @NamedQuery(name = "Kardex.findByVariedadEstacionUnidadConSaldo", query = "SELECT k FROM Kardex k WHERE k.saldo > :valor and k.idvariedad.idvariedad = :idvariedad and k.idunidad = :idunidad and k.idestacion.idestacion = :idestacion"), @NamedQuery(name = "Kardex.findByVariedadEstacionUnidadNoSaldo", query = "SELECT k FROM Kardex k WHERE k.idvariedad.idvariedad = :idvariedad and k.unidad = :unidad and k.idestacion.idestacion = :idestacion"), @NamedQuery(name = "Kardex.findByVariedadEstacionUnidadDetalleConSaldo", query = "SELECT k FROM Kardex k WHERE k.detalle = :detalle and k.saldo > :valor and k.idvariedad.idvariedad = :idvariedad and k.idunidad = :idunidad and k.idestacion.idestacion = :idestacion"), @NamedQuery(name = "Kardex.findByVariedadEstacionUnidadDetalleNoSaldo", query = "SELECT k FROM Kardex k WHERE k.detalle = :detalle and k.idvariedad.idvariedad = :idvariedad and k.idunidad = :idunidad and k.idestacion.idestacion = :idestacion"), @NamedQuery(name = "Kardex.findBySaldoMayorSemillas", query = "SELECT k FROM Kardex k WHERE k.saldo > :valor and k.idvariedad.idespecie.idproyecto.idproyecto=1 order by k.idestacion,k.idvariedad, k.idkardex"), @NamedQuery(name = "Kardex.findByTotalingreso", query = "SELECT k FROM Kardex k WHERE k.totalingreso = :totalingreso"), @NamedQuery(name = "Kardex.findByTotalegreso", query = "SELECT k FROM Kardex k WHERE k.totalegreso = :totalegreso"), @NamedQuery(name = "Kardex.findBySaldoMayor", query = "SELECT k FROM Kardex k WHERE k.saldo > :valor  order by k.idestacion,k.idvariedad, k.idkardex"), @NamedQuery(name = "Kardex.findBySaldoMayorEstacionSubProceso", query = "SELECT k FROM Kardex k WHERE k.saldo > :valor and k.idestacion.idestacion= :idestacion and k.idvariedad.idespecie.idproyecto.idsubproceso= :idsubproceso order by k.idestacion.nombreestacion,k.idvariedad, k.idkardex"), @NamedQuery(name = "Kardex.findBySaldoMayorEstacionEspecie", query = "SELECT k FROM Kardex k WHERE k.saldo > :valor and k.idestacion.idestacion= :idestacion and k.idvariedad.idespecie.idespecie= :idespecie order by k.idestacion.nombreestacion,k.idvariedad, k.idkardex"), @NamedQuery(name = "Kardex.findBySaldoMayorEstacionVariedad", query = "SELECT k FROM Kardex k WHERE k.saldo > :valor and k.idestacion.idestacion= :idestacion and k.idvariedad.idvariedad= :idvariedad order by k.idestacion.nombreestacion,k.idvariedad, k.idkardex"), @NamedQuery(name = "Kardex.findBySaldoMayorEstacionDetalle", query = "SELECT k FROM Kardex k WHERE k.saldo > :valor and k.idestacion.idestacion= :idestacion and k.detalle= :detalle order by k.idestacion.nombreestacion,k.idvariedad, k.idkardex"), @NamedQuery(name = "Kardex.findBySaldoMayorEstacionVarDetalle", query = "SELECT k FROM Kardex k WHERE k.saldo > :valor and k.idestacion.idestacion= :idestacion and k.detalle= :detalle and k.idvariedad.idvariedad= :idvariedad order by k.idestacion.nombreestacion,k.idvariedad, k.idkardex"), @NamedQuery(name = "Kardex.findBySaldoMayorEstacionEspDetalle", query = "SELECT k FROM Kardex k WHERE k.saldo > :valor and k.idestacion.idestacion= :idestacion and k.detalle= :detalle and k.idvariedad.idespecie.idespecie= :idespecie order by k.idestacion.nombreestacion,k.idvariedad, k.idkardex"), @NamedQuery(name = "Kardex.findBySaldo", query = "SELECT k FROM Kardex k WHERE k.saldo = :saldo"), @NamedQuery(name = "Kardex.findByEstadokardex", query = "SELECT k FROM Kardex k WHERE k.estadokardex = :estadokardex")})
/*     */ public class Kardex
/*     */   implements Serializable
/*     */ {
/*     */   @JoinColumn(name = "idestacion", referencedColumnName = "idestacion")
/*     */   @ManyToOne
/*     */   private Estacion idestacion;
/*     */   @Size(max = 500)
/*     */   @Column(name = "detalle")
/*     */   private String detalle;
/*     */   @JoinColumn(name = "idcategoria", referencedColumnName = "idcategoria")
/*     */   @ManyToOne
/*     */   private Categoria idcategoria;
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idkardex")
/*     */   private Integer idkardex;
/*     */   @Column(name = "totalingreso")
/*     */   private BigDecimal totalingreso;
/*     */   @Column(name = "totalegreso")
/*     */   private BigDecimal totalegreso;
/*     */   @Column(name = "saldo")
/*     */   private BigDecimal saldo;
/*     */   @Size(max = 20)
/*     */   @Column(name = "estadokardex")
/*     */   private String estadokardex;
/*     */   @Column(name = "esinsumo")
/*     */   private Boolean esinsumo;
/*     */   @Size(max = 50)
/*     */   @Column(name = "unidad")
/*     */   private String unidad;
/*     */   @Column(name = "utilizado")
/*     */   private Boolean utilizado;
/*     */   @Column(name = "idusuario")
/*     */   private Integer idusuario;
/*     */   @Column(name = "idlibrocampo")
/*     */   private Integer idlibrocampo;
/*     */   @Column(name = "idunidad")
/*     */   private Integer idunidad;
/*     */   @JoinColumn(name = "idvariedad", referencedColumnName = "idvariedad")
/*     */   @ManyToOne
/*     */   private Variedad idvariedad;
/*     */   @JoinColumn(name = "idbodega", referencedColumnName = "idbodega")
/*     */   @ManyToOne
/*     */   private Bodega idbodega;
/*     */   @OneToMany(mappedBy = "idkardex")
/*     */   private Collection<Detallekardex> detallekardexCollection;
/*     */   @Transient
/*     */   private BigDecimal costo;
/*     */   @Transient
/*     */   private Usuario usuario;
/*     */   @Transient
/*     */   private Librodecampo librodecampo;
/*     */   @Transient
/*     */   private String proceso;
/*     */   
/*     */   public Kardex() {}
/*     */   
/*     */   public Kardex(Integer idkardex) {
/* 140 */     this.idkardex = idkardex;
/*     */   }
/*     */   
/*     */   public Integer getIdkardex() {
/* 144 */     return this.idkardex;
/*     */   }
/*     */   
/*     */   public void setIdkardex(Integer idkardex) {
/* 148 */     this.idkardex = idkardex;
/*     */   }
/*     */   
/*     */   public BigDecimal getTotalingreso() {
/* 152 */     return this.totalingreso;
/*     */   }
/*     */   
/*     */   public void setTotalingreso(BigDecimal totalingreso) {
/* 156 */     this.totalingreso = totalingreso;
/*     */   }
/*     */   
/*     */   public BigDecimal getTotalegreso() {
/* 160 */     return this.totalegreso;
/*     */   }
/*     */   
/*     */   public void setTotalegreso(BigDecimal totalegreso) {
/* 164 */     this.totalegreso = totalegreso;
/*     */   }
/*     */   
/*     */   public BigDecimal getSaldo() {
/* 168 */     return this.saldo;
/*     */   }
/*     */   
/*     */   public void setSaldo(BigDecimal saldo) {
/* 172 */     this.saldo = saldo;
/*     */   }
/*     */   
/*     */   public String getEstadokardex() {
/* 176 */     return this.estadokardex;
/*     */   }
/*     */   
/*     */   public void setEstadokardex(String estadokardex) {
/* 180 */     this.estadokardex = estadokardex;
/*     */   }
/*     */   
/*     */   public Variedad getIdvariedad() {
/* 184 */     return this.idvariedad;
/*     */   }
/*     */   
/*     */   public void setIdvariedad(Variedad idvariedad) {
/* 188 */     this.idvariedad = idvariedad;
/*     */   }
/*     */   
/*     */   public Bodega getIdbodega() {
/* 192 */     return this.idbodega;
/*     */   }
/*     */   
/*     */   public void setIdbodega(Bodega idbodega) {
/* 196 */     this.idbodega = idbodega;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Detallekardex> getDetallekardexCollection() {
/* 201 */     return this.detallekardexCollection;
/*     */   }
/*     */   
/*     */   public void setDetallekardexCollection(Collection<Detallekardex> detallekardexCollection) {
/* 205 */     this.detallekardexCollection = detallekardexCollection;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 210 */     int hash = 0;
/* 211 */     hash += (this.idkardex != null) ? this.idkardex.hashCode() : 0;
/* 212 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 218 */     if (!(object instanceof Kardex)) {
/* 219 */       return false;
/*     */     }
/* 221 */     Kardex other = (Kardex)object;
/* 222 */     if ((this.idkardex == null && other.idkardex != null) || (this.idkardex != null && !this.idkardex.equals(other.idkardex))) {
/* 223 */       return false;
/*     */     }
/* 225 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 230 */     return "BS.Produccion.Entidades.Kardex[ idkardex=" + this.idkardex + " ]";
/*     */   }
/*     */   
/*     */   public Categoria getIdcategoria() {
/* 234 */     return this.idcategoria;
/*     */   }
/*     */   
/*     */   public void setIdcategoria(Categoria idcategoria) {
/* 238 */     this.idcategoria = idcategoria;
/*     */   }
/*     */   
/*     */   public String getDetalle() {
/* 242 */     return this.detalle;
/*     */   }
/*     */   
/*     */   public void setDetalle(String detalle) {
/* 246 */     this.detalle = detalle;
/*     */   }
/*     */   
/*     */   public Estacion getIdestacion() {
/* 250 */     return this.idestacion;
/*     */   }
/*     */   
/*     */   public void setIdestacion(Estacion idestacion) {
/* 254 */     this.idestacion = idestacion;
/*     */   }
/*     */   
/*     */   public BigDecimal getCosto() {
/* 258 */     return this.costo;
/*     */   }
/*     */   
/*     */   public void setCosto(BigDecimal costo) {
/* 262 */     this.costo = costo;
/*     */   }
/*     */   
/*     */   public Boolean getEsinsumo() {
/* 266 */     return this.esinsumo;
/*     */   }
/*     */   
/*     */   public void setEsinsumo(Boolean esinsumo) {
/* 270 */     this.esinsumo = esinsumo;
/*     */   }
/*     */   
/*     */   public String getUnidad() {
/* 274 */     return this.unidad;
/*     */   }
/*     */   
/*     */   public void setUnidad(String unidad) {
/* 278 */     this.unidad = unidad;
/*     */   }
/*     */   
/*     */   public Boolean getUtilizado() {
/* 282 */     return this.utilizado;
/*     */   }
/*     */   
/*     */   public void setUtilizado(Boolean utilizado) {
/* 286 */     this.utilizado = utilizado;
/*     */   }
/*     */   
/*     */   public Integer getIdusuario() {
/* 290 */     return this.idusuario;
/*     */   }
/*     */   
/*     */   public void setIdusuario(Integer idusuario) {
/* 294 */     this.idusuario = idusuario;
/*     */   }
/*     */   
/*     */   public Usuario getUsuario() {
/* 298 */     return this.usuario;
/*     */   }
/*     */   
/*     */   public void setUsuario(Usuario usuario) {
/* 302 */     this.usuario = usuario;
/*     */   }
/*     */   
/*     */   public Integer getIdlibrocampo() {
/* 306 */     return this.idlibrocampo;
/*     */   }
/*     */   
/*     */   public void setIdlibrocampo(Integer idlibrocampo) {
/* 310 */     this.idlibrocampo = idlibrocampo;
/*     */   }
/*     */   
/*     */   public Librodecampo getLibrodecampo() {
/* 314 */     return this.librodecampo;
/*     */   }
/*     */   
/*     */   public void setLibrodecampo(Librodecampo librodecampo) {
/* 318 */     this.librodecampo = librodecampo;
/*     */   }
/*     */   
/*     */   public String getProceso() {
/* 322 */     return this.proceso;
/*     */   }
/*     */   
/*     */   public void setProceso(String proceso) {
/* 326 */     if (this.idvariedad != null && this.idvariedad.getIdespecie() != null && this.idvariedad.getIdespecie().getIdproyecto() != null && this.idvariedad
/* 327 */       .getIdespecie().getIdproyecto().getIdproyecto() != null) {
/* 328 */       this.proceso = "SEMILLAS";
/* 329 */       if (this.idvariedad.getIdespecie().getIdproyecto().getIdproyecto().intValue() != 1) {
/* 330 */         this.proceso = "NOSEMILLAS";
/*     */       }
/*     */     } 
/* 333 */     this.proceso = proceso;
/*     */   }
/*     */   
/*     */   public Integer getIdunidad() {
/* 337 */     return this.idunidad;
/*     */   }
/*     */   
/*     */   public void setIdunidad(Integer idunidad) {
/* 341 */     this.idunidad = idunidad;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Kardex.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */