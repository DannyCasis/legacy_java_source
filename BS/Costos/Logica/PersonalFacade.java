/*    */ package BS.Costos.Logica;
/*    */ 
/*    */ import BS.Costos.Entidades.Personal;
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
/*    */ public class PersonalFacade
/*    */   extends AbstractFacade<Personal>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 27 */     return this.em;
/*    */   }
/*    */   
/*    */   public PersonalFacade() {
/* 31 */     super(Personal.class);
/*    */   }
/*    */   
/*    */   public List<Personal> findbyIdEstacion(int idestacion) {
/* 35 */     Query query = this.em.createNamedQuery("Personal.findByIdestacion");
/* 36 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 37 */     return query.getResultList();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Costos\Logica\PersonalFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */