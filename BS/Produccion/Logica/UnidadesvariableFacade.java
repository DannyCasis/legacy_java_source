/*    */ package BS.Produccion.Logica;
/*    */ 
/*    */ import BS.Produccion.Entidades.Unidadesvariable;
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
/*    */ public class UnidadesvariableFacade
/*    */   extends AbstractFacade<Unidadesvariable>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 27 */     return this.em;
/*    */   }
/*    */   
/*    */   public UnidadesvariableFacade() {
/* 31 */     super(Unidadesvariable.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Unidadesvariable> findAll() {
/* 36 */     Query query = this.em.createNamedQuery("Unidadesvariable.findAll");
/* 37 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Unidadesvariable> findByVariableUnidadmedida(Integer idvariable, Integer idunidadmedida) {
/* 41 */     Query query = this.em.createNamedQuery("Unidadesvariable.findByVariableUnidadmedida");
/* 42 */     query.setParameter("idvariable", idvariable);
/* 43 */     query.setParameter("idunidadmedida", idunidadmedida);
/* 44 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Unidadesvariable> findByUnidadmedida(Integer idunidadmedida) {
/* 48 */     Query query = this.em.createNamedQuery("Unidadesvariable.findByUnidadmedida");
/* 49 */     query.setParameter("idunidadmedida", idunidadmedida);
/* 50 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Unidadesvariable> findByVariable(Integer idvariable) {
/* 54 */     Query query = this.em.createNamedQuery("Unidadesvariable.findByVariable");
/* 55 */     query.setParameter("idvariable", idvariable);
/* 56 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Unidadesvariable> findByProceso(Integer idproceso) {
/* 60 */     Query query = this.em.createNamedQuery("Unidadesvariable.findByProceso");
/* 61 */     query.setParameter("idproceso", idproceso);
/* 62 */     return query.getResultList();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\UnidadesvariableFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */