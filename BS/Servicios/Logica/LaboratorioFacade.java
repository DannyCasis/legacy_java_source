/*     */ package BS.Servicios.Logica;
/*     */ 
/*     */ import BS.Produccion.Logica.EstacionFacade;
/*     */ import BS.Servicios.Entidades.Laboratorio;
/*     */ import java.util.List;
/*     */ import javax.ejb.EJB;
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
/*     */ public class LaboratorioFacade
/*     */   extends AbstractFacade<Laboratorio>
/*     */ {
/*     */   @EJB
/*     */   private EstacionFacade estacionFacade;
/*     */   @PersistenceContext(unitName = "INIAP")
/*     */   private EntityManager em;
/*     */   
/*     */   protected EntityManager getEntityManager() {
/*  33 */     return this.em;
/*     */   }
/*     */   
/*     */   public LaboratorioFacade() {
/*  37 */     super(Laboratorio.class);
/*     */   }
/*     */   
/*     */   public List<Laboratorio> findByEstadolaboratorio(String estado) {
/*  41 */     Query query = this.em.createNamedQuery("Laboratorio.findByEstadolaboratorio");
/*  42 */     query.setParameter("estadolaboratorio", estado);
/*  43 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Laboratorio> findByEstadoEstacion(String estado, Integer idestacion) {
/*  47 */     Query query = this.em.createNamedQuery("Laboratorio.findByEstadoEstacion");
/*  48 */     query.setParameter("estadolaboratorio", estado);
/*  49 */     query.setParameter("idestacion", idestacion);
/*  50 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Laboratorio> findBySubproceso(int idsubproceso) {
/*  54 */     Query query = this.em.createNamedQuery("Laboratorio.findByIdsubproceso");
/*  55 */     query.setParameter("idsubproceso", Integer.valueOf(idsubproceso));
/*  56 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboLaboratorio(Integer idestacion) {
/*  60 */     SelectItem[] datos = null;
/*  61 */     if (idestacion != null && idestacion.intValue() != 0) {
/*  62 */       List<Laboratorio> laboratorios = findByEstadoEstacion("AC", idestacion);
/*  63 */       if (!laboratorios.isEmpty()) {
/*  64 */         datos = new SelectItem[laboratorios.size()];
/*  65 */         int i = 0;
/*  66 */         for (Laboratorio laboratorio : laboratorios) {
/*  67 */           datos[i++] = new SelectItem(laboratorio.getIdlaboratorio(), laboratorio.getCodlaboratorio() + " / " + laboratorio.getNombrelaboratorio());
/*     */         }
/*     */       } 
/*     */       
/*  71 */       laboratorios = null;
/*     */     } 
/*  73 */     return datos;
/*     */   }
/*     */   public SelectItem[] getComboLaboratorioXProceso(int idsubproceso) {
/*  76 */     SelectItem[] datos = null;
/*  77 */     List<Laboratorio> laboratorios = findBySubproceso(idsubproceso);
/*  78 */     if (!laboratorios.isEmpty()) {
/*  79 */       datos = new SelectItem[laboratorios.size()];
/*  80 */       int i = 0;
/*  81 */       for (Laboratorio laboratorio : laboratorios) {
/*  82 */         datos[i++] = new SelectItem(laboratorio.getIdlaboratorio(), laboratorio.getNombrelaboratorio());
/*     */       }
/*     */     } 
/*     */     
/*  86 */     laboratorios = null;
/*  87 */     return datos;
/*     */   }
/*     */   
/*     */   public List<Laboratorio> findbyCodigo(String codlaboratorio) {
/*     */     try {
/*  92 */       Query query = this.em.createNamedQuery("Laboratorio.findByCodlaboratorio");
/*  93 */       query.setParameter("codlaboratorio", codlaboratorio);
/*  94 */       return query.getResultList();
/*  95 */     } catch (Exception e) {
/*  96 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public List<Laboratorio> findbyNombre(String nombrelaboratorio) {
/*     */     try {
/* 102 */       Query query = this.em.createNamedQuery("Laboratorio.findByNombrelaboratorio");
/* 103 */       query.setParameter("nombrelaboratorio", nombrelaboratorio);
/* 104 */       return query.getResultList();
/* 105 */     } catch (Exception e) {
/* 106 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public Laboratorio findbyCodigoEst(String codlaboratorio, Integer idestacion) {
/* 111 */     Laboratorio zona = null;
/*     */     try {
/* 113 */       Query query = this.em.createNamedQuery("Laboratorio.findByCodlaboratorioEst");
/* 114 */       query.setParameter("codlaboratorio", codlaboratorio);
/* 115 */       query.setParameter("idestacion", idestacion);
/* 116 */       zona = (Laboratorio)query.getSingleResult();
/* 117 */     } catch (Exception e) {
/* 118 */       return null;
/*     */     } 
/* 120 */     return zona;
/*     */   }
/*     */   
/*     */   public Laboratorio findbyNombreEst(String nombrelaboratorio, Integer idestacion) {
/* 124 */     Laboratorio zona = null;
/*     */     try {
/* 126 */       Query query = this.em.createNamedQuery("Laboratorio.findByNombrelaboratorioEst");
/* 127 */       query.setParameter("nombrelaboratorio", nombrelaboratorio);
/* 128 */       query.setParameter("idestacion", idestacion);
/* 129 */       zona = (Laboratorio)query.getSingleResult();
/* 130 */     } catch (Exception e) {
/* 131 */       return null;
/*     */     } 
/* 133 */     return zona;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Laboratorio> findAll() {
/* 138 */     Query query = this.em.createNamedQuery("Laboratorio.findAll");
/* 139 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public Integer countLabsEstacion(Integer idestacion) {
/*     */     try {
/* 144 */       Query query = this.em.createNamedQuery("Laboratorio.countLabsEstacion");
/* 145 */       query.setParameter("idestacion", idestacion);
/* 146 */       Long i = (Long)query.getSingleResult();
/* 147 */       return Integer.valueOf(i.intValue());
/* 148 */     } catch (Exception e) {
/* 149 */       return null;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Logica\LaboratorioFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */