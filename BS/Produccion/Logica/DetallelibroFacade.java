/*    */ package BS.Produccion.Logica;
/*    */ 
/*    */ import BS.Produccion.Entidades.Detallelibro;
/*    */ import BS.Produccion.Entidades.Librodecampo;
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
/*    */ public class DetallelibroFacade
/*    */   extends AbstractFacade<Detallelibro>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 29 */     return this.em;
/*    */   }
/*    */   
/*    */   public DetallelibroFacade() {
/* 33 */     super(Detallelibro.class);
/*    */   }
/*    */   
/*    */   public List<Detallelibro> findByIdLibro(int idlibro) {
/* 37 */     Query query = this.em.createNamedQuery("Detallelibro.findByIdlibro");
/* 38 */     query.setParameter("idlibro", Integer.valueOf(idlibro));
/* 39 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Detallelibro> findByIdLibroAnio(int idlibro, int anio) {
/* 43 */     Query query = this.em.createNamedQuery("Detallelibro.findByIdLibroAnio");
/* 44 */     query.setParameter("idlibro", Integer.valueOf(idlibro));
/* 45 */     query.setParameter("anio", Integer.valueOf(anio));
/* 46 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Detallelibro> findByIdActividad(int idactividad) {
/* 50 */     Query query = this.em.createNamedQuery("Detallelibro.findByIdactividad");
/* 51 */     query.setParameter("idactividad", Integer.valueOf(idactividad));
/* 52 */     return query.getResultList();
/*    */   }
/*    */   public List<Detallelibro> findByIdLibroSeguimiento(int idlibro, int idestadocumplimiento) {
/* 55 */     Query query = this.em.createNamedQuery("Detallelibro.findByIdlibroSeguimiento");
/* 56 */     query.setParameter("idlibro", Integer.valueOf(idlibro));
/* 57 */     query.setParameter("idestadocumplimiento", Integer.valueOf(idestadocumplimiento));
/* 58 */     return query.getResultList();
/*    */   }
/*    */   public List<Detallelibro> findByIdLibroSeguimiento(int idlibro, int idestadocumplimiento, boolean cumplido) {
/* 61 */     Query query = this.em.createNamedQuery("Detallelibro.findByIdlibroSeguimientoCumplido");
/* 62 */     query.setParameter("idlibro", Integer.valueOf(idlibro));
/* 63 */     query.setParameter("idestadocumplimiento", Integer.valueOf(idestadocumplimiento));
/* 64 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public Integer obtenerMaxAnioAbierto(Librodecampo libro) {
/*    */     try {
/* 69 */       Query query = this.em.createNamedQuery("Detallelibro.obtenerMaxAnioAbierto");
/* 70 */       query.setParameter("idlibro", libro.getIdlibrocampo());
/* 71 */       return (Integer)query.getSingleResult();
/* 72 */     } catch (Exception e) {
/* 73 */       return null;
/*    */     } 
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\DetallelibroFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */