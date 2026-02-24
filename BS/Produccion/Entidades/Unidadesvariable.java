/*     */ package BS.Produccion.Entidades;
/*     */ 
/*     */ import BS.Bpmn.Entidades.Proceso;
/*     */ import BS.Bpmn.Entidades.Variables;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "unidadesvariable", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Unidadesvariable.findAll", query = "SELECT u FROM Unidadesvariable u"), @NamedQuery(name = "Unidadesvariable.findByIdunidadesvariable", query = "SELECT u FROM Unidadesvariable u WHERE u.idunidadesvariable = :idunidadesvariable"), @NamedQuery(name = "Unidadesvariable.findByVariableUnidadmedida", query = "SELECT u FROM Unidadesvariable u WHERE u.idvariable.idvariable = :idvariable and u.idunidadmedida.idunidadmedida = :idunidadmedida"), @NamedQuery(name = "Unidadesvariable.findByUnidadmedida", query = "SELECT u FROM Unidadesvariable u WHERE u.idunidadmedida.idunidadmedida = :idunidadmedida"), @NamedQuery(name = "Unidadesvariable.findByVariable", query = "SELECT u FROM Unidadesvariable u WHERE u.idvariable.idvariable = :idvariable"), @NamedQuery(name = "Unidadesvariable.findByProceso", query = "SELECT u FROM Unidadesvariable u WHERE u.idproceso.idproceso = :idproceso")})
/*     */ public class Unidadesvariable
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idunidadesvariable")
/*     */   private Integer idunidadesvariable;
/*     */   @JoinColumn(name = "idvariable", referencedColumnName = "idvariable")
/*     */   @ManyToOne(optional = false)
/*     */   private Variables idvariable;
/*     */   @JoinColumn(name = "idproceso", referencedColumnName = "idproceso")
/*     */   @ManyToOne(optional = false)
/*     */   private Proceso idproceso;
/*     */   @JoinColumn(name = "idunidadmedida", referencedColumnName = "idunidadmedida")
/*     */   @ManyToOne(optional = false)
/*     */   private Unidadmedida idunidadmedida;
/*     */   
/*     */   public Unidadesvariable() {}
/*     */   
/*     */   public Unidadesvariable(Integer idunidadesvariable) {
/*  66 */     this.idunidadesvariable = idunidadesvariable;
/*     */   }
/*     */   
/*     */   public Unidadesvariable(Integer idunidadesvariable, Variables idvariable) {
/*  70 */     this.idunidadesvariable = idunidadesvariable;
/*  71 */     this.idvariable = idvariable;
/*     */   }
/*     */   
/*     */   public Integer getIdunidadesvariable() {
/*  75 */     return this.idunidadesvariable;
/*     */   }
/*     */   
/*     */   public void setIdunidadesvariable(Integer idunidadesvariable) {
/*  79 */     this.idunidadesvariable = idunidadesvariable;
/*     */   }
/*     */   
/*     */   public Variables getIdvariable() {
/*  83 */     return this.idvariable;
/*     */   }
/*     */   
/*     */   public void setIdvariable(Variables idvariable) {
/*  87 */     this.idvariable = idvariable;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Unidadmedida getIdunidadmedida() {
/*  93 */     return this.idunidadmedida;
/*     */   }
/*     */   
/*     */   public void setIdunidadmedida(Unidadmedida idunidadmedida) {
/*  97 */     this.idunidadmedida = idunidadmedida;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 102 */     int hash = 0;
/* 103 */     hash += (this.idunidadesvariable != null) ? this.idunidadesvariable.hashCode() : 0;
/* 104 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 110 */     if (!(object instanceof Unidadesvariable)) {
/* 111 */       return false;
/*     */     }
/* 113 */     Unidadesvariable other = (Unidadesvariable)object;
/* 114 */     if ((this.idunidadesvariable == null && other.idunidadesvariable != null) || (this.idunidadesvariable != null && !this.idunidadesvariable.equals(other.idunidadesvariable))) {
/* 115 */       return false;
/*     */     }
/* 117 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 122 */     return "BS.Produccion.Entidades.Unidadesvariable[ idunidadesvariable=" + this.idunidadesvariable + " ]";
/*     */   }
/*     */   
/*     */   public Proceso getIdproceso() {
/* 126 */     return this.idproceso;
/*     */   }
/*     */   
/*     */   public void setIdproceso(Proceso idproceso) {
/* 130 */     this.idproceso = idproceso;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Unidadesvariable.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */