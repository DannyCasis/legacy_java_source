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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "rectipodetorden", schema = "servicios")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Rectipodetorden.findAll", query = "SELECT r FROM Rectipodetorden r order by r.idrecursotipoanalisis.idrecurso.nombre"), @NamedQuery(name = "Rectipodetorden.findByIdrectipodetorden", query = "SELECT r FROM Rectipodetorden r WHERE r.idrectipodetorden = :idrectipodetorden"), @NamedQuery(name = "Rectipodetorden.findByIddetalleorden", query = "SELECT r FROM Rectipodetorden r WHERE r.iddetalleorden.iddetalleorden = :iddetalleorden order by r.idrecursotipoanalisis.idrecurso.nombre"), @NamedQuery(name = "Rectipodetorden.findByIdrecursotipoanalisis", query = "SELECT r FROM Rectipodetorden r WHERE r.idrecursotipoanalisis = :idrecursotipoanalisis"), @NamedQuery(name = "Rectipodetorden.findByCantidad", query = "SELECT r FROM Rectipodetorden r WHERE r.cantidad = :cantidad")})
/*     */ public class Rectipodetorden
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idrectipodetorden")
/*     */   private Integer idrectipodetorden;
/*     */   @Column(name = "cantidad")
/*     */   private BigDecimal cantidad;
/*     */   @JoinColumn(name = "iddetalleorden", referencedColumnName = "iddetalleorden")
/*     */   @ManyToOne
/*     */   private Detalleorden iddetalleorden;
/*     */   @JoinColumn(name = "idrecursotipoanalisis", referencedColumnName = "idrecursotipoanalisis")
/*     */   @ManyToOne
/*     */   private Recursotipoanalisis idrecursotipoanalisis;
/*     */   
/*     */   public Rectipodetorden() {}
/*     */   
/*     */   public Rectipodetorden(Integer idrectipodetorden) {
/*  70 */     this.idrectipodetorden = idrectipodetorden;
/*     */   }
/*     */   
/*     */   public Rectipodetorden(Integer idrectipodetorden, Detalleorden iddetalleorden, Recursotipoanalisis idrecursotipoanalisis) {
/*  74 */     this.idrectipodetorden = idrectipodetorden;
/*  75 */     this.iddetalleorden = iddetalleorden;
/*  76 */     this.idrecursotipoanalisis = idrecursotipoanalisis;
/*     */   }
/*     */   
/*     */   public Integer getIdrectipodetorden() {
/*  80 */     return this.idrectipodetorden;
/*     */   }
/*     */   
/*     */   public void setIdrectipodetorden(Integer idrectipodetorden) {
/*  84 */     this.idrectipodetorden = idrectipodetorden;
/*     */   }
/*     */   
/*     */   public Detalleorden getIddetalleorden() {
/*  88 */     return this.iddetalleorden;
/*     */   }
/*     */   
/*     */   public void setIddetalleorden(Detalleorden iddetalleorden) {
/*  92 */     this.iddetalleorden = iddetalleorden;
/*     */   }
/*     */   
/*     */   public Recursotipoanalisis getIdrecursotipoanalisis() {
/*  96 */     return this.idrecursotipoanalisis;
/*     */   }
/*     */   
/*     */   public void setIdrecursotipoanalisis(Recursotipoanalisis idrecursotipoanalisis) {
/* 100 */     this.idrecursotipoanalisis = idrecursotipoanalisis;
/*     */   }
/*     */   
/*     */   public BigDecimal getCantidad() {
/* 104 */     return this.cantidad;
/*     */   }
/*     */   
/*     */   public void setCantidad(BigDecimal cantidad) {
/* 108 */     this.cantidad = cantidad;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 113 */     int hash = 0;
/* 114 */     hash += (this.idrectipodetorden != null) ? this.idrectipodetorden.hashCode() : 0;
/* 115 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 121 */     if (!(object instanceof Rectipodetorden)) {
/* 122 */       return false;
/*     */     }
/* 124 */     Rectipodetorden other = (Rectipodetorden)object;
/* 125 */     if ((this.idrectipodetorden == null && other.idrectipodetorden != null) || (this.idrectipodetorden != null && !this.idrectipodetorden.equals(other.idrectipodetorden))) {
/* 126 */       return false;
/*     */     }
/* 128 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 133 */     return "BS.Servicios.Entidades.Rectipodetorden[ idrectipodetorden=" + this.idrectipodetorden + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Rectipodetorden.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */