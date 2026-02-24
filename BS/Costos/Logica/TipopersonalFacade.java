/*    */ package BS.Costos.Logica;
/*    */ 
/*    */ import BS.Costos.Entidades.Tipopersonal;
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
/*    */ public class TipopersonalFacade
/*    */   extends AbstractFacade<Tipopersonal>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 28 */     return this.em;
/*    */   }
/*    */   
/*    */   public TipopersonalFacade() {
/* 32 */     super(Tipopersonal.class);
/*    */   }
/*    */   
/*    */   public SelectItem[] getComboTipoPersonal() {
/* 36 */     SelectItem[] datos = null;
/* 37 */     List<Tipopersonal> tipopersonales = findAll();
/* 38 */     if (!tipopersonales.isEmpty()) {
/* 39 */       datos = new SelectItem[tipopersonales.size()];
/* 40 */       int i = 0;
/* 41 */       for (Tipopersonal tipopersonal : tipopersonales) {
/* 42 */         datos[i++] = new SelectItem(tipopersonal.getIdtipopersonal(), tipopersonal.getNombretipo());
/*    */       }
/*    */     } 
/*    */     
/* 46 */     tipopersonales = null;
/* 47 */     return datos;
/*    */   }
/*    */   
/*    */   public Tipopersonal findbyIdPersonal(Long id) {
/* 51 */     Query query = this.em.createNamedQuery("Tipopersonal.findByIdtipopersonal");
/* 52 */     query.setParameter("idtipopersonal", id);
/* 53 */     return (Tipopersonal)query.getSingleResult();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Costos\Logica\TipopersonalFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */