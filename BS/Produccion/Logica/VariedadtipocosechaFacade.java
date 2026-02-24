/*    */ package BS.Produccion.Logica;
/*    */ 
/*    */ import BS.Produccion.Entidades.Variedadtipocosecha;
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
/*    */ public class VariedadtipocosechaFacade
/*    */   extends AbstractFacade<Variedadtipocosecha>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 27 */     return this.em;
/*    */   }
/*    */   
/*    */   public VariedadtipocosechaFacade() {
/* 31 */     super(Variedadtipocosecha.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Variedadtipocosecha> findAll() {
/* 36 */     Query query = this.em.createNamedQuery("Variedadtipocosecha.findAll");
/* 37 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Variedadtipocosecha> findByVariedad(int idvariedad) {
/* 41 */     Query query = this.em.createNamedQuery("Variedadtipocosecha.findByVariedad");
/* 42 */     query.setParameter("idvariedad", Integer.valueOf(idvariedad));
/* 43 */     return query.getResultList();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\VariedadtipocosechaFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */