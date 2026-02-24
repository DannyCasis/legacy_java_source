/*     */ package BS.Bpmn.Logica;
/*     */ 
/*     */ import BS.Bpmn.Entidades.Producto;
/*     */ import BS.Bpmn.Entidades.Variablesproducto;
/*     */ import BS.Costos.Logica.CostovariableFacade;
/*     */ import java.util.ArrayList;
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
/*     */ public class ProductoFacade
/*     */   extends AbstractFacade<Producto>
/*     */ {
/*     */   @EJB
/*     */   private CostovariableFacade costovariableFacade;
/*     */   @PersistenceContext(unitName = "INIAP")
/*     */   private EntityManager em;
/*     */   
/*     */   protected EntityManager getEntityManager() {
/*  35 */     return this.em;
/*     */   }
/*     */   
/*     */   public ProductoFacade() {
/*  39 */     super(Producto.class);
/*     */   }
/*     */   
/*     */   public List<Producto> findbyEstado(String estado) {
/*  43 */     Query query = this.em.createNamedQuery("Producto.findByEstado");
/*  44 */     query.setParameter("estado", estado);
/*  45 */     return query.getResultList();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Producto> findbyActividadEstacion(int idactividad, int idestacion) {
/*  55 */     Query query = this.em.createNamedQuery("Producto.findByActividad");
/*  56 */     query.setParameter("idactividad", Integer.valueOf(idactividad));
/*  57 */     List<Producto> todos = query.getResultList();
/*     */     
/*  59 */     for (Producto prod : todos) {
/*  60 */       List variables = new ArrayList();
/*  61 */       for (Variablesproducto variablesproducto : prod.getVariablesproductoCollection());
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/*  67 */       prod.setVariablesproductoCollection(variables);
/*     */     } 
/*  69 */     return todos;
/*     */   }
/*     */   
/*     */   public List<Producto> findbyActividad(int idactividad) {
/*  73 */     Query query = this.em.createNamedQuery("Producto.findByActividad");
/*  74 */     query.setParameter("idactividad", Integer.valueOf(idactividad));
/*  75 */     List<Producto> todos = query.getResultList();
/*     */     
/*  77 */     for (Producto prod : todos) {
/*  78 */       List<Variablesproducto> variables = new ArrayList();
/*  79 */       if (prod.getVariablesproductoCollection() != null) {
/*  80 */         for (Variablesproducto varprod : prod.getVariablesproductoCollection()) {
/*  81 */           variables.add(varprod);
/*     */         }
/*     */       }
/*     */       
/*  85 */       prod.setVariablesproductoCollection(variables);
/*     */     } 
/*  87 */     return todos;
/*     */   }
/*     */   
/*     */   public List<Producto> findBySubprocesoCompleto(int idsubproceso) {
/*  91 */     Query query = this.em.createNamedQuery("Producto.findBySubprocesoCompleto");
/*  92 */     query.setParameter("idsubproceso", Integer.valueOf(idsubproceso));
/*  93 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Producto> findbyActividadSinEstado(int idactividad) {
/*  97 */     Query query = this.em.createNamedQuery("Producto.findByActividadCompleto");
/*  98 */     query.setParameter("idactividad", Integer.valueOf(idactividad));
/*  99 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Producto> findbyActividadSinEstadoOrdenado(int idactividad) {
/* 103 */     Query query = this.em.createNamedQuery("Producto.findByActividadCompletoOrdenado");
/* 104 */     query.setParameter("idactividad", Integer.valueOf(idactividad));
/* 105 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public int siguienteOrden(int idactividad) {
/* 109 */     Query query = this.em.createNativeQuery("select max(orden) as ultimo from bpmn.producto where idactividad = " + idactividad);
/* 110 */     return (query.getSingleResult() == null) ? 1 : (((Integer)query.getSingleResult()).intValue() + 1);
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboProducto() {
/* 114 */     SelectItem[] datos = null;
/* 115 */     List<Producto> productos = findbyEstado("AC");
/* 116 */     if (!productos.isEmpty()) {
/* 117 */       datos = new SelectItem[productos.size()];
/* 118 */       int i = 0;
/* 119 */       for (Producto producto : productos) {
/* 120 */         datos[i++] = new SelectItem(producto.getIdproducto(), producto.getNombrerequisito());
/*     */       }
/*     */     } 
/*     */     
/* 124 */     return datos;
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboProductoXActividad(int idactividad) {
/* 128 */     SelectItem[] datos = null;
/* 129 */     List<Producto> productos = findbyActividad(idactividad);
/* 130 */     if (!productos.isEmpty()) {
/* 131 */       datos = new SelectItem[productos.size()];
/* 132 */       int i = 0;
/* 133 */       for (Producto producto : productos) {
/* 134 */         datos[i++] = new SelectItem(producto.getIdproducto(), producto.getNombrerequisito());
/*     */       }
/*     */     } 
/*     */     
/* 138 */     productos = null;
/* 139 */     return datos;
/*     */   }
/*     */   
/*     */   public void regeneraOrden(int idactividad) {
/* 143 */     List<Producto> productos = findbyActividadSinEstado(idactividad);
/* 144 */     for (int i = 0; i < productos.size(); i++) {
/* 145 */       Producto producto = productos.get(i);
/* 146 */       producto.setOrden(Integer.valueOf(i + 1));
/* 147 */       edit(producto);
/*     */     } 
/*     */   }
/*     */   
/*     */   public Producto findByActividadOrden(int idactividad, int orden) {
/*     */     try {
/* 153 */       Query query = this.em.createNamedQuery("Producto.findByActividadOrden");
/* 154 */       query.setParameter("idactividad", Integer.valueOf(idactividad));
/* 155 */       query.setParameter("orden", Integer.valueOf(orden));
/* 156 */       return (Producto)query.getSingleResult();
/* 157 */     } catch (Exception e) {
/* 158 */       return null;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Logica\ProductoFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */