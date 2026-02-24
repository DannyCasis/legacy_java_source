/*    */ package BS.Produccion.Logica;
/*    */ 
/*    */ import BS.Produccion.Entidades.Parareportes;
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
/*    */ public class ParareportesFacade
/*    */   extends AbstractFacade<Parareportes>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 28 */     return this.em;
/*    */   }
/*    */   
/*    */   public ParareportesFacade() {
/* 32 */     super(Parareportes.class);
/*    */   }
/*    */   
/*    */   public List<Parareportes> findbyEstado(String estado) {
/* 36 */     Query query = this.em.createNamedQuery("Parareportes.findByEstadoreporte");
/* 37 */     query.setParameter("estadoparareporte", estado);
/* 38 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public SelectItem[] getComboParareportes() {
/* 42 */     SelectItem[] datos = null;
/* 43 */     List<Parareportes> parareportes = findbyEstado("AC");
/* 44 */     if (!parareportes.isEmpty()) {
/* 45 */       datos = new SelectItem[parareportes.size()];
/* 46 */       int i = 0;
/* 47 */       for (Parareportes parareporte : parareportes) {
/* 48 */         datos[i++] = new SelectItem(parareporte.getIdreporte(), parareporte.getNombrereportes());
/*    */       }
/*    */     } 
/* 51 */     return datos;
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\ParareportesFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */