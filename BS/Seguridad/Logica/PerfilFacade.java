/*    */ package BS.Seguridad.Logica;
/*    */ 
/*    */ import BS.Seguridad.Entidades.Perfil;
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
/*    */ @Stateless
/*    */ public class PerfilFacade
/*    */   extends AbstractFacade<Perfil>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 30 */     return this.em;
/*    */   }
/*    */   
/*    */   public PerfilFacade() {
/* 34 */     super(Perfil.class);
/*    */   }
/*    */   
/*    */   public List<Perfil> findbyEstado(boolean estado) {
/* 38 */     Query query = this.em.createNamedQuery("Perfil.findByEstado");
/* 39 */     query.setParameter("estado", Boolean.valueOf(estado));
/* 40 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public SelectItem[] getComboPerfil() {
/* 44 */     SelectItem[] datosperfil = null;
/* 45 */     List<Perfil> perfiles = findbyEstado(true);
/* 46 */     if (!perfiles.isEmpty()) {
/* 47 */       datosperfil = new SelectItem[perfiles.size()];
/* 48 */       int i = 0;
/* 49 */       for (Perfil perfil : perfiles) {
/* 50 */         datosperfil[i++] = new SelectItem(perfil.getId(), perfil.getNombre());
/*    */       }
/*    */     } 
/*    */     
/* 54 */     perfiles = null;
/* 55 */     return datosperfil;
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Perfil> findAll() {
/* 60 */     Query query = this.em.createNamedQuery("Perfil.findAll");
/* 61 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public Perfil findbyNombreVerif(String nombre) {
/* 65 */     Perfil est = null;
/*    */     try {
/* 67 */       Query querySol = this.em.createNamedQuery("Perfil.findByNombre");
/* 68 */       querySol.setParameter("nombre", nombre);
/* 69 */       est = (Perfil)querySol.getSingleResult();
/* 70 */     } catch (Exception e) {
/*    */       
/* 72 */       return null;
/*    */     } 
/* 74 */     return est;
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Seguridad\Logica\PerfilFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */