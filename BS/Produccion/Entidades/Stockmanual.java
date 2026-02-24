/*     */ package BS.Produccion.Entidades;
/*     */ 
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "stockmanual")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Stockmanual.findAll", query = "SELECT s FROM Stockmanual s order by s.fecha"), @NamedQuery(name = "Stockmanual.findByIdstockmanual", query = "SELECT s FROM Stockmanual s WHERE s.idstockmanual = :idstockmanual"), @NamedQuery(name = "Stockmanual.findByIdusuario", query = "SELECT s FROM Stockmanual s WHERE s.idusuario = :idusuario order by s.fecha"), @NamedQuery(name = "Stockmanual.findByKardex", query = "SELECT s FROM Stockmanual s WHERE s.idkardex.idkardex = :idkardex order by s.fecha"), @NamedQuery(name = "Stockmanual.findByUsuarioKardex", query = "SELECT s FROM Stockmanual s WHERE s.idusuario = :idusuario and s.idkardex.idkardex = :idkardex order by s.fecha"), @NamedQuery(name = "Stockmanual.findByFecha", query = "SELECT s FROM Stockmanual s WHERE s.fecha = :fecha"), @NamedQuery(name = "Stockmanual.findByCantidadinicial", query = "SELECT s FROM Stockmanual s WHERE s.cantidadinicial = :cantidadinicial"), @NamedQuery(name = "Stockmanual.findByCantidadactual", query = "SELECT s FROM Stockmanual s WHERE s.cantidadactual = :cantidadactual"), @NamedQuery(name = "Stockmanual.findByUtilizado", query = "SELECT s FROM Stockmanual s WHERE s.utilizado = :utilizado order by s.fecha")})
/*     */ public class Stockmanual
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idstockmanual")
/*     */   private Integer idstockmanual;
/*     */   @Column(name = "idusuario")
/*     */   private Integer idusuario;
/*     */   @Column(name = "fecha")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fecha;
/*     */   @Column(name = "cantidadinicial")
/*     */   private BigDecimal cantidadinicial;
/*     */   @Column(name = "cantidadactual")
/*     */   private BigDecimal cantidadactual;
/*     */   @Column(name = "utilizado")
/*     */   private Boolean utilizado;
/*     */   @JoinColumn(name = "idkardex", referencedColumnName = "idkardex")
/*     */   @ManyToOne
/*     */   private Kardex idkardex;
/*     */   
/*     */   public Stockmanual() {}
/*     */   
/*     */   public Stockmanual(Integer idstockmanual) {
/*  76 */     this.idstockmanual = idstockmanual;
/*     */   }
/*     */   
/*     */   public Integer getIdstockmanual() {
/*  80 */     return this.idstockmanual;
/*     */   }
/*     */   
/*     */   public void setIdstockmanual(Integer idstockmanual) {
/*  84 */     this.idstockmanual = idstockmanual;
/*     */   }
/*     */   
/*     */   public Integer getIdusuario() {
/*  88 */     return this.idusuario;
/*     */   }
/*     */   
/*     */   public void setIdusuario(Integer idusuario) {
/*  92 */     this.idusuario = idusuario;
/*     */   }
/*     */   
/*     */   public Date getFecha() {
/*  96 */     return this.fecha;
/*     */   }
/*     */   
/*     */   public void setFecha(Date fecha) {
/* 100 */     this.fecha = fecha;
/*     */   }
/*     */   
/*     */   public BigDecimal getCantidadinicial() {
/* 104 */     return this.cantidadinicial;
/*     */   }
/*     */   
/*     */   public void setCantidadinicial(BigDecimal cantidadinicial) {
/* 108 */     this.cantidadinicial = cantidadinicial;
/*     */   }
/*     */   
/*     */   public BigDecimal getCantidadactual() {
/* 112 */     return this.cantidadactual;
/*     */   }
/*     */   
/*     */   public void setCantidadactual(BigDecimal cantidadactual) {
/* 116 */     this.cantidadactual = cantidadactual;
/*     */   }
/*     */   
/*     */   public Boolean getUtilizado() {
/* 120 */     return this.utilizado;
/*     */   }
/*     */   
/*     */   public void setUtilizado(Boolean utilizado) {
/* 124 */     this.utilizado = utilizado;
/*     */   }
/*     */   
/*     */   public Kardex getIdkardex() {
/* 128 */     return this.idkardex;
/*     */   }
/*     */   
/*     */   public void setIdkardex(Kardex idkardex) {
/* 132 */     this.idkardex = idkardex;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 137 */     int hash = 0;
/* 138 */     hash += (this.idstockmanual != null) ? this.idstockmanual.hashCode() : 0;
/* 139 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 145 */     if (!(object instanceof Stockmanual)) {
/* 146 */       return false;
/*     */     }
/* 148 */     Stockmanual other = (Stockmanual)object;
/* 149 */     if ((this.idstockmanual == null && other.idstockmanual != null) || (this.idstockmanual != null && !this.idstockmanual.equals(other.idstockmanual))) {
/* 150 */       return false;
/*     */     }
/* 152 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 157 */     return "BS.Produccion.Entidades.Stockmanual[ idstockmanual=" + this.idstockmanual + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Stockmanual.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */