/*     */ package BS.Produccion.Entidades;
/*     */ 
/*     */ import java.io.Serializable;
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "equipos", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Equipos.findAll", query = "SELECT e FROM Equipos e order by e.tipo, e.nombre"), @NamedQuery(name = "Equipos.findByIdequipos", query = "SELECT e FROM Equipos e WHERE e.idequipos = :idequipos order by e.tipo, e.nombre"), @NamedQuery(name = "Equipos.findByNombre", query = "SELECT e FROM Equipos e WHERE e.nombre = :nombre order by e.tipo, e.nombre"), @NamedQuery(name = "Equipos.findByNombreTipo", query = "SELECT e FROM Equipos e WHERE e.nombre = :nombre and e.tipo = :tipo order by e.tipo, e.nombre"), @NamedQuery(name = "Equipos.findByTipo", query = "SELECT e FROM Equipos e WHERE e.tipo = :tipo order by e.tipo, e.nombre")})
/*     */ public class Equipos
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idequipos")
/*     */   private Integer idequipos;
/*     */   @Size(max = 500)
/*     */   @Column(name = "nombre")
/*     */   private String nombre;
/*     */   @Size(max = 100)
/*     */   @Column(name = "tipo")
/*     */   private String tipo;
/*     */   
/*     */   public Equipos() {}
/*     */   
/*     */   public Equipos(Integer idequipos) {
/*  55 */     this.idequipos = idequipos;
/*     */   }
/*     */   
/*     */   public Integer getIdequipos() {
/*  59 */     return this.idequipos;
/*     */   }
/*     */   
/*     */   public void setIdequipos(Integer idequipos) {
/*  63 */     this.idequipos = idequipos;
/*     */   }
/*     */   
/*     */   public String getNombre() {
/*  67 */     return this.nombre;
/*     */   }
/*     */   
/*     */   public void setNombre(String nombre) {
/*  71 */     this.nombre = nombre;
/*     */   }
/*     */   
/*     */   public String getTipo() {
/*  75 */     return this.tipo;
/*     */   }
/*     */   
/*     */   public void setTipo(String tipo) {
/*  79 */     this.tipo = tipo;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  84 */     int hash = 0;
/*  85 */     hash += (this.idequipos != null) ? this.idequipos.hashCode() : 0;
/*  86 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/*  92 */     if (!(object instanceof Equipos)) {
/*  93 */       return false;
/*     */     }
/*  95 */     Equipos other = (Equipos)object;
/*  96 */     if ((this.idequipos == null && other.idequipos != null) || (this.idequipos != null && !this.idequipos.equals(other.idequipos))) {
/*  97 */       return false;
/*     */     }
/*  99 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 104 */     return "BS.Produccion.Entidades.Equipos[ idequipos=" + this.idequipos + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Equipos.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */