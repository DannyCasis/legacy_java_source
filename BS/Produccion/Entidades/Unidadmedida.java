/*     */ package BS.Produccion.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import java.io.Serializable;
/*     */ import java.util.List;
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
/*     */ @Table(name = "unidadmedida", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Unidadmedida.findAll", query = "SELECT u FROM Unidadmedida u order by u.nombrelargo"), @NamedQuery(name = "Unidadmedida.findByIdunidadmedida", query = "SELECT u FROM Unidadmedida u WHERE u.idunidadmedida = :idunidadmedida"), @NamedQuery(name = "Unidadmedida.findByNombrelargo", query = "SELECT u FROM Unidadmedida u WHERE u.nombrelargo = :nombrelargo"), @NamedQuery(name = "Unidadmedida.findByNombrecorto", query = "SELECT u FROM Unidadmedida u WHERE u.nombrecorto = :nombrecorto"), @NamedQuery(name = "Unidadmedida.findByEstadounidad", query = "SELECT u FROM Unidadmedida u WHERE u.estadounidad = :estadounidad order by u.nombrelargo")})
/*     */ public class Unidadmedida
/*     */   implements Serializable
/*     */ {
/*     */   @OneToMany(cascade = {CascadeType.ALL}, mappedBy = "idunidadmedida")
/*     */   private List<Unidadesvariable> unidadesvariableList;
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idunidadmedida")
/*     */   private Integer idunidadmedida;
/*     */   @Size(max = 20)
/*     */   @Column(name = "nombrelargo")
/*     */   private String nombrelargo;
/*     */   @Size(max = 10)
/*     */   @Column(name = "nombrecorto")
/*     */   private String nombrecorto;
/*     */   @Size(max = 20)
/*     */   @Column(name = "estadounidad")
/*     */   private String estadounidad;
/*     */   
/*     */   public Unidadmedida() {}
/*     */   
/*     */   public Unidadmedida(Integer idunidadmedida) {
/*  68 */     this.idunidadmedida = idunidadmedida;
/*     */   }
/*     */   
/*     */   public Integer getIdunidadmedida() {
/*  72 */     return this.idunidadmedida;
/*     */   }
/*     */   
/*     */   public void setIdunidadmedida(Integer idunidadmedida) {
/*  76 */     this.idunidadmedida = idunidadmedida;
/*     */   }
/*     */   
/*     */   public String getNombrelargo() {
/*  80 */     return Utilidades.quitaCaracteresEspeciales(this.nombrelargo);
/*     */   }
/*     */   
/*     */   public void setNombrelargo(String nombrelargo) {
/*  84 */     this.nombrelargo = Utilidades.quitaCaracteresEspeciales(nombrelargo);
/*     */   }
/*     */   
/*     */   public String getNombrecorto() {
/*  88 */     return Utilidades.quitaCaracteresEspeciales(this.nombrecorto);
/*     */   }
/*     */   
/*     */   public void setNombrecorto(String nombrecorto) {
/*  92 */     this.nombrecorto = Utilidades.quitaCaracteresEspeciales(nombrecorto);
/*     */   }
/*     */   
/*     */   public String getEstadounidad() {
/*  96 */     return this.estadounidad;
/*     */   }
/*     */   
/*     */   public void setEstadounidad(String estadounidad) {
/* 100 */     this.estadounidad = estadounidad;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/* 104 */     String estado = "ACTIVO";
/* 105 */     if (this.estadounidad.equals("IN")) {
/* 106 */       estado = "INACTIVO";
/*     */     }
/* 108 */     return estado;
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
/*     */   
/*     */   public int hashCode() {
/* 122 */     int hash = 0;
/* 123 */     hash += (this.idunidadmedida != null) ? this.idunidadmedida.hashCode() : 0;
/* 124 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 130 */     if (!(object instanceof Unidadmedida)) {
/* 131 */       return false;
/*     */     }
/* 133 */     Unidadmedida other = (Unidadmedida)object;
/* 134 */     if ((this.idunidadmedida == null && other.idunidadmedida != null) || (this.idunidadmedida != null && !this.idunidadmedida.equals(other.idunidadmedida))) {
/* 135 */       return false;
/*     */     }
/* 137 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 142 */     return "BS.Produccion.Entidades.Unidadmedida[ idunidadmedida=" + this.idunidadmedida + " ]";
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public List<Unidadesvariable> getUnidadesvariableList() {
/* 147 */     return this.unidadesvariableList;
/*     */   }
/*     */   
/*     */   public void setUnidadesvariableList(List<Unidadesvariable> unidadesvariableList) {
/* 151 */     this.unidadesvariableList = unidadesvariableList;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Unidadmedida.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */