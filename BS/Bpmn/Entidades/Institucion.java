/*     */ package BS.Bpmn.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import java.io.Serializable;
/*     */ import java.math.BigDecimal;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "institucion", schema = "bpmn")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Institucion.findAll", query = "SELECT i FROM Institucion i"), @NamedQuery(name = "Institucion.findByIdinstitucion", query = "SELECT i FROM Institucion i WHERE i.idinstitucion = :idinstitucion"), @NamedQuery(name = "Institucion.findByNombreinstitucion", query = "SELECT i FROM Institucion i WHERE i.nombreinstitucion = :nombreinstitucion"), @NamedQuery(name = "Institucion.findByCodigoinstitucion", query = "SELECT i FROM Institucion i WHERE i.codigoinstitucion = :codigoinstitucion"), @NamedQuery(name = "Institucion.findByEstado", query = "SELECT i FROM Institucion i WHERE i.estado = :estado")})
/*     */ public class Institucion
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idinstitucion")
/*     */   private Integer idinstitucion;
/*     */   @Size(max = 500)
/*     */   @Column(name = "nombreinstitucion")
/*     */   private String nombreinstitucion;
/*     */   @Size(max = 5)
/*     */   @Column(name = "codigoinstitucion")
/*     */   private String codigoinstitucion;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estado")
/*     */   private String estado;
/*     */   @Column(name = "timeout")
/*     */   private Integer timeout;
/*     */   @Column(name = "fechaActual")
/*     */   private Boolean fechaActual;
/*     */   @Size(max = 100)
/*     */   @Column(name = "carpetareportes")
/*     */   private String carpetareportes;
/*     */   @Size(max = 100)
/*     */   @Column(name = "nombrebase")
/*     */   private String nombrebase;
/*     */   @Size(max = 50)
/*     */   @Column(name = "nombreapp")
/*     */   private String nombreapp;
/*     */   @Column(name = "valoriva")
/*     */   private BigDecimal valoriva;
/*     */   @Size(max = 1000)
/*     */   @Column(name = "link")
/*     */   private String link;
/*     */   @OneToMany(mappedBy = "idinstitucion")
/*     */   private Collection<Unidadesadministrativas> unidadesadministrativasCollection;
/*     */   
/*     */   public Institucion() {}
/*     */   
/*     */   public Institucion(Integer idinstitucion) {
/*  88 */     this.idinstitucion = idinstitucion;
/*     */   }
/*     */   
/*     */   public Integer getIdinstitucion() {
/*  92 */     return this.idinstitucion;
/*     */   }
/*     */   
/*     */   public void setIdinstitucion(Integer idinstitucion) {
/*  96 */     this.idinstitucion = idinstitucion;
/*     */   }
/*     */   
/*     */   public String getNombreinstitucion() {
/* 100 */     return this.nombreinstitucion;
/*     */   }
/*     */   
/*     */   public void setNombreinstitucion(String nombreinstitucion) {
/* 104 */     this.nombreinstitucion = Utilidades.quitaCaracteresEspeciales(nombreinstitucion);
/*     */   }
/*     */   
/*     */   public String getCodigoinstitucion() {
/* 108 */     return this.codigoinstitucion;
/*     */   }
/*     */   
/*     */   public void setCodigoinstitucion(String codigoinstitucion) {
/* 112 */     this.codigoinstitucion = codigoinstitucion;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/* 116 */     String estadoS = "ACTIVO";
/* 117 */     if (this.estado.equals("IN")) {
/* 118 */       estadoS = "INACTIVO";
/*     */     }
/* 120 */     return estadoS;
/*     */   }
/*     */   
/*     */   public String getEstado() {
/* 124 */     return this.estado;
/*     */   }
/*     */   
/*     */   public void setEstado(String estado) {
/* 128 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Unidadesadministrativas> getUnidadesadministrativasCollection() {
/* 133 */     return this.unidadesadministrativasCollection;
/*     */   }
/*     */   
/*     */   public void setUnidadesadministrativasCollection(Collection<Unidadesadministrativas> unidadesadministrativasCollection) {
/* 137 */     this.unidadesadministrativasCollection = unidadesadministrativasCollection;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 142 */     int hash = 0;
/* 143 */     hash += (this.idinstitucion != null) ? this.idinstitucion.hashCode() : 0;
/* 144 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 150 */     if (!(object instanceof Institucion)) {
/* 151 */       return false;
/*     */     }
/* 153 */     Institucion other = (Institucion)object;
/* 154 */     if ((this.idinstitucion == null && other.idinstitucion != null) || (this.idinstitucion != null && !this.idinstitucion.equals(other.idinstitucion))) {
/* 155 */       return false;
/*     */     }
/* 157 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 162 */     return "BS.Bpmn.Entidades.Institucion[ idinstitucion=" + this.idinstitucion + " ]";
/*     */   }
/*     */   
/*     */   public Integer getTimeout() {
/* 166 */     return this.timeout;
/*     */   }
/*     */   
/*     */   public void setTimeout(Integer timeout) {
/* 170 */     this.timeout = timeout;
/*     */   }
/*     */   
/*     */   public Boolean getFechaActual() {
/* 174 */     return this.fechaActual;
/*     */   }
/*     */   
/*     */   public void setFechaActual(Boolean fechaActual) {
/* 178 */     this.fechaActual = fechaActual;
/*     */   }
/*     */   
/*     */   public String getCarpetareportes() {
/* 182 */     return this.carpetareportes;
/*     */   }
/*     */   
/*     */   public void setCarpetareportes(String carpetareportes) {
/* 186 */     this.carpetareportes = carpetareportes;
/*     */   }
/*     */   
/*     */   public String getLink() {
/* 190 */     return this.link;
/*     */   }
/*     */   
/*     */   public void setLink(String link) {
/* 194 */     this.link = link;
/*     */   }
/*     */   
/*     */   public String getNombrebase() {
/* 198 */     return this.nombrebase;
/*     */   }
/*     */   
/*     */   public void setNombrebase(String nombrebase) {
/* 202 */     this.nombrebase = nombrebase;
/*     */   }
/*     */   
/*     */   public String getNombreapp() {
/* 206 */     return this.nombreapp;
/*     */   }
/*     */   
/*     */   public void setNombreapp(String nombreapp) {
/* 210 */     this.nombreapp = nombreapp;
/*     */   }
/*     */   
/*     */   public BigDecimal getValoriva() {
/* 214 */     return this.valoriva;
/*     */   }
/*     */   
/*     */   public void setValoriva(BigDecimal valoriva) {
/* 218 */     this.valoriva = valoriva;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Entidades\Institucion.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */