/*    */ package BS.Bpmn.Logica;
/*    */ 
/*    */ import BS.Bpmn.Entidades.Unidadesadministrativas;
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
/*    */ public class UnidadesadministrativasFacade
/*    */   extends AbstractFacade<Unidadesadministrativas>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 28 */     return this.em;
/*    */   }
/*    */   
/*    */   public UnidadesadministrativasFacade() {
/* 32 */     super(Unidadesadministrativas.class);
/*    */   }
/*    */   
/*    */   public List<Unidadesadministrativas> findbyEstado(String estado) {
/* 36 */     Query query = this.em.createNamedQuery("Unidadesadministrativas.findByEstado");
/* 37 */     query.setParameter("estado", estado);
/* 38 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public SelectItem[] getComboUnidadesadministrativas() {
/* 42 */     SelectItem[] datos = null;
/* 43 */     List<Unidadesadministrativas> unidadesadministrativas = findbyEstado("AC");
/* 44 */     if (!unidadesadministrativas.isEmpty()) {
/* 45 */       datos = new SelectItem[unidadesadministrativas.size()];
/* 46 */       int i = 0;
/* 47 */       for (Unidadesadministrativas unidadesadministrativa : unidadesadministrativas) {
/* 48 */         datos[i++] = new SelectItem(unidadesadministrativa.getIdunidadesadministrativas(), unidadesadministrativa.getNombredireccion());
/*    */       }
/*    */     } 
/*    */     
/* 52 */     unidadesadministrativas = null;
/* 53 */     return datos;
/*    */   }
/*    */   
/*    */   public Unidadesadministrativas findbyIdUnidadAd(Long id) {
/* 57 */     Query query = this.em.createNamedQuery("Unidadesadministrativas.findByIdunidadesadministrativas");
/* 58 */     query.setParameter("idunidadesadministrativas", id);
/* 59 */     return (Unidadesadministrativas)query.getSingleResult();
/*    */   }
/*    */ 
/*    */ 
/*    */   
/*    */   public List<Unidadesadministrativas> findbyIdEstacion(int idestacion) {
/* 65 */     Query query = this.em.createNamedQuery("Unidadesadministrativas.findByIdestacion");
/* 66 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 67 */     return query.getResultList();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Logica\UnidadesadministrativasFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */