/*     */ package BS.Produccion.Entidades;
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
/*     */ import javax.persistence.JoinColumn;
/*     */ import javax.persistence.ManyToOne;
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
/*     */ @Table(name = "librovariedad", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Librovariedad.findAll", query = "SELECT l FROM Librovariedad l"), @NamedQuery(name = "Librovariedad.findByLibroVariedad", query = "SELECT l FROM Librovariedad l where l.idlibrocampo.idlibrocampo = :idlibrocampo and l.idvariedad.idvariedad = :idvariedad"), @NamedQuery(name = "Librovariedad.findByLibro", query = "SELECT l FROM Librovariedad l where l.idlibrocampo.idlibrocampo = :idlibrocampo"), @NamedQuery(name = "Librovariedad.findByIdlibrovariedad", query = "SELECT l FROM Librovariedad l WHERE l.idlibrovariedad = :idlibrovariedad")})
/*     */ public class Librovariedad
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idlibrovariedad")
/*     */   private Integer idlibrovariedad;
/*     */   @Column(name = "rendimientoestimado")
/*     */   private BigDecimal rendimientoestimado;
/*     */   @Size(max = 50)
/*     */   @Column(name = "unidad")
/*     */   private String unidad;
/*     */   @Column(name = "primertrimestre")
/*     */   private Integer primertrimestre;
/*     */   @Column(name = "segundotrimestre")
/*     */   private Integer segundotrimestre;
/*     */   @Column(name = "tercertrimestre")
/*     */   private Integer tercertrimestre;
/*     */   @Column(name = "cuartotrimestre")
/*     */   private Integer cuartotrimestre;
/*     */   @Column(name = "presupuestoplanta")
/*     */   private BigDecimal presupuestoplanta;
/*     */   @Column(name = "idunidad")
/*     */   private Integer idunidad;
/*     */   @JoinColumn(name = "idespecie", referencedColumnName = "idespecie")
/*     */   @ManyToOne
/*     */   private Especie idespecie;
/*     */   @JoinColumn(name = "idtipocosecha", referencedColumnName = "idtipocosecha")
/*     */   @ManyToOne
/*     */   private Tipocosecha idtipocosecha;
/*     */   @JoinColumn(name = "idvariedad", referencedColumnName = "idvariedad")
/*     */   @ManyToOne
/*     */   private Variedad idvariedad;
/*     */   @JoinColumn(name = "idlibrocampo", referencedColumnName = "idlibrocampo")
/*     */   @ManyToOne
/*     */   private Librodecampo idlibrocampo;
/*     */   
/*     */   public Librovariedad() {}
/*     */   
/*     */   public Librovariedad(Integer idlibrovariedad) {
/*  81 */     this.idlibrovariedad = idlibrovariedad;
/*     */   }
/*     */   
/*     */   public Integer getIdlibrovariedad() {
/*  85 */     return this.idlibrovariedad;
/*     */   }
/*     */   
/*     */   public void setIdlibrovariedad(Integer idlibrovariedad) {
/*  89 */     this.idlibrovariedad = idlibrovariedad;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  94 */     int hash = 0;
/*  95 */     hash += (this.idlibrovariedad != null) ? this.idlibrovariedad.hashCode() : 0;
/*  96 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 102 */     if (!(object instanceof Librovariedad)) {
/* 103 */       return false;
/*     */     }
/* 105 */     Librovariedad other = (Librovariedad)object;
/* 106 */     if ((this.idlibrovariedad == null && other.idlibrovariedad != null) || (this.idlibrovariedad != null && !this.idlibrovariedad.equals(other.idlibrovariedad))) {
/* 107 */       return false;
/*     */     }
/* 109 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 114 */     return "BS.Produccion.Entidades.Librovariedad[ idlibrovariedad=" + this.idlibrovariedad + " ]";
/*     */   }
/*     */   
/*     */   public Tipocosecha getIdtipocosecha() {
/* 118 */     return this.idtipocosecha;
/*     */   }
/*     */   
/*     */   public void setIdtipocosecha(Tipocosecha idtipocosecha) {
/* 122 */     this.idtipocosecha = idtipocosecha;
/*     */   }
/*     */   
/*     */   public Variedad getIdvariedad() {
/* 126 */     return this.idvariedad;
/*     */   }
/*     */   
/*     */   public void setIdvariedad(Variedad idvariedad) {
/* 130 */     this.idvariedad = idvariedad;
/*     */   }
/*     */   
/*     */   public Librodecampo getIdlibrocampo() {
/* 134 */     return this.idlibrocampo;
/*     */   }
/*     */   
/*     */   public void setIdlibrocampo(Librodecampo idlibrocampo) {
/* 138 */     this.idlibrocampo = idlibrocampo;
/*     */   }
/*     */   
/*     */   public BigDecimal getRendimientoestimado() {
/* 142 */     return this.rendimientoestimado;
/*     */   }
/*     */   
/*     */   public void setRendimientoestimado(BigDecimal rendimientoestimado) {
/* 146 */     this.rendimientoestimado = rendimientoestimado;
/*     */   }
/*     */   
/*     */   public String getUnidad() {
/* 150 */     return this.unidad;
/*     */   }
/*     */   
/*     */   public void setUnidad(String unidad) {
/* 154 */     this.unidad = unidad;
/*     */   }
/*     */   
/*     */   public Integer getPrimertrimestre() {
/* 158 */     return this.primertrimestre;
/*     */   }
/*     */   
/*     */   public void setPrimertrimestre(Integer primertrimestre) {
/* 162 */     this.primertrimestre = primertrimestre;
/*     */   }
/*     */   
/*     */   public Integer getSegundotrimestre() {
/* 166 */     return this.segundotrimestre;
/*     */   }
/*     */   
/*     */   public void setSegundotrimestre(Integer segundotrimestre) {
/* 170 */     this.segundotrimestre = segundotrimestre;
/*     */   }
/*     */   
/*     */   public Integer getTercertrimestre() {
/* 174 */     return this.tercertrimestre;
/*     */   }
/*     */   
/*     */   public void setTercertrimestre(Integer tercertrimestre) {
/* 178 */     this.tercertrimestre = tercertrimestre;
/*     */   }
/*     */   
/*     */   public Integer getCuartotrimestre() {
/* 182 */     return this.cuartotrimestre;
/*     */   }
/*     */   
/*     */   public void setCuartotrimestre(Integer cuartotrimestre) {
/* 186 */     this.cuartotrimestre = cuartotrimestre;
/*     */   }
/*     */   
/*     */   public BigDecimal getPresupuestoplanta() {
/* 190 */     return this.presupuestoplanta;
/*     */   }
/*     */   
/*     */   public void setPresupuestoplanta(BigDecimal presupuestoplanta) {
/* 194 */     this.presupuestoplanta = presupuestoplanta;
/*     */   }
/*     */   
/*     */   public Especie getIdespecie() {
/* 198 */     return this.idespecie;
/*     */   }
/*     */   
/*     */   public void setIdespecie(Especie idespecie) {
/* 202 */     this.idespecie = idespecie;
/*     */   }
/*     */   
/*     */   public Integer getIdunidad() {
/* 206 */     return this.idunidad;
/*     */   }
/*     */   
/*     */   public void setIdunidad(Integer idunidad) {
/* 210 */     this.idunidad = idunidad;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Librovariedad.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */