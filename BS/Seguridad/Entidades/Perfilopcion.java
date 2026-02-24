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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "perfilopcion", schema = "seguridad")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Perfilopcion.findAll", query = "SELECT p FROM Perfilopcion p"), @NamedQuery(name = "Perfilopcion.findByIdPadreIdHijoIdPerfil", query = "SELECT p FROM Perfilopcion p WHERE p.idopcion.idpadre = :idpadre and p.idopcion.idhijo = :idhijo and p.idopcion.idnieto = :idnieto and p.idperfil.id = :idperfil"), @NamedQuery(name = "Perfilopcion.countHijos", query = "SELECT count(p.id) FROM Perfilopcion p WHERE p.idopcion.idpadre = :idpadre"), @NamedQuery(name = "Perfilopcion.countNietos", query = "SELECT count(p.id) FROM Perfilopcion p WHERE p.idopcion.idpadre = :idpadre and p.idopcion.idhijo = :idhijo"), @NamedQuery(name = "Perfilopcion.findByIdPerfil", query = "SELECT p FROM Perfilopcion p WHERE p.idperfil.id = :idperfil"), @NamedQuery(name = "Perfilopcion.findByPerfilOpcion", query = "SELECT p FROM Perfilopcion p WHERE p.idperfil.id = :idperfil and p.idopcion.id = :idopcion"), @NamedQuery(name = "Perfilopcion.findById", query = "SELECT p FROM Perfilopcion p WHERE p.id = :id")})
/*     */ public class Perfilopcion
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id")
/*     */   private Long id;
/*     */   @JoinColumn(name = "idperfil", referencedColumnName = "id")
/*     */   @ManyToOne(optional = false)
/*     */   private Perfil idperfil;
/*     */   @JoinColumn(name = "idopcion", referencedColumnName = "id")
/*     */   @ManyToOne(optional = false)
/*     */   private Opcion idopcion;
/*     */   
/*     */   public Perfilopcion() {}
/*     */   
/*     */   public Perfilopcion(Long id) {
/*  58 */     this.id = id;
/*     */   }
/*     */   
/*     */   public Long getId() {
/*  62 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(Long id) {
/*  66 */     this.id = id;
/*     */   }
/*     */   
/*     */   public Perfil getIdperfil() {
/*  70 */     return this.idperfil;
/*     */   }
/*     */   
/*     */   public void setIdperfil(Perfil idperfil) {
/*  74 */     this.idperfil = idperfil;
/*     */   }
/*     */   
/*     */   public Opcion getIdopcion() {
/*  78 */     return this.idopcion;
/*     */   }
/*     */   
/*     */   public void setIdopcion(Opcion idopcion) {
/*  82 */     this.idopcion = idopcion;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  87 */     int hash = 0;
/*  88 */     hash += (this.id != null) ? this.id.hashCode() : 0;
/*  89 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/*  95 */     if (!(object instanceof Perfilopcion)) {
/*  96 */       return false;
/*     */     }
/*  98 */     Perfilopcion other = (Perfilopcion)object;
/*  99 */     if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
/* 100 */       return false;
/*     */     }
/* 102 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 107 */     return "BS.Seguridad.Entidades.Perfilopcion[ id=" + this.id + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Seguridad\Entidades\Perfilopcion.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */