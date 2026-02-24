/*    */ package BS.Produccion.Logica;
/*    */ 
/*    */ import BS.Produccion.Entidades.Insumo;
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
/*    */ 
/*    */ 
/*    */ 
/*    */ @Stateless
/*    */ public class InsumoFacade
/*    */   extends AbstractFacade<Insumo>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 31 */     return this.em;
/*    */   }
/*    */   
/*    */   public InsumoFacade() {
/* 35 */     super(Insumo.class);
/*    */   }
/*    */   
/*    */   public List<Insumo> findbyEstado(String estado) {
/* 39 */     Query query = this.em.createNamedQuery("Insumo.findByEstadoinsumo");
/* 40 */     query.setParameter("estadoinsumo", estado);
/* 41 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public SelectItem[] comboInsumo() {
/* 45 */     SelectItem[] datos = null;
/* 46 */     List<Insumo> insumos = findbyEstado("AC");
/* 47 */     if (!insumos.isEmpty()) {
/* 48 */       int i = 0;
/* 49 */       datos = new SelectItem[insumos.size()];
/* 50 */       for (Insumo insumo : insumos) {
/* 51 */         datos[i++] = new SelectItem(insumo.getIdinsumo(), insumo.getDescripcioninsumo());
/*    */       }
/*    */     } 
/* 54 */     return datos;
/*    */   }
/*    */   public Insumo findbyNombre(String i) {
/* 57 */     Insumo insumo = null;
/*    */     try {
/* 59 */       Query querySol = this.em.createNamedQuery("Insumo.findByDescripcioninsumo");
/* 60 */       querySol.setParameter("descripcioninsumo", i);
/* 61 */       insumo = (Insumo)querySol.getSingleResult();
/*    */     }
/* 63 */     catch (Exception e) {
/* 64 */       return null;
/*    */     } 
/* 66 */     return insumo;
/*    */   }
/*    */   
/*    */   public Insumo findbyNombreEstacion(String i, Integer idestacion) {
/* 70 */     Insumo insumo = null;
/*    */     try {
/* 72 */       Query querySol = this.em.createNamedQuery("Insumo.findByDescripcioninsumoEstacion");
/* 73 */       querySol.setParameter("descripcioninsumo", i);
/* 74 */       querySol.setParameter("idestacion", idestacion);
/* 75 */       List<Insumo> insumos = querySol.getResultList();
/* 76 */       if (insumos != null && insumos.size() == 1) {
/* 77 */         insumo = insumos.get(0);
/*    */       }
/* 79 */     } catch (Exception e) {
/* 80 */       return null;
/*    */     } 
/* 82 */     return insumo;
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Insumo> findAll() {
/* 87 */     Query query = this.em.createNamedQuery("Insumo.findAll");
/* 88 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Insumo> findbyIdEstacion(int idestacion) {
/* 92 */     Query query = this.em.createNamedQuery("Insumo.findByIdEstacion");
/* 93 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 94 */     return query.getResultList();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\InsumoFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */