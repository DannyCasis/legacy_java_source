/*     */ package BS.Produccion.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import java.io.Serializable;
/*     */ import java.text.SimpleDateFormat;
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "ciclosproduccion", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Ciclosproduccion.findAll", query = "SELECT c FROM Ciclosproduccion c order by c.descripcion"), @NamedQuery(name = "Ciclosproduccion.findByIdciclo", query = "SELECT c FROM Ciclosproduccion c WHERE c.idciclo = :idciclo order by c.descripcion"), @NamedQuery(name = "Ciclosproduccion.findByTipociclo", query = "SELECT c FROM Ciclosproduccion c WHERE c.tipociclo = :tipociclo order by c.descripcion"), @NamedQuery(name = "Ciclosproduccion.findByIdestacion", query = "SELECT c FROM Ciclosproduccion c WHERE c.idestacion.idestacion = :idestacion order by c.descripcion"), @NamedQuery(name = "Ciclosproduccion.findByIniciociclo", query = "SELECT c FROM Ciclosproduccion c WHERE c.iniciociclo = :iniciociclo order by c.descripcion"), @NamedQuery(name = "Ciclosproduccion.findByFinalciclo", query = "SELECT c FROM Ciclosproduccion c WHERE c.finalciclo = :finalciclo order by c.descripcion"), @NamedQuery(name = "Ciclosproduccion.findByEstadociclo", query = "SELECT c FROM Ciclosproduccion c WHERE c.estadociclo = :estadociclo ORDER BY c.descripcion"), @NamedQuery(name = "Ciclosproduccion.findByDescripcion", query = "SELECT c FROM Ciclosproduccion c WHERE c.descripcion = :descripcion order by c.descripcion")})
/*     */ public class Ciclosproduccion
/*     */   implements Serializable
/*     */ {
/*     */   @JoinColumn(name = "idestacion", referencedColumnName = "idestacion")
/*     */   @ManyToOne
/*     */   private Estacion idestacion;
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idciclo")
/*     */   private Integer idciclo;
/*     */   @Size(max = 2)
/*     */   @Column(name = "tipociclo")
/*     */   private String tipociclo;
/*     */   @Column(name = "iniciociclo")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date iniciociclo;
/*     */   @Column(name = "finalciclo")
/*     */   @Temporal(TemporalType.DATE)
/*     */   private Date finalciclo;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadociclo")
/*     */   private String estadociclo;
/*     */   @Size(max = 100)
/*     */   @Column(name = "descripcion")
/*     */   private String descripcion;
/*     */   
/*     */   public Ciclosproduccion() {}
/*     */   
/*     */   public Ciclosproduccion(Integer idciclo) {
/*  82 */     this.idciclo = idciclo;
/*     */   }
/*     */   
/*     */   public Integer getIdciclo() {
/*  86 */     return this.idciclo;
/*     */   }
/*     */   
/*     */   public void setIdciclo(Integer idciclo) {
/*  90 */     this.idciclo = idciclo;
/*     */   }
/*     */   
/*     */   public String getTipociclo() {
/*  94 */     return this.tipociclo;
/*     */   }
/*     */   
/*     */   public void setTipociclo(String tipociclo) {
/*  98 */     this.tipociclo = tipociclo;
/*     */   }
/*     */   
/*     */   public Date getIniciociclo() {
/* 102 */     return this.iniciociclo;
/*     */   }
/*     */   
/*     */   public void setIniciociclo(Date iniciociclo) {
/* 106 */     this.iniciociclo = iniciociclo;
/*     */   }
/*     */   
/*     */   public Date getFinalciclo() {
/* 110 */     return this.finalciclo;
/*     */   }
/*     */   
/*     */   public void setFinalciclo(Date finalciclo) {
/* 114 */     this.finalciclo = finalciclo;
/*     */   }
/*     */   
/*     */   public String getEstadociclo() {
/* 118 */     return this.estadociclo;
/*     */   }
/*     */   
/*     */   public void setEstadociclo(String estadociclo) {
/* 122 */     this.estadociclo = estadociclo;
/*     */   }
/*     */   
/*     */   public String getDescripcion() {
/* 126 */     return this.descripcion;
/*     */   }
/*     */   
/*     */   public void setDescripcion(String descripcion) {
/* 130 */     this.descripcion = Utilidades.quitaCaracteresEspeciales(descripcion);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 137 */     int hash = 0;
/* 138 */     hash += (this.idciclo != null) ? this.idciclo.hashCode() : 0;
/* 139 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 145 */     if (!(object instanceof Ciclosproduccion)) {
/* 146 */       return false;
/*     */     }
/* 148 */     Ciclosproduccion other = (Ciclosproduccion)object;
/* 149 */     if ((this.idciclo == null && other.idciclo != null) || (this.idciclo != null && !this.idciclo.equals(other.idciclo))) {
/* 150 */       return false;
/*     */     }
/* 152 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 157 */     SimpleDateFormat formato = new SimpleDateFormat("MMMM");
/* 158 */     return formato.format(this.iniciociclo) + " - " + formato.format(this.finalciclo);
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
/*     */   public Estacion getIdestacion() {
/* 171 */     return this.idestacion;
/*     */   }
/*     */   
/*     */   public void setIdestacion(Estacion idestacion) {
/* 175 */     this.idestacion = idestacion;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Ciclosproduccion.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */