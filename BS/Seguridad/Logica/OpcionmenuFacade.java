/*    */ package BS.Seguridad.Logica;
/*    */ 
/*    */ import BS.Seguridad.Entidades.Opcionmenu;
/*    */ import java.util.List;
/*    */ import javax.ejb.Stateless;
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
/*    */ public class OpcionmenuFacade
/*    */   extends AbstractFacade<Opcionmenu>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 27 */     return this.em;
/*    */   }
/*    */   
/*    */   public OpcionmenuFacade() {
/* 31 */     super(Opcionmenu.class);
/*    */   }
/*    */   
/*    */   public List<Opcionmenu> findByNivelEstado(Integer nivel, Boolean estado) {
/* 35 */     Query query = this.em.createNamedQuery("Opcionmenu.findByNivelEstado");
/* 36 */     query.setParameter("nivel", nivel);
/* 37 */     query.setParameter("estado", estado);
/* 38 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Opcionmenu> findByNivel(Integer nivel) {
/* 42 */     Query query = this.em.createNamedQuery("Opcionmenu.findByNivel");
/* 43 */     query.setParameter("nivel", nivel);
/* 44 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Opcionmenu> findByIdpadre(Integer idpadre) {
/* 48 */     Query query = this.em.createNamedQuery("Opcionmenu.findByIdpadre");
/* 49 */     query.setParameter("idpadre", idpadre);
/* 50 */     return query.getResultList();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Seguridad\Logica\OpcionmenuFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */