/*     */ package BS.Servicios.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import BS.Produccion.Entidades.Estacion;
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "establecimiento", schema = "servicios")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Establecimiento.findAll", query = "SELECT e FROM Establecimiento e order by e.idestacion.nombreestacion, e.codigoestablecimiento"), @NamedQuery(name = "Establecimiento.findByIdestablecimiento", query = "SELECT e FROM Establecimiento e WHERE e.idestablecimiento = :idestablecimiento order by e.idestacion.nombreestacion, e.codigoestablecimiento"), @NamedQuery(name = "Establecimiento.findByEstablecimientoEstacion", query = "SELECT e FROM Establecimiento e WHERE e.codigoestablecimiento = :codigoestablecimiento and e.idestacion.idestacion = :idestacion order by e.idestacion.nombreestacion, e.codigoestablecimiento"), @NamedQuery(name = "Establecimiento.findByIdestacion", query = "SELECT e FROM Establecimiento e WHERE e.idestacion.idestacion = :idestacion order by e.idestacion.nombreestacion, e.codigoestablecimiento"), @NamedQuery(name = "Establecimiento.findByCodigoestablecimiento", query = "SELECT e FROM Establecimiento e WHERE e.codigoestablecimiento = :codigoestablecimiento order by e.idestacion.nombreestacion, e.codigoestablecimiento"), @NamedQuery(name = "Establecimiento.findByDireccionestablecimiento", query = "SELECT e FROM Establecimiento e WHERE e.direccionestablecimiento = :direccionestablecimiento order by e.idestacion.nombreestacion, e.codigoestablecimiento"), @NamedQuery(name = "Establecimiento.findByTelefonoestablecimiento", query = "SELECT e FROM Establecimiento e WHERE e.telefonoestablecimiento = :telefonoestablecimiento order by e.idestacion.nombreestacion, e.codigoestablecimiento"), @NamedQuery(name = "Establecimiento.findByCelularestablecimiento", query = "SELECT e FROM Establecimiento e WHERE e.celularestablecimiento = :celularestablecimiento order by e.idestacion.nombreestacion, e.codigoestablecimiento"), @NamedQuery(name = "Establecimiento.findByTipoestablecimiento", query = "SELECT e FROM Establecimiento e WHERE e.tipoestablecimiento = :tipoestablecimiento order by e.idestacion.nombreestacion, e.codigoestablecimiento"), @NamedQuery(name = "Establecimiento.findByEstadoestablecimiento", query = "SELECT e FROM Establecimiento e WHERE e.estadoestablecimiento = :estadoestablecimiento order by e.idestacion.nombreestacion, e.codigoestablecimiento"), @NamedQuery(name = "Establecimiento.findByEstadoestablecimientoEstacion", query = "SELECT e FROM Establecimiento e WHERE e.estadoestablecimiento = :estadoestablecimiento and e.idestacion.idestacion = :idestacion order by e.idestacion.nombreestacion, e.codigoestablecimiento")})
/*     */ public class Establecimiento
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idestablecimiento")
/*     */   private Integer idestablecimiento;
/*     */   @Size(max = 3)
/*     */   @Column(name = "codigoestablecimiento")
/*     */   private String codigoestablecimiento;
/*     */   @Size(max = 200)
/*     */   @Column(name = "direccionestablecimiento")
/*     */   private String direccionestablecimiento;
/*     */   @Size(max = 12)
/*     */   @Column(name = "telefonoestablecimiento")
/*     */   private String telefonoestablecimiento;
/*     */   @Size(max = 12)
/*     */   @Column(name = "celularestablecimiento")
/*     */   private String celularestablecimiento;
/*     */   @Size(max = 2)
/*     */   @Column(name = "tipoestablecimiento")
/*     */   private String tipoestablecimiento;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadoestablecimiento")
/*     */   private String estadoestablecimiento;
/*     */   @Size(max = 13)
/*     */   @Column(name = "ruc")
/*     */   private String ruc;
/*     */   @JoinColumn(name = "idestacion", referencedColumnName = "idestacion")
/*     */   @ManyToOne
/*     */   private Estacion idestacion;
/*     */   @OneToMany(mappedBy = "idestablecimiento")
/*     */   private Collection<Puntoemision> puntoemisionCollection;
/*     */   
/*     */   public Establecimiento() {}
/*     */   
/*     */   public Establecimiento(Integer idestablecimiento) {
/*  92 */     this.idestablecimiento = idestablecimiento;
/*     */   }
/*     */   
/*     */   public Integer getIdestablecimiento() {
/*  96 */     return this.idestablecimiento;
/*     */   }
/*     */   
/*     */   public void setIdestablecimiento(Integer idestablecimiento) {
/* 100 */     this.idestablecimiento = idestablecimiento;
/*     */   }
/*     */   
/*     */   public String getCodigoestablecimiento() {
/* 104 */     return this.codigoestablecimiento;
/*     */   }
/*     */   
/*     */   public void setCodigoestablecimiento(String codigoestablecimiento) {
/* 108 */     this.codigoestablecimiento = codigoestablecimiento;
/*     */   }
/*     */   
/*     */   public String getDireccionestablecimiento() {
/* 112 */     return this.direccionestablecimiento;
/*     */   }
/*     */   
/*     */   public void setDireccionestablecimiento(String direccionestablecimiento) {
/* 116 */     this.direccionestablecimiento = Utilidades.quitaCaracteresEspeciales(direccionestablecimiento);
/*     */   }
/*     */ 
/*     */   
/*     */   public String getTelefonoestablecimiento() {
/* 121 */     return this.telefonoestablecimiento;
/*     */   }
/*     */   
/*     */   public void setTelefonoestablecimiento(String telefonoestablecimiento) {
/* 125 */     this.telefonoestablecimiento = telefonoestablecimiento;
/*     */   }
/*     */   
/*     */   public String getCelularestablecimiento() {
/* 129 */     return this.celularestablecimiento;
/*     */   }
/*     */   
/*     */   public void setCelularestablecimiento(String celularestablecimiento) {
/* 133 */     this.celularestablecimiento = celularestablecimiento;
/*     */   }
/*     */   
/*     */   public String getTipoestablecimiento() {
/* 137 */     return this.tipoestablecimiento;
/*     */   }
/*     */   
/*     */   public String getTipoestablecimientoS() {
/* 141 */     String tipo = "MATRIZ";
/* 142 */     if (this.tipoestablecimiento.equals("SU")) {
/* 143 */       tipo = "SUCURSAL";
/*     */     }
/* 145 */     return tipo;
/*     */   }
/*     */   
/*     */   public void setTipoestablecimiento(String tipoestablecimiento) {
/* 149 */     this.tipoestablecimiento = tipoestablecimiento;
/*     */   }
/*     */   
/*     */   public String getEstadoestablecimiento() {
/* 153 */     return this.estadoestablecimiento;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/* 157 */     String estado = "ACTIVO";
/* 158 */     if (this.estadoestablecimiento.equals("IN")) {
/* 159 */       estado = "INACTIVO";
/*     */     }
/* 161 */     return estado;
/*     */   }
/*     */   
/*     */   public void setEstadoestablecimiento(String estadoestablecimiento) {
/* 165 */     this.estadoestablecimiento = estadoestablecimiento;
/*     */   }
/*     */   
/*     */   public String getRuc() {
/* 169 */     return this.ruc;
/*     */   }
/*     */   
/*     */   public void setRuc(String ruc) {
/* 173 */     this.ruc = ruc;
/*     */   }
/*     */   
/*     */   public Estacion getIdestacion() {
/* 177 */     return this.idestacion;
/*     */   }
/*     */   
/*     */   public void setIdestacion(Estacion idestacion) {
/* 181 */     this.idestacion = idestacion;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Puntoemision> getPuntoemisionCollection() {
/* 186 */     return this.puntoemisionCollection;
/*     */   }
/*     */   
/*     */   public void setPuntoemisionCollection(Collection<Puntoemision> puntoemisionCollection) {
/* 190 */     this.puntoemisionCollection = puntoemisionCollection;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 195 */     int hash = 0;
/* 196 */     hash += (this.idestablecimiento != null) ? this.idestablecimiento.hashCode() : 0;
/* 197 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 203 */     if (!(object instanceof Establecimiento)) {
/* 204 */       return false;
/*     */     }
/* 206 */     Establecimiento other = (Establecimiento)object;
/* 207 */     if ((this.idestablecimiento == null && other.idestablecimiento != null) || (this.idestablecimiento != null && !this.idestablecimiento.equals(other.idestablecimiento))) {
/* 208 */       return false;
/*     */     }
/* 210 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 215 */     return "BS.Servicios.Entidades.Establecimiento[ idestablecimiento=" + this.idestablecimiento + " ]";
/*     */   }
/*     */   
/*     */   public String getNombreEst() {
/* 219 */     String estacion = "";
/* 220 */     String estab = "";
/* 221 */     if (this.idestacion != null && this.idestacion.getIdestacion().intValue() != 0) {
/* 222 */       estacion = this.idestacion.getNombreestacion();
/*     */     }
/* 224 */     if (this.codigoestablecimiento != null && !"".equals(this.codigoestablecimiento)) {
/* 225 */       estab = this.codigoestablecimiento;
/*     */     }
/* 227 */     return estacion + " " + estab;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Establecimiento.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */