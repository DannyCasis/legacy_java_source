/*    */ package BS.Bpmn.Logica;
/*    */ 
/*    */ import BS.Bpmn.Entidades.Observacionesproducto;
/*    */ import javax.ejb.Stateless;
/*    */ import javax.persistence.EntityManager;
/*    */ import javax.persistence.PersistenceContext;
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
/*    */ public class ObservacionesproductoFacade
/*    */   extends AbstractFacade<Observacionesproducto>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 25 */     return this.em;
/*    */   }
/*    */   
/*    */   public ObservacionesproductoFacade() {
/* 29 */     super(Observacionesproducto.class);
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Logica\ObservacionesproductoFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */