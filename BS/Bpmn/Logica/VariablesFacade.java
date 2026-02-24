/*    */ package BS.Bpmn.Logica;
/*    */ 
/*    */ import BS.Bpmn.Entidades.Variables;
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
/*    */ public class VariablesFacade
/*    */   extends AbstractFacade<Variables>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 28 */     return this.em;
/*    */   }
/*    */   
/*    */   public VariablesFacade() {
/* 32 */     super(Variables.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Variables> findAll() {
/* 37 */     Query query = this.em.createNamedQuery("Variables.findAll");
/* 38 */     return query.getResultList();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<Variables> findbyEstado(String estado) {
/* 47 */     Query query = this.em.createNamedQuery("Variables.findByEstado");
/* 48 */     query.setParameter("estado", estado);
/* 49 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public Variables findByNombre(String nombre) {
/* 53 */     Variables variables = null;
/*    */     try {
/* 55 */       Query querySol = this.em.createNamedQuery("Variables.findByNombre");
/* 56 */       querySol.setParameter("nombre", nombre);
/* 57 */       variables = (Variables)querySol.getSingleResult();
/* 58 */     } catch (Exception e) {
/* 59 */       return null;
/*    */     } 
/* 61 */     return variables;
/*    */   }
/*    */   
/*    */   public SelectItem[] getComboVariables() {
/* 65 */     SelectItem[] datos = null;
/* 66 */     List<Variables> variables = findbyEstado("AC");
/* 67 */     if (!variables.isEmpty()) {
/* 68 */       datos = new SelectItem[variables.size()];
/* 69 */       int i = 0;
/* 70 */       for (Variables var : variables) {
/* 71 */         datos[i++] = new SelectItem(var.getNombre(), var.getNombre());
/*    */       }
/*    */     } 
/* 74 */     variables = null;
/* 75 */     return datos;
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Logica\VariablesFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */