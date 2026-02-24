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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "botonopcion", schema = "seguridad")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Botonopcion.findAll", query = "SELECT b FROM Botonopcion b"), @NamedQuery(name = "Botonopcion.findById", query = "SELECT b FROM Botonopcion b WHERE b.id = :id")})
/*     */ public class Botonopcion
/*     */   implements Serializable
/*     */ {
/*     */   @Column(name = "estado")
/*     */   private Boolean estado;
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "id")
/*     */   private Long id;
/*     */   @JoinColumn(name = "idopcion", referencedColumnName = "id")
/*     */   @ManyToOne
/*     */   private Opcion idopcion;
/*     */   
/*     */   public Botonopcion() {}
/*     */   
/*     */   public Botonopcion(Long id) {
/*  55 */     this.id = id;
/*     */   }
/*     */   
/*     */   public Long getId() {
/*  59 */     return this.id;
/*     */   }
/*     */   
/*     */   public void setId(Long id) {
/*  63 */     this.id = id;
/*     */   }
/*     */   
/*     */   public Opcion getIdopcion() {
/*  67 */     return this.idopcion;
/*     */   }
/*     */   
/*     */   public void setIdopcion(Opcion idopcion) {
/*  71 */     this.idopcion = idopcion;
/*     */   }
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
/*     */   public int hashCode() {
/*  84 */     int hash = 0;
/*  85 */     hash += (this.id != null) ? this.id.hashCode() : 0;
/*  86 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/*  92 */     if (!(object instanceof Botonopcion)) {
/*  93 */       return false;
/*     */     }
/*  95 */     Botonopcion other = (Botonopcion)object;
/*  96 */     if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
/*  97 */       return false;
/*     */     }
/*  99 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 104 */     return "BS.Seguridad.Entidades.Botonopcion[ id=" + this.id + " ]";
/*     */   }
/*     */   
/*     */   public Boolean getEstado() {
/* 108 */     return this.estado;
/*     */   }
/*     */   
/*     */   public void setEstado(Boolean estado) {
/* 112 */     this.estado = estado;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Seguridad\Entidades\Botonopcion.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */