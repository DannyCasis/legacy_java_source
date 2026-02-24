/*    */ package BS.Produccion.Logica;
/*    */ 
/*    */ import BS.General.Utilidades;
/*    */ import BS.Produccion.Entidades.Zona;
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
/*    */ public class ZonaFacade
/*    */   extends AbstractFacade<Zona>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 30 */     return this.em;
/*    */   }
/*    */   
/*    */   public ZonaFacade() {
/* 34 */     super(Zona.class);
/*    */   }
/*    */   
/*    */   public List<Zona> findbyEstado(String estado) {
/* 38 */     Query query = this.em.createNamedQuery("Zona.findByEstadozona");
/* 39 */     query.setParameter("estadozona", estado);
/* 40 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public Zona findbyDescripcion(String des) {
/* 44 */     Zona zona = null;
/*    */     try {
/* 46 */       Query query = this.em.createNamedQuery("Zona.findByDescripcionzona");
/* 47 */       query.setParameter("descripcionzona", des);
/* 48 */       zona = (Zona)query.getSingleResult();
/* 49 */       Utilidades.Mensaje(FacesMessage.SEVERITY_ERROR, "Error!!", "Zona duplicada");
/* 50 */     } catch (Exception e) {
/* 51 */       return null;
/*    */     } 
/* 53 */     return zona;
/*    */   }
/*    */   
/*    */   public SelectItem[] getComboZona() {
/* 57 */     SelectItem[] datos = null;
/* 58 */     List<Zona> zonas = findbyEstado("AC");
/* 59 */     if (!zonas.isEmpty()) {
/* 60 */       datos = new SelectItem[zonas.size()];
/* 61 */       int i = 0;
/* 62 */       for (Zona zona : zonas) {
/* 63 */         datos[i++] = new SelectItem(zona.getIdzona(), zona.getDescripcionzona());
/*    */       }
/*    */     } 
/* 66 */     zonas = null;
/* 67 */     return datos;
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Zona> findAll() {
/* 72 */     Query query = this.em.createNamedQuery("Zona.findAll");
/* 73 */     return query.getResultList();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\ZonaFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */