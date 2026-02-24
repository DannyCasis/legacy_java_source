/*     */ package BS.Servicios.Entidades;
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "recurso", schema = "servicios")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Recurso.findAll", query = "SELECT r FROM Recurso r order by r.nombre"), @NamedQuery(name = "Recurso.findByIdrecurso", query = "SELECT r FROM Recurso r WHERE r.idrecurso = :idrecurso"), @NamedQuery(name = "Recurso.findByNombre", query = "SELECT r FROM Recurso r WHERE r.nombre = :nombre"), @NamedQuery(name = "Recurso.findByDescripcion", query = "SELECT r FROM Recurso r WHERE r.descripcion = :descripcion"), @NamedQuery(name = "Recurso.findByEstado", query = "SELECT r FROM Recurso r WHERE r.estado = :estado order by r.nombre"), @NamedQuery(name = "Recurso.findByValor", query = "SELECT r FROM Recurso r WHERE r.valor = :valor"), @NamedQuery(name = "Recurso.findByIdunidad", query = "SELECT r FROM Recurso r WHERE r.idunidad = :idunidad")})
/*     */ public class Recurso
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idrecurso")
/*     */   private Integer idrecurso;
/*     */   @Size(max = 200)
/*     */   @Column(name = "nombre")
/*     */   private String nombre;
/*     */   @Size(max = 200)
/*     */   @Column(name = "descripcion")
/*     */   private String descripcion;
/*     */   @Column(name = "estado")
/*     */   private Boolean estado;
/*     */   @Column(name = "valor")
/*     */   private BigDecimal valor;
/*     */   @Column(name = "idunidad")
/*     */   private Integer idunidad;
/*     */   @Transient
/*     */   private String unidad;
/*     */   
/*     */   public Recurso() {}
/*     */   
/*     */   public Recurso(Integer idrecurso) {
/*  69 */     this.idrecurso = idrecurso;
/*     */   }
/*     */   
/*     */   public Integer getIdrecurso() {
/*  73 */     return this.idrecurso;
/*     */   }
/*     */   
/*     */   public void setIdrecurso(Integer idrecurso) {
/*  77 */     this.idrecurso = idrecurso;
/*     */   }
/*     */   
/*     */   public String getNombre() {
/*  81 */     return this.nombre;
/*     */   }
/*     */   
/*     */   public void setNombre(String nombre) {
/*  85 */     this.nombre = nombre;
/*     */   }
/*     */   
/*     */   public String getDescripcion() {
/*  89 */     return this.descripcion;
/*     */   }
/*     */   
/*     */   public void setDescripcion(String descripcion) {
/*  93 */     this.descripcion = descripcion;
/*     */   }
/*     */   
/*     */   public Boolean getEstado() {
/*  97 */     return this.estado;
/*     */   }
/*     */   
/*     */   public void setEstado(Boolean estado) {
/* 101 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public BigDecimal getValor() {
/* 105 */     return this.valor;
/*     */   }
/*     */   
/*     */   public void setValor(BigDecimal valor) {
/* 109 */     this.valor = valor;
/*     */   }
/*     */   
/*     */   public Integer getIdunidad() {
/* 113 */     return this.idunidad;
/*     */   }
/*     */   
/*     */   public void setIdunidad(Integer idunidad) {
/* 117 */     this.idunidad = idunidad;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/* 121 */     String estadoS = "ACTIVO";
/* 122 */     if (this.estado != null && !this.estado.booleanValue()) {
/* 123 */       estadoS = "INACTIVO";
/*     */     }
/* 125 */     return estadoS;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 130 */     int hash = 0;
/* 131 */     hash += (this.idrecurso != null) ? this.idrecurso.hashCode() : 0;
/* 132 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 138 */     if (!(object instanceof Recurso)) {
/* 139 */       return false;
/*     */     }
/* 141 */     Recurso other = (Recurso)object;
/* 142 */     if ((this.idrecurso == null && other.idrecurso != null) || (this.idrecurso != null && !this.idrecurso.equals(other.idrecurso))) {
/* 143 */       return false;
/*     */     }
/* 145 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 150 */     return "BS.Servicios.Entidades.Recurso[ idrecurso=" + this.idrecurso + " ]";
/*     */   }
/*     */   
/*     */   public String getUnidad() {
/* 154 */     return this.unidad;
/*     */   }
/*     */   
/*     */   public void setUnidad(String unidad) {
/* 158 */     this.unidad = unidad;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Recurso.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */