/*     */ package BS.Servicios.Logica;
/*     */ 
/*     */ import BS.Servicios.Entidades.Puntoemision;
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
/*     */ @Stateless
/*     */ public class PuntoemisionFacade
/*     */   extends AbstractFacade<Puntoemision>
/*     */ {
/*     */   @PersistenceContext(unitName = "INIAP")
/*     */   private EntityManager em;
/*     */   
/*     */   protected EntityManager getEntityManager() {
/*  29 */     return this.em;
/*     */   }
/*     */   
/*     */   public PuntoemisionFacade() {
/*  33 */     super(Puntoemision.class);
/*     */   }
/*     */   
/*     */   public List<Puntoemision> findByEstadopuntoemision(String estado) {
/*  37 */     Query query = this.em.createNamedQuery("Puntoemision.findByEstadopuntoemision");
/*  38 */     query.setParameter("estadopuntoemision", estado);
/*  39 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboPuntoEmision() {
/*  43 */     SelectItem[] datos = null;
/*  44 */     List<Puntoemision> puntoemisions = findByEstadopuntoemision("AC");
/*  45 */     if (!puntoemisions.isEmpty()) {
/*  46 */       datos = new SelectItem[puntoemisions.size()];
/*  47 */       int i = 0;
/*  48 */       for (Puntoemision puntoemision : puntoemisions) {
/*  49 */         datos[i++] = new SelectItem(puntoemision.getIdpuntoemision(), puntoemision.getCodigopuntoemision());
/*     */       }
/*     */     } 
/*     */     
/*  53 */     return datos;
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboPuntosEmisionEstablecimiento(Integer idestablecimiento) {
/*  57 */     SelectItem[] datos = null;
/*  58 */     List<Puntoemision> puntoemisions = findByEstadopuntoemisionEstablecimiento("AC", idestablecimiento);
/*  59 */     if (!puntoemisions.isEmpty()) {
/*  60 */       datos = new SelectItem[puntoemisions.size()];
/*  61 */       int i = 0;
/*  62 */       for (Puntoemision puntoemision : puntoemisions) {
/*  63 */         datos[i++] = new SelectItem(puntoemision.getIdpuntoemision(), puntoemision.getCodigopuntoemision());
/*     */       }
/*     */     } 
/*     */     
/*  67 */     puntoemisions = null;
/*  68 */     return datos;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Puntoemision> findAll() {
/*  73 */     Query query = this.em.createNamedQuery("Puntoemision.findAll");
/*  74 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Puntoemision> findbyEstacion(Integer idestacion) {
/*  78 */     Query query = this.em.createNamedQuery("Puntoemision.findByIdestacion");
/*  79 */     query.setParameter("idestacion", idestacion);
/*  80 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Puntoemision> findbyEstablecimiento(Integer idestablecimiento) {
/*  84 */     Query query = this.em.createNamedQuery("Puntoemision.findByIdestablecimiento");
/*  85 */     query.setParameter("idestablecimiento", idestablecimiento);
/*  86 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Puntoemision> findByIdestablecimientoEstado(Integer idestablecimiento, String estadopuntoemision) {
/*  90 */     Query query = this.em.createNamedQuery("Puntoemision.findByIdestablecimientoAct");
/*  91 */     query.setParameter("idestablecimiento", idestablecimiento);
/*  92 */     query.setParameter("estadopuntoemision", estadopuntoemision);
/*  93 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Puntoemision> findByEstadopuntoemisionEstablecimiento(String estado, Integer idestablecimiento) {
/*  97 */     Query query = this.em.createNamedQuery("Puntoemision.findByEstadopuntoemisionEstablecimiento");
/*  98 */     query.setParameter("estadopuntoemision", estado);
/*  99 */     query.setParameter("idestablecimiento", idestablecimiento);
/* 100 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public Puntoemision findByEstacionEstPto(Integer idestacion, Integer idestablecimiento, String codigopuntoemision) {
/*     */     try {
/* 105 */       Query query = this.em.createNamedQuery("Puntoemision.findByEstacionEstPto");
/* 106 */       query.setParameter("idestacion", idestacion);
/* 107 */       query.setParameter("idestablecimiento", idestablecimiento);
/* 108 */       query.setParameter("codigopuntoemision", codigopuntoemision);
/* 109 */       return (Puntoemision)query.getSingleResult();
/* 110 */     } catch (Exception e) {
/* 111 */       return null;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Logica\PuntoemisionFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */