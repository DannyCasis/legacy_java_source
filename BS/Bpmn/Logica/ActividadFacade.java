/*     */ package BS.Bpmn.Logica;
/*     */ 
/*     */ import BS.Bpmn.Entidades.Actividad;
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
/*     */ public class ActividadFacade
/*     */   extends AbstractFacade<Actividad>
/*     */ {
/*     */   @PersistenceContext(unitName = "INIAP")
/*     */   private EntityManager em;
/*     */   
/*     */   protected EntityManager getEntityManager() {
/*  28 */     return this.em;
/*     */   }
/*     */   
/*     */   public ActividadFacade() {
/*  32 */     super(Actividad.class);
/*     */   }
/*     */   
/*     */   public List<Actividad> findbyEstado(String estado) {
/*  36 */     Query query = this.em.createNamedQuery("Actividad.findByEstado");
/*  37 */     query.setParameter("estado", estado);
/*  38 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Actividad> findbySubproceso(int idsubproceso) {
/*  42 */     Query query = this.em.createNamedQuery("Actividad.findBySubproceso");
/*  43 */     query.setParameter("idsubproceso", Integer.valueOf(idsubproceso));
/*  44 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public Actividad findbySubprocesoOrden(int idsubproceso, int orden) {
/*     */     try {
/*  49 */       Query query = this.em.createNamedQuery("Actividad.findBySubprocesoOrden");
/*  50 */       query.setParameter("idsubproceso", Integer.valueOf(idsubproceso));
/*  51 */       query.setParameter("orden", Integer.valueOf(orden));
/*  52 */       return (Actividad)query.getSingleResult();
/*  53 */     } catch (Exception e) {
/*  54 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public List<Actividad> findbySubprocesoSinEstado(int idsubproceso) {
/*  59 */     Query query = this.em.createNamedQuery("Actividad.findBySubprocesoCompleto");
/*  60 */     query.setParameter("idsubproceso", Integer.valueOf(idsubproceso));
/*  61 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Actividad> findbySubprocesoSinEstadoOrdenado(int idsubproceso) {
/*  65 */     Query query = this.em.createNamedQuery("Actividad.findBySubprocesoCompletoOrdenado");
/*  66 */     query.setParameter("idsubproceso", Integer.valueOf(idsubproceso));
/*  67 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboActividad() {
/*  71 */     SelectItem[] datos = null;
/*  72 */     List<Actividad> actividades = findbyEstado("AC");
/*  73 */     if (!actividades.isEmpty()) {
/*  74 */       datos = new SelectItem[actividades.size()];
/*  75 */       int i = 0;
/*  76 */       for (Actividad actividad : actividades) {
/*  77 */         datos[i++] = new SelectItem(actividad.getIdactividad(), actividad.getNombreactividad());
/*     */       }
/*     */     } 
/*     */     
/*  81 */     return datos;
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboActividadXSubproceso(int idsubproceso) {
/*  85 */     SelectItem[] datos = null;
/*  86 */     List<Actividad> actividades = findbySubproceso(idsubproceso);
/*  87 */     if (!actividades.isEmpty()) {
/*  88 */       datos = new SelectItem[actividades.size()];
/*  89 */       int i = 0;
/*  90 */       for (Actividad actividad : actividades) {
/*  91 */         datos[i++] = new SelectItem(actividad.getIdactividad(), actividad.getNombreactividad());
/*     */       }
/*     */     } 
/*     */     
/*  95 */     actividades = null;
/*  96 */     return datos;
/*     */   }
/*     */   
/*     */   public void regeneraOrden(int idsubproceso) {
/* 100 */     List<Actividad> actividades = findbySubprocesoSinEstadoOrdenado(idsubproceso);
/* 101 */     for (int i = 0; i < actividades.size(); i++) {
/* 102 */       Actividad actividad = actividades.get(i);
/* 103 */       actividad.setOrden(Integer.valueOf(i + 1));
/* 104 */       edit(actividad);
/*     */     } 
/*     */   }
/*     */   
/*     */   public int siguienteOrden(int idsubproceso) {
/* 109 */     Query query = this.em.createNativeQuery("select max(orden) as ultimo from bpmn.actividad where idsubproceso = " + idsubproceso);
/* 110 */     return (query.getSingleResult() == null) ? 1 : (((Integer)query.getSingleResult()).intValue() + 1);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Actividad> findAll() {
/* 115 */     Query query = this.em.createNamedQuery("Actividad.findAll");
/* 116 */     return query.getResultList();
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Logica\ActividadFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */