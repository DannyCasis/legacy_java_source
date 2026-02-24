/*     */ package BS.Produccion.Entidades;
/*     */ 
/*     */ import java.io.Serializable;
/*     */ import java.math.BigDecimal;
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "librolote", schema = "produccion")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Librolote.findAll", query = "SELECT l FROM Librolote l order by l.idlibrocampo.idlibrocampo, l.idlote.nombrelote"), @NamedQuery(name = "Librolote.findByLibro", query = "SELECT l FROM Librolote l where l.idlibrocampo.idlibrocampo = :idlibrocampo order by l.idlibrocampo.idlibrocampo, l.idlote.nombrelote"), @NamedQuery(name = "Librolote.findByLote", query = "SELECT l FROM Librolote l where l.idlote.idlote = :idlote order by l.idlibrocampo.idlibrocampo, l.idlote.nombrelote"), @NamedQuery(name = "Librolote.findByLoteSinLote", query = "SELECT l FROM Librolote l where l.idlote.idlote = :idlote and l.conlote = false order by l.idlibrocampo.idlibrocampo, l.idlote.nombrelote"), @NamedQuery(name = "Librolote.findByLibroLote", query = "SELECT l FROM Librolote l where l.idlote.idlote = :idlote and l.idlibrocampo.idlibrocampo = :idlibrocampo order by l.idlibrocampo.idlibrocampo, l.idlote.nombrelote"), @NamedQuery(name = "Librolote.findByIdlibrolote", query = "SELECT l FROM Librolote l WHERE l.idlibrolote = :idlibrolote order by l.idlibrocampo.idlibrocampo, l.idlote.nombrelote")})
/*     */ public class Librolote
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idlibrolote")
/*     */   private Integer idlibrolote;
/*     */   @Column(name = "hectareas")
/*     */   private BigDecimal hectareas;
/*     */   @Column(name = "conlote")
/*     */   private Boolean conlote;
/*     */   @JoinColumn(name = "idlote", referencedColumnName = "idlote")
/*     */   @ManyToOne
/*     */   private Lote idlote;
/*     */   @JoinColumn(name = "idlibrocampo", referencedColumnName = "idlibrocampo")
/*     */   @ManyToOne
/*     */   private Librodecampo idlibrocampo;
/*     */   
/*     */   public Librolote() {}
/*     */   
/*     */   public Librolote(Integer idlibrolote) {
/*  64 */     this.idlibrolote = idlibrolote;
/*     */   }
/*     */   
/*     */   public Integer getIdlibrolote() {
/*  68 */     return this.idlibrolote;
/*     */   }
/*     */   
/*     */   public void setIdlibrolote(Integer idlibrolote) {
/*  72 */     this.idlibrolote = idlibrolote;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/*  77 */     int hash = 0;
/*  78 */     hash += (this.idlibrolote != null) ? this.idlibrolote.hashCode() : 0;
/*  79 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/*  85 */     if (!(object instanceof Librolote)) {
/*  86 */       return false;
/*     */     }
/*  88 */     Librolote other = (Librolote)object;
/*  89 */     if ((this.idlibrolote == null && other.idlibrolote != null) || (this.idlibrolote != null && !this.idlibrolote.equals(other.idlibrolote))) {
/*  90 */       return false;
/*     */     }
/*  92 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/*  97 */     return "BS.Produccion.Entidades.Librolote[ idlibrolote=" + this.idlibrolote + " ]";
/*     */   }
/*     */   
/*     */   public Lote getIdlote() {
/* 101 */     return this.idlote;
/*     */   }
/*     */   
/*     */   public void setIdlote(Lote idlote) {
/* 105 */     this.idlote = idlote;
/*     */   }
/*     */   
/*     */   public Librodecampo getIdlibrocampo() {
/* 109 */     return this.idlibrocampo;
/*     */   }
/*     */   
/*     */   public void setIdlibrocampo(Librodecampo idlibrocampo) {
/* 113 */     this.idlibrocampo = idlibrocampo;
/*     */   }
/*     */   
/*     */   public BigDecimal getHectareas() {
/* 117 */     return this.hectareas;
/*     */   }
/*     */   
/*     */   public void setHectareas(BigDecimal hectareas) {
/* 121 */     this.hectareas = hectareas;
/*     */   }
/*     */   
/*     */   public Boolean getConlote() {
/* 125 */     return this.conlote;
/*     */   }
/*     */   
/*     */   public void setConlote(Boolean conlote) {
/* 129 */     this.conlote = conlote;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Entidades\Librolote.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */