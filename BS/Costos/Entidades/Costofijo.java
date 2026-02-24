/*     */ package BS.Costos.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import BS.Produccion.Entidades.Librodecampo;
/*     */ import java.io.Serializable;
/*     */ import java.math.BigDecimal;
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
/*     */ import javax.persistence.Transient;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "costofijo", schema = "costos")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Costofijo.findAll", query = "SELECT c FROM Costofijo c order by c.nombre"), @NamedQuery(name = "Costofijo.findByIdcostofijo", query = "SELECT c FROM Costofijo c WHERE c.idcostofijo = :idcostofijo order by c.nombre"), @NamedQuery(name = "Costofijo.findByLibroCampo", query = "SELECT c FROM Costofijo c WHERE c.idlibrocampo.idlibrocampo = :idlibrocampo order by c.nombre"), @NamedQuery(name = "Costofijo.findByNombre", query = "SELECT c FROM Costofijo c WHERE c.nombre = :nombre order by c.nombre"), @NamedQuery(name = "Costofijo.findByUnidad", query = "SELECT c FROM Costofijo c WHERE c.unidad = :unidad order by c.nombre"), @NamedQuery(name = "Costofijo.findByTotal", query = "SELECT c FROM Costofijo c WHERE c.total = :total order by c.nombre")})
/*     */ public class Costofijo
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idcostofijo")
/*     */   private Long idcostofijo;
/*     */   @Size(max = 2147483647)
/*     */   @Column(name = "nombre")
/*     */   private String nombre;
/*     */   @Size(max = 2147483647)
/*     */   @Column(name = "unidad")
/*     */   private String unidad;
/*     */   @Column(name = "idunidad")
/*     */   private Integer idunidad;
/*     */   @Column(name = "total")
/*     */   private BigDecimal total;
/*     */   @JoinColumn(name = "idlibrocampo", referencedColumnName = "idlibrocampo")
/*     */   @ManyToOne
/*     */   private Librodecampo idlibrocampo;
/*     */   @Transient
/*     */   private BigDecimal valorha;
/*     */   
/*     */   public Costofijo() {}
/*     */   
/*     */   public Costofijo(Long idcostofijo) {
/*  79 */     this.idcostofijo = idcostofijo;
/*     */   }
/*     */   
/*     */   public Long getIdcostofijo() {
/*  83 */     return this.idcostofijo;
/*     */   }
/*     */   
/*     */   public void setIdcostofijo(Long idcostofijo) {
/*  87 */     this.idcostofijo = idcostofijo;
/*     */   }
/*     */   
/*     */   public String getNombre() {
/*  91 */     return this.nombre;
/*     */   }
/*     */   
/*     */   public void setNombre(String nombre) {
/*  95 */     this.nombre = Utilidades.quitaCaracteresEspeciales(nombre);
/*     */   }
/*     */   
/*     */   public String getUnidad() {
/*  99 */     return this.unidad;
/*     */   }
/*     */   
/*     */   public void setUnidad(String unidad) {
/* 103 */     this.unidad = unidad;
/*     */   }
/*     */   
/*     */   public BigDecimal getTotal() {
/* 107 */     return this.total;
/*     */   }
/*     */   
/*     */   public void setTotal(BigDecimal total) {
/* 111 */     this.total = total;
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
/*     */   public int hashCode() {
/* 124 */     int hash = 0;
/* 125 */     hash += (this.idcostofijo != null) ? this.idcostofijo.hashCode() : 0;
/* 126 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 132 */     if (!(object instanceof Costofijo)) {
/* 133 */       return false;
/*     */     }
/* 135 */     Costofijo other = (Costofijo)object;
/* 136 */     if ((this.idcostofijo == null && other.idcostofijo != null) || (this.idcostofijo != null && !this.idcostofijo.equals(other.idcostofijo))) {
/* 137 */       return false;
/*     */     }
/* 139 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 144 */     return "BS.Costos.Entidades.Costofijo[ idcostofijo=" + this.idcostofijo + " ]";
/*     */   }
/*     */   
/*     */   public Librodecampo getIdlibrocampo() {
/* 148 */     return this.idlibrocampo;
/*     */   }
/*     */   
/*     */   public void setIdlibrocampo(Librodecampo idlibrocampo) {
/* 152 */     this.idlibrocampo = idlibrocampo;
/*     */   }
/*     */   
/*     */   public BigDecimal getValorha() {
/* 156 */     return this.valorha;
/*     */   }
/*     */   
/*     */   public void setValorha(BigDecimal valorha) {
/* 160 */     this.valorha = valorha;
/*     */   }
/*     */   
/*     */   public Integer getIdunidad() {
/* 164 */     return this.idunidad;
/*     */   }
/*     */   
/*     */   public void setIdunidad(Integer idunidad) {
/* 168 */     this.idunidad = idunidad;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Costos\Entidades\Costofijo.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */