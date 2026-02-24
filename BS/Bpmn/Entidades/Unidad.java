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
/*     */ import javax.persistence.JoinColumn;
/*     */ import javax.persistence.ManyToOne;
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
/*     */ 
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "unidad", schema = "bpmn")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Unidad.findAll", query = "SELECT u FROM Unidad u"), @NamedQuery(name = "Unidad.findByIdunidad", query = "SELECT u FROM Unidad u WHERE u.idunidad = :idunidad"), @NamedQuery(name = "Unidad.findByCodigounidad", query = "SELECT u FROM Unidad u WHERE u.codigounidad = :codigounidad"), @NamedQuery(name = "Unidad.findByNombreunidad", query = "SELECT u FROM Unidad u WHERE u.nombreunidad = :nombreunidad"), @NamedQuery(name = "Unidad.findByEstado", query = "SELECT u FROM Unidad u WHERE u.estado = :estado")})
/*     */ public class Unidad
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idunidad")
/*     */   private Integer idunidad;
/*     */   @Size(max = 20)
/*     */   @Column(name = "codigounidad")
/*     */   private String codigounidad;
/*     */   @Size(max = 50)
/*     */   @Column(name = "nombreunidad")
/*     */   private String nombreunidad;
/*     */   @Size(max = 20)
/*     */   @Column(name = "estado")
/*     */   private String estado;
/*     */   @OneToMany(mappedBy = "idunidad")
/*     */   private Collection<Actividad> actividadCollection;
/*     */   @JoinColumn(name = "idunidadesadministrativas", referencedColumnName = "idunidadesadministrativas")
/*     */   @ManyToOne
/*     */   private Unidadesadministrativas idunidadesadministrativas;
/*     */   
/*     */   public Unidad() {}
/*     */   
/*     */   public Unidad(Integer idunidad) {
/*  69 */     this.idunidad = idunidad;
/*     */   }
/*     */   
/*     */   public Integer getIdunidad() {
/*  73 */     return this.idunidad;
/*     */   }
/*     */   
/*     */   public void setIdunidad(Integer idunidad) {
/*  77 */     this.idunidad = idunidad;
/*     */   }
/*     */   
/*     */   public String getCodigounidad() {
/*  81 */     return this.codigounidad;
/*     */   }
/*     */   
/*     */   public void setCodigounidad(String codigounidad) {
/*  85 */     this.codigounidad = Utilidades.quitaCaracteresEspeciales(codigounidad);
/*     */   }
/*     */   
/*     */   public String getNombreunidad() {
/*  89 */     return this.nombreunidad;
/*     */   }
/*     */   
/*     */   public void setNombreunidad(String nombreunidad) {
/*  93 */     this.nombreunidad = Utilidades.quitaCaracteresEspeciales(nombreunidad);
/*     */   }
/*     */   
/*     */   public String getEstado() {
/*  97 */     return this.estado;
/*     */   }
/*     */   
/*     */   public void setEstado(String estado) {
/* 101 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Actividad> getActividadCollection() {
/* 106 */     return this.actividadCollection;
/*     */   }
/*     */   
/*     */   public void setActividadCollection(Collection<Actividad> actividadCollection) {
/* 110 */     this.actividadCollection = actividadCollection;
/*     */   }
/*     */   
/*     */   public Unidadesadministrativas getIdunidadesadministrativas() {
/* 114 */     return this.idunidadesadministrativas;
/*     */   }
/*     */   
/*     */   public void setIdunidadesadministrativas(Unidadesadministrativas idunidadesadministrativas) {
/* 118 */     this.idunidadesadministrativas = idunidadesadministrativas;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 123 */     int hash = 0;
/* 124 */     hash += (this.idunidad != null) ? this.idunidad.hashCode() : 0;
/* 125 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 131 */     if (!(object instanceof Unidad)) {
/* 132 */       return false;
/*     */     }
/* 134 */     Unidad other = (Unidad)object;
/* 135 */     if ((this.idunidad == null && other.idunidad != null) || (this.idunidad != null && !this.idunidad.equals(other.idunidad))) {
/* 136 */       return false;
/*     */     }
/* 138 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 143 */     return "BS.Bpmn.Entidades.Unidad[ idunidad=" + this.idunidad + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Entidades\Unidad.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */