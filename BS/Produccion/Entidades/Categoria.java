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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "categoria", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Categoria.findAll", query = "SELECT c FROM Categoria c order by c.descripcioncategoria"), @NamedQuery(name = "Categoria.findByIdcategoria", query = "SELECT c FROM Categoria c WHERE c.idcategoria = :idcategoria order by c.descripcioncategoria"), @NamedQuery(name = "Categoria.findByDescripcioncategoria", query = "SELECT c FROM Categoria c WHERE c.descripcioncategoria = :descripcioncategoria order by c.descripcioncategoria"), @NamedQuery(name = "Categoria.findByObservacioncategoria", query = "SELECT c FROM Categoria c WHERE c.observacioncategoria = :observacioncategoria order by c.descripcioncategoria"), @NamedQuery(name = "Categoria.findByEstadocategoria", query = "SELECT c FROM Categoria c WHERE c.estadocategoria = :estadocategoria  order by c.descripcioncategoria")})
/*     */ public class Categoria
/*     */   implements Serializable
/*     */ {
/*     */   @OneToMany(mappedBy = "idcategoria")
/*     */   private Collection<Kardex> kardexCollection;
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idcategoria")
/*     */   private Integer idcategoria;
/*     */   @Size(max = 100)
/*     */   @Column(name = "descripcioncategoria")
/*     */   private String descripcioncategoria;
/*     */   @Size(max = 200)
/*     */   @Column(name = "observacioncategoria")
/*     */   private String observacioncategoria;
/*     */   @Size(max = 20)
/*     */   @Column(name = "estadocategoria")
/*     */   private String estadocategoria;
/*     */   @OneToMany(mappedBy = "idcategoria")
/*     */   private Collection<Librodecampo> librodecampoCollection;
/*     */   @OneToMany(mappedBy = "idcategoria")
/*     */   private Collection<Poa> poaCollection;
/*     */   
/*     */   public Categoria() {}
/*     */   
/*     */   public Categoria(Integer idcategoria) {
/*  68 */     this.idcategoria = idcategoria;
/*     */   }
/*     */   
/*     */   public Integer getIdcategoria() {
/*  72 */     return this.idcategoria;
/*     */   }
/*     */   
/*     */   public void setIdcategoria(Integer idcategoria) {
/*  76 */     this.idcategoria = idcategoria;
/*     */   }
/*     */   
/*     */   public String getDescripcioncategoria() {
/*  80 */     return this.descripcioncategoria;
/*     */   }
/*     */   
/*     */   public void setDescripcioncategoria(String descripcioncategoria) {
/*  84 */     this.descripcioncategoria = Utilidades.quitaCaracteresEspeciales(descripcioncategoria);
/*     */   }
/*     */   
/*     */   public String getObservacioncategoria() {
/*  88 */     return this.observacioncategoria;
/*     */   }
/*     */   
/*     */   public void setObservacioncategoria(String observacioncategoria) {
/*  92 */     this.observacioncategoria = Utilidades.quitaCaracteresEspeciales(observacioncategoria);
/*     */   }
/*     */   
/*     */   public String getEstadocategoria() {
/*  96 */     return this.estadocategoria;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/* 100 */     String estado = "ACTIVO";
/* 101 */     if (this.estadocategoria != null && this.estadocategoria.equals("IN")) {
/* 102 */       estado = "INACTIVO";
/*     */     }
/* 104 */     return estado;
/*     */   }
/*     */   
/*     */   public void setEstadocategoria(String estadocategoria) {
/* 108 */     this.estadocategoria = estadocategoria;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Librodecampo> getLibrodecampoCollection() {
/* 113 */     return this.librodecampoCollection;
/*     */   }
/*     */   
/*     */   public void setLibrodecampoCollection(Collection<Librodecampo> librodecampoCollection) {
/* 117 */     this.librodecampoCollection = librodecampoCollection;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Poa> getPoaCollection() {
/* 122 */     return this.poaCollection;
/*     */   }
/*     */   
/*     */   public void setPoaCollection(Collection<Poa> poaCollection) {
/* 126 */     this.poaCollection = poaCollection;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 131 */     int hash = 0;
/* 132 */     hash += (this.idcategoria != null) ? this.idcategoria.hashCode() : 0;
/* 133 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 139 */     if (!(object instanceof Categoria)) {
/* 140 */       return false;
/*     */     }
/* 142 */     Categoria other = (Categoria)object;
/* 143 */     if ((this.idcategoria == null && other.idcategoria != null) || (this.idcategoria != null && !this.idcategoria.equals(other.idcategoria))) {
/* 144 */       return false;
/*     */     }
/* 146 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 151 */     return "BS.Produccion.Entidades.Categoria[ idcategoria=" + this.idcategoria + " ]";
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Kardex> getKardexCollection() {
/* 156 */     return this.kardexCollection;
/*     */   }
/*     */   
/*     */   public void setKardexCollection(Collection<Kardex> kardexCollection) {
/* 160 */     this.kardexCollection = kardexCollection;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Categoria.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */