/*    */ package BS.Bpmn.Logica;
/*    */ 
/*    */ import BS.Bpmn.Entidades.Macroproceso;
/*    */ import BS.General.Utilidades;
/*    */ import java.util.List;
/*    */ import javax.ejb.Stateless;
/*    */ import javax.faces.application.FacesMessage;
/*    */ import javax.faces.model.SelectItem;
/*    */ import javax.persistence.EntityManager;
/*    */ import javax.persistence.PersistenceContext;
/*    */ import javax.persistence.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @Stateless
/*    */ public class MacroprocesoFacade
/*    */   extends AbstractFacade<Macroproceso>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 30 */     return this.em;
/*    */   }
/*    */   
/*    */   public MacroprocesoFacade() {
/* 34 */     super(Macroproceso.class);
/*    */   }
/*    */   
/*    */   public List<Macroproceso> findbyEstado(String estado) {
/* 38 */     Query query = this.em.createNamedQuery("Macroproceso.findByEstado");
/* 39 */     query.setParameter("estado", estado);
/* 40 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Macroproceso> findbyNombre(Macroproceso m) {
/* 44 */     List<Macroproceso> macro = null;
/*    */     try {
/* 46 */       Query querySol = this.em.createNamedQuery("Macroproceso.findByNombremacroproceso");
/* 47 */       querySol.setParameter("nombremacroproceso", m.getNombremacroproceso());
/* 48 */       macro = querySol.getResultList();
/*    */     }
/* 50 */     catch (Exception e) {
/* 51 */       Utilidades.Mensaje(FacesMessage.SEVERITY_ERROR, "Error!!", "Macroproceso duplicado");
/*    */     } 
/* 53 */     return macro;
/*    */   }
/*    */   
/*    */   public SelectItem[] getComboMacroproceso() {
/* 57 */     SelectItem[] datosmacroproceso = null;
/* 58 */     List<Macroproceso> macroprocesos = findbyEstado("AC");
/* 59 */     if (!macroprocesos.isEmpty()) {
/* 60 */       datosmacroproceso = new SelectItem[macroprocesos.size()];
/* 61 */       int i = 0;
/* 62 */       for (Macroproceso macroproceso : macroprocesos) {
/* 63 */         datosmacroproceso[i++] = new SelectItem(macroproceso.getIdmacroproceso(), macroproceso.getNombremacroproceso());
/*    */       }
/*    */     } 
/*    */     
/* 67 */     macroprocesos = null;
/* 68 */     return datosmacroproceso;
/*    */   }
/*    */   
/*    */   public SelectItem[] getComboMacroprocesoTodos() {
/* 72 */     SelectItem[] datosmacroproceso = null;
/* 73 */     List<Macroproceso> macroprocesos = findAll();
/* 74 */     if (!macroprocesos.isEmpty()) {
/* 75 */       datosmacroproceso = new SelectItem[macroprocesos.size()];
/* 76 */       int i = 0;
/* 77 */       for (Macroproceso macroproceso : macroprocesos) {
/* 78 */         datosmacroproceso[i++] = new SelectItem(macroproceso.getIdmacroproceso(), macroproceso.getNombremacroproceso() + " (" + macroproceso.getEstadoS() + ")");
/*    */       }
/*    */     } 
/*    */     
/* 82 */     macroprocesos = null;
/* 83 */     return datosmacroproceso;
/*    */   }
/*    */   
/*    */   public Macroproceso findbyTipo(String tipo) {
/* 87 */     Macroproceso zona = null;
/*    */     try {
/* 89 */       Query query = this.em.createNamedQuery("Macroproceso.findByTipo");
/* 90 */       query.setParameter("tipo", tipo);
/* 91 */       zona = (Macroproceso)query.getSingleResult();
/* 92 */     } catch (Exception e) {
/* 93 */       return null;
/*    */     } 
/* 95 */     return zona;
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Logica\MacroprocesoFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */