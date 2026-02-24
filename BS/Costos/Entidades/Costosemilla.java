/*     */ package BS.Costos.Entidades;
/*     */ 
/*     */ import BS.Produccion.Entidades.Especie;
/*     */ import BS.Produccion.Entidades.Estacion;
/*     */ import BS.Produccion.Entidades.Proyecto;
/*     */ import BS.Produccion.Entidades.Variedad;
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
/*     */ import javax.persistence.Transient;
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
/*     */ @Entity
/*     */ @Cacheable(false)
/*     */ @Table(name = "costosemilla", schema = "costos")
/*     */ @XmlRootElement
/*     */ @NamedQueries({@NamedQuery(name = "Costosemilla.findAll", query = "SELECT c FROM Costosemilla c order by c.idestacion.nombreestacion"), @NamedQuery(name = "Costosemilla.findByIdcostosemilla", query = "SELECT c FROM Costosemilla c WHERE c.idcostosemilla = :idcostosemilla"), @NamedQuery(name = "Costosemilla.findByIdcategoria", query = "SELECT c FROM Costosemilla c WHERE c.idcategoria = :idcategoria"), @NamedQuery(name = "Costosemilla.findByIdespecie", query = "SELECT c FROM Costosemilla c WHERE c.idespecie = :idespecie"), @NamedQuery(name = "Costosemilla.findByIdvariedad", query = "SELECT c FROM Costosemilla c WHERE c.idvariedad = :idvariedad"), @NamedQuery(name = "Costosemilla.findByValor", query = "SELECT c FROM Costosemilla c WHERE c.valor = :valor"), @NamedQuery(name = "Costosemilla.findByIdunidad", query = "SELECT c FROM Costosemilla c WHERE c.idunidad = :idunidad"), @NamedQuery(name = "Costosemilla.findByCategoriaEspecieVariedad", query = "SELECT c FROM Costosemilla c WHERE c.idcategoria = :idcategoria and c.idespecie = :idespecie and c.idvariedad= :idvariedad"), @NamedQuery(name = "Costosemilla.findByEspecieVariedadUnidadEstacion", query = "SELECT c FROM Costosemilla c WHERE c.idespecie = :idespecie and c.idvariedad= :idvariedad and c.idunidad= :idunidad and c.idestacion.idestacion= :idestacion"), @NamedQuery(name = "Costosemilla.findByIdestacion", query = "SELECT c FROM Costosemilla c WHERE c.idestacion.idestacion = :idestacion order by c.idestacion.nombreestacion")})
/*     */ public class Costosemilla
/*     */   implements Serializable
/*     */ {
/*     */   private static final long serialVersionUID = 1L;
/*     */   @Id
/*     */   @GeneratedValue(strategy = GenerationType.IDENTITY)
/*     */   @Basic(optional = false)
/*     */   @Column(name = "idcostosemilla")
/*     */   private Integer idcostosemilla;
/*     */   @Column(name = "idcategoria")
/*     */   private Integer idcategoria;
/*     */   @Column(name = "idespecie")
/*     */   private Integer idespecie;
/*     */   @Column(name = "idvariedad")
/*     */   private Integer idvariedad;
/*     */   @Column(name = "valor")
/*     */   private BigDecimal valor;
/*     */   @Column(name = "idunidad")
/*     */   private Integer idunidad;
/*     */   @JoinColumn(name = "idestacion", referencedColumnName = "idestacion")
/*     */   @ManyToOne
/*     */   private Estacion idestacion;
/*     */   @Transient
/*     */   private Proyecto proyecto;
/*     */   @Transient
/*     */   private Especie especie;
/*     */   @Transient
/*     */   private Variedad variedad;
/*     */   
/*     */   public Costosemilla() {}
/*     */   
/*     */   public Costosemilla(Integer idcostosemilla) {
/*  85 */     this.idcostosemilla = idcostosemilla;
/*     */   }
/*     */   
/*     */   public Integer getIdcostosemilla() {
/*  89 */     return this.idcostosemilla;
/*     */   }
/*     */   
/*     */   public void setIdcostosemilla(Integer idcostosemilla) {
/*  93 */     this.idcostosemilla = idcostosemilla;
/*     */   }
/*     */   
/*     */   public Integer getIdcategoria() {
/*  97 */     return this.idcategoria;
/*     */   }
/*     */   
/*     */   public void setIdcategoria(Integer idcategoria) {
/* 101 */     this.idcategoria = idcategoria;
/*     */   }
/*     */   
/*     */   public Integer getIdespecie() {
/* 105 */     return this.idespecie;
/*     */   }
/*     */   
/*     */   public void setIdespecie(Integer idespecie) {
/* 109 */     this.idespecie = idespecie;
/*     */   }
/*     */   
/*     */   public Integer getIdvariedad() {
/* 113 */     return this.idvariedad;
/*     */   }
/*     */   
/*     */   public void setIdvariedad(Integer idvariedad) {
/* 117 */     this.idvariedad = idvariedad;
/*     */   }
/*     */   
/*     */   public BigDecimal getValor() {
/* 121 */     return this.valor;
/*     */   }
/*     */   
/*     */   public void setValor(BigDecimal valor) {
/* 125 */     this.valor = valor;
/*     */   }
/*     */   
/*     */   public Integer getIdunidad() {
/* 129 */     return this.idunidad;
/*     */   }
/*     */   
/*     */   public void setIdunidad(Integer idunidad) {
/* 133 */     this.idunidad = idunidad;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public Estacion getIdestacion() {
/* 144 */     return this.idestacion;
/*     */   }
/*     */   
/*     */   public void setIdestacion(Estacion idestacion) {
/* 148 */     this.idestacion = idestacion;
/*     */   }
/*     */ 
/*     */   
/*     */   public int hashCode() {
/* 153 */     int hash = 0;
/* 154 */     hash += (this.idcostosemilla != null) ? this.idcostosemilla.hashCode() : 0;
/* 155 */     return hash;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public boolean equals(Object object) {
/* 161 */     if (!(object instanceof Costosemilla)) {
/* 162 */       return false;
/*     */     }
/* 164 */     Costosemilla other = (Costosemilla)object;
/* 165 */     if ((this.idcostosemilla == null && other.idcostosemilla != null) || (this.idcostosemilla != null && !this.idcostosemilla.equals(other.idcostosemilla))) {
/* 166 */       return false;
/*     */     }
/* 168 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public String toString() {
/* 173 */     return "BS.Costos.Entidades.Costosemilla[ idcostosemilla=" + this.idcostosemilla + " ]";
/*     */   }
/*     */   
/*     */   public Proyecto getProyecto() {
/* 177 */     return this.proyecto;
/*     */   }
/*     */   
/*     */   public void setProyecto(Proyecto proyecto) {
/* 181 */     this.proyecto = proyecto;
/*     */   }
/*     */   
/*     */   public Especie getEspecie() {
/* 185 */     return this.especie;
/*     */   }
/*     */   
/*     */   public void setEspecie(Especie especie) {
/* 189 */     this.especie = especie;
/*     */   }
/*     */   
/*     */   public Variedad getVariedad() {
/* 193 */     return this.variedad;
/*     */   }
/*     */   
/*     */   public void setVariedad(Variedad variedad) {
/* 197 */     this.variedad = variedad;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Costos\Entidades\Costosemilla.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */