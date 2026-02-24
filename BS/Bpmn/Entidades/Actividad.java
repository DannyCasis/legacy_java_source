/*     */ package BS.Bpmn.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import BS.Produccion.Entidades.Detallelibro;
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "actividad", schema = "bpmn")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Actividad.findAll", query = "SELECT a FROM Actividad a ORDER BY a.orden"), @NamedQuery(name = "Actividad.findByIdactividad", query = "SELECT a FROM Actividad a WHERE a.idactividad = :idactividad"), @NamedQuery(name = "Actividad.findByNombreactividad", query = "SELECT a FROM Actividad a WHERE a.nombreactividad = :nombreactividad ORDER BY a.orden"), @NamedQuery(name = "Actividad.findBySubproceso", query = "SELECT a FROM Actividad a WHERE a.idsubproceso.idsubproceso = :idsubproceso and a.estado='AC' ORDER BY a.orden"), @NamedQuery(name = "Actividad.findBySubprocesoOrden", query = "SELECT a FROM Actividad a WHERE a.idsubproceso.idsubproceso = :idsubproceso and a.orden = :orden"), @NamedQuery(name = "Actividad.findBySubprocesoCompleto", query = "SELECT a FROM Actividad a WHERE a.idsubproceso.idsubproceso = :idsubproceso ORDER BY a.orden"), @NamedQuery(name = "Actividad.findBySubprocesoCompletoOrdenado", query = "SELECT a FROM Actividad a WHERE a.idsubproceso.idsubproceso = :idsubproceso and a.estado='AC' ORDER BY a.orden, a.fechamodifica desc"), @NamedQuery(name = "Actividad.findByDiasdemora", query = "SELECT a FROM Actividad a WHERE a.diasdemora = :diasdemora ORDER BY a.orden"), @NamedQuery(name = "Actividad.findByDescripcionactividad", query = "SELECT a FROM Actividad a WHERE a.descripcionactividad = :descripcionactividad ORDER BY a.orden"), @NamedQuery(name = "Actividad.findByOrden", query = "SELECT a FROM Actividad a WHERE a.orden = :orden ORDER BY a.orden"), @NamedQuery(name = "Actividad.findByEstado", query = "SELECT a FROM Actividad a WHERE a.estado = :estado ORDER BY a.orden")})
/*     */ public class Actividad
/*     */   implements Serializable
/*     */ {
/*     */   @Column(name = "diasdemora")
/*     */   private Long diasdemora;
/*     */   @Column(name = "fechamodifica")
/*     */   @Temporal(TemporalType.TIMESTAMP)
/*     */   private Date fechamodifica;
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idactividad")
/*     */   private Integer idactividad;
/*     */   @Size(max = 1000)
/*     */   @Column(name = "nombreactividad")
/*     */   private String nombreactividad;
/*     */   @Size(max = 10000)
/*     */   @Column(name = "descripcionactividad")
/*     */   private String descripcionactividad;
/*     */   @Column(name = "orden")
/*     */   private Integer orden;
/*     */   @Size(max = 20)
/*     */   @Column(name = "estado")
/*     */   private String estado;
/*     */   @JoinColumn(name = "idunidad", referencedColumnName = "idunidad")
/*     */   @ManyToOne
/*     */   private Unidad idunidad;
/*     */   @JoinColumn(name = "idsubproceso", referencedColumnName = "idsubproceso")
/*     */   @ManyToOne
/*     */   private Subproceso idsubproceso;
/*     */   @OneToMany(mappedBy = "idactividad")
/*     */   private Collection<Producto> productoCollection;
/*     */   @Transient
/*     */   private List<Controlproducto> controlProdList;
/*     */   @Transient
/*     */   private List<Controlproducto> controlProdListSel;
/*     */   @Transient
/*     */   private List<String> controlProdListS;
/*     */   @Transient
/*     */   private String[] selectedControl;
/*     */   @Transient
/*     */   private Detallelibro detallelibro;
/*     */   @Transient
/*     */   private Boolean concluida;
/*     */   @Transient
/*     */   private Boolean ultimaRealizada;
/*     */   
/*     */   public Actividad() {}
/*     */   
/*     */   public Actividad(Integer idactividad) {
/* 108 */     this.idactividad = idactividad;
/*     */   }
/*     */   
/*     */   public Integer getIdactividad() {
/* 112 */     return this.idactividad;
/*     */   }
/*     */   
/*     */   public void setIdactividad(Integer idactividad) {
/* 116 */     this.idactividad = idactividad;
/*     */   }
/*     */   
/*     */   public String getNombreactividad() {
/* 120 */     return this.nombreactividad;
/*     */   }
/*     */   
/*     */   public void setNombreactividad(String nombreactividad) {
/* 124 */     this.nombreactividad = Utilidades.quitaCaracteresEspeciales(nombreactividad);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getDescripcionactividad() {
/* 129 */     return this.descripcionactividad;
/*     */   }
/*     */   
/*     */   public void setDescripcionactividad(String descripcionactividad) {
/* 133 */     this.descripcionactividad = Utilidades.quitaCaracteresEspeciales(descripcionactividad);
/*     */   }
/*     */   
/*     */   public Integer getOrden() {
/* 137 */     return this.orden;
/*     */   }
/*     */   
/*     */   public void setOrden(Integer orden) {
/* 141 */     this.orden = orden;
/*     */   }
/*     */   
/*     */   public String getEstado() {
/* 145 */     return this.estado;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/* 149 */     String estadoS = "ACTIVO";
/* 150 */     if (this.estado.equals("IN")) {
/* 151 */       estadoS = "INACTIVO";
/*     */     }
/* 153 */     return estadoS;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setEstado(String estado) {
/* 158 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public Unidad getIdunidad() {
/* 162 */     return this.idunidad;
/*     */   }
/*     */   
/*     */   public void setIdunidad(Unidad idunidad) {
/* 166 */     this.idunidad = idunidad;
/*     */   }
/*     */   
/*     */   public Subproceso getIdsubproceso() {
/* 170 */     return this.idsubproceso;
/*     */   }
/*     */   
/*     */   public void setIdsubproceso(Subproceso idsubproceso) {
/* 174 */     this.idsubproceso = idsubproceso;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Producto> getProductoCollection() {
/* 179 */     return this.productoCollection;
/*     */   }
/*     */   
/*     */   public void setProductoCollection(Collection<Producto> productoCollection) {
/* 183 */     this.productoCollection = productoCollection;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 188 */     int hash = 0;
/* 189 */     hash += (this.idactividad != null) ? this.idactividad.hashCode() : 0;
/* 190 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 196 */     if (!(object instanceof Actividad)) {
/* 197 */       return false;
/*     */     }
/* 199 */     Actividad other = (Actividad)object;
/* 200 */     if ((this.idactividad == null && other.idactividad != null) || (this.idactividad != null && !this.idactividad.equals(other.idactividad))) {
/* 201 */       return false;
/*     */     }
/* 203 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 208 */     return "BS.Bpmn.Entidades.Actividad[ idactividad=" + this.idactividad + " ]";
/*     */   }
/*     */   
/*     */   public Date getFechamodifica() {
/* 212 */     return this.fechamodifica;
/*     */   }
/*     */   
/*     */   public void setFechamodifica(Date fechamodifica) {
/* 216 */     this.fechamodifica = fechamodifica;
/*     */   }
/*     */   
/*     */   public Long getDiasdemora() {
/* 220 */     return this.diasdemora;
/*     */   }
/*     */   
/*     */   public void setDiasdemora(Long diasdemora) {
/* 224 */     this.diasdemora = diasdemora;
/*     */   }
/*     */   
/*     */   public List<Controlproducto> getControlProdList() {
/* 228 */     return this.controlProdList;
/*     */   }
/*     */   
/*     */   public void setControlProdList(List<Controlproducto> controlProdList) {
/* 232 */     this.controlProdList = controlProdList;
/*     */   }
/*     */   
/*     */   public List<String> getControlProdListS() {
/* 236 */     return this.controlProdListS;
/*     */   }
/*     */   
/*     */   public void setControlProdListS(List<String> controlProdListS) {
/* 240 */     this.controlProdListS = controlProdListS;
/*     */   }
/*     */   
/*     */   public String[] getSelectedControl() {
/* 244 */     return this.selectedControl;
/*     */   }
/*     */   
/*     */   public void setSelectedControl(String[] selectedControl) {
/* 248 */     this.selectedControl = selectedControl;
/*     */   }
/*     */   
/*     */   public List<Controlproducto> getControlProdListSel() {
/* 252 */     return this.controlProdListSel;
/*     */   }
/*     */   
/*     */   public void setControlProdListSel(List<Controlproducto> controlProdListSel) {
/* 256 */     this.controlProdListSel = controlProdListSel;
/*     */   }
/*     */   
/*     */   public Detallelibro getDetallelibro() {
/* 260 */     return this.detallelibro;
/*     */   }
/*     */   
/*     */   public void setDetallelibro(Detallelibro detallelibro) {
/* 264 */     this.detallelibro = detallelibro;
/*     */   }
/*     */   
/*     */   public Boolean getConcluida() {
/* 268 */     return this.concluida;
/*     */   }
/*     */   
/*     */   public void setConcluida(Boolean concluida) {
/* 272 */     this.concluida = concluida;
/*     */   }
/*     */   
/*     */   public Boolean isUltimaRealizada() {
/* 276 */     return this.ultimaRealizada;
/*     */   }
/*     */   
/*     */   public void setUltimaRealizada(Boolean ultimaRealizada) {
/* 280 */     this.ultimaRealizada = ultimaRealizada;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Entidades\Actividad.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */