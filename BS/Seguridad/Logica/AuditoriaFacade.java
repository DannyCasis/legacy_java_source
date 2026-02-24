/*     */ package BS.Seguridad.Logica;
/*     */ 
/*     */ import BS.Bpmn.Entidades.Institucion;
/*     */ import BS.Bpmn.Logica.InstitucionFacade;
/*     */ import BS.Seguridad.Entidades.Auditoria;
/*     */ import java.lang.reflect.Field;
/*     */ import java.lang.reflect.InvocationTargetException;
/*     */ import java.sql.Connection;
/*     */ import java.sql.DriverManager;
/*     */ import java.sql.SQLException;
/*     */ import java.text.SimpleDateFormat;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Calendar;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import java.util.UUID;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ import javax.ejb.EJB;
/*     */ import javax.ejb.Stateless;
/*     */ import javax.faces.context.FacesContext;
/*     */ import javax.persistence.EntityManager;
/*     */ import javax.persistence.PersistenceContext;
/*     */ import javax.persistence.Query;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Stateless
/*     */ public class AuditoriaFacade
/*     */   extends AbstractFacade<Auditoria>
/*     */ {
/*     */   @PersistenceContext(unitName = "INIAP")
/*     */   private EntityManager em;
/*     */   @EJB
/*     */   private InstitucionFacade institucionFacade;
/*     */   
/*     */   protected EntityManager getEntityManager() {
/*  43 */     return this.em;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AuditoriaFacade() {
/*  51 */     super(Auditoria.class);
/*     */   }
/*     */   
/*     */   public List<Auditoria> obtenerUsuarios(Date fechaDesde, Date fechaHasta, String usuario, String ip, String tabla) {
/*     */     try {
/*  56 */       String buscar = "";
/*  57 */       SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");
/*  58 */       if ((((fechaDesde != null) ? 1 : 0) & ((fechaHasta != null) ? 1 : 0)) != 0) {
/*  59 */         buscar = buscar + " CAST(fecha AS DATE) between '" + formato.format(fechaDesde) + "' and '" + formato.format(fechaHasta) + "' and ";
/*     */       }
/*  61 */       buscar = buscar + ((usuario.length() > 0) ? ("nombreusuario='" + usuario + "' and ") : "");
/*  62 */       buscar = buscar + ((ip.length() > 0) ? ("ip='" + ip + "' and ") : "");
/*  63 */       buscar = buscar + ((tabla.length() > 0) ? ("lower(tabla)='" + tabla.replace(".", "//").split("//")[1] + "'") : "");
/*  64 */       Query query = this.em.createNativeQuery("Select distinct nombreusuario from seguridad.auditoria where " + buscar);
/*  65 */       List resultado = query.getResultList();
/*  66 */       List<Auditoria> retorno = new ArrayList<>();
/*  67 */       for (Object object : resultado) {
/*  68 */         String datos = (String)object;
/*  69 */         Auditoria nuevo = new Auditoria();
/*  70 */         nuevo.setNombreusuario(datos);
/*  71 */         retorno.add(nuevo);
/*     */       } 
/*     */       
/*  74 */       return retorno;
/*  75 */     } catch (Exception ex) {
/*  76 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public List<Auditoria> obtenerConsulta(Date fechaDesde, Date fechaHasta, String usuario, String ip, String tabla) {
/*     */     try {
/*  82 */       String buscar = "";
/*  83 */       SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");
/*  84 */       if ((((fechaDesde != null) ? 1 : 0) & ((fechaHasta != null) ? 1 : 0)) != 0) {
/*  85 */         buscar = buscar + "CAST(fecha AS DATE) between '" + formato.format(fechaDesde) + "' and '" + formato.format(fechaHasta) + "' and ";
/*     */       }
/*  87 */       buscar = buscar + ((usuario.length() > 0) ? ("nombreusuario='" + usuario + "' and ") : "");
/*  88 */       buscar = buscar + ((ip.length() > 0) ? ("ip='" + ip + "' and ") : "");
/*  89 */       buscar = buscar + ((tabla.length() > 0) ? ("lower(tabla)='" + tabla.replace(".", "//").split("//")[1] + "'") : "");
/*  90 */       Query query = this.em.createNativeQuery("Select * from seguridad.auditoria where " + buscar + " order by fecha desc");
/*  91 */       List resultado = query.getResultList();
/*  92 */       List<Auditoria> retorno = new ArrayList<>();
/*  93 */       for (Object object : resultado) {
/*  94 */         Object[] datos = (Object[])object;
/*  95 */         Auditoria nuevo = new Auditoria();
/*  96 */         nuevo.setIdacciones(datos[0].toString());
/*  97 */         nuevo.setFecha((Date)datos[1]);
/*  98 */         nuevo.setNombreusuario(datos[2].toString());
/*  99 */         nuevo.setAccion(datos[3].toString());
/* 100 */         nuevo.setIp(datos[4].toString());
/* 101 */         nuevo.setRegnuevo((datos[5] == null) ? "" : datos[5].toString());
/* 102 */         nuevo.setTabla((datos[6] == null) ? "" : datos[6].toString());
/* 103 */         nuevo.setReganterior((datos[7] == null) ? "" : datos[7].toString());
/* 104 */         retorno.add(nuevo);
/*     */       } 
/* 106 */       return retorno;
/* 107 */     } catch (Exception ex) {
/* 108 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public void copiaEntidad(Object entity1, Object entity2) {
/* 113 */     for (Field campo : entity1.getClass().getDeclaredFields()) {
/*     */       try {
/*     */         try {
/*     */           try {
/* 117 */             Object valor = entity1.getClass().getDeclaredMethod("_persistence_get_" + campo.getName(), null).invoke(entity1, null);
/* 118 */             entity2.getClass().getDeclaredField(campo.getName()).setAccessible(true);
/* 119 */             entity2.getClass().getDeclaredMethod("_persistence_set_" + campo.getName(), new Class[] { entity2.getClass().getDeclaredField(campo.getName()).getType() }).invoke(entity2, new Object[] { valor });
/* 120 */           } catch (IllegalAccessException ex) {
/* 121 */             Logger.getLogger(AuditoriaFacade.class.getName()).log(Level.SEVERE, (String)null, ex);
/* 122 */           } catch (IllegalArgumentException ex) {
/* 123 */             Logger.getLogger(AuditoriaFacade.class.getName()).log(Level.SEVERE, (String)null, ex);
/* 124 */           } catch (InvocationTargetException ex) {
/* 125 */             Logger.getLogger(AuditoriaFacade.class.getName()).log(Level.SEVERE, (String)null, ex);
/*     */           } 
/* 127 */         } catch (NoSuchMethodException ex) {
/* 128 */           Logger.getLogger(AuditoriaFacade.class.getName()).log(Level.SEVERE, (String)null, ex);
/* 129 */         } catch (SecurityException ex) {
/* 130 */           Logger.getLogger(AuditoriaFacade.class.getName()).log(Level.SEVERE, (String)null, ex);
/*     */         } 
/* 132 */       } catch (IllegalArgumentException ex) {
/* 133 */         Logger.getLogger(AuditoriaFacade.class.getName()).log(Level.SEVERE, (String)null, ex);
/* 134 */       } catch (Exception exception) {}
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void crearLogTabla(String accion, String tabla, Object entity, Object antiguo, String nombreUsuario, String datosobjeto) {
/*     */     try {
/* 143 */       Institucion inst = (Institucion)this.institucionFacade.find(Integer.valueOf(1));
/* 144 */       String nombrebase = inst.getNombrebase();
/* 145 */       String nombreapp = inst.getNombreapp();
/* 146 */       datosobjeto = datosobjeto + " (APP: /" + nombreapp + ")";
/* 147 */       Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/" + nombrebase, "postgres", "In1ap2017.");
/* 148 */       FacesContext context = FacesContext.getCurrentInstance();
/* 149 */       String nuevo = "", anterior = "";
/* 150 */       if (antiguo != null) {
/* 151 */         for (Field campo : antiguo.getClass().getDeclaredFields());
/*     */       }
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
/* 165 */       if (entity != null) {
/* 166 */         for (Field campo : entity.getClass().getDeclaredFields());
/*     */       }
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
/* 180 */       SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
/*     */ 
/*     */ 
/*     */       
/* 184 */       String sql = "INSERT INTO seguridad.auditoria (idacciones, accion, ip, nombreusuario, reganterior,regnuevo,fecha,tabla,datosobjeto) VALUES ('" + UUID.randomUUID().toString() + "','" + accion + "','" + ((HttpServletRequest)FacesContext.getCurrentInstance().getExternalContext().getRequest()).getRemoteAddr() + "','" + nombreUsuario + "','" + anterior + "','" + nuevo + "','" + formato.format(Calendar.getInstance().getTime()) + "','" + tabla + "','" + datosobjeto + "')";
/* 185 */       conn.prepareStatement(sql).executeUpdate();
/* 186 */     } catch (SQLException sQLException) {}
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void crearLogAccion(String accion, String nombreUsuario) {
/*     */     try {
/* 194 */       if (nombreUsuario == null) {
/* 195 */         nombreUsuario = "SESIÓN TERMINADA";
/*     */       }
/* 197 */       Institucion inst = (Institucion)this.institucionFacade.find(Integer.valueOf(1));
/* 198 */       String nombrebase = inst.getNombrebase();
/* 199 */       Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/" + nombrebase, "postgres", "In1ap2017.");
/*     */       
/* 201 */       SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
/*     */ 
/*     */ 
/*     */       
/* 205 */       String sql = "INSERT INTO seguridad.auditoria (idacciones, accion, ip, nombreusuario, fecha) VALUES ('" + UUID.randomUUID().toString() + "','" + accion + "','" + ((HttpServletRequest)FacesContext.getCurrentInstance().getExternalContext().getRequest()).getRemoteAddr() + "','" + nombreUsuario + "','" + formato.format(Calendar.getInstance().getTime()) + "')";
/* 206 */       conn.prepareStatement(sql).executeUpdate();
/* 207 */     } catch (SQLException sQLException) {}
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public void verificarCantidad() {
/*     */     try {
/* 214 */       Institucion inst = (Institucion)this.institucionFacade.find(Integer.valueOf(1));
/* 215 */       String nombrebase = inst.getNombrebase();
/*     */       
/* 217 */       Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/" + nombrebase, "postgres", "In1ap2017.");
/* 218 */       String sql = "UPDATE bpmn.controlvariable set cantidad = regexp_replace(cantidad, ',', '.')";
/* 219 */       conn.prepareStatement(sql).executeUpdate();
/* 220 */       System.out.println("verificarCantidad()");
/* 221 */       conn.close();
/* 222 */     } catch (SQLException ex) {
/*     */       
/* 224 */       System.out.println("verificarCantidad() ERROR");
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Seguridad\Logica\AuditoriaFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */