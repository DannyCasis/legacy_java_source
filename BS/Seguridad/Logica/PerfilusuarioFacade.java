/*    */ package BS.Seguridad.Logica;
/*    */ 
/*    */ import BS.Seguridad.Entidades.Perfilusuario;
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
/*    */ public class PerfilusuarioFacade
/*    */   extends AbstractFacade<Perfilusuario>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 27 */     return this.em;
/*    */   }
/*    */   
/*    */   public PerfilusuarioFacade() {
/* 31 */     super(Perfilusuario.class);
/*    */   }
/*    */   
/*    */   public List<Perfilusuario> findByEstacion(int ideestacion) {
/*    */     try {
/* 36 */       Query query = this.em.createNamedQuery("Perfilusuario.findAllEstacion");
/* 37 */       query.setParameter("ideestacion", Integer.valueOf(ideestacion));
/* 38 */       return query.getResultList();
/* 39 */     } catch (Exception e) {
/* 40 */       return null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public List<Perfilusuario> findByUsuario(int idusuario) {
/*    */     try {
/* 46 */       Query query = this.em.createNamedQuery("Perfilusuario.findByUsuario");
/* 47 */       query.setParameter("idusuario", Integer.valueOf(idusuario));
/* 48 */       return query.getResultList();
/* 49 */     } catch (Exception e) {
/* 50 */       return null;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Seguridad\Logica\PerfilusuarioFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */