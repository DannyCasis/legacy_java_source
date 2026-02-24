/*    */ package BS.Produccion.Logica;
/*    */ 
/*    */ import BS.Produccion.Entidades.Parametros;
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
/*    */ public class ParametrosFacade
/*    */   extends AbstractFacade<Parametros>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 28 */     return this.em;
/*    */   }
/*    */   
/*    */   public ParametrosFacade() {
/* 32 */     super(Parametros.class);
/*    */   }
/*    */   
/*    */   public List<Parametros> findbyEstado(String estado) {
/* 36 */     Query query = this.em.createNamedQuery("Parametros.findByEstadoparametro");
/* 37 */     query.setParameter("estadoparametro", estado);
/* 38 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public Parametros findbyNombre(String nombre) {
/*    */     try {
/* 43 */       Query query = this.em.createNamedQuery("Parametros.findByDescripcionparametro");
/* 44 */       query.setParameter("descripcionparametro", nombre);
/* 45 */       return (Parametros)query.getSingleResult();
/* 46 */     } catch (Exception ex) {
/* 47 */       ex.printStackTrace();
/* 48 */       return null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public SelectItem[] getComboParametros() {
/* 53 */     SelectItem[] datos = null;
/* 54 */     List<Parametros> parametros = findbyEstado("AC");
/* 55 */     if (!parametros.isEmpty()) {
/* 56 */       datos = new SelectItem[parametros.size()];
/* 57 */       int i = 0;
/* 58 */       for (Parametros parametro : parametros) {
/* 59 */         datos[i++] = new SelectItem(parametro.getIdparametro(), parametro.getDescripcionparametro());
/*    */       }
/*    */     } 
/* 62 */     return datos;
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\ParametrosFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */