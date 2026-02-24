/*    */ package BS.Servicios.Logica;
/*    */ 
/*    */ import BS.Servicios.Entidades.Recursotipoanalisis;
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
/*    */ public class RecursotipoanalisisFacade
/*    */   extends AbstractFacade<Recursotipoanalisis>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 27 */     return this.em;
/*    */   }
/*    */   
/*    */   public RecursotipoanalisisFacade() {
/* 31 */     super(Recursotipoanalisis.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Recursotipoanalisis> findAll() {
/* 36 */     Query query = this.em.createNamedQuery("Recursotipoanalisis.findAll");
/* 37 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Recursotipoanalisis> findByIdtipoanalisis(Integer idtipoanalisis) {
/* 41 */     Query query = this.em.createNamedQuery("Recursotipoanalisis.findByIdtipoanalisis");
/* 42 */     query.setParameter("idtipoanalisis", idtipoanalisis);
/* 43 */     return query.getResultList();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Logica\RecursotipoanalisisFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */