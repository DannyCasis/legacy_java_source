/*    */ package BS.Servicios.Logica;
/*    */ 
/*    */ import BS.Servicios.Entidades.Rectipodetorden;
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
/*    */ public class RectipodetordenFacade
/*    */   extends AbstractFacade<Rectipodetorden>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 28 */     return this.em;
/*    */   }
/*    */   
/*    */   public RectipodetordenFacade() {
/* 32 */     super(Rectipodetorden.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Rectipodetorden> findAll() {
/* 37 */     Query query = this.em.createNamedQuery("Rectipodetorden.findAll");
/* 38 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Rectipodetorden> findByIddetalleorden(BigInteger iddetalleorden) {
/* 42 */     Query query = this.em.createNamedQuery("Rectipodetorden.findByIddetalleorden");
/* 43 */     query.setParameter("iddetalleorden", iddetalleorden);
/* 44 */     return query.getResultList();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Logica\RectipodetordenFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */