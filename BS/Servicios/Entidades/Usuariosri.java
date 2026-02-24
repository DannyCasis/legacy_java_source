/*     */ package BS.Servicios.Entidades;
/*     */ 
/*     */ import BS.Seguridad.Entidades.Usuario;
/*     */ import BS.Sri.Entidades.Comprobanteautorizado;
/*     */ import java.io.Serializable;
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "usuariosri", schema = "servicios")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Usuariosri.findAll", query = "SELECT u FROM Usuariosri u order by u.idusuario.username, u.idpuntoemision.idestablecimiento.idestacion.nombreestacion"), @NamedQuery(name = "Usuariosri.findByIdusuariosri", query = "SELECT u FROM Usuariosri u WHERE u.idusuariosri = :idusuariosri"), @NamedQuery(name = "Usuariosri.findByNombreusuariosri", query = "SELECT u FROM Usuariosri u WHERE LOWER(TRIM(u.nombreusuariosri)) = :nombreusuariosri"), @NamedQuery(name = "Usuariosri.findByUsuarioSerie", query = "SELECT u FROM Usuariosri u WHERE u.idusuario.id = :idusuario and u.idpuntoemision.idpuntoemision = :idpuntoemision"), @NamedQuery(name = "Usuariosri.findByIdUsuario", query = "SELECT u FROM Usuariosri u WHERE u.idusuario.id = :idusuario"), @NamedQuery(name = "Usuariosri.findByEstablecimientousuariosri", query = "SELECT u FROM Usuariosri u WHERE u.establecimientousuariosri = :establecimientousuariosri"), @NamedQuery(name = "Usuariosri.findByPuntoemisionusuariosri", query = "SELECT u FROM Usuariosri u WHERE u.puntoemisionusuariosri = :puntoemisionusuariosri"), @NamedQuery(name = "Usuariosri.findByCodigosriusuariosri", query = "SELECT u FROM Usuariosri u WHERE u.codigosriusuariosri = :codigosriusuariosri"), @NamedQuery(name = "Usuariosri.findByEstadousuariosri", query = "SELECT u FROM Usuariosri u WHERE u.estadousuariosri = :estadousuariosri"), @NamedQuery(name = "Usuariosri.findByIdcomprobanteautorizado", query = "SELECT u FROM Usuariosri u WHERE u.idcomprobanteautorizado.idcomprobanteautorizado = :idcomprobanteautorizado")})
/*     */ public class Usuariosri
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idusuariosri")
/*     */   private Integer idusuariosri;
/*     */   @Size(max = 20)
/*     */   @Column(name = "nombreusuariosri")
/*     */   private String nombreusuariosri;
/*     */   @Size(max = 3)
/*     */   @Column(name = "establecimientousuariosri")
/*     */   private String establecimientousuariosri;
/*     */   @Size(max = 3)
/*     */   @Column(name = "puntoemisionusuariosri")
/*     */   private String puntoemisionusuariosri;
/*     */   @Size(max = 2)
/*     */   @Column(name = "codigosriusuariosri")
/*     */   private String codigosriusuariosri;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadousuariosri")
/*     */   private String estadousuariosri;
/*     */   @JoinColumn(name = "idpuntoemision", referencedColumnName = "idpuntoemision")
/*     */   @ManyToOne
/*     */   private Puntoemision idpuntoemision;
/*     */   @JoinColumn(name = "idcomprobanteautorizado", referencedColumnName = "idcomprobanteautorizado")
/*     */   @ManyToOne
/*     */   private Comprobanteautorizado idcomprobanteautorizado;
/*     */   @JoinColumn(name = "idusuario", referencedColumnName = "id")
/*     */   @ManyToOne
/*     */   private Usuario idusuario;
/*     */   
/*     */   public Usuariosri() {}
/*     */   
/*     */   public Usuariosri(Integer idusuariosri) {
/*  88 */     this.idusuariosri = idusuariosri;
/*     */   }
/*     */   
/*     */   public Integer getIdusuariosri() {
/*  92 */     return this.idusuariosri;
/*     */   }
/*     */   
/*     */   public void setIdusuariosri(Integer idusuariosri) {
/*  96 */     this.idusuariosri = idusuariosri;
/*     */   }
/*     */   
/*     */   public String getNombreusuariosri() {
/* 100 */     return this.nombreusuariosri;
/*     */   }
/*     */   
/*     */   public void setNombreusuariosri(String nombreusuariosri) {
/* 104 */     this.nombreusuariosri = nombreusuariosri;
/*     */   }
/*     */   
/*     */   public String getEstablecimientousuariosri() {
/* 108 */     return this.establecimientousuariosri;
/*     */   }
/*     */   
/*     */   public void setEstablecimientousuariosri(String establecimientousuariosri) {
/* 112 */     this.establecimientousuariosri = establecimientousuariosri;
/*     */   }
/*     */   
/*     */   public String getPuntoemisionusuariosri() {
/* 116 */     return this.puntoemisionusuariosri;
/*     */   }
/*     */   
/*     */   public void setPuntoemisionusuariosri(String puntoemisionusuariosri) {
/* 120 */     this.puntoemisionusuariosri = puntoemisionusuariosri;
/*     */   }
/*     */   
/*     */   public String getCodigosriusuariosri() {
/* 124 */     return this.codigosriusuariosri;
/*     */   }
/*     */   
/*     */   public void setCodigosriusuariosri(String codigosriusuariosri) {
/* 128 */     this.codigosriusuariosri = codigosriusuariosri;
/*     */   }
/*     */   
/*     */   public String getEstadousuariosri() {
/* 132 */     return this.estadousuariosri;
/*     */   }
/*     */   
/*     */   public void setEstadousuariosri(String estadousuariosri) {
/* 136 */     this.estadousuariosri = estadousuariosri;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/* 140 */     String estado = "ACTIVO";
/* 141 */     if (this.estadousuariosri.equals("IN")) {
/* 142 */       estado = "INACTIVO";
/*     */     }
/* 144 */     return estado;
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
/*     */   public Puntoemision getIdpuntoemision() {
/* 156 */     return this.idpuntoemision;
/*     */   }
/*     */   
/*     */   public void setIdpuntoemision(Puntoemision idpuntoemision) {
/* 160 */     this.idpuntoemision = idpuntoemision;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 165 */     int hash = 0;
/* 166 */     hash += (this.idusuariosri != null) ? this.idusuariosri.hashCode() : 0;
/* 167 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 173 */     if (!(object instanceof Usuariosri)) {
/* 174 */       return false;
/*     */     }
/* 176 */     Usuariosri other = (Usuariosri)object;
/* 177 */     if ((this.idusuariosri == null && other.idusuariosri != null) || (this.idusuariosri != null && !this.idusuariosri.equals(other.idusuariosri))) {
/* 178 */       return false;
/*     */     }
/* 180 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 185 */     return "BS.Servicios.Entidades.Usuariosri[ idusuariosri=" + this.idusuariosri + " ]";
/*     */   }
/*     */   
/*     */   public Comprobanteautorizado getIdcomprobanteautorizado() {
/* 189 */     return this.idcomprobanteautorizado;
/*     */   }
/*     */   
/*     */   public void setIdcomprobanteautorizado(Comprobanteautorizado idcomprobanteautorizado) {
/* 193 */     this.idcomprobanteautorizado = idcomprobanteautorizado;
/*     */   }
/*     */   
/*     */   public Usuario getIdusuario() {
/* 197 */     return this.idusuario;
/*     */   }
/*     */   
/*     */   public void setIdusuario(Usuario idusuario) {
/* 201 */     this.idusuario = idusuario;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Usuariosri.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */