/*     */ package BS.Produccion.Logica;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import BS.Produccion.Entidades.Empleadoestacion;
/*     */ import BS.Produccion.Entidades.Estacion;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import javax.ejb.EJB;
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
/*     */ public class EstacionFacade
/*     */   extends AbstractFacade<Estacion>
/*     */ {
/*     */   @PersistenceContext(unitName = "INIAP")
/*     */   private EntityManager em;
/*     */   @EJB
/*     */   private EmpleadoestacionFacade empleadoestacionFacade;
/*     */   
/*     */   protected EntityManager getEntityManager() {
/*  35 */     return this.em;
/*     */   }
/*     */   
/*     */   public EstacionFacade() {
/*  39 */     super(Estacion.class);
/*     */   }
/*     */   
/*     */   public List<Estacion> findbyEstado(String estado) {
/*  43 */     Query query = this.em.createNamedQuery("Estacion.findByEstadoestacion");
/*  44 */     query.setParameter("estadoestacion", estado);
/*  45 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Estacion> findbyParroquia(int idparroquia) {
/*  49 */     Query query = this.em.createNamedQuery("Estacion.findByIdparroquia");
/*  50 */     query.setParameter("idparroquia", Integer.valueOf(idparroquia));
/*  51 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Estacion> findbyParroquiaSinEstado(int idparroquia) {
/*  55 */     Query query = this.em.createNamedQuery("Estacion.findByIdparroquiaCompleto");
/*  56 */     query.setParameter("idparroquia", Integer.valueOf(idparroquia));
/*  57 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Estacion> findbyCantonSinEstado(int idcanton) {
/*  61 */     Query query = this.em.createNamedQuery("Estacion.findByIdcantonCompleto");
/*  62 */     query.setParameter("idcanton", Integer.valueOf(idcanton));
/*  63 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Estacion> findbyProvinciaSinEstado(int idprovincia) {
/*  67 */     Query query = this.em.createNamedQuery("Estacion.findByIdprovinciaCompleto");
/*  68 */     query.setParameter("idprovincia", Integer.valueOf(idprovincia));
/*  69 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Estacion> findbyProvinciaActivos(int idprovincia) {
/*  73 */     Query query = this.em.createNamedQuery("Estacion.findByIdprovinciaActivos");
/*  74 */     query.setParameter("idprovincia", Integer.valueOf(idprovincia));
/*  75 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Estacion> findbyZonaSinEstado(int idzona) {
/*  79 */     Query query = this.em.createNamedQuery("Estacion.findByIdzonaCompleto");
/*  80 */     query.setParameter("idzona", Integer.valueOf(idzona));
/*  81 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboEstacion() {
/*  85 */     SelectItem[] datos = null;
/*  86 */     List<Estacion> estaciones = findbyEstado("AC");
/*  87 */     if (!estaciones.isEmpty()) {
/*  88 */       datos = new SelectItem[estaciones.size()];
/*  89 */       int i = 0;
/*  90 */       for (Estacion estacion : estaciones) {
/*  91 */         datos[i++] = new SelectItem(estacion.getIdestacion(), estacion.getNombreestacion());
/*     */       }
/*     */     } 
/*  94 */     estaciones = null;
/*  95 */     return datos;
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboEstacionEmpleado(Integer idEmpleado) {
/*  99 */     List<Estacion> estaciones = new ArrayList<>();
/* 100 */     List<Empleadoestacion> empEsts = this.empleadoestacionFacade.findByEmpleado(idEmpleado.intValue());
/* 101 */     for (Empleadoestacion emEs : empEsts) {
/* 102 */       Integer idEst = emEs.getIdestacion().getIdestacion();
/* 103 */       estaciones.add(find(idEst));
/*     */     } 
/* 105 */     SelectItem[] datos = null;
/* 106 */     if (!estaciones.isEmpty()) {
/* 107 */       datos = new SelectItem[estaciones.size()];
/* 108 */       int i = 0;
/* 109 */       for (Estacion estacion : estaciones) {
/* 110 */         datos[i++] = new SelectItem(estacion.getIdestacion(), estacion.getNombreestacion());
/*     */       }
/*     */     } 
/* 113 */     estaciones = null;
/* 114 */     empEsts = null;
/* 115 */     return datos;
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboEstacionProv(int idprovincia) {
/* 119 */     SelectItem[] datos = null;
/* 120 */     if (idprovincia != 0) {
/* 121 */       List<Estacion> estaciones = findbyProvinciaActivos(idprovincia);
/* 122 */       if (estaciones.isEmpty()) {
/* 123 */         estaciones = findbyEstado("AC");
/*     */       }
/* 125 */       if (!estaciones.isEmpty()) {
/* 126 */         datos = new SelectItem[estaciones.size()];
/* 127 */         int i = 0;
/* 128 */         for (Estacion estacion : estaciones) {
/* 129 */           datos[i++] = new SelectItem(estacion.getIdestacion(), estacion.getNombreestacion());
/*     */         }
/*     */       } 
/* 132 */       estaciones = null;
/*     */     } 
/* 134 */     return datos;
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboEstacionSel(List<Estacion> estaciones) {
/* 138 */     SelectItem[] datos = null;
/* 139 */     if (!estaciones.isEmpty()) {
/* 140 */       datos = new SelectItem[estaciones.size()];
/* 141 */       int i = 0;
/* 142 */       for (Estacion estacion : estaciones) {
/* 143 */         datos[i++] = new SelectItem(estacion.getIdestacion(), estacion.getNombreestacion());
/*     */       }
/*     */     } 
/* 146 */     estaciones = null;
/* 147 */     return datos;
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboEstacionXParroquia(int idparroquia) {
/* 151 */     SelectItem[] datos = null;
/* 152 */     List<Estacion> estaciones = findbyParroquia(idparroquia);
/* 153 */     if (!estaciones.isEmpty()) {
/* 154 */       datos = new SelectItem[estaciones.size()];
/* 155 */       int i = 0;
/* 156 */       for (Estacion estacion : estaciones) {
/* 157 */         datos[i++] = new SelectItem(estacion.getIdestacion(), estacion.getNombreestacion());
/*     */       }
/*     */     } 
/* 160 */     estaciones = null;
/* 161 */     return datos;
/*     */   }
/*     */   
/*     */   public Estacion findbyNombre(String estacion) {
/* 165 */     Estacion est = null;
/*     */     try {
/* 167 */       Query querySol = this.em.createNamedQuery("Estacion.findByNombreestacion");
/* 168 */       querySol.setParameter("nombreestacion", estacion);
/* 169 */       est = (Estacion)querySol.getSingleResult();
/* 170 */     } catch (Exception e) {
/* 171 */       Utilidades.Mensaje(FacesMessage.SEVERITY_ERROR, "Error!!", "Estacion duplicada");
/* 172 */       return null;
/*     */     } 
/* 174 */     return est;
/*     */   }
/*     */   
/*     */   public Estacion findbyNombreVerif(String estacion) {
/* 178 */     Estacion est = null;
/*     */     try {
/* 180 */       Query querySol = this.em.createNamedQuery("Estacion.findByNombreestacion");
/* 181 */       querySol.setParameter("nombreestacion", estacion);
/* 182 */       est = (Estacion)querySol.getSingleResult();
/* 183 */     } catch (Exception e) {
/* 184 */       Utilidades.Mensaje(FacesMessage.SEVERITY_ERROR, "Error!!", "El nombre de una Estación es incorrecto, por favor verificar el archivo!!!!");
/* 185 */       return null;
/*     */     } 
/* 187 */     return est;
/*     */   }
/*     */   
/*     */   public Estacion findbyIdE(Long id) {
/* 191 */     Query query = this.em.createNamedQuery("Estacion.findByIdestacion");
/* 192 */     query.setParameter("idestacion", id);
/* 193 */     return (Estacion)query.getSingleResult();
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Estacion> findAll() {
/* 198 */     Query query = this.em.createNamedQuery("Estacion.findAll");
/* 199 */     return query.getResultList();
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\EstacionFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */