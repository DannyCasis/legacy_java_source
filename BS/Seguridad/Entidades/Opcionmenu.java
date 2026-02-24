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
/*     */ @Cacheable(false)
/*     */ @Table(name = "opcionmenu", schema = "seguridad")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Opcionmenu.findAll", query = "SELECT o FROM Opcionmenu o"), @NamedQuery(name = "Opcionmenu.findByIdopcionmenu", query = "SELECT o FROM Opcionmenu o WHERE o.idopcionmenu = :idopcionmenu"), @NamedQuery(name = "Opcionmenu.findByNombre", query = "SELECT o FROM Opcionmenu o WHERE o.nombre = :nombre"), @NamedQuery(name = "Opcionmenu.findByDescripcion", query = "SELECT o FROM Opcionmenu o WHERE o.descripcion = :descripcion"), @NamedQuery(name = "Opcionmenu.findByIdpadre", query = "SELECT o FROM Opcionmenu o WHERE o.idpadre = :idpadre"), @NamedQuery(name = "Opcionmenu.findByNivel", query = "SELECT o FROM Opcionmenu o WHERE o.nivel = :nivel"), @NamedQuery(name = "Opcionmenu.findByNivelEstado", query = "SELECT o FROM Opcionmenu o WHERE o.nivel = :nivel and o.estado = :estado"), @NamedQuery(name = "Opcionmenu.findByOrden", query = "SELECT o FROM Opcionmenu o WHERE o.orden = :orden"), @NamedQuery(name = "Opcionmenu.findByAccion", query = "SELECT o FROM Opcionmenu o WHERE o.accion = :accion"), @NamedQuery(name = "Opcionmenu.findByEstado", query = "SELECT o FROM Opcionmenu o WHERE o.estado = :estado")})
/*     */ public class Opcionmenu
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idopcionmenu")
/*     */   private Integer idopcionmenu;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "nombre")
/*     */   private String nombre;
/*     */   @Size(max = 500)
/*     */   @Column(name = "descripcion")
/*     */   private String descripcion;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "idpadre")
/*     */   private Integer idpadre;
/*     */   @Column(name = "nivel")
/*     */   private Integer nivel;
/*     */   @Column(name = "orden")
/*     */   private Integer orden;
/*     */   @Size(max = 250)
/*     */   @Column(name = "accion")
/*     */   private String accion;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "estado")
/*     */   private boolean estado;
/*     */   @JoinColumn(name = "idsistema", referencedColumnName = "id")
/*     */   @ManyToOne(optional = false)
/*     */   private Sistema idsistema;
/*     */   
/*     */   public Opcionmenu() {}
/*     */   
/*     */   public Opcionmenu(Integer idopcionmenu) {
/*  84 */     this.idopcionmenu = idopcionmenu;
/*     */   }
/*     */   
/*     */   public Opcionmenu(Integer idopcionmenu, String nombre, Integer idpadre, boolean estado) {
/*  88 */     this.idopcionmenu = idopcionmenu;
/*  89 */     this.nombre = nombre;
/*  90 */     this.idpadre = idpadre;
/*  91 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public Integer getIdopcionmenu() {
/*  95 */     return this.idopcionmenu;
/*     */   }
/*     */   
/*     */   public void setIdopcionmenu(Integer idopcionmenu) {
/*  99 */     this.idopcionmenu = idopcionmenu;
/*     */   }
/*     */   
/*     */   public String getNombre() {
/* 103 */     return this.nombre;
/*     */   }
/*     */   
/*     */   public void setNombre(String nombre) {
/* 107 */     this.nombre = nombre;
/*     */   }
/*     */   
/*     */   public String getDescripcion() {
/* 111 */     return this.descripcion;
/*     */   }
/*     */   
/*     */   public void setDescripcion(String descripcion) {
/* 115 */     this.descripcion = descripcion;
/*     */   }
/*     */   
/*     */   public Integer getIdpadre() {
/* 119 */     return this.idpadre;
/*     */   }
/*     */   
/*     */   public void setIdpadre(Integer idpadre) {
/* 123 */     this.idpadre = idpadre;
/*     */   }
/*     */   
/*     */   public Integer getNivel() {
/* 127 */     return this.nivel;
/*     */   }
/*     */   
/*     */   public void setNivel(Integer nivel) {
/* 131 */     this.nivel = nivel;
/*     */   }
/*     */   
/*     */   public Integer getOrden() {
/* 135 */     return this.orden;
/*     */   }
/*     */   
/*     */   public void setOrden(Integer orden) {
/* 139 */     this.orden = orden;
/*     */   }
/*     */   
/*     */   public String getAccion() {
/* 143 */     return this.accion;
/*     */   }
/*     */   
/*     */   public void setAccion(String accion) {
/* 147 */     this.accion = accion;
/*     */   }
/*     */   
/*     */   public boolean getEstado() {
/* 151 */     return this.estado;
/*     */   }
/*     */   
/*     */   public void setEstado(boolean estado) {
/* 155 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public Sistema getIdsistema() {
/* 159 */     return this.idsistema;
/*     */   }
/*     */   
/*     */   public void setIdsistema(Sistema idsistema) {
/* 163 */     this.idsistema = idsistema;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 168 */     int hash = 0;
/* 169 */     hash += (this.idopcionmenu != null) ? this.idopcionmenu.hashCode() : 0;
/* 170 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 176 */     if (!(object instanceof Opcionmenu)) {
/* 177 */       return false;
/*     */     }
/* 179 */     Opcionmenu other = (Opcionmenu)object;
/* 180 */     if ((this.idopcionmenu == null && other.idopcionmenu != null) || (this.idopcionmenu != null && !this.idopcionmenu.equals(other.idopcionmenu))) {
/* 181 */       return false;
/*     */     }
/* 183 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 188 */     return "BS.Seguridad.Entidades.Opcionmenu[ idopcionmenu=" + this.idopcionmenu + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Seguridad\Entidades\Opcionmenu.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */