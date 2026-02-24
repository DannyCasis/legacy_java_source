/*     */ package BS.Produccion.Entidades;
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
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "proyecto", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Proyecto.findAll", query = "SELECT p FROM Proyecto p order by p.descripcion"), @NamedQuery(name = "Proyecto.findByIdproyecto", query = "SELECT p FROM Proyecto p WHERE p.idproyecto = :idproyecto order by p.descripcion"), @NamedQuery(name = "Proyecto.findByEstacion", query = "SELECT p FROM Proyecto p WHERE p.idestacion.idestacion = :idestacion order by p.descripcion"), @NamedQuery(name = "Proyecto.findByDescripcion", query = "SELECT p FROM Proyecto p WHERE p.descripcion = :descripcion order by p.descripcion"), @NamedQuery(name = "Proyecto.findByIdsubprocesoDescripcion", query = "SELECT p FROM Proyecto p WHERE p.idsubproceso = :idsubproceso and p.descripcion = :descripcion order by p.descripcion"), @NamedQuery(name = "Proyecto.findByIdsubprocesoEstacion", query = "SELECT p FROM Proyecto p WHERE p.idsubproceso = :idsubproceso and p.idestacion.idestacion = :idestacion order by p.descripcion"), @NamedQuery(name = "Proyecto.findByIdsubproceso", query = "SELECT p FROM Proyecto p WHERE p.idsubproceso = :idsubproceso order by p.descripcion")})
/*     */ public class Proyecto
/*     */   implements Serializable
/*     */ {
/*     */   @JoinColumn(name = "idestacion", referencedColumnName = "idestacion")
/*     */   @ManyToOne
/*     */   private Estacion idestacion;
/*     */   @OneToMany(mappedBy = "idproyecto")
/*     */   private Collection<Poa> poaCollection;
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idproyecto")
/*     */   private Integer idproyecto;
/*     */   @Size(max = 200)
/*     */   @Column(name = "descripcion")
/*     */   private String descripcion;
/*     */   @Column(name = "idsubproceso")
/*     */   private Integer idsubproceso;
/*     */   @OneToMany(mappedBy = "idproyecto")
/*     */   private Collection<Especie> especieCollection;
/*     */   
/*     */   public Proyecto() {}
/*     */   
/*     */   public Proyecto(Integer idproyecto) {
/*  69 */     this.idproyecto = idproyecto;
/*     */   }
/*     */   
/*     */   public Integer getIdproyecto() {
/*  73 */     return this.idproyecto;
/*     */   }
/*     */   
/*     */   public void setIdproyecto(Integer idproyecto) {
/*  77 */     this.idproyecto = idproyecto;
/*     */   }
/*     */   
/*     */   public String getDescripcion() {
/*  81 */     return this.descripcion;
/*     */   }
/*     */   
/*     */   public void setDescripcion(String descripcion) {
/*  85 */     this.descripcion = Utilidades.quitaCaracteresEspeciales(descripcion);
/*     */   }
/*     */   
/*     */   public Integer getIdsubproceso() {
/*  89 */     return this.idsubproceso;
/*     */   }
/*     */   
/*     */   public void setIdsubproceso(Integer idsubproceso) {
/*  93 */     this.idsubproceso = idsubproceso;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Especie> getEspecieCollection() {
/*  98 */     return this.especieCollection;
/*     */   }
/*     */   
/*     */   public void setEspecieCollection(Collection<Especie> especieCollection) {
/* 102 */     this.especieCollection = especieCollection;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 107 */     int hash = 0;
/* 108 */     hash += (this.idproyecto != null) ? this.idproyecto.hashCode() : 0;
/* 109 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 115 */     if (!(object instanceof Proyecto)) {
/* 116 */       return false;
/*     */     }
/* 118 */     Proyecto other = (Proyecto)object;
/* 119 */     if ((this.idproyecto == null && other.idproyecto != null) || (this.idproyecto != null && !this.idproyecto.equals(other.idproyecto))) {
/* 120 */       return false;
/*     */     }
/* 122 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 127 */     return "BS.Produccion.Entidades.Proyecto[ idproyecto=" + this.idproyecto + " ]";
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Poa> getPoaCollection() {
/* 132 */     return this.poaCollection;
/*     */   }
/*     */   
/*     */   public void setPoaCollection(Collection<Poa> poaCollection) {
/* 136 */     this.poaCollection = poaCollection;
/*     */   }
/*     */   
/*     */   public Estacion getIdestacion() {
/* 140 */     return this.idestacion;
/*     */   }
/*     */   
/*     */   public void setIdestacion(Estacion idestacion) {
/* 144 */     this.idestacion = idestacion;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Proyecto.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */