/*    */ package BS.Bpmn.Logica;
/*    */ 
/*    */ import BS.Bpmn.Entidades.Estadocumplimiento;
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
/*    */ public class EstadocumplimientoFacade
/*    */   extends AbstractFacade<Estadocumplimiento>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 28 */     return this.em;
/*    */   }
/*    */   
/*    */   public EstadocumplimientoFacade() {
/* 32 */     super(Estadocumplimiento.class);
/*    */   }
/*    */   
/*    */   public List<Estadocumplimiento> findByNombre(String nombre) {
/* 36 */     Query query = this.em.createNamedQuery("Estadocumplimiento.findByNombreestadocumplimiento");
/* 37 */     query.setParameter("nombreestadocumplimiento", nombre);
/* 38 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Estadocumplimiento> findByEstado(String estado) {
/* 42 */     Query query = this.em.createNamedQuery("Estadocumplimiento.findByEstado");
/* 43 */     query.setParameter("estado", estado);
/* 44 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public SelectItem[] getComboEstadoscumplimientos() {
/* 48 */     SelectItem[] datos = null;
/* 49 */     List<Estadocumplimiento> estados = findByEstado("AC");
/* 50 */     if (!estados.isEmpty()) {
/* 51 */       datos = new SelectItem[estados.size()];
/* 52 */       int i = 0;
/* 53 */       for (Estadocumplimiento estado : estados) {
/* 54 */         datos[i++] = new SelectItem(estado.getIdestadocumplimiento(), estado.getNombreestadocumplimiento());
/*    */       }
/*    */     } 
/*    */     
/* 58 */     return datos;
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Logica\EstadocumplimientoFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */