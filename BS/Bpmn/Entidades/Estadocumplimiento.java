/*     */ package BS.Bpmn.Entidades;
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
/*     */ @Table(name = "estadocumplimiento", schema = "bpmn")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Estadocumplimiento.findAll", query = "SELECT e FROM Estadocumplimiento e"), @NamedQuery(name = "Estadocumplimiento.findByIdestadocumplimiento", query = "SELECT e FROM Estadocumplimiento e WHERE e.idestadocumplimiento = :idestadocumplimiento"), @NamedQuery(name = "Estadocumplimiento.findByNombreestadocumplimiento", query = "SELECT e FROM Estadocumplimiento e WHERE e.nombreestadocumplimiento = :nombreestadocumplimiento and e.estado='AC'"), @NamedQuery(name = "Estadocumplimiento.findByEstado", query = "SELECT e FROM Estadocumplimiento e WHERE e.estado = :estado")})
/*     */ public class Estadocumplimiento
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idestadocumplimiento")
/*     */   private Integer idestadocumplimiento;
/*     */   @Size(max = 50)
/*     */   @Column(name = "nombreestadocumplimiento")
/*     */   private String nombreestadocumplimiento;
/*     */   @Size(max = 20)
/*     */   @Column(name = "estado")
/*     */   private String estado;
/*     */   @OneToMany(mappedBy = "idestadocumplimiento")
/*     */   private Collection<Controlproducto> controlproductoCollection;
/*     */   
/*     */   public Estadocumplimiento() {}
/*     */   
/*     */   public Estadocumplimiento(Integer idestadocumplimiento) {
/*  60 */     this.idestadocumplimiento = idestadocumplimiento;
/*     */   }
/*     */   
/*     */   public Integer getIdestadocumplimiento() {
/*  64 */     return this.idestadocumplimiento;
/*     */   }
/*     */   
/*     */   public void setIdestadocumplimiento(Integer idestadocumplimiento) {
/*  68 */     this.idestadocumplimiento = idestadocumplimiento;
/*     */   }
/*     */   
/*     */   public String getNombreestadocumplimiento() {
/*  72 */     return this.nombreestadocumplimiento;
/*     */   }
/*     */   
/*     */   public void setNombreestadocumplimiento(String nombreestadocumplimiento) {
/*  76 */     this.nombreestadocumplimiento = Utilidades.quitaCaracteresEspeciales(nombreestadocumplimiento);
/*     */   }
/*     */   
/*     */   public String getEstado() {
/*  80 */     return this.estado;
/*     */   }
/*     */   
/*     */   public void setEstado(String estado) {
/*  84 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Controlproducto> getControlproductoCollection() {
/*  89 */     return this.controlproductoCollection;
/*     */   }
/*     */   
/*     */   public void setControlproductoCollection(Collection<Controlproducto> controlproductoCollection) {
/*  93 */     this.controlproductoCollection = controlproductoCollection;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  98 */     int hash = 0;
/*  99 */     hash += (this.idestadocumplimiento != null) ? this.idestadocumplimiento.hashCode() : 0;
/* 100 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 106 */     if (!(object instanceof Estadocumplimiento)) {
/* 107 */       return false;
/*     */     }
/* 109 */     Estadocumplimiento other = (Estadocumplimiento)object;
/* 110 */     if ((this.idestadocumplimiento == null && other.idestadocumplimiento != null) || (this.idestadocumplimiento != null && !this.idestadocumplimiento.equals(other.idestadocumplimiento))) {
/* 111 */       return false;
/*     */     }
/* 113 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 118 */     return this.nombreestadocumplimiento;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Entidades\Estadocumplimiento.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */