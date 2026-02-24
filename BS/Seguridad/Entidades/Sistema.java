/*     */ package BS.Seguridad.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import java.io.Serializable;
/*     */ import java.util.Collection;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.Cacheable;
/*     */ import javax.persistence.CascadeType;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.Entity;
/*     */ import javax.persistence.GeneratedValue;
/*     */ import javax.persistence.GenerationType;
/*     */ import javax.persistence.Id;
/*     */ import javax.persistence.NamedQueries;
/*     */ import javax.persistence.NamedQuery;
/*     */ import javax.persistence.OneToMany;
/*     */ import javax.persistence.Table;
/*     */ import javax.validation.constraints.NotNull;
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "sistema", schema = "seguridad")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Sistema.findAll", query = "SELECT s FROM Sistema s"), @NamedQuery(name = "Sistema.findById", query = "SELECT s FROM Sistema s WHERE s.id = :id"), @NamedQuery(name = "Sistema.findByNombre", query = "SELECT s FROM Sistema s WHERE s.nombre = :nombre"), @NamedQuery(name = "Sistema.findByEstado", query = "SELECT s FROM Sistema s WHERE s.estado = :estado")})
/*     */ public class Sistema
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id")
/*     */   private Long id;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Size(max = 100)
/*     */   @Column(name = "nombre")
/*     */   private String nombre;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "estado")
/*     */   private boolean estado;
/*     */   @OneToMany(cascade = {CascadeType.ALL}, mappedBy = "idsistema")
/*     */   private Collection<Opcion> opcionCollection;
/*     */   
/*     */   public Sistema() {}
/*     */   
/*     */   public Sistema(Long id) {
/*  65 */     this.id = id;
/*     */   }
/*     */   
/*     */   public Sistema(Long id, String nombre, boolean estado) {
/*  69 */     this.id = id;
/*  70 */     this.nombre = nombre;
/*  71 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public Long getId() {
/*  75 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(Long id) {
/*  79 */     this.id = id;
/*     */   }
/*     */   
/*     */   public String getNombre() {
/*  83 */     return this.nombre;
/*     */   }
/*     */   
/*     */   public void setNombre(String nombre) {
/*  87 */     this.nombre = Utilidades.quitaCaracteresEspecialesSinMayusculas(nombre);
/*     */   }
/*     */   
/*     */   public boolean getEstado() {
/*  91 */     return this.estado;
/*     */   }
/*     */   
/*     */   public void setEstado(boolean estado) {
/*  95 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Opcion> getOpcionCollection() {
/* 100 */     return this.opcionCollection;
/*     */   }
/*     */   
/*     */   public void setOpcionCollection(Collection<Opcion> opcionCollection) {
/* 104 */     this.opcionCollection = opcionCollection;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 109 */     int hash = 0;
/* 110 */     hash += (this.id != null) ? this.id.hashCode() : 0;
/* 111 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 117 */     if (!(object instanceof Sistema)) {
/* 118 */       return false;
/*     */     }
/* 120 */     Sistema other = (Sistema)object;
/* 121 */     if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
/* 122 */       return false;
/*     */     }
/* 124 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 129 */     return "BS.Seguridad.Entidades.Sistema[ id=" + this.id + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Seguridad\Entidades\Sistema.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */