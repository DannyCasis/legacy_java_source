/*     */ package BS.Produccion.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import java.io.Serializable;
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
/*     */ @Table(name = "empleado", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Empleado.findAll", query = "SELECT e FROM Empleado e order by e.idestacionDefecto.nombreestacion, e.apellidoempleado, e.nombreempleado"), @NamedQuery(name = "Empleado.findByIdempleado", query = "SELECT e FROM Empleado e WHERE e.idempleado = :idempleado order by e.idestacionDefecto.nombreestacion, e.apellidoempleado, e.nombreempleado"), @NamedQuery(name = "Empleado.findByCedulaempleado", query = "SELECT e FROM Empleado e WHERE e.cedulaempleado = :cedulaempleado order by e.idestacionDefecto.nombreestacion, e.apellidoempleado, e.nombreempleado"), @NamedQuery(name = "Empleado.findByNombreempleado", query = "SELECT e FROM Empleado e WHERE e.nombreempleado = :nombreempleado order by e.idestacionDefecto.nombreestacion, e.apellidoempleado, e.nombreempleado"), @NamedQuery(name = "Empleado.findByApellidoempleado", query = "SELECT e FROM Empleado e WHERE e.apellidoempleado = :apellidoempleado order by e.idestacionDefecto.nombreestacion, e.apellidoempleado, e.nombreempleado"), @NamedQuery(name = "Empleado.findByFecnacimientoempleado", query = "SELECT e FROM Empleado e WHERE e.fecnacimientoempleado = :fecnacimientoempleado order by e.idestacionDefecto.nombreestacion, e.apellidoempleado, e.nombreempleado"), @NamedQuery(name = "Empleado.findByFechaingresoempleado", query = "SELECT e FROM Empleado e WHERE e.fechaingresoempleado = :fechaingresoempleado order by e.idestacionDefecto.nombreestacion, e.apellidoempleado, e.nombreempleado"), @NamedQuery(name = "Empleado.findByDireccionempleado", query = "SELECT e FROM Empleado e WHERE e.direccionempleado = :direccionempleado order by e.idestacionDefecto.nombreestacion, e.apellidoempleado, e.nombreempleado"), @NamedQuery(name = "Empleado.findByTelefonoempleado", query = "SELECT e FROM Empleado e WHERE e.telefonoempleado = :telefonoempleado order by e.idestacionDefecto.nombreestacion, e.apellidoempleado, e.nombreempleado"), @NamedQuery(name = "Empleado.findByMovilempleado", query = "SELECT e FROM Empleado e WHERE e.movilempleado = :movilempleado order by e.idestacionDefecto.nombreestacion, e.apellidoempleado, e.nombreempleado"), @NamedQuery(name = "Empleado.findByFechabajaempleado", query = "SELECT e FROM Empleado e WHERE e.fechabajaempleado = :fechabajaempleado order by e.idestacionDefecto.nombreestacion, e.apellidoempleado, e.nombreempleado"), @NamedQuery(name = "Empleado.findByEstadoempleado", query = "SELECT e FROM Empleado e WHERE e.estadoempleado = :estadoempleado order by e.idestacionDefecto.nombreestacion, e.apellidoempleado, e.nombreempleado"), @NamedQuery(name = "Empleado.findByEmailempleado", query = "SELECT e FROM Empleado e WHERE e.emailempleado = :emailempleado order by e.idestacionDefecto.nombreestacion, e.apellidoempleado, e.nombreempleado"), @NamedQuery(name = "Empleado.findBySexoempleado", query = "SELECT e FROM Empleado e WHERE e.sexoempleado = :sexoempleado order by e.idestacionDefecto.nombreestacion, e.apellidoempleado, e.nombreempleado"), @NamedQuery(name = "Empleado.findByIdestacion", query = "SELECT e FROM Empleado e WHERE e.idestacionDefecto.idestacion = :idestacion order by e.idestacionDefecto.nombreestacion, e.apellidoempleado, e.nombreempleado"), @NamedQuery(name = "Empleado.findByIdunidadEstacion", query = "SELECT e FROM Empleado e WHERE e.idunidad = :idunidad and e.idestacionDefecto.idestacion = :idestacion and e.estadoempleado='AC' order by e.apellidoempleado, e.nombreempleado"), @NamedQuery(name = "Empleado.findByIdunidad", query = "SELECT e FROM Empleado e WHERE e.idunidad = :idunidad and e.estadoempleado='AC' order by  e.apellidoempleado, e.nombreempleado")})
/*     */ public class Empleado
/*     */   implements Comparable<Empleado>, Serializable
/*     */ {
/*     */   @JoinColumn(name = "idestacion", referencedColumnName = "idestacion")
/*     */   @ManyToOne
/*     */   private Estacion idestacionDefecto;
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idempleado")
/*     */   private Integer idempleado;
/*     */   @Size(max = 10)
/*     */   @Column(name = "cedulaempleado")
/*     */   private String cedulaempleado;
/*     */   @Size(max = 100)
/*     */   @Column(name = "nombreempleado")
/*     */   private String nombreempleado;
/*     */   @Size(max = 100)
/*     */   @Column(name = "apellidoempleado")
/*     */   private String apellidoempleado;
/*     */   @Column(name = "fecnacimientoempleado")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fecnacimientoempleado;
/*     */   @Column(name = "fechaingresoempleado")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechaingresoempleado;
/*     */   @Size(max = 200)
/*     */   @Column(name = "direccionempleado")
/*     */   private String direccionempleado;
/*     */   @Size(max = 12)
/*     */   @Column(name = "telefonoempleado")
/*     */   private String telefonoempleado;
/*     */   @Size(max = 12)
/*     */   @Column(name = "movilempleado")
/*     */   private String movilempleado;
/*     */   @Column(name = "fechabajaempleado")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechabajaempleado;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadoempleado")
/*     */   private String estadoempleado;
/*     */   @Size(max = 60)
/*     */   @Column(name = "emailempleado")
/*     */   private String emailempleado;
/*     */   @Size(max = 2)
/*     */   @Column(name = "sexoempleado")
/*     */   private String sexoempleado;
/*     */   @Column(name = "idunidad")
/*     */   private Integer idunidad;
/*     */   @Column(name = "idcargo")
/*     */   private Integer idcargo;
/*     */   @OneToMany(mappedBy = "idempleado")
/*     */   private Collection<Librodecampo> librodecampoCollection;
/*     */   @OneToMany(mappedBy = "idempleado")
/*     */   private Collection<Detallelibro> detallelibroCollection;
/*     */   
/*     */   public Empleado() {}
/*     */   
/*     */   public Empleado(Integer idempleado) {
/* 125 */     this.idempleado = idempleado;
/*     */   }
/*     */   
/*     */   public Integer getIdempleado() {
/* 129 */     return this.idempleado;
/*     */   }
/*     */   
/*     */   public void setIdempleado(Integer idempleado) {
/* 133 */     this.idempleado = idempleado;
/*     */   }
/*     */   
/*     */   public String getCedulaempleado() {
/* 137 */     return this.cedulaempleado;
/*     */   }
/*     */   
/*     */   public void setCedulaempleado(String cedulaempleado) {
/* 141 */     this.cedulaempleado = cedulaempleado;
/*     */   }
/*     */   
/*     */   public String getNombreempleado() {
/* 145 */     return this.nombreempleado;
/*     */   }
/*     */   
/*     */   public void setNombreempleado(String nombreempleado) {
/* 149 */     this.nombreempleado = Utilidades.quitaCaracteresEspeciales(nombreempleado);
/*     */   }
/*     */   
/*     */   public String getApellidoempleado() {
/* 153 */     return this.apellidoempleado;
/*     */   }
/*     */   
/*     */   public void setApellidoempleado(String apellidoempleado) {
/* 157 */     this.apellidoempleado = Utilidades.quitaCaracteresEspeciales(apellidoempleado);
/*     */   }
/*     */   
/*     */   public Date getFecnacimientoempleado() {
/* 161 */     return this.fecnacimientoempleado;
/*     */   }
/*     */   
/*     */   public void setFecnacimientoempleado(Date fecnacimientoempleado) {
/* 165 */     this.fecnacimientoempleado = fecnacimientoempleado;
/*     */   }
/*     */   
/*     */   public Date getFechaingresoempleado() {
/* 169 */     return this.fechaingresoempleado;
/*     */   }
/*     */   
/*     */   public void setFechaingresoempleado(Date fechaingresoempleado) {
/* 173 */     this.fechaingresoempleado = fechaingresoempleado;
/*     */   }
/*     */   
/*     */   public String getDireccionempleado() {
/* 177 */     return this.direccionempleado;
/*     */   }
/*     */   
/*     */   public void setDireccionempleado(String direccionempleado) {
/* 181 */     this.direccionempleado = Utilidades.quitaCaracteresEspeciales(direccionempleado);
/*     */   }
/*     */   
/*     */   public String getTelefonoempleado() {
/* 185 */     return this.telefonoempleado;
/*     */   }
/*     */   
/*     */   public void setTelefonoempleado(String telefonoempleado) {
/* 189 */     this.telefonoempleado = telefonoempleado;
/*     */   }
/*     */   
/*     */   public String getMovilempleado() {
/* 193 */     return this.movilempleado;
/*     */   }
/*     */   
/*     */   public void setMovilempleado(String movilempleado) {
/* 197 */     this.movilempleado = movilempleado;
/*     */   }
/*     */   
/*     */   public Date getFechabajaempleado() {
/* 201 */     return this.fechabajaempleado;
/*     */   }
/*     */   
/*     */   public void setFechabajaempleado(Date fechabajaempleado) {
/* 205 */     this.fechabajaempleado = fechabajaempleado;
/*     */   }
/*     */   
/*     */   public String getEstadoempleado() {
/* 209 */     return this.estadoempleado;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/* 213 */     String estado = "ACTIVO";
/* 214 */     if (this.estadoempleado.equals("IN")) {
/* 215 */       estado = "INACTIVO";
/*     */     }
/* 217 */     return estado;
/*     */   }
/*     */   
/*     */   public void setEstadoempleado(String estadoempleado) {
/* 221 */     this.estadoempleado = estadoempleado;
/*     */   }
/*     */   
/*     */   public String getEmailempleado() {
/* 225 */     return this.emailempleado;
/*     */   }
/*     */   
/*     */   public void setEmailempleado(String emailempleado) {
/* 229 */     this.emailempleado = emailempleado;
/*     */   }
/*     */   
/*     */   public String getSexoempleado() {
/* 233 */     return this.sexoempleado;
/*     */   }
/*     */   
/*     */   public void setSexoempleado(String sexoempleado) {
/* 237 */     this.sexoempleado = sexoempleado;
/*     */   }
/*     */   
/*     */   public Integer getIdunidad() {
/* 241 */     return this.idunidad;
/*     */   }
/*     */   
/*     */   public void setIdunidad(Integer idunidad) {
/* 245 */     this.idunidad = idunidad;
/*     */   }
/*     */   
/*     */   public Integer getIdcargo() {
/* 249 */     return this.idcargo;
/*     */   }
/*     */   
/*     */   public void setIdcargo(Integer idcargo) {
/* 253 */     this.idcargo = idcargo;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Librodecampo> getLibrodecampoCollection() {
/* 260 */     return this.librodecampoCollection;
/*     */   }
/*     */   
/*     */   public void setLibrodecampoCollection(Collection<Librodecampo> librodecampoCollection) {
/* 264 */     this.librodecampoCollection = librodecampoCollection;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Detallelibro> getDetallelibroCollection() {
/* 269 */     return this.detallelibroCollection;
/*     */   }
/*     */   
/*     */   public void setDetallelibroCollection(Collection<Detallelibro> detallelibroCollection) {
/* 273 */     this.detallelibroCollection = detallelibroCollection;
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
/*     */   public int hashCode() {
/* 286 */     int hash = 0;
/* 287 */     hash += (this.idempleado != null) ? this.idempleado.hashCode() : 0;
/* 288 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 294 */     if (!(object instanceof Empleado)) {
/* 295 */       return false;
/*     */     }
/* 297 */     Empleado other = (Empleado)object;
/* 298 */     if ((this.idempleado == null && other.idempleado != null) || (this.idempleado != null && !this.idempleado.equals(other.idempleado))) {
/* 299 */       return false;
/*     */     }
/* 301 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 306 */     return "BS.Produccion.Entidades.Empleado[ idempleado=" + this.idempleado + " ]";
/*     */   }
/*     */   
/*     */   public Estacion getIdestacionDefecto() {
/* 310 */     return this.idestacionDefecto;
/*     */   }
/*     */   
/*     */   public void setIdestacionDefecto(Estacion idestacionDefecto) {
/* 314 */     this.idestacionDefecto = idestacionDefecto;
/*     */   }
/*     */ 
/*     */   
/*     */   public int compareTo(Empleado o) {
/* 319 */     String ape = o.getApellidoempleado();
/* 320 */     return this.apellidoempleado.compareTo(ape);
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Empleado.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */