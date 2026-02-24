/*    */ package BS.Produccion.Logica;
/*    */ 
/*    */ import BS.General.Utilidades;
/*    */ import BS.Produccion.Entidades.Provincia;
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
/*    */ public class ProvinciaFacade
/*    */   extends AbstractFacade<Provincia>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 30 */     return this.em;
/*    */   }
/*    */   
/*    */   public ProvinciaFacade() {
/* 34 */     super(Provincia.class);
/*    */   }
/*    */   
/*    */   public List<Provincia> findbyEstado(String estado) {
/* 38 */     Query query = this.em.createNamedQuery("Provincia.findByEstadoprovincia");
/* 39 */     query.setParameter("estadoprovincia", estado);
/* 40 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public Provincia findbyDescripcion(String des) {
/* 44 */     Provincia p = null;
/*    */     try {
/* 46 */       Query query = this.em.createNamedQuery("Provincia.findByProvinciadescripcion");
/* 47 */       query.setParameter("provinciadescripcion", des);
/* 48 */       p = (Provincia)query.getSingleResult();
/* 49 */       Utilidades.Mensaje(FacesMessage.SEVERITY_ERROR, "Error!!", "Provincia duplicada");
/*    */     }
/* 51 */     catch (Exception e) {
/* 52 */       return null;
/*    */     } 
/* 54 */     return p;
/*    */   }
/*    */   public List<Provincia> findbyZona(long idzona) {
/* 57 */     Query query = this.em.createNamedQuery("Provincia.findByIdzona");
/* 58 */     query.setParameter("idzona", Long.valueOf(idzona));
/* 59 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public SelectItem[] getComboProvincia() {
/* 63 */     SelectItem[] datos = null;
/* 64 */     List<Provincia> provincias = findbyEstado("AC");
/* 65 */     if (!provincias.isEmpty()) {
/* 66 */       datos = new SelectItem[provincias.size()];
/* 67 */       int i = 0;
/* 68 */       for (Provincia provincia : provincias) {
/* 69 */         datos[i++] = new SelectItem(provincia.getIdprovincia(), provincia.getProvinciadescripcion());
/*    */       }
/*    */     } 
/* 72 */     provincias = null;
/* 73 */     return datos;
/*    */   }
/*    */   public SelectItem[] getComboProvinciaXZona(long idzona) {
/* 76 */     SelectItem[] datos = null;
/* 77 */     List<Provincia> provincias = findbyZona(idzona);
/* 78 */     if (!provincias.isEmpty()) {
/* 79 */       datos = new SelectItem[provincias.size()];
/* 80 */       int i = 0;
/* 81 */       for (Provincia provincia : provincias) {
/* 82 */         datos[i++] = new SelectItem(provincia.getIdprovincia(), provincia.getProvinciadescripcion());
/*    */       }
/*    */     } 
/* 85 */     provincias = null;
/* 86 */     return datos;
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Provincia> findAll() {
/* 91 */     Query query = this.em.createNamedQuery("Provincia.findAll");
/* 92 */     return query.getResultList();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\ProvinciaFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */