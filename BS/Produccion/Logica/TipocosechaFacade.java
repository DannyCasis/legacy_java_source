/*    */ package BS.Produccion.Logica;
/*    */ 
/*    */ import BS.Produccion.Entidades.Tipocosecha;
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
/*    */ public class TipocosechaFacade
/*    */   extends AbstractFacade<Tipocosecha>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 28 */     return this.em;
/*    */   }
/*    */   
/*    */   public TipocosechaFacade() {
/* 32 */     super(Tipocosecha.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Tipocosecha> findAll() {
/* 37 */     Query query = this.em.createNamedQuery("Tipocosecha.findAll");
/* 38 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Tipocosecha> findbyEstado(String estado) {
/* 42 */     Query query = this.em.createNamedQuery("Tipocosecha.findByEstado");
/* 43 */     query.setParameter("estado", estado);
/* 44 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public Tipocosecha findByDescripcion(String descripcion) {
/* 48 */     Tipocosecha tipocosecha = null;
/*    */     try {
/* 50 */       Query querySol = this.em.createNamedQuery("Tipocosecha.findByDescripcion");
/* 51 */       querySol.setParameter("descripcion", descripcion);
/* 52 */       tipocosecha = (Tipocosecha)querySol.getSingleResult();
/* 53 */     } catch (Exception e) {
/* 54 */       return null;
/*    */     } 
/* 56 */     return tipocosecha;
/*    */   }
/*    */   
/*    */   public SelectItem[] comboTiposCosecha() {
/* 60 */     SelectItem[] datos = null;
/* 61 */     List<Tipocosecha> tiposCosecha = findbyEstado("AC");
/* 62 */     if (!tiposCosecha.isEmpty()) {
/* 63 */       int i = 0;
/* 64 */       datos = new SelectItem[tiposCosecha.size()];
/* 65 */       for (Tipocosecha tipo : tiposCosecha) {
/* 66 */         datos[i++] = new SelectItem(tipo.getIdtipocosecha(), tipo.getDescripcion());
/*    */       }
/*    */     } 
/* 69 */     return datos;
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\TipocosechaFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */