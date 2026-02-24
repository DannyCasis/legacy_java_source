/*    */ package BS.Produccion.Logica;
/*    */ 
/*    */ import BS.Produccion.Entidades.Detallekardex;
/*    */ import java.util.Date;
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
/*    */ public class DetallekardexFacade
/*    */   extends AbstractFacade<Detallekardex>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 29 */     return this.em;
/*    */   }
/*    */   
/*    */   public DetallekardexFacade() {
/* 33 */     super(Detallekardex.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Detallekardex> findAll() {
/* 38 */     return super.findAll();
/*    */   }
/*    */   
/*    */   public List<Detallekardex> findByIdKardex(int idkardex) {
/*    */     try {
/* 43 */       Query query = this.em.createNamedQuery("Detallekardex.findByIdKardex");
/* 44 */       query.setParameter("idkardex", Integer.valueOf(idkardex));
/* 45 */       List<Detallekardex> resultados = query.getResultList();
/* 46 */       return resultados;
/* 47 */     } catch (Exception ex) {
/* 48 */       return null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public List<Detallekardex> findByIdKardexDesc(int idkardex) {
/*    */     try {
/* 54 */       Query query = this.em.createNamedQuery("Detallekardex.findByIdKardexDesc");
/* 55 */       query.setParameter("idkardex", Integer.valueOf(idkardex));
/* 56 */       List<Detallekardex> resultados = query.getResultList();
/* 57 */       return resultados;
/* 58 */     } catch (Exception ex) {
/* 59 */       return null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public Detallekardex findMenorDetByIdKardex(Integer idkardex) {
/*    */     try {
/* 65 */       Query query = this.em.createNamedQuery("Detallekardex.findMenorDetByIdKardex");
/* 66 */       query.setParameter("idkardex", idkardex);
/* 67 */       Integer idDet = (Integer)query.getSingleResult();
/* 68 */       return find(idDet);
/* 69 */     } catch (Exception ex) {
/* 70 */       return null;
/*    */     } 
/*    */   }
/*    */   
/*    */   public Date fechaCreacionKardex(Integer idkardex) {
/* 75 */     Detallekardex detMenor = findMenorDetByIdKardex(idkardex);
/* 76 */     return detMenor.getFechakardex();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\DetallekardexFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */