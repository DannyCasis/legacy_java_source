/*     */ package BS.Servicios.Entidades;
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "formadepago", schema = "servicios")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Formadepago.findAll", query = "SELECT f FROM Formadepago f"), @NamedQuery(name = "Formadepago.findByIdformapgo", query = "SELECT f FROM Formadepago f WHERE f.idformapgo = :idformapgo"), @NamedQuery(name = "Formadepago.findByDescripcionformapago", query = "SELECT f FROM Formadepago f WHERE f.descripcionformapago = :descripcionformapago"), @NamedQuery(name = "Formadepago.findByEstadoformapago", query = "SELECT f FROM Formadepago f WHERE f.estadoformapago = :estadoformapago")})
/*     */ public class Formadepago
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idformapgo")
/*     */   private Integer idformapgo;
/*     */   @Size(max = 60)
/*     */   @Column(name = "descripcionformapago")
/*     */   private String descripcionformapago;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estadoformapago")
/*     */   private String estadoformapago;
/*     */   @OneToMany(mappedBy = "idformapgo")
/*     */   private Collection<Cabeceradocumento> cabeceradocumentoCollection;
/*     */   
/*     */   public Formadepago() {}
/*     */   
/*     */   public Formadepago(Integer idformapgo) {
/*  60 */     this.idformapgo = idformapgo;
/*     */   }
/*     */   
/*     */   public Integer getIdformapgo() {
/*  64 */     return this.idformapgo;
/*     */   }
/*     */   
/*     */   public void setIdformapgo(Integer idformapgo) {
/*  68 */     this.idformapgo = idformapgo;
/*     */   }
/*     */   
/*     */   public String getDescripcionformapago() {
/*  72 */     return this.descripcionformapago;
/*     */   }
/*     */   
/*     */   public void setDescripcionformapago(String descripcionformapago) {
/*  76 */     this.descripcionformapago = Utilidades.quitaCaracteresEspeciales(descripcionformapago);
/*     */   }
/*     */   
/*     */   public String getEstadoformapago() {
/*  80 */     return this.estadoformapago;
/*     */   }
/*     */   
/*     */   public void setEstadoformapago(String estadoformapago) {
/*  84 */     this.estadoformapago = estadoformapago;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/*  88 */     String estado = "ACTIVO";
/*  89 */     if (this.estadoformapago.equals("IN")) {
/*  90 */       estado = "INACTIVO";
/*     */     }
/*  92 */     return estado;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Cabeceradocumento> getCabeceradocumentoCollection() {
/*  97 */     return this.cabeceradocumentoCollection;
/*     */   }
/*     */   
/*     */   public void setCabeceradocumentoCollection(Collection<Cabeceradocumento> cabeceradocumentoCollection) {
/* 101 */     this.cabeceradocumentoCollection = cabeceradocumentoCollection;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 106 */     int hash = 0;
/* 107 */     hash += (this.idformapgo != null) ? this.idformapgo.hashCode() : 0;
/* 108 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 114 */     if (!(object instanceof Formadepago)) {
/* 115 */       return false;
/*     */     }
/* 117 */     Formadepago other = (Formadepago)object;
/* 118 */     if ((this.idformapgo == null && other.idformapgo != null) || (this.idformapgo != null && !this.idformapgo.equals(other.idformapgo))) {
/* 119 */       return false;
/*     */     }
/* 121 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 126 */     return "BS.Servicios.Entidades.Formadepago[ idformapgo=" + this.idformapgo + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Entidades\Formadepago.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */