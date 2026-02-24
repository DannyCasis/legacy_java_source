/*     */ package BS.Costos.Entidades;
/*     */ 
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
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "personal", schema = "costos")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Personal.findAll", query = "SELECT p FROM Personal p"), @NamedQuery(name = "Personal.findByIdpersonal", query = "SELECT p FROM Personal p WHERE p.idpersonal = :idpersonal"), @NamedQuery(name = "Personal.findByNombre", query = "SELECT p FROM Personal p WHERE p.nombre = :nombre"), @NamedQuery(name = "Personal.findByRmu", query = "SELECT p FROM Personal p WHERE p.rmu = :rmu"), @NamedQuery(name = "Personal.findByToneladaanual", query = "SELECT p FROM Personal p WHERE p.toneladaanual = :toneladaanual"), @NamedQuery(name = "Personal.findByPapa", query = "SELECT p FROM Personal p WHERE p.papa = :papa"), @NamedQuery(name = "Personal.findByCereales", query = "SELECT p FROM Personal p WHERE p.cereales = :cereales"), @NamedQuery(name = "Personal.findByMaiz", query = "SELECT p FROM Personal p WHERE p.maiz = :maiz"), @NamedQuery(name = "Personal.findByPastos", query = "SELECT p FROM Personal p WHERE p.pastos = :pastos"), @NamedQuery(name = "Personal.findByLegga", query = "SELECT p FROM Personal p WHERE p.legga = :legga"), @NamedQuery(name = "Personal.findByPb", query = "SELECT p FROM Personal p WHERE p.pb = :pb"), @NamedQuery(name = "Personal.findByPlantalaboratorio", query = "SELECT p FROM Personal p WHERE p.plantalaboratorio = :plantalaboratorio"), @NamedQuery(name = "Personal.findByAdmcontratos", query = "SELECT p FROM Personal p WHERE p.admcontratos = :admcontratos"), @NamedQuery(name = "Personal.findByTotal", query = "SELECT p FROM Personal p WHERE p.total = :total"), @NamedQuery(name = "Personal.findByIdestacion", query = "SELECT p FROM Personal p WHERE p.idestacion = :idestacion")})
/*     */ public class Personal
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idpersonal")
/*     */   private Integer idpersonal;
/*     */   @Size(max = 255)
/*     */   @Column(name = "nombre")
/*     */   private String nombre;
/*     */   @Column(name = "rmu")
/*     */   private BigDecimal rmu;
/*     */   @Column(name = "toneladaanual")
/*     */   private BigDecimal toneladaanual;
/*     */   @Column(name = "papa")
/*     */   private BigDecimal papa;
/*     */   @Column(name = "cereales")
/*     */   private BigDecimal cereales;
/*     */   @Column(name = "maiz")
/*     */   private BigDecimal maiz;
/*     */   @Column(name = "pastos")
/*     */   private BigDecimal pastos;
/*     */   @Column(name = "legga")
/*     */   private BigDecimal legga;
/*     */   @Column(name = "pb")
/*     */   private BigDecimal pb;
/*     */   @Column(name = "plantalaboratorio")
/*     */   private BigDecimal plantalaboratorio;
/*     */   @Column(name = "admcontratos")
/*     */   private BigDecimal admcontratos;
/*     */   @Column(name = "total")
/*     */   private BigDecimal total;
/*     */   @Column(name = "idestacion")
/*     */   private Integer idestacion;
/*     */   @JoinColumn(name = "idtipopersonal", referencedColumnName = "idtipopersonal")
/*     */   @ManyToOne
/*     */   private Tipopersonal idtipopersonal;
/*     */   
/*     */   public Personal() {}
/*     */   
/*     */   public Personal(Integer idpersonal) {
/*  93 */     this.idpersonal = idpersonal;
/*     */   }
/*     */   
/*     */   public Integer getIdpersonal() {
/*  97 */     return this.idpersonal;
/*     */   }
/*     */   
/*     */   public void setIdpersonal(Integer idpersonal) {
/* 101 */     this.idpersonal = idpersonal;
/*     */   }
/*     */   
/*     */   public String getNombre() {
/* 105 */     return this.nombre;
/*     */   }
/*     */   
/*     */   public void setNombre(String nombre) {
/* 109 */     this.nombre = nombre;
/*     */   }
/*     */   
/*     */   public BigDecimal getRmu() {
/* 113 */     return this.rmu;
/*     */   }
/*     */   
/*     */   public void setRmu(BigDecimal rmu) {
/* 117 */     this.rmu = rmu;
/*     */   }
/*     */   
/*     */   public BigDecimal getToneladaanual() {
/* 121 */     return this.toneladaanual;
/*     */   }
/*     */   
/*     */   public void setToneladaanual(BigDecimal toneladaanual) {
/* 125 */     this.toneladaanual = toneladaanual;
/*     */   }
/*     */   
/*     */   public BigDecimal getPapa() {
/* 129 */     return this.papa;
/*     */   }
/*     */   
/*     */   public void setPapa(BigDecimal papa) {
/* 133 */     this.papa = papa;
/*     */   }
/*     */   
/*     */   public BigDecimal getCereales() {
/* 137 */     return this.cereales;
/*     */   }
/*     */   
/*     */   public void setCereales(BigDecimal cereales) {
/* 141 */     this.cereales = cereales;
/*     */   }
/*     */   
/*     */   public BigDecimal getMaiz() {
/* 145 */     return this.maiz;
/*     */   }
/*     */   
/*     */   public void setMaiz(BigDecimal maiz) {
/* 149 */     this.maiz = maiz;
/*     */   }
/*     */   
/*     */   public BigDecimal getPastos() {
/* 153 */     return this.pastos;
/*     */   }
/*     */   
/*     */   public void setPastos(BigDecimal pastos) {
/* 157 */     this.pastos = pastos;
/*     */   }
/*     */   
/*     */   public BigDecimal getLegga() {
/* 161 */     return this.legga;
/*     */   }
/*     */   
/*     */   public void setLegga(BigDecimal legga) {
/* 165 */     this.legga = legga;
/*     */   }
/*     */   
/*     */   public BigDecimal getPb() {
/* 169 */     return this.pb;
/*     */   }
/*     */   
/*     */   public void setPb(BigDecimal pb) {
/* 173 */     this.pb = pb;
/*     */   }
/*     */   
/*     */   public BigDecimal getPlantalaboratorio() {
/* 177 */     return this.plantalaboratorio;
/*     */   }
/*     */   
/*     */   public void setPlantalaboratorio(BigDecimal plantalaboratorio) {
/* 181 */     this.plantalaboratorio = plantalaboratorio;
/*     */   }
/*     */   
/*     */   public BigDecimal getAdmcontratos() {
/* 185 */     return this.admcontratos;
/*     */   }
/*     */   
/*     */   public void setAdmcontratos(BigDecimal admcontratos) {
/* 189 */     this.admcontratos = admcontratos;
/*     */   }
/*     */   
/*     */   public BigDecimal getTotal() {
/* 193 */     return this.total;
/*     */   }
/*     */   
/*     */   public void setTotal(BigDecimal total) {
/* 197 */     this.total = total;
/*     */   }
/*     */   
/*     */   public Integer getIdestacion() {
/* 201 */     return this.idestacion;
/*     */   }
/*     */   
/*     */   public void setIdestacion(Integer idestacion) {
/* 205 */     this.idestacion = idestacion;
/*     */   }
/*     */   
/*     */   public Tipopersonal getIdtipopersonal() {
/* 209 */     return this.idtipopersonal;
/*     */   }
/*     */   
/*     */   public void setIdtipopersonal(Tipopersonal idtipopersonal) {
/* 213 */     this.idtipopersonal = idtipopersonal;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 218 */     int hash = 0;
/* 219 */     hash += (this.idpersonal != null) ? this.idpersonal.hashCode() : 0;
/* 220 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 226 */     if (!(object instanceof Personal)) {
/* 227 */       return false;
/*     */     }
/* 229 */     Personal other = (Personal)object;
/* 230 */     if ((this.idpersonal == null && other.idpersonal != null) || (this.idpersonal != null && !this.idpersonal.equals(other.idpersonal))) {
/* 231 */       return false;
/*     */     }
/* 233 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 238 */     return "BS.Costos.Entidades.Personal[ idpersonal=" + this.idpersonal + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Costos\Entidades\Personal.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */