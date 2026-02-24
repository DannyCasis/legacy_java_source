/*    */ package BS.Produccion.Logica;
/*    */ 
/*    */ import BS.Produccion.Entidades.Controlvarespecies;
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
/*    */ public class ControlvarespeciesFacade
/*    */   extends AbstractFacade<Controlvarespecies>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 27 */     return this.em;
/*    */   }
/*    */   
/*    */   public ControlvarespeciesFacade() {
/* 31 */     super(Controlvarespecies.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Controlvarespecies> findAll() {
/* 36 */     Query query = this.em.createNamedQuery("Controlvarespecies.findAll");
/* 37 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Controlvarespecies> findByControlvariable(Integer idcontrolvariable) {
/* 41 */     Query query = this.em.createNamedQuery("Controlvarespecies.findByIdcontrolvariable");
/* 42 */     query.setParameter("idcontrolvariable", idcontrolvariable);
/* 43 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public Controlvarespecies findByControlvariableVariedad(Integer idcontrolvariable, Integer idvariedad) {
/*    */     try {
/* 48 */       Query query = this.em.createNamedQuery("Controlvarespecies.findByControlvariableVariedad");
/* 49 */       query.setParameter("idcontrolvariable", idcontrolvariable);
/* 50 */       query.setParameter("idvariedad", idvariedad);
/* 51 */       Controlvarespecies i = (Controlvarespecies)query.getSingleResult();
/* 52 */       return i;
/* 53 */     } catch (Exception e) {
/* 54 */       return null;
/*    */     } 
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public Controlvarespecies findByControlvariableVariedadTipoCos(Integer idcontrolvariable, Integer idvariedad, Integer idtipocosecha) {
/*    */     try {
/* 62 */       Query query = this.em.createNamedQuery("Controlvarespecies.findByControlvariableVariedadTipoCos");
/* 63 */       query.setParameter("idcontrolvariable", idcontrolvariable);
/* 64 */       query.setParameter("idvariedad", idvariedad);
/* 65 */       query.setParameter("idtipocosecha", idtipocosecha);
/* 66 */       Controlvarespecies i = (Controlvarespecies)query.getSingleResult();
/* 67 */       return i;
/* 68 */     } catch (Exception e) {
/* 69 */       return null;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\ControlvarespeciesFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */