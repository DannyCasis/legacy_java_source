/*     */ package BS.Seguridad.Entidades;
/*     */ 
/*     */ import java.io.Serializable;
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
/*     */ import javax.validation.constraints.NotNull;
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "perfilusuario", schema = "seguridad")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Perfilusuario.findAll", query = "SELECT p FROM Perfilusuario p"), @NamedQuery(name = "Perfilusuario.findAllEstacion", query = "SELECT p FROM Perfilusuario p where p.idusuario.idempleado in (select e.idempleado from Empleado e where e.idestacionDefecto.idestacion = :idestacion)"), @NamedQuery(name = "Perfilusuario.findById", query = "SELECT p FROM Perfilusuario p WHERE p.id = :id"), @NamedQuery(name = "Perfilusuario.findByUsuario", query = "SELECT p FROM Perfilusuario p WHERE p.idusuario.id = :idusuario"), @NamedQuery(name = "Perfilusuario.findByEstado", query = "SELECT p FROM Perfilusuario p WHERE p.estado = :estado")})
/*     */ public class Perfilusuario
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
/*     */   @Column(name = "estado")
/*     */   private boolean estado;
/*     */   @JoinColumn(name = "idusuario", referencedColumnName = "id")
/*     */   @ManyToOne(optional = false)
/*     */   private Usuario idusuario;
/*     */   @JoinColumn(name = "idperfil", referencedColumnName = "id")
/*     */   @ManyToOne(optional = false)
/*     */   private Perfil idperfil;
/*     */   
/*     */   public Perfilusuario() {}
/*     */   
/*     */   public Perfilusuario(Long id) {
/*  61 */     this.id = id;
/*     */   }
/*     */   
/*     */   public Perfilusuario(Long id, boolean estado) {
/*  65 */     this.id = id;
/*  66 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public Long getId() {
/*  70 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(Long id) {
/*  74 */     this.id = id;
/*     */   }
/*     */   
/*     */   public boolean getEstado() {
/*  78 */     return this.estado;
/*     */   }
/*     */   
/*     */   public void setEstado(boolean estado) {
/*  82 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public Usuario getIdusuario() {
/*  86 */     return this.idusuario;
/*     */   }
/*     */   
/*     */   public void setIdusuario(Usuario idusuario) {
/*  90 */     this.idusuario = idusuario;
/*     */   }
/*     */   
/*     */   public Perfil getIdperfil() {
/*  94 */     return this.idperfil;
/*     */   }
/*     */   
/*     */   public void setIdperfil(Perfil idperfil) {
/*  98 */     this.idperfil = idperfil;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 103 */     int hash = 0;
/* 104 */     hash += (this.id != null) ? this.id.hashCode() : 0;
/* 105 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 111 */     if (!(object instanceof Perfilusuario)) {
/* 112 */       return false;
/*     */     }
/* 114 */     Perfilusuario other = (Perfilusuario)object;
/* 115 */     if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
/* 116 */       return false;
/*     */     }
/* 118 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 123 */     return "BS.Seguridad.Entidades.Perfilusuario[ id=" + this.id + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Seguridad\Entidades\Perfilusuario.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */