/*     */ package BS.Servicios.Entidades;
/*     */ 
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "puntoemision", schema = "servicios")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Puntoemision.findAll", query = "SELECT p FROM Puntoemision p order by p.idestablecimiento.idestacion.nombreestacion, p.idestablecimiento.codigoestablecimiento, p.codigopuntoemision"), @NamedQuery(name = "Puntoemision.findByIdpuntoemision", query = "SELECT p FROM Puntoemision p WHERE p.idpuntoemision = :idpuntoemision order by p.idestablecimiento.idestacion.nombreestacion, p.idestablecimiento.codigoestablecimiento, p.codigopuntoemision"), @NamedQuery(name = "Puntoemision.findByIdestacion", query = "SELECT p FROM Puntoemision p WHERE p.idestablecimiento.idestacion.idestacion = :idestacion order by p.idestablecimiento.idestacion.nombreestacion, p.idestablecimiento.codigoestablecimiento, p.codigopuntoemision"), @NamedQuery(name = "Puntoemision.findByIdestablecimiento", query = "SELECT p FROM Puntoemision p WHERE p.idestablecimiento.idestablecimiento = :idestablecimiento order by p.idestablecimiento.idestacion.nombreestacion, p.idestablecimiento.codigoestablecimiento, p.codigopuntoemision"), @NamedQuery(name = "Puntoemision.findByIdestablecimientoAct", query = "SELECT p FROM Puntoemision p WHERE p.idestablecimiento.idestablecimiento = :idestablecimiento and p.estadopuntoemision = :estadopuntoemision order by p.idestablecimiento.idestacion.nombreestacion, p.idestablecimiento.codigoestablecimiento, p.codigopuntoemision"), @NamedQuery(name = "Puntoemision.findByEstacionEstPto", query = "SELECT p FROM Puntoemision p WHERE p.idestablecimiento.idestacion.idestacion = :idestacion and p.idestablecimiento.idestablecimiento = :idestablecimiento and p.codigopuntoemision = :codigopuntoemision"), @NamedQuery(name = "Puntoemision.findByCodigopuntoemision", query = "SELECT p FROM Puntoemision p WHERE p.codigopuntoemision = :codigopuntoemision order by p.idestablecimiento.idestacion.nombreestacion, p.idestablecimiento.codigoestablecimiento, p.codigopuntoemision"), @NamedQuery(name = "Puntoemision.findByAutorizacionpuntoemision", query = "SELECT p FROM Puntoemision p WHERE p.autorizacionpuntoemision = :autorizacionpuntoemision order by p.idestablecimiento.idestacion.nombreestacion, p.idestablecimiento.codigoestablecimiento, p.codigopuntoemision"), @NamedQuery(name = "Puntoemision.findByFechainiciopuntoemision", query = "SELECT p FROM Puntoemision p WHERE p.fechainiciopuntoemision = :fechainiciopuntoemision order by p.idestablecimiento.idestacion.nombreestacion, p.idestablecimiento.codigoestablecimiento, p.codigopuntoemision"), @NamedQuery(name = "Puntoemision.findByFechainicionumericapuntoemision", query = "SELECT p FROM Puntoemision p WHERE p.fechainicionumericapuntoemision = :fechainicionumericapuntoemision order by p.idestablecimiento.idestacion.nombreestacion, p.idestablecimiento.codigoestablecimiento, p.codigopuntoemision"), @NamedQuery(name = "Puntoemision.findByFechafinpuntoemision", query = "SELECT p FROM Puntoemision p WHERE p.fechafinpuntoemision = :fechafinpuntoemision order by p.idestablecimiento.idestacion.nombreestacion, p.idestablecimiento.codigoestablecimiento, p.codigopuntoemision"), @NamedQuery(name = "Puntoemision.findByFechafinnumericapuntoemision", query = "SELECT p FROM Puntoemision p WHERE p.fechafinnumericapuntoemision = :fechafinnumericapuntoemision order by p.idestablecimiento.idestacion.nombreestacion, p.idestablecimiento.codigoestablecimiento, p.codigopuntoemision"), @NamedQuery(name = "Puntoemision.findByAutoimpresorpuntoemision", query = "SELECT p FROM Puntoemision p WHERE p.autoimpresorpuntoemision = :autoimpresorpuntoemision order by p.idestablecimiento.idestacion.nombreestacion, p.idestablecimiento.codigoestablecimiento, p.codigopuntoemision"), @NamedQuery(name = "Puntoemision.findByAutorizacionantpuntoemision", query = "SELECT p FROM Puntoemision p WHERE p.autorizacionantpuntoemision = :autorizacionantpuntoemision order by p.idestablecimiento.idestacion.nombreestacion, p.idestablecimiento.codigoestablecimiento, p.codigopuntoemision"), @NamedQuery(name = "Puntoemision.findByTramiteautpuntoemision", query = "SELECT p FROM Puntoemision p WHERE p.tramiteautpuntoemision = :tramiteautpuntoemision order by p.idestablecimiento.idestacion.nombreestacion, p.idestablecimiento.codigoestablecimiento, p.codigopuntoemision"), @NamedQuery(name = "Puntoemision.findByCodigosripuntoemision", query = "SELECT p FROM Puntoemision p WHERE p.codigosripuntoemision = :codigosripuntoemision order by p.idestablecimiento.idestacion.nombreestacion, p.idestablecimiento.codigoestablecimiento, p.codigopuntoemision"), @NamedQuery(name = "Puntoemision.findByEstadopuntoemisionEstablecimiento", query = "SELECT p FROM Puntoemision p WHERE p.estadopuntoemision = :estadopuntoemision and p.idestablecimiento.idestablecimiento = :idestablecimiento order by p.idestablecimiento.idestacion.nombreestacion, p.idestablecimiento.codigoestablecimiento, p.codigopuntoemision"), @NamedQuery(name = "Puntoemision.findByEstadopuntoemision", query = "SELECT p FROM Puntoemision p WHERE p.estadopuntoemision = :estadopuntoemision order by p.idestablecimiento.idestacion.nombreestacion, p.idestablecimiento.codigoestablecimiento, p.codigopuntoemision")})
/*     */ public class Puntoemision
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idpuntoemision")
/*     */   private Integer idpuntoemision;
/*     */   @Size(max = 3)
/*     */   @Column(name = "codigopuntoemision")
/*     */   private String codigopuntoemision;
/*     */   @Size(max = 37)
/*     */   @Column(name = "autorizacionpuntoemision")
/*     */   private String autorizacionpuntoemision;
/*     */   @Column(name = "fechainiciopuntoemision")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechainiciopuntoemision;
/*     */   @Column(name = "fechainicionumericapuntoemision")
/*     */   private Integer fechainicionumericapuntoemision;
/*     */   @Column(name = "fechafinpuntoemision")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechafinpuntoemision;
/*     */   @Column(name = "fechafinnumericapuntoemision")
/*     */   private Integer fechafinnumericapuntoemision;
/*     */   @Size(max = 2)
/*     */   @Column(name = "autoimpresorpuntoemision")
/*     */   private String autoimpresorpuntoemision;
/*     */   @Size(max = 37)
/*     */   @Column(name = "autorizacionantpuntoemision")
/*     */   private String autorizacionantpuntoemision;
/*     */   @Column(name = "tramiteautpuntoemision")
/*     */   private Integer tramiteautpuntoemision;
/*     */   @Size(max = 2)
/*     */   @Column(name = "codigosripuntoemision")
/*     */   private String codigosripuntoemision;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadopuntoemision")
/*     */   private String estadopuntoemision;
/*     */   @JoinColumn(name = "idestablecimiento", referencedColumnName = "idestablecimiento")
/*     */   @ManyToOne
/*     */   private Establecimiento idestablecimiento;
/*     */   @OneToMany(mappedBy = "idpuntoemision")
/*     */   private Collection<Stock> stockCollection;
/*     */   @OneToMany(mappedBy = "idpuntoemision")
/*     */   private Collection<Usuariosri> usuariosriCollection;
/*     */   
/*     */   public Puntoemision() {}
/*     */   
/*     */   public Puntoemision(Integer idpuntoemision) {
/* 111 */     this.idpuntoemision = idpuntoemision;
/*     */   }
/*     */   
/*     */   public Integer getIdpuntoemision() {
/* 115 */     return this.idpuntoemision;
/*     */   }
/*     */   
/*     */   public void setIdpuntoemision(Integer idpuntoemision) {
/* 119 */     this.idpuntoemision = idpuntoemision;
/*     */   }
/*     */   
/*     */   public String getCodigopuntoemision() {
/* 123 */     return this.codigopuntoemision;
/*     */   }
/*     */   
/*     */   public void setCodigopuntoemision(String codigopuntoemision) {
/* 127 */     this.codigopuntoemision = codigopuntoemision;
/*     */   }
/*     */   
/*     */   public String getAutorizacionpuntoemision() {
/* 131 */     return this.autorizacionpuntoemision;
/*     */   }
/*     */   
/*     */   public void setAutorizacionpuntoemision(String autorizacionpuntoemision) {
/* 135 */     this.autorizacionpuntoemision = autorizacionpuntoemision;
/*     */   }
/*     */   
/*     */   public Date getFechainiciopuntoemision() {
/* 139 */     return this.fechainiciopuntoemision;
/*     */   }
/*     */   
/*     */   public void setFechainiciopuntoemision(Date fechainiciopuntoemision) {
/* 143 */     this.fechainiciopuntoemision = fechainiciopuntoemision;
/*     */   }
/*     */   
/*     */   public Integer getFechainicionumericapuntoemision() {
/* 147 */     return this.fechainicionumericapuntoemision;
/*     */   }
/*     */   
/*     */   public void setFechainicionumericapuntoemision(Integer fechainicionumericapuntoemision) {
/* 151 */     this.fechainicionumericapuntoemision = fechainicionumericapuntoemision;
/*     */   }
/*     */   
/*     */   public Date getFechafinpuntoemision() {
/* 155 */     return this.fechafinpuntoemision;
/*     */   }
/*     */   
/*     */   public void setFechafinpuntoemision(Date fechafinpuntoemision) {
/* 159 */     this.fechafinpuntoemision = fechafinpuntoemision;
/*     */   }
/*     */   
/*     */   public Integer getFechafinnumericapuntoemision() {
/* 163 */     return this.fechafinnumericapuntoemision;
/*     */   }
/*     */   
/*     */   public void setFechafinnumericapuntoemision(Integer fechafinnumericapuntoemision) {
/* 167 */     this.fechafinnumericapuntoemision = fechafinnumericapuntoemision;
/*     */   }
/*     */   
/*     */   public String getAutoimpresorpuntoemision() {
/* 171 */     return this.autoimpresorpuntoemision;
/*     */   }
/*     */   
/*     */   public void setAutoimpresorpuntoemision(String autoimpresorpuntoemision) {
/* 175 */     this.autoimpresorpuntoemision = autoimpresorpuntoemision;
/*     */   }
/*     */   
/*     */   public String getAutorizacionantpuntoemision() {
/* 179 */     return this.autorizacionantpuntoemision;
/*     */   }
/*     */   
/*     */   public void setAutorizacionantpuntoemision(String autorizacionantpuntoemision) {
/* 183 */     this.autorizacionantpuntoemision = autorizacionantpuntoemision;
/*     */   }
/*     */   
/*     */   public Integer getTramiteautpuntoemision() {
/* 187 */     return this.tramiteautpuntoemision;
/*     */   }
/*     */   
/*     */   public void setTramiteautpuntoemision(Integer tramiteautpuntoemision) {
/* 191 */     this.tramiteautpuntoemision = tramiteautpuntoemision;
/*     */   }
/*     */   
/*     */   public String getCodigosripuntoemision() {
/* 195 */     return this.codigosripuntoemision;
/*     */   }
/*     */   
/*     */   public void setCodigosripuntoemision(String codigosripuntoemision) {
/* 199 */     this.codigosripuntoemision = codigosripuntoemision;
/*     */   }
/*     */   
/*     */   public String getEstadopuntoemision() {
/* 203 */     return this.estadopuntoemision;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/* 207 */     String estado = "ACTIVO";
/* 208 */     if (this.estadopuntoemision.equals("IN")) {
/* 209 */       estado = "INACTIVO";
/*     */     }
/* 211 */     return estado;
/*     */   }
/*     */   
/*     */   public void setEstadopuntoemision(String estadopuntoemision) {
/* 215 */     this.estadopuntoemision = estadopuntoemision;
/*     */   }
/*     */   
/*     */   public Establecimiento getIdestablecimiento() {
/* 219 */     return this.idestablecimiento;
/*     */   }
/*     */   
/*     */   public void setIdestablecimiento(Establecimiento idestablecimiento) {
/* 223 */     this.idestablecimiento = idestablecimiento;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Stock> getStockCollection() {
/* 228 */     return this.stockCollection;
/*     */   }
/*     */   
/*     */   public void setStockCollection(Collection<Stock> stockCollection) {
/* 232 */     this.stockCollection = stockCollection;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Usuariosri> getUsuariosriCollection() {
/* 237 */     return this.usuariosriCollection;
/*     */   }
/*     */   
/*     */   public void setUsuariosriCollection(Collection<Usuariosri> usuariosriCollection) {
/* 241 */     this.usuariosriCollection = usuariosriCollection;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 246 */     int hash = 0;
/* 247 */     hash += (this.idpuntoemision != null) ? this.idpuntoemision.hashCode() : 0;
/* 248 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 254 */     if (!(object instanceof Puntoemision)) {
/* 255 */       return false;
/*     */     }
/* 257 */     Puntoemision other = (Puntoemision)object;
/* 258 */     if ((this.idpuntoemision == null && other.idpuntoemision != null) || (this.idpuntoemision != null && !this.idpuntoemision.equals(other.idpuntoemision))) {
/* 259 */       return false;
/*     */     }
/* 261 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 266 */     return "BS.Servicios.Entidades.Puntoemision[ idpuntoemision=" + this.idpuntoemision + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Puntoemision.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */