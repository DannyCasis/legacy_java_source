/*    */ package BS.Servicios.Logica;
/*    */ 
/*    */ import BS.Servicios.Entidades.Tipodocumento;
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
/*    */ public class TipodocumentoFacade
/*    */   extends AbstractFacade<Tipodocumento>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 28 */     return this.em;
/*    */   }
/*    */   
/*    */   public TipodocumentoFacade() {
/* 32 */     super(Tipodocumento.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Tipodocumento> findAll() {
/* 37 */     Query query = this.em.createNamedQuery("Tipodocumento.findAll");
/* 38 */     return query.getResultList();
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Tipodocumento> findByEstadotipofactura(String estado) {
/* 43 */     Query query = this.em.createNamedQuery("Tipodocumento.findByEstadotipofactura");
/* 44 */     query.setParameter("estadotipofactura", estado);
/* 45 */     return query.getResultList();
/*    */   }
/*    */ 
/*    */   
/*    */   public SelectItem[] getComboTipodocumento() {
/* 50 */     SelectItem[] datos = null;
/* 51 */     List<Tipodocumento> tipos = findByEstadotipofactura("AC");
/* 52 */     if (!tipos.isEmpty()) {
/* 53 */       datos = new SelectItem[tipos.size()];
/* 54 */       int i = 0;
/* 55 */       for (Tipodocumento tipo : tipos) {
/* 56 */         datos[i++] = new SelectItem(tipo.getIdtipofactura(), tipo.getNombreTipo());
/*    */       }
/*    */     } 
/*    */     
/* 60 */     tipos = null;
/* 61 */     return datos;
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Logica\TipodocumentoFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */