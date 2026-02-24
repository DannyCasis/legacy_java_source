/*    */ package BS.Produccion.Logica;
/*    */ 
/*    */ import BS.General.Utilidades;
/*    */ import BS.Produccion.Entidades.Envaseinsumo;
/*    */ import java.util.List;
/*    */ import javax.ejb.Stateless;
/*    */ import javax.faces.application.FacesMessage;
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
/*    */ public class EnvaseinsumoFacade
/*    */   extends AbstractFacade<Envaseinsumo>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 30 */     return this.em;
/*    */   }
/*    */   
/*    */   public List<Envaseinsumo> findbyEstado(String estado) {
/* 34 */     Query query = this.em.createNamedQuery("Envaseinsumo.findByEstadoenvaseinsumo");
/* 35 */     query.setParameter("estadoenvaseinsumo", estado);
/* 36 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public Envaseinsumo findbyNombre(String nombre) {
/* 40 */     Envaseinsumo env = null;
/*    */     try {
/* 42 */       Query query = this.em.createNamedQuery("Envaseinsumo.findByDescripcionenvaseinsumo");
/* 43 */       query.setParameter("descripcionenvaseinsumo", nombre);
/* 44 */       env = (Envaseinsumo)query.getSingleResult();
/* 45 */       Utilidades.Mensaje(FacesMessage.SEVERITY_ERROR, "Error!!", "Envase duplicado");
/*    */     }
/* 47 */     catch (Exception e) {
/* 48 */       return null;
/*    */     } 
/* 50 */     return env;
/*    */   }
/*    */   
/*    */   public SelectItem[] getComboEnvaseinsumo() {
/* 54 */     SelectItem[] datos = null;
/* 55 */     List<Envaseinsumo> envases = findbyEstado("AC");
/* 56 */     if (!envases.isEmpty()) {
/* 57 */       datos = new SelectItem[envases.size()];
/* 58 */       int i = 0;
/* 59 */       for (Envaseinsumo envase : envases) {
/* 60 */         datos[i++] = new SelectItem(envase.getIdenvaseinsumo(), envase.getDescripcionenvaseinsumo());
/*    */       }
/*    */     } 
/*    */     
/* 64 */     envases = null;
/* 65 */     return datos;
/*    */   }
/*    */   
/*    */   public Envaseinsumo findbyIdEn(Long id) {
/* 69 */     Query query = this.em.createNamedQuery("Envaseinsumo.findByIdenvaseinsumo");
/* 70 */     query.setParameter("idenvaseinsumo", id);
/* 71 */     return (Envaseinsumo)query.getSingleResult();
/*    */   }
/*    */   
/*    */   public EnvaseinsumoFacade() {
/* 75 */     super(Envaseinsumo.class);
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\EnvaseinsumoFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */