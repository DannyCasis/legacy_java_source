/*    */ package BS.Sri.Logica;
/*    */ 
/*    */ import BS.Sri.Entidades.Formasidentificacionsri;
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
/*    */ public class FormasidentificacionsriFacade
/*    */   extends AbstractFacade<Formasidentificacionsri>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 28 */     return this.em;
/*    */   }
/*    */   
/*    */   public FormasidentificacionsriFacade() {
/* 32 */     super(Formasidentificacionsri.class);
/*    */   }
/*    */   
/*    */   public List<Formasidentificacionsri> findbyEstado(String estado) {
/* 36 */     Query query = this.em.createNamedQuery("Formasidentificacionsri.findByEstadoformasidsri");
/* 37 */     query.setParameter("estadoformasidsri", estado);
/* 38 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public Formasidentificacionsri findbyNombre(String nombre) {
/*    */     try {
/* 43 */       Query query = this.em.createNamedQuery("Formasidentificacionsri.findByDescripcionformasidsri");
/* 44 */       query.setParameter("descripcionformasidsri", nombre);
/* 45 */       return (Formasidentificacionsri)query.getSingleResult();
/*    */     }
/* 47 */     catch (Exception e) {
/* 48 */       return null;
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public Formasidentificacionsri findbyCodigoTipo(String codigo, Integer tipo) {
/*    */     try {
/* 55 */       Query query = this.em.createNamedQuery("Formasidentificacionsri.findByCodigoTipoformasidsri");
/* 56 */       query.setParameter("codigoformasidsri", codigo);
/* 57 */       return (Formasidentificacionsri)query.getSingleResult();
/*    */     }
/* 59 */     catch (Exception e) {
/* 60 */       return null;
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public SelectItem[] getComboFormasIdentificacionSri() {
/* 66 */     SelectItem[] datos = null;
/* 67 */     List<Formasidentificacionsri> forma = findbyEstado("AC");
/* 68 */     if (!forma.isEmpty()) {
/* 69 */       datos = new SelectItem[forma.size()];
/* 70 */       int i = 0;
/* 71 */       for (Formasidentificacionsri formas : forma) {
/* 72 */         datos[i++] = new SelectItem(formas.getIdformasidsri(), formas.getDescripcionformasidsri());
/*    */       }
/*    */     } 
/*    */     
/* 76 */     forma = null;
/* 77 */     return datos;
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Sri\Logica\FormasidentificacionsriFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */