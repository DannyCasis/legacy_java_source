/*     */ package BS.Produccion.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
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
/*     */ @Table(name = "insumo", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Insumo.findAll", query = "SELECT i FROM Insumo i order by i.idestacion.nombreestacion, i.idtipoinsumo.descripciontipoinsumo, i.descripcioninsumo"), @NamedQuery(name = "Insumo.findByIdinsumo", query = "SELECT i FROM Insumo i WHERE i.idinsumo = :idinsumo order by i.idestacion.nombreestacion, i.idtipoinsumo.descripciontipoinsumo, i.descripcioninsumo"), @NamedQuery(name = "Insumo.findByDescripcioninsumo", query = "SELECT i FROM Insumo i WHERE i.descripcioninsumo = :descripcioninsumo order by i.idestacion.nombreestacion, i.idtipoinsumo.descripciontipoinsumo, i.descripcioninsumo"), @NamedQuery(name = "Insumo.findByDescripcioninsumoEstacion", query = "SELECT i FROM Insumo i WHERE i.descripcioninsumo = :descripcioninsumo and i.idestacion.idestacion = :idestacion order by i.idestacion.nombreestacion, i.idtipoinsumo.descripciontipoinsumo, i.descripcioninsumo"), @NamedQuery(name = "Insumo.findByIdEstacion", query = "SELECT i FROM Insumo i WHERE i.idestacion.idestacion = :idestacion order by i.idestacion.nombreestacion, i.descripcioninsumo"), @NamedQuery(name = "Insumo.findByEstadoinsumo", query = "SELECT i FROM Insumo i WHERE i.estadoinsumo = :estadoinsumo order by i.idestacion.nombreestacion, i.idtipoinsumo.descripciontipoinsumo, i.descripcioninsumo"), @NamedQuery(name = "Insumo.findByIngredienteactivoinsumo", query = "SELECT i FROM Insumo i WHERE i.ingredienteactivoinsumo = :ingredienteactivoinsumo order by i.idestacion.nombreestacion, i.idtipoinsumo.descripciontipoinsumo, i.descripcioninsumo"), @NamedQuery(name = "Insumo.findByPresentacioninsumo", query = "SELECT i FROM Insumo i WHERE i.presentacioninsumo = :presentacioninsumo order by i.idestacion.nombreestacion, i.idtipoinsumo.descripciontipoinsumo, i.descripcioninsumo"), @NamedQuery(name = "Insumo.findByValorinsumo", query = "SELECT i FROM Insumo i WHERE i.valorinsumo = :valorinsumo order by i.idestacion.nombreestacion, i.idtipoinsumo.descripciontipoinsumo, i.descripcioninsumo")})
/*     */ public class Insumo
/*     */   implements Serializable
/*     */ {
/*     */   @JoinColumn(name = "idestacion", referencedColumnName = "idestacion")
/*     */   @ManyToOne
/*     */   private Estacion idestacion;
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idinsumo")
/*     */   private Integer idinsumo;
/*     */   @Size(max = 500)
/*     */   @Column(name = "descripcioninsumo")
/*     */   private String descripcioninsumo;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadoinsumo")
/*     */   private String estadoinsumo;
/*     */   @Size(max = 200)
/*     */   @Column(name = "ingredienteactivoinsumo")
/*     */   private String ingredienteactivoinsumo;
/*     */   @Column(name = "presentacioninsumo")
/*     */   private BigDecimal presentacioninsumo;
/*     */   @Column(name = "valorinsumo")
/*     */   private BigDecimal valorinsumo;
/*     */   @Column(name = "esproducion")
/*     */   private Boolean esproducion;
/*     */   @Column(name = "idkardex")
/*     */   private Integer idkardex;
/*     */   @Size(max = 20)
/*     */   @Column(name = "unidad")
/*     */   private String unidad;
/*     */   @Column(name = "idunidad")
/*     */   private Integer idunidad;
/*     */   @JoinColumn(name = "idtipoinsumo", referencedColumnName = "idtipoinsumo")
/*     */   @ManyToOne
/*     */   private Tipoinsumo idtipoinsumo;
/*     */   @JoinColumn(name = "idmarcainsumo", referencedColumnName = "idmarcainsumo")
/*     */   @ManyToOne
/*     */   private Marcainsumo idmarcainsumo;
/*     */   
/*     */   public Insumo() {}
/*     */   
/*     */   public Insumo(Integer idinsumo) {
/*  98 */     this.idinsumo = idinsumo;
/*     */   }
/*     */   
/*     */   public Integer getIdinsumo() {
/* 102 */     return this.idinsumo;
/*     */   }
/*     */   
/*     */   public void setIdinsumo(Integer idinsumo) {
/* 106 */     this.idinsumo = idinsumo;
/*     */   }
/*     */   
/*     */   public String getDescripcioninsumo() {
/* 110 */     return this.descripcioninsumo;
/*     */   }
/*     */   
/*     */   public void setDescripcioninsumo(String descripcioninsumo) {
/* 114 */     this.descripcioninsumo = Utilidades.quitaCaracteresEspeciales(descripcioninsumo);
/*     */   }
/*     */   
/*     */   public String getEstadoinsumo() {
/* 118 */     return this.estadoinsumo;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/* 122 */     String estado = "ACTIVO";
/* 123 */     if (this.estadoinsumo.equals("IN")) {
/* 124 */       estado = "INACTIVO";
/*     */     }
/* 126 */     return estado;
/*     */   }
/*     */   
/*     */   public void setEstadoinsumo(String estadoinsumo) {
/* 130 */     this.estadoinsumo = estadoinsumo;
/*     */   }
/*     */   
/*     */   public String getIngredienteactivoinsumo() {
/* 134 */     return this.ingredienteactivoinsumo;
/*     */   }
/*     */   
/*     */   public void setIngredienteactivoinsumo(String ingredienteactivoinsumo) {
/* 138 */     this.ingredienteactivoinsumo = Utilidades.quitaCaracteresEspeciales(ingredienteactivoinsumo);
/*     */   }
/*     */   
/*     */   public BigDecimal getPresentacioninsumo() {
/* 142 */     return this.presentacioninsumo;
/*     */   }
/*     */   
/*     */   public void setPresentacioninsumo(BigDecimal presentacioninsumo) {
/* 146 */     this.presentacioninsumo = presentacioninsumo;
/*     */   }
/*     */   
/*     */   public BigDecimal getValorinsumo() {
/* 150 */     return this.valorinsumo;
/*     */   }
/*     */   
/*     */   public void setValorinsumo(BigDecimal valorinsumo) {
/* 154 */     this.valorinsumo = valorinsumo;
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
/*     */   public Tipoinsumo getIdtipoinsumo() {
/* 166 */     return this.idtipoinsumo;
/*     */   }
/*     */   
/*     */   public void setIdtipoinsumo(Tipoinsumo idtipoinsumo) {
/* 170 */     this.idtipoinsumo = idtipoinsumo;
/*     */   }
/*     */   
/*     */   public Marcainsumo getIdmarcainsumo() {
/* 174 */     return this.idmarcainsumo;
/*     */   }
/*     */   
/*     */   public void setIdmarcainsumo(Marcainsumo idmarcainsumo) {
/* 178 */     this.idmarcainsumo = idmarcainsumo;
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
/* 191 */     int hash = 0;
/* 192 */     hash += (this.idinsumo != null) ? this.idinsumo.hashCode() : 0;
/* 193 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 199 */     if (!(object instanceof Insumo)) {
/* 200 */       return false;
/*     */     }
/* 202 */     Insumo other = (Insumo)object;
/* 203 */     if ((this.idinsumo == null && other.idinsumo != null) || (this.idinsumo != null && !this.idinsumo.equals(other.idinsumo))) {
/* 204 */       return false;
/*     */     }
/* 206 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 211 */     return "BS.Produccion.Entidades.Insumo[ idinsumo=" + this.idinsumo + " ]";
/*     */   }
/*     */   
/*     */   public Estacion getIdestacion() {
/* 215 */     return this.idestacion;
/*     */   }
/*     */   
/*     */   public void setIdestacion(Estacion idestacion) {
/* 219 */     this.idestacion = idestacion;
/*     */   }
/*     */   
/*     */   public Boolean getEsproducion() {
/* 223 */     return this.esproducion;
/*     */   }
/*     */   
/*     */   public void setEsproducion(Boolean esproducion) {
/* 227 */     this.esproducion = esproducion;
/*     */   }
/*     */   
/*     */   public Integer getIdkardex() {
/* 231 */     return this.idkardex;
/*     */   }
/*     */   
/*     */   public void setIdkardex(Integer idkardex) {
/* 235 */     this.idkardex = idkardex;
/*     */   }
/*     */   
/*     */   public String getUnidad() {
/* 239 */     return this.unidad;
/*     */   }
/*     */   
/*     */   public void setUnidad(String unidad) {
/* 243 */     this.unidad = unidad;
/*     */   }
/*     */   
/*     */   public Integer getIdunidad() {
/* 247 */     return this.idunidad;
/*     */   }
/*     */   
/*     */   public void setIdunidad(Integer idunidad) {
/* 251 */     this.idunidad = idunidad;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Insumo.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */