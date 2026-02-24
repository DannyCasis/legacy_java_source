/*    */ package BS.Costos.Logica;
/*    */ 
/*    */ import BS.Costos.Entidades.Otros;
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
/*    */ public class OtrosFacade
/*    */   extends AbstractFacade<Otros>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 27 */     return this.em;
/*    */   }
/*    */   
/*    */   public OtrosFacade() {
/* 31 */     super(Otros.class);
/*    */   }
/*    */   public List<Otros> findbyIdEstacion(int idestacion) {
/* 34 */     Query query = this.em.createNamedQuery("Otros.findByIdestacion");
/* 35 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 36 */     return query.getResultList();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Costos\Logica\OtrosFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */