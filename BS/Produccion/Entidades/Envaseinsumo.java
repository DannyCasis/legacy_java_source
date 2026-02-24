/*     */ package BS.Produccion.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import java.io.Serializable;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.Cacheable;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.Entity;
/*     */ import javax.persistence.GeneratedValue;
/*     */ import javax.persistence.GenerationType;
/*     */ import javax.persistence.Id;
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
/*     */ @Table(name = "envaseinsumo", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Envaseinsumo.findAll", query = "SELECT e FROM Envaseinsumo e"), @NamedQuery(name = "Envaseinsumo.findByIdenvaseinsumo", query = "SELECT e FROM Envaseinsumo e WHERE e.idenvaseinsumo = :idenvaseinsumo"), @NamedQuery(name = "Envaseinsumo.findByDescripcionenvaseinsumo", query = "SELECT e FROM Envaseinsumo e WHERE e.descripcionenvaseinsumo = :descripcionenvaseinsumo"), @NamedQuery(name = "Envaseinsumo.findByEstadoenvaseinsumo", query = "SELECT e FROM Envaseinsumo e WHERE e.estadoenvaseinsumo = :estadoenvaseinsumo")})
/*     */ public class Envaseinsumo
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idenvaseinsumo")
/*     */   private Integer idenvaseinsumo;
/*     */   @Size(max = 100)
/*     */   @Column(name = "descripcionenvaseinsumo")
/*     */   private String descripcionenvaseinsumo;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadoenvaseinsumo")
/*     */   private String estadoenvaseinsumo;
/*     */   
/*     */   public Envaseinsumo() {}
/*     */   
/*     */   public Envaseinsumo(Integer idenvaseinsumo) {
/*  60 */     this.idenvaseinsumo = idenvaseinsumo;
/*     */   }
/*     */   
/*     */   public Integer getIdenvaseinsumo() {
/*  64 */     return this.idenvaseinsumo;
/*     */   }
/*     */   
/*     */   public void setIdenvaseinsumo(Integer idenvaseinsumo) {
/*  68 */     this.idenvaseinsumo = idenvaseinsumo;
/*     */   }
/*     */   
/*     */   public String getDescripcionenvaseinsumo() {
/*  72 */     return this.descripcionenvaseinsumo;
/*     */   }
/*     */   
/*     */   public void setDescripcionenvaseinsumo(String descripcionenvaseinsumo) {
/*  76 */     this.descripcionenvaseinsumo = Utilidades.quitaCaracteresEspeciales(descripcionenvaseinsumo);
/*     */   }
/*     */   
/*     */   public String getEstadoenvaseinsumo() {
/*  80 */     return this.estadoenvaseinsumo;
/*     */   }
/*     */   
/*     */   public void setEstadoenvaseinsumo(String estadoenvaseinsumo) {
/*  84 */     this.estadoenvaseinsumo = estadoenvaseinsumo;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  89 */     int hash = 0;
/*  90 */     hash += (this.idenvaseinsumo != null) ? this.idenvaseinsumo.hashCode() : 0;
/*  91 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/*  97 */     if (!(object instanceof Envaseinsumo)) {
/*  98 */       return false;
/*     */     }
/* 100 */     Envaseinsumo other = (Envaseinsumo)object;
/* 101 */     if ((this.idenvaseinsumo == null && other.idenvaseinsumo != null) || (this.idenvaseinsumo != null && !this.idenvaseinsumo.equals(other.idenvaseinsumo))) {
/* 102 */       return false;
/*     */     }
/* 104 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 109 */     return "BS.Produccion.Entidades.Envaseinsumo[ idenvaseinsumo=" + this.idenvaseinsumo + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Envaseinsumo.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */