/*    */ package BS.Servicios.Logica;
/*    */ 
/*    */ import BS.Servicios.Entidades.Stock;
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
/*    */ 
/*    */ @Stateless
/*    */ public class StockFacade
/*    */   extends AbstractFacade<Stock>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 28 */     return this.em;
/*    */   }
/*    */   
/*    */   public StockFacade() {
/* 32 */     super(Stock.class);
/*    */   }
/*    */   public List<Stock> findByIdEmisionIdComprobante(Integer ide, Integer idc) {
/* 35 */     Query query = this.em.createNamedQuery("Stock.findByIdEstacionIdComprobante");
/* 36 */     query.setParameter("idpuntoemision", ide);
/* 37 */     query.setParameter("idcomprobante", idc);
/* 38 */     return query.getResultList();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Logica\StockFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */