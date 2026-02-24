/*     */ package BS.Produccion.Entidades;
/*     */ 
/*     */ import BS.Bpmn.Entidades.Actividad;
/*     */ import BS.General.Utilidades;
/*     */ import java.io.Serializable;
/*     */ import java.util.Date;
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
/*     */ import javax.persistence.Temporal;
/*     */ import javax.persistence.TemporalType;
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
/*     */ @Table(name = "detallelibro", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Detallelibro.findAll", query = "SELECT d FROM Detallelibro d"), @NamedQuery(name = "Detallelibro.findByIddetallelibro", query = "SELECT d FROM Detallelibro d WHERE d.iddetallelibro = :iddetallelibro"), @NamedQuery(name = "Detallelibro.findByIdlibro", query = "SELECT d FROM Detallelibro d WHERE d.idlibrocampo.idlibrocampo = :idlibro ORDER BY d.iddetallelibro"), @NamedQuery(name = "Detallelibro.findByIdLibroAnio", query = "SELECT d FROM Detallelibro d WHERE d.idlibrocampo.idlibrocampo = :idlibro and d.anio = :anio ORDER BY d.iddetallelibro"), @NamedQuery(name = "Detallelibro.findByIdlibroSeguimiento", query = "SELECT d FROM Detallelibro d WHERE d.idlibrocampo.idlibrocampo = :idlibro and d.idestadocumplimiento=:idestadocumplimiento ORDER BY d.iddetallelibro asc"), @NamedQuery(name = "Detallelibro.findByIdlibroSeguimientoCumplido", query = "SELECT d FROM Detallelibro d WHERE d.idlibrocampo.idlibrocampo = :idlibro and d.idestadocumplimiento=:idestadocumplimiento and d.estadodetallelibro = 'CU' ORDER BY d.iddetallelibro asc"), @NamedQuery(name = "Detallelibro.obtenerMaxAnioAbierto", query = "SELECT max(d.anio) FROM Detallelibro d where d.estadodetallelibro = 'PE' and d.idlibrocampo.idlibrocampo = :idlibro"), @NamedQuery(name = "Detallelibro.findByFechacumplimiento", query = "SELECT d FROM Detallelibro d WHERE d.fechacumplimiento = :fechacumplimiento"), @NamedQuery(name = "Detallelibro.findByEstadodetallelibro", query = "SELECT d FROM Detallelibro d WHERE d.estadodetallelibro = :estadodetallelibro"), @NamedQuery(name = "Detallelibro.findByObservacionesdetallelibro", query = "SELECT d FROM Detallelibro d WHERE d.observacionesdetallelibro = :observacionesdetallelibro"), @NamedQuery(name = "Detallelibro.findByIdactividad", query = "SELECT d FROM Detallelibro d WHERE d.idactividad = :idactividad order by d.fechacumplimiento desc"), @NamedQuery(name = "Detallelibro.findByIdestadocumplimiento", query = "SELECT d FROM Detallelibro d WHERE d.idestadocumplimiento = :idestadocumplimiento"), @NamedQuery(name = "Detallelibro.findByFechainicio", query = "SELECT d FROM Detallelibro d WHERE d.fechainicio = :fechainicio")})
/*     */ public class Detallelibro
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "iddetallelibro")
/*     */   private Integer iddetallelibro;
/*     */   @Column(name = "fechacumplimiento")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechacumplimiento;
/*     */   @Size(max = 20)
/*     */   @Column(name = "estadodetallelibro")
/*     */   private String estadodetallelibro;
/*     */   @Size(max = 1000)
/*     */   @Column(name = "observacionesdetallelibro")
/*     */   private String observacionesdetallelibro;
/*     */   @Column(name = "idactividad")
/*     */   private Integer idactividad;
/*     */   @Column(name = "idestadocumplimiento")
/*     */   private Integer idestadocumplimiento;
/*     */   @Column(name = "fechainicio")
/*     */   @Temporal(TemporalType.TIMESTAMP)
/*     */   private Date fechainicio;
/*     */   @Column(name = "fechainicioasignada")
/*     */   @Temporal(TemporalType.TIMESTAMP)
/*     */   private Date fechainicioasignada;
/*     */   @Column(name = "anio")
/*     */   private Integer anio;
/*     */   @JoinColumn(name = "idlibrocampo", referencedColumnName = "idlibrocampo")
/*     */   @ManyToOne
/*     */   private Librodecampo idlibrocampo;
/*     */   @JoinColumn(name = "idempleado", referencedColumnName = "idempleado")
/*     */   @ManyToOne
/*     */   private Empleado idempleado;
/*     */   @Transient
/*     */   private Date fechainicioTemp;
/*     */   @Transient
/*     */   private Actividad actividad;
/*     */   
/*     */   public Detallelibro() {}
/*     */   
/*     */   public Detallelibro(Integer iddetallelibro) {
/* 106 */     this.iddetallelibro = iddetallelibro;
/*     */   }
/*     */   
/*     */   public Integer getIddetallelibro() {
/* 110 */     return this.iddetallelibro;
/*     */   }
/*     */   
/*     */   public void setIddetallelibro(Integer iddetallelibro) {
/* 114 */     this.iddetallelibro = iddetallelibro;
/*     */   }
/*     */   
/*     */   public Date getFechacumplimiento() {
/* 118 */     return this.fechacumplimiento;
/*     */   }
/*     */   
/*     */   public void setFechacumplimiento(Date fechacumplimiento) {
/* 122 */     this.fechacumplimiento = fechacumplimiento;
/*     */   }
/*     */   
/*     */   public String getEstadodetallelibro() {
/* 126 */     return this.estadodetallelibro;
/*     */   }
/*     */   
/*     */   public void setEstadodetallelibro(String estadodetallelibro) {
/* 130 */     this.estadodetallelibro = estadodetallelibro;
/*     */   }
/*     */   
/*     */   public String getObservacionesdetallelibro() {
/* 134 */     return this.observacionesdetallelibro;
/*     */   }
/*     */   
/*     */   public void setObservacionesdetallelibro(String observacionesdetallelibro) {
/* 138 */     this.observacionesdetallelibro = observacionesdetallelibro;
/*     */   }
/*     */   
/*     */   public Integer getIdactividad() {
/* 142 */     return this.idactividad;
/*     */   }
/*     */   
/*     */   public void setIdactividad(Integer idactividad) {
/* 146 */     this.idactividad = idactividad;
/*     */   }
/*     */   
/*     */   public Integer getIdestadocumplimiento() {
/* 150 */     return this.idestadocumplimiento;
/*     */   }
/*     */   
/*     */   public void setIdestadocumplimiento(Integer idestadocumplimiento) {
/* 154 */     this.idestadocumplimiento = idestadocumplimiento;
/*     */   }
/*     */   
/*     */   public Date getFechainicio() {
/* 158 */     return this.fechainicio;
/*     */   }
/*     */   
/*     */   public Date getFechainicioMas1() {
/* 162 */     return Utilidades.sumarFechasDias(this.fechainicioasignada, 1);
/*     */   }
/*     */   
/*     */   public void setFechainicio(Date fechainicio) {
/* 166 */     this.fechainicio = fechainicio;
/*     */   }
/*     */   
/*     */   public Librodecampo getIdlibrocampo() {
/* 170 */     return this.idlibrocampo;
/*     */   }
/*     */   
/*     */   public void setIdlibrocampo(Librodecampo idlibrocampo) {
/* 174 */     this.idlibrocampo = idlibrocampo;
/*     */   }
/*     */   
/*     */   public Empleado getIdempleado() {
/* 178 */     return this.idempleado;
/*     */   }
/*     */   
/*     */   public void setIdempleado(Empleado idempleado) {
/* 182 */     this.idempleado = idempleado;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 187 */     int hash = 0;
/* 188 */     hash += (this.iddetallelibro != null) ? this.iddetallelibro.hashCode() : 0;
/* 189 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 195 */     if (!(object instanceof Detallelibro)) {
/* 196 */       return false;
/*     */     }
/* 198 */     Detallelibro other = (Detallelibro)object;
/* 199 */     if ((this.iddetallelibro == null && other.iddetallelibro != null) || (this.iddetallelibro != null && !this.iddetallelibro.equals(other.iddetallelibro))) {
/* 200 */       return false;
/*     */     }
/* 202 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 207 */     return getIddetallelibro().toString() + "/" + getIdactividad();
/*     */   }
/*     */   
/*     */   public Date getFechainicioTemp() {
/* 211 */     return this.fechainicioTemp;
/*     */   }
/*     */   
/*     */   public void setFechainicioTemp(Date fechainicioTemp) {
/* 215 */     this.fechainicioTemp = fechainicioTemp;
/*     */   }
/*     */   
/*     */   public Date getFechainicioasignada() {
/* 219 */     return this.fechainicioasignada;
/*     */   }
/*     */   
/*     */   public void setFechainicioasignada(Date fechainicioasignada) {
/* 223 */     this.fechainicioasignada = fechainicioasignada;
/*     */   }
/*     */   
/*     */   public Integer getAnio() {
/* 227 */     return this.anio;
/*     */   }
/*     */   
/*     */   public void setAnio(Integer anio) {
/* 231 */     this.anio = anio;
/*     */   }
/*     */   
/*     */   public Actividad getActividad() {
/* 235 */     return this.actividad;
/*     */   }
/*     */   
/*     */   public void setActividad(Actividad actividad) {
/* 239 */     this.actividad = actividad;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Detallelibro.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */