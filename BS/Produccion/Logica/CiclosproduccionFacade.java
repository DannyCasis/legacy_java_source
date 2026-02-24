/*     */ package BS.Produccion.Logica;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import BS.Produccion.Entidades.Ciclosproduccion;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import javax.ejb.Stateless;
/*     */ import javax.faces.application.FacesMessage;
/*     */ import javax.faces.model.SelectItem;
/*     */ import javax.persistence.EntityManager;
/*     */ import javax.persistence.PersistenceContext;
/*     */ import javax.persistence.Query;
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
/*     */ @Stateless
/*     */ public class CiclosproduccionFacade
/*     */   extends AbstractFacade<Ciclosproduccion>
/*     */ {
/*     */   @PersistenceContext(unitName = "INIAP")
/*     */   private EntityManager em;
/*     */   
/*     */   protected EntityManager getEntityManager() {
/*  32 */     return this.em;
/*     */   }
/*     */   
/*     */   public CiclosproduccionFacade() {
/*  36 */     super(Ciclosproduccion.class);
/*     */   }
/*     */   
/*     */   public List<Ciclosproduccion> findbyEstado(String estado) {
/*  40 */     Query query = this.em.createNamedQuery("Ciclosproduccion.findByEstadociclo");
/*  41 */     query.setParameter("estadociclo", estado);
/*  42 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Ciclosproduccion> findbyVariedad(int idvariedad) {
/*  46 */     Query query = this.em.createNamedQuery("Ciclosproduccion.findByIdespecieIdvariedad");
/*  47 */     query.setParameter("idvariedad", Integer.valueOf(idvariedad));
/*  48 */     return query.getResultList();
/*     */   }
/*     */ 
/*     */   
/*     */   public SelectItem[] comboCicloProduccion() {
/*  53 */     SelectItem[] datos = null;
/*  54 */     List<Ciclosproduccion> ciclos = findbyEstado("AC");
/*  55 */     SimpleDateFormat formato = new SimpleDateFormat("MMMM");
/*  56 */     if (!ciclos.isEmpty()) {
/*  57 */       int i = 0;
/*  58 */       datos = new SelectItem[ciclos.size()];
/*  59 */       for (Ciclosproduccion ciclo : ciclos) {
/*  60 */         datos[i++] = new SelectItem(ciclo.getIdciclo(), ciclo.getDescripcion() + " - (" + formato.format(ciclo.getIniciociclo()) + " / " + formato.format(ciclo.getFinalciclo()) + ")");
/*     */       }
/*     */     } 
/*  63 */     return datos;
/*     */   }
/*     */   
/*     */   public SelectItem[] comboCicloEstacion(int idestacion) {
/*  67 */     SelectItem[] datos = null;
/*  68 */     List<Ciclosproduccion> ciclos = findbyIdEstacion(idestacion);
/*  69 */     SimpleDateFormat formato = new SimpleDateFormat("MMMM");
/*  70 */     if (!ciclos.isEmpty()) {
/*  71 */       int i = 0;
/*  72 */       datos = new SelectItem[ciclos.size()];
/*  73 */       for (Ciclosproduccion ciclo : ciclos) {
/*  74 */         datos[i++] = new SelectItem(ciclo.getIdciclo(), ciclo.getDescripcion() + " - (" + formato.format(ciclo.getIniciociclo()) + " / " + formato.format(ciclo.getFinalciclo()) + ")");
/*     */       }
/*     */     } 
/*  77 */     return datos;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SelectItem[] comboCicloProduccionXVariedad(int idvariedad) {
/*  86 */     SelectItem[] datos = null;
/*  87 */     List<Ciclosproduccion> ciclos = findbyVariedad(idvariedad);
/*  88 */     SimpleDateFormat formato = new SimpleDateFormat("dd MMMM yyyy");
/*  89 */     if (!ciclos.isEmpty()) {
/*  90 */       int i = 0;
/*  91 */       datos = new SelectItem[ciclos.size()];
/*  92 */       for (Ciclosproduccion ciclo : ciclos) {
/*  93 */         datos[i++] = new SelectItem(ciclo.getIdciclo(), ciclo.getDescripcion() + " - (" + formato.format(ciclo.getIniciociclo()) + " / " + formato.format(ciclo.getFinalciclo()) + ")");
/*     */       }
/*     */     } 
/*  96 */     return datos;
/*     */   }
/*     */   
/*     */   public Ciclosproduccion findbyFechas(Date fi, Date ff) {
/* 100 */     Ciclosproduccion cp = null;
/*     */     try {
/* 102 */       Query querySol = this.em.createNamedQuery("Ciclosproduccion.findByInicioFinalciclo");
/* 103 */       querySol.setParameter("iniciociclo", fi);
/* 104 */       querySol.setParameter("finalciclo", fi);
/* 105 */       cp = (Ciclosproduccion)querySol.getSingleResult();
/* 106 */       Utilidades.Mensaje(FacesMessage.SEVERITY_ERROR, "Error!!", "Ciclos duplicados");
/*     */     }
/* 108 */     catch (Exception e) {
/* 109 */       return null;
/*     */     } 
/* 111 */     return cp;
/*     */   }
/*     */ 
/*     */   
/*     */   public void edit(Ciclosproduccion entity) {
/* 116 */     SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");
/* 117 */     Query query = this.em.createNativeQuery("UPDATE produccion.ciclosproduccion    set  tipociclo='" + entity.getTipociclo() + "', iniciociclo='" + formato.format(entity.getIniciociclo()) + "', finalciclo='" + formato.format(entity.getFinalciclo()) + "', estadociclo='" + entity.getEstadociclo() + "',  descripcion='" + entity.getDescripcion() + "' WHERE idciclo=" + entity.getIdciclo());
/* 118 */     query.executeUpdate();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Ciclosproduccion> findbyIdEstacion(int idestacion) {
/* 124 */     Query query = this.em.createNamedQuery("Ciclosproduccion.findByIdestacion");
/* 125 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 126 */     return query.getResultList();
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\CiclosproduccionFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */