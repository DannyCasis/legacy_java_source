/*    */ package BS.Produccion.Logica;
/*    */ 
/*    */ import BS.General.Utilidades;
/*    */ import BS.Produccion.Entidades.Cargo;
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
/*    */ public class CargoFacade
/*    */   extends AbstractFacade<Cargo>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 30 */     return this.em;
/*    */   }
/*    */   
/*    */   public CargoFacade() {
/* 34 */     super(Cargo.class);
/*    */   }
/*    */   
/*    */   public List<Cargo> findbyEstado(String estado) {
/* 38 */     Query query = this.em.createNamedQuery("Cargo.findByEstadocargo");
/* 39 */     query.setParameter("estadocargo", estado);
/* 40 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public SelectItem[] getComboCargo() {
/* 44 */     SelectItem[] datos = null;
/* 45 */     List<Cargo> cargos = findbyEstado("AC");
/* 46 */     if (!cargos.isEmpty()) {
/* 47 */       datos = new SelectItem[cargos.size()];
/* 48 */       int i = 0;
/* 49 */       for (Cargo cargo : cargos) {
/* 50 */         datos[i++] = new SelectItem(cargo.getIdcargo(), cargo.getNombrecargo());
/*    */       }
/*    */     } 
/* 53 */     return datos;
/*    */   }
/*    */   public Cargo findbyNombre(String b) {
/* 56 */     Cargo cargo = null;
/*    */     try {
/* 58 */       Query querySol = this.em.createNamedQuery("Cargo.findByNombrecargo");
/* 59 */       querySol.setParameter("nombrecargo", b);
/* 60 */       cargo = (Cargo)querySol.getSingleResult();
/* 61 */       Utilidades.Mensaje(FacesMessage.SEVERITY_ERROR, "Error!!", "Cargo duplicado");
/*    */     }
/* 63 */     catch (Exception e) {
/* 64 */       return null;
/*    */     } 
/* 66 */     return cargo;
/*    */   }
/*    */   
/*    */   public Cargo findbyCodigoCargo(String b) {
/* 70 */     Cargo cargo = null;
/*    */     try {
/* 72 */       Query querySol = this.em.createNamedQuery("Cargo.findByCodigocargo");
/* 73 */       querySol.setParameter("codigocargo", b);
/* 74 */       cargo = (Cargo)querySol.getSingleResult();
/* 75 */       Utilidades.Mensaje(FacesMessage.SEVERITY_ERROR, "Error!!", "Cargo duplicado");
/*    */     }
/* 77 */     catch (Exception e) {
/* 78 */       return null;
/*    */     } 
/* 80 */     return cargo;
/*    */   }
/*    */ 
/*    */   
/*    */   public Cargo findbyIdCa(Long id) {
/* 85 */     Query query = this.em.createNamedQuery("Cargo.findByIdcargo");
/* 86 */     query.setParameter("idcargo", id);
/* 87 */     return (Cargo)query.getSingleResult();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\CargoFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */