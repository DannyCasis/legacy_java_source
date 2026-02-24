/*     */ package BS.Servicios.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import java.io.Serializable;
/*     */ import javax.persistence.Basic;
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
/*     */ import javax.validation.constraints.NotNull;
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
/*     */ @Entity
/*     */ @Table(name = "categorialab", schema = "servicios")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Categorialab.findAll", query = "SELECT c FROM Categorialab c order by c.estado,c.idlaboratorio.idestacion.nombreestacion, c.idlaboratorio.nombrelaboratorio,c.nombre"), @NamedQuery(name = "Categorialab.findByIdcategorialab", query = "SELECT c FROM Categorialab c WHERE c.idcategorialab = :idcategorialab"), @NamedQuery(name = "Categorialab.findByNombre", query = "SELECT c FROM Categorialab c WHERE c.nombre = :nombre"), @NamedQuery(name = "Categorialab.findbyNombreLab", query = "SELECT c FROM Categorialab c WHERE c.nombre = :nombre and c.idlaboratorio.idlaboratorio = :idlaboratorio"), @NamedQuery(name = "Categorialab.findByDescripcion", query = "SELECT c FROM Categorialab c WHERE c.descripcion = :descripcion"), @NamedQuery(name = "Categorialab.findbyEstadoLab", query = "SELECT c FROM Categorialab c WHERE c.estado = :estado and c.idlaboratorio.idlaboratorio = :idlaboratorio order by c.nombre, c.estado"), @NamedQuery(name = "Categorialab.findByEstado", query = "SELECT c FROM Categorialab c WHERE c.estado = :estado order by c.nombre, c.estado")})
/*     */ public class Categorialab
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idcategorialab")
/*     */   private Integer idcategorialab;
/*     */   @Size(max = 200)
/*     */   @Column(name = "nombre")
/*     */   private String nombre;
/*     */   @Size(max = 1000)
/*     */   @Column(name = "descripcion")
/*     */   private String descripcion;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "estado")
/*     */   private Boolean estado;
/*     */   @JoinColumn(name = "idlaboratorio", referencedColumnName = "idlaboratorio")
/*     */   @ManyToOne
/*     */   private Laboratorio idlaboratorio;
/*     */   
/*     */   public Categorialab() {}
/*     */   
/*     */   public Categorialab(Integer idcategorialab) {
/*  71 */     this.idcategorialab = idcategorialab;
/*     */   }
/*     */   
/*     */   public Categorialab(Integer idcategorialab, Boolean estado) {
/*  75 */     this.idcategorialab = idcategorialab;
/*  76 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public Integer getIdcategorialab() {
/*  80 */     return this.idcategorialab;
/*     */   }
/*     */   
/*     */   public void setIdcategorialab(Integer idcategorialab) {
/*  84 */     this.idcategorialab = idcategorialab;
/*     */   }
/*     */   
/*     */   public String getNombre() {
/*  88 */     return Utilidades.quitaCaracteresEspeciales(this.nombre);
/*     */   }
/*     */   
/*     */   public void setNombre(String nombre) {
/*  92 */     this.nombre = Utilidades.quitaCaracteresEspeciales(nombre);
/*     */   }
/*     */   
/*     */   public String getDescripcion() {
/*  96 */     return Utilidades.quitaCaracteresEspeciales(this.descripcion);
/*     */   }
/*     */   
/*     */   public void setDescripcion(String descripcion) {
/* 100 */     this.descripcion = Utilidades.quitaCaracteresEspeciales(descripcion);
/*     */   }
/*     */   
/*     */   public Boolean getEstado() {
/* 104 */     return this.estado;
/*     */   }
/*     */   
/*     */   public void setEstado(Boolean estado) {
/* 108 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public Laboratorio getIdlaboratorio() {
/* 112 */     return this.idlaboratorio;
/*     */   }
/*     */   
/*     */   public void setIdlaboratorio(Laboratorio idlaboratorio) {
/* 116 */     this.idlaboratorio = idlaboratorio;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/* 120 */     String estadoS = "ACTIVO";
/* 121 */     if (this.estado != null && !this.estado.booleanValue()) {
/* 122 */       estadoS = "INACTIVO";
/*     */     }
/* 124 */     return estadoS;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 129 */     int hash = 0;
/* 130 */     hash += (this.idcategorialab != null) ? this.idcategorialab.hashCode() : 0;
/* 131 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 137 */     if (!(object instanceof Categorialab)) {
/* 138 */       return false;
/*     */     }
/* 140 */     Categorialab other = (Categorialab)object;
/* 141 */     if ((this.idcategorialab == null && other.idcategorialab != null) || (this.idcategorialab != null && !this.idcategorialab.equals(other.idcategorialab))) {
/* 142 */       return false;
/*     */     }
/* 144 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 149 */     return "BS.Servicios.Entidades.Categorialab[ idcategorialab=" + this.idcategorialab + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Categorialab.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */