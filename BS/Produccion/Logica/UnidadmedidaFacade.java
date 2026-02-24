/*     */ package BS.Produccion.Logica;
/*     */ 
/*     */ import BS.Produccion.Entidades.Unidadmedida;
/*     */ import java.util.List;
/*     */ import javax.ejb.Stateless;
/*     */ import javax.faces.model.SelectItem;
/*     */ import javax.persistence.EntityManager;
/*     */ import javax.persistence.PersistenceContext;
/*     */ import javax.persistence.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Stateless
/*     */ public class UnidadmedidaFacade
/*     */   extends AbstractFacade<Unidadmedida>
/*     */ {
/*     */   @PersistenceContext(unitName = "INIAP")
/*     */   private EntityManager em;
/*     */   
/*     */   protected EntityManager getEntityManager() {
/*  30 */     return this.em;
/*     */   }
/*     */   
/*     */   public UnidadmedidaFacade() {
/*  34 */     super(Unidadmedida.class);
/*     */   }
/*     */   
/*     */   public List<Unidadmedida> findbyEstado(String estado) {
/*  38 */     Query query = this.em.createNamedQuery("Unidadmedida.findByEstadounidad");
/*  39 */     query.setParameter("estadounidad", estado);
/*  40 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboUnidadMedida() {
/*  44 */     SelectItem[] datos = null;
/*  45 */     List<Unidadmedida> unidadmedidas = findbyEstado("AC");
/*  46 */     if (!unidadmedidas.isEmpty()) {
/*  47 */       datos = new SelectItem[unidadmedidas.size()];
/*  48 */       int i = 0;
/*  49 */       for (Unidadmedida unidadmedida : unidadmedidas) {
/*  50 */         datos[i++] = new SelectItem(unidadmedida.getIdunidadmedida(), unidadmedida.getNombrelargo());
/*     */       }
/*     */     } 
/*  53 */     unidadmedidas = null;
/*  54 */     return datos;
/*     */   }
/*     */   
/*     */   public Unidadmedida findbyCodigo(String um) {
/*  58 */     Unidadmedida u = null;
/*     */     try {
/*  60 */       Query querySol = this.em.createNamedQuery("Unidadmedida.findByNombrecorto");
/*  61 */       querySol.setParameter("nombrecorto", um);
/*  62 */       u = (Unidadmedida)querySol.getSingleResult();
/*     */     }
/*  64 */     catch (Exception e) {
/*  65 */       return null;
/*     */     } 
/*  67 */     return u;
/*     */   }
/*     */   
/*     */   public Unidadmedida findByNombrelargoX(String nombrelargo) {
/*  71 */     Unidadmedida u = null;
/*     */     try {
/*  73 */       Query querySol = this.em.createNamedQuery("Unidadmedida.findByNombrelargo");
/*  74 */       querySol.setParameter("nombrelargo", nombrelargo);
/*  75 */       u = (Unidadmedida)querySol.getSingleResult();
/*  76 */     } catch (Exception e) {
/*  77 */       return null;
/*     */     } 
/*  79 */     return u;
/*     */   }
/*     */   
/*     */   public Unidadmedida findByNombrecortoX(String nombrecorto) {
/*  83 */     Unidadmedida u = null;
/*     */     try {
/*  85 */       Query querySol = this.em.createNamedQuery("Unidadmedida.findByNombrecorto");
/*  86 */       querySol.setParameter("nombrecorto", nombrecorto);
/*  87 */       u = (Unidadmedida)querySol.getSingleResult();
/*  88 */     } catch (Exception e) {
/*  89 */       return null;
/*     */     } 
/*  91 */     return u;
/*     */   }
/*     */   
/*     */   public Unidadmedida findbyID(int id) {
/*  95 */     return find(Integer.valueOf(id));
/*     */   }
/*     */ 
/*     */   
/*     */   public Unidadmedida findbyIdUn(Long id) {
/* 100 */     Query query = this.em.createNamedQuery("Unidadmedida.findByIdunidadmedida");
/* 101 */     query.setParameter("idunidadmedida", id);
/* 102 */     return (Unidadmedida)query.getSingleResult();
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Unidadmedida> findAll() {
/* 107 */     Query query = this.em.createNamedQuery("Unidadmedida.findAll");
/* 108 */     return query.getResultList();
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\UnidadmedidaFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */