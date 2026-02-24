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
/*     */ @Table(name = "libroempleado", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Libroempleado.findAll", query = "SELECT l FROM Libroempleado l"), @NamedQuery(name = "Libroempleado.findByLibro", query = "SELECT l FROM Libroempleado l where l.idlibrocampo.idlibrocampo = :idlibrocampo"), @NamedQuery(name = "Libroempleado.findByLibroEmpleado", query = "SELECT l FROM Libroempleado l where l.idlibrocampo.idlibrocampo = :idlibrocampo and l.idempleado.idempleado = :idempleado"), @NamedQuery(name = "Libroempleado.findAbiertosByEmpleado", query = "SELECT l FROM Libroempleado l where l.idempleado.idempleado = :idempleado and l.idlibrocampo.estadolibrocampo = 'PE'"), @NamedQuery(name = "Libroempleado.findByEmpleado", query = "SELECT l FROM Libroempleado l where l.idempleado.idempleado = :idempleado"), @NamedQuery(name = "Libroempleado.findByIdlibroempleado", query = "SELECT l FROM Libroempleado l WHERE l.idlibroempleado = :idlibroempleado")})
/*     */ public class Libroempleado
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idlibroempleado")
/*     */   private Integer idlibroempleado;
/*     */   @JoinColumn(name = "idlibrocampo", referencedColumnName = "idlibrocampo")
/*     */   @ManyToOne
/*     */   private Librodecampo idlibrocampo;
/*     */   @JoinColumn(name = "idempleado", referencedColumnName = "idempleado")
/*     */   @ManyToOne
/*     */   private Empleado idempleado;
/*     */   
/*     */   public Libroempleado() {}
/*     */   
/*     */   public Libroempleado(Integer idlibroempleado) {
/*  59 */     this.idlibroempleado = idlibroempleado;
/*     */   }
/*     */   
/*     */   public Integer getIdlibroempleado() {
/*  63 */     return this.idlibroempleado;
/*     */   }
/*     */   
/*     */   public void setIdlibroempleado(Integer idlibroempleado) {
/*  67 */     this.idlibroempleado = idlibroempleado;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  72 */     int hash = 0;
/*  73 */     hash += (this.idlibroempleado != null) ? this.idlibroempleado.hashCode() : 0;
/*  74 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/*  80 */     if (!(object instanceof Libroempleado)) {
/*  81 */       return false;
/*     */     }
/*  83 */     Libroempleado other = (Libroempleado)object;
/*  84 */     if ((this.idlibroempleado == null && other.idlibroempleado != null) || (this.idlibroempleado != null && !this.idlibroempleado.equals(other.idlibroempleado))) {
/*  85 */       return false;
/*     */     }
/*  87 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/*  92 */     return "BS.Produccion.Entidades.Libroempleado[ idlibroempleado=" + this.idlibroempleado + " ]";
/*     */   }
/*     */   
/*     */   public Librodecampo getIdlibrocampo() {
/*  96 */     return this.idlibrocampo;
/*     */   }
/*     */   
/*     */   public void setIdlibrocampo(Librodecampo idlibrocampo) {
/* 100 */     this.idlibrocampo = idlibrocampo;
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


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Libroempleado.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */