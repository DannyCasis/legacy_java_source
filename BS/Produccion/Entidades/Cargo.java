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
/*     */ 
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "cargo", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Cargo.findAll", query = "SELECT c FROM Cargo c"), @NamedQuery(name = "Cargo.findByIdcargo", query = "SELECT c FROM Cargo c WHERE c.idcargo = :idcargo"), @NamedQuery(name = "Cargo.findByCodigocargo", query = "SELECT c FROM Cargo c WHERE c.codigocargo = :codigocargo"), @NamedQuery(name = "Cargo.findByNombrecargo", query = "SELECT c FROM Cargo c WHERE c.nombrecargo = :nombrecargo"), @NamedQuery(name = "Cargo.findByEstadocargo", query = "SELECT c FROM Cargo c WHERE c.estadocargo = :estadocargo")})
/*     */ public class Cargo
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idcargo")
/*     */   private Integer idcargo;
/*     */   @Size(max = 10)
/*     */   @Column(name = "codigocargo")
/*     */   private String codigocargo;
/*     */   @Size(max = 50)
/*     */   @Column(name = "nombrecargo")
/*     */   private String nombrecargo;
/*     */   @Size(max = 18)
/*     */   @Column(name = "estadocargo")
/*     */   private String estadocargo;
/*     */   
/*     */   public Cargo() {}
/*     */   
/*     */   public Cargo(Integer idcargo) {
/*  64 */     this.idcargo = idcargo;
/*     */   }
/*     */   
/*     */   public Integer getIdcargo() {
/*  68 */     return this.idcargo;
/*     */   }
/*     */   
/*     */   public void setIdcargo(Integer idcargo) {
/*  72 */     this.idcargo = idcargo;
/*     */   }
/*     */   
/*     */   public String getCodigocargo() {
/*  76 */     return this.codigocargo;
/*     */   }
/*     */   
/*     */   public void setCodigocargo(String codigocargo) {
/*  80 */     this.codigocargo = codigocargo.toUpperCase();
/*     */   }
/*     */   
/*     */   public String getNombrecargo() {
/*  84 */     return this.nombrecargo;
/*     */   }
/*     */   
/*     */   public void setNombrecargo(String nombrecargo) {
/*  88 */     this.nombrecargo = Utilidades.quitaCaracteresEspeciales(nombrecargo);
/*     */   }
/*     */   
/*     */   public String getEstadocargo() {
/*  92 */     return this.estadocargo;
/*     */   }
/*     */   
/*     */   public void setEstadocargo(String estadocargo) {
/*  96 */     this.estadocargo = estadocargo;
/*     */   }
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
/*     */   public int hashCode() {
/* 110 */     int hash = 0;
/* 111 */     hash += (this.idcargo != null) ? this.idcargo.hashCode() : 0;
/* 112 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 118 */     if (!(object instanceof Cargo)) {
/* 119 */       return false;
/*     */     }
/* 121 */     Cargo other = (Cargo)object;
/* 122 */     if ((this.idcargo == null && other.idcargo != null) || (this.idcargo != null && !this.idcargo.equals(other.idcargo))) {
/* 123 */       return false;
/*     */     }
/* 125 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 130 */     return "BS.Produccion.Entidades.Cargo[ idcargo=" + this.idcargo + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Cargo.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */