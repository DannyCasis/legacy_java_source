/*     */ package BS.Produccion.Entidades;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import java.io.Serializable;
/*     */ import javax.persistence.Basic;
/*     */ import javax.persistence.Cacheable;
/*     */ import javax.persistence.Column;
/*     */ import javax.persistence.Entity;
/*     */ import javax.persistence.GeneratedValue;
/*     */ import javax.persistence.GenerationType;
/*     */ import javax.persistence.Id;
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "motivosbaja", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Motivosbaja.findAll", query = "SELECT m FROM Motivosbaja m order by m.motivo"), @NamedQuery(name = "Motivosbaja.findByIdmotivosbaja", query = "SELECT m FROM Motivosbaja m WHERE m.idmotivosbaja = :idmotivosbaja"), @NamedQuery(name = "Motivosbaja.findByMotivo", query = "SELECT m FROM Motivosbaja m WHERE m.motivo = :motivo"), @NamedQuery(name = "Motivosbaja.findByEstado", query = "SELECT m FROM Motivosbaja m WHERE m.estado = :estado")})
/*     */ public class Motivosbaja
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idmotivosbaja")
/*     */   private Integer idmotivosbaja;
/*     */   @Size(max = 500)
/*     */   @Column(name = "motivo")
/*     */   private String motivo;
/*     */   @Size(max = 2)
/*     */   @Column(name = "estado")
/*     */   private String estado;
/*     */   
/*     */   public Motivosbaja() {}
/*     */   
/*     */   public Motivosbaja(Integer idmotivosbaja) {
/*  55 */     this.idmotivosbaja = idmotivosbaja;
/*     */   }
/*     */   
/*     */   public Integer getIdmotivosbaja() {
/*  59 */     return this.idmotivosbaja;
/*     */   }
/*     */   
/*     */   public void setIdmotivosbaja(Integer idmotivosbaja) {
/*  63 */     this.idmotivosbaja = idmotivosbaja;
/*     */   }
/*     */   
/*     */   public String getMotivo() {
/*  67 */     return this.motivo;
/*     */   }
/*     */   
/*     */   public void setMotivo(String motivo) {
/*  71 */     this.motivo = Utilidades.quitaCaracteresEspeciales(motivo);
/*     */   }
/*     */   
/*     */   public String getEstado() {
/*  75 */     return this.estado;
/*     */   }
/*     */   
/*     */   public void setEstado(String estado) {
/*  79 */     this.estado = estado;
/*     */   }
/*     */   
/*     */   public String getEstadoS() {
/*  83 */     String estadoS = "ACTIVO";
/*  84 */     if (this.estado.equals("IN")) {
/*  85 */       estadoS = "INACTIVO";
/*     */     }
/*  87 */     return estadoS;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  92 */     int hash = 0;
/*  93 */     hash += (this.idmotivosbaja != null) ? this.idmotivosbaja.hashCode() : 0;
/*  94 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 100 */     if (!(object instanceof Motivosbaja)) {
/* 101 */       return false;
/*     */     }
/* 103 */     Motivosbaja other = (Motivosbaja)object;
/* 104 */     if ((this.idmotivosbaja == null && other.idmotivosbaja != null) || (this.idmotivosbaja != null && !this.idmotivosbaja.equals(other.idmotivosbaja))) {
/* 105 */       return false;
/*     */     }
/* 107 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 112 */     return "BS.Produccion.Entidades.Motivosbaja[ idmotivosbaja=" + this.idmotivosbaja + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Motivosbaja.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */