/*     */ package BS.Seguridad.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import java.io.Serializable;
/*     */ import java.util.Date;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.Cacheable;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.Entity;
/*     */ import javax.persistence.Id;
/*     */ import javax.persistence.NamedQueries;
/*     */ import javax.persistence.NamedQuery;
/*     */ import javax.persistence.Table;
/*     */ import javax.persistence.Temporal;
/*     */ import javax.persistence.TemporalType;
/*     */ import javax.validation.constraints.NotNull;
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "auditoria", schema = "seguridad")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Auditoria.findAll", query = "SELECT a FROM Auditoria a"), @NamedQuery(name = "Auditoria.findByFecha", query = "SELECT a FROM Auditoria a WHERE a.fecha = :fecha"), @NamedQuery(name = "Auditoria.findByNombreusuario", query = "SELECT a FROM Auditoria a WHERE a.nombreusuario = :nombreusuario"), @NamedQuery(name = "Auditoria.findByAccion", query = "SELECT a FROM Auditoria a WHERE a.accion = :accion"), @NamedQuery(name = "Auditoria.findByIp", query = "SELECT a FROM Auditoria a WHERE a.ip = :ip"), @NamedQuery(name = "Auditoria.findByRegnuevo", query = "SELECT a FROM Auditoria a WHERE a.regnuevo = :regnuevo"), @NamedQuery(name = "Auditoria.findByTabla", query = "SELECT a FROM Auditoria a WHERE a.tabla = :tabla"), @NamedQuery(name = "Auditoria.findByReganterior", query = "SELECT a FROM Auditoria a WHERE a.reganterior = :reganterior")})
/*     */ public class Auditoria
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "idacciones")
/*     */   private String idacciones;
/*     */   @Column(name = "fecha")
/*     */   @Temporal(TemporalType.TIMESTAMP)
/*     */   private Date fecha;
/*     */   @Size(max = 30)
/*     */   @Column(name = "nombreusuario")
/*     */   private String nombreusuario;
/*     */   @Size(max = 100)
/*     */   @Column(name = "accion")
/*     */   private String accion;
/*     */   @Size(max = 100)
/*     */   @Column(name = "ip")
/*     */   private String ip;
/*     */   @Size(max = 2147483647)
/*     */   @Column(name = "regnuevo")
/*     */   private String regnuevo;
/*     */   @Size(max = 50)
/*     */   @Column(name = "tabla")
/*     */   private String tabla;
/*     */   @Size(max = 2147483647)
/*     */   @Column(name = "reganterior")
/*     */   private String reganterior;
/*     */   @Size(max = 5000)
/*     */   @Column(name = "datosobjeto")
/*     */   private String datosobjeto;
/*     */   
/*     */   public Auditoria() {}
/*     */   
/*     */   public Auditoria(String idacciones) {
/*  86 */     this.idacciones = idacciones;
/*     */   }
/*     */   
/*     */   public String getIdacciones() {
/*  90 */     return this.idacciones;
/*     */   }
/*     */   
/*     */   public void setIdacciones(String idacciones) {
/*  94 */     this.idacciones = idacciones;
/*     */   }
/*     */   
/*     */   public Date getFecha() {
/*  98 */     return this.fecha;
/*     */   }
/*     */   
/*     */   public void setFecha(Date fecha) {
/* 102 */     this.fecha = fecha;
/*     */   }
/*     */   
/*     */   public String getNombreusuario() {
/* 106 */     return this.nombreusuario;
/*     */   }
/*     */   
/*     */   public void setNombreusuario(String nombreusuario) {
/* 110 */     this.nombreusuario = nombreusuario;
/*     */   }
/*     */   
/*     */   public String getAccion() {
/* 114 */     return this.accion;
/*     */   }
/*     */   
/*     */   public void setAccion(String accion) {
/* 118 */     this.accion = Utilidades.quitaCaracteresEspeciales(accion);
/*     */   }
/*     */   
/*     */   public String getIp() {
/* 122 */     return this.ip;
/*     */   }
/*     */   
/*     */   public void setIp(String ip) {
/* 126 */     this.ip = ip;
/*     */   }
/*     */   
/*     */   public String getRegnuevo() {
/* 130 */     return this.regnuevo;
/*     */   }
/*     */   
/*     */   public void setRegnuevo(String regnuevo) {
/* 134 */     this.regnuevo = Utilidades.quitaCaracteresEspeciales(regnuevo);
/*     */   }
/*     */   
/*     */   public String getTabla() {
/* 138 */     return this.tabla;
/*     */   }
/*     */   
/*     */   public void setTabla(String tabla) {
/* 142 */     this.tabla = tabla;
/*     */   }
/*     */   
/*     */   public String getReganterior() {
/* 146 */     return this.reganterior;
/*     */   }
/*     */   
/*     */   public void setReganterior(String reganterior) {
/* 150 */     this.reganterior = Utilidades.quitaCaracteresEspeciales(reganterior);
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 155 */     int hash = 0;
/* 156 */     hash += (this.idacciones != null) ? this.idacciones.hashCode() : 0;
/* 157 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 163 */     if (!(object instanceof Auditoria)) {
/* 164 */       return false;
/*     */     }
/* 166 */     Auditoria other = (Auditoria)object;
/* 167 */     if ((this.idacciones == null && other.idacciones != null) || (this.idacciones != null && !this.idacciones.equals(other.idacciones))) {
/* 168 */       return false;
/*     */     }
/* 170 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 175 */     return getFecha().toString() + " / " + getAccion();
/*     */   }
/*     */   
/*     */   public String getDatosobjeto() {
/* 179 */     return this.datosobjeto;
/*     */   }
/*     */   
/*     */   public void setDatosobjeto(String datosobjeto) {
/* 183 */     this.datosobjeto = datosobjeto;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Seguridad\Entidades\Auditoria.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */