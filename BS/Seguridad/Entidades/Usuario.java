/*     */ package BS.Seguridad.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import BS.Produccion.Entidades.Empleado;
/*     */ import java.io.Serializable;
/*     */ import java.util.Collection;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.Cacheable;
/*     */ import javax.persistence.CascadeType;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.Entity;
/*     */ import javax.persistence.GeneratedValue;
/*     */ import javax.persistence.GenerationType;
/*     */ import javax.persistence.Id;
/*     */ import javax.persistence.NamedQueries;
/*     */ import javax.persistence.NamedQuery;
/*     */ import javax.persistence.OneToMany;
/*     */ import javax.persistence.Table;
/*     */ import javax.persistence.Transient;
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "usuario", schema = "seguridad")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Usuario.findAll", query = "SELECT u FROM Usuario u order by u.username"), @NamedQuery(name = "Usuario.findById", query = "SELECT u FROM Usuario u WHERE u.id = :id order by u.username"), @NamedQuery(name = "Usuario.findByUsername", query = "SELECT u FROM Usuario u WHERE LOWER(u.username) = :username order by u.username"), @NamedQuery(name = "Usuario.findByIdempleado", query = "SELECT u FROM Usuario u WHERE u.idempleado = :idempleado order by u.username"), @NamedQuery(name = "Usuario.findByClave", query = "SELECT u FROM Usuario u WHERE u.clave = :clave order by u.username"), @NamedQuery(name = "Usuario.findByEstado", query = "SELECT u FROM Usuario u WHERE u.estado = :estado order by u.username")})
/*     */ public class Usuario
/*     */   implements Serializable
/*     */ {
/*     */   @Column(name = "idempleado")
/*     */   private Integer idempleado;
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id")
/*     */   private Long id;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Size(min = 0, max = 50)
/*     */   @Column(name = "username")
/*     */   private String username;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Size(min = 1, max = 500)
/*     */   @Column(name = "clave")
/*     */   private String clave;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "estado")
/*     */   private boolean estado;
/*     */   @Column(name = "cambiaclave")
/*     */   private boolean cambiaclave;
/*     */   @OneToMany(cascade = {CascadeType.ALL}, mappedBy = "idusuario")
/*     */   private Collection<Perfilusuario> perfilusuarioCollection;
/*     */   @Transient
/*     */   private Empleado empleado;
/*     */   @Transient
/*     */   private Boolean esAdmin;
/*     */   @Transient
/*     */   private Boolean esAdminCentral;
/*     */   @Transient
/*     */   private Boolean esAdminEstacion;
/*     */   @Transient
/*     */   private Boolean esOperativoProduccion;
/*     */   @Transient
/*     */   private Perfil perfil;
/*     */   
/*     */   public Usuario() {}
/*     */   
/*     */   public Usuario(Long id) {
/*  93 */     this.id = id;
/*     */   }
/*     */   
/*     */   public Usuario(Long id, String username, String clave, boolean estado, boolean cambiaclave) {
/*  97 */     this.id = id;
/*  98 */     this.username = username;
/*  99 */     this.clave = clave;
/* 100 */     this.estado = estado;
/* 101 */     this.cambiaclave = cambiaclave;
/*     */   }
/*     */   
/*     */   public Empleado getEmpleado() {
/* 105 */     return this.empleado;
/*     */   }
/*     */   
/*     */   public void setEmpleado(Empleado empleado) {
/* 109 */     this.empleado = empleado;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Long getId() {
/* 115 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(Long id) {
/* 119 */     this.id = id;
/*     */   }
/*     */   
/*     */   public String getUsername() {
/* 123 */     return this.username;
/*     */   }
/*     */   
/*     */   public void setUsername(String username) {
/* 127 */     this.username = Utilidades.quitaCaracteresEspeciales(username);
/*     */   }
/*     */   
/*     */   public String getClave() {
/* 131 */     return this.clave;
/*     */   }
/*     */   
/*     */   public void setClave(String clave) {
/* 135 */     this.clave = clave;
/*     */   }
/*     */   
/*     */   public boolean getEstado() {
/* 139 */     return this.estado;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/* 143 */     String estadoS = "ACTIVO";
/* 144 */     if (!this.estado) {
/* 145 */       estadoS = "INACTIVO";
/*     */     }
/* 147 */     return estadoS;
/*     */   }
/*     */   
/*     */   public void setEstado(boolean estado) {
/* 151 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public boolean isCambiaclave() {
/* 155 */     return this.cambiaclave;
/*     */   }
/*     */   
/*     */   public void setCambiaclave(boolean cambiaclave) {
/* 159 */     this.cambiaclave = cambiaclave;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Perfilusuario> getPerfilusuarioCollection() {
/* 164 */     return this.perfilusuarioCollection;
/*     */   }
/*     */   
/*     */   public void setPerfilusuarioCollection(Collection<Perfilusuario> perfilusuarioCollection) {
/* 168 */     this.perfilusuarioCollection = perfilusuarioCollection;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 173 */     int hash = 0;
/* 174 */     hash += (this.id != null) ? this.id.hashCode() : 0;
/* 175 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 181 */     if (!(object instanceof Usuario)) {
/* 182 */       return false;
/*     */     }
/* 184 */     Usuario other = (Usuario)object;
/* 185 */     if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
/* 186 */       return false;
/*     */     }
/* 188 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 193 */     return "BS.Seguridad.Entidades.Usuario[ id=" + this.id + " ]";
/*     */   }
/*     */   
/*     */   public Integer getIdempleado() {
/* 197 */     return this.idempleado;
/*     */   }
/*     */   
/*     */   public void setIdempleado(Integer idempleado) {
/* 201 */     this.idempleado = idempleado;
/*     */   }
/*     */   
/*     */   public Boolean getEsAdmin() {
/* 205 */     return this.esAdmin;
/*     */   }
/*     */   
/*     */   public void setEsAdmin(Boolean esAdmin) {
/* 209 */     this.esAdmin = esAdmin;
/*     */   }
/*     */   
/*     */   public Boolean getEsAdminCentral() {
/* 213 */     return this.esAdminCentral;
/*     */   }
/*     */   
/*     */   public void setEsAdminCentral(Boolean esAdminCentral) {
/* 217 */     this.esAdminCentral = esAdminCentral;
/*     */   }
/*     */   
/*     */   public Boolean getEsAdminEstacion() {
/* 221 */     return this.esAdminEstacion;
/*     */   }
/*     */   
/*     */   public void setEsAdminEstacion(Boolean esAdminEstacion) {
/* 225 */     this.esAdminEstacion = esAdminEstacion;
/*     */   }
/*     */   
/*     */   public Boolean getEsOperativoProduccion() {
/* 229 */     return this.esOperativoProduccion;
/*     */   }
/*     */   
/*     */   public void setEsOperativoProduccion(Boolean esOperativoProduccion) {
/* 233 */     this.esOperativoProduccion = esOperativoProduccion;
/*     */   }
/*     */   
/*     */   public Perfil getPerfil() {
/* 237 */     return this.perfil;
/*     */   }
/*     */   
/*     */   public void setPerfil(Perfil perfil) {
/* 241 */     this.perfil = perfil;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Seguridad\Entidades\Usuario.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */