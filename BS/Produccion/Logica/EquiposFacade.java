/*    */ package BS.Produccion.Logica;
/*    */ 
/*    */ import BS.Produccion.Entidades.Equipos;
/*    */ import java.util.List;
/*    */ import javax.ejb.Stateless;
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
/*    */ public class EquiposFacade
/*    */   extends AbstractFacade<Equipos>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 27 */     return this.em;
/*    */   }
/*    */   
/*    */   public EquiposFacade() {
/* 31 */     super(Equipos.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Equipos> findAll() {
/* 36 */     Query query = this.em.createNamedQuery("Equipos.findAll");
/* 37 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public Equipos findByNombreEquipo(String nombre) {
/* 41 */     Equipos equipos = null;
/*    */     try {
/* 43 */       Query querySol = this.em.createNamedQuery("Equipos.findByNombre");
/* 44 */       querySol.setParameter("nombre", nombre);
/* 45 */       equipos = (Equipos)querySol.getSingleResult();
/* 46 */     } catch (Exception e) {
/* 47 */       return null;
/*    */     } 
/* 49 */     return equipos;
/*    */   }
/*    */   
/*    */   public Equipos findByNombreTipo(String nombre, String tipo) {
/* 53 */     Equipos equipos = null;
/*    */     try {
/* 55 */       Query querySol = this.em.createNamedQuery("Equipos.findByNombreTipo");
/* 56 */       querySol.setParameter("nombre", nombre);
/* 57 */       querySol.setParameter("tipo", tipo);
/* 58 */       equipos = (Equipos)querySol.getSingleResult();
/* 59 */     } catch (Exception e) {
/* 60 */       return null;
/*    */     } 
/* 62 */     return equipos;
/*    */   }
/*    */   
/*    */   public List<Equipos> findByTipo(String tipo) {
/* 66 */     Query query = this.em.createNamedQuery("Equipos.findByTipo");
/* 67 */     query.setParameter("tipo", tipo);
/* 68 */     return query.getResultList();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\EquiposFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */