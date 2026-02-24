/*     */ package BS.Produccion.Logica;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import BS.Produccion.Entidades.Empleado;
/*     */ import BS.Produccion.Entidades.Empleadoestacion;
/*     */ import BS.Seguridad.Entidades.Perfil;
/*     */ import BS.Seguridad.Entidades.Perfilusuario;
/*     */ import BS.Seguridad.Entidades.Usuario;
/*     */ import BS.Seguridad.Logica.UsuarioFacade;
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
/*     */ public class EmpleadoFacade
/*     */   extends AbstractFacade<Empleado>
/*     */ {
/*     */   @PersistenceContext(unitName = "INIAP")
/*     */   private EntityManager em;
/*     */   @EJB
/*     */   private EmpleadoestacionFacade empleadoestacionFacade;
/*     */   @EJB
/*     */   private UsuarioFacade usuarioFacade;
/*     */   
/*     */   protected EntityManager getEntityManager() {
/*  41 */     return this.em;
/*     */   }
/*     */   
/*     */   public EmpleadoFacade() {
/*  45 */     super(Empleado.class);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Empleado> findAll() {
/*  50 */     Query query = this.em.createNamedQuery("Empleado.findAll");
/*  51 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Empleado> findbyEstado(String estado) {
/*  55 */     Query query = this.em.createNamedQuery("Empleado.findByEstadoempleado");
/*  56 */     query.setParameter("estadoempleado", estado);
/*  57 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Empleado> findbyUnidad(int idunidad) {
/*  61 */     Query query = this.em.createNamedQuery("Empleado.findByIdunidad");
/*  62 */     query.setParameter("idunidad", Integer.valueOf(idunidad));
/*  63 */     return query.getResultList();
/*     */   }
/*     */   public List<Empleado> findbyUnidadEstacion(int idunidad, int idestacion) {
/*  66 */     Query query = this.em.createNamedQuery("Empleado.findByIdunidadEstacion");
/*  67 */     query.setParameter("idunidad", Integer.valueOf(idunidad));
/*  68 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/*  69 */     return query.getResultList();
/*     */   }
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
/*     */   public SelectItem[] getComboEmpleado() {
/*  84 */     SelectItem[] datos = null;
/*  85 */     List<Empleado> empleados = findbyEstado("AC");
/*  86 */     if (!empleados.isEmpty()) {
/*  87 */       datos = new SelectItem[empleados.size()];
/*  88 */       int i = 0;
/*  89 */       for (Empleado empleado : empleados) {
/*  90 */         datos[i++] = new SelectItem(empleado.getIdempleado(), empleado.getApellidoempleado() + ", " + empleado.getNombreempleado());
/*     */       }
/*     */     } 
/*  93 */     empleados = null;
/*  94 */     return datos;
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboEmpleadoUnidad(int idunidad) {
/*  98 */     SelectItem[] datos = null;
/*  99 */     List<Empleado> empleados = findbyUnidad(idunidad);
/* 100 */     if (!empleados.isEmpty()) {
/* 101 */       datos = new SelectItem[empleados.size()];
/* 102 */       int i = 0;
/* 103 */       for (Empleado empleado : empleados) {
/* 104 */         datos[i++] = new SelectItem(empleado.getIdempleado(), empleado.getApellidoempleado() + ", " + empleado.getNombreempleado());
/*     */       }
/*     */     } 
/* 107 */     empleados = null;
/* 108 */     return datos;
/*     */   }
/*     */   public SelectItem[] getComboEmpleadoUnidadEstacion(int idunidad, int idestacion) {
/* 111 */     SelectItem[] datos = null;
/*     */     
/* 113 */     List<Empleado> empleados = new ArrayList<>();
/* 114 */     List<Empleado> empleadosT = new ArrayList<>();
/* 115 */     List<Empleado> empleados1 = findbyUnidad(idunidad);
/* 116 */     for (Empleado empleado : empleados1) {
/* 117 */       List<Empleadoestacion> empest = this.empleadoestacionFacade.findByEmpleado(empleado.getIdempleado().intValue());
/* 118 */       for (Empleadoestacion ee : empest) {
/* 119 */         if (ee.getIdestacion().getIdestacion().equals(Integer.valueOf(idestacion))) {
/* 120 */           empleadosT.add(empleado);
/*     */           break;
/*     */         } 
/*     */       } 
/* 124 */       empest = null;
/*     */     } 
/*     */     
/* 127 */     for (Empleado empleado : empleadosT) {
/* 128 */       List<Usuario> usuarios = this.usuarioFacade.findByIdempleado(empleado.getIdempleado());
/* 129 */       for (Usuario usuario : usuarios) {
/* 130 */         List<Perfilusuario> perfiles = (List<Perfilusuario>)usuario.getPerfilusuarioCollection();
/* 131 */         for (Perfilusuario perfilusuario : perfiles) {
/* 132 */           Perfil perfil = perfilusuario.getIdperfil();
/*     */           
/* 134 */           if ((perfil.getEsadmin() != null && perfil.getEsadmin().booleanValue()) || (perfil
/* 135 */             .getEsadmincentral() != null && perfil.getEsadmincentral().booleanValue()) || (perfil
/* 136 */             .getEsadminestacion() != null && perfil.getEsadminestacion().booleanValue()) || (perfil
/* 137 */             .getEstecnico() != null && perfil.getEstecnico().booleanValue())) {
/*     */             
/* 139 */             empleados.add(empleado);
/*     */             break;
/*     */           } 
/*     */         } 
/* 143 */         perfiles = null;
/*     */       } 
/* 145 */       usuarios = null;
/*     */     } 
/*     */     
/* 148 */     if (!empleados.isEmpty()) {
/* 149 */       datos = new SelectItem[empleados.size()];
/* 150 */       int i = 0;
/* 151 */       for (Empleado empleado : empleados) {
/* 152 */         datos[i++] = new SelectItem(empleado.getIdempleado(), empleado.getApellidoempleado() + " " + empleado.getNombreempleado());
/*     */       }
/*     */     } 
/* 155 */     empleados = null;
/* 156 */     empleados1 = null;
/* 157 */     return datos;
/*     */   }
/*     */   
/*     */   public Empleado findbyCedulaEmpleado(String empleado) {
/* 161 */     Empleado emp = null;
/*     */     try {
/* 163 */       Query querySol = this.em.createNamedQuery("Empleado.findByCedulaempleado");
/* 164 */       querySol.setParameter("cedulaempleado", empleado);
/* 165 */       emp = (Empleado)querySol.getSingleResult();
/* 166 */       Utilidades.Mensaje(FacesMessage.SEVERITY_ERROR, "Error!!", "Empleado duplicado");
/* 167 */     } catch (Exception e) {
/* 168 */       return null;
/*     */     } 
/* 170 */     return emp;
/*     */   }
/*     */   
/*     */   public List<Empleado> findbyIdEstacion(int idestacion) {
/* 174 */     Query query = this.em.createNamedQuery("Empleado.findByIdestacion");
/* 175 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 176 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboEmpleadoAdminEstacion(int idestacion, UsuarioFacade usuarioFacade) {
/* 180 */     SelectItem[] datos = null;
/* 181 */     List<Empleado> empleados1 = findbyIdEstacion(idestacion);
/* 182 */     List<Empleado> empleados = new ArrayList<>();
/* 183 */     for (Empleado empleado : empleados1) {
/* 184 */       List list = usuarioFacade.findByIdempleado(empleado.getIdempleado());
/*     */     }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 192 */     if (!empleados.isEmpty()) {
/* 193 */       datos = new SelectItem[empleados.size()];
/* 194 */       int i = 0;
/* 195 */       for (Empleado empleado : empleados) {
/* 196 */         datos[i++] = new SelectItem(empleado.getIdempleado(), empleado.getApellidoempleado() + ", " + empleado.getNombreempleado());
/*     */       }
/*     */     } 
/* 199 */     return datos;
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboEmpleadoEstacion(int idestacion) {
/* 203 */     SelectItem[] datos = null;
/* 204 */     List<Empleado> empleados = findbyIdEstacion(idestacion);
/* 205 */     if (!empleados.isEmpty()) {
/* 206 */       datos = new SelectItem[empleados.size()];
/* 207 */       int i = 0;
/* 208 */       for (Empleado empleado : empleados) {
/* 209 */         datos[i++] = new SelectItem(empleado.getIdempleado(), empleado.getApellidoempleado() + ", " + empleado.getNombreempleado());
/*     */       }
/*     */     } 
/* 212 */     return datos;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\EmpleadoFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */