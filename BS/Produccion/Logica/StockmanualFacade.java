/*    */ package BS.Produccion.Logica;
/*    */ 
/*    */ import BS.Produccion.Entidades.Stockmanual;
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
/*    */ public class StockmanualFacade
/*    */   extends AbstractFacade<Stockmanual>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 27 */     return this.em;
/*    */   }
/*    */   
/*    */   public StockmanualFacade() {
/* 31 */     super(Stockmanual.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Stockmanual> findAll() {
/* 36 */     Query query = this.em.createNamedQuery("Stockmanual.findAll");
/* 37 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Stockmanual> findByKardex(int idkardex) {
/*    */     try {
/* 42 */       Query query = this.em.createNamedQuery("Stockmanual.findByKardex");
/* 43 */       query.setParameter("idkardex", Integer.valueOf(idkardex));
/* 44 */       List<Stockmanual> resultados = query.getResultList();
/* 45 */       return resultados;
/* 46 */     } catch (Exception ex) {
/* 47 */       return null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public List<Stockmanual> findByIdusuario(int idusuario) {
/*    */     try {
/* 53 */       Query query = this.em.createNamedQuery("Stockmanual.findByIdusuario");
/* 54 */       query.setParameter("idusuario", Integer.valueOf(idusuario));
/* 55 */       List<Stockmanual> resultados = query.getResultList();
/* 56 */       return resultados;
/* 57 */     } catch (Exception ex) {
/* 58 */       return null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public List<Stockmanual> findByUsuarioKardex(int idusuario, int idkardex) {
/*    */     try {
/* 64 */       Query query = this.em.createNamedQuery("Stockmanual.findByUsuarioKardex");
/* 65 */       query.setParameter("idusuario", Integer.valueOf(idusuario));
/* 66 */       query.setParameter("idkardex", Integer.valueOf(idkardex));
/* 67 */       List<Stockmanual> resultados = query.getResultList();
/* 68 */       return resultados;
/* 69 */     } catch (Exception ex) {
/* 70 */       return null;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\StockmanualFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */