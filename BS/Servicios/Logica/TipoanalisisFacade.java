/*    */ package BS.Servicios.Logica;
/*    */ 
/*    */ import BS.Servicios.Entidades.Tipoanalisis;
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
/*    */ public class TipoanalisisFacade
/*    */   extends AbstractFacade<Tipoanalisis>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 28 */     return this.em;
/*    */   }
/*    */   
/*    */   public TipoanalisisFacade() {
/* 32 */     super(Tipoanalisis.class);
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Tipoanalisis> findByEstado(Boolean estado) {
/* 37 */     Query query = this.em.createNamedQuery("Tipoanalisis.findByEstadotipoanalisis");
/* 38 */     query.setParameter("estado", estado);
/* 39 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public List<Tipoanalisis> findbyEstadoCategoria(Boolean estado, Integer idcategorialab) {
/* 43 */     Query query = this.em.createNamedQuery("Tipoanalisis.findbyEstadoCategoria");
/* 44 */     query.setParameter("estado", estado);
/* 45 */     query.setParameter("idcategorialab", idcategorialab);
/* 46 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public SelectItem[] getComboTipoanalisis() {
/* 50 */     SelectItem[] datos = null;
/* 51 */     List<Tipoanalisis> tipoanalisis = findByEstado(Boolean.valueOf(true));
/* 52 */     if (!tipoanalisis.isEmpty()) {
/* 53 */       datos = new SelectItem[tipoanalisis.size()];
/* 54 */       int i = 0;
/* 55 */       for (Tipoanalisis tipo : tipoanalisis) {
/* 56 */         datos[i++] = new SelectItem(tipo.getIdtipoanalisis(), tipo.getDescripciontipoanalisis());
/*    */       }
/*    */     } 
/*    */     
/* 60 */     tipoanalisis = null;
/* 61 */     return datos;
/*    */   }
/*    */ 
/*    */   
/*    */   public List<Tipoanalisis> findAll() {
/* 66 */     Query query = this.em.createNamedQuery("Tipoanalisis.findAll");
/* 67 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public Tipoanalisis findbyNombreCategoria(String nombre, Integer idcategorialab) {
/* 71 */     Tipoanalisis t = null;
/*    */     try {
/* 73 */       Query query = this.em.createNamedQuery("Tipoanalisis.findbyNombreCategoria");
/* 74 */       query.setParameter("nombre", nombre);
/* 75 */       query.setParameter("idcategorialab", idcategorialab);
/* 76 */       t = (Tipoanalisis)query.getSingleResult();
/* 77 */     } catch (Exception e) {
/* 78 */       return null;
/*    */     } 
/* 80 */     return t;
/*    */   }
/*    */   
/*    */   public List<Tipoanalisis> findByEstadoEstacionLabTipo(Boolean estado, Integer idestacion, Integer idlab, Integer idtipo) {
/* 84 */     Query query = this.em.createNamedQuery("Tipoanalisis.findByEstadotipoanalisis");
/* 85 */     if (idestacion.intValue() != 0) {
/* 86 */       query = this.em.createNamedQuery("Tipoanalisis.findByEstadoEstacion");
/* 87 */       if (idlab.intValue() != 0) {
/* 88 */         query = this.em.createNamedQuery("Tipoanalisis.findByEstadoEstacionLab");
/* 89 */         if (idtipo.intValue() != 0) {
/* 90 */           query = this.em.createNamedQuery("Tipoanalisis.findByEstadoEstacionLabTipo");
/* 91 */           query.setParameter("idtipo", idtipo);
/*    */         } 
/* 93 */         query.setParameter("idlab", idlab);
/*    */       } 
/* 95 */       query.setParameter("idestacion", idestacion);
/*    */     } 
/* 97 */     query.setParameter("estado", estado);
/* 98 */     return query.getResultList();
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Logica\TipoanalisisFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */