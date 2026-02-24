/*    */ package BS.Servicios.Logica;
/*    */ 
/*    */ import BS.Servicios.Entidades.Categorialab;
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
/*    */ public class CategorialabFacade
/*    */   extends AbstractFacade<Categorialab>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 28 */     return this.em;
/*    */   }
/*    */   
/*    */   public CategorialabFacade() {
/* 32 */     super(Categorialab.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Categorialab> findAll() {
/* 37 */     Query query = this.em.createNamedQuery("Categorialab.findAll");
/* 38 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public SelectItem[] getComboCategorialab(Integer idlaboratorio) {
/* 42 */     SelectItem[] datos = null;
/* 43 */     List<Categorialab> cats = findbyEstadoLab(Boolean.valueOf(true), idlaboratorio);
/* 44 */     if (!cats.isEmpty()) {
/* 45 */       datos = new SelectItem[cats.size()];
/* 46 */       int i = 0;
/* 47 */       for (Categorialab c : cats) {
/* 48 */         datos[i++] = new SelectItem(c.getIdcategorialab(), c.getNombre());
/*    */       }
/*    */     } 
/* 51 */     cats = null;
/* 52 */     return datos;
/*    */   }
/*    */   
/*    */   public List<Categorialab> findbyEstado(Boolean estado) {
/* 56 */     Query query = this.em.createNamedQuery("Categorialab.findByEstado");
/* 57 */     query.setParameter("estado", estado);
/* 58 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Categorialab> findbyEstadoLab(Boolean estado, Integer idlaboratorio) {
/* 62 */     Query query = this.em.createNamedQuery("Categorialab.findbyEstadoLab");
/* 63 */     query.setParameter("estado", estado);
/* 64 */     query.setParameter("idlaboratorio", idlaboratorio);
/* 65 */     return query.getResultList();
/*    */   }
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
/*    */   public Categorialab findbyNombreLab(String nombre, Integer idlaboratorio) {
/* 81 */     Categorialab cat = null;
/*    */     try {
/* 83 */       Query query = this.em.createNamedQuery("Categorialab.findbyNombreLab");
/* 84 */       query.setParameter("nombre", nombre);
/* 85 */       query.setParameter("idlaboratorio", idlaboratorio);
/* 86 */       cat = (Categorialab)query.getSingleResult();
/* 87 */     } catch (Exception e) {
/* 88 */       return null;
/*    */     } 
/* 90 */     return cat;
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Logica\CategorialabFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */