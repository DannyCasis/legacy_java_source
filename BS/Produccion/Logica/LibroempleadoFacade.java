/*    */ package BS.Produccion.Logica;
/*    */ 
/*    */ import BS.Produccion.Entidades.Libroempleado;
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
/*    */ public class LibroempleadoFacade
/*    */   extends AbstractFacade<Libroempleado>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 27 */     return this.em;
/*    */   }
/*    */   
/*    */   public LibroempleadoFacade() {
/* 31 */     super(Libroempleado.class);
/*    */   }
/*    */   
/*    */   public List<Libroempleado> findByLibro(Integer idlibrocampo) {
/* 35 */     Query query = this.em.createNamedQuery("Libroempleado.findByLibro");
/* 36 */     query.setParameter("idlibrocampo", idlibrocampo);
/* 37 */     return query.getResultList();
/*    */   }
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */   
/*    */   public List<Libroempleado> findByEmpleado(Integer idempleado) {
/* 48 */     Query query = this.em.createNamedQuery("Libroempleado.findByEmpleado");
/* 49 */     query.setParameter("idempleado", idempleado);
/* 50 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public Libroempleado findByLibroEmpleado(Integer idlibrocampo, Integer idempleado) {
/*    */     try {
/* 55 */       Query query = this.em.createNamedQuery("Libroempleado.findByLibroEmpleado");
/* 56 */       query.setParameter("idlibrocampo", idlibrocampo);
/* 57 */       query.setParameter("idempleado", idempleado);
/* 58 */       return (Libroempleado)query.getSingleResult();
/* 59 */     } catch (Exception e) {
/* 60 */       return null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public List<Libroempleado> findAbiertosByEmpleado(Integer idempleado) {
/* 65 */     Query query = this.em.createNamedQuery("Libroempleado.findAbiertosByEmpleado");
/* 66 */     query.setParameter("idempleado", idempleado);
/* 67 */     return query.getResultList();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\LibroempleadoFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */