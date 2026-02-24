/*    */ package BS.Servicios.Logica;
/*    */ 
/*    */ import BS.Servicios.Entidades.Detalleorden;
/*    */ import java.math.BigInteger;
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
/*    */ public class DetalleordenFacade
/*    */   extends AbstractFacade<Detalleorden>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 28 */     return this.em;
/*    */   }
/*    */   
/*    */   public DetalleordenFacade() {
/* 32 */     super(Detalleorden.class);
/*    */   }
/*    */   
/*    */   public List<Detalleorden> findByOrdenTrabajo(BigInteger idordentrabajo) {
/* 36 */     Query query = this.em.createNamedQuery("Detalleorden.findByOrdenTrabajo");
/* 37 */     query.setParameter("idordentrabajolab", idordentrabajo);
/* 38 */     return query.getResultList();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Logica\DetalleordenFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */