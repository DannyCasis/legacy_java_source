/*    */ package BS.Servicios.Logica;
/*    */ 
/*    */ import BS.Servicios.Entidades.Formadepago;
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
/*    */ @Stateless
/*    */ public class FormadepagoFacade
/*    */   extends AbstractFacade<Formadepago>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 28 */     return this.em;
/*    */   }
/*    */   
/*    */   public FormadepagoFacade() {
/* 32 */     super(Formadepago.class);
/*    */   }
/*    */   
/*    */   public List<Formadepago> findbyEstado(String estado) {
/* 36 */     Query query = this.em.createNamedQuery("Formadepago.findByEstadoformapago");
/* 37 */     query.setParameter("estadoformapago", estado);
/* 38 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public SelectItem[] comboFormaPago() {
/* 42 */     SelectItem[] datos = null;
/* 43 */     List<Formadepago> formas = findbyEstado("AC");
/* 44 */     if (!formas.isEmpty()) {
/* 45 */       int i = 0;
/* 46 */       datos = new SelectItem[formas.size()];
/* 47 */       for (Formadepago forma : formas) {
/* 48 */         datos[i++] = new SelectItem(forma.getIdformapgo(), forma.getDescripcionformapago());
/*    */       }
/*    */     } 
/* 51 */     formas = null;
/* 52 */     return datos;
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Logica\FormadepagoFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */