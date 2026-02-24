/*     */ package BS.Produccion.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import java.io.Serializable;
/*     */ import java.util.Collection;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.Cacheable;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.Entity;
/*     */ import javax.persistence.GeneratedValue;
/*     */ import javax.persistence.GenerationType;
/*     */ import javax.persistence.Id;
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "tipoinsumo", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Tipoinsumo.findAll", query = "SELECT t FROM Tipoinsumo t order by t.descripciontipoinsumo"), @NamedQuery(name = "Tipoinsumo.findByIdtipoinsumo", query = "SELECT t FROM Tipoinsumo t WHERE t.idtipoinsumo = :idtipoinsumo order by t.descripciontipoinsumo"), @NamedQuery(name = "Tipoinsumo.findByDescripciontipoinsumo", query = "SELECT t FROM Tipoinsumo t WHERE t.descripciontipoinsumo = :descripciontipoinsumo order by t.descripciontipoinsumo"), @NamedQuery(name = "Tipoinsumo.findByEstadotipoinsumo", query = "SELECT t FROM Tipoinsumo t WHERE t.estadotipoinsumo = :estadotipoinsumo order by t.descripciontipoinsumo")})
/*     */ public class Tipoinsumo
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idtipoinsumo")
/*     */   private Integer idtipoinsumo;
/*     */   @Size(max = 50)
/*     */   @Column(name = "descripciontipoinsumo")
/*     */   private String descripciontipoinsumo;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadotipoinsumo")
/*     */   private String estadotipoinsumo;
/*     */   @OneToMany(mappedBy = "idtipoinsumo")
/*     */   private Collection<Insumo> insumoCollection;
/*     */   
/*     */   public Tipoinsumo() {}
/*     */   
/*     */   public Tipoinsumo(Integer idtipoinsumo) {
/*  60 */     this.idtipoinsumo = idtipoinsumo;
/*     */   }
/*     */   
/*     */   public Integer getIdtipoinsumo() {
/*  64 */     return this.idtipoinsumo;
/*     */   }
/*     */   
/*     */   public void setIdtipoinsumo(Integer idtipoinsumo) {
/*  68 */     this.idtipoinsumo = idtipoinsumo;
/*     */   }
/*     */   
/*     */   public String getDescripciontipoinsumo() {
/*  72 */     return Utilidades.quitaCaracteresEspeciales(this.descripciontipoinsumo);
/*     */   }
/*     */   
/*     */   public void setDescripciontipoinsumo(String descripciontipoinsumo) {
/*  76 */     this.descripciontipoinsumo = Utilidades.quitaCaracteresEspeciales(descripciontipoinsumo);
/*     */   }
/*     */   
/*     */   public String getEstadotipoinsumo() {
/*  80 */     return this.estadotipoinsumo;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/*  84 */     String estado = "ACTIVO";
/*  85 */     if (this.estadotipoinsumo.equals("IN")) {
/*  86 */       estado = "INACTIVO";
/*     */     }
/*  88 */     return estado;
/*     */   }
/*     */   
/*     */   public void setEstadotipoinsumo(String estadotipoinsumo) {
/*  92 */     this.estadotipoinsumo = estadotipoinsumo;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Insumo> getInsumoCollection() {
/*  97 */     return this.insumoCollection;
/*     */   }
/*     */   
/*     */   public void setInsumoCollection(Collection<Insumo> insumoCollection) {
/* 101 */     this.insumoCollection = insumoCollection;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 106 */     int hash = 0;
/* 107 */     hash += (this.idtipoinsumo != null) ? this.idtipoinsumo.hashCode() : 0;
/* 108 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 114 */     if (!(object instanceof Tipoinsumo)) {
/* 115 */       return false;
/*     */     }
/* 117 */     Tipoinsumo other = (Tipoinsumo)object;
/* 118 */     if ((this.idtipoinsumo == null && other.idtipoinsumo != null) || (this.idtipoinsumo != null && !this.idtipoinsumo.equals(other.idtipoinsumo))) {
/* 119 */       return false;
/*     */     }
/* 121 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 126 */     return "BS.Produccion.Entidades.Tipoinsumo[ idtipoinsumo=" + this.idtipoinsumo + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Tipoinsumo.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */