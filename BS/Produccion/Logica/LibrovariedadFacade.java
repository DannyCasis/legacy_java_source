/*    */ package BS.Produccion.Logica;
/*    */ 
/*    */ import BS.Produccion.Entidades.Librovariedad;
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
/*    */ public class LibrovariedadFacade
/*    */   extends AbstractFacade<Librovariedad>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 27 */     return this.em;
/*    */   }
/*    */   
/*    */   public LibrovariedadFacade() {
/* 31 */     super(Librovariedad.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Librovariedad> findAll() {
/* 36 */     Query query = this.em.createNamedQuery("Librovariedad.findAll");
/* 37 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Librovariedad> findByLibroVariedad(Integer idlibrocampo, Integer idvariedad) {
/* 41 */     Query query = this.em.createNamedQuery("Librovariedad.findByLibroVariedad");
/* 42 */     query.setParameter("idlibrocampo", idlibrocampo);
/* 43 */     query.setParameter("idvariedad", idvariedad);
/* 44 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Librovariedad> findByLibro(Integer idlibrocampo) {
/* 48 */     Query query = this.em.createNamedQuery("Librovariedad.findByLibro");
/* 49 */     query.setParameter("idlibrocampo", idlibrocampo);
/* 50 */     return query.getResultList();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\LibrovariedadFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */