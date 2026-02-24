/*    */ package BS.Seguridad.Logica;
/*    */ 
/*    */ import BS.Seguridad.Entidades.Sistema;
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
/*    */ public class SistemaFacade
/*    */   extends AbstractFacade<Sistema>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 28 */     return this.em;
/*    */   }
/*    */   
/*    */   public SistemaFacade() {
/* 32 */     super(Sistema.class);
/*    */   }
/*    */   
/*    */   public List<Sistema> findbyEstado(boolean estado) {
/* 36 */     Query query = this.em.createNamedQuery("Sistema.findByEstado");
/* 37 */     query.setParameter("estado", Boolean.valueOf(estado));
/* 38 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public SelectItem[] comboSistema() {
/* 42 */     SelectItem[] datos = null;
/* 43 */     List<Sistema> sistemas = findbyEstado(true);
/* 44 */     if (!sistemas.isEmpty()) {
/* 45 */       int i = 0;
/* 46 */       datos = new SelectItem[sistemas.size()];
/* 47 */       for (Sistema sistema : sistemas) {
/* 48 */         datos[i++] = new SelectItem(sistema.getId(), sistema.getNombre());
/*    */       }
/*    */     } 
/* 51 */     sistemas = null;
/* 52 */     return datos;
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Seguridad\Logica\SistemaFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */