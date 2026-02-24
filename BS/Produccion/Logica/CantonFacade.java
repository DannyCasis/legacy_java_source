/*    */ package BS.Produccion.Logica;
/*    */ 
/*    */ import BS.Produccion.Entidades.Canton;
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
/*    */ public class CantonFacade
/*    */   extends AbstractFacade<Canton>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 28 */     return this.em;
/*    */   }
/*    */   
/*    */   public CantonFacade() {
/* 32 */     super(Canton.class);
/*    */   }
/*    */   
/*    */   public List<Canton> findbyEstado(String estado) {
/* 36 */     Query query = this.em.createNamedQuery("Canton.findByEstadocanton");
/* 37 */     query.setParameter("estadocanton", estado);
/* 38 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Canton> findbyProvincia(long idprovincia) {
/* 42 */     Query query = this.em.createNamedQuery("Canton.findByIdprovincia");
/* 43 */     query.setParameter("idprovincia", Long.valueOf(idprovincia));
/* 44 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Canton> findbyProvinciaSinEstado(long idprovincia) {
/* 48 */     Query query = this.em.createNamedQuery("Canton.findByIdprovinciaCompleto");
/* 49 */     query.setParameter("idprovincia", Long.valueOf(idprovincia));
/* 50 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Canton> findByIdZonaCompleto(Integer idzona) {
/* 54 */     Query query = this.em.createNamedQuery("Canton.findByIdZonaCompleto");
/* 55 */     query.setParameter("idzona", idzona);
/* 56 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public SelectItem[] getComboCanton() {
/* 60 */     SelectItem[] datos = null;
/* 61 */     List<Canton> cantones = findbyEstado("AC");
/* 62 */     if (!cantones.isEmpty()) {
/* 63 */       datos = new SelectItem[cantones.size()];
/* 64 */       int i = 0;
/* 65 */       for (Canton canton : cantones) {
/* 66 */         datos[i++] = new SelectItem(canton.getIdcanton(), canton.getDescripcioncanton());
/*    */       }
/*    */     } 
/* 69 */     return datos;
/*    */   }
/*    */   
/*    */   public SelectItem[] getComboCantonXProvincia(long idprovincia) {
/* 73 */     SelectItem[] datos = null;
/* 74 */     List<Canton> cantones = findbyProvincia(idprovincia);
/* 75 */     if (!cantones.isEmpty()) {
/* 76 */       datos = new SelectItem[cantones.size()];
/* 77 */       int i = 0;
/* 78 */       for (Canton canton : cantones) {
/* 79 */         datos[i++] = new SelectItem(canton.getIdcanton(), canton.getDescripcioncanton());
/*    */       }
/*    */     } 
/* 82 */     cantones = null;
/* 83 */     return datos;
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Canton> findAll() {
/* 88 */     Query query = this.em.createNamedQuery("Canton.findAll");
/* 89 */     return query.getResultList();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\CantonFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */