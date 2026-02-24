/*    */ package BS.Sri.Logica;
/*    */ 
/*    */ import BS.Sri.Entidades.Comprobanteautorizado;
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
/*    */ public class ComprobanteautorizadoFacade
/*    */   extends AbstractFacade<Comprobanteautorizado>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 28 */     return this.em;
/*    */   }
/*    */   
/*    */   public ComprobanteautorizadoFacade() {
/* 32 */     super(Comprobanteautorizado.class);
/*    */   }
/*    */   
/*    */   public List<Comprobanteautorizado> findbyEstado(String estado) {
/* 36 */     Query query = this.em.createNamedQuery("Comprobanteautorizado.findByEstadocomprobante");
/* 37 */     query.setParameter("estadocomprobante", estado);
/* 38 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public Comprobanteautorizado findbyCodigoSri(String codigo) {
/*    */     try {
/* 43 */       Query query = this.em.createNamedQuery("Comprobanteautorizado.findByCodigosricomprobante");
/* 44 */       query.setParameter("codigosricomprobante", codigo);
/* 45 */       return (Comprobanteautorizado)query.getSingleResult();
/*    */     }
/* 47 */     catch (Exception e) {
/* 48 */       return null;
/*    */     } 
/*    */   }
/*    */ 
/*    */   
/*    */   public SelectItem[] getComboComprobanteAutorizado() {
/* 54 */     SelectItem[] datos = null;
/* 55 */     List<Comprobanteautorizado> comprobante = findbyEstado("AC");
/* 56 */     if (!comprobante.isEmpty()) {
/* 57 */       datos = new SelectItem[comprobante.size()];
/* 58 */       int i = 0;
/* 59 */       for (Comprobanteautorizado comprobantes : comprobante) {
/* 60 */         datos[i++] = new SelectItem(comprobantes.getIdcomprobanteautorizado(), comprobantes.getNombrecortocomprobante());
/*    */       }
/*    */     } 
/*    */     
/* 64 */     return datos;
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Sri\Logica\ComprobanteautorizadoFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */