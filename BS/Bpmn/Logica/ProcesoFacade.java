/*     */ package BS.Bpmn.Logica;
/*     */ 
/*     */ import BS.Bpmn.Entidades.Proceso;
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
/*     */ 
/*     */ 
/*     */ @Stateless
/*     */ public class ProcesoFacade
/*     */   extends AbstractFacade<Proceso>
/*     */ {
/*     */   @PersistenceContext(unitName = "INIAP")
/*     */   private EntityManager em;
/*     */   
/*     */   protected EntityManager getEntityManager() {
/*  30 */     return this.em;
/*     */   }
/*     */   
/*     */   public ProcesoFacade() {
/*  34 */     super(Proceso.class);
/*     */   }
/*     */   
/*     */   public List<Proceso> findbyEstado(String estado) {
/*  38 */     Query query = this.em.createNamedQuery("Proceso.findByEstado");
/*  39 */     query.setParameter("estado", estado);
/*  40 */     return query.getResultList();
/*     */   }
/*     */   public List<Proceso> findbyMacroproceso(int idmacroproceso) {
/*  43 */     Query query = this.em.createNamedQuery("Proceso.findByIdMacroproceso");
/*  44 */     query.setParameter("idmacroproceso", Integer.valueOf(idmacroproceso));
/*  45 */     return query.getResultList();
/*     */   }
/*     */   public List<Proceso> findbyMacroprocesoSinEstado(int idmacroproceso) {
/*  48 */     Query query = this.em.createNamedQuery("Proceso.findByIdMacroprocesoCompleto");
/*  49 */     query.setParameter("idmacroproceso", Integer.valueOf(idmacroproceso));
/*  50 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboProceso() {
/*  54 */     SelectItem[] datosproceso = null;
/*  55 */     List<Proceso> procesos = findbyEstado("AC");
/*  56 */     if (!procesos.isEmpty()) {
/*  57 */       datosproceso = new SelectItem[procesos.size()];
/*  58 */       int i = 0;
/*  59 */       for (Proceso proceso : procesos) {
/*  60 */         datosproceso[i++] = new SelectItem(proceso.getIdproceso(), proceso.getNombreproceso());
/*     */       }
/*     */     } 
/*     */     
/*  64 */     procesos = null;
/*  65 */     return datosproceso;
/*     */   }
/*     */   public SelectItem[] getComboProcesoXMacroproceso(int idmacroproceso) {
/*  68 */     SelectItem[] datosproceso = null;
/*  69 */     List<Proceso> procesos = findbyMacroproceso(idmacroproceso);
/*  70 */     if (!procesos.isEmpty()) {
/*  71 */       datosproceso = new SelectItem[procesos.size()];
/*  72 */       int i = 0;
/*  73 */       for (Proceso proceso : procesos) {
/*  74 */         datosproceso[i++] = new SelectItem(proceso.getIdproceso(), proceso.getNombreproceso());
/*     */       }
/*     */     } 
/*  77 */     procesos = null;
/*  78 */     return datosproceso;
/*     */   }
/*     */   
/*     */   public List<Proceso> findbyTipo(String tipo) {
/*  82 */     Query query = this.em.createNamedQuery("Proceso.findByTipo");
/*  83 */     query.setParameter("tipo", tipo);
/*  84 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboProcesosXTipo(String tipo) {
/*  88 */     SelectItem[] datosproceso = null;
/*  89 */     List<Proceso> procesos = findbyTipo(tipo);
/*  90 */     if (!procesos.isEmpty()) {
/*  91 */       datosproceso = new SelectItem[procesos.size()];
/*  92 */       int i = 0;
/*  93 */       for (Proceso proceso : procesos) {
/*  94 */         datosproceso[i++] = new SelectItem(proceso.getIdproceso(), proceso.getNombreproceso());
/*     */       }
/*     */     } 
/*  97 */     procesos = null;
/*  98 */     return datosproceso;
/*     */   }
/*     */   
/*     */   public Proceso findbyNombre(String nombreproceso) {
/* 102 */     Proceso est = null;
/*     */     try {
/* 104 */       Query querySol = this.em.createNamedQuery("Proceso.findByNombreproceso");
/* 105 */       querySol.setParameter("nombreproceso", nombreproceso);
/* 106 */       est = (Proceso)querySol.getSingleResult();
/* 107 */     } catch (Exception e) {
/* 108 */       return null;
/*     */     } 
/* 110 */     return est;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Logica\ProcesoFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */