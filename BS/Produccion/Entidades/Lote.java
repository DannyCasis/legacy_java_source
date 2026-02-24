/*     */ package BS.Produccion.Entidades;
/*     */ 
/*     */ import BS.Bpmn.Entidades.Proceso;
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
/*     */ import javax.persistence.JoinColumn;
/*     */ import javax.persistence.ManyToOne;
/*     */ import javax.persistence.NamedQueries;
/*     */ import javax.persistence.NamedQuery;
/*     */ import javax.persistence.OneToMany;
/*     */ import javax.persistence.Table;
/*     */ import javax.persistence.Transient;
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
/*     */ @Table(name = "lote", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Lote.findAll", query = "SELECT l FROM Lote l order by l.idestacion.nombreestacion, l.idproceso.nombreproceso, l.nombrelote"), @NamedQuery(name = "Lote.findAllTipoIn", query = "SELECT l FROM Lote l where l.tipolote = :tipolote order by l.idestacion.nombreestacion, l.idproceso.nombreproceso, l.nombrelote"), @NamedQuery(name = "Lote.findAllTipoEx", query = "SELECT l FROM Lote l where l.tipolote = :tipolote order by l.idparroquia.descripcionparroquia, l.idproceso.nombreproceso, l.nombrelote"), @NamedQuery(name = "Lote.findByIdestacion", query = "SELECT l FROM Lote l WHERE l.idestacion.idestacion = :idestacion and l.estadolote = 'AC' order by l.idestacion.nombreestacion, l.nombrelote"), @NamedQuery(name = "Lote.findByIdestacionProceso", query = "SELECT l FROM Lote l WHERE l.idestacion.idestacion = :idestacion and l.estadolote = 'AC' and l.idproceso.idproceso = :idproceso order by l.idestacion.nombreestacion, l.nombrelote"), @NamedQuery(name = "Lote.findByIdestacionProcesoTipoIn", query = "SELECT l FROM Lote l WHERE l.idestacion.idestacion = :idestacion and l.estadolote = 'AC' and l.idproceso.idproceso = :idproceso and l.tipolote = :tipolote order by l.idestacion.nombreestacion, l.nombrelote"), @NamedQuery(name = "Lote.findByIdestacionProcesoTipoEx", query = "SELECT l FROM Lote l WHERE l.idestacion.idestacion = :idestacion and l.estadolote = 'AC' and l.idproceso.idproceso = :idproceso and l.tipolote = :tipolote order by l.idparroquia.descripcionparroquia, l.idproceso.nombreproceso, l.nombrelote"), @NamedQuery(name = "Lote.findByProcesoTipoIn", query = "SELECT l FROM Lote l WHERE l.estadolote = 'AC' and l.idproceso.idproceso = :idproceso and l.tipolote = :tipolote order by l.idestacion.nombreestacion, l.nombrelote"), @NamedQuery(name = "Lote.findByProcesoTipoEx", query = "SELECT l FROM Lote l WHERE l.estadolote = 'AC' and l.idproceso.idproceso = :idproceso and l.tipolote = :tipolote order by l.idparroquia.descripcionparroquia, l.idproceso.nombreproceso, l.nombrelote"), @NamedQuery(name = "Lote.findByIdestacionCompleto", query = "SELECT l FROM Lote l WHERE l.idestacion.idestacion = :idestacion order by l.idestacion.nombreestacion, l.nombrelote"), @NamedQuery(name = "Lote.findByIdestacionCompletoTipo", query = "SELECT l FROM Lote l WHERE l.idestacion.idestacion = :idestacion and l.tipolote = :tipolote order by l.idestacion.nombreestacion, l.idproceso.nombreproceso, l.nombrelote"), @NamedQuery(name = "Lote.findByIdestacionProcesoCompleto", query = "SELECT l FROM Lote l WHERE l.idestacion.idestacion = :idestacion and l.idproceso = :idproceso order by l.nombrelote"), @NamedQuery(name = "Lote.findByNumerolote", query = "SELECT l FROM Lote l WHERE l.numerolote = :numerolote order by l.nombrelote"), @NamedQuery(name = "Lote.findByNombrelote", query = "SELECT l FROM Lote l WHERE l.nombrelote = :nombrelote order by l.nombrelote"), @NamedQuery(name = "Lote.findByHectareaslote", query = "SELECT l FROM Lote l WHERE l.hectareaslote = :hectareaslote order by l.nombrelote"), @NamedQuery(name = "Lote.findByEstadolote", query = "SELECT l FROM Lote l WHERE l.estadolote = :estadolote order by l.nombrelote")})
/*     */ public class Lote
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idlote")
/*     */   private Integer idlote;
/*     */   @Size(max = 100)
/*     */   @Column(name = "numerolote")
/*     */   private String numerolote;
/*     */   @Size(max = 200)
/*     */   @Column(name = "nombrelote")
/*     */   private String nombrelote;
/*     */   @Column(name = "hectareaslote")
/*     */   private BigDecimal hectareaslote;
/*     */   @Column(name = "hadisponible")
/*     */   private BigDecimal hadisponible;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadolote")
/*     */   private String estadolote;
/*     */   @Column(name = "latitudgeo")
/*     */   private String latitudgeo;
/*     */   @Column(name = "longitudgeo")
/*     */   private String longitudgeo;
/*     */   @Size(max = 2)
/*     */   @Column(name = "tipolote")
/*     */   private String tipolote;
/*     */   @OneToMany(mappedBy = "idlote")
/*     */   private Collection<Librodecampo> librodecampoCollection;
/*     */   @JoinColumn(name = "idestacion", referencedColumnName = "idestacion")
/*     */   @ManyToOne
/*     */   private Estacion idestacion;
/*     */   @JoinColumn(name = "idparroquia", referencedColumnName = "idparroquia")
/*     */   @ManyToOne
/*     */   private Parroquia idparroquia;
/*     */   @JoinColumn(name = "idproceso", referencedColumnName = "idproceso")
/*     */   @ManyToOne
/*     */   private Proceso idproceso;
/*     */   @OneToMany(mappedBy = "idlote")
/*     */   private Collection<Poa> poaCollection;
/*     */   @Transient
/*     */   private BigDecimal haSel;
/*     */   @Transient
/*     */   private Boolean esLibroLote;
/*     */   @Transient
/*     */   private String ubicacion;
/*     */   @Transient
/*     */   private Boolean conlote;
/*     */   
/*     */   public Lote() {}
/*     */   
/*     */   public Lote(Integer idlote) {
/* 122 */     this.idlote = idlote;
/*     */   }
/*     */   
/*     */   public Integer getIdlote() {
/* 126 */     return this.idlote;
/*     */   }
/*     */   
/*     */   public void setIdlote(Integer idlote) {
/* 130 */     this.idlote = idlote;
/*     */   }
/*     */   
/*     */   public String getNumerolote() {
/* 134 */     return Utilidades.quitaCaracteresEspeciales(this.numerolote);
/*     */   }
/*     */   
/*     */   public void setNumerolote(String numerolote) {
/* 138 */     this.numerolote = Utilidades.quitaCaracteresEspeciales(numerolote);
/*     */   }
/*     */   
/*     */   public String getNombrelote() {
/* 142 */     return Utilidades.quitaCaracteresEspeciales(this.nombrelote);
/*     */   }
/*     */   
/*     */   public void setNombrelote(String nombrelote) {
/* 146 */     this.nombrelote = Utilidades.quitaCaracteresEspeciales(nombrelote);
/*     */   }
/*     */   
/*     */   public BigDecimal getHectareaslote() {
/* 150 */     return this.hectareaslote;
/*     */   }
/*     */   
/*     */   public void setHectareaslote(BigDecimal hectareaslote) {
/* 154 */     this.hectareaslote = hectareaslote;
/*     */   }
/*     */   
/*     */   public String getEstadolote() {
/* 158 */     return this.estadolote;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/* 162 */     String estado = "ACTIVO";
/* 163 */     if (this.estadolote.equals("IN")) {
/* 164 */       estado = "INACTIVO";
/*     */     }
/* 166 */     return estado;
/*     */   }
/*     */   
/*     */   public void setEstadolote(String estadolote) {
/* 170 */     this.estadolote = estadolote;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Librodecampo> getLibrodecampoCollection() {
/* 175 */     return this.librodecampoCollection;
/*     */   }
/*     */   
/*     */   public void setLibrodecampoCollection(Collection<Librodecampo> librodecampoCollection) {
/* 179 */     this.librodecampoCollection = librodecampoCollection;
/*     */   }
/*     */   
/*     */   public Estacion getIdestacion() {
/* 183 */     return this.idestacion;
/*     */   }
/*     */   
/*     */   public void setIdestacion(Estacion idestacion) {
/* 187 */     this.idestacion = idestacion;
/*     */   }
/*     */   
/*     */   public Proceso getIdproceso() {
/* 191 */     return this.idproceso;
/*     */   }
/*     */   
/*     */   public void setIdproceso(Proceso idproceso) {
/* 195 */     this.idproceso = idproceso;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Poa> getPoaCollection() {
/* 200 */     return this.poaCollection;
/*     */   }
/*     */   
/*     */   public void setPoaCollection(Collection<Poa> poaCollection) {
/* 204 */     this.poaCollection = poaCollection;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 209 */     int hash = 0;
/* 210 */     hash += (this.idlote != null) ? this.idlote.hashCode() : 0;
/* 211 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 217 */     if (!(object instanceof Lote)) {
/* 218 */       return false;
/*     */     }
/* 220 */     Lote other = (Lote)object;
/* 221 */     if ((this.idlote == null && other.idlote != null) || (this.idlote != null && !this.idlote.equals(other.idlote))) {
/* 222 */       return false;
/*     */     }
/* 224 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 229 */     return this.nombrelote;
/*     */   }
/*     */   
/*     */   public BigDecimal getHadisponible() {
/* 233 */     return this.hadisponible;
/*     */   }
/*     */   
/*     */   public void setHadisponible(BigDecimal hadisponible) {
/* 237 */     this.hadisponible = hadisponible;
/*     */   }
/*     */   
/*     */   public BigDecimal getHaSel() {
/* 241 */     return this.haSel;
/*     */   }
/*     */   
/*     */   public void setHaSel(BigDecimal haSel) {
/* 245 */     this.haSel = haSel;
/*     */   }
/*     */   
/*     */   public Boolean getEsLibroLote() {
/* 249 */     return this.esLibroLote;
/*     */   }
/*     */   
/*     */   public void setEsLibroLote(Boolean esLibroLote) {
/* 253 */     this.esLibroLote = esLibroLote;
/*     */   }
/*     */   
/*     */   public String getLatitudgeo() {
/* 257 */     return this.latitudgeo;
/*     */   }
/*     */   
/*     */   public void setLatitudgeo(String latitudgeo) {
/* 261 */     this.latitudgeo = latitudgeo;
/*     */   }
/*     */   
/*     */   public String getLongitudgeo() {
/* 265 */     return this.longitudgeo;
/*     */   }
/*     */   
/*     */   public void setLongitudgeo(String longitudgeo) {
/* 269 */     this.longitudgeo = longitudgeo;
/*     */   }
/*     */   
/*     */   public String getTipolote() {
/* 273 */     return this.tipolote;
/*     */   }
/*     */   
/*     */   public String getTipoloteS() {
/* 277 */     String tipo = "INTERNO";
/* 278 */     if (this.tipolote.equals("EX")) {
/* 279 */       tipo = "EXTERNO";
/*     */     }
/* 281 */     return tipo;
/*     */   }
/*     */   
/*     */   public void setTipolote(String tipolote) {
/* 285 */     this.tipolote = tipolote;
/*     */   }
/*     */   
/*     */   public Parroquia getIdparroquia() {
/* 289 */     return this.idparroquia;
/*     */   }
/*     */   
/*     */   public void setIdparroquia(Parroquia idparroquia) {
/* 293 */     this.idparroquia = idparroquia;
/*     */   }
/*     */   
/*     */   public String getUbicacion() {
/* 297 */     return this.ubicacion;
/*     */   }
/*     */   
/*     */   public void setUbicacion(String ubicacion) {
/* 301 */     this.ubicacion = ubicacion;
/*     */   }
/*     */   
/*     */   public Boolean getConlote() {
/* 305 */     return this.conlote;
/*     */   }
/*     */   
/*     */   public void setConlote(Boolean conlote) {
/* 309 */     this.conlote = conlote;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Lote.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */