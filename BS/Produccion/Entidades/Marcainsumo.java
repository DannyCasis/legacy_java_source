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
/*     */ @Table(name = "marcainsumo", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Marcainsumo.findAll", query = "SELECT m FROM Marcainsumo m order by m.descripcionmarcainsumo"), @NamedQuery(name = "Marcainsumo.findByIdmarcainsumo", query = "SELECT m FROM Marcainsumo m WHERE m.idmarcainsumo = :idmarcainsumo order by m.descripcionmarcainsumo"), @NamedQuery(name = "Marcainsumo.findByDescripcionmarcainsumo", query = "SELECT m FROM Marcainsumo m WHERE m.descripcionmarcainsumo = :descripcionmarcainsumo order by m.descripcionmarcainsumo"), @NamedQuery(name = "Marcainsumo.findByEstadomarcainsumo", query = "SELECT m FROM Marcainsumo m WHERE m.estadomarcainsumo = :estadomarcainsumo order by m.descripcionmarcainsumo")})
/*     */ public class Marcainsumo
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idmarcainsumo")
/*     */   private Integer idmarcainsumo;
/*     */   @Size(max = 200)
/*     */   @Column(name = "descripcionmarcainsumo")
/*     */   private String descripcionmarcainsumo;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadomarcainsumo")
/*     */   private String estadomarcainsumo;
/*     */   @OneToMany(mappedBy = "idmarcainsumo")
/*     */   private Collection<Insumo> insumoCollection;
/*     */   
/*     */   public Marcainsumo() {}
/*     */   
/*     */   public Marcainsumo(Integer idmarcainsumo) {
/*  60 */     this.idmarcainsumo = idmarcainsumo;
/*     */   }
/*     */   
/*     */   public Integer getIdmarcainsumo() {
/*  64 */     return this.idmarcainsumo;
/*     */   }
/*     */   
/*     */   public void setIdmarcainsumo(Integer idmarcainsumo) {
/*  68 */     this.idmarcainsumo = idmarcainsumo;
/*     */   }
/*     */   
/*     */   public String getDescripcionmarcainsumo() {
/*  72 */     return this.descripcionmarcainsumo;
/*     */   }
/*     */   
/*     */   public void setDescripcionmarcainsumo(String descripcionmarcainsumo) {
/*  76 */     this.descripcionmarcainsumo = Utilidades.quitaCaracteresEspeciales(descripcionmarcainsumo);
/*     */   }
/*     */   
/*     */   public String getEstadomarcainsumo() {
/*  80 */     return this.estadomarcainsumo;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/*  84 */     String estado = "ACTIVO";
/*  85 */     if (this.estadomarcainsumo.equals("IN")) {
/*  86 */       estado = "INACTIVO";
/*     */     }
/*  88 */     return estado;
/*     */   }
/*     */   
/*     */   public void setEstadomarcainsumo(String estadomarcainsumo) {
/*  92 */     this.estadomarcainsumo = estadomarcainsumo;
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
/* 107 */     hash += (this.idmarcainsumo != null) ? this.idmarcainsumo.hashCode() : 0;
/* 108 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 114 */     if (!(object instanceof Marcainsumo)) {
/* 115 */       return false;
/*     */     }
/* 117 */     Marcainsumo other = (Marcainsumo)object;
/* 118 */     if ((this.idmarcainsumo == null && other.idmarcainsumo != null) || (this.idmarcainsumo != null && !this.idmarcainsumo.equals(other.idmarcainsumo))) {
/* 119 */       return false;
/*     */     }
/* 121 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 126 */     return "BS.Produccion.Entidades.Marcainsumo[ idmarcainsumo=" + this.idmarcainsumo + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Marcainsumo.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */