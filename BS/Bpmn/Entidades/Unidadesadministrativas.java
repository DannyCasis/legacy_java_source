/*     */ package BS.Bpmn.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import java.io.Serializable;
/*     */ import java.math.BigInteger;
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
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "unidadesadministrativas", schema = "bpmn")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Unidadesadministrativas.findAll", query = "SELECT u FROM Unidadesadministrativas u"), @NamedQuery(name = "Unidadesadministrativas.findByIdunidadesadministrativas", query = "SELECT u FROM Unidadesadministrativas u WHERE u.idunidadesadministrativas = :idunidadesadministrativas"), @NamedQuery(name = "Unidadesadministrativas.findByIdestacion", query = "SELECT u FROM Unidadesadministrativas u WHERE u.idestacion = :idestacion"), @NamedQuery(name = "Unidadesadministrativas.findByCodigodireccion", query = "SELECT u FROM Unidadesadministrativas u WHERE u.codigodireccion = :codigodireccion"), @NamedQuery(name = "Unidadesadministrativas.findByNombredireccion", query = "SELECT u FROM Unidadesadministrativas u WHERE u.nombredireccion = :nombredireccion"), @NamedQuery(name = "Unidadesadministrativas.findByEstado", query = "SELECT u FROM Unidadesadministrativas u WHERE u.estado = :estado")})
/*     */ public class Unidadesadministrativas
/*     */   implements Serializable
/*     */ {
/*     */   @Column(name = "idestacion")
/*     */   private BigInteger idestacion;
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idunidadesadministrativas")
/*     */   private Integer idunidadesadministrativas;
/*     */   @Size(max = 50)
/*     */   @Column(name = "codigodireccion")
/*     */   private String codigodireccion;
/*     */   @Size(max = 50)
/*     */   @Column(name = "nombredireccion")
/*     */   private String nombredireccion;
/*     */   @Size(max = 20)
/*     */   @Column(name = "estado")
/*     */   private String estado;
/*     */   @OneToMany(mappedBy = "idunidadesadministrativas")
/*     */   private Collection<Unidad> unidadCollection;
/*     */   @JoinColumn(name = "idinstitucion", referencedColumnName = "idinstitucion")
/*     */   @ManyToOne
/*     */   private Institucion idinstitucion;
/*     */   
/*     */   public Unidadesadministrativas() {}
/*     */   
/*     */   public Unidadesadministrativas(Integer idunidadesadministrativas) {
/*  77 */     this.idunidadesadministrativas = idunidadesadministrativas;
/*     */   }
/*     */   
/*     */   public Integer getIdunidadesadministrativas() {
/*  81 */     return this.idunidadesadministrativas;
/*     */   }
/*     */   
/*     */   public void setIdunidadesadministrativas(Integer idunidadesadministrativas) {
/*  85 */     this.idunidadesadministrativas = idunidadesadministrativas;
/*     */   }
/*     */   
/*     */   public String getCodigodireccion() {
/*  89 */     return this.codigodireccion;
/*     */   }
/*     */   
/*     */   public void setCodigodireccion(String codigodireccion) {
/*  93 */     this.codigodireccion = codigodireccion;
/*     */   }
/*     */   
/*     */   public String getNombredireccion() {
/*  97 */     return this.nombredireccion;
/*     */   }
/*     */   
/*     */   public void setNombredireccion(String nombredireccion) {
/* 101 */     this.nombredireccion = Utilidades.quitaCaracteresEspeciales(nombredireccion);
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/* 105 */     String estadoS = "ACTIVO";
/* 106 */     if (this.estado.equals("IN")) {
/* 107 */       estadoS = "INACTIVO";
/*     */     }
/* 109 */     return estadoS;
/*     */   }
/*     */   
/*     */   public String getEstado() {
/* 113 */     return this.estado;
/*     */   }
/*     */   
/*     */   public void setEstado(String estado) {
/* 117 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Unidad> getUnidadCollection() {
/* 122 */     return this.unidadCollection;
/*     */   }
/*     */   
/*     */   public void setUnidadCollection(Collection<Unidad> unidadCollection) {
/* 126 */     this.unidadCollection = unidadCollection;
/*     */   }
/*     */   
/*     */   public Institucion getIdinstitucion() {
/* 130 */     return this.idinstitucion;
/*     */   }
/*     */   
/*     */   public void setIdinstitucion(Institucion idinstitucion) {
/* 134 */     this.idinstitucion = idinstitucion;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 139 */     int hash = 0;
/* 140 */     hash += (this.idunidadesadministrativas != null) ? this.idunidadesadministrativas.hashCode() : 0;
/* 141 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 147 */     if (!(object instanceof Unidadesadministrativas)) {
/* 148 */       return false;
/*     */     }
/* 150 */     Unidadesadministrativas other = (Unidadesadministrativas)object;
/* 151 */     if ((this.idunidadesadministrativas == null && other.idunidadesadministrativas != null) || (this.idunidadesadministrativas != null && !this.idunidadesadministrativas.equals(other.idunidadesadministrativas))) {
/* 152 */       return false;
/*     */     }
/* 154 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 159 */     return "BS.Bpmn.Entidades.Unidadesadministrativas[ idunidadesadministrativas=" + this.idunidadesadministrativas + " ]";
/*     */   }
/*     */   
/*     */   public BigInteger getIdestacion() {
/* 163 */     return this.idestacion;
/*     */   }
/*     */   
/*     */   public void setIdestacion(BigInteger idestacion) {
/* 167 */     this.idestacion = idestacion;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Entidades\Unidadesadministrativas.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */