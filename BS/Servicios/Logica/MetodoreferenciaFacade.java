/*    */ package BS.Servicios.Logica;
/*    */ 
/*    */ import BS.Servicios.Entidades.Metodoreferencia;
/*    */ import java.util.List;
/*    */ import javax.ejb.Stateless;
/*    */ import javax.faces.model.SelectItem;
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
/*    */ 
/*    */ @Stateless
/*    */ public class MetodoreferenciaFacade
/*    */   extends AbstractFacade<Metodoreferencia>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 29 */     return this.em;
/*    */   }
/*    */   
/*    */   public MetodoreferenciaFacade() {
/* 33 */     super(Metodoreferencia.class);
/*    */   }
/*    */   
/*    */   public List<Metodoreferencia> findByEstadoMetodoreferencia(String estado) {
/* 37 */     Query query = this.em.createNamedQuery("Metodoreferencia.findByEstadometodoref");
/* 38 */     query.setParameter("estadometodoref", estado);
/* 39 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public SelectItem[] getComboMetodoreferencia() {
/* 43 */     SelectItem[] datos = null;
/* 44 */     List<Metodoreferencia> metodoreferencias = findByEstadoMetodoreferencia("AC");
/* 45 */     if (!metodoreferencias.isEmpty()) {
/* 46 */       datos = new SelectItem[metodoreferencias.size()];
/* 47 */       int i = 0;
/* 48 */       for (Metodoreferencia metodoreferencia : metodoreferencias) {
/* 49 */         datos[i++] = new SelectItem(metodoreferencia.getIdmetodorefencia(), metodoreferencia.getDescripcionmetodoref());
/*    */       }
/*    */     } 
/*    */     
/* 53 */     metodoreferencias = null;
/* 54 */     return datos;
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Logica\MetodoreferenciaFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */