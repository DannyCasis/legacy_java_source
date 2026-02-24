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
/*     */ import javax.persistence.Lob;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "laboratorio", schema = "servicios")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Laboratorio.findAll", query = "SELECT l FROM Laboratorio l ORDER BY l.idestacion.nombreestacion,l.estadolaboratorio,l.codlaboratorio,l.nombrelaboratorio"), @NamedQuery(name = "Laboratorio.findByIdlaboratorio", query = "SELECT l FROM Laboratorio l WHERE l.idlaboratorio = :idlaboratorio"), @NamedQuery(name = "Laboratorio.findByIdsubproceso", query = "SELECT l FROM Laboratorio l WHERE l.idsubproceso = :idsubproceso and l.estadolaboratorio = 'AC'"), @NamedQuery(name = "Laboratorio.findByCodlaboratorio", query = "SELECT l FROM Laboratorio l WHERE l.codlaboratorio = :codlaboratorio"), @NamedQuery(name = "Laboratorio.findByNombrelaboratorio", query = "SELECT l FROM Laboratorio l WHERE l.nombrelaboratorio = :nombrelaboratorio"), @NamedQuery(name = "Laboratorio.findByCodlaboratorioEst", query = "SELECT l FROM Laboratorio l WHERE l.codlaboratorio = :codlaboratorio and l.idestacion.idestacion = :idestacion"), @NamedQuery(name = "Laboratorio.findByNombrelaboratorioEst", query = "SELECT l FROM Laboratorio l WHERE l.nombrelaboratorio = :nombrelaboratorio and l.idestacion.idestacion = :idestacion"), @NamedQuery(name = "Laboratorio.findByEstadolaboratorio", query = "SELECT l FROM Laboratorio l WHERE l.estadolaboratorio = :estadolaboratorio"), @NamedQuery(name = "Laboratorio.obtenerMaximoNumEstacion", query = "SELECT count(o.idlaboratorio) FROM Laboratorio o WHERE o.idestacion.idestacion = :idestacion"), @NamedQuery(name = "Laboratorio.countLabsEstacion", query = "SELECT count(l.idlaboratorio) FROM Laboratorio l where l.idestacion.idestacion = :idestacion"), @NamedQuery(name = "Laboratorio.findByEstadoEstacion", query = "SELECT l FROM Laboratorio l WHERE l.estadolaboratorio = :estadolaboratorio and l.idestacion.idestacion = :idestacion"), @NamedQuery(name = "Laboratorio.findByIdestacion", query = "SELECT l FROM Laboratorio l WHERE l.idestacion.idestacion = :idestacion")})
/*     */ public class Laboratorio
/*     */   implements Serializable
/*     */ {
/*     */   @Column(name = "idsubproceso")
/*     */   private Integer idsubproceso;
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idlaboratorio")
/*     */   private Integer idlaboratorio;
/*     */   @Size(max = 50)
/*     */   @Column(name = "codlaboratorio")
/*     */   private String codlaboratorio;
/*     */   @Size(max = 200)
/*     */   @Column(name = "nombrelaboratorio")
/*     */   private String nombrelaboratorio;
/*     */   @Size(max = 200)
/*     */   @Column(name = "nombredpto")
/*     */   private String nombredpto;
/*     */   @Size(max = 250)
/*     */   @Column(name = "codigo")
/*     */   private String codigo;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadolaboratorio")
/*     */   private String estadolaboratorio;
/*     */   @Lob
/*     */   @Column(name = "logo")
/*     */   private byte[] logo;
/*     */   @JoinColumn(name = "idestacion", referencedColumnName = "idestacion")
/*     */   @ManyToOne
/*     */   private Estacion idestacion;
/*     */   @OneToMany(mappedBy = "idlaboratorio")
/*     */   private Collection<Analisis> analisisCollection;
/*     */   
/*     */   public Laboratorio() {}
/*     */   
/*     */   public Laboratorio(Integer idlaboratorio) {
/* 102 */     this.idlaboratorio = idlaboratorio;
/*     */   }
/*     */   
/*     */   public Integer getIdlaboratorio() {
/* 106 */     return this.idlaboratorio;
/*     */   }
/*     */   
/*     */   public void setIdlaboratorio(Integer idlaboratorio) {
/* 110 */     this.idlaboratorio = idlaboratorio;
/*     */   }
/*     */   
/*     */   public String getCodlaboratorio() {
/* 114 */     return Utilidades.quitaCaracteresEspeciales(this.codlaboratorio);
/*     */   }
/*     */   
/*     */   public void setCodlaboratorio(String codlaboratorio) {
/* 118 */     this.codlaboratorio = Utilidades.quitaCaracteresEspeciales(codlaboratorio);
/*     */   }
/*     */   
/*     */   public String getNombrelaboratorio() {
/* 122 */     return Utilidades.quitaCaracteresEspeciales(this.nombrelaboratorio);
/*     */   }
/*     */   
/*     */   public void setNombrelaboratorio(String nombrelaboratorio) {
/* 126 */     this.nombrelaboratorio = Utilidades.quitaCaracteresEspeciales(nombrelaboratorio);
/*     */   }
/*     */   
/*     */   public String getNombredpto() {
/* 130 */     return Utilidades.quitaCaracteresEspeciales(this.nombredpto);
/*     */   }
/*     */   
/*     */   public void setNombredpto(String nombredpto) {
/* 134 */     this.nombredpto = Utilidades.quitaCaracteresEspeciales(nombredpto);
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/* 138 */     String estado = "ACTIVO";
/* 139 */     if (this.estadolaboratorio.equals("IN")) {
/* 140 */       estado = "INACTIVO";
/*     */     }
/* 142 */     return estado;
/*     */   }
/*     */   
/*     */   public String getEstadolaboratorio() {
/* 146 */     return this.estadolaboratorio;
/*     */   }
/*     */   
/*     */   public void setEstadolaboratorio(String estadolaboratorio) {
/* 150 */     this.estadolaboratorio = estadolaboratorio;
/*     */   }
/*     */   
/*     */   public Estacion getIdestacion() {
/* 154 */     return this.idestacion;
/*     */   }
/*     */   
/*     */   public void setIdestacion(Estacion idestacion) {
/* 158 */     this.idestacion = idestacion;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Analisis> getAnalisisCollection() {
/* 163 */     return this.analisisCollection;
/*     */   }
/*     */   
/*     */   public void setAnalisisCollection(Collection<Analisis> analisisCollection) {
/* 167 */     this.analisisCollection = analisisCollection;
/*     */   }
/*     */   
/*     */   public byte[] getLogo() {
/* 171 */     return this.logo;
/*     */   }
/*     */   
/*     */   public void setLogo(byte[] logo) {
/* 175 */     this.logo = logo;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 180 */     int hash = 0;
/* 181 */     hash += (this.idlaboratorio != null) ? this.idlaboratorio.hashCode() : 0;
/* 182 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 188 */     if (!(object instanceof Laboratorio)) {
/* 189 */       return false;
/*     */     }
/* 191 */     Laboratorio other = (Laboratorio)object;
/* 192 */     if ((this.idlaboratorio == null && other.idlaboratorio != null) || (this.idlaboratorio != null && !this.idlaboratorio.equals(other.idlaboratorio))) {
/* 193 */       return false;
/*     */     }
/* 195 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 200 */     return "BS.Servicios.Entidades.Laboratorio[ idlaboratorio=" + this.idlaboratorio + " ]";
/*     */   }
/*     */   
/*     */   public Integer getIdsubproceso() {
/* 204 */     return this.idsubproceso;
/*     */   }
/*     */   
/*     */   public void setIdsubproceso(Integer idsubproceso) {
/* 208 */     this.idsubproceso = idsubproceso;
/*     */   }
/*     */   
/*     */   public String getCodigo() {
/* 212 */     return Utilidades.quitaCaracteresEspeciales(this.codigo);
/*     */   }
/*     */   
/*     */   public void setCodigo(String codigo) {
/* 216 */     this.codigo = Utilidades.quitaCaracteresEspeciales(codigo);
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Laboratorio.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */