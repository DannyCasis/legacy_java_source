/*    */ package BS.Produccion.Logica;
/*    */ 
/*    */ import BS.General.Utilidades;
/*    */ import BS.Produccion.Entidades.Motivosbaja;
/*    */ import java.util.List;
/*    */ import javax.ejb.Stateless;
/*    */ import javax.faces.application.FacesMessage;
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
/*    */ public class MotivosbajaFacade
/*    */   extends AbstractFacade<Motivosbaja>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 29 */     return this.em;
/*    */   }
/*    */   
/*    */   public MotivosbajaFacade() {
/* 33 */     super(Motivosbaja.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Motivosbaja> findAll() {
/* 38 */     Query query = this.em.createNamedQuery("Motivosbaja.findAll");
/* 39 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public Motivosbaja findByMotivo(String motivo) {
/* 43 */     Motivosbaja motivosbaja = null;
/*    */     try {
/* 45 */       Query query = this.em.createNamedQuery("Motivosbaja.findByMotivo");
/* 46 */       query.setParameter("motivo", motivo);
/* 47 */       motivosbaja = (Motivosbaja)query.getSingleResult();
/* 48 */       Utilidades.Mensaje(FacesMessage.SEVERITY_ERROR, "Error!!", "Motivo duplicado");
/* 49 */     } catch (Exception e) {
/* 50 */       return null;
/*    */     } 
/* 52 */     return motivosbaja;
/*    */   }
/*    */   
/*    */   public List<Motivosbaja> findByEstado(String estado) {
/* 56 */     Query query = this.em.createNamedQuery("Motivosbaja.findByEstado");
/* 57 */     query.setParameter("estado", estado);
/* 58 */     return query.getResultList();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\MotivosbajaFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */