/*     */ package BS.Produccion.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import java.io.Serializable;
/*     */ import java.math.BigDecimal;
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
/*     */ import javax.persistence.Table;
/*     */ import javax.persistence.Temporal;
/*     */ import javax.persistence.TemporalType;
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "parametros", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Parametros.findAll", query = "SELECT p FROM Parametros p"), @NamedQuery(name = "Parametros.findByIdparametro", query = "SELECT p FROM Parametros p WHERE p.idparametro = :idparametro"), @NamedQuery(name = "Parametros.findByDescripcionparametro", query = "SELECT p FROM Parametros p WHERE p.descripcionparametro = :descripcionparametro and p.estadoparametro='AC'"), @NamedQuery(name = "Parametros.findByValores", query = "SELECT p FROM Parametros p WHERE p.valores = :valores"), @NamedQuery(name = "Parametros.findByFechas", query = "SELECT p FROM Parametros p WHERE p.fechas = :fechas"), @NamedQuery(name = "Parametros.findByConstantes", query = "SELECT p FROM Parametros p WHERE p.constantes = :constantes"), @NamedQuery(name = "Parametros.findByEstadoparametro", query = "SELECT p FROM Parametros p WHERE p.estadoparametro = :estadoparametro")})
/*     */ public class Parametros
/*     */   implements Serializable
/*     */ {
/*     */   @JoinColumn(name = "idestacion", referencedColumnName = "idestacion")
/*     */   @ManyToOne
/*     */   private Estacion idestacion;
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idparametro")
/*     */   private Integer idparametro;
/*     */   @Size(max = 100)
/*     */   @Column(name = "descripcionparametro")
/*     */   private String descripcionparametro;
/*     */   @Column(name = "valores")
/*     */   private BigDecimal valores;
/*     */   @Column(name = "fechas")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechas;
/*     */   @Size(max = 100)
/*     */   @Column(name = "constantes")
/*     */   private String constantes;
/*     */   @Size(max = 20)
/*     */   @Column(name = "estadoparametro")
/*     */   private String estadoparametro;
/*     */   
/*     */   public Parametros() {}
/*     */   
/*     */   public Parametros(Integer idparametro) {
/*  76 */     this.idparametro = idparametro;
/*     */   }
/*     */   
/*     */   public Integer getIdparametro() {
/*  80 */     return this.idparametro;
/*     */   }
/*     */   
/*     */   public void setIdparametro(Integer idparametro) {
/*  84 */     this.idparametro = idparametro;
/*     */   }
/*     */   
/*     */   public String getDescripcionparametro() {
/*  88 */     return this.descripcionparametro;
/*     */   }
/*     */   
/*     */   public void setDescripcionparametro(String descripcionparametro) {
/*  92 */     this.descripcionparametro = Utilidades.quitaCaracteresEspeciales(descripcionparametro);
/*     */   }
/*     */   
/*     */   public BigDecimal getValores() {
/*  96 */     return this.valores;
/*     */   }
/*     */   
/*     */   public void setValores(BigDecimal valores) {
/* 100 */     this.valores = valores;
/*     */   }
/*     */   
/*     */   public Date getFechas() {
/* 104 */     return this.fechas;
/*     */   }
/*     */   
/*     */   public void setFechas(Date fechas) {
/* 108 */     this.fechas = fechas;
/*     */   }
/*     */   
/*     */   public String getConstantes() {
/* 112 */     return this.constantes;
/*     */   }
/*     */   
/*     */   public void setConstantes(String constantes) {
/* 116 */     this.constantes = constantes;
/*     */   }
/*     */   
/*     */   public String getEstadoparametro() {
/* 120 */     return this.estadoparametro;
/*     */   }
/*     */   
/*     */   public void setEstadoparametro(String estadoparametro) {
/* 124 */     this.estadoparametro = estadoparametro;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 129 */     int hash = 0;
/* 130 */     hash += (this.idparametro != null) ? this.idparametro.hashCode() : 0;
/* 131 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 137 */     if (!(object instanceof Parametros)) {
/* 138 */       return false;
/*     */     }
/* 140 */     Parametros other = (Parametros)object;
/* 141 */     if ((this.idparametro == null && other.idparametro != null) || (this.idparametro != null && !this.idparametro.equals(other.idparametro))) {
/* 142 */       return false;
/*     */     }
/* 144 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 149 */     return "BS.Produccion.Entidades.Parametros[ idparametro=" + this.idparametro + " ]";
/*     */   }
/*     */   
/*     */   public Estacion getIdestacion() {
/* 153 */     return this.idestacion;
/*     */   }
/*     */   
/*     */   public void setIdestacion(Estacion idestacion) {
/* 157 */     this.idestacion = idestacion;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Parametros.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */