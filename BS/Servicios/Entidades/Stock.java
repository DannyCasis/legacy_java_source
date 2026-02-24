/*     */ package BS.Servicios.Entidades;
/*     */ 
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "stock", schema = "servicios")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Stock.findAll", query = "SELECT s FROM Stock s"), @NamedQuery(name = "Stock.findByIdstock", query = "SELECT s FROM Stock s WHERE s.idstock = :idstock"), @NamedQuery(name = "Stock.findByDesdestock", query = "SELECT s FROM Stock s WHERE s.desdestock = :desdestock"), @NamedQuery(name = "Stock.findByHastastock", query = "SELECT s FROM Stock s WHERE s.hastastock = :hastastock"), @NamedQuery(name = "Stock.findByUltimovendidostock", query = "SELECT s FROM Stock s WHERE s.ultimovendidostock = :ultimovendidostock"), @NamedQuery(name = "Stock.findByCodigosristock", query = "SELECT s FROM Stock s WHERE s.codigosristock = :codigosristock"), @NamedQuery(name = "Stock.findByEstadostock", query = "SELECT s FROM Stock s WHERE s.estadostock = :estadostock"), @NamedQuery(name = "Stock.findByIdEstacionIdComprobante", query = "SELECT s FROM Stock s WHERE s.idpuntoemision.idpuntoemision =:idpuntoemision and s.idcomprobanteautorizado = :idcomprobanteautorizado"), @NamedQuery(name = "Stock.findByIdcomprobanteautorizado", query = "SELECT s FROM Stock s WHERE s.idcomprobanteautorizado =:idcomprobanteautorizado")})
/*     */ public class Stock
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idstock")
/*     */   private Integer idstock;
/*     */   @Column(name = "desdestock")
/*     */   private Integer desdestock;
/*     */   @Column(name = "hastastock")
/*     */   private Integer hastastock;
/*     */   @Column(name = "ultimovendidostock")
/*     */   private Integer ultimovendidostock;
/*     */   @Size(max = 2)
/*     */   @Column(name = "codigosristock")
/*     */   private String codigosristock;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadostock")
/*     */   private String estadostock;
/*     */   @Column(name = "idcomprobanteautorizado")
/*     */   private Integer idcomprobanteautorizado;
/*     */   @JoinColumn(name = "idpuntoemision", referencedColumnName = "idpuntoemision")
/*     */   @ManyToOne
/*     */   private Puntoemision idpuntoemision;
/*     */   
/*     */   public Stock() {}
/*     */   
/*     */   public Stock(Integer idstock) {
/*  72 */     this.idstock = idstock;
/*     */   }
/*     */   
/*     */   public Integer getIdstock() {
/*  76 */     return this.idstock;
/*     */   }
/*     */   
/*     */   public void setIdstock(Integer idstock) {
/*  80 */     this.idstock = idstock;
/*     */   }
/*     */   
/*     */   public Integer getDesdestock() {
/*  84 */     return this.desdestock;
/*     */   }
/*     */   
/*     */   public void setDesdestock(Integer desdestock) {
/*  88 */     this.desdestock = desdestock;
/*     */   }
/*     */   
/*     */   public Integer getHastastock() {
/*  92 */     return this.hastastock;
/*     */   }
/*     */   
/*     */   public void setHastastock(Integer hastastock) {
/*  96 */     this.hastastock = hastastock;
/*     */   }
/*     */   
/*     */   public Integer getUltimovendidostock() {
/* 100 */     return this.ultimovendidostock;
/*     */   }
/*     */   
/*     */   public void setUltimovendidostock(Integer ultimovendidostock) {
/* 104 */     this.ultimovendidostock = ultimovendidostock;
/*     */   }
/*     */   
/*     */   public String getCodigosristock() {
/* 108 */     return this.codigosristock;
/*     */   }
/*     */   
/*     */   public void setCodigosristock(String codigosristock) {
/* 112 */     this.codigosristock = codigosristock;
/*     */   }
/*     */   
/*     */   public String getEstadostock() {
/* 116 */     return this.estadostock;
/*     */   }
/*     */   
/*     */   public void setEstadostock(String estadostock) {
/* 120 */     this.estadostock = estadostock;
/*     */   }
/*     */   
/*     */   public Integer getIdcomprobanteautorizado() {
/* 124 */     return this.idcomprobanteautorizado;
/*     */   }
/*     */   
/*     */   public void setIdcomprobanteautorizado(Integer idcomprobanteautorizado) {
/* 128 */     this.idcomprobanteautorizado = idcomprobanteautorizado;
/*     */   }
/*     */   
/*     */   public Puntoemision getIdpuntoemision() {
/* 132 */     return this.idpuntoemision;
/*     */   }
/*     */   
/*     */   public void setIdpuntoemision(Puntoemision idpuntoemision) {
/* 136 */     this.idpuntoemision = idpuntoemision;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 141 */     int hash = 0;
/* 142 */     hash += (this.idstock != null) ? this.idstock.hashCode() : 0;
/* 143 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 149 */     if (!(object instanceof Stock)) {
/* 150 */       return false;
/*     */     }
/* 152 */     Stock other = (Stock)object;
/* 153 */     if ((this.idstock == null && other.idstock != null) || (this.idstock != null && !this.idstock.equals(other.idstock))) {
/* 154 */       return false;
/*     */     }
/* 156 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 161 */     return "BS.Servicios.Entidades.Stock[ idstock=" + this.idstock + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Stock.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */