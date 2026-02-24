/*     */ package BS.Produccion.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import java.io.Serializable;
/*     */ import java.util.Collection;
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
/*     */ @Table(name = "bodega", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Bodega.findAll", query = "SELECT b FROM Bodega b order by b.idestacion.nombreestacion,b.descripcionbodega"), @NamedQuery(name = "Bodega.findByIdbodega", query = "SELECT b FROM Bodega b WHERE b.idbodega = :idbodega order by b.idestacion.nombreestacion,b.descripcionbodega"), @NamedQuery(name = "Bodega.findByDescripcionbodega", query = "SELECT b FROM Bodega b WHERE b.descripcionbodega = :descripcionbodega order by b.idestacion.nombreestacion,b.descripcionbodega"), @NamedQuery(name = "Bodega.findByDescripcionbodegaIdestacion", query = "SELECT b FROM Bodega b WHERE b.descripcionbodega = :descripcionbodega and b.idestacion.idestacion = :idestacion order by b.idestacion.nombreestacion,b.descripcionbodega"), @NamedQuery(name = "Bodega.findByIdestacion", query = "SELECT b FROM Bodega b WHERE b.idestacion.idestacion = :idestacion order by b.idestacion.nombreestacion,b.descripcionbodega"), @NamedQuery(name = "Bodega.findByTipobodega", query = "SELECT b FROM Bodega b WHERE b.tipobodega = :tipobodega order by b.idestacion.nombreestacion,b.descripcionbodega"), @NamedQuery(name = "Bodega.findByEstacion", query = "SELECT b FROM Bodega b WHERE b.idestacion.idestacion = :idestacion order by b.idestacion.nombreestacion,b.descripcionbodega"), @NamedQuery(name = "Bodega.findByEstadobodega", query = "SELECT b FROM Bodega b WHERE b.estadobodega = :estadobodega order by b.descripcionbodega")})
/*     */ public class Bodega
/*     */   implements Serializable
/*     */ {
/*     */   @OneToMany(mappedBy = "idbodega")
/*     */   private Collection<Librodecampo> librodecampoCollection;
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idbodega")
/*     */   private Integer idbodega;
/*     */   @Size(max = 50)
/*     */   @Column(name = "descripcionbodega")
/*     */   private String descripcionbodega;
/*     */   @Size(max = 2)
/*     */   @Column(name = "tipobodega")
/*     */   private String tipobodega;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadobodega")
/*     */   private String estadobodega;
/*     */   @OneToMany(mappedBy = "idbodega")
/*     */   private Collection<Kardex> kardexCollection;
/*     */   @JoinColumn(name = "idestacion", referencedColumnName = "idestacion")
/*     */   @ManyToOne
/*     */   private Estacion idestacion;
/*     */   
/*     */   public Bodega() {}
/*     */   
/*     */   public Bodega(Integer idbodega) {
/*  74 */     this.idbodega = idbodega;
/*     */   }
/*     */   
/*     */   public Integer getIdbodega() {
/*  78 */     return this.idbodega;
/*     */   }
/*     */   
/*     */   public void setIdbodega(Integer idbodega) {
/*  82 */     this.idbodega = idbodega;
/*     */   }
/*     */   
/*     */   public String getDescripcionbodega() {
/*  86 */     return this.descripcionbodega;
/*     */   }
/*     */   
/*     */   public void setDescripcionbodega(String descripcionbodega) {
/*  90 */     this.descripcionbodega = Utilidades.quitaCaracteresEspeciales(descripcionbodega);
/*     */   }
/*     */   
/*     */   public String getTipobodega() {
/*  94 */     return this.tipobodega;
/*     */   }
/*     */   
/*     */   public void setTipobodega(String tipobodega) {
/*  98 */     this.tipobodega = tipobodega;
/*     */   }
/*     */   
/*     */   public String getEstadobodega() {
/* 102 */     return this.estadobodega;
/*     */   }
/*     */   
/*     */   public void setEstadobodega(String estadobodega) {
/* 106 */     this.estadobodega = estadobodega;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/* 110 */     String estado = "ACTIVO";
/* 111 */     if (this.estadobodega.equals("IN")) {
/* 112 */       estado = "INACTIVO";
/*     */     }
/* 114 */     return estado;
/*     */   }
/*     */   
/*     */   public String getTipoS() {
/* 118 */     String tipo = "CLIMATIZADA";
/* 119 */     if (this.tipobodega.equals("AM")) {
/* 120 */       tipo = "AMBIENTE";
/*     */     }
/* 122 */     return tipo;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Kardex> getKardexCollection() {
/* 127 */     return this.kardexCollection;
/*     */   }
/*     */   
/*     */   public void setKardexCollection(Collection<Kardex> kardexCollection) {
/* 131 */     this.kardexCollection = kardexCollection;
/*     */   }
/*     */   
/*     */   public Estacion getIdestacion() {
/* 135 */     return this.idestacion;
/*     */   }
/*     */   
/*     */   public void setIdestacion(Estacion idestacion) {
/* 139 */     this.idestacion = idestacion;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 144 */     int hash = 0;
/* 145 */     hash += (this.idbodega != null) ? this.idbodega.hashCode() : 0;
/* 146 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 152 */     if (!(object instanceof Bodega)) {
/* 153 */       return false;
/*     */     }
/* 155 */     Bodega other = (Bodega)object;
/* 156 */     if ((this.idbodega == null && other.idbodega != null) || (this.idbodega != null && !this.idbodega.equals(other.idbodega))) {
/* 157 */       return false;
/*     */     }
/* 159 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 164 */     return "BS.Produccion.Entidades.Bodega[ idbodega=" + this.idbodega + " ]";
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Librodecampo> getLibrodecampoCollection() {
/* 169 */     return this.librodecampoCollection;
/*     */   }
/*     */   
/*     */   public void setLibrodecampoCollection(Collection<Librodecampo> librodecampoCollection) {
/* 173 */     this.librodecampoCollection = librodecampoCollection;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Bodega.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */