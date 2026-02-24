/*    */ package BS.Produccion.Logica;
/*    */ 
/*    */ import BS.General.Utilidades;
/*    */ import BS.Produccion.Entidades.Tipocliente;
/*    */ import java.util.List;
/*    */ import javax.ejb.Stateless;
/*    */ import javax.faces.application.FacesMessage;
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
/*    */ public class TipoclienteFacade
/*    */   extends AbstractFacade<Tipocliente>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 30 */     return this.em;
/*    */   }
/*    */   
/*    */   public TipoclienteFacade() {
/* 34 */     super(Tipocliente.class);
/*    */   }
/*    */   
/*    */   public List<Tipocliente> findbyEstado(String estado) {
/* 38 */     Query query = this.em.createNamedQuery("Tipocliente.findByEstadotipocliente");
/* 39 */     query.setParameter("estadotipocliente", estado);
/* 40 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public SelectItem[] getComboTipoCliente() {
/* 44 */     SelectItem[] datos = null;
/* 45 */     List<Tipocliente> tipoclientes = findbyEstado("AC");
/* 46 */     if (!tipoclientes.isEmpty()) {
/* 47 */       datos = new SelectItem[tipoclientes.size()];
/* 48 */       int i = 0;
/* 49 */       for (Tipocliente tipocliente : tipoclientes) {
/* 50 */         datos[i++] = new SelectItem(tipocliente.getIdtipocliente(), tipocliente.getDescripccioncliente());
/*    */       }
/*    */     } 
/* 53 */     tipoclientes = null;
/* 54 */     return datos;
/*    */   }
/*    */   
/*    */   public Tipocliente findbyNombre(String nombre) {
/* 58 */     Tipocliente tc = null;
/*    */     try {
/* 60 */       Query querySol = this.em.createNamedQuery("Tipocliente.findByDescripccioncliente");
/* 61 */       querySol.setParameter("descripccioncliente", nombre);
/* 62 */       tc = (Tipocliente)querySol.getSingleResult();
/* 63 */       Utilidades.Mensaje(FacesMessage.SEVERITY_ERROR, "Error!!", "Tipo duplicado");
/* 64 */     } catch (Exception e) {
/* 65 */       return null;
/*    */     } 
/* 67 */     return tc;
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\TipoclienteFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */