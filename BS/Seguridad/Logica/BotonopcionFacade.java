/*    */ package BS.Seguridad.Logica;
/*    */ 
/*    */ import BS.Seguridad.Entidades.Botonopcion;
/*    */ import javax.ejb.Stateless;
/*    */ import javax.persistence.EntityManager;
/*    */ import javax.persistence.PersistenceContext;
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
/*    */ public class BotonopcionFacade
/*    */   extends AbstractFacade<Botonopcion>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 25 */     return this.em;
/*    */   }
/*    */   
/*    */   public BotonopcionFacade() {
/* 29 */     super(Botonopcion.class);
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Seguridad\Logica\BotonopcionFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */