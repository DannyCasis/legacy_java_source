/*    */ package BS.Bpmn.Logica;
/*    */ 
/*    */ import BS.Bpmn.Entidades.Unidad;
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
/*    */ public class UnidadFacade
/*    */   extends AbstractFacade<Unidad>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 28 */     return this.em;
/*    */   }
/*    */   
/*    */   public UnidadFacade() {
/* 32 */     super(Unidad.class);
/*    */   }
/*    */   
/*    */   public List<Unidad> findbyEstado(String estado) {
/* 36 */     Query query = this.em.createNamedQuery("Unidad.findByEstado");
/* 37 */     query.setParameter("estado", estado);
/* 38 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public SelectItem[] getComboUnidad() {
/* 42 */     SelectItem[] datosunidad = null;
/* 43 */     List<Unidad> unidades = findbyEstado("AC");
/* 44 */     if (!unidades.isEmpty()) {
/* 45 */       datosunidad = new SelectItem[unidades.size()];
/* 46 */       int i = 0;
/* 47 */       for (Unidad unidad : unidades) {
/* 48 */         datosunidad[i++] = new SelectItem(unidad.getIdunidad(), unidad.getNombreunidad());
/*    */       }
/*    */     } 
/*    */     
/* 52 */     unidades = null;
/* 53 */     return datosunidad;
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Logica\UnidadFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */