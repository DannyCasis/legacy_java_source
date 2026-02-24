/*     */ package BS.Bpmn.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import java.io.Serializable;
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "producto", schema = "bpmn")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Producto.findAll", query = "SELECT p FROM Producto p ORDER BY p.orden"), @NamedQuery(name = "Producto.findByIdproducto", query = "SELECT p FROM Producto p WHERE p.idproducto = :idproducto"), @NamedQuery(name = "Producto.findByActividad", query = "SELECT p FROM Producto p WHERE p.idactividad.idactividad = :idactividad and p.estado='AC' ORDER BY p.orden"), @NamedQuery(name = "Producto.findByActividadOrden", query = "SELECT p FROM Producto p WHERE p.idactividad.idactividad = :idactividad and p.orden = :orden"), @NamedQuery(name = "Producto.findByActividadCompleto", query = "SELECT p FROM Producto p WHERE p.idactividad.idactividad = :idactividad ORDER BY p.orden "), @NamedQuery(name = "Producto.findBySubprocesoCompleto", query = "SELECT p FROM Producto p WHERE p.idactividad.idsubproceso.idsubproceso = :idsubproceso ORDER BY p.idactividad.orden, p.orden "), @NamedQuery(name = "Producto.findByActividadCompletoOrdenado", query = "SELECT p FROM Producto p WHERE p.idactividad.idactividad = :idactividad and p.estado='AC' ORDER BY p.orden"), @NamedQuery(name = "Producto.findByNombrerequisito", query = "SELECT p FROM Producto p WHERE p.nombrerequisito = :nombrerequisito"), @NamedQuery(name = "Producto.findByTiporequisito", query = "SELECT p FROM Producto p WHERE p.tiporequisito = :tiporequisito"), @NamedQuery(name = "Producto.findByEstado", query = "SELECT p FROM Producto p WHERE p.estado = :estado"), @NamedQuery(name = "Producto.findByCarpetareporte", query = "SELECT p FROM Producto p WHERE p.carpetareporte = :carpetareporte"), @NamedQuery(name = "Producto.findByNombrereporte", query = "SELECT p FROM Producto p WHERE p.nombrereporte = :nombrereporte"), @NamedQuery(name = "Producto.findByEnlace", query = "SELECT p FROM Producto p WHERE p.enlace = :enlace")})
/*     */ public class Producto
/*     */   implements Serializable
/*     */ {
/*     */   @Column(name = "orden")
/*     */   private Integer orden;
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idproducto")
/*     */   private Integer idproducto;
/*     */   @Size(max = 400)
/*     */   @Column(name = "nombrerequisito")
/*     */   private String nombrerequisito;
/*     */   @Size(max = 20)
/*     */   @Column(name = "tiporequisito")
/*     */   private String tiporequisito;
/*     */   @Size(max = 20)
/*     */   @Column(name = "estado")
/*     */   private String estado;
/*     */   @Size(max = 20)
/*     */   @Column(name = "carpetareporte")
/*     */   private String carpetareporte;
/*     */   @Size(max = 30)
/*     */   @Column(name = "nombrereporte")
/*     */   private String nombrereporte;
/*     */   @Size(max = 2)
/*     */   @Column(name = "enlace")
/*     */   private String enlace;
/*     */   @Column(name = "seguimientoreq")
/*     */   private boolean seguimientoreq;
/*     */   @OneToMany(mappedBy = "idproducto")
/*     */   private Collection<Variablesproducto> variablesproductoCollection;
/*     */   @JoinColumn(name = "idactividad", referencedColumnName = "idactividad")
/*     */   @ManyToOne
/*     */   private Actividad idactividad;
/*     */   @OneToMany(mappedBy = "idproducto")
/*     */   private Collection<Controlproducto> controlproductoCollection;
/*     */   
/*     */   public Producto() {}
/*     */   
/*     */   public Producto(Integer idproducto) {
/*  97 */     this.idproducto = idproducto;
/*     */   }
/*     */   
/*     */   public Integer getIdproducto() {
/* 101 */     return this.idproducto;
/*     */   }
/*     */   
/*     */   public void setIdproducto(Integer idproducto) {
/* 105 */     this.idproducto = idproducto;
/*     */   }
/*     */   
/*     */   public String getNombrerequisito() {
/* 109 */     return this.nombrerequisito;
/*     */   }
/*     */   
/*     */   public void setNombrerequisito(String nombrerequisito) {
/* 113 */     this.nombrerequisito = Utilidades.quitaCaracteresEspeciales(nombrerequisito);
/*     */   }
/*     */   
/*     */   public String getTiporequisito() {
/* 117 */     return this.tiporequisito;
/*     */   }
/*     */   
/*     */   public void setTiporequisito(String tiporequisito) {
/* 121 */     this.tiporequisito = tiporequisito;
/*     */   }
/*     */   
/*     */   public String getEstado() {
/* 125 */     return this.estado;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/* 129 */     String estadoS = "ACTIVO";
/* 130 */     if (this.estado.equals("IN")) {
/* 131 */       estadoS = "INACTIVO";
/*     */     }
/* 133 */     return estadoS;
/*     */   }
/*     */   
/*     */   public String getEnlaceS() {
/* 137 */     String enlaceS = "COSTO";
/* 138 */     if (this.enlace.equals("KA")) {
/* 139 */       enlaceS = "KARDEX";
/*     */     }
/* 141 */     return enlaceS;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setEstado(String estado) {
/* 146 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public String getCarpetareporte() {
/* 150 */     return this.carpetareporte;
/*     */   }
/*     */   
/*     */   public void setCarpetareporte(String carpetareporte) {
/* 154 */     this.carpetareporte = carpetareporte;
/*     */   }
/*     */   
/*     */   public String getNombrereporte() {
/* 158 */     return this.nombrereporte;
/*     */   }
/*     */   
/*     */   public void setNombrereporte(String nombrereporte) {
/* 162 */     this.nombrereporte = nombrereporte;
/*     */   }
/*     */   
/*     */   public String getEnlace() {
/* 166 */     return this.enlace;
/*     */   }
/*     */   
/*     */   public void setEnlace(String enlace) {
/* 170 */     this.enlace = enlace;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Variablesproducto> getVariablesproductoCollection() {
/* 175 */     return this.variablesproductoCollection;
/*     */   }
/*     */   
/*     */   public void setVariablesproductoCollection(Collection<Variablesproducto> variablesproductoCollection) {
/* 179 */     this.variablesproductoCollection = variablesproductoCollection;
/*     */   }
/*     */   
/*     */   public Actividad getIdactividad() {
/* 183 */     return this.idactividad;
/*     */   }
/*     */   
/*     */   public void setIdactividad(Actividad idactividad) {
/* 187 */     this.idactividad = idactividad;
/*     */   }
/*     */   
/*     */   public boolean getSeguimientoreq() {
/* 191 */     return this.seguimientoreq;
/*     */   }
/*     */   
/*     */   public void setSeguimientoreq(boolean seguimientoreq) {
/* 195 */     this.seguimientoreq = seguimientoreq;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Controlproducto> getControlproductoCollection() {
/* 200 */     return this.controlproductoCollection;
/*     */   }
/*     */   
/*     */   public void setControlproductoCollection(Collection<Controlproducto> controlproductoCollection) {
/* 204 */     this.controlproductoCollection = controlproductoCollection;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 209 */     int hash = 0;
/* 210 */     hash += (this.idproducto != null) ? this.idproducto.hashCode() : 0;
/* 211 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 217 */     if (!(object instanceof Producto)) {
/* 218 */       return false;
/*     */     }
/* 220 */     Producto other = (Producto)object;
/* 221 */     if ((this.idproducto == null && other.idproducto != null) || (this.idproducto != null && !this.idproducto.equals(other.idproducto))) {
/* 222 */       return false;
/*     */     }
/* 224 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 229 */     return "BS.Bpmn.Entidades.Producto[ idproducto=" + this.idproducto + " ]";
/*     */   }
/*     */   
/*     */   public Integer getOrden() {
/* 233 */     return this.orden;
/*     */   }
/*     */   
/*     */   public void setOrden(Integer orden) {
/* 237 */     this.orden = orden;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Entidades\Producto.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */