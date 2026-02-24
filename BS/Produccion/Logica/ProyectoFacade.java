/*     */ package BS.Produccion.Logica;
/*     */ 
/*     */ import BS.Bpmn.Entidades.Subproceso;
/*     */ import BS.General.Utilidades;
/*     */ import BS.Produccion.Entidades.Proyecto;
/*     */ import java.util.ArrayList;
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
/*     */ 
/*     */ @Stateless
/*     */ public class ProyectoFacade
/*     */   extends AbstractFacade<Proyecto>
/*     */ {
/*     */   @PersistenceContext(unitName = "INIAP")
/*     */   private EntityManager em;
/*     */   
/*     */   protected EntityManager getEntityManager() {
/*  33 */     return this.em;
/*     */   }
/*     */   
/*     */   public ProyectoFacade() {
/*  37 */     super(Proyecto.class);
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboProyectos() {
/*  41 */     SelectItem[] datos = null;
/*  42 */     List<Proyecto> proyectos = findAll();
/*  43 */     if (!proyectos.isEmpty()) {
/*  44 */       datos = new SelectItem[proyectos.size()];
/*  45 */       int i = 0;
/*  46 */       for (Proyecto proyecto : proyectos) {
/*  47 */         datos[i++] = new SelectItem(proyecto.getIdproyecto(), proyecto.getDescripcion());
/*     */       }
/*     */     } 
/*  50 */     proyectos = null;
/*  51 */     return datos;
/*     */   }
/*     */   
/*     */   public List<Proyecto> findByEstacion(int idestacion) {
/*  55 */     Query query = this.em.createNamedQuery("Proyecto.findByEstacion");
/*  56 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/*  57 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboProyectosEstacion(int idestacion) {
/*  61 */     SelectItem[] datos = null;
/*  62 */     List<Proyecto> proyectos = findByEstacion(idestacion);
/*  63 */     if (!proyectos.isEmpty()) {
/*  64 */       datos = new SelectItem[proyectos.size()];
/*  65 */       int i = 0;
/*  66 */       for (Proyecto proyecto : proyectos) {
/*  67 */         datos[i++] = new SelectItem(proyecto.getIdproyecto(), proyecto.getDescripcion());
/*     */       }
/*     */     } 
/*     */     
/*  71 */     return datos;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Proyecto> findBySubproceso(int idsubproceso) {
/*  76 */     Query query = this.em.createNamedQuery("Proyecto.findByIdsubproceso");
/*  77 */     query.setParameter("idsubproceso", Integer.valueOf(idsubproceso));
/*  78 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Proyecto> findByProceso(int idproceso) {
/*  82 */     Query query = this.em.createNamedQuery("Proyecto.findByProceso");
/*  83 */     query.setParameter("idsubproceso", Integer.valueOf(idproceso));
/*  84 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Proyecto> findBySubprocesoEstacion(int idsubproceso, int idestacion) {
/*  88 */     Query query = this.em.createNamedQuery("Proyecto.findByIdsubprocesoEstacion");
/*  89 */     query.setParameter("idsubproceso", Integer.valueOf(idsubproceso));
/*  90 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/*  91 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public Proyecto findByDescripcion(Integer ids, String des) {
/*  95 */     Proyecto p = null;
/*     */     try {
/*  97 */       Query query = this.em.createNamedQuery("Proyecto.findByIdsubprocesoDescripcion");
/*  98 */       query.setParameter("idsubproceso", ids);
/*  99 */       query.setParameter("descripcion", des);
/* 100 */       p = (Proyecto)query.getSingleResult();
/* 101 */       Utilidades.Mensaje(FacesMessage.SEVERITY_ERROR, "Error!!", "Proyecto duplicado");
/*     */     }
/* 103 */     catch (Exception e) {
/* 104 */       return null;
/*     */     } 
/* 106 */     return p;
/*     */   }
/*     */   
/*     */   public SelectItem[] comboProyectoXSubproceso(int idsubproceso) {
/* 110 */     SelectItem[] datos = null;
/* 111 */     List<Proyecto> proyectos = findBySubproceso(idsubproceso);
/* 112 */     if (!proyectos.isEmpty()) {
/* 113 */       int i = 0;
/* 114 */       datos = new SelectItem[proyectos.size()];
/* 115 */       for (Proyecto proyecto : proyectos) {
/* 116 */         datos[i++] = new SelectItem(proyecto.getIdproyecto(), proyecto.getDescripcion());
/*     */       }
/*     */     } 
/* 119 */     proyectos = null;
/* 120 */     return datos;
/*     */   }
/*     */   
/*     */   public SelectItem[] comboProyectoXProceso(List<Subproceso> subprocesos) {
/* 124 */     List<Proyecto> proyectos = new ArrayList<>();
/* 125 */     for (Subproceso subproceso : subprocesos) {
/* 126 */       List<Proyecto> proyectosSubPro = findBySubproceso(subproceso.getIdsubproceso().intValue());
/* 127 */       if (proyectosSubPro != null && !proyectosSubPro.isEmpty()) {
/* 128 */         proyectos.addAll(proyectosSubPro);
/*     */       }
/*     */     } 
/* 131 */     SelectItem[] datos = null;
/* 132 */     if (!proyectos.isEmpty()) {
/* 133 */       int i = 0;
/* 134 */       datos = new SelectItem[proyectos.size()];
/* 135 */       for (Proyecto proyecto : proyectos) {
/* 136 */         datos[i++] = new SelectItem(proyecto.getIdproyecto(), proyecto.getDescripcion());
/*     */       }
/*     */     } 
/* 139 */     subprocesos = null;
/* 140 */     proyectos = null;
/* 141 */     return datos;
/*     */   }
/*     */   
/*     */   public SelectItem[] comboProyectos() {
/* 145 */     SelectItem[] datos = null;
/* 146 */     List<Proyecto> proyectos = findAll();
/* 147 */     if (!proyectos.isEmpty()) {
/* 148 */       int i = 0;
/* 149 */       datos = new SelectItem[proyectos.size()];
/* 150 */       for (Proyecto proyecto : proyectos) {
/* 151 */         datos[i++] = new SelectItem(proyecto.getIdproyecto(), proyecto.getDescripcion());
/*     */       }
/*     */     } 
/* 154 */     return datos;
/*     */   }
/*     */   
/*     */   public SelectItem[] comboProyectoXSubprocesoEstacion(int idsubproceso, int idestacion) {
/* 158 */     SelectItem[] datos = null;
/* 159 */     List<Proyecto> proyectos = findBySubprocesoEstacion(idsubproceso, idestacion);
/* 160 */     if (!proyectos.isEmpty()) {
/* 161 */       int i = 0;
/* 162 */       datos = new SelectItem[proyectos.size()];
/* 163 */       for (Proyecto proyecto : proyectos) {
/* 164 */         datos[i++] = new SelectItem(proyecto.getIdproyecto(), proyecto.getDescripcion());
/*     */       }
/*     */     } 
/* 167 */     return datos;
/*     */   }
/*     */   
/*     */   public Proyecto findbyIdP(Long id) {
/* 171 */     Query query = this.em.createNamedQuery("Proyecto.findByIdproyecto");
/* 172 */     query.setParameter("idproyecto", id);
/* 173 */     return (Proyecto)query.getSingleResult();
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Proyecto> findbyIdEstacion(int idestacion) {
/* 178 */     Query query = this.em.createNamedQuery("Proyecto.findByEstacion");
/* 179 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 180 */     return query.getResultList();
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\ProyectoFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */