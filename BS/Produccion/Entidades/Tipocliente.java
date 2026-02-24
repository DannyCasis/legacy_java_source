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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "tipocliente", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Tipocliente.findAll", query = "SELECT t FROM Tipocliente t"), @NamedQuery(name = "Tipocliente.findByIdtipocliente", query = "SELECT t FROM Tipocliente t WHERE t.idtipocliente = :idtipocliente"), @NamedQuery(name = "Tipocliente.findByDescripccioncliente", query = "SELECT t FROM Tipocliente t WHERE t.descripccioncliente = :descripccioncliente"), @NamedQuery(name = "Tipocliente.findByEstadotipocliente", query = "SELECT t FROM Tipocliente t WHERE t.estadotipocliente = :estadotipocliente")})
/*     */ public class Tipocliente
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idtipocliente")
/*     */   private Integer idtipocliente;
/*     */   @Size(max = 50)
/*     */   @Column(name = "descripccioncliente")
/*     */   private String descripccioncliente;
/*     */   @Size(max = 20)
/*     */   @Column(name = "estadotipocliente")
/*     */   private String estadotipocliente;
/*     */   @OneToMany(mappedBy = "idtipocliente")
/*     */   private Collection<Cliente> clienteCollection;
/*     */   
/*     */   public Tipocliente() {}
/*     */   
/*     */   public Tipocliente(Integer idtipocliente) {
/*  60 */     this.idtipocliente = idtipocliente;
/*     */   }
/*     */   
/*     */   public Integer getIdtipocliente() {
/*  64 */     return this.idtipocliente;
/*     */   }
/*     */   
/*     */   public void setIdtipocliente(Integer idtipocliente) {
/*  68 */     this.idtipocliente = idtipocliente;
/*     */   }
/*     */   
/*     */   public String getDescripccioncliente() {
/*  72 */     return this.descripccioncliente;
/*     */   }
/*     */   
/*     */   public void setDescripccioncliente(String descripccioncliente) {
/*  76 */     this.descripccioncliente = Utilidades.quitaCaracteresEspeciales(descripccioncliente);
/*     */   }
/*     */   
/*     */   public String getEstadotipocliente() {
/*  80 */     return this.estadotipocliente;
/*     */   }
/*     */   
/*     */   public void setEstadotipocliente(String estadotipocliente) {
/*  84 */     this.estadotipocliente = estadotipocliente;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/*  88 */     String estado = "ACTIVO";
/*  89 */     if (this.estadotipocliente.equals("IN")) {
/*  90 */       estado = "INACTIVO";
/*     */     }
/*  92 */     return estado;
/*     */   }
/*     */   
/*     */   @XmlTransient
/*     */   public Collection<Cliente> getClienteCollection() {
/*  97 */     return this.clienteCollection;
/*     */   }
/*     */   
/*     */   public void setClienteCollection(Collection<Cliente> clienteCollection) {
/* 101 */     this.clienteCollection = clienteCollection;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 106 */     int hash = 0;
/* 107 */     hash += (this.idtipocliente != null) ? this.idtipocliente.hashCode() : 0;
/* 108 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 114 */     if (!(object instanceof Tipocliente)) {
/* 115 */       return false;
/*     */     }
/* 117 */     Tipocliente other = (Tipocliente)object;
/* 118 */     if ((this.idtipocliente == null && other.idtipocliente != null) || (this.idtipocliente != null && !this.idtipocliente.equals(other.idtipocliente))) {
/* 119 */       return false;
/*     */     }
/* 121 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 126 */     return "BS.Produccion.Entidades.Tipocliente[ idtipocliente=" + this.idtipocliente + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Tipocliente.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */