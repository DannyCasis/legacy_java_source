/*    */ package BS.Bpmn.Logica;
/*    */ 
/*    */ import BS.Bpmn.Entidades.Controlvariable;
/*    */ import java.util.List;
/*    */ import javax.ejb.Stateless;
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
/*    */ public class ControlvariableFacade
/*    */   extends AbstractFacade<Controlvariable>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 27 */     return this.em;
/*    */   }
/*    */   
/*    */   public ControlvariableFacade() {
/* 31 */     super(Controlvariable.class);
/*    */   }
/*    */   
/*    */   public List<Controlvariable> findByIdVariable(int idvariable) {
/* 35 */     Query query = this.em.createNamedQuery("Controlvariable.findByIdVariable");
/* 36 */     query.setParameter("idvariable", Integer.valueOf(idvariable));
/* 37 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Controlvariable> findByIdControlProd(int idcontrol) {
/* 41 */     Query query = this.em.createNamedQuery("Controlvariable.findByIdControlProd");
/* 42 */     query.setParameter("idcontrol", Integer.valueOf(idcontrol));
/* 43 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Controlvariable> findByIdControlProdOrderFecha(int idcontrol) {
/* 47 */     Query query = this.em.createNamedQuery("Controlvariable.findByIdControlProdOrderFecha");
/* 48 */     query.setParameter("idcontrol", Integer.valueOf(idcontrol));
/* 49 */     return query.getResultList();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Logica\ControlvariableFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */