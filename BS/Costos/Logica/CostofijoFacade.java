/*    */ package BS.Costos.Logica;
/*    */ 
/*    */ import BS.Costos.Entidades.Costofijo;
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
/*    */ public class CostofijoFacade
/*    */   extends AbstractFacade<Costofijo>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 27 */     return this.em;
/*    */   }
/*    */   
/*    */   public CostofijoFacade() {
/* 31 */     super(Costofijo.class);
/*    */   }
/*    */   
/*    */   public List<Costofijo> findbyIdEstacion(int idestacion) {
/* 35 */     Query query = this.em.createNamedQuery("Costofijo.findByIdestacion");
/* 36 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 37 */     return query.getResultList();
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Costofijo> findAll() {
/* 42 */     Query query = this.em.createNamedQuery("Costofijo.findAll");
/* 43 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Costofijo> findByLibroCampo(int idlibrocampo) {
/* 47 */     Query query = this.em.createNamedQuery("Costofijo.findByLibroCampo");
/* 48 */     query.setParameter("idlibrocampo", Integer.valueOf(idlibrocampo));
/* 49 */     return query.getResultList();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Costos\Logica\CostofijoFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */