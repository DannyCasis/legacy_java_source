/*     */ package BS.Produccion.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import java.io.Serializable;
/*     */ import java.math.BigDecimal;
/*     */ import java.math.RoundingMode;
/*     */ import java.util.Collection;
/*     */ import java.util.List;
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
/*     */ import javax.persistence.OneToMany;
/*     */ import javax.persistence.Table;
/*     */ import javax.persistence.Transient;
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
/*     */ @Table(name = "especie", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Especie.findAll", query = "SELECT e FROM Especie e order by e.idproyecto.descripcion,  e.nombrevulgarespece"), @NamedQuery(name = "Especie.findByIdespecie", query = "SELECT e FROM Especie e WHERE e.idespecie = :idespecie order by e.idproyecto.descripcion,  e.nombrevulgarespece"), @NamedQuery(name = "Especie.findAllActivas", query = "SELECT e FROM Especie e WHERE e.estadoespecie='AC' order by e.idproyecto.descripcion,  e.nombrevulgarespece"), @NamedQuery(name = "Especie.findByIdproyecto", query = "SELECT e FROM Especie e WHERE e.idproyecto.idproyecto = :idproyecto and e.estadoespecie='AC' order by e.idproyecto.descripcion,  e.nombrevulgarespece"), @NamedQuery(name = "Especie.findByIdSubproceso", query = "SELECT e FROM Especie e WHERE e.idproyecto.idsubproceso = :idsubproceso and e.estadoespecie='AC' order by e.idproyecto.descripcion,  e.nombrevulgarespece"), @NamedQuery(name = "Especie.findByIdproyectoEstacion", query = "SELECT e FROM Especie e WHERE e.idproyecto.idproyecto = :idproyecto and e.estadoespecie='AC' and e.idestacion.idestacion = :idestacion order by e.idproyecto.descripcion,  e.nombrevulgarespece"), @NamedQuery(name = "Especie.findByIdEstacion", query = "SELECT e FROM Especie e WHERE e.estadoespecie='AC' and e.idestacion.idestacion = :idestacion order by e.idproyecto.descripcion,  e.nombrevulgarespece"), @NamedQuery(name = "Especie.findByNombrecientificoespecie", query = "SELECT e FROM Especie e WHERE e.nombrecientificoespecie = :nombrecientificoespecie order by e.idproyecto.descripcion,  e.nombrevulgarespece"), @NamedQuery(name = "Especie.findByNombrevulgarespece", query = "SELECT e FROM Especie e WHERE e.nombrevulgarespece = :nombrevulgarespece order by e.idproyecto.descripcion,  e.nombrevulgarespece"), @NamedQuery(name = "Especie.findByNombrevulgarespeceProyecto", query = "SELECT e FROM Especie e WHERE e.nombrevulgarespece = :nombrevulgarespece and e.idproyecto.idproyecto = :idproyecto order by e.idproyecto.descripcion,  e.nombrevulgarespece"), @NamedQuery(name = "Especie.findByObservacionesespecie", query = "SELECT e FROM Especie e WHERE e.observacionesespecie = :observacionesespecie order by e.idproyecto.descripcion,  e.nombrevulgarespece"), @NamedQuery(name = "Especie.findByAislamientominimoespecie", query = "SELECT e FROM Especie e WHERE e.aislamientominimoespecie = :aislamientominimoespecie order by e.idproyecto.descripcion,  e.nombrevulgarespece"), @NamedQuery(name = "Especie.findByEstadoespecie", query = "SELECT e FROM Especie e WHERE e.estadoespecie = :estadoespecie order by e.idproyecto.descripcion,  e.nombrevulgarespece"), @NamedQuery(name = "Especie.findByEstadoespecieTodos", query = "SELECT e FROM Especie e WHERE e.estadoespecie = :estadoespecie order by e.nombrevulgarespece"), @NamedQuery(name = "Especie.findByGerminacionespecie", query = "SELECT e FROM Especie e WHERE e.germinacionespecie = :germinacionespecie order by e.idproyecto.descripcion,  e.nombrevulgarespece"), @NamedQuery(name = "Especie.findByPurezafisicaespecie", query = "SELECT e FROM Especie e WHERE e.purezafisicaespecie = :purezafisicaespecie order by e.idproyecto.descripcion,  e.nombrevulgarespece")})
/*     */ public class Especie
/*     */   implements Serializable
/*     */ {
/*     */   @JoinColumn(name = "idestacion", referencedColumnName = "idestacion")
/*     */   @ManyToOne
/*     */   private Estacion idestacion;
/*     */   @OneToMany(mappedBy = "idespecie")
/*     */   private Collection<Variedad> variedadCollection;
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idespecie")
/*     */   private Integer idespecie;
/*     */   @Size(max = 100)
/*     */   @Column(name = "nombrecientificoespecie")
/*     */   private String nombrecientificoespecie;
/*     */   @Size(max = 100)
/*     */   @Column(name = "nombrevulgarespece")
/*     */   private String nombrevulgarespece;
/*     */   @Size(max = 100)
/*     */   @Column(name = "observacionesespecie")
/*     */   private String observacionesespecie;
/*     */   @Column(name = "aislamientominimoespecie")
/*     */   private Integer aislamientominimoespecie;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadoespecie")
/*     */   private String estadoespecie;
/*     */   @Column(name = "germinacionespecie")
/*     */   private BigDecimal germinacionespecie;
/*     */   @Column(name = "purezafisicaespecie")
/*     */   private BigDecimal purezafisicaespecie;
/*     */   @Column(name = "machohembra")
/*     */   private Boolean machohembra;
/*     */   @JoinColumn(name = "idproyecto", referencedColumnName = "idproyecto")
/*     */   @ManyToOne
/*     */   private Proyecto idproyecto;
/*     */   @Transient
/*     */   private BigDecimal presupuesto;
/*     */   @Transient
/*     */   private List<Variedad> listadoVariedades;
/*     */   
/*     */   public Especie() {}
/*     */   
/*     */   public Especie(Integer idespecie) {
/* 111 */     this.idespecie = idespecie;
/*     */   }
/*     */   
/*     */   public Integer getIdespecie() {
/* 115 */     return this.idespecie;
/*     */   }
/*     */   
/*     */   public void setIdespecie(Integer idespecie) {
/* 119 */     this.idespecie = idespecie;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public String getNombrecientificoespecie() {
/* 128 */     return Utilidades.quitaCaracteresEspeciales(this.nombrecientificoespecie);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void setNombrecientificoespecie(String nombrecientificoespecie) {
/* 138 */     this.nombrecientificoespecie = Utilidades.quitaCaracteresEspeciales(nombrecientificoespecie);
/*     */   }
/*     */   
/*     */   public String getNombrevulgarespece() {
/* 142 */     return Utilidades.quitaCaracteresEspeciales(this.nombrevulgarespece);
/*     */   }
/*     */   
/*     */   public void setNombrevulgarespece(String nombrevulgarespece) {
/* 146 */     this.nombrevulgarespece = Utilidades.quitaCaracteresEspeciales(nombrevulgarespece);
/*     */   }
/*     */   
/*     */   public String getObservacionesespecie() {
/* 150 */     return this.observacionesespecie;
/*     */   }
/*     */   
/*     */   public void setObservacionesespecie(String observacionesespecie) {
/* 154 */     this.observacionesespecie = Utilidades.quitaCaracteresEspeciales(observacionesespecie);
/*     */   }
/*     */   
/*     */   public Integer getAislamientominimoespecie() {
/* 158 */     return this.aislamientominimoespecie;
/*     */   }
/*     */   
/*     */   public void setAislamientominimoespecie(Integer aislamientominimoespecie) {
/* 162 */     this.aislamientominimoespecie = aislamientominimoespecie;
/*     */   }
/*     */   
/*     */   public String getEstadoespecie() {
/* 166 */     return this.estadoespecie;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/* 170 */     String estado = "ACTIVO";
/* 171 */     if (this.estadoespecie.equals("IN")) {
/* 172 */       estado = "INACTIVO";
/*     */     }
/* 174 */     return estado;
/*     */   }
/*     */   
/*     */   public void setEstadoespecie(String estadoespecie) {
/* 178 */     this.estadoespecie = estadoespecie;
/*     */   }
/*     */   
/*     */   public BigDecimal getGerminacionespecie() {
/* 182 */     return this.germinacionespecie;
/*     */   }
/*     */   
/*     */   public void setGerminacionespecie(BigDecimal germinacionespecie) {
/* 186 */     this.germinacionespecie = germinacionespecie;
/*     */   }
/*     */   
/*     */   public BigDecimal getPurezafisicaespecie() {
/* 190 */     return this.purezafisicaespecie;
/*     */   }
/*     */   
/*     */   public void setPurezafisicaespecie(BigDecimal purezafisicaespecie) {
/* 194 */     this.purezafisicaespecie = purezafisicaespecie;
/*     */   }
/*     */   
/*     */   public Proyecto getIdproyecto() {
/* 198 */     return this.idproyecto;
/*     */   }
/*     */   
/*     */   public void setIdproyecto(Proyecto idproyecto) {
/* 202 */     this.idproyecto = idproyecto;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 207 */     int hash = 0;
/* 208 */     hash += (this.idespecie != null) ? this.idespecie.hashCode() : 0;
/* 209 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 215 */     if (!(object instanceof Especie)) {
/* 216 */       return false;
/*     */     }
/* 218 */     Especie other = (Especie)object;
/* 219 */     if ((this.idespecie == null && other.idespecie != null) || (this.idespecie != null && !this.idespecie.equals(other.idespecie))) {
/* 220 */       return false;
/*     */     }
/* 222 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 227 */     return "BS.Produccion.Entidades.Especie[ idespecie=" + this.idespecie + " ]";
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Variedad> getVariedadCollection() {
/* 232 */     return this.variedadCollection;
/*     */   }
/*     */   
/*     */   public void setVariedadCollection(Collection<Variedad> variedadCollection) {
/* 236 */     this.variedadCollection = variedadCollection;
/*     */   }
/*     */   
/*     */   public Estacion getIdestacion() {
/* 240 */     return this.idestacion;
/*     */   }
/*     */   
/*     */   public void setIdestacion(Estacion idestacion) {
/* 244 */     this.idestacion = idestacion;
/*     */   }
/*     */   
/*     */   public Boolean getMachohembra() {
/* 248 */     return this.machohembra;
/*     */   }
/*     */   
/*     */   public void setMachohembra(Boolean machohembra) {
/* 252 */     this.machohembra = machohembra;
/*     */   }
/*     */   
/*     */   public BigDecimal getPresupuesto() {
/* 256 */     if (this.presupuesto != null) {
/* 257 */       this.presupuesto = this.presupuesto.setScale(2, RoundingMode.HALF_UP);
/*     */     }
/* 259 */     return this.presupuesto;
/*     */   }
/*     */   
/*     */   public void setPresupuesto(BigDecimal presupuesto) {
/* 263 */     this.presupuesto = presupuesto;
/*     */   }
/*     */   
/*     */   public List<Variedad> getListadoVariedades() {
/* 267 */     return this.listadoVariedades;
/*     */   }
/*     */   
/*     */   public void setListadoVariedades(List<Variedad> listadoVariedades) {
/* 271 */     this.listadoVariedades = listadoVariedades;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Especie.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */