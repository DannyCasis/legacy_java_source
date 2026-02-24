/*    */ package BS.Produccion.Logica;
/*    */ 
/*    */ import BS.General.Utilidades;
/*    */ import BS.Produccion.Entidades.Marcainsumo;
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
/*    */ public class MarcainsumoFacade
/*    */   extends AbstractFacade<Marcainsumo>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 30 */     return this.em;
/*    */   }
/*    */   
/*    */   public MarcainsumoFacade() {
/* 34 */     super(Marcainsumo.class);
/*    */   }
/*    */   
/*    */   public List<Marcainsumo> findbyEstado(String estado) {
/* 38 */     Query query = this.em.createNamedQuery("Marcainsumo.findByEstadomarcainsumo");
/* 39 */     query.setParameter("estadomarcainsumo", estado);
/* 40 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public SelectItem[] comboMarcainsumo() {
/* 44 */     SelectItem[] datos = null;
/* 45 */     List<Marcainsumo> ms = findbyEstado("AC");
/* 46 */     if (!ms.isEmpty()) {
/* 47 */       int i = 0;
/* 48 */       datos = new SelectItem[ms.size()];
/* 49 */       for (Marcainsumo m : ms) {
/* 50 */         datos[i++] = new SelectItem(m.getIdmarcainsumo(), m.getDescripcionmarcainsumo());
/*    */       }
/*    */     } 
/* 53 */     ms = null;
/* 54 */     return datos;
/*    */   }
/*    */   
/*    */   public Marcainsumo findbyNombre(String i) {
/* 58 */     Marcainsumo marca = null;
/*    */     try {
/* 60 */       Query querySol = this.em.createNamedQuery("Marcainsumo.findByDescripcionmarcainsumo");
/* 61 */       querySol.setParameter("descripcionmarcainsumo", i);
/* 62 */       marca = (Marcainsumo)querySol.getSingleResult();
/* 63 */       Utilidades.Mensaje(FacesMessage.SEVERITY_ERROR, "Error!!", "Marca duplicada");
/* 64 */     } catch (Exception e) {
/* 65 */       return null;
/*    */     } 
/* 67 */     return marca;
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Marcainsumo> findAll() {
/* 72 */     Query query = this.em.createNamedQuery("Marcainsumo.findAll");
/* 73 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public Marcainsumo findbyIdM(Long id) {
/* 77 */     Query query = this.em.createNamedQuery("Marcainsumo.findByIdmarcainsumo");
/* 78 */     query.setParameter("idmarcainsumo", id);
/* 79 */     return (Marcainsumo)query.getSingleResult();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\MarcainsumoFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */