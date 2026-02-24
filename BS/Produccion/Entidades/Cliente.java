/*     */ package BS.Produccion.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import java.io.Serializable;
/*     */ import java.math.BigDecimal;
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
/*     */ import javax.persistence.Table;
/*     */ import javax.validation.constraints.Size;
/*     */ import javax.xml.bind.annotation.XmlRootElement;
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
/*     */ @Table(name = "cliente", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Cliente.findAll", query = "SELECT c FROM Cliente c order by c.razonsocialcliente"), @NamedQuery(name = "Cliente.findByIdcliente", query = "SELECT c FROM Cliente c WHERE c.idcliente = :idcliente order by c.razonsocialcliente"), @NamedQuery(name = "Cliente.findByCodigocliente", query = "SELECT c FROM Cliente c WHERE c.codigocliente = :codigocliente order by c.razonsocialcliente"), @NamedQuery(name = "Cliente.findByAny", query = "SELECT c FROM Cliente c WHERE c.codigocliente like :any or c.razonsocialcliente like :any and c.estadocliente = 'AC' order by c.razonsocialcliente"), @NamedQuery(name = "Cliente.findbyCedulaCliente", query = "SELECT e FROM Cliente e WHERE e.codigocliente = :cedula"), @NamedQuery(name = "Cliente.findByTipocodigocliente", query = "SELECT c FROM Cliente c WHERE c.tipocodigocliente = :tipocodigocliente order by c.razonsocialcliente"), @NamedQuery(name = "Cliente.findByRazonsocialcliente", query = "SELECT c FROM Cliente c WHERE c.razonsocialcliente = :razonsocialcliente order by c.razonsocialcliente"), @NamedQuery(name = "Cliente.findByNombrecomercialcliente", query = "SELECT c FROM Cliente c WHERE c.nombrecomercialcliente = :nombrecomercialcliente order by c.razonsocialcliente"), @NamedQuery(name = "Cliente.findByRepresentantelegalcliente", query = "SELECT c FROM Cliente c WHERE c.representantelegalcliente = :representantelegalcliente order by c.razonsocialcliente"), @NamedQuery(name = "Cliente.findByContactocliente", query = "SELECT c FROM Cliente c WHERE c.contactocliente = :contactocliente order by c.razonsocialcliente"), @NamedQuery(name = "Cliente.findByTelefonocliente", query = "SELECT c FROM Cliente c WHERE c.telefonocliente = :telefonocliente order by c.razonsocialcliente"), @NamedQuery(name = "Cliente.findByMovilcliente", query = "SELECT c FROM Cliente c WHERE c.movilcliente = :movilcliente order by c.razonsocialcliente"), @NamedQuery(name = "Cliente.findByEmailcliente", query = "SELECT c FROM Cliente c WHERE c.emailcliente = :emailcliente order by c.razonsocialcliente"), @NamedQuery(name = "Cliente.findByEstadocliente", query = "SELECT c FROM Cliente c WHERE c.estadocliente = :estadocliente order by c.razonsocialcliente"), @NamedQuery(name = "Cliente.findByDireccion", query = "SELECT c FROM Cliente c WHERE c.direccion = :direccion order by c.razonsocialcliente")})
/*     */ public class Cliente
/*     */   implements Serializable
/*     */ {
/*     */   @Column(name = "valorproyecto")
/*     */   private BigDecimal valorproyecto;
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idcliente")
/*     */   private Integer idcliente;
/*     */   @Size(max = 13)
/*     */   @Column(name = "codigocliente")
/*     */   private String codigocliente;
/*     */   @Size(max = 1)
/*     */   @Column(name = "tipocodigocliente")
/*     */   private String tipocodigocliente;
/*     */   @Size(max = 100)
/*     */   @Column(name = "razonsocialcliente")
/*     */   private String razonsocialcliente;
/*     */   @Size(max = 100)
/*     */   @Column(name = "nombrecomercialcliente")
/*     */   private String nombrecomercialcliente;
/*     */   @Size(max = 100)
/*     */   @Column(name = "representantelegalcliente")
/*     */   private String representantelegalcliente;
/*     */   @Size(max = 100)
/*     */   @Column(name = "contactocliente")
/*     */   private String contactocliente;
/*     */   @Size(max = 10)
/*     */   @Column(name = "telefonocliente")
/*     */   private String telefonocliente;
/*     */   @Size(max = 30)
/*     */   @Column(name = "fax")
/*     */   private String fax;
/*     */   @Size(max = 10)
/*     */   @Column(name = "movilcliente")
/*     */   private String movilcliente;
/*     */   @Size(max = 60)
/*     */   @Column(name = "emailcliente")
/*     */   private String emailcliente;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadocliente")
/*     */   private String estadocliente;
/*     */   @Size(max = 1000)
/*     */   @Column(name = "direccion")
/*     */   private String direccion;
/*     */   @Column(name = "facturacero")
/*     */   private Boolean facturacero;
/*     */   @JoinColumn(name = "idtipocliente", referencedColumnName = "idtipocliente")
/*     */   @ManyToOne
/*     */   private Tipocliente idtipocliente;
/*     */   @JoinColumn(name = "idcanton", referencedColumnName = "idcanton")
/*     */   @ManyToOne
/*     */   private Canton idcanton;
/*     */   
/*     */   public Cliente() {}
/*     */   
/*     */   public Cliente(Integer idcliente) {
/* 117 */     this.idcliente = idcliente;
/*     */   }
/*     */   
/*     */   public Integer getIdcliente() {
/* 121 */     return this.idcliente;
/*     */   }
/*     */   
/*     */   public void setIdcliente(Integer idcliente) {
/* 125 */     this.idcliente = idcliente;
/*     */   }
/*     */   
/*     */   public String getCodigocliente() {
/* 129 */     return this.codigocliente;
/*     */   }
/*     */   
/*     */   public void setCodigocliente(String codigocliente) {
/* 133 */     this.codigocliente = codigocliente;
/*     */   }
/*     */   
/*     */   public String getTipocodigocliente() {
/* 137 */     return this.tipocodigocliente;
/*     */   }
/*     */   
/*     */   public String getTipoS() {
/* 141 */     String tipo = "";
/* 142 */     if (this.tipocodigocliente != null && this.tipocodigocliente.equals("R")) {
/* 143 */       tipo = "RUC";
/* 144 */     } else if (this.tipocodigocliente != null && this.tipocodigocliente.equals("C")) {
/* 145 */       tipo = "CEDULA";
/*     */     } 
/* 147 */     return tipo;
/*     */   }
/*     */   
/*     */   public void setTipocodigocliente(String tipocodigocliente) {
/* 151 */     this.tipocodigocliente = tipocodigocliente;
/*     */   }
/*     */   
/*     */   public String getRazonsocialcliente() {
/* 155 */     return this.razonsocialcliente;
/*     */   }
/*     */   
/*     */   public void setRazonsocialcliente(String razonsocialcliente) {
/* 159 */     this.razonsocialcliente = Utilidades.quitaCaracteresEspeciales(razonsocialcliente);
/*     */   }
/*     */   
/*     */   public String getNombrecomercialcliente() {
/* 163 */     return this.nombrecomercialcliente;
/*     */   }
/*     */   
/*     */   public void setNombrecomercialcliente(String nombrecomercialcliente) {
/* 167 */     this.nombrecomercialcliente = Utilidades.quitaCaracteresEspeciales(nombrecomercialcliente);
/*     */   }
/*     */   
/*     */   public String getRepresentantelegalcliente() {
/* 171 */     return this.representantelegalcliente;
/*     */   }
/*     */   
/*     */   public void setRepresentantelegalcliente(String representantelegalcliente) {
/* 175 */     this.representantelegalcliente = Utilidades.quitaCaracteresEspeciales(representantelegalcliente);
/*     */   }
/*     */   
/*     */   public String getContactocliente() {
/* 179 */     return this.contactocliente;
/*     */   }
/*     */   
/*     */   public void setContactocliente(String contactocliente) {
/* 183 */     this.contactocliente = Utilidades.quitaCaracteresEspeciales(contactocliente);
/*     */   }
/*     */   
/*     */   public String getTelefonocliente() {
/* 187 */     return this.telefonocliente;
/*     */   }
/*     */   
/*     */   public void setTelefonocliente(String telefonocliente) {
/* 191 */     this.telefonocliente = telefonocliente;
/*     */   }
/*     */   
/*     */   public String getMovilcliente() {
/* 195 */     return this.movilcliente;
/*     */   }
/*     */   
/*     */   public void setMovilcliente(String movilcliente) {
/* 199 */     this.movilcliente = movilcliente;
/*     */   }
/*     */   
/*     */   public String getEmailcliente() {
/* 203 */     return this.emailcliente;
/*     */   }
/*     */   
/*     */   public void setEmailcliente(String emailcliente) {
/* 207 */     this.emailcliente = emailcliente;
/*     */   }
/*     */   
/*     */   public String getEstadocliente() {
/* 211 */     return this.estadocliente;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/* 215 */     String estado = "";
/* 216 */     if (this.estadocliente != null && this.estadocliente.equals("IN")) {
/* 217 */       estado = "INACTIVO";
/* 218 */     } else if (this.estadocliente != null && this.estadocliente.equals("AC")) {
/* 219 */       estado = "ACTIVO";
/*     */     } 
/* 221 */     return estado;
/*     */   }
/*     */   
/*     */   public void setEstadocliente(String estadocliente) {
/* 225 */     this.estadocliente = estadocliente;
/*     */   }
/*     */   
/*     */   public String getDireccion() {
/* 229 */     return this.direccion;
/*     */   }
/*     */   
/*     */   public void setDireccion(String direccion) {
/* 233 */     this.direccion = Utilidades.quitaCaracteresEspeciales(direccion);
/*     */   }
/*     */   
/*     */   public Tipocliente getIdtipocliente() {
/* 237 */     return this.idtipocliente;
/*     */   }
/*     */   
/*     */   public void setIdtipocliente(Tipocliente idtipocliente) {
/* 241 */     this.idtipocliente = idtipocliente;
/*     */   }
/*     */   
/*     */   public String getFax() {
/* 245 */     return this.fax;
/*     */   }
/*     */   
/*     */   public void setFax(String fax) {
/* 249 */     this.fax = fax;
/*     */   }
/*     */   
/*     */   public Canton getIdcanton() {
/* 253 */     return this.idcanton;
/*     */   }
/*     */   
/*     */   public void setIdcanton(Canton idcanton) {
/* 257 */     this.idcanton = idcanton;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 262 */     int hash = 0;
/* 263 */     hash += (this.idcliente != null) ? this.idcliente.hashCode() : 0;
/* 264 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 270 */     if (!(object instanceof Cliente)) {
/* 271 */       return false;
/*     */     }
/* 273 */     Cliente other = (Cliente)object;
/* 274 */     if ((this.idcliente == null && other.idcliente != null) || (this.idcliente != null && !this.idcliente.equals(other.idcliente))) {
/* 275 */       return false;
/*     */     }
/* 277 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 282 */     return "BS.Produccion.Entidades.Cliente[ idcliente=" + this.idcliente + " ]";
/*     */   }
/*     */   
/*     */   public BigDecimal getValorproyecto() {
/* 286 */     return this.valorproyecto;
/*     */   }
/*     */   
/*     */   public void setValorproyecto(BigDecimal valorproyecto) {
/* 290 */     this.valorproyecto = valorproyecto;
/*     */   }
/*     */   
/*     */   public Boolean getFacturacero() {
/* 294 */     return this.facturacero;
/*     */   }
/*     */   
/*     */   public void setFacturacero(Boolean facturacero) {
/* 298 */     this.facturacero = facturacero;
/*     */   }
/*     */   
/*     */   public String obtenerNombreCodigo() {
/* 302 */     String nombre1 = this.nombrecomercialcliente;
/* 303 */     String nombre2 = this.codigocliente;
/* 304 */     String nombrecodigo = nombre1 + " / " + nombre2;
/* 305 */     return nombrecodigo;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Cliente.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */