/*     */ package BS.Costos.Entidades;
/*     */ 
/*     */ import java.io.Serializable;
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
/*     */ @Table(name = "otros", schema = "costos")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Otros.findAll", query = "SELECT o FROM Otros o"), @NamedQuery(name = "Otros.findByIdotros", query = "SELECT o FROM Otros o WHERE o.idotros = :idotros"), @NamedQuery(name = "Otros.findByValor", query = "SELECT o FROM Otros o WHERE o.valor = :valor"), @NamedQuery(name = "Otros.findByIdestacion", query = "SELECT o FROM Otros o WHERE o.idestacion = :idestacion")})
/*     */ public class Otros
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idotros")
/*     */   private Integer idotros;
/*     */   @Size(max = 255)
/*     */   @Column(name = "valor")
/*     */   private String valor;
/*     */   @Column(name = "idestacion")
/*     */   private Integer idestacion;
/*     */   @JoinColumn(name = "idtipootros", referencedColumnName = "idtipootros")
/*     */   @ManyToOne
/*     */   private Tipootros idtipootros;
/*     */   
/*     */   public Otros() {}
/*     */   
/*     */   public Otros(Integer idotros) {
/*  58 */     this.idotros = idotros;
/*     */   }
/*     */   
/*     */   public Integer getIdotros() {
/*  62 */     return this.idotros;
/*     */   }
/*     */   
/*     */   public void setIdotros(Integer idotros) {
/*  66 */     this.idotros = idotros;
/*     */   }
/*     */   
/*     */   public String getValor() {
/*  70 */     return this.valor;
/*     */   }
/*     */   
/*     */   public void setValor(String valor) {
/*  74 */     this.valor = valor;
/*     */   }
/*     */   
/*     */   public Integer getIdestacion() {
/*  78 */     return this.idestacion;
/*     */   }
/*     */   
/*     */   public void setIdestacion(Integer idestacion) {
/*  82 */     this.idestacion = idestacion;
/*     */   }
/*     */   
/*     */   public Tipootros getIdtipootros() {
/*  86 */     return this.idtipootros;
/*     */   }
/*     */   
/*     */   public void setIdtipootros(Tipootros idtipootros) {
/*  90 */     this.idtipootros = idtipootros;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  95 */     int hash = 0;
/*  96 */     hash += (this.idotros != null) ? this.idotros.hashCode() : 0;
/*  97 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 103 */     if (!(object instanceof Otros)) {
/* 104 */       return false;
/*     */     }
/* 106 */     Otros other = (Otros)object;
/* 107 */     if ((this.idotros == null && other.idotros != null) || (this.idotros != null && !this.idotros.equals(other.idotros))) {
/* 108 */       return false;
/*     */     }
/* 110 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 115 */     return "BS.Costos.Entidades.Otros[ idotros=" + this.idotros + " ]";
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Costos\Entidades\Otros.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */