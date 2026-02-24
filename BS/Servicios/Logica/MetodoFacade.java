/*    */ package BS.Servicios.Logica;
/*    */ 
/*    */ import BS.Servicios.Entidades.Metodo;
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
/*    */ public class MetodoFacade
/*    */   extends AbstractFacade<Metodo>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 28 */     return this.em;
/*    */   }
/*    */   
/*    */   public MetodoFacade() {
/* 32 */     super(Metodo.class);
/*    */   }
/*    */   
/*    */   public List<Metodo> findByEstadoMetodo(String estado) {
/* 36 */     Query query = this.em.createNamedQuery("Metodo.findByEstadometodo");
/* 37 */     query.setParameter("estadometodo", estado);
/* 38 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public SelectItem[] getComboMetodo() {
/* 42 */     SelectItem[] datos = null;
/* 43 */     List<Metodo> metodos = findByEstadoMetodo("AC");
/* 44 */     if (!metodos.isEmpty()) {
/* 45 */       datos = new SelectItem[metodos.size()];
/* 46 */       int i = 0;
/* 47 */       for (Metodo metodo : metodos) {
/* 48 */         datos[i++] = new SelectItem(metodo.getIdmetodo(), metodo.getDescripcionmetodo());
/*    */       }
/*    */     } 
/*    */     
/* 52 */     metodos = null;
/* 53 */     return datos;
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Logica\MetodoFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */