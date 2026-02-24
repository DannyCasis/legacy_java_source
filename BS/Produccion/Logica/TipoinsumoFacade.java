/*    */ package BS.Produccion.Logica;
/*    */ 
/*    */ import BS.General.Utilidades;
/*    */ import BS.Produccion.Entidades.Tipoinsumo;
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
/*    */ public class TipoinsumoFacade
/*    */   extends AbstractFacade<Tipoinsumo>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 30 */     return this.em;
/*    */   }
/*    */   
/*    */   public TipoinsumoFacade() {
/* 34 */     super(Tipoinsumo.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Tipoinsumo> findbyEstado(String estado) {
/* 39 */     Query query = this.em.createNamedQuery("Tipoinsumo.findByEstadotipoinsumo");
/* 40 */     query.setParameter("estadotipoinsumo", estado);
/* 41 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public SelectItem[] comboTipoInsumo() {
/* 45 */     SelectItem[] datos = null;
/* 46 */     List<Tipoinsumo> tipos = findbyEstado("AC");
/* 47 */     if (!tipos.isEmpty()) {
/* 48 */       int i = 0;
/* 49 */       datos = new SelectItem[tipos.size()];
/* 50 */       for (Tipoinsumo tipo : tipos) {
/* 51 */         datos[i++] = new SelectItem(tipo.getIdtipoinsumo(), tipo.getDescripciontipoinsumo());
/*    */       }
/*    */     } 
/* 54 */     tipos = null;
/* 55 */     return datos;
/*    */   }
/*    */   
/*    */   public Tipoinsumo findbyNombre(String ti) {
/* 59 */     Tipoinsumo tipo = null;
/*    */     try {
/* 61 */       Query querySol = this.em.createNamedQuery("Tipoinsumo.findByDescripciontipoinsumo");
/* 62 */       querySol.setParameter("descripciontipoinsumo", ti);
/* 63 */       tipo = (Tipoinsumo)querySol.getSingleResult();
/* 64 */       Utilidades.Mensaje(FacesMessage.SEVERITY_ERROR, "Error!!", "Tipo duplicado");
/* 65 */     } catch (Exception e) {
/* 66 */       return null;
/*    */     } 
/* 68 */     return tipo;
/*    */   }
/*    */ 
/*    */   
/*    */   public Tipoinsumo findbyIdI(Long id) {
/* 73 */     Query query = this.em.createNamedQuery("Tipoinsumo.findByIdtipoinsumo");
/* 74 */     query.setParameter("idtipoinsumo", id);
/* 75 */     return (Tipoinsumo)query.getSingleResult();
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Tipoinsumo> findAll() {
/* 80 */     Query query = this.em.createNamedQuery("Tipoinsumo.findAll");
/* 81 */     return query.getResultList();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\TipoinsumoFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */