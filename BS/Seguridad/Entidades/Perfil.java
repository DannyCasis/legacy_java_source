/*     */ package BS.Seguridad.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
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
/*     */ @Table(name = "perfil", schema = "seguridad")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Perfil.findAll", query = "SELECT p FROM Perfil p order by p.nombre"), @NamedQuery(name = "Perfil.findById", query = "SELECT p FROM Perfil p WHERE p.id = :id order by p.nombre"), @NamedQuery(name = "Perfil.findByNombre", query = "SELECT p FROM Perfil p WHERE p.nombre = :nombre order by p.nombre"), @NamedQuery(name = "Perfil.findByDescripcion", query = "SELECT p FROM Perfil p WHERE p.descripcion = :descripcion order by p.nombre"), @NamedQuery(name = "Perfil.findByEstado", query = "SELECT p FROM Perfil p WHERE p.estado = :estado order by p.nombre")})
/*     */ public class Perfil
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id")
/*     */   private Long id;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Size(max = 50)
/*     */   @Column(name = "nombre")
/*     */   private String nombre;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Size(max = 400)
/*     */   @Column(name = "descripcion")
/*     */   private String descripcion;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "estado")
/*     */   private boolean estado;
/*     */   @Column(name = "esadmin")
/*     */   private Boolean esadmin;
/*     */   @Column(name = "esadmincentral")
/*     */   private Boolean esadmincentral;
/*     */   @Column(name = "esadminestacion")
/*     */   private Boolean esadminestacion;
/*     */   @Column(name = "estecnico")
/*     */   private Boolean estecnico;
/*     */   @Column(name = "esservicios")
/*     */   private Boolean esservicios;
/*     */   @Column(name = "puedeAnular")
/*     */   private Boolean puedeAnular;
/*     */   @Column(name = "puedeActivar")
/*     */   private Boolean puedeActivar;
/*     */   @Column(name = "puedePagar")
/*     */   private Boolean puedePagar;
/*     */   @OneToMany(cascade = {CascadeType.ALL}, mappedBy = "idperfil")
/*     */   private Collection<Perfilopcion> perfilopcionCollection;
/*     */   @OneToMany(cascade = {CascadeType.ALL}, mappedBy = "idperfil")
/*     */   private Collection<Perfilusuario> perfilusuarioCollection;
/*     */   
/*     */   public Perfil() {}
/*     */   
/*     */   public Perfil(Long id) {
/*  93 */     this.id = id;
/*     */   }
/*     */   
/*     */   public Perfil(Long id, String nombre, String descripcion, boolean estado) {
/*  97 */     this.id = id;
/*  98 */     this.nombre = nombre;
/*  99 */     this.descripcion = descripcion;
/* 100 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public Long getId() {
/* 104 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(Long id) {
/* 108 */     this.id = id;
/*     */   }
/*     */   
/*     */   public String getNombre() {
/* 112 */     return Utilidades.quitaCaracteresEspeciales(this.nombre);
/*     */   }
/*     */   
/*     */   public void setNombre(String nombre) {
/* 116 */     this.nombre = Utilidades.quitaCaracteresEspeciales(nombre);
/*     */   }
/*     */   
/*     */   public String getDescripcion() {
/* 120 */     return Utilidades.quitaCaracteresEspeciales(this.descripcion);
/*     */   }
/*     */   
/*     */   public void setDescripcion(String descripcion) {
/* 124 */     this.descripcion = Utilidades.quitaCaracteresEspeciales(descripcion);
/*     */   }
/*     */   
/*     */   public boolean getEstado() {
/* 128 */     return this.estado;
/*     */   }
/*     */   
/*     */   public void setEstado(boolean estado) {
/* 132 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Perfilopcion> getPerfilopcionCollection() {
/* 137 */     return this.perfilopcionCollection;
/*     */   }
/*     */   
/*     */   public void setPerfilopcionCollection(Collection<Perfilopcion> perfilopcionCollection) {
/* 141 */     this.perfilopcionCollection = perfilopcionCollection;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Perfilusuario> getPerfilusuarioCollection() {
/* 146 */     return this.perfilusuarioCollection;
/*     */   }
/*     */   
/*     */   public void setPerfilusuarioCollection(Collection<Perfilusuario> perfilusuarioCollection) {
/* 150 */     this.perfilusuarioCollection = perfilusuarioCollection;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 155 */     int hash = 0;
/* 156 */     hash += (this.id != null) ? this.id.hashCode() : 0;
/* 157 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 163 */     if (!(object instanceof Perfil)) {
/* 164 */       return false;
/*     */     }
/* 166 */     Perfil other = (Perfil)object;
/* 167 */     if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
/* 168 */       return false;
/*     */     }
/* 170 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 175 */     return "BS.Seguridad.Entidades.Perfil[ id=" + this.id + " ]";
/*     */   }
/*     */   
/*     */   public Boolean getEsadmin() {
/* 179 */     return this.esadmin;
/*     */   }
/*     */   
/*     */   public void setEsadmin(Boolean esadmin) {
/* 183 */     this.esadmin = esadmin;
/*     */   }
/*     */   
/*     */   public Boolean getEsadmincentral() {
/* 187 */     return this.esadmincentral;
/*     */   }
/*     */   
/*     */   public void setEsadmincentral(Boolean esadmincentral) {
/* 191 */     this.esadmincentral = esadmincentral;
/*     */   }
/*     */   
/*     */   public Boolean getEsadminestacion() {
/* 195 */     return this.esadminestacion;
/*     */   }
/*     */   
/*     */   public void setEsadminestacion(Boolean esadminestacion) {
/* 199 */     this.esadminestacion = esadminestacion;
/*     */   }
/*     */   
/*     */   public Boolean getEstecnico() {
/* 203 */     return this.estecnico;
/*     */   }
/*     */   
/*     */   public void setEstecnico(Boolean estecnico) {
/* 207 */     this.estecnico = estecnico;
/*     */   }
/*     */   
/*     */   public Boolean getPuedeAnular() {
/* 211 */     return this.puedeAnular;
/*     */   }
/*     */   
/*     */   public void setPuedeAnular(Boolean puedeAnular) {
/* 215 */     this.puedeAnular = puedeAnular;
/*     */   }
/*     */   
/*     */   public Boolean getPuedeActivar() {
/* 219 */     return this.puedeActivar;
/*     */   }
/*     */   
/*     */   public void setPuedeActivar(Boolean puedeActivar) {
/* 223 */     this.puedeActivar = puedeActivar;
/*     */   }
/*     */   
/*     */   public Boolean getPuedePagar() {
/* 227 */     return this.puedePagar;
/*     */   }
/*     */   
/*     */   public void setPuedePagar(Boolean puedePagar) {
/* 231 */     this.puedePagar = puedePagar;
/*     */   }
/*     */   
/*     */   public Boolean getEsservicios() {
/* 235 */     return this.esservicios;
/*     */   }
/*     */   
/*     */   public void setEsservicios(Boolean esservicios) {
/* 239 */     this.esservicios = esservicios;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Seguridad\Entidades\Perfil.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */