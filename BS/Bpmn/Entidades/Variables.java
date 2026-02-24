/*     */ package BS.Bpmn.Entidades;
/*     */ 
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "variables", schema = "bpmn")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Variables.findAll", query = "SELECT v FROM Variables v order by v.nombre"), @NamedQuery(name = "Variables.findByIdvariable", query = "SELECT v FROM Variables v WHERE v.idvariable = :idvariable"), @NamedQuery(name = "Variables.findByNombre", query = "SELECT v FROM Variables v WHERE v.nombre = :nombre"), @NamedQuery(name = "Variables.findByEstado", query = "SELECT v FROM Variables v WHERE v.estado = :estado")})
/*     */ public class Variables
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idvariable")
/*     */   private Integer idvariable;
/*     */   @Size(max = 500)
/*     */   @Column(name = "nombre")
/*     */   private String nombre;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estado")
/*     */   private String estado;
/*     */   
/*     */   public Variables() {}
/*     */   
/*     */   public Variables(Integer idvariable) {
/*  54 */     this.idvariable = idvariable;
/*     */   }
/*     */   
/*     */   public Integer getIdvariable() {
/*  58 */     return this.idvariable;
/*     */   }
/*     */   
/*     */   public void setIdvariable(Integer idvariable) {
/*  62 */     this.idvariable = idvariable;
/*     */   }
/*     */   
/*     */   public String getNombre() {
/*  66 */     return this.nombre;
/*     */   }
/*     */   
/*     */   public void setNombre(String nombre) {
/*  70 */     this.nombre = nombre;
/*     */   }
/*     */   
/*     */   public String getEstado() {
/*  74 */     return this.estado;
/*     */   }
/*     */   
/*     */   public void setEstado(String estado) {
/*  78 */     this.estado = estado;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  83 */     int hash = 0;
/*  84 */     hash += (this.idvariable != null) ? this.idvariable.hashCode() : 0;
/*  85 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/*  91 */     if (!(object instanceof Variables)) {
/*  92 */       return false;
/*     */     }
/*  94 */     Variables other = (Variables)object;
/*  95 */     if ((this.idvariable == null && other.idvariable != null) || (this.idvariable != null && !this.idvariable.equals(other.idvariable))) {
/*  96 */       return false;
/*     */     }
/*  98 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 103 */     return "BS.Bpmn.Entidades.Variables[ idvariable=" + this.idvariable + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Entidades\Variables.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */