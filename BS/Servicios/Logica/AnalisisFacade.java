/*     */ package BS.Servicios.Logica;
/*     */ 
/*     */ import BS.Servicios.Entidades.Analisis;
/*     */ import java.util.List;
/*     */ import javax.ejb.Stateless;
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
/*     */ public class AnalisisFacade
/*     */   extends AbstractFacade<Analisis>
/*     */ {
/*     */   @PersistenceContext(unitName = "INIAP")
/*     */   private EntityManager em;
/*     */   
/*     */   protected EntityManager getEntityManager() {
/*  28 */     return this.em;
/*     */   }
/*     */   
/*     */   public AnalisisFacade() {
/*  32 */     super(Analisis.class);
/*     */   }
/*     */   
/*     */   public List<Analisis> findbyEstado(String estado) {
/*  36 */     Query query = this.em.createNamedQuery("Analisis.findByEstadoanalisis");
/*  37 */     query.setParameter("estadoanalisis", estado);
/*  38 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Analisis> findbyLaboratorio(int idlaboratorio) {
/*  42 */     Query query = this.em.createNamedQuery("Analisis.findByIdLaboratorio");
/*  43 */     query.setParameter("idlaboratorio", Integer.valueOf(idlaboratorio));
/*  44 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Analisis> findbyEmpleado(int idempleado) {
/*  48 */     Query query = this.em.createNamedQuery("Analisis.findByIdempleado");
/*  49 */     query.setParameter("idempleado", Integer.valueOf(idempleado));
/*  50 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public Analisis findbyNombre(String nombre) {
/*     */     try {
/*  55 */       Query query = this.em.createNamedQuery("Analisis.findByDescripcionanalisis");
/*  56 */       query.setParameter("descripcionanalisis", nombre);
/*  57 */       return (Analisis)query.getSingleResult();
/*     */     }
/*  59 */     catch (Exception e) {
/*  60 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public SelectItem[] getComboAnalisis() {
/*  66 */     SelectItem[] datos = null;
/*  67 */     List<Analisis> analisiss = findbyEstado("AC");
/*  68 */     if (!analisiss.isEmpty()) {
/*  69 */       datos = new SelectItem[analisiss.size()];
/*  70 */       int i = 0;
/*  71 */       for (Analisis analisis : analisiss) {
/*  72 */         datos[i++] = new SelectItem(analisis.getIdanalisis(), analisis.getDescripcionanalisis());
/*     */       }
/*     */     } 
/*     */     
/*  76 */     return datos;
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboAnalisisXLaboratorio(int idlaboratorio) {
/*  80 */     SelectItem[] datos = null;
/*  81 */     List<Analisis> analisis = findbyEstado("AC");
/*  82 */     if (!analisis.isEmpty()) {
/*  83 */       datos = new SelectItem[analisis.size()];
/*  84 */       int i = 0;
/*  85 */       for (Analisis ana : analisis) {
/*  86 */         datos[i++] = new SelectItem(ana.getIdanalisis(), ana.getDescripcionanalisis());
/*     */       }
/*     */     } 
/*     */     
/*  90 */     analisis = null;
/*  91 */     return datos;
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboAnalisisXEmpleado(int idempleado) {
/*  95 */     SelectItem[] datos = null;
/*  96 */     List<Analisis> analisiss = findbyEmpleado(idempleado);
/*  97 */     if (!analisiss.isEmpty()) {
/*  98 */       datos = new SelectItem[analisiss.size()];
/*  99 */       int i = 0;
/* 100 */       for (Analisis analisis : analisiss) {
/* 101 */         datos[i++] = new SelectItem(analisis.getIdanalisis(), analisis.getDescripcionanalisis());
/*     */       }
/*     */     } 
/*     */     
/* 105 */     return datos;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Logica\AnalisisFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */