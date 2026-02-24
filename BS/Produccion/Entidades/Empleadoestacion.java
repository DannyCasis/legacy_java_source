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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "empleadoestacion", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Empleadoestacion.findAll", query = "SELECT e FROM Empleadoestacion e"), @NamedQuery(name = "Empleadoestacion.findByEmpleado", query = "SELECT e FROM Empleadoestacion e where e.idempleado.idempleado = :idempleado"), @NamedQuery(name = "Empleadoestacion.findByEstacion", query = "SELECT e FROM Empleadoestacion e where e.idestacion.idestacion = :idestacion"), @NamedQuery(name = "Empleadoestacion.findByEmpleadoEstacion", query = "SELECT e FROM Empleadoestacion e where e.idempleado.idempleado = :idempleado and e.idestacion.idestacion = :idestacion"), @NamedQuery(name = "Empleadoestacion.findByIdempleadoestacion", query = "SELECT e FROM Empleadoestacion e WHERE e.idempleadoestacion = :idempleadoestacion")})
/*     */ public class Empleadoestacion
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idempleadoestacion")
/*     */   private Integer idempleadoestacion;
/*     */   @JoinColumn(name = "idestacion", referencedColumnName = "idestacion")
/*     */   @ManyToOne
/*     */   private Estacion idestacion;
/*     */   @JoinColumn(name = "idempleado", referencedColumnName = "idempleado")
/*     */   @ManyToOne
/*     */   private Empleado idempleado;
/*     */   
/*     */   public Empleadoestacion() {}
/*     */   
/*     */   public Empleadoestacion(Integer idempleadoestacion) {
/*  59 */     this.idempleadoestacion = idempleadoestacion;
/*     */   }
/*     */   
/*     */   public Integer getIdempleadoestacion() {
/*  63 */     return this.idempleadoestacion;
/*     */   }
/*     */   
/*     */   public void setIdempleadoestacion(Integer idempleadoestacion) {
/*  67 */     this.idempleadoestacion = idempleadoestacion;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  72 */     int hash = 0;
/*  73 */     hash += (this.idempleadoestacion != null) ? this.idempleadoestacion.hashCode() : 0;
/*  74 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/*  80 */     if (!(object instanceof Empleadoestacion)) {
/*  81 */       return false;
/*     */     }
/*  83 */     Empleadoestacion other = (Empleadoestacion)object;
/*  84 */     if ((this.idempleadoestacion == null && other.idempleadoestacion != null) || (this.idempleadoestacion != null && !this.idempleadoestacion.equals(other.idempleadoestacion))) {
/*  85 */       return false;
/*     */     }
/*  87 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/*  92 */     return "BS.Produccion.Entidades.Empleadoestacion[ idempleadoestacion=" + this.idempleadoestacion + " ]";
/*     */   }
/*     */   
/*     */   public Estacion getIdestacion() {
/*  96 */     return this.idestacion;
/*     */   }
/*     */   
/*     */   public void setIdestacion(Estacion idestacion) {
/* 100 */     this.idestacion = idestacion;
/*     */   }
/*     */   
/*     */   public Empleado getIdempleado() {
/* 104 */     return this.idempleado;
/*     */   }
/*     */   
/*     */   public void setIdempleado(Empleado idempleado) {
/* 108 */     this.idempleado = idempleado;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Empleadoestacion.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */