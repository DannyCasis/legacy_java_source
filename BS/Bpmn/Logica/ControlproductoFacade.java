/*    */ package BS.Bpmn.Logica;
/*    */ 
/*    */ import BS.Bpmn.Entidades.Controlproducto;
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
/*    */ public class ControlproductoFacade
/*    */   extends AbstractFacade<Controlproducto>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 27 */     return this.em;
/*    */   }
/*    */   
/*    */   public ControlproductoFacade() {
/* 31 */     super(Controlproducto.class);
/*    */   }
/*    */   
/*    */   public List<Controlproducto> findByidDetalle(int iddetallelibro) {
/* 35 */     Query query = this.em.createNamedQuery("Controlproducto.findByIddetallelibro");
/* 36 */     query.setParameter("iddetallelibro", Integer.valueOf(iddetallelibro));
/* 37 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Controlproducto> findByidDetalleLibro(int iddetallelibro) {
/* 41 */     Query query = this.em.createNamedQuery("Controlproducto.findByIddetallelibro");
/* 42 */     query.setParameter("iddetallelibro", Integer.valueOf(iddetallelibro));
/* 43 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Controlproducto> findByEstadoControl(String estadoControl) {
/*    */     try {
/* 48 */       Query query = this.em.createNamedQuery("Controlproducto.findByEstadoControl");
/* 49 */       query.setParameter("estadoControl", estadoControl);
/* 50 */       return query.getResultList();
/* 51 */     } catch (Exception e) {
/* 52 */       return null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public List<Controlproducto> findByDetLibroEstadoControl(Integer iddetallelibro, String estadoControl) {
/*    */     try {
/* 58 */       Query query = this.em.createNamedQuery("Controlproducto.findByDetLibroEstadoControl");
/* 59 */       query.setParameter("estadoControl", estadoControl);
/* 60 */       query.setParameter("iddetallelibro", iddetallelibro);
/* 61 */       return query.getResultList();
/* 62 */     } catch (Exception e) {
/* 63 */       return null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public Controlproducto findByEstadoControlDetLibroProd(Integer idproducto, Integer iddetallelibro, String estadoControl) {
/*    */     try {
/* 69 */       Query query = this.em.createNamedQuery("Controlproducto.findByEstadoControlDetLibroProd");
/* 70 */       query.setParameter("estadoControl", estadoControl);
/* 71 */       query.setParameter("iddetallelibro", iddetallelibro);
/* 72 */       query.setParameter("idproducto", idproducto);
/* 73 */       return (Controlproducto)query.getSingleResult();
/* 74 */     } catch (Exception e) {
/* 75 */       return null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public List<Controlproducto> findByCodigoLibroSinDets(String codigoLibro) {
/* 80 */     Query query = this.em.createNamedQuery("Controlproducto.findByCodigoLibroSinDets");
/* 81 */     query.setParameter("codigoLibro", codigoLibro);
/* 82 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Controlproducto> findByProdCodigoLibro(Integer idproducto, String codigoLibro) {
/* 86 */     Query query = this.em.createNamedQuery("Controlproducto.findByProdCodigoLibro");
/* 87 */     query.setParameter("codigoLibro", codigoLibro);
/* 88 */     query.setParameter("idproducto", idproducto);
/* 89 */     return query.getResultList();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Logica\ControlproductoFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */