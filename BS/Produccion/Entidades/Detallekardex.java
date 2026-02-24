/*     */ package BS.Produccion.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import BS.Seguridad.Entidades.Usuario;
/*     */ import java.io.Serializable;
/*     */ import java.math.BigDecimal;
/*     */ import java.util.Date;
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
/*     */ import javax.persistence.Temporal;
/*     */ import javax.persistence.TemporalType;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "detallekardex", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Detallekardex.findAll", query = "SELECT d FROM Detallekardex d"), @NamedQuery(name = "Detallekardex.findByIddetallekardex", query = "SELECT d FROM Detallekardex d WHERE d.iddetallekardex = :iddetallekardex"), @NamedQuery(name = "Detallekardex.findByIdKardex", query = "SELECT d FROM Detallekardex d WHERE d.idkardex.idkardex = :idkardex"), @NamedQuery(name = "Detallekardex.findByIdKardexDesc", query = "SELECT d FROM Detallekardex d WHERE d.idkardex.idkardex = :idkardex order by d.iddetallekardex desc"), @NamedQuery(name = "Detallekardex.findMenorDetByIdKardex", query = "SELECT min(d.iddetallekardex) FROM Detallekardex d WHERE d.idkardex.idkardex = :idkardex"), @NamedQuery(name = "Detallekardex.findByFechakardex", query = "SELECT d FROM Detallekardex d WHERE d.fechakardex = :fechakardex"), @NamedQuery(name = "Detallekardex.findByTipokardex", query = "SELECT d FROM Detallekardex d WHERE d.tipokardex = :tipokardex"), @NamedQuery(name = "Detallekardex.findByCantidaddetalle", query = "SELECT d FROM Detallekardex d WHERE d.cantidaddetalle = :cantidaddetalle"), @NamedQuery(name = "Detallekardex.findByEstadodetalle", query = "SELECT d FROM Detallekardex d WHERE d.estadodetalle = :estadodetalle")})
/*     */ public class Detallekardex
/*     */   implements Serializable
/*     */ {
/*     */   @Column(name = "valor")
/*     */   private BigDecimal valor;
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "iddetallekardex")
/*     */   private Integer iddetallekardex;
/*     */   @Column(name = "fechakardex")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechakardex;
/*     */   @Column(name = "tipokardex")
/*     */   private Integer tipokardex;
/*     */   @Size(max = 500)
/*     */   @Column(name = "detalles")
/*     */   private String detalles;
/*     */   @Column(name = "cantidaddetalle")
/*     */   private BigDecimal cantidaddetalle;
/*     */   @Size(max = 20)
/*     */   @Column(name = "estadodetalle")
/*     */   private String estadodetalle;
/*     */   @Column(name = "idusuario")
/*     */   private Integer idusuario;
/*     */   @Column(name = "idlibrocampo")
/*     */   private Integer idlibrocampo;
/*     */   @Column(name = "kardexmanual")
/*     */   private Boolean kardexmanual;
/*     */   @Column(name = "fechacreacion")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date fechacreacion;
/*     */   @JoinColumn(name = "idkardex", referencedColumnName = "idkardex")
/*     */   @ManyToOne
/*     */   private Kardex idkardex;
/*     */   @Transient
/*     */   private Usuario usuario;
/*     */   
/*     */   public Detallekardex() {
/*  96 */     setKardexmanual(Boolean.valueOf(false));
/*     */   }
/*     */   
/*     */   public Detallekardex(Integer iddetallekardex) {
/* 100 */     this.iddetallekardex = iddetallekardex;
/*     */   }
/*     */   
/*     */   public Integer getIddetallekardex() {
/* 104 */     return this.iddetallekardex;
/*     */   }
/*     */   
/*     */   public void setIddetallekardex(Integer iddetallekardex) {
/* 108 */     this.iddetallekardex = iddetallekardex;
/*     */   }
/*     */   
/*     */   public Date getFechakardex() {
/* 112 */     return this.fechakardex;
/*     */   }
/*     */   
/*     */   public void setFechakardex(Date fechakardex) {
/* 116 */     this.fechakardex = fechakardex;
/*     */   }
/*     */   
/*     */   public Integer getTipokardex() {
/* 120 */     return this.tipokardex;
/*     */   }
/*     */   
/*     */   public void setTipokardex(Integer tipokardex) {
/* 124 */     this.tipokardex = tipokardex;
/*     */   }
/*     */   
/*     */   public BigDecimal getCantidaddetalle() {
/* 128 */     return this.cantidaddetalle;
/*     */   }
/*     */   
/*     */   public void setCantidaddetalle(BigDecimal cantidaddetalle) {
/* 132 */     this.cantidaddetalle = cantidaddetalle;
/*     */   }
/*     */   
/*     */   public String getEstadodetalle() {
/* 136 */     return this.estadodetalle;
/*     */   }
/*     */   
/*     */   public void setEstadodetalle(String estadodetalle) {
/* 140 */     this.estadodetalle = estadodetalle;
/*     */   }
/*     */   
/*     */   public Kardex getIdkardex() {
/* 144 */     return this.idkardex;
/*     */   }
/*     */   
/*     */   public void setIdkardex(Kardex idkardex) {
/* 148 */     this.idkardex = idkardex;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 153 */     int hash = 0;
/* 154 */     hash += (this.iddetallekardex != null) ? this.iddetallekardex.hashCode() : 0;
/* 155 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 161 */     if (!(object instanceof Detallekardex)) {
/* 162 */       return false;
/*     */     }
/* 164 */     Detallekardex other = (Detallekardex)object;
/* 165 */     if ((this.iddetallekardex == null && other.iddetallekardex != null) || (this.iddetallekardex != null && !this.iddetallekardex.equals(other.iddetallekardex))) {
/* 166 */       return false;
/*     */     }
/* 168 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 173 */     return "BS.Produccion.Entidades.Detallekardex[ iddetallekardex=" + this.iddetallekardex + " ]";
/*     */   }
/*     */   
/*     */   public BigDecimal getValor() {
/* 177 */     return this.valor;
/*     */   }
/*     */   
/*     */   public void setValor(BigDecimal valor) {
/* 181 */     this.valor = valor;
/*     */   }
/*     */   
/*     */   public String getDetalles() {
/* 185 */     return this.detalles;
/*     */   }
/*     */   
/*     */   public void setDetalles(String detalles) {
/* 189 */     this.detalles = detalles;
/*     */   }
/*     */   
/*     */   public Integer getIdusuario() {
/* 193 */     return this.idusuario;
/*     */   }
/*     */   
/*     */   public void setIdusuario(Integer idusuario) {
/* 197 */     this.idusuario = idusuario;
/*     */   }
/*     */   
/*     */   public Integer getIdlibrocampo() {
/* 201 */     return this.idlibrocampo;
/*     */   }
/*     */   
/*     */   public void setIdlibrocampo(Integer idlibrocampo) {
/* 205 */     this.idlibrocampo = idlibrocampo;
/*     */   }
/*     */   
/*     */   public Usuario getUsuario() {
/* 209 */     return this.usuario;
/*     */   }
/*     */   
/*     */   public void setUsuario(Usuario usuario) {
/* 213 */     this.usuario = usuario;
/*     */   }
/*     */   
/*     */   public String getFechaS() {
/* 217 */     String fecha = "";
/* 218 */     if (this.fechakardex != null) {
/* 219 */       fecha = Utilidades.getFormattedDate(this.fechakardex, "yyyy-MM-dd");
/*     */     }
/* 221 */     return fecha;
/*     */   }
/*     */   
/*     */   public Boolean getKardexmanual() {
/* 225 */     return this.kardexmanual;
/*     */   }
/*     */   
/*     */   public void setKardexmanual(Boolean kardexmanual) {
/* 229 */     this.kardexmanual = kardexmanual;
/*     */   }
/*     */   
/*     */   public Date getFechacreacion() {
/* 233 */     return this.fechacreacion;
/*     */   }
/*     */   
/*     */   public void setFechacreacion(Date fechacreacion) {
/* 237 */     this.fechacreacion = fechacreacion;
/*     */   }
/*     */   
/*     */   public String getFechacreacionS() {
/* 241 */     String fecha = "";
/* 242 */     if (this.fechacreacion != null) {
/* 243 */       fecha = Utilidades.getFormattedDate(this.fechacreacion, "yyyy-MM-dd");
/*     */     }
/* 245 */     return fecha;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Detallekardex.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */