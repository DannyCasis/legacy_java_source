/*    */ package BS.Servicios.Logica;
/*    */ 
/*    */ import BS.Servicios.Entidades.Unidadanalisis;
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
/*    */ public class UnidadanalisisFacade
/*    */   extends AbstractFacade<Unidadanalisis>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 28 */     return this.em;
/*    */   }
/*    */   
/*    */   public UnidadanalisisFacade() {
/* 32 */     super(Unidadanalisis.class);
/*    */   }
/*    */   
/*    */   public List<Unidadanalisis> findByEstadoUnidadanalisis(String estado) {
/* 36 */     Query query = this.em.createNamedQuery("Unidadanalisis.findByEstadounidadanalisis");
/* 37 */     query.setParameter("estadounidadanalisis", estado);
/* 38 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public SelectItem[] getComboUnidadanalisis() {
/* 42 */     SelectItem[] datos = null;
/* 43 */     List<Unidadanalisis> unidadanalisises = findByEstadoUnidadanalisis("AC");
/* 44 */     if (!unidadanalisises.isEmpty()) {
/* 45 */       datos = new SelectItem[unidadanalisises.size()];
/* 46 */       int i = 0;
/* 47 */       for (Unidadanalisis unidadanalisis : unidadanalisises) {
/* 48 */         datos[i++] = new SelectItem(unidadanalisis.getIdunidadanilisis(), unidadanalisis.getDescripcionunidadanalisis());
/*    */       }
/*    */     } 
/*    */     
/* 52 */     unidadanalisises = null;
/* 53 */     return datos;
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Logica\UnidadanalisisFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */