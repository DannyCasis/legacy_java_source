/*     */ package BS.Produccion.Logica;
/*     */ 
/*     */ import BS.Produccion.Entidades.Bodega;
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
/*     */ @Stateless
/*     */ public class BodegaFacade
/*     */   extends AbstractFacade<Bodega>
/*     */ {
/*     */   @PersistenceContext(unitName = "INIAP")
/*     */   private EntityManager em;
/*     */   
/*     */   protected EntityManager getEntityManager() {
/*  28 */     return this.em;
/*     */   }
/*     */   
/*     */   public BodegaFacade() {
/*  32 */     super(Bodega.class);
/*     */   }
/*     */   
/*     */   public List<Bodega> findbyEstado(String estado) {
/*  36 */     Query query = this.em.createNamedQuery("Bodega.findByEstadobodega");
/*  37 */     query.setParameter("estadobodega", estado);
/*  38 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Bodega> findbyEstacion(int idestacion) {
/*  42 */     Query query = this.em.createNamedQuery("Bodega.findByEstacion");
/*  43 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/*  44 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public Bodega findbyNombre(String nombre) {
/*     */     try {
/*  49 */       Query query = this.em.createNamedQuery("Bodega.findByDescripcionbodega");
/*  50 */       query.setParameter("descripcionbodega", nombre);
/*  51 */       return (Bodega)query.getSingleResult();
/*     */     }
/*  53 */     catch (Exception e) {
/*  54 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public Bodega findbyNombreEstacion(String nombre, Integer idestacion) {
/*     */     try {
/*  61 */       Query query = this.em.createNamedQuery("Bodega.findByDescripcionbodegaIdestacion");
/*  62 */       query.setParameter("descripcionbodega", nombre);
/*  63 */       query.setParameter("idestacion", idestacion);
/*  64 */       return (Bodega)query.getSingleResult();
/*     */     }
/*  66 */     catch (Exception e) {
/*  67 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public SelectItem[] getComboBodega() {
/*  73 */     SelectItem[] datos = null;
/*  74 */     List<Bodega> bodegas = findbyEstado("AC");
/*  75 */     if (!bodegas.isEmpty()) {
/*  76 */       datos = new SelectItem[bodegas.size()];
/*  77 */       int i = 0;
/*  78 */       for (Bodega bodega : bodegas) {
/*  79 */         datos[i++] = new SelectItem(bodega.getIdbodega(), bodega.getDescripcionbodega());
/*     */       }
/*     */     } 
/*     */     
/*  83 */     return datos;
/*     */   }
/*     */   public SelectItem[] getComboBodegaEstacion(int idestacion) {
/*  86 */     SelectItem[] datos = null;
/*  87 */     List<Bodega> bodegas = findbyEstacion(idestacion);
/*  88 */     if (!bodegas.isEmpty()) {
/*  89 */       datos = new SelectItem[bodegas.size()];
/*  90 */       int i = 0;
/*  91 */       for (Bodega bodega : bodegas) {
/*  92 */         datos[i++] = new SelectItem(bodega.getIdbodega(), bodega.getDescripcionbodega());
/*     */       }
/*     */     } 
/*  95 */     bodegas = null;
/*  96 */     return datos;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Bodega> findbyIdEstacion(int idestacion) {
/* 101 */     Query query = this.em.createNamedQuery("Bodega.findByEstacion");
/* 102 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 103 */     return query.getResultList();
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Bodega> findAll() {
/* 108 */     Query query = this.em.createNamedQuery("Bodega.findAll");
/* 109 */     return query.getResultList();
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\BodegaFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */