/*    */ package BS.Produccion.Logica;
/*    */ 
/*    */ import BS.Produccion.Entidades.Librolote;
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
/*    */ public class LibroLoteFacade
/*    */   extends AbstractFacade<Librolote>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 27 */     return this.em;
/*    */   }
/*    */   
/*    */   public LibroLoteFacade() {
/* 31 */     super(Librolote.class);
/*    */   }
/*    */   
/*    */   public List<Librolote> findByIdlibrolote(Integer idlibrolote) {
/* 35 */     Query query = this.em.createNamedQuery("Librolote.findByIdlibrolote");
/* 36 */     query.setParameter("idlibrolote", idlibrolote);
/* 37 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Librolote> findByLibro(Integer idlibrocampo) {
/* 41 */     Query query = this.em.createNamedQuery("Librolote.findByLibro");
/* 42 */     query.setParameter("idlibrocampo", idlibrocampo);
/* 43 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Librolote> findByLote(Integer idlote) {
/* 47 */     Query query = this.em.createNamedQuery("Librolote.findByLote");
/* 48 */     query.setParameter("idlote", idlote);
/* 49 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Librolote> findByLoteSinLote(Integer idlote) {
/* 53 */     Query query = this.em.createNamedQuery("Librolote.findByLoteSinLote");
/* 54 */     query.setParameter("idlote", idlote);
/* 55 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Librolote> findByLibroLote(Integer idlibrocampo, Integer idlote) {
/* 59 */     Query query = this.em.createNamedQuery("Librolote.findByLibroLote");
/* 60 */     query.setParameter("idlibrocampo", idlibrocampo);
/* 61 */     query.setParameter("idlote", idlote);
/* 62 */     return query.getResultList();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\LibroLoteFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */