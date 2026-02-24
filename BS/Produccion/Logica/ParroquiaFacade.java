/*     */ package BS.Produccion.Logica;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import BS.Produccion.Entidades.Parroquia;
/*     */ import java.util.List;
/*     */ import javax.ejb.Stateless;
/*     */ import javax.faces.application.FacesMessage;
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
/*     */ public class ParroquiaFacade
/*     */   extends AbstractFacade<Parroquia>
/*     */ {
/*     */   @PersistenceContext(unitName = "INIAP")
/*     */   private EntityManager em;
/*     */   
/*     */   protected EntityManager getEntityManager() {
/*  30 */     return this.em;
/*     */   }
/*     */   
/*     */   public ParroquiaFacade() {
/*  34 */     super(Parroquia.class);
/*     */   }
/*     */   
/*     */   public List<Parroquia> findbyEstado(String estado) {
/*  38 */     Query query = this.em.createNamedQuery("Parroquia.findByEstadoparroquia");
/*  39 */     query.setParameter("estadoparroquia", estado);
/*  40 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Parroquia> findbyCanton(long idcanton) {
/*  44 */     Query query = this.em.createNamedQuery("Parroquia.findByIdcanton");
/*  45 */     query.setParameter("idcanton", Long.valueOf(idcanton));
/*  46 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Parroquia> findbyCantonSinEstado(long idcanton) {
/*  50 */     Query query = this.em.createNamedQuery("Parroquia.findByIdcantonCompleto");
/*  51 */     query.setParameter("idcanton", Long.valueOf(idcanton));
/*  52 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Parroquia> findByIdProvinciaCompleto(Integer idprovincia) {
/*  56 */     Query query = this.em.createNamedQuery("Parroquia.findByIdProvinciaCompleto");
/*  57 */     query.setParameter("idprovincia", idprovincia);
/*  58 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Parroquia> findByIdZonaCompleto(Integer idzona) {
/*  62 */     Query query = this.em.createNamedQuery("Parroquia.findByIdZonaCompleto");
/*  63 */     query.setParameter("idzona", idzona);
/*  64 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public Parroquia findbyParroquiaIdCanton(String desParroquia, long idCanton) {
/*  68 */     Parroquia p = null;
/*     */     try {
/*  70 */       Query query = this.em.createNamedQuery("Parroquia.findByDescripcionparroquiaIdCanton");
/*  71 */       query.setParameter("descripcionparroquia", desParroquia);
/*  72 */       query.setParameter("idcanton", Long.valueOf(idCanton));
/*  73 */       p = (Parroquia)query.getSingleResult();
/*  74 */       Utilidades.Mensaje(FacesMessage.SEVERITY_ERROR, "Error!!", "Parroquia duplicada");
/*     */     }
/*  76 */     catch (Exception e) {
/*  77 */       return null;
/*     */     } 
/*  79 */     return p;
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboParroquia() {
/*  83 */     SelectItem[] datos = null;
/*  84 */     List<Parroquia> parroquias = findbyEstado("AC");
/*  85 */     if (!parroquias.isEmpty()) {
/*  86 */       datos = new SelectItem[parroquias.size()];
/*  87 */       int i = 0;
/*  88 */       for (Parroquia parroquia : parroquias) {
/*  89 */         datos[i++] = new SelectItem(parroquia.getIdparroquia(), parroquia.getDescripcionparroquia());
/*     */       }
/*     */     } 
/*  92 */     return datos;
/*     */   }
/*     */   public SelectItem[] getComboParroquiaXCanton(long idcanton) {
/*  95 */     SelectItem[] datos = null;
/*  96 */     List<Parroquia> parroquias = findbyCanton(idcanton);
/*  97 */     if (!parroquias.isEmpty()) {
/*  98 */       datos = new SelectItem[parroquias.size()];
/*  99 */       int i = 0;
/* 100 */       for (Parroquia parroquia : parroquias) {
/* 101 */         datos[i++] = new SelectItem(parroquia.getIdparroquia(), parroquia.getDescripcionparroquia());
/*     */       }
/*     */     } 
/* 104 */     parroquias = null;
/* 105 */     return datos;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Parroquia> findAll() {
/* 110 */     Query query = this.em.createNamedQuery("Parroquia.findAll");
/* 111 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public Parroquia findbyNombre(String descripcionparroquia) {
/* 115 */     Parroquia est = null;
/*     */     try {
/* 117 */       Query querySol = this.em.createNamedQuery("Parroquia.findByDescripcionparroquia");
/* 118 */       querySol.setParameter("descripcionparroquia", descripcionparroquia);
/* 119 */       est = (Parroquia)querySol.getSingleResult();
/* 120 */     } catch (Exception e) {
/* 121 */       return null;
/*     */     } 
/* 123 */     return est;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\ParroquiaFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */