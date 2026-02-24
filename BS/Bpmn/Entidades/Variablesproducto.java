/*     */ package BS.Bpmn.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import BS.Produccion.Entidades.Unidadmedida;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "variablesproducto", schema = "bpmn")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Variablesproducto.findAll", query = "SELECT v FROM Variablesproducto v"), @NamedQuery(name = "Variablesproducto.findByIdvariable", query = "SELECT v FROM Variablesproducto v WHERE v.idvariable = :idvariable"), @NamedQuery(name = "Variablesproducto.findByNombre", query = "SELECT v FROM Variablesproducto v WHERE v.nombre = :nombre"), @NamedQuery(name = "Variablesproducto.findByTablareferencia", query = "SELECT v FROM Variablesproducto v WHERE v.tablareferencia = :tablareferencia"), @NamedQuery(name = "Variablesproducto.findByIdtablarefereancia", query = "SELECT v FROM Variablesproducto v WHERE v.idtablarefereancia = :idtablarefereancia"), @NamedQuery(name = "Variablesproducto.findByDescripciontabla", query = "SELECT v FROM Variablesproducto v WHERE v.descripciontabla = :descripciontabla"), @NamedQuery(name = "Variablesproducto.findByTipo", query = "SELECT v FROM Variablesproducto v WHERE v.tipo = :tipo"), @NamedQuery(name = "Variablesproducto.findByEstado", query = "SELECT v FROM Variablesproducto v WHERE v.estado = :estado"), @NamedQuery(name = "Variablesproducto.findByFiltro", query = "SELECT v FROM Variablesproducto v WHERE v.filtro = :filtro"), @NamedQuery(name = "Variablesproducto.findByProducto", query = "SELECT v FROM Variablesproducto v WHERE v.idproducto.idproducto = :idproducto and v.estado='AC'"), @NamedQuery(name = "Variablesproducto.findByProductoCompleto", query = "SELECT v FROM Variablesproducto v WHERE v.idproducto.idproducto = :idproducto order by v.nombre"), @NamedQuery(name = "Variablesproducto.findByActividadCompleto", query = "SELECT v FROM Variablesproducto v WHERE v.idproducto.idactividad.idactividad = :idactividad order by v.idproducto.orden, v.nombre"), @NamedQuery(name = "Variablesproducto.findBySubprocesoCompleto", query = "SELECT v FROM Variablesproducto v WHERE v.idproducto.idactividad.idsubproceso.idsubproceso = :idsubproceso order by v.idproducto.idactividad.orden, v.idproducto.orden, v.nombre"), @NamedQuery(name = "Variablesproducto.findByCampofiltro", query = "SELECT v FROM Variablesproducto v WHERE v.campofiltro = :campofiltro")})
/*     */ public class Variablesproducto
/*     */   implements Serializable
/*     */ {
/*     */   @Column(name = "valor")
/*     */   private BigDecimal valor;
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idvariable")
/*     */   private Integer idvariable;
/*     */   @Size(max = 400)
/*     */   @Column(name = "nombre")
/*     */   private String nombre;
/*     */   @Size(max = 100)
/*     */   @Column(name = "tablareferencia")
/*     */   private String tablareferencia;
/*     */   @Size(max = 50)
/*     */   @Column(name = "idtablarefereancia")
/*     */   private String idtablarefereancia;
/*     */   @Size(max = 400)
/*     */   @Column(name = "descripciontabla")
/*     */   private String descripciontabla;
/*     */   @Size(max = 50)
/*     */   @Column(name = "tipo")
/*     */   private String tipo;
/*     */   @Size(max = 20)
/*     */   @Column(name = "estado")
/*     */   private String estado;
/*     */   @Size(max = 100)
/*     */   @Column(name = "filtro")
/*     */   private String filtro;
/*     */   @Size(max = 400)
/*     */   @Column(name = "campofiltro")
/*     */   private String campofiltro;
/*     */   @JoinColumn(name = "idproducto", referencedColumnName = "idproducto")
/*     */   @ManyToOne
/*     */   private Producto idproducto;
/*     */   @JoinColumn(name = "idunidad", referencedColumnName = "idunidadmedida")
/*     */   @ManyToOne
/*     */   private Unidadmedida idunidad;
/*     */   @OneToMany(mappedBy = "idvariable")
/*     */   private Collection<Controlvariable> controlvariableCollection;
/*     */   
/*     */   public Variablesproducto() {}
/*     */   
/*     */   public Variablesproducto(Integer idvariable) {
/* 111 */     this.idvariable = idvariable;
/*     */   }
/*     */   
/*     */   public Integer getIdvariable() {
/* 115 */     return this.idvariable;
/*     */   }
/*     */   
/*     */   public void setIdvariable(Integer idvariable) {
/* 119 */     this.idvariable = idvariable;
/*     */   }
/*     */   
/*     */   public String getNombre() {
/* 123 */     return this.nombre;
/*     */   }
/*     */   
/*     */   public void setNombre(String nombre) {
/* 127 */     this.nombre = Utilidades.quitaCaracteresEspeciales(nombre);
/*     */   }
/*     */   
/*     */   public String getTablareferencia() {
/* 131 */     return this.tablareferencia;
/*     */   }
/*     */   
/*     */   public void setTablareferencia(String tablareferencia) {
/* 135 */     this.tablareferencia = tablareferencia;
/*     */   }
/*     */   
/*     */   public String getIdtablarefereancia() {
/* 139 */     return this.idtablarefereancia;
/*     */   }
/*     */   
/*     */   public void setIdtablarefereancia(String idtablarefereancia) {
/* 143 */     this.idtablarefereancia = idtablarefereancia;
/*     */   }
/*     */   
/*     */   public String getDescripciontabla() {
/* 147 */     return this.descripciontabla;
/*     */   }
/*     */   
/*     */   public void setDescripciontabla(String descripciontabla) {
/* 151 */     this.descripciontabla = descripciontabla;
/*     */   }
/*     */   
/*     */   public String getTipo() {
/* 155 */     return this.tipo;
/*     */   }
/*     */   
/*     */   public void setTipo(String tipo) {
/* 159 */     this.tipo = tipo;
/*     */   }
/*     */   
/*     */   public String getEstado() {
/* 163 */     return this.estado;
/*     */   }
/*     */ 
/*     */   
/*     */   public String getEstadoS() {
/* 168 */     String estadoS = "ACTIVO";
/* 169 */     if (this.estado.equals("IN")) {
/* 170 */       estadoS = "INACTIVO";
/*     */     }
/* 172 */     return estadoS;
/*     */   }
/*     */   
/*     */   public void setEstado(String estado) {
/* 176 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public String getFiltro() {
/* 180 */     return this.filtro;
/*     */   }
/*     */   
/*     */   public void setFiltro(String filtro) {
/* 184 */     this.filtro = filtro;
/*     */   }
/*     */   
/*     */   public String getCampofiltro() {
/* 188 */     return this.campofiltro;
/*     */   }
/*     */   
/*     */   public void setCampofiltro(String campofiltro) {
/* 192 */     this.campofiltro = campofiltro;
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
/*     */   public Producto getIdproducto() {
/* 204 */     return this.idproducto;
/*     */   }
/*     */   
/*     */   public void setIdproducto(Producto idproducto) {
/* 208 */     this.idproducto = idproducto;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Controlvariable> getControlvariableCollection() {
/* 213 */     return this.controlvariableCollection;
/*     */   }
/*     */   
/*     */   public void setControlvariableCollection(Collection<Controlvariable> controlvariableCollection) {
/* 217 */     this.controlvariableCollection = controlvariableCollection;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 222 */     int hash = 0;
/* 223 */     hash += (this.idvariable != null) ? this.idvariable.hashCode() : 0;
/* 224 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 230 */     if (!(object instanceof Variablesproducto)) {
/* 231 */       return false;
/*     */     }
/* 233 */     Variablesproducto other = (Variablesproducto)object;
/* 234 */     if ((this.idvariable == null && other.idvariable != null) || (this.idvariable != null && !this.idvariable.equals(other.idvariable))) {
/* 235 */       return false;
/*     */     }
/* 237 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 242 */     return "BS.Bpmn.Entidades.Variablesproducto[ idvariable=" + this.idvariable + " ]";
/*     */   }
/*     */   
/*     */   public BigDecimal getValor() {
/* 246 */     return this.valor;
/*     */   }
/*     */   
/*     */   public void setValor(BigDecimal valor) {
/* 250 */     this.valor = valor;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Unidadmedida getIdunidad() {
/* 261 */     return this.idunidad;
/*     */   }
/*     */   
/*     */   public void setIdunidad(Unidadmedida idunidad) {
/* 265 */     this.idunidad = idunidad;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Entidades\Variablesproducto.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */