/*    */ package BS.Costos.Logica;
/*    */ 
/*    */ import BS.Costos.Entidades.Tipootros;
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
/*    */ public class TipootrosFacade
/*    */   extends AbstractFacade<Tipootros>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 28 */     return this.em;
/*    */   }
/*    */   
/*    */   public TipootrosFacade() {
/* 32 */     super(Tipootros.class);
/*    */   }
/*    */   
/*    */   public SelectItem[] getComboTipoOtros() {
/* 36 */     SelectItem[] datos = null;
/* 37 */     List<Tipootros> tipootros = findAll();
/* 38 */     if (!tipootros.isEmpty()) {
/* 39 */       datos = new SelectItem[tipootros.size()];
/* 40 */       int i = 0;
/* 41 */       for (Tipootros tipootro : tipootros) {
/* 42 */         datos[i++] = new SelectItem(tipootro.getIdtipootros(), tipootro.getNombreotros());
/*    */       }
/*    */     } 
/*    */     
/* 46 */     tipootros = null;
/* 47 */     return datos;
/*    */   }
/*    */   
/*    */   public Tipootros findbyIdOtros(Long id) {
/* 51 */     Query query = this.em.createNamedQuery("Tipootros.findByIdtipootros");
/* 52 */     query.setParameter("idtipootros", id);
/* 53 */     return (Tipootros)query.getSingleResult();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Costos\Logica\TipootrosFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */