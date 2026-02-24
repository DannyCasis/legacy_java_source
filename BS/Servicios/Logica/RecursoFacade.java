/*    */ package BS.Servicios.Logica;
/*    */ 
/*    */ import BS.Servicios.Entidades.Recurso;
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
/*    */ public class RecursoFacade
/*    */   extends AbstractFacade<Recurso>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 27 */     return this.em;
/*    */   }
/*    */   
/*    */   public RecursoFacade() {
/* 31 */     super(Recurso.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Recurso> findAll() {
/* 36 */     Query query = this.em.createNamedQuery("Recurso.findAll");
/* 37 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public Recurso findbyNombre(String nombre) {
/* 41 */     Recurso rec = null;
/*    */     try {
/* 43 */       Query query = this.em.createNamedQuery("Recurso.findByNombre");
/* 44 */       query.setParameter("nombre", nombre);
/* 45 */       rec = (Recurso)query.getSingleResult();
/* 46 */     } catch (Exception e) {
/* 47 */       return null;
/*    */     } 
/* 49 */     return rec;
/*    */   }
/*    */   
/*    */   public List<Recurso> findByEstado(Boolean estado) {
/* 53 */     Query query = this.em.createNamedQuery("Recurso.findByEstado");
/* 54 */     query.setParameter("estado", estado);
/* 55 */     return query.getResultList();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Logica\RecursoFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */