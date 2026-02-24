/*    */ package BS.Servicios.Logica;
/*    */ 
/*    */ import BS.Servicios.Entidades.Detallecabecera;
/*    */ import java.math.BigDecimal;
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
/*    */ public class DetallecabeceraFacade
/*    */   extends AbstractFacade<Detallecabecera>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 28 */     return this.em;
/*    */   }
/*    */   
/*    */   public DetallecabeceraFacade() {
/* 32 */     super(Detallecabecera.class);
/*    */   }
/*    */   
/*    */   public List<Detallecabecera> findByCabecera(int idcabecera) {
/* 36 */     Query query = this.em.createNamedQuery("Detallecabecera.findByIdcabecera");
/* 37 */     query.setParameter("idcabecera", Integer.valueOf(idcabecera));
/* 38 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public BigDecimal siguienteFactura() {
/* 42 */     Query query = this.em.createNativeQuery("SELECT MAX(secuecialcabecera)+1 FROM servicios.cabeceradocumento");
/* 43 */     return (query.getSingleResult() == null) ? BigDecimal.valueOf(1.0D) : ((BigDecimal)query.getSingleResult()).add(BigDecimal.valueOf(1.0D));
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Logica\DetallecabeceraFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */