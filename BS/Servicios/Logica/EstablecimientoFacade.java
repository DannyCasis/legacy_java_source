/*     */ package BS.Servicios.Logica;
/*     */ 
/*     */ import BS.Servicios.Entidades.Establecimiento;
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
/*     */ public class EstablecimientoFacade
/*     */   extends AbstractFacade<Establecimiento>
/*     */ {
/*     */   @PersistenceContext(unitName = "INIAP")
/*     */   private EntityManager em;
/*     */   
/*     */   protected EntityManager getEntityManager() {
/*  28 */     return this.em;
/*     */   }
/*     */   
/*     */   public EstablecimientoFacade() {
/*  32 */     super(Establecimiento.class);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Establecimiento> findAll() {
/*  37 */     Query query = this.em.createNamedQuery("Establecimiento.findAll");
/*  38 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Establecimiento> findbyEstacion(Integer idestacion) {
/*  42 */     Query query = this.em.createNamedQuery("Establecimiento.findByIdestacion");
/*  43 */     query.setParameter("idestacion", idestacion);
/*  44 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Establecimiento> findByEstadoestablecimiento(String estado) {
/*  48 */     Query query = this.em.createNamedQuery("Establecimiento.findByEstadoestablecimiento");
/*  49 */     query.setParameter("estadoestablecimiento", estado);
/*  50 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Establecimiento> findByEstadoestablecimientoEstacion(String estado, Integer idestacion) {
/*  54 */     Query query = this.em.createNamedQuery("Establecimiento.findByEstadoestablecimientoEstacion");
/*  55 */     query.setParameter("estadoestablecimiento", estado);
/*  56 */     query.setParameter("idestacion", idestacion);
/*  57 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public Establecimiento findByEstablecimientoEstacion(String codigoestablecimiento, Integer idestacion) {
/*     */     try {
/*  62 */       Query query = this.em.createNamedQuery("Establecimiento.findByEstablecimientoEstacion");
/*  63 */       query.setParameter("codigoestablecimiento", codigoestablecimiento);
/*  64 */       query.setParameter("idestacion", idestacion);
/*  65 */       return (Establecimiento)query.getSingleResult();
/*  66 */     } catch (Exception e) {
/*  67 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboEstablecimientos() {
/*  72 */     SelectItem[] datos = null;
/*  73 */     List<Establecimiento> establecimientos = findByEstadoestablecimiento("AC");
/*  74 */     if (!establecimientos.isEmpty()) {
/*  75 */       datos = new SelectItem[establecimientos.size()];
/*  76 */       int i = 0;
/*  77 */       for (Establecimiento establecimiento : establecimientos) {
/*  78 */         datos[i++] = new SelectItem(establecimiento.getIdestablecimiento(), establecimiento.getNombreEst());
/*     */       }
/*     */     } 
/*     */     
/*  82 */     return datos;
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboEstablecimientosEstacion(Integer idestacion, Boolean nombreEst) {
/*  86 */     SelectItem[] datos = null;
/*  87 */     List<Establecimiento> establecimientos = findByEstadoestablecimientoEstacion("AC", idestacion);
/*  88 */     if (!establecimientos.isEmpty()) {
/*  89 */       datos = new SelectItem[establecimientos.size()];
/*  90 */       int i = 0;
/*  91 */       for (Establecimiento establecimiento : establecimientos) {
/*  92 */         if (nombreEst.booleanValue()) {
/*  93 */           datos[i++] = new SelectItem(establecimiento.getIdestablecimiento(), establecimiento.getNombreEst()); continue;
/*     */         } 
/*  95 */         datos[i++] = new SelectItem(establecimiento.getIdestablecimiento(), establecimiento.getCodigoestablecimiento());
/*     */       } 
/*     */     } 
/*     */     
/*  99 */     establecimientos = null;
/* 100 */     return datos;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Logica\EstablecimientoFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */