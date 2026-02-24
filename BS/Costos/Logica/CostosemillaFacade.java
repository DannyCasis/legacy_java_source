/*    */ package BS.Costos.Logica;
/*    */ 
/*    */ import BS.Costos.Entidades.Costosemilla;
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
/*    */ public class CostosemillaFacade
/*    */   extends AbstractFacade<Costosemilla>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 27 */     return this.em;
/*    */   }
/*    */   
/*    */   public CostosemillaFacade() {
/* 31 */     super(Costosemilla.class);
/*    */   }
/*    */   
/*    */   public Costosemilla findByCategoriaEspecieVariedadUnidad(int idcategoria, int idespecie, int idvariedad) {
/* 35 */     Query query = this.em.createNamedQuery("Costosemilla.findByCategoriaEspecieVariedad");
/* 36 */     query.setParameter("idcategoria", Integer.valueOf(idcategoria));
/* 37 */     query.setParameter("idespecie", Integer.valueOf(idespecie));
/* 38 */     query.setParameter("idvariedad", Integer.valueOf(idvariedad));
/*    */     try {
/* 40 */       return (Costosemilla)query.getSingleResult();
/* 41 */     } catch (Exception e) {
/* 42 */       return null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public Costosemilla findByEspecieVariedadUnidadEstacion(int idespecie, int idvariedad, int idunidad, int idestacion) {
/* 47 */     Query query = this.em.createNamedQuery("Costosemilla.findByEspecieVariedadUnidadEstacion");
/* 48 */     query.setParameter("idespecie", Integer.valueOf(idespecie));
/* 49 */     query.setParameter("idvariedad", Integer.valueOf(idvariedad));
/* 50 */     query.setParameter("idunidad", Integer.valueOf(idunidad));
/* 51 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/*    */     try {
/* 53 */       return (Costosemilla)query.getSingleResult();
/* 54 */     } catch (Exception e) {
/* 55 */       return null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public List<Costosemilla> findbyIdEstacion(int idestacion) {
/* 60 */     Query query = this.em.createNamedQuery("Costosemilla.findByIdestacion");
/* 61 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 62 */     return query.getResultList();
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Costosemilla> findAll() {
/* 67 */     Query query = this.em.createNamedQuery("Costosemilla.findAll");
/* 68 */     return query.getResultList();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Costos\Logica\CostosemillaFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */