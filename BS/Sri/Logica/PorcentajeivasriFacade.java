/*    */ package BS.Sri.Logica;
/*    */ 
/*    */ import BS.Sri.Entidades.Porcentajeivasri;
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
/*    */ public class PorcentajeivasriFacade
/*    */   extends AbstractFacade<Porcentajeivasri>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 28 */     return this.em;
/*    */   }
/*    */   
/*    */   public PorcentajeivasriFacade() {
/* 32 */     super(Porcentajeivasri.class);
/*    */   }
/*    */   
/*    */   public List<Porcentajeivasri> findbyEstado(String estado) {
/* 36 */     Query query = this.em.createNamedQuery("Porcentajeivasri.findByEstadoporcentajeiva");
/* 37 */     query.setParameter("estadoporcentajesiva", estado);
/* 38 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public Porcentajeivasri findbyCodigoPorcentajeIvaSri(Integer codigo) {
/*    */     try {
/* 43 */       Query query = this.em.createNamedQuery("Porcentajeivasri.findByCodigoporcentajeivasri");
/* 44 */       query.setParameter("codigoporcentajeivasri", codigo);
/* 45 */       return (Porcentajeivasri)query.getSingleResult();
/*    */     }
/* 47 */     catch (Exception e) {
/* 48 */       return null;
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public SelectItem[] getComboPorcentajeIvaSri() {
/* 54 */     SelectItem[] datos = null;
/* 55 */     List<Porcentajeivasri> porcentaje = findbyEstado("AC");
/* 56 */     if (!porcentaje.isEmpty()) {
/* 57 */       datos = new SelectItem[porcentaje.size()];
/* 58 */       int i = 0;
/* 59 */       for (Porcentajeivasri porcentajes : porcentaje) {
/* 60 */         datos[i++] = new SelectItem(porcentajes.getIdporcentajeivasri(), porcentajes.getValorporcentajeiva().toString());
/*    */       }
/*    */     } 
/*    */     
/* 64 */     return datos;
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Sri\Logica\PorcentajeivasriFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */