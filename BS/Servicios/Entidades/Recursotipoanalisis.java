/*     */ package BS.Servicios.Entidades;
/*     */ 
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "recursotipoanalisis", schema = "servicios")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Recursotipoanalisis.findAll", query = "SELECT r FROM Recursotipoanalisis r order by r.idrecurso.nombre"), @NamedQuery(name = "Recursotipoanalisis.findByIdrecursotipoanalisis", query = "SELECT r FROM Recursotipoanalisis r WHERE r.idrecursotipoanalisis = :idrecursotipoanalisis"), @NamedQuery(name = "Recursotipoanalisis.findByIdtipoanalisis", query = "SELECT r FROM Recursotipoanalisis r WHERE r.idtipoanalisis.idtipoanalisis = :idtipoanalisis order by r.idrecursotipoanalisis"), @NamedQuery(name = "Recursotipoanalisis.findByIdrecurso", query = "SELECT r FROM Recursotipoanalisis r WHERE r.idrecurso = :idrecurso"), @NamedQuery(name = "Recursotipoanalisis.findByCantidad", query = "SELECT r FROM Recursotipoanalisis r WHERE r.cantidad = :cantidad"), @NamedQuery(name = "Recursotipoanalisis.findByCambiacantidad", query = "SELECT r FROM Recursotipoanalisis r WHERE r.cambiacantidad = :cambiacantidad")})
/*     */ public class Recursotipoanalisis
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idrecursotipoanalisis")
/*     */   private Integer idrecursotipoanalisis;
/*     */   @Column(name = "cantidad")
/*     */   private BigDecimal cantidad;
/*     */   @Column(name = "cambiacantidad")
/*     */   private Boolean cambiacantidad;
/*     */   @JoinColumn(name = "idtipoanalisis", referencedColumnName = "idtipoanalisis")
/*     */   @ManyToOne
/*     */   private Tipoanalisis idtipoanalisis;
/*     */   @JoinColumn(name = "idrecurso", referencedColumnName = "idrecurso")
/*     */   @ManyToOne
/*     */   private Recurso idrecurso;
/*     */   
/*     */   public Recursotipoanalisis() {}
/*     */   
/*     */   public Recursotipoanalisis(Integer idrecursotipoanalisis) {
/*  68 */     this.idrecursotipoanalisis = idrecursotipoanalisis;
/*     */   }
/*     */   
/*     */   public Integer getIdrecursotipoanalisis() {
/*  72 */     return this.idrecursotipoanalisis;
/*     */   }
/*     */   
/*     */   public void setIdrecursotipoanalisis(Integer idrecursotipoanalisis) {
/*  76 */     this.idrecursotipoanalisis = idrecursotipoanalisis;
/*     */   }
/*     */   
/*     */   public BigDecimal getCantidad() {
/*  80 */     return this.cantidad;
/*     */   }
/*     */   
/*     */   public void setCantidad(BigDecimal cantidad) {
/*  84 */     this.cantidad = cantidad;
/*     */   }
/*     */   
/*     */   public Boolean getCambiacantidad() {
/*  88 */     return this.cambiacantidad;
/*     */   }
/*     */   
/*     */   public void setCambiacantidad(Boolean cambiacantidad) {
/*  92 */     this.cambiacantidad = cambiacantidad;
/*     */   }
/*     */   
/*     */   public Tipoanalisis getIdtipoanalisis() {
/*  96 */     return this.idtipoanalisis;
/*     */   }
/*     */   
/*     */   public void setIdtipoanalisis(Tipoanalisis idtipoanalisis) {
/* 100 */     this.idtipoanalisis = idtipoanalisis;
/*     */   }
/*     */   
/*     */   public Recurso getIdrecurso() {
/* 104 */     return this.idrecurso;
/*     */   }
/*     */   
/*     */   public void setIdrecurso(Recurso idrecurso) {
/* 108 */     this.idrecurso = idrecurso;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 113 */     int hash = 0;
/* 114 */     hash += (this.idrecursotipoanalisis != null) ? this.idrecursotipoanalisis.hashCode() : 0;
/* 115 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 121 */     if (!(object instanceof Recursotipoanalisis)) {
/* 122 */       return false;
/*     */     }
/* 124 */     Recursotipoanalisis other = (Recursotipoanalisis)object;
/* 125 */     if ((this.idrecursotipoanalisis == null && other.idrecursotipoanalisis != null) || (this.idrecursotipoanalisis != null && !this.idrecursotipoanalisis.equals(other.idrecursotipoanalisis))) {
/* 126 */       return false;
/*     */     }
/* 128 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 133 */     return "BS.Servicios.Entidades.Recursotipoanalisis[ idrecursotipoanalisis=" + this.idrecursotipoanalisis + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Recursotipoanalisis.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */