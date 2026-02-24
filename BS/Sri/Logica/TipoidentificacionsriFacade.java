/*    */ package BS.Sri.Logica;
/*    */ 
/*    */ import BS.Sri.Entidades.Tipoidentificacionsri;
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
/*    */ public class TipoidentificacionsriFacade
/*    */   extends AbstractFacade<Tipoidentificacionsri>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 28 */     return this.em;
/*    */   }
/*    */   
/*    */   public TipoidentificacionsriFacade() {
/* 32 */     super(Tipoidentificacionsri.class);
/*    */   }
/*    */   
/*    */   public List<Tipoidentificacionsri> findbyEstado(String estado) {
/* 36 */     Query query = this.em.createNamedQuery("Tipoidentificacionsri.findByEstadotipoidsri");
/* 37 */     query.setParameter("estadotipoidsri", estado);
/* 38 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public Tipoidentificacionsri findbyNombre(String nombre) {
/*    */     try {
/* 43 */       Query query = this.em.createNamedQuery("Tipoidentificacionsri.findByDescripciontipoidsri");
/* 44 */       query.setParameter("descripciontipoidsri", nombre);
/* 45 */       return (Tipoidentificacionsri)query.getSingleResult();
/*    */     }
/* 47 */     catch (Exception e) {
/* 48 */       return null;
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public Tipoidentificacionsri findbyIdentificacion(String codigo) {
/*    */     try {
/* 55 */       Query query = this.em.createNamedQuery("Tipoidentificacionsri.findByIdentificacionsritipoidsri");
/* 56 */       query.setParameter("identificacionsritipoidsri", codigo);
/* 57 */       return (Tipoidentificacionsri)query.getSingleResult();
/*    */     }
/* 59 */     catch (Exception e) {
/* 60 */       return null;
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public SelectItem[] getComboTipoIdentificacionSri() {
/* 66 */     SelectItem[] datos = null;
/* 67 */     List<Tipoidentificacionsri> tipo = findbyEstado("AC");
/* 68 */     if (!tipo.isEmpty()) {
/* 69 */       datos = new SelectItem[tipo.size()];
/* 70 */       int i = 0;
/* 71 */       for (Tipoidentificacionsri tipos : tipo) {
/* 72 */         datos[i++] = new SelectItem(tipos.getIdtipoidsri(), tipos.getDescripciontipoidsri());
/*    */       }
/*    */     } 
/*    */     
/* 76 */     return datos;
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Sri\Logica\TipoidentificacionsriFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */