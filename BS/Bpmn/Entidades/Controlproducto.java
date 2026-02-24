/*     */ package BS.Bpmn.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import java.io.Serializable;
/*     */ import java.util.Collection;
/*     */ import java.util.Date;
/*     */ import java.util.List;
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "controlproducto", schema = "bpmn")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Controlproducto.findAll", query = "SELECT c FROM Controlproducto c"), @NamedQuery(name = "Controlproducto.findByIdcontrol", query = "SELECT c FROM Controlproducto c WHERE c.idcontrol = :idcontrol"), @NamedQuery(name = "Controlproducto.findByDocumentoreferencia", query = "SELECT c FROM Controlproducto c WHERE c.documentoreferencia = :documentoreferencia"), @NamedQuery(name = "Controlproducto.findByFechainicio", query = "SELECT c FROM Controlproducto c WHERE c.fechainicio = :fechainicio"), @NamedQuery(name = "Controlproducto.findByFechacumplimiento", query = "SELECT c FROM Controlproducto c WHERE c.fechacumplimiento = :fechacumplimiento"), @NamedQuery(name = "Controlproducto.findByObservacion", query = "SELECT c FROM Controlproducto c WHERE c.observacion = :observacion"), @NamedQuery(name = "Controlproducto.findByIddetallelibroPrimero", query = "SELECT c FROM Controlproducto c WHERE c.iddetallelibro = :iddetallelibro and c.idcontrol IN(SELECT min(c1.idcontrol) FROM Controlproducto c1 WHERE c1.iddetallelibro = :iddetallelibro and c1.estado='PE')"), @NamedQuery(name = "Controlproducto.findByIddetallelibro", query = "SELECT c FROM Controlproducto c WHERE c.iddetallelibro = :iddetallelibro order by c.idproducto.orden"), @NamedQuery(name = "Controlproducto.findByCodigoLibroSinDets", query = "SELECT c FROM Controlproducto c WHERE c.documentoreferencia = :codigoLibro and c.iddetallelibro not in (select d.iddetallelibro from Detallelibro d) order by c.idproducto.orden"), @NamedQuery(name = "Controlproducto.findByProdCodigoLibro", query = "SELECT c FROM Controlproducto c WHERE c.idproducto.idproducto = :idproducto and c.iddetallelibro in (select d.iddetallelibro from Detallelibro d where d.idlibrocampo.codigolibrocampo = :codigoLibro)"), @NamedQuery(name = "Controlproducto.findByEstadoimpresion", query = "SELECT c FROM Controlproducto c WHERE c.estadoimpresion = :estadoimpresion"), @NamedQuery(name = "Controlproducto.findByEstadoescaneo", query = "SELECT c FROM Controlproducto c WHERE c.estadoescaneo = :estadoescaneo"), @NamedQuery(name = "Controlproducto.findByEstadoControl", query = "SELECT c FROM Controlproducto c WHERE c.estadoControl = :estadoControl"), @NamedQuery(name = "Controlproducto.findByDetLibroEstadoControl", query = "SELECT c FROM Controlproducto c WHERE c.iddetallelibro = :iddetallelibro and c.estadoControl = :estadoControl"), @NamedQuery(name = "Controlproducto.findByEstadoControlDetLibroProd", query = "SELECT c FROM Controlproducto c WHERE c.iddetallelibro = :iddetallelibro and c.estadoControl = :estadoControl and c.idproducto.idproducto = :idproducto"), @NamedQuery(name = "Controlproducto.findByEstado", query = "SELECT c FROM Controlproducto c WHERE c.estado = :estado")})
/*     */ public class Controlproducto
/*     */   implements Serializable
/*     */ {
/*     */   @OneToMany(mappedBy = "idcontrolproducto")
/*     */   private Collection<Observacionesproducto> observacionesproductoCollection;
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idcontrol")
/*     */   private Integer idcontrol;
/*     */   @Size(max = 100)
/*     */   @Column(name = "documentoreferencia")
/*     */   private String documentoreferencia;
/*     */   @Column(name = "fechainicio")
/*     */   @Temporal(TemporalType.TIMESTAMP)
/*     */   private Date fechainicio;
/*     */   @Column(name = "fechacumplimiento")
/*     */   @Temporal(TemporalType.TIMESTAMP)
/*     */   private Date fechacumplimiento;
/*     */   @Size(max = 100)
/*     */   @Column(name = "observacion")
/*     */   private String observacion;
/*     */   @Column(name = "iddetallelibro")
/*     */   private Integer iddetallelibro;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadoimpresion")
/*     */   private String estadoimpresion;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadoescaneo")
/*     */   private String estadoescaneo;
/*     */   @Size(max = 20)
/*     */   @Column(name = "estado")
/*     */   private String estado;
/*     */   @Column(name = "ingresar")
/*     */   private Boolean ingresar;
/*     */   @Column(name = "seleccionado")
/*     */   private Boolean seleccionado;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadoControl")
/*     */   private String estadoControl;
/*     */   @Column(name = "cantidadAdjuntos")
/*     */   private Integer cantidadAdjuntos;
/*     */   @JoinColumn(name = "idproducto", referencedColumnName = "idproducto")
/*     */   @ManyToOne
/*     */   private Producto idproducto;
/*     */   @JoinColumn(name = "idestadocumplimiento", referencedColumnName = "idestadocumplimiento")
/*     */   @ManyToOne
/*     */   private Estadocumplimiento idestadocumplimiento;
/*     */   @OneToMany(mappedBy = "idcontrol")
/*     */   private Collection<Controlvariable> controlvariableCollection;
/*     */   @Transient
/*     */   private List<Variablesproducto> variablesProducto;
/*     */   @Transient
/*     */   private Boolean tieneIngresoControles;
/*     */   
/*     */   public Controlproducto() {}
/*     */   
/*     */   public Controlproducto(Integer idcontrol) {
/* 127 */     this.idcontrol = idcontrol;
/*     */   }
/*     */   
/*     */   public Integer getIdcontrol() {
/* 131 */     return this.idcontrol;
/*     */   }
/*     */   
/*     */   public void setIdcontrol(Integer idcontrol) {
/* 135 */     this.idcontrol = idcontrol;
/*     */   }
/*     */   
/*     */   public String getDocumentoreferencia() {
/* 139 */     return this.documentoreferencia;
/*     */   }
/*     */   
/*     */   public void setDocumentoreferencia(String documentoreferencia) {
/* 143 */     this.documentoreferencia = documentoreferencia;
/*     */   }
/*     */   
/*     */   public Date getFechainicio() {
/* 147 */     return this.fechainicio;
/*     */   }
/*     */   
/*     */   public void setFechainicio(Date fechainicio) {
/* 151 */     this.fechainicio = fechainicio;
/*     */   }
/*     */   
/*     */   public Date getFechacumplimiento() {
/* 155 */     return this.fechacumplimiento;
/*     */   }
/*     */   
/*     */   public void setFechacumplimiento(Date fechacumplimiento) {
/* 159 */     this.fechacumplimiento = fechacumplimiento;
/*     */   }
/*     */   
/*     */   public String getObservacion() {
/* 163 */     return this.observacion;
/*     */   }
/*     */   
/*     */   public void setObservacion(String observacion) {
/* 167 */     this.observacion = Utilidades.quitaCaracteresEspecialesSinMayusculas(observacion);
/*     */   }
/*     */   
/*     */   public Integer getIddetallelibro() {
/* 171 */     return this.iddetallelibro;
/*     */   }
/*     */   
/*     */   public void setIddetallelibro(Integer iddetallelibro) {
/* 175 */     this.iddetallelibro = iddetallelibro;
/*     */   }
/*     */   
/*     */   public String getEstadoimpresion() {
/* 179 */     return this.estadoimpresion;
/*     */   }
/*     */   
/*     */   public void setEstadoimpresion(String estadoimpresion) {
/* 183 */     this.estadoimpresion = estadoimpresion;
/*     */   }
/*     */   
/*     */   public String getEstadoescaneo() {
/* 187 */     return this.estadoescaneo;
/*     */   }
/*     */   
/*     */   public void setEstadoescaneo(String estadoescaneo) {
/* 191 */     this.estadoescaneo = estadoescaneo;
/*     */   }
/*     */   
/*     */   public String getEstado() {
/* 195 */     return this.estado;
/*     */   }
/*     */   
/*     */   public void setEstado(String estado) {
/* 199 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public Producto getIdproducto() {
/* 203 */     return this.idproducto;
/*     */   }
/*     */   
/*     */   public void setIdproducto(Producto idproducto) {
/* 207 */     this.idproducto = idproducto;
/*     */   }
/*     */   
/*     */   public Estadocumplimiento getIdestadocumplimiento() {
/* 211 */     return this.idestadocumplimiento;
/*     */   }
/*     */   
/*     */   public void setIdestadocumplimiento(Estadocumplimiento idestadocumplimiento) {
/* 215 */     this.idestadocumplimiento = idestadocumplimiento;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Controlvariable> getControlvariableCollection() {
/* 220 */     return this.controlvariableCollection;
/*     */   }
/*     */   
/*     */   public void setControlvariableCollection(Collection<Controlvariable> controlvariableCollection) {
/* 224 */     this.controlvariableCollection = controlvariableCollection;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 229 */     int hash = 0;
/* 230 */     hash += (this.idcontrol != null) ? this.idcontrol.hashCode() : 0;
/* 231 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 237 */     if (!(object instanceof Controlproducto)) {
/* 238 */       return false;
/*     */     }
/* 240 */     Controlproducto other = (Controlproducto)object;
/* 241 */     if ((this.idcontrol == null && other.idcontrol != null) || (this.idcontrol != null && !this.idcontrol.equals(other.idcontrol))) {
/* 242 */       return false;
/*     */     }
/* 244 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 249 */     return getIdproducto().getNombrerequisito();
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Observacionesproducto> getObservacionesproductoCollection() {
/* 254 */     return this.observacionesproductoCollection;
/*     */   }
/*     */   
/*     */   public void setObservacionesproductoCollection(Collection<Observacionesproducto> observacionesproductoCollection) {
/* 258 */     this.observacionesproductoCollection = observacionesproductoCollection;
/*     */   }
/*     */   
/*     */   public Boolean isIngresar() {
/* 262 */     return this.ingresar;
/*     */   }
/*     */   
/*     */   public void setIngresar(Boolean ingresar) {
/* 266 */     this.ingresar = ingresar;
/*     */   }
/*     */   
/*     */   public Boolean isSeleccionado() {
/* 270 */     return this.seleccionado;
/*     */   }
/*     */   
/*     */   public void setSeleccionado(Boolean seleccionado) {
/* 274 */     this.seleccionado = seleccionado;
/*     */   }
/*     */   
/*     */   public List<Variablesproducto> getVariablesProducto() {
/* 278 */     return this.variablesProducto;
/*     */   }
/*     */   
/*     */   public void setVariablesProducto(List<Variablesproducto> variablesProducto) {
/* 282 */     this.variablesProducto = variablesProducto;
/*     */   }
/*     */   
/*     */   public Boolean getTieneIngresoControles() {
/* 286 */     return this.tieneIngresoControles;
/*     */   }
/*     */   
/*     */   public void setTieneIngresoControles(Boolean tieneIngresoControles) {
/* 290 */     this.tieneIngresoControles = tieneIngresoControles;
/*     */   }
/*     */   
/*     */   public String getEstadoControl() {
/* 294 */     return this.estadoControl;
/*     */   }
/*     */   
/*     */   public void setEstadoControl(String estadoControl) {
/* 298 */     this.estadoControl = estadoControl;
/*     */   }
/*     */   
/*     */   public Integer getCantidadAdjuntos() {
/* 302 */     return this.cantidadAdjuntos;
/*     */   }
/*     */   
/*     */   public void setCantidadAdjuntos(Integer cantidadAdjuntos) {
/* 306 */     this.cantidadAdjuntos = cantidadAdjuntos;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Entidades\Controlproducto.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */