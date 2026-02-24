/*    */ package BS.Servicios.Logica;
/*    */ 
/*    */ import BS.Servicios.Entidades.Usuariosri;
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
/*    */ public class UsuariosriFacade
/*    */   extends AbstractFacade<Usuariosri>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 27 */     return this.em;
/*    */   }
/*    */   
/*    */   public UsuariosriFacade() {
/* 31 */     super(Usuariosri.class);
/*    */   }
/*    */   
/*    */   public Usuariosri findByNombreUsuario(String nombre) {
/*    */     try {
/* 36 */       Query query = this.em.createNamedQuery("Usuariosri.findByNombreusuariosri");
/* 37 */       query.setParameter("nombreusuariosri", nombre.toLowerCase());
/* 38 */       return (Usuariosri)query.getSingleResult();
/* 39 */     } catch (Exception ex) {
/* 40 */       return null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public Usuariosri findByUsuarioSerie(Long idusuario, Integer idpuntoemision) {
/*    */     try {
/* 46 */       Query query = this.em.createNamedQuery("Usuariosri.findByUsuarioSerie");
/* 47 */       query.setParameter("idusuario", idusuario);
/* 48 */       query.setParameter("idpuntoemision", idpuntoemision);
/* 49 */       return (Usuariosri)query.getSingleResult();
/* 50 */     } catch (Exception ex) {
/* 51 */       return null;
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Usuariosri> findByIdUsuario(Long idusuario) {
/* 57 */     Query query = this.em.createNamedQuery("Usuariosri.findByIdUsuario");
/* 58 */     query.setParameter("idusuario", idusuario);
/* 59 */     return query.getResultList();
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Usuariosri> findAll() {
/* 64 */     Query query = this.em.createNamedQuery("Usuariosri.findAll");
/* 65 */     return query.getResultList();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Logica\UsuariosriFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */