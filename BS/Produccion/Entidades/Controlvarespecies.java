/*     */ package BS.Produccion.Entidades;
/*     */ 
/*     */ import BS.Bpmn.Entidades.Controlvariable;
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
/*     */ import javax.persistence.Transient;
/*     */ import javax.validation.constraints.NotNull;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "controlvarespecies", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Controlvarespecies.findAll", query = "SELECT c FROM Controlvarespecies c order by c.idcontrolvarespecies"), @NamedQuery(name = "Controlvarespecies.findByIdcontrolvarespecies", query = "SELECT c FROM Controlvarespecies c WHERE c.idcontrolvarespecies = :idcontrolvarespecies order by c.idcontrolvarespecies"), @NamedQuery(name = "Controlvarespecies.findByIdcontrolvariable", query = "SELECT c FROM Controlvarespecies c WHERE c.idcontrolvariable.idcontrolvariable = :idcontrolvariable order by c.idcontrolvarespecies"), @NamedQuery(name = "Controlvarespecies.findByControlvariableVariedad", query = "SELECT c FROM Controlvarespecies c WHERE c.idcontrolvariable.idcontrolvariable = :idcontrolvariable and c.idvariedad = :idvariedad order by c.idcontrolvarespecies"), @NamedQuery(name = "Controlvarespecies.findByControlvariableVariedadTipoCos", query = "SELECT c FROM Controlvarespecies c WHERE c.idcontrolvariable.idcontrolvariable = :idcontrolvariable and c.idvariedad = :idvariedad and c.idtipocosecha = :idtipocosecha order by c.idcontrolvarespecies"), @NamedQuery(name = "Controlvarespecies.findByIdespecie", query = "SELECT c FROM Controlvarespecies c WHERE c.idespecie = :idespecie order by c.idcontrolvarespecies"), @NamedQuery(name = "Controlvarespecies.findByIdvariedad", query = "SELECT c FROM Controlvarespecies c WHERE c.idvariedad = :idvariedad order by c.idcontrolvarespecies")})
/*     */ public class Controlvarespecies
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idcontrolvarespecies")
/*     */   private Integer idcontrolvarespecies;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "idespecie")
/*     */   private int idespecie;
/*     */   @Basic(optional = false)
/*     */   @NotNull
/*     */   @Column(name = "idvariedad")
/*     */   private int idvariedad;
/*     */   @Column(name = "idtipocosecha")
/*     */   private int idtipocosecha;
/*     */   @Column(name = "android")
/*     */   private Boolean android;
/*     */   @JoinColumn(name = "idcontrolvariable", referencedColumnName = "idcontrolvariable")
/*     */   @ManyToOne
/*     */   private Controlvariable idcontrolvariable;
/*     */   @Transient
/*     */   private String especie;
/*     */   @Transient
/*     */   private String variedad;
/*     */   @Transient
/*     */   private String tipoCosecha;
/*     */   
/*     */   public Controlvarespecies() {}
/*     */   
/*     */   public Controlvarespecies(Integer idcontrolvarespecies) {
/*  88 */     this.idcontrolvarespecies = idcontrolvarespecies;
/*     */   }
/*     */   
/*     */   public Controlvarespecies(Integer idcontrolvarespecies, Controlvariable idcontrolvariable, int idespecie, int idvariedad) {
/*  92 */     this.idcontrolvarespecies = idcontrolvarespecies;
/*  93 */     this.idcontrolvariable = idcontrolvariable;
/*  94 */     this.idespecie = idespecie;
/*  95 */     this.idvariedad = idvariedad;
/*     */   }
/*     */   
/*     */   public Integer getIdcontrolvarespecies() {
/*  99 */     return this.idcontrolvarespecies;
/*     */   }
/*     */   
/*     */   public void setIdcontrolvarespecies(Integer idcontrolvarespecies) {
/* 103 */     this.idcontrolvarespecies = idcontrolvarespecies;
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
/*     */   public int getIdespecie() {
/* 115 */     return this.idespecie;
/*     */   }
/*     */   
/*     */   public void setIdespecie(int idespecie) {
/* 119 */     this.idespecie = idespecie;
/*     */   }
/*     */   
/*     */   public int getIdvariedad() {
/* 123 */     return this.idvariedad;
/*     */   }
/*     */   
/*     */   public void setIdvariedad(int idvariedad) {
/* 127 */     this.idvariedad = idvariedad;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 132 */     int hash = 0;
/* 133 */     hash += (this.idcontrolvarespecies != null) ? this.idcontrolvarespecies.hashCode() : 0;
/* 134 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 140 */     if (!(object instanceof Controlvarespecies)) {
/* 141 */       return false;
/*     */     }
/* 143 */     Controlvarespecies other = (Controlvarespecies)object;
/* 144 */     if ((this.idcontrolvarespecies == null && other.idcontrolvarespecies != null) || (this.idcontrolvarespecies != null && !this.idcontrolvarespecies.equals(other.idcontrolvarespecies))) {
/* 145 */       return false;
/*     */     }
/* 147 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 152 */     return "BS.Produccion.Entidades.Controlvarespecies[ idcontrolvarespecies=" + this.idcontrolvarespecies + " ]";
/*     */   }
/*     */   
/*     */   public Controlvariable getIdcontrolvariable() {
/* 156 */     return this.idcontrolvariable;
/*     */   }
/*     */   
/*     */   public void setIdcontrolvariable(Controlvariable idcontrolvariable) {
/* 160 */     this.idcontrolvariable = idcontrolvariable;
/*     */   }
/*     */   
/*     */   public String getEspecie() {
/* 164 */     return this.especie;
/*     */   }
/*     */   
/*     */   public void setEspecie(String especie) {
/* 168 */     this.especie = especie;
/*     */   }
/*     */   
/*     */   public String getVariedad() {
/* 172 */     return this.variedad;
/*     */   }
/*     */   
/*     */   public void setVariedad(String variedad) {
/* 176 */     this.variedad = variedad;
/*     */   }
/*     */   
/*     */   public int getIdtipocosecha() {
/* 180 */     return this.idtipocosecha;
/*     */   }
/*     */   
/*     */   public void setIdtipocosecha(int idtipocosecha) {
/* 184 */     this.idtipocosecha = idtipocosecha;
/*     */   }
/*     */   
/*     */   public String getTipoCosecha() {
/* 188 */     return this.tipoCosecha;
/*     */   }
/*     */   
/*     */   public void setTipoCosecha(String tipoCosecha) {
/* 192 */     this.tipoCosecha = tipoCosecha;
/*     */   }
/*     */   
/*     */   public Boolean isAndroid() {
/* 196 */     return this.android;
/*     */   }
/*     */   
/*     */   public void setAndroid(Boolean android) {
/* 200 */     this.android = android;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Controlvarespecies.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */