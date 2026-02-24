/*    */ package BS.Sri.Logica;
/*    */ 
/*    */ import BS.Sri.Entidades.Tipotransaccionsri;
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
/*    */ public class TipotransaccionsriFacade
/*    */   extends AbstractFacade<Tipotransaccionsri>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 28 */     return this.em;
/*    */   }
/*    */   
/*    */   public TipotransaccionsriFacade() {
/* 32 */     super(Tipotransaccionsri.class);
/*    */   }
/*    */   
/*    */   public List<Tipotransaccionsri> findbyEstado(String estado) {
/* 36 */     Query query = this.em.createNamedQuery("Tipotransaccionsri.findByEstadotipotransaccionsri");
/* 37 */     query.setParameter("estadotipotransaccionsri", estado);
/* 38 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public Tipotransaccionsri findbyNombre(String nombre) {
/*    */     try {
/* 43 */       Query query = this.em.createNamedQuery("Tipotransaccionsri.findByDescripciontransaccionsri");
/* 44 */       query.setParameter("descripciontransaccionsri", nombre);
/* 45 */       return (Tipotransaccionsri)query.getSingleResult();
/*    */     }
/* 47 */     catch (Exception e) {
/* 48 */       return null;
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public SelectItem[] getComboTipotransaccionSri() {
/* 54 */     SelectItem[] datos = null;
/* 55 */     List<Tipotransaccionsri> tipo = findbyEstado("AC");
/* 56 */     if (!tipo.isEmpty()) {
/* 57 */       datos = new SelectItem[tipo.size()];
/* 58 */       int i = 0;
/* 59 */       for (Tipotransaccionsri tipos : tipo) {
/* 60 */         datos[i++] = new SelectItem(tipos.getIdtipotransaccionsri(), tipos.getDescripciontransaccionsri());
/*    */       }
/*    */     } 
/*    */     
/* 64 */     return datos;
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Sri\Logica\TipotransaccionsriFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */