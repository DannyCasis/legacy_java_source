/*    */ package BS.Produccion.Logica;
/*    */ 
/*    */ import BS.Produccion.Entidades.Empleadoestacion;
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
/*    */ 
/*    */ @Stateless
/*    */ public class EmpleadoestacionFacade
/*    */   extends AbstractFacade<Empleadoestacion>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 28 */     return this.em;
/*    */   }
/*    */   
/*    */   public EmpleadoestacionFacade() {
/* 32 */     super(Empleadoestacion.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Empleadoestacion> findAll() {
/* 37 */     Query query = this.em.createNamedQuery("Empleadoestacion.findAll");
/* 38 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Empleadoestacion> findByEmpleado(int idempleado) {
/* 42 */     Query query = this.em.createNamedQuery("Empleadoestacion.findByEmpleado");
/* 43 */     query.setParameter("idempleado", Integer.valueOf(idempleado));
/* 44 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Empleadoestacion> findByEstacion(int idestacion) {
/* 48 */     Query query = this.em.createNamedQuery("Empleadoestacion.findByEstacion");
/* 49 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 50 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Empleadoestacion> findByEmpleadoEstacion(int idempleado, int idestacion) {
/* 54 */     Query query = this.em.createNamedQuery("Empleadoestacion.findByEmpleadoEstacion");
/* 55 */     query.setParameter("idempleado", Integer.valueOf(idempleado));
/* 56 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 57 */     return query.getResultList();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\EmpleadoestacionFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */