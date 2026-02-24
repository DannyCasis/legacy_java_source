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
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "subproceso", schema = "bpmn")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Subproceso.findAll", query = "SELECT s FROM Subproceso s order by s.idproceso.nombreproceso, s.nombresubproceso"), @NamedQuery(name = "Subproceso.findAllProcesoActivo", query = "SELECT s FROM Subproceso s where s.idproceso.estado = 'AC' order by s.idproceso.nombreproceso, s.nombresubproceso"), @NamedQuery(name = "Subproceso.findByIdsubproceso", query = "SELECT s FROM Subproceso s WHERE s.idsubproceso = :idsubproceso order by s.nombresubproceso"), @NamedQuery(name = "Subproceso.findByProceso", query = "SELECT s FROM Subproceso s WHERE s.idproceso.idproceso = :idproceso and s.estado='AC' order by s.nombresubproceso"), @NamedQuery(name = "Subproceso.findByProcesoCompleto", query = "SELECT s FROM Subproceso s WHERE s.idproceso.idproceso = :idproceso order by s.nombresubproceso"), @NamedQuery(name = "Subproceso.findByNombresubproceso", query = "SELECT s FROM Subproceso s WHERE s.nombresubproceso = :nombresubproceso order by s.nombresubproceso"), @NamedQuery(name = "Subproceso.findByTipo", query = "SELECT s FROM Subproceso s WHERE s.idproceso.idmacroproceso.tipo = :tipo and s.estado='AC' order by s.nombresubproceso"), @NamedQuery(name = "Subproceso.findByEstado", query = "SELECT s FROM Subproceso s WHERE s.estado = :estado order by s.nombresubproceso")})
/*     */ public class Subproceso
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idsubproceso")
/*     */   private Integer idsubproceso;
/*     */   @Size(max = 200)
/*     */   @Column(name = "nombresubproceso")
/*     */   private String nombresubproceso;
/*     */   @Size(max = 20)
/*     */   @Column(name = "estado")
/*     */   private String estado;
/*     */   @JoinColumn(name = "idproceso", referencedColumnName = "idproceso")
/*     */   @ManyToOne
/*     */   private Proceso idproceso;
/*     */   @OneToMany(mappedBy = "idsubproceso")
/*     */   private Collection<Actividad> actividadCollection;
/*     */   
/*     */   public Subproceso() {}
/*     */   
/*     */   public Subproceso(Integer idsubproceso) {
/*  69 */     this.idsubproceso = idsubproceso;
/*     */   }
/*     */   
/*     */   public Integer getIdsubproceso() {
/*  73 */     return this.idsubproceso;
/*     */   }
/*     */   
/*     */   public void setIdsubproceso(Integer idsubproceso) {
/*  77 */     this.idsubproceso = idsubproceso;
/*     */   }
/*     */   
/*     */   public String getNombresubproceso() {
/*  81 */     return this.nombresubproceso;
/*     */   }
/*     */   
/*     */   public void setNombresubproceso(String nombresubproceso) {
/*  85 */     this.nombresubproceso = Utilidades.quitaCaracteresEspeciales(nombresubproceso);
/*     */   }
/*     */   
/*     */   public String getEstado() {
/*  89 */     return this.estado;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/*  93 */     String estadoS = "ACTIVO";
/*  94 */     if (this.estado.equals("IN")) {
/*  95 */       estadoS = "INACTIVO";
/*     */     }
/*  97 */     return estadoS;
/*     */   }
/*     */ 
/*     */   
/*     */   public void setEstado(String estado) {
/* 102 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public Proceso getIdproceso() {
/* 106 */     return this.idproceso;
/*     */   }
/*     */   
/*     */   public void setIdproceso(Proceso idproceso) {
/* 110 */     this.idproceso = idproceso;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Actividad> getActividadCollection() {
/* 115 */     return this.actividadCollection;
/*     */   }
/*     */   
/*     */   public void setActividadCollection(Collection<Actividad> actividadCollection) {
/* 119 */     this.actividadCollection = actividadCollection;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 124 */     int hash = 0;
/* 125 */     hash += (this.idsubproceso != null) ? this.idsubproceso.hashCode() : 0;
/* 126 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 132 */     if (!(object instanceof Subproceso)) {
/* 133 */       return false;
/*     */     }
/* 135 */     Subproceso other = (Subproceso)object;
/* 136 */     if ((this.idsubproceso == null && other.idsubproceso != null) || (this.idsubproceso != null && !this.idsubproceso.equals(other.idsubproceso))) {
/* 137 */       return false;
/*     */     }
/* 139 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 144 */     return "BS.Bpmn.Entidades.Subproceso[ idsubproceso=" + this.idsubproceso + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Entidades\Subproceso.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */