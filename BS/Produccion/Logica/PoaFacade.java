/*    */ package BS.Produccion.Logica;
/*    */ 
/*    */ import BS.Produccion.Entidades.Poa;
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
/*    */ public class PoaFacade
/*    */   extends AbstractFacade<Poa>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 26 */     return this.em;
/*    */   }
/*    */   
/*    */   public PoaFacade() {
/* 30 */     super(Poa.class);
/*    */   }
/*    */   
/*    */   public int ultimoID() {
/* 34 */     Query query = this.em.createNativeQuery("Select max(produccion.poa.idpoa) as ultimo from produccion.poa");
/* 35 */     int retorno = ((Integer)query.getSingleResult()).intValue();
/* 36 */     return retorno;
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\PoaFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */