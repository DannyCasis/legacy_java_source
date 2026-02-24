/*     */ package BS.Seguridad.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import java.io.Serializable;
/*     */ import java.math.BigInteger;
/*     */ import java.util.Collection;
/*     */ import java.util.Date;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.Cacheable;
/*     */ import javax.persistence.CascadeType;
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
/*     */ import javax.validation.constraints.NotNull;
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "opcion", schema = "seguridad")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Opcion.findAll", query = "SELECT o FROM Opcion o"), @NamedQuery(name = "Opcion.findAllOrdenado", query = "SELECT o FROM Opcion o ORDER BY o.idpadre, o.idhijo, o.idnieto, o.orden"), @NamedQuery(name = "Opcion.findById", query = "SELECT o FROM Opcion o WHERE o.id = :id"), @NamedQuery(name = "Opcion.findByNombre", query = "SELECT o FROM Opcion o WHERE o.nombre = :nombre"), @NamedQuery(name = "Opcion.findByIdpadre", query = "SELECT o FROM Opcion o WHERE o.idpadre = :idpadre and o.idhijo=0 and o.idnieto=0 and o.estado=1"), @NamedQuery(name = "Opcion.findByIdpadrehijo", query = "SELECT o FROM Opcion o WHERE o.idpadre = :idpadre and o.idhijo=:idhijo and o.idnieto=0 and o.estado=1"), @NamedQuery(name = "Opcion.findMenuPadre", query = "SELECT o FROM Opcion o WHERE o.idhijo=0 and o.idnieto=0 and o.estado=1 order by o.orden"), @NamedQuery(name = "Opcion.findByIdhijo", query = "SELECT o FROM Opcion o WHERE o.idpadre= :idpadre and o.idhijo = :idhijo and o.idnieto=0 and o.estado=1"), @NamedQuery(name = "Opcion.findMenuHijo", query = "SELECT o FROM Opcion o WHERE o.idpadre= :idpadre and o.idhijo <> 0 and o.idnieto=0 and o.estado=1"), @NamedQuery(name = "Opcion.findByIdnieto", query = "SELECT o FROM Opcion o WHERE o.idpadre= :idpadre and o.idhijo = :idhijo and o.idnieto = :idnieto and o.estado=1"), @NamedQuery(name = "Opcion.findByIdpadreOrdenado", query = "SELECT o FROM Opcion o WHERE o.idpadre >0 and o.idhijo=0 and o.idnieto=0 and o.estado=1 ORDER BY o.orden,o.fechamodifica"), @NamedQuery(name = "Opcion.findByIdhijoOrdenado", query = "SELECT o FROM Opcion o WHERE o.idpadre= :idpadre and o.idhijo > 0 and o.idnieto=0 and o.estado=1 ORDER BY o.idpadre, o.orden,o.fechamodifica"), @NamedQuery(name = "Opcion.findByIdnietoOrdenado", query = "SELECT o FROM Opcion o WHERE o.idpadre= :idpadre and o.idhijo = :idhijo and o.idnieto > 0 and o.estado=1 ORDER BY o.idpadre, o.idhijo, o.orden,o.fechamodifica"), @NamedQuery(name = "Opcion.findMenuNieto", query = "SELECT o FROM Opcion o WHERE o.idpadre= :idpadre and o.idhijo = :idhijo and o.idnieto <> 0 and o.estado=1"), @NamedQuery(name = "Opcion.findByAccion", query = "SELECT o FROM Opcion o WHERE o.accion = :accion"), @NamedQuery(name = "Opcion.maxIdPadre", query = "SELECT MAX(o.idpadre) FROM Opcion o WHERE o.idhijo = 0 and o.idnieto = 0"), @NamedQuery(name = "Opcion.maxIdHijo", query = "SELECT MAX(o.idhijo) FROM Opcion o WHERE o.idpadre = :idpadre"), @NamedQuery(name = "Opcion.maxIdNieto", query = "SELECT MAX(o.idnieto) FROM Opcion o WHERE o.idpadre = :idpadre and o.idhijo= :idhijo"), @NamedQuery(name = "Opcion.findByEstado", query = "SELECT o FROM Opcion o WHERE o.estado = :estado")})
/*     */ public class Opcion
/*     */   implements Serializable
/*     */ {
/*     */   @Column(name = "idnieto")
/*     */   private BigInteger idnieto;
/*     */   @Column(name = "orden")
/*     */   private Integer orden;
/*     */   @Column(name = "fechamodifica")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechamodifica;
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id")
/*     */   private Long id;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Size(min = 0, max = 50)
/*     */   @Column(name = "nombre")
/*     */   private String nombre;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "idpadre")
/*     */   private long idpadre;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "idhijo")
/*     */   private long idhijo;
/*     */   @Basic(optional = true)
/*     */   @Size(min = 0, max = 150)
/*     */   @Column(name = "accion")
/*     */   private String accion;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "estado")
/*     */   private boolean estado;
/*     */   @JoinColumn(name = "idsistema", referencedColumnName = "id")
/*     */   @ManyToOne(optional = false)
/*     */   private Sistema idsistema;
/*     */   @OneToMany(cascade = {CascadeType.ALL}, mappedBy = "idopcion")
/*     */   private Collection<Perfilopcion> perfilopcionCollection;
/*     */   
/*     */   public Opcion() {}
/*     */   
/*     */   public Opcion(Long id) {
/* 113 */     this.id = id;
/*     */   }
/*     */   
/*     */   public Opcion(Long id, String nombre, long idpadre, long idhijo, String accion, boolean estado) {
/* 117 */     this.id = id;
/* 118 */     this.nombre = nombre;
/* 119 */     this.idpadre = idpadre;
/* 120 */     this.idhijo = idhijo;
/* 121 */     this.accion = accion;
/* 122 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public Long getId() {
/* 126 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(Long id) {
/* 130 */     this.id = id;
/*     */   }
/*     */   
/*     */   public String getNombre() {
/* 134 */     return Utilidades.quitaCaracteresEspecialesSinMayusculas(this.nombre);
/*     */   }
/*     */   
/*     */   public void setNombre(String nombre) {
/* 138 */     this.nombre = Utilidades.quitaCaracteresEspecialesSinMayusculas(nombre);
/*     */   }
/*     */   
/*     */   public long getIdpadre() {
/* 142 */     return this.idpadre;
/*     */   }
/*     */   
/*     */   public void setIdpadre(long idpadre) {
/* 146 */     this.idpadre = idpadre;
/*     */   }
/*     */   
/*     */   public long getIdhijo() {
/* 150 */     return this.idhijo;
/*     */   }
/*     */   
/*     */   public void setIdhijo(long idhijo) {
/* 154 */     this.idhijo = idhijo;
/*     */   }
/*     */   
/*     */   public String getAccion() {
/* 158 */     return this.accion;
/*     */   }
/*     */   
/*     */   public void setAccion(String accion) {
/* 162 */     this.accion = accion;
/*     */   }
/*     */   
/*     */   public boolean getEstado() {
/* 166 */     return this.estado;
/*     */   }
/*     */   
/*     */   public void setEstado(boolean estado) {
/* 170 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public Sistema getIdsistema() {
/* 174 */     return this.idsistema;
/*     */   }
/*     */   
/*     */   public void setIdsistema(Sistema idsistema) {
/* 178 */     this.idsistema = idsistema;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Perfilopcion> getPerfilopcionCollection() {
/* 183 */     return this.perfilopcionCollection;
/*     */   }
/*     */   
/*     */   public void setPerfilopcionCollection(Collection<Perfilopcion> perfilopcionCollection) {
/* 187 */     this.perfilopcionCollection = perfilopcionCollection;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 192 */     int hash = 0;
/* 193 */     hash += (this.id != null) ? this.id.hashCode() : 0;
/* 194 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 200 */     if (!(object instanceof Opcion)) {
/* 201 */       return false;
/*     */     }
/* 203 */     Opcion other = (Opcion)object;
/* 204 */     if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
/* 205 */       return false;
/*     */     }
/* 207 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 212 */     String res = "";
/* 213 */     if (this.idpadre == 1L) {
/* 214 */       res = this.nombre;
/*     */     } else {
/* 216 */       res = this.nombre + "  ---  " + getIdsistema().getNombre();
/*     */     } 
/* 218 */     return res;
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
/*     */   
/*     */   public BigInteger getIdnieto() {
/* 231 */     return this.idnieto;
/*     */   }
/*     */   
/*     */   public void setIdnieto(BigInteger idnieto) {
/* 235 */     this.idnieto = idnieto;
/*     */   }
/*     */   
/*     */   public Integer getOrden() {
/* 239 */     return this.orden;
/*     */   }
/*     */   
/*     */   public void setOrden(Integer orden) {
/* 243 */     this.orden = orden;
/*     */   }
/*     */   
/*     */   public Date getFechamodifica() {
/* 247 */     return this.fechamodifica;
/*     */   }
/*     */   
/*     */   public void setFechamodifica(Date fechamodifica) {
/* 251 */     this.fechamodifica = fechamodifica;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Seguridad\Entidades\Opcion.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */