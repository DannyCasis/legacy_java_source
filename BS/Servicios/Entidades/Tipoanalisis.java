/*     */ package BS.Servicios.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import java.io.Serializable;
/*     */ import java.math.BigDecimal;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "tipoanalisis", schema = "servicios")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Tipoanalisis.findAll", query = "SELECT t FROM Tipoanalisis t order by t.estado asc,t.idcategorialab.idlaboratorio.idestacion.nombreestacion, t.idcategorialab.idlaboratorio.nombrelaboratorio, t.idcategorialab.nombre,t.nombre"), @NamedQuery(name = "Tipoanalisis.findByIdtipoanalisis", query = "SELECT t FROM Tipoanalisis t WHERE t.idtipoanalisis = :idtipoanalisis"), @NamedQuery(name = "Tipoanalisis.findbyNombreCategoria", query = "SELECT t FROM Tipoanalisis t WHERE t.idcategorialab.idcategorialab = :idcategorialab and t.nombre = :nombre"), @NamedQuery(name = "Tipoanalisis.findbyEstadoCategoria", query = "SELECT t FROM Tipoanalisis t WHERE t.idcategorialab.idcategorialab = :idcategorialab and t.estado = :estado order by t.nombre"), @NamedQuery(name = "Tipoanalisis.findByEstadoEstacion", query = "SELECT t FROM Tipoanalisis t WHERE t.estado = :estado and t.idcategorialab.idlaboratorio.idestacion.idestacion = :idestacion order by t.idcategorialab.idlaboratorio.nombrelaboratorio, t.idcategorialab.nombre, t.nombre"), @NamedQuery(name = "Tipoanalisis.findByEstadoEstacionLab", query = "SELECT t FROM Tipoanalisis t WHERE t.estado = :estado and t.idcategorialab.idlaboratorio.idestacion.idestacion = :idestacion and t.idcategorialab.idlaboratorio.idlaboratorio = :idlab order by t.idcategorialab.nombre, t.nombre"), @NamedQuery(name = "Tipoanalisis.findByEstadoEstacionLabTipo", query = "SELECT t FROM Tipoanalisis t WHERE t.estado = :estado and t.idcategorialab.idlaboratorio.idestacion.idestacion = :idestacion and t.idcategorialab.idlaboratorio.idlaboratorio = :idlab and t.idcategorialab.idcategorialab = :idtipo order by t.nombre"), @NamedQuery(name = "Tipoanalisis.findByDescripciontipoanalisis", query = "SELECT t FROM Tipoanalisis t WHERE t.descripciontipoanalisis = :descripciontipoanalisis"), @NamedQuery(name = "Tipoanalisis.findByEstadotipoanalisis", query = "SELECT t FROM Tipoanalisis t WHERE t.estado = :estado order by t.idcategorialab.idlaboratorio.idestacion.nombreestacion, t.idcategorialab.idlaboratorio.nombrelaboratorio, t.idcategorialab.nombre, t.nombre")})
/*     */ public class Tipoanalisis
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idtipoanalisis")
/*     */   private Integer idtipoanalisis;
/*     */   @Size(max = 100)
/*     */   @Column(name = "descripciontipoanalisis")
/*     */   private String descripciontipoanalisis;
/*     */   @Column(name = "estado")
/*     */   private Boolean estado;
/*     */   @Column(name = "recursosobligatorios")
/*     */   private Boolean recursosobligatorios;
/*     */   @Column(name = "modificaprecio")
/*     */   private Boolean modificaprecio;
/*     */   @Size(max = 200)
/*     */   @Column(name = "nombre")
/*     */   private String nombre;
/*     */   @Column(name = "valor")
/*     */   private BigDecimal valor;
/*     */   @OneToMany(mappedBy = "idtipoanalisis")
/*     */   private Collection<Analisis> analisisCollection;
/*     */   @JoinColumn(name = "idcategorialab", referencedColumnName = "idcategorialab")
/*     */   @ManyToOne
/*     */   private Categorialab idcategorialab;
/*     */   
/*     */   public Tipoanalisis() {}
/*     */   
/*     */   public Tipoanalisis(Integer idtipoanalisis) {
/*  91 */     this.idtipoanalisis = idtipoanalisis;
/*     */   }
/*     */   
/*     */   public Integer getIdtipoanalisis() {
/*  95 */     return this.idtipoanalisis;
/*     */   }
/*     */   
/*     */   public void setIdtipoanalisis(Integer idtipoanalisis) {
/*  99 */     this.idtipoanalisis = idtipoanalisis;
/*     */   }
/*     */   
/*     */   public String getDescripciontipoanalisis() {
/* 103 */     return Utilidades.quitaCaracteresEspeciales(this.descripciontipoanalisis);
/*     */   }
/*     */   
/*     */   public void setDescripciontipoanalisis(String descripciontipoanalisis) {
/* 107 */     this.descripciontipoanalisis = Utilidades.quitaCaracteresEspeciales(descripciontipoanalisis);
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Analisis> getAnalisisCollection() {
/* 112 */     return this.analisisCollection;
/*     */   }
/*     */   
/*     */   public void setAnalisisCollection(Collection<Analisis> analisisCollection) {
/* 116 */     this.analisisCollection = analisisCollection;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/* 120 */     String estadoS = "ACTIVO";
/* 121 */     if (this.estado != null && !this.estado.booleanValue()) {
/* 122 */       estadoS = "INACTIVO";
/*     */     }
/* 124 */     return estadoS;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 129 */     int hash = 0;
/* 130 */     hash += (this.idtipoanalisis != null) ? this.idtipoanalisis.hashCode() : 0;
/* 131 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 137 */     if (!(object instanceof Tipoanalisis)) {
/* 138 */       return false;
/*     */     }
/* 140 */     Tipoanalisis other = (Tipoanalisis)object;
/* 141 */     if ((this.idtipoanalisis == null && other.idtipoanalisis != null) || (this.idtipoanalisis != null && !this.idtipoanalisis.equals(other.idtipoanalisis))) {
/* 142 */       return false;
/*     */     }
/* 144 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 149 */     return "BS.Servicios.Entidades.Tipoanalisis[ idtipoanalisis=" + this.idtipoanalisis + " ]";
/*     */   }
/*     */   
/*     */   public Boolean getRecursosobligatorios() {
/* 153 */     return this.recursosobligatorios;
/*     */   }
/*     */   
/*     */   public void setRecursosobligatorios(Boolean recursosobligatorios) {
/* 157 */     this.recursosobligatorios = recursosobligatorios;
/*     */   }
/*     */   
/*     */   public Boolean getModificaprecio() {
/* 161 */     return this.modificaprecio;
/*     */   }
/*     */   
/*     */   public void setModificaprecio(Boolean modificaprecio) {
/* 165 */     this.modificaprecio = modificaprecio;
/*     */   }
/*     */ 
/*     */   
/*     */   public Boolean getEstado() {
/* 170 */     return this.estado;
/*     */   }
/*     */   
/*     */   public void setEstado(Boolean estado) {
/* 174 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public String getNombre() {
/* 178 */     return Utilidades.quitaCaracteresEspeciales(this.nombre);
/*     */   }
/*     */   
/*     */   public void setNombre(String nombre) {
/* 182 */     this.nombre = Utilidades.quitaCaracteresEspeciales(nombre);
/*     */   }
/*     */   
/*     */   public BigDecimal getValor() {
/* 186 */     return this.valor;
/*     */   }
/*     */   
/*     */   public void setValor(BigDecimal valor) {
/* 190 */     this.valor = valor;
/*     */   }
/*     */   
/*     */   public Categorialab getIdcategorialab() {
/* 194 */     return this.idcategorialab;
/*     */   }
/*     */   
/*     */   public void setIdcategorialab(Categorialab idcategorialab) {
/* 198 */     this.idcategorialab = idcategorialab;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Tipoanalisis.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */