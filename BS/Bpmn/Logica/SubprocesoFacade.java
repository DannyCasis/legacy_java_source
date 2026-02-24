/*     */ package BS.Bpmn.Logica;
/*     */ 
/*     */ import BS.Bpmn.Entidades.Subproceso;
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
/*     */ public class SubprocesoFacade
/*     */   extends AbstractFacade<Subproceso>
/*     */ {
/*     */   @PersistenceContext(unitName = "INIAP")
/*     */   private EntityManager em;
/*     */   
/*     */   protected EntityManager getEntityManager() {
/*  28 */     return this.em;
/*     */   }
/*     */   
/*     */   public SubprocesoFacade() {
/*  32 */     super(Subproceso.class);
/*     */   }
/*     */   
/*     */   public List<Subproceso> findbyEstado(String estado) {
/*  36 */     Query query = this.em.createNamedQuery("Subproceso.findByEstado");
/*  37 */     query.setParameter("estado", estado);
/*  38 */     return query.getResultList();
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Subproceso> findAll() {
/*  43 */     Query query = this.em.createNamedQuery("Subproceso.findAll");
/*  44 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Subproceso> findAllProcesoActivo() {
/*  48 */     Query query = this.em.createNamedQuery("Subproceso.findAllProcesoActivo");
/*  49 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Subproceso> findbyTipo(String tipo) {
/*  53 */     Query query = this.em.createNamedQuery("Subproceso.findByTipo");
/*  54 */     query.setParameter("tipo", tipo);
/*  55 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Subproceso> findbyProceso(int idproceso) {
/*  59 */     Query query = this.em.createNamedQuery("Subproceso.findByProceso");
/*  60 */     query.setParameter("idproceso", Integer.valueOf(idproceso));
/*  61 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Subproceso> findbyProcesoSinEstado(int idproceso) {
/*  65 */     Query query = this.em.createNamedQuery("Subproceso.findByProcesoCompleto");
/*  66 */     query.setParameter("idproceso", Integer.valueOf(idproceso));
/*  67 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboSubProceso() {
/*  71 */     SelectItem[] datos = null;
/*  72 */     List<Subproceso> subprocesos = findbyEstado("AC");
/*  73 */     if (!subprocesos.isEmpty()) {
/*  74 */       datos = new SelectItem[subprocesos.size()];
/*  75 */       int i = 0;
/*  76 */       for (Subproceso subproceso : subprocesos) {
/*  77 */         datos[i++] = new SelectItem(subproceso.getIdsubproceso(), subproceso.getNombresubproceso());
/*     */       }
/*     */     } 
/*     */     
/*  81 */     subprocesos = null;
/*  82 */     return datos;
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboSubProcesoXTipo(String tipo) {
/*  86 */     SelectItem[] datos = null;
/*  87 */     List<Subproceso> subprocesos = findbyTipo(tipo);
/*  88 */     if (!subprocesos.isEmpty()) {
/*  89 */       datos = new SelectItem[subprocesos.size()];
/*  90 */       int i = 0;
/*  91 */       for (Subproceso subproceso : subprocesos) {
/*  92 */         datos[i++] = new SelectItem(subproceso.getIdsubproceso(), subproceso.getNombresubproceso());
/*     */       }
/*     */     } 
/*     */     
/*  96 */     subprocesos = null;
/*  97 */     return datos;
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboSubProcesoXProceso(int idproceso) {
/* 101 */     SelectItem[] datos = null;
/* 102 */     List<Subproceso> subprocesos = findbyProceso(idproceso);
/* 103 */     if (!subprocesos.isEmpty()) {
/* 104 */       datos = new SelectItem[subprocesos.size()];
/* 105 */       int i = 0;
/* 106 */       for (Subproceso subproceso : subprocesos) {
/* 107 */         datos[i++] = new SelectItem(subproceso.getIdsubproceso(), subproceso.getNombresubproceso());
/*     */       }
/*     */     } 
/*     */     
/* 111 */     subprocesos = null;
/* 112 */     return datos;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Logica\SubprocesoFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */