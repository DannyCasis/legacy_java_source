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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "proceso", schema = "bpmn")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Proceso.findAll", query = "SELECT p FROM Proceso p order by p.nombreproceso"), @NamedQuery(name = "Proceso.findByIdproceso", query = "SELECT p FROM Proceso p WHERE p.idproceso = :idproceso order by p.nombreproceso"), @NamedQuery(name = "Proceso.findByIdMacroproceso", query = "SELECT p FROM Proceso p WHERE p.idmacroproceso.idmacroproceso = :idmacroproceso and p.estado='AC' order by p.nombreproceso"), @NamedQuery(name = "Proceso.findByIdMacroprocesoCompleto", query = "SELECT p FROM Proceso p WHERE p.idmacroproceso.idmacroproceso = :idmacroproceso order by p.nombreproceso"), @NamedQuery(name = "Proceso.findByNombreproceso", query = "SELECT p FROM Proceso p WHERE p.nombreproceso = :nombreproceso order by p.nombreproceso"), @NamedQuery(name = "Proceso.findByTipo", query = "SELECT p FROM Proceso p WHERE p.idmacroproceso.tipo = :tipo and p.estado='AC' order by p.nombreproceso"), @NamedQuery(name = "Proceso.findByEstado", query = "SELECT p FROM Proceso p WHERE p.estado = :estado order by p.nombreproceso")})
/*     */ public class Proceso
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idproceso")
/*     */   private Integer idproceso;
/*     */   @Size(max = 200)
/*     */   @Column(name = "nombreproceso")
/*     */   private String nombreproceso;
/*     */   @Size(max = 20)
/*     */   @Column(name = "estado")
/*     */   private String estado;
/*     */   @JoinColumn(name = "idmacroproceso", referencedColumnName = "idmacroproceso")
/*     */   @ManyToOne
/*     */   private Macroproceso idmacroproceso;
/*     */   @OneToMany(mappedBy = "idproceso")
/*     */   private Collection<Subproceso> subprocesoCollection;
/*     */   
/*     */   public Proceso() {}
/*     */   
/*     */   public Proceso(Integer idproceso) {
/*  68 */     this.idproceso = idproceso;
/*     */   }
/*     */   
/*     */   public Integer getIdproceso() {
/*  72 */     return this.idproceso;
/*     */   }
/*     */   
/*     */   public void setIdproceso(Integer idproceso) {
/*  76 */     this.idproceso = idproceso;
/*     */   }
/*     */   
/*     */   public String getNombreproceso() {
/*  80 */     return this.nombreproceso;
/*     */   }
/*     */   
/*     */   public void setNombreproceso(String nombreproceso) {
/*  84 */     this.nombreproceso = Utilidades.quitaCaracteresEspeciales(nombreproceso);
/*     */   }
/*     */   
/*     */   public String getEstado() {
/*  88 */     return this.estado;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/*  92 */     String estadoS = "ACTIVO";
/*  93 */     if (this.estado.equals("IN")) {
/*  94 */       estadoS = "INACTIVO";
/*     */     }
/*  96 */     return estadoS;
/*     */   }
/*     */   
/*     */   public void setEstado(String estado) {
/* 100 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public Macroproceso getIdmacroproceso() {
/* 104 */     return this.idmacroproceso;
/*     */   }
/*     */   
/*     */   public void setIdmacroproceso(Macroproceso idmacroproceso) {
/* 108 */     this.idmacroproceso = idmacroproceso;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Subproceso> getSubprocesoCollection() {
/* 113 */     return this.subprocesoCollection;
/*     */   }
/*     */   
/*     */   public void setSubprocesoCollection(Collection<Subproceso> subprocesoCollection) {
/* 117 */     this.subprocesoCollection = subprocesoCollection;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 122 */     int hash = 0;
/* 123 */     hash += (this.idproceso != null) ? this.idproceso.hashCode() : 0;
/* 124 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 130 */     if (!(object instanceof Proceso)) {
/* 131 */       return false;
/*     */     }
/* 133 */     Proceso other = (Proceso)object;
/* 134 */     if ((this.idproceso == null && other.idproceso != null) || (this.idproceso != null && !this.idproceso.equals(other.idproceso))) {
/* 135 */       return false;
/*     */     }
/* 137 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 142 */     return "BS.Bpmn.Entidades.Proceso[ idproceso=" + this.idproceso + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Entidades\Proceso.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */