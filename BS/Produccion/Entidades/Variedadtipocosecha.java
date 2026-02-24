/*     */ package BS.Produccion.Entidades;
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "variedadtipocosecha", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Variedadtipocosecha.findAll", query = "SELECT v FROM Variedadtipocosecha v"), @NamedQuery(name = "Variedadtipocosecha.findByVariedad", query = "SELECT v FROM Variedadtipocosecha v where v.idvariedad.idvariedad = :idvariedad order by v.idtipocosecha.descripcion"), @NamedQuery(name = "Variedadtipocosecha.findByIdvariedadtipocosecha", query = "SELECT v FROM Variedadtipocosecha v WHERE v.idvariedadtipocosecha = :idvariedadtipocosecha")})
/*     */ public class Variedadtipocosecha
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idvariedadtipocosecha")
/*     */   private Integer idvariedadtipocosecha;
/*     */   @JoinColumn(name = "idvariedad", referencedColumnName = "idvariedad")
/*     */   @ManyToOne
/*     */   private Variedad idvariedad;
/*     */   @JoinColumn(name = "idtipocosecha", referencedColumnName = "idtipocosecha")
/*     */   @ManyToOne
/*     */   private Tipocosecha idtipocosecha;
/*     */   
/*     */   public Variedadtipocosecha() {}
/*     */   
/*     */   public Variedadtipocosecha(Integer idvariedadtipocosecha) {
/*  54 */     this.idvariedadtipocosecha = idvariedadtipocosecha;
/*     */   }
/*     */   
/*     */   public Integer getIdvariedadtipocosecha() {
/*  58 */     return this.idvariedadtipocosecha;
/*     */   }
/*     */   
/*     */   public void setIdvariedadtipocosecha(Integer idvariedadtipocosecha) {
/*  62 */     this.idvariedadtipocosecha = idvariedadtipocosecha;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  67 */     int hash = 0;
/*  68 */     hash += (this.idvariedadtipocosecha != null) ? this.idvariedadtipocosecha.hashCode() : 0;
/*  69 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/*  75 */     if (!(object instanceof Variedadtipocosecha)) {
/*  76 */       return false;
/*     */     }
/*  78 */     Variedadtipocosecha other = (Variedadtipocosecha)object;
/*  79 */     if ((this.idvariedadtipocosecha == null && other.idvariedadtipocosecha != null) || (this.idvariedadtipocosecha != null && !this.idvariedadtipocosecha.equals(other.idvariedadtipocosecha))) {
/*  80 */       return false;
/*     */     }
/*  82 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/*  87 */     return "BS.Produccion.Entidades.Variedadtipocosecha[ idvariedadtipocosecha=" + this.idvariedadtipocosecha + " ]";
/*     */   }
/*     */   
/*     */   public Variedad getIdvariedad() {
/*  91 */     return this.idvariedad;
/*     */   }
/*     */   
/*     */   public void setIdvariedad(Variedad idvariedad) {
/*  95 */     this.idvariedad = idvariedad;
/*     */   }
/*     */   
/*     */   public Tipocosecha getIdtipocosecha() {
/*  99 */     return this.idtipocosecha;
/*     */   }
/*     */   
/*     */   public void setIdtipocosecha(Tipocosecha idtipocosecha) {
/* 103 */     this.idtipocosecha = idtipocosecha;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Variedadtipocosecha.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */