/*    */ package BS.Bpmn.Logica;
/*    */ 
/*    */ import BS.Bpmn.Entidades.Institucion;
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
/*    */ public class InstitucionFacade
/*    */   extends AbstractFacade<Institucion>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 28 */     return this.em;
/*    */   }
/*    */   
/*    */   public InstitucionFacade() {
/* 32 */     super(Institucion.class);
/*    */   }
/*    */   
/*    */   public List<Institucion> findbyEstado(String estado) {
/* 36 */     Query query = this.em.createNamedQuery("Institucion.findByEstado");
/* 37 */     query.setParameter("estado", estado);
/* 38 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public SelectItem[] getComboInstitucion() {
/* 42 */     SelectItem[] datos = null;
/* 43 */     List<Institucion> instituciones = findbyEstado("AC");
/* 44 */     if (!instituciones.isEmpty()) {
/* 45 */       datos = new SelectItem[instituciones.size()];
/* 46 */       int i = 0;
/* 47 */       for (Institucion institucion : instituciones) {
/* 48 */         datos[i++] = new SelectItem(institucion.getIdinstitucion(), institucion.getNombreinstitucion());
/*    */       }
/*    */     } 
/*    */     
/* 52 */     instituciones = null;
/* 53 */     return datos;
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Logica\InstitucionFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */