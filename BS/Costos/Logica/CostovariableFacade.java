/*     */ package BS.Costos.Logica;
/*     */ 
/*     */ import BS.Costos.Entidades.Costovariable;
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
/*     */ public class CostovariableFacade
/*     */   extends AbstractFacade<Costovariable>
/*     */ {
/*     */   @PersistenceContext(unitName = "INIAP")
/*     */   private EntityManager em;
/*     */   
/*     */   protected EntityManager getEntityManager() {
/*  28 */     return this.em;
/*     */   }
/*     */   
/*     */   public CostovariableFacade() {
/*  32 */     super(Costovariable.class);
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboCostoVariable() {
/*  36 */     SelectItem[] datos = null;
/*  37 */     List<Costovariable> costovariable = findAll();
/*  38 */     if (!costovariable.isEmpty()) {
/*  39 */       datos = new SelectItem[costovariable.size()];
/*  40 */       int i = 0;
/*  41 */       for (Costovariable costo : costovariable) {
/*  42 */         datos[i++] = new SelectItem(costo.getIdcostovariable(), costo.getNombre());
/*     */       }
/*     */     } 
/*     */     
/*  46 */     return datos;
/*     */   }
/*     */   
/*     */   public List<Costovariable> findByEstacion(int idestacion) {
/*  50 */     Query query = this.em.createNamedQuery("Costovariable.findByIdestacion");
/*  51 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/*  52 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Costovariable> findbyProductoEstacion(int idestacion, int idproducto) {
/*  56 */     Query query = this.em.createNamedQuery("Costovariable.findbyProductoEstacion");
/*  57 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/*  58 */     query.setParameter("idproducto", Integer.valueOf(idproducto));
/*  59 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Costovariable> findbyActividadEstacion(int idestacion, int idactividad) {
/*  63 */     Query query = this.em.createNamedQuery("Costovariable.findbyActividadEstacion");
/*  64 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/*  65 */     query.setParameter("idactividad", Integer.valueOf(idactividad));
/*  66 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Costovariable> findbySubprocesoEstacion(int idestacion, int idsubproceso) {
/*  70 */     Query query = this.em.createNamedQuery("Costovariable.findbySubprocesoEstacion");
/*  71 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/*  72 */     query.setParameter("idsubproceso", Integer.valueOf(idsubproceso));
/*  73 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Costovariable> findbyProducto(int idproducto) {
/*  77 */     Query query = this.em.createNamedQuery("Costovariable.findbyProducto");
/*  78 */     query.setParameter("idproducto", Integer.valueOf(idproducto));
/*  79 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Costovariable> findbyActividad(int idactividad) {
/*  83 */     Query query = this.em.createNamedQuery("Costovariable.findbyActividad");
/*  84 */     query.setParameter("idactividad", Integer.valueOf(idactividad));
/*  85 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Costovariable> findbySubproceso(int idsubproceso) {
/*  89 */     Query query = this.em.createNamedQuery("Costovariable.findbySubproceso");
/*  90 */     query.setParameter("idsubproceso", Integer.valueOf(idsubproceso));
/*  91 */     return query.getResultList();
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Costovariable> findAll() {
/*  96 */     Query query = this.em.createNamedQuery("Costovariable.findAll");
/*  97 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Costovariable> findById(int idcostovariable) {
/* 101 */     Query query = this.em.createNamedQuery("Costovariable.findByIdcostovariable");
/* 102 */     query.setParameter("idcostovariable", Integer.valueOf(idcostovariable));
/* 103 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboCostoVariableEstacion(int idestacion) {
/* 107 */     SelectItem[] datos = null;
/* 108 */     List<Costovariable> costovariable = findByEstacion(idestacion);
/* 109 */     if (!costovariable.isEmpty()) {
/* 110 */       datos = new SelectItem[costovariable.size()];
/* 111 */       int i = 0;
/* 112 */       for (Costovariable costo : costovariable) {
/* 113 */         datos[i++] = new SelectItem(costo.getIdcostovariable(), costo.getNombre());
/*     */       }
/*     */     } 
/*     */     
/* 117 */     return datos;
/*     */   }
/*     */   
/*     */   public Costovariable findByIdUnico(int idcostovariable) {
/*     */     try {
/* 122 */       Query query = this.em.createNamedQuery("Costovariable.findByIdcostovariable");
/* 123 */       query.setParameter("idcostovariable", Integer.valueOf(idcostovariable));
/* 124 */       return (Costovariable)query.getSingleResult();
/* 125 */     } catch (Exception e) {
/* 126 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public Costovariable findByVariableEstacion(int idvariable, int idestacion) {
/*     */     try {
/* 132 */       Query query = this.em.createNamedQuery("Costovariable.findByVariableEstacion");
/* 133 */       query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 134 */       query.setParameter("idvariable", Integer.valueOf(idvariable));
/* 135 */       return (Costovariable)query.getSingleResult();
/*     */     }
/* 137 */     catch (Exception e) {
/* 138 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public List<Costovariable> findByVariable(int idvariable) {
/* 143 */     Query query = this.em.createNamedQuery("Costovariable.findByVariable");
/* 144 */     query.setParameter("idvariable", Integer.valueOf(idvariable));
/* 145 */     return query.getResultList();
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Costos\Logica\CostovariableFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */