/*      */ package BS.Seguimiento.Logica;
/*      */ 
/*      */ import BS.Bpmn.Entidades.Actividad;
/*      */ import BS.Bpmn.Entidades.Controlproducto;
/*      */ import BS.Bpmn.Entidades.Controlvariable;
/*      */ import BS.Bpmn.Entidades.Producto;
/*      */ import BS.Bpmn.Entidades.Variables;
/*      */ import BS.Bpmn.Entidades.Variablesproducto;
/*      */ import BS.Bpmn.Logica.ActividadFacade;
/*      */ import BS.Bpmn.Logica.ControlproductoFacade;
/*      */ import BS.Bpmn.Logica.ControlvariableFacade;
/*      */ import BS.Bpmn.Logica.ProductoFacade;
/*      */ import BS.Bpmn.Logica.VariablesFacade;
/*      */ import BS.Bpmn.Logica.VariablesproductoFacade;
/*      */ import BS.General.Utilidades;
/*      */ import BS.Produccion.Entidades.Controlvarespecies;
/*      */ import BS.Produccion.Entidades.Detallekardex;
/*      */ import BS.Produccion.Entidades.Detallelibro;
/*      */ import BS.Produccion.Entidades.Empleado;
/*      */ import BS.Produccion.Entidades.Equipos;
/*      */ import BS.Produccion.Entidades.Especie;
/*      */ import BS.Produccion.Entidades.Estacion;
/*      */ import BS.Produccion.Entidades.Insumo;
/*      */ import BS.Produccion.Entidades.Kardex;
/*      */ import BS.Produccion.Entidades.Librodecampo;
/*      */ import BS.Produccion.Entidades.Libroempleado;
/*      */ import BS.Produccion.Entidades.Librovariedad;
/*      */ import BS.Produccion.Entidades.Poa;
/*      */ import BS.Produccion.Entidades.Proyecto;
/*      */ import BS.Produccion.Entidades.Tipocosecha;
/*      */ import BS.Produccion.Entidades.Unidadesvariable;
/*      */ import BS.Produccion.Entidades.Unidadmedida;
/*      */ import BS.Produccion.Entidades.Variedad;
/*      */ import BS.Produccion.Logica.ControlvarespeciesFacade;
/*      */ import BS.Produccion.Logica.DetallekardexFacade;
/*      */ import BS.Produccion.Logica.DetallelibroFacade;
/*      */ import BS.Produccion.Logica.EmpleadoFacade;
/*      */ import BS.Produccion.Logica.EquiposFacade;
/*      */ import BS.Produccion.Logica.EspecieFacade;
/*      */ import BS.Produccion.Logica.EstacionFacade;
/*      */ import BS.Produccion.Logica.InsumoFacade;
/*      */ import BS.Produccion.Logica.KardexFacade;
/*      */ import BS.Produccion.Logica.LibrodecampoFacade;
/*      */ import BS.Produccion.Logica.LibroempleadoFacade;
/*      */ import BS.Produccion.Logica.LibrovariedadFacade;
/*      */ import BS.Produccion.Logica.PoaFacade;
/*      */ import BS.Produccion.Logica.ProyectoFacade;
/*      */ import BS.Produccion.Logica.TipocosechaFacade;
/*      */ import BS.Produccion.Logica.UnidadesvariableFacade;
/*      */ import BS.Produccion.Logica.UnidadmedidaFacade;
/*      */ import BS.Produccion.Logica.VariedadFacade;
/*      */ import BS.Seguridad.Entidades.Usuario;
/*      */ import BS.Seguridad.Logica.UsuarioFacade;
/*      */ import java.io.File;
/*      */ import java.io.FileInputStream;
/*      */ import java.io.FileOutputStream;
/*      */ import java.io.IOException;
/*      */ import java.io.InputStream;
/*      */ import java.io.OutputStream;
/*      */ import java.math.BigDecimal;
/*      */ import java.math.RoundingMode;
/*      */ import java.util.ArrayList;
/*      */ import java.util.Calendar;
/*      */ import java.util.Date;
/*      */ import java.util.Iterator;
/*      */ import java.util.List;
/*      */ import javax.ejb.EJB;
/*      */ import javax.ejb.Stateless;
/*      */ import javax.faces.application.FacesMessage;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ @Stateless
/*      */ public class SeguimientoFacade
/*      */ {
/*      */   @EJB
/*      */   private UsuarioFacade usuarioFacade;
/*      */   @EJB
/*      */   private EmpleadoFacade empleadoFacade;
/*      */   @EJB
/*      */   private LibroempleadoFacade libroempleadoFacade;
/*      */   @EJB
/*      */   private LibrodecampoFacade librodecampoFacade;
/*      */   @EJB
/*      */   private ActividadFacade actividadFacade;
/*      */   @EJB
/*      */   private DetallelibroFacade detallelibroFacade;
/*      */   @EJB
/*      */   private ProductoFacade productoFacade;
/*      */   @EJB
/*      */   private VariablesproductoFacade variablesproductoFacade;
/*      */   @EJB
/*      */   private UnidadesvariableFacade unidadesvariableFacade;
/*      */   @EJB
/*      */   private VariablesFacade variablesFacade;
/*      */   @EJB
/*      */   private UnidadmedidaFacade unidadmedidaFacade;
/*      */   @EJB
/*      */   private EquiposFacade equiposFacade;
/*      */   @EJB
/*      */   private InsumoFacade insumoFacade;
/*      */   @EJB
/*      */   private KardexFacade kardexFacade;
/*      */   @EJB
/*      */   private ControlproductoFacade controlproductoFacade;
/*      */   @EJB
/*      */   private ControlvariableFacade controlvariableFacade;
/*      */   @EJB
/*      */   private ControlvarespeciesFacade controlvarespeciesFacade;
/*      */   @EJB
/*      */   private EstacionFacade estacionFacade;
/*      */   @EJB
/*      */   private PoaFacade poaFacade;
/*      */   @EJB
/*      */   private ProyectoFacade proyectoFacade;
/*      */   @EJB
/*      */   private VariedadFacade variedadFacade;
/*      */   @EJB
/*      */   private DetallekardexFacade detallekardexFacade;
/*      */   @EJB
/*      */   private LibrovariedadFacade librovariedadFacade;
/*      */   @EJB
/*      */   private EspecieFacade especieFacade;
/*      */   @EJB
/*      */   private TipocosechaFacade tipocosechaFacade;
/*      */   private Controlvariable controlVariableActual;
/*      */   private Usuario usuarioActual;
/*      */   
/*      */   public Boolean autentificaUsuario(String nombre, String password) {
/*  139 */     Boolean resultado = Boolean.valueOf(this.usuarioFacade.AutentificaWS(nombre, password));
/*  140 */     return resultado;
/*      */   }
/*      */   
/*      */   public String test(String nombre) {
/*  144 */     String resultado = "LLega a Seguimiento Facade " + nombre;
/*  145 */     return resultado;
/*      */   }
/*      */   
/*      */   public List<String> autentificaUsuarioWS2(String nombre, String password) {
/*  149 */     List<String> res = null;
/*  150 */     Usuario usuario = this.usuarioFacade.autentificaUsuarioWS(nombre, password);
/*  151 */     if (usuario != null && usuario.getUsername() != null) {
/*  152 */       res = new ArrayList<>();
/*  153 */       res.add(usuario.getId().toString());
/*  154 */       res.add(usuario.getUsername());
/*      */     } 
/*  156 */     return res;
/*      */   }
/*      */   
/*      */   public Integer autentificaUsuarioWS(String nombre, String password) {
/*  160 */     Integer res = Integer.valueOf(0);
/*  161 */     Usuario usuario = this.usuarioFacade.autentificaUsuarioWS(nombre, password);
/*  162 */     if (usuario != null && usuario.getUsername() != null) {
/*  163 */       res = Integer.valueOf(usuario.getId().intValue());
/*      */     }
/*  165 */     return res;
/*      */   }
/*      */   
/*      */   public List<Librodecampo> getLibrosAbiertosEmpleado(Integer idEmpleado) {
/*  169 */     List<Librodecampo> libros = new ArrayList<>();
/*  170 */     Empleado emp = (Empleado)this.empleadoFacade.find(idEmpleado);
/*  171 */     List<Libroempleado> librosEmp = this.libroempleadoFacade.findAbiertosByEmpleado(emp.getIdempleado());
/*  172 */     for (Libroempleado libroempleado : librosEmp) {
/*  173 */       Librodecampo libro = (Librodecampo)this.librodecampoFacade.find(libroempleado.getIdlibrocampo().getIdlibrocampo());
/*  174 */       libros.add(libro);
/*      */     } 
/*  176 */     return libros;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public Object[][] getLibrosAbiertosUsuarioArray(Integer idusuario) {
/*  208 */     Object[][] librosArr = (Object[][])null;
/*  209 */     Usuario usuario = (Usuario)this.usuarioFacade.find(Long.valueOf(idusuario.longValue()));
/*  210 */     if (usuario != null) {
/*  211 */       Empleado emp = (Empleado)this.empleadoFacade.find(usuario.getIdempleado());
/*  212 */       if (emp != null) {
/*  213 */         librosArr = getLibrosAbiertosEmpleadoArray(emp);
/*      */       }
/*      */     } 
/*  216 */     return librosArr;
/*      */   }
/*      */   
/*      */   public Object[][] getLibrosAbiertosEmpleadoArray(Empleado emp) {
/*  220 */     Object[][] librosArr = (Object[][])null;
/*  221 */     List<Librodecampo> libros = getLibrosAbiertosEmpleado(emp.getIdempleado());
/*  222 */     if (libros != null && !libros.isEmpty()) {
/*  223 */       librosArr = new Object[libros.size()][6];
/*  224 */       int in = 0;
/*  225 */       for (Librodecampo libro : libros) {
/*  226 */         librosArr[in][0] = libro.getIdlibrocampo();
/*  227 */         librosArr[in][1] = libro.getCodigolibrocampo();
/*  228 */         librosArr[in][2] = libro.getIdestacion().getIdestacion();
/*  229 */         librosArr[in][3] = libro.getCiclo();
/*  230 */         librosArr[in][4] = libro.getEstadolibrocampo();
/*  231 */         librosArr[in][5] = libro.getIdpoa().getSuperficiehapoa();
/*  232 */         in++;
/*      */       } 
/*      */     } 
/*  235 */     return librosArr;
/*      */   }
/*      */   
/*      */   public String getEstacion(Integer idestacion) {
/*  239 */     String nombre = null;
/*  240 */     Estacion estacion = (Estacion)this.estacionFacade.find(idestacion);
/*  241 */     if (estacion != null && estacion.getNombreestacion() != null) {
/*  242 */       nombre = estacion.getNombreestacion();
/*      */     }
/*  244 */     return nombre;
/*      */   }
/*      */   
/*      */   public Object[][] getActividades() {
/*  248 */     Object[][] actividadesArr = (Object[][])null;
/*  249 */     List<Actividad> actividades = this.actividadFacade.findbyEstado("AC");
/*  250 */     if (actividades != null && !actividades.isEmpty()) {
/*  251 */       actividadesArr = new Object[actividades.size()][3];
/*  252 */       int in = 0;
/*  253 */       for (Actividad act : actividades) {
/*  254 */         actividadesArr[in][0] = act.getIdactividad();
/*  255 */         actividadesArr[in][1] = act.getNombreactividad();
/*  256 */         actividadesArr[in][2] = act.getOrden();
/*  257 */         in++;
/*      */       } 
/*      */     } 
/*  260 */     return actividadesArr;
/*      */   }
/*      */   
/*      */   public Object[][] getSubactividades() {
/*  264 */     Object[][] detallesArr = (Object[][])null;
/*  265 */     List<Producto> subacts = this.productoFacade.findbyEstado("AC");
/*  266 */     if (subacts != null && !subacts.isEmpty()) {
/*  267 */       detallesArr = new Object[subacts.size()][4];
/*  268 */       int in = 0;
/*  269 */       for (Producto prod : subacts) {
/*  270 */         detallesArr[in][0] = prod.getIdproducto();
/*  271 */         detallesArr[in][1] = prod.getIdactividad().getIdactividad();
/*  272 */         detallesArr[in][2] = prod.getNombrerequisito();
/*  273 */         detallesArr[in][3] = prod.getOrden();
/*  274 */         in++;
/*      */       } 
/*      */     } 
/*  277 */     return detallesArr;
/*      */   }
/*      */   
/*      */   public Object[][] getDetallesLibro(Integer idLibro) {
/*  281 */     Object[][] detallesArr = (Object[][])null;
/*  282 */     List<Detallelibro> detalles = this.detallelibroFacade.findByIdLibro(idLibro.intValue());
/*  283 */     if (detalles != null && !detalles.isEmpty()) {
/*  284 */       detallesArr = new Object[detalles.size()][4];
/*  285 */       int in = 0;
/*  286 */       for (Detallelibro det : detalles) {
/*  287 */         detallesArr[in][0] = det.getIddetallelibro();
/*  288 */         detallesArr[in][1] = det.getIdlibrocampo().getIdlibrocampo();
/*  289 */         detallesArr[in][2] = det.getIdactividad();
/*  290 */         detallesArr[in][3] = det.getAnio();
/*  291 */         in++;
/*      */       } 
/*      */     } 
/*  294 */     return detallesArr;
/*      */   }
/*      */   
/*      */   public Object[][] getVariablesProducto() {
/*  298 */     Object[][] variablesProductoArr = (Object[][])null;
/*  299 */     List<Variablesproducto> variables = this.variablesproductoFacade.findbyEstado("AC");
/*  300 */     if (variables != null && !variables.isEmpty()) {
/*  301 */       variablesProductoArr = new Object[variables.size()][4];
/*  302 */       int in = 0;
/*  303 */       for (Variablesproducto varprod : variables) {
/*  304 */         BigDecimal valor = BigDecimal.ZERO;
/*  305 */         if (varprod.getValor() != null) {
/*  306 */           valor = varprod.getValor();
/*      */         }
/*  308 */         variablesProductoArr[in][0] = varprod.getIdvariable();
/*  309 */         variablesProductoArr[in][1] = varprod.getIdproducto().getIdproducto();
/*  310 */         variablesProductoArr[in][2] = varprod.getNombre();
/*  311 */         variablesProductoArr[in][3] = valor;
/*  312 */         in++;
/*      */       } 
/*      */     } 
/*  315 */     return variablesProductoArr;
/*      */   }
/*      */   
/*      */   public Object[][] getUnidadesVariables() {
/*  319 */     Object[][] unidadesVariablesArr = (Object[][])null;
/*  320 */     List<String> nombres = new ArrayList<>();
/*  321 */     List<Variablesproducto> variables = this.variablesproductoFacade.findbyEstado("AC");
/*  322 */     for (Variablesproducto var : variables) {
/*  323 */       String nombre = var.getNombre();
/*  324 */       if (!nombres.contains(nombre)) {
/*  325 */         nombres.add(nombre);
/*      */       }
/*      */     } 
/*  328 */     int j = 0;
/*  329 */     for (String nombre : nombres) {
/*  330 */       Variables var = this.variablesFacade.findByNombre(nombre);
/*  331 */       if (var != null) {
/*  332 */         List<Unidadesvariable> univar = this.unidadesvariableFacade.findByVariable(var.getIdvariable());
/*  333 */         j += univar.size(); continue;
/*      */       } 
/*  335 */       j++;
/*  336 */       if (nombre.equals("PRODUCCION") || nombre.equals("PLANTAS")) {
/*  337 */         j++;
/*      */       }
/*      */     } 
/*      */     
/*  341 */     if (j != 0) {
/*      */       
/*  343 */       int in = 0;
/*  344 */       unidadesVariablesArr = new Object[j][2];
/*  345 */       for (String nombre : nombres) {
/*  346 */         Variables var = this.variablesFacade.findByNombre(nombre);
/*  347 */         String unidad = "KILOS";
/*  348 */         if (var != null) {
/*  349 */           List<Unidadesvariable> univar = this.unidadesvariableFacade.findByVariable(var.getIdvariable());
/*  350 */           for (Unidadesvariable unidadesvariable : univar) {
/*  351 */             Unidadmedida unidadmedida = (Unidadmedida)this.unidadmedidaFacade.find(unidadesvariable.getIdunidadmedida().getIdunidadmedida());
/*  352 */             unidad = unidadmedida.getNombrecorto();
/*  353 */             unidadesVariablesArr[in][0] = nombre;
/*  354 */             unidadesVariablesArr[in][1] = unidad;
/*  355 */             in++;
/*      */           }  continue;
/*      */         } 
/*  358 */         if (nombre.equals("PRODUCCION")) {
/*  359 */           unidad = "KILOS";
/*  360 */           unidadesVariablesArr[in][0] = nombre;
/*  361 */           unidadesVariablesArr[in][1] = unidad;
/*  362 */           in++;
/*  363 */           unidad = "UNIDAD";
/*  364 */           unidadesVariablesArr[in][0] = nombre;
/*  365 */           unidadesVariablesArr[in][1] = unidad;
/*  366 */           in++; continue;
/*  367 */         }  if (nombre.equals("PLANTAS")) {
/*  368 */           unidad = "UNIDAD";
/*  369 */           unidadesVariablesArr[in][0] = nombre;
/*  370 */           unidadesVariablesArr[in][1] = unidad;
/*  371 */           in++; continue;
/*      */         } 
/*  373 */         unidadesVariablesArr[in][0] = nombre;
/*  374 */         unidadesVariablesArr[in][1] = unidad;
/*  375 */         in++;
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/*  380 */     return unidadesVariablesArr;
/*      */   }
/*      */   
/*      */   public Object[][] getEquipos() {
/*  384 */     Object[][] equiposArr = (Object[][])null;
/*  385 */     List<Equipos> equipos = this.equiposFacade.findAll();
/*  386 */     if (equipos != null && !equipos.isEmpty()) {
/*  387 */       equiposArr = new Object[equipos.size()][2];
/*  388 */       int in = 0;
/*  389 */       for (Equipos eq : equipos) {
/*  390 */         equiposArr[in][0] = eq.getNombre();
/*  391 */         equiposArr[in][1] = eq.getTipo();
/*  392 */         in++;
/*      */       } 
/*      */     } 
/*  395 */     return equiposArr;
/*      */   }
/*      */   
/*      */   public Object[][] getInsumos(int idEstacion) {
/*  399 */     Object[][] insumosArr = (Object[][])null;
/*  400 */     List<Insumo> insumos = this.insumoFacade.findbyIdEstacion(idEstacion);
/*  401 */     if (insumos != null && !insumos.isEmpty()) {
/*  402 */       insumosArr = new Object[insumos.size()][8];
/*  403 */       int in = 0;
/*  404 */       for (Insumo ins : insumos) {
/*  405 */         BigDecimal pres = BigDecimal.ONE;
/*  406 */         if (ins.getPresentacioninsumo() != null) {
/*  407 */           pres = ins.getPresentacioninsumo();
/*      */         }
/*  409 */         insumosArr[in][0] = ins.getIdinsumo();
/*  410 */         insumosArr[in][1] = ins.getIdestacion().getIdestacion();
/*  411 */         insumosArr[in][2] = ins.getDescripcioninsumo();
/*  412 */         insumosArr[in][3] = ins.getUnidad();
/*  413 */         insumosArr[in][4] = pres;
/*  414 */         insumosArr[in][5] = ins.getValorinsumo();
/*  415 */         Integer idkardex = Integer.valueOf(0);
/*  416 */         BigDecimal stock = BigDecimal.ZERO;
/*  417 */         if (ins.getIdkardex() != null) {
/*  418 */           idkardex = ins.getIdkardex();
/*  419 */           Kardex k = (Kardex)this.kardexFacade.find(idkardex);
/*  420 */           stock = k.getSaldo();
/*      */         } 
/*  422 */         insumosArr[in][6] = idkardex;
/*  423 */         insumosArr[in][7] = stock;
/*  424 */         in++;
/*      */       } 
/*      */     } 
/*  427 */     return insumosArr;
/*      */   }
/*      */   
/*      */   public Object[][] getControlesProducto(Integer idDetalleLibro) {
/*  431 */     Object[][] controlesArr = (Object[][])null;
/*  432 */     List<Controlproducto> controles = this.controlproductoFacade.findByidDetalle(idDetalleLibro.intValue());
/*  433 */     if (controles != null && !controles.isEmpty()) {
/*  434 */       controlesArr = new Object[controles.size()][4];
/*  435 */       int in = 0;
/*  436 */       for (Controlproducto cp : controles) {
/*  437 */         String estado = "-";
/*  438 */         if (cp.getEstadoControl() != null && !cp.getEstadoControl().isEmpty()) {
/*  439 */           estado = cp.getEstadoControl();
/*      */         }
/*  441 */         controlesArr[in][0] = cp.getIdcontrol();
/*  442 */         controlesArr[in][1] = cp.getIdproducto().getIdproducto();
/*  443 */         controlesArr[in][2] = cp.getIddetallelibro();
/*  444 */         controlesArr[in][3] = estado;
/*  445 */         in++;
/*      */       } 
/*      */     } 
/*  448 */     return controlesArr;
/*      */   }
/*      */   
/*      */   public Object[][] getEspeciesLibro(Integer idLibro) {
/*  452 */     Object[][] detallesArr = (Object[][])null;
/*  453 */     List<Librovariedad> especies = this.librovariedadFacade.findByLibro(idLibro);
/*  454 */     if (especies != null && !especies.isEmpty()) {
/*  455 */       detallesArr = new Object[especies.size()][3];
/*  456 */       int in = 0;
/*  457 */       for (Librovariedad lv : especies) {
/*  458 */         Integer idtipocos = Integer.valueOf(0);
/*  459 */         if (lv.getIdtipocosecha() != null) {
/*  460 */           idtipocos = lv.getIdtipocosecha().getIdtipocosecha();
/*      */         }
/*  462 */         detallesArr[in][0] = lv.getIdespecie().getIdespecie();
/*  463 */         detallesArr[in][1] = lv.getIdvariedad().getIdvariedad();
/*  464 */         detallesArr[in][2] = idtipocos;
/*  465 */         in++;
/*      */       } 
/*      */     } else {
/*  468 */       Librodecampo libro = (Librodecampo)this.librodecampoFacade.find(idLibro);
/*  469 */       Variedad var = (Variedad)this.variedadFacade.find(libro.getIdvariedad().getIdvariedad());
/*  470 */       Especie esp = (Especie)this.especieFacade.find(var.getIdespecie().getIdespecie());
/*  471 */       detallesArr = new Object[1][3];
/*  472 */       detallesArr[0][0] = esp.getIdespecie();
/*  473 */       detallesArr[0][1] = var.getIdvariedad();
/*  474 */       detallesArr[0][2] = Integer.valueOf(0);
/*      */     } 
/*  476 */     return detallesArr;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public Integer guardaControlVariable(int idlibro, Integer idusuario, int idcontrol, int idvariable, Double cantidadB, String descripcion, String observacion, String fecha, Double valor, Double total, String unidad, Integer idinsumo, String espvartip, byte[] fotoB, String nombreArchivo, Double superficie) {
/*  482 */     Integer idcontrolvariable = Integer.valueOf(0);
/*      */     try {
/*  484 */       Librodecampo libroActual = (Librodecampo)this.librodecampoFacade.find(Integer.valueOf(idlibro));
/*  485 */       this.controlVariableActual = new Controlvariable();
/*  486 */       Boolean puedeGuardar = Boolean.valueOf(true);
/*  487 */       if (idinsumo != null && idinsumo.intValue() != 0) {
/*  488 */         this.controlVariableActual.setIdinsumo(idinsumo);
/*  489 */         Insumo insumo = (Insumo)this.insumoFacade.find(idinsumo);
/*  490 */         if (insumo != null && insumo.getIdkardex() != null && insumo.getIdkardex().intValue() != 0) {
/*  491 */           Kardex kar = (Kardex)this.kardexFacade.find(insumo.getIdkardex());
/*  492 */           BigDecimal saldo = kar.getSaldo();
/*  493 */           BigDecimal cantidadB2 = BigDecimal.valueOf(cantidadB.doubleValue());
/*  494 */           if (cantidadB2.compareTo(saldo) > 0) {
/*  495 */             puedeGuardar = Boolean.valueOf(false);
/*  496 */             idcontrolvariable = Integer.valueOf(-1);
/*      */           } 
/*      */         } 
/*      */       } 
/*  500 */       if (puedeGuardar.booleanValue()) {
/*  501 */         String cantidad = cantidadB.toString();
/*  502 */         this.controlVariableActual.setCantidad(cantidad);
/*  503 */         this.controlVariableActual.setDescripcion(descripcion);
/*  504 */         this.controlVariableActual.setObservacion(observacion);
/*  505 */         Date fechaS = Utilidades.getDateFormatted(fecha, "dd-MM-yyyy");
/*  506 */         fechaS = Utilidades.trim(fechaS);
/*  507 */         this.controlVariableActual.setFechainicio(fechaS);
/*  508 */         this.controlVariableActual.setFechacumplimiento(fechaS);
/*  509 */         Controlproducto controlProd = (Controlproducto)this.controlproductoFacade.find(Integer.valueOf(idcontrol));
/*  510 */         this.controlVariableActual.setIdcontrol(controlProd);
/*  511 */         Variablesproducto variableProd = (Variablesproducto)this.variablesproductoFacade.find(Integer.valueOf(idvariable));
/*  512 */         this.controlVariableActual.setIdvariable(variableProd);
/*  513 */         this.usuarioActual = (Usuario)this.usuarioFacade.find(Long.valueOf(idusuario.longValue()));
/*  514 */         this.controlVariableActual.setIdusuario(this.usuarioActual);
/*      */ 
/*      */         
/*  517 */         if (variableProd.getNombre().equals("GUIA") || variableProd.getNombre().equals("CANTIDAD A BENEFICIAR"));
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  523 */         Poa poa = (Poa)this.poaFacade.find(libroActual.getIdpoa().getIdpoa());
/*      */ 
/*      */         
/*  526 */         this.controlVariableActual.setTotalvariable(BigDecimal.valueOf(total.doubleValue()).setScale(2, RoundingMode.HALF_UP));
/*  527 */         this.controlVariableActual.setIngresaHoy(Boolean.valueOf(true));
/*  528 */         this.controlVariableActual.setUnidad(unidad.toUpperCase());
/*  529 */         Unidadmedida um = this.unidadmedidaFacade.findByNombrelargoX(unidad.toUpperCase());
/*  530 */         if (um != null) {
/*  531 */           this.controlVariableActual.setIdunidad(um.getIdunidadmedida());
/*      */         }
/*  533 */         this.controlVariableActual.setSuperficie(BigDecimal.valueOf(superficie.doubleValue()));
/*  534 */         this.controlVariableActual.setEnstock(Boolean.valueOf(false));
/*  535 */         this.controlVariableActual.setMailenviado(Boolean.valueOf(false));
/*  536 */         this.controlvariableFacade.create(this.controlVariableActual);
/*  537 */         this.controlVariableActual.setAndroid(Boolean.valueOf(true));
/*  538 */         this.controlvariableFacade.edit(this.controlVariableActual);
/*  539 */         Controlproducto controlprod1 = null;
/*  540 */         List<Detallelibro> dets1 = this.detallelibroFacade.findByIdLibro(libroActual.getIdlibrocampo().intValue());
/*  541 */         for (Detallelibro det : dets1) {
/*  542 */           List<Controlproducto> controlesL = this.controlproductoFacade.findByDetLibroEstadoControl(det.getIddetallelibro(), "UL");
/*  543 */           for (Controlproducto cp : controlesL) {
/*  544 */             controlprod1 = cp;
/*      */           }
/*  546 */           if (controlprod1 != null) {
/*      */             break;
/*      */           }
/*      */         } 
/*  550 */         if (controlprod1 != null) {
/*  551 */           controlprod1.setEstadoControl("TI");
/*  552 */           this.controlproductoFacade.edit(controlprod1);
/*      */         } 
/*  554 */         controlProd.setFechacumplimiento(fechaS);
/*  555 */         controlProd.setEstadoControl("UL");
/*  556 */         this.controlproductoFacade.edit(controlProd);
/*  557 */         Controlproducto controlSig = null;
/*  558 */         for (Detallelibro det : dets1) {
/*  559 */           List<Controlproducto> controlesL = this.controlproductoFacade.findByDetLibroEstadoControl(det.getIddetallelibro(), "SI");
/*  560 */           for (Controlproducto cp : controlesL) {
/*  561 */             controlprod1 = cp;
/*      */           }
/*  563 */           if (controlprod1 != null) {
/*      */             break;
/*      */           }
/*      */         } 
/*  567 */         if (controlSig != null) {
/*  568 */           controlSig.setEstadoControl("TI");
/*  569 */           if (!tieneIngresoControles(controlSig).booleanValue()) {
/*  570 */             controlSig.setEstadoControl("");
/*      */           }
/*  572 */           this.controlproductoFacade.edit(controlSig);
/*      */         } 
/*  574 */         String tipoCosecha = "";
/*  575 */         Integer idvariedad = Integer.valueOf(0);
/*  576 */         if (espvartip != null && !espvartip.isEmpty()) {
/*  577 */           List<Integer> ids = new ArrayList<>();
/*  578 */           String temp = "";
/*  579 */           for (int x = 0; x < espvartip.length(); x++) {
/*  580 */             char letra = espvartip.charAt(x);
/*  581 */             if (letra != ',') {
/*  582 */               temp = temp + String.valueOf(letra);
/*      */             } else {
/*  584 */               ids.add(Integer.valueOf(temp));
/*  585 */               temp = "";
/*      */             } 
/*  587 */             if (x == espvartip.length() - 1) {
/*  588 */               ids.add(Integer.valueOf(temp));
/*      */             }
/*      */           } 
/*  591 */           Integer idespecie = Integer.valueOf(0);
/*      */           
/*  593 */           Integer idtipocos = Integer.valueOf(0);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */           
/*  604 */           if (!ids.isEmpty())
/*      */           {
/*  606 */             for (int i = 0; i < ids.size(); i++) {
/*      */               
/*  608 */               idespecie = ids.get(i);
/*  609 */               i++;
/*  610 */               idvariedad = ids.get(i);
/*  611 */               i++;
/*  612 */               idtipocos = ids.get(i);
/*      */               
/*  614 */               if (idtipocos.intValue() != 0) {
/*  615 */                 Tipocosecha tc = (Tipocosecha)this.tipocosechaFacade.find(idtipocos);
/*  616 */                 tipoCosecha = tc.getDescripcion();
/*      */               } 
/*  618 */               Boolean bool = guardaControlEsp2(this.controlVariableActual, idespecie.intValue(), idvariedad.intValue(), idtipocos);
/*      */             } 
/*      */           }
/*  621 */           idcontrolvariable = Integer.valueOf(1);
/*  622 */           if (this.controlVariableActual.getIdcontrolvariable() != null) {
/*  623 */             idcontrolvariable = Integer.valueOf(this.controlVariableActual.getIdcontrolvariable().intValue());
/*      */           }
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  631 */         Proyecto proyectoActual = (Proyecto)this.proyectoFacade.find(poa.getIdproyecto().getIdproyecto());
/*  632 */         Kardex k = null;
/*  633 */         if ("PERENNES".equals(proyectoActual.getDescripcion())) {
/*  634 */           k = guardarCambiosProductoPerennes(controlProd, libroActual, tipoCosecha, idvariedad);
/*      */         }
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  640 */         if (variableProd.getNombre().equals("GUIA")) {
/*  641 */           k = guardarCambiosProducto(controlProd, libroActual);
/*      */         }
/*  643 */         if (k != null) {
/*  644 */           this.controlVariableActual.setIdkardex(k.getIdkardex());
/*  645 */           this.controlvariableFacade.edit(this.controlVariableActual);
/*      */         } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */         
/*  682 */         if (fotoB != null && fotoB.length != 0) {
/*  683 */           if (nombreArchivo == null || nombreArchivo.isEmpty()) {
/*  684 */             nombreArchivo = fotoB.toString();
/*      */           }
/*  686 */           guardarArchivo(fotoB, controlProd, libroActual.getCodigolibrocampo(), nombreArchivo);
/*      */         } 
/*      */       } 
/*  689 */     } catch (Exception e) {
/*  690 */       e.printStackTrace();
/*      */     } 
/*  692 */     return idcontrolvariable;
/*      */   }
/*      */   
/*      */   public Kardex guardarCambiosProducto(Controlproducto controlActual, Librodecampo libroActual) {
/*  696 */     controlActual = (Controlproducto)this.controlproductoFacade.find(controlActual.getIdcontrol());
/*  697 */     Kardex kar = null;
/*  698 */     double cantidadelemento = 0.0D;
/*  699 */     if (!this.controlVariableActual.getIdvariable().getNombre().contains("JORNAL") && 
/*  700 */       !this.controlVariableActual.getIdvariable().getNombre().contains("EQUIPO") && 
/*  701 */       !this.controlVariableActual.getIdvariable().getNombre().contains("INSUMO")) {
/*  702 */       kar = this.kardexFacade.findByVariedadEstacionUnidadDetalleNoSaldo(libroActual.getIdvariedad().getIdvariedad().intValue(), libroActual.getIdestacion().getIdestacion().intValue(), this.controlVariableActual
/*  703 */           .getIdunidad(), "MATERIA PRIMA");
/*  704 */       if (kar == null) {
/*  705 */         kar = new Kardex();
/*  706 */         kar.setEstadokardex("AC");
/*  707 */         kar.setIdvariedad(libroActual.getIdvariedad());
/*  708 */         kar.setIdbodega(libroActual.getIdbodega());
/*  709 */         kar.setIdcategoria(libroActual.getIdcategoria());
/*  710 */         if (!this.controlVariableActual.getIdvariable().getNombre().equals("GUIA")) {
/*  711 */           kar.setDetalle(this.controlVariableActual.getIdvariable().getNombre());
/*      */         } else {
/*  713 */           kar.setDetalle("MATERIA PRIMA");
/*      */         } 
/*  715 */         kar.setIdestacion(libroActual.getIdestacion());
/*  716 */         kar.setUnidad(this.controlVariableActual.getUnidad());
/*  717 */         kar.setIdunidad(this.controlVariableActual.getIdunidad());
/*  718 */         kar.setUtilizado(Boolean.valueOf(true));
/*  719 */         kar.setIdusuario(Integer.valueOf(getUsuarioActual().getId().intValue()));
/*  720 */         this.kardexFacade.create(kar);
/*      */       } else {
/*  722 */         cantidadelemento = kar.getSaldo().doubleValue();
/*      */       } 
/*  724 */       Kardex kar2 = this.kardexFacade.findByVariedadEstacionUnidadDetalleNoSaldo(libroActual.getIdvariedad().getIdvariedad().intValue(), libroActual.getIdestacion().getIdestacion().intValue(), this.controlVariableActual
/*  725 */           .getIdunidad(), "MATERIA PRIMA");
/*  726 */       this.controlVariableActual.setIdkardex(kar2.getIdkardex());
/*  727 */       this.controlvariableFacade.edit(this.controlVariableActual);
/*  728 */       Detallekardex nuevo = new Detallekardex();
/*  729 */       nuevo.setIdkardex(kar);
/*  730 */       Double cantidadDet = Double.valueOf(this.controlVariableActual.getCantidad());
/*  731 */       cantidadelemento += cantidadDet.doubleValue();
/*  732 */       nuevo.setCantidaddetalle(BigDecimal.valueOf(cantidadDet.doubleValue()));
/*  733 */       nuevo.setEstadodetalle("AC");
/*  734 */       nuevo.setFechakardex(Calendar.getInstance().getTime());
/*  735 */       nuevo.setTipokardex(Integer.valueOf(1));
/*  736 */       nuevo.setValor(BigDecimal.valueOf(this.controlVariableActual.getTotalvariable().doubleValue()));
/*  737 */       nuevo.setDetalles("Aumenta Stock Materia Prima: " + libroActual.getCodigolibrocampo());
/*  738 */       nuevo.setIdusuario(Integer.valueOf(getUsuarioActual().getId().intValue()));
/*  739 */       nuevo.setIdlibrocampo(libroActual.getIdlibrocampo());
/*  740 */       nuevo.setFechacreacion(Calendar.getInstance().getTime());
/*  741 */       this.detallekardexFacade.create(nuevo);
/*  742 */       String kardex = nuevo.getIdkardex().getDetalle() + " ";
/*  743 */       String str1 = nuevo.getCantidaddetalle().setScale(2, RoundingMode.HALF_UP).toString();
/*      */     } 
/*  745 */     if (!this.controlVariableActual.getIdvariable().getNombre().contains("JORNAL") && 
/*  746 */       !this.controlVariableActual.getIdvariable().getNombre().contains("EQUIPO") && 
/*  747 */       !this.controlVariableActual.getIdvariable().getNombre().contains("INSUMO")) {
/*  748 */       kar.setSaldo(BigDecimal.valueOf(cantidadelemento));
/*  749 */       kar.setTotalingreso(BigDecimal.valueOf(cantidadelemento));
/*  750 */       this.kardexFacade.edit(kar);
/*  751 */       Variedad var = (Variedad)this.variedadFacade.find(kar.getIdvariedad().getIdvariedad());
/*  752 */       String variedad = var.getDescripcionvariedad();
/*  753 */       Especie esp = (Especie)this.especieFacade.find(var.getIdespecie().getIdespecie());
/*  754 */       String especie = esp.getNombrevulgarespece();
/*  755 */       String str1 = kar.getIdestacion().getNombreestacion();
/*      */     } 
/*  757 */     return kar;
/*      */   }
/*      */   
/*      */   public Boolean tieneIngresoControles(Controlproducto controlproducto) {
/*  761 */     Boolean tiene = Boolean.valueOf(false);
/*  762 */     List<Controlvariable> variables = this.controlvariableFacade.findByIdControlProd(controlproducto.getIdcontrol().intValue());
/*  763 */     Iterator<Controlvariable> iterator = variables.iterator(); if (iterator.hasNext()) { Controlvariable controlvariable = iterator.next();
/*  764 */       tiene = Boolean.valueOf(true); }
/*      */ 
/*      */     
/*  767 */     return tiene;
/*      */   }
/*      */   
/*      */   public Kardex guardarCambiosProductoPerennes(Controlproducto controlActual, Librodecampo libroActual, String tipoCosecha, Integer idVariedad) {
/*  771 */     controlActual = (Controlproducto)this.controlproductoFacade.find(controlActual.getIdcontrol());
/*  772 */     Kardex kar = null;
/*  773 */     double cantidadelemento = 0.0D;
/*  774 */     if (controlActual.getIdproducto().getEnlace().equals("KA") && 
/*      */ 
/*      */       
/*  777 */       !this.controlVariableActual.getIdvariable().getNombre().contains("JORNAL") && 
/*  778 */       !this.controlVariableActual.getIdvariable().getNombre().contains("EQUIPO") && 
/*  779 */       !this.controlVariableActual.getIdvariable().getNombre().contains("INSUMO")) {
/*  780 */       String unidadVar = this.controlVariableActual.getUnidad();
/*  781 */       Poa poa = (Poa)this.poaFacade.find(libroActual.getIdpoa().getIdpoa());
/*      */       
/*  783 */       Variedad var = (Variedad)this.variedadFacade.find(idVariedad);
/*  784 */       kar = this.kardexFacade.findByVariedadEstacionUnidadDetalleNoSaldo(idVariedad.intValue(), libroActual.getIdestacion().getIdestacion().intValue(), this.controlVariableActual
/*  785 */           .getIdunidad(), tipoCosecha);
/*      */ 
/*      */       
/*  788 */       if (kar == null) {
/*  789 */         kar = new Kardex();
/*  790 */         kar.setEstadokardex("AC");
/*  791 */         kar.setIdvariedad(var);
/*  792 */         kar.setIdbodega(libroActual.getIdbodega());
/*  793 */         kar.setIdcategoria(libroActual.getIdcategoria());
/*      */         
/*  795 */         kar.setDetalle(tipoCosecha);
/*  796 */         kar.setIdestacion(libroActual.getIdestacion());
/*  797 */         kar.setUnidad(this.controlVariableActual.getUnidad());
/*  798 */         kar.setIdunidad(this.controlVariableActual.getIdunidad());
/*  799 */         kar.setUtilizado(Boolean.valueOf(true));
/*  800 */         kar.setIdusuario(Integer.valueOf(getUsuarioActual().getId().intValue()));
/*  801 */         if (libroActual == null || libroActual.getIdlibrocampo() == null || libroActual.getIdlibrocampo().intValue() != 0);
/*      */ 
/*      */         
/*  804 */         this.kardexFacade.create(kar);
/*      */       }
/*      */       else {
/*      */         
/*  808 */         cantidadelemento = kar.getSaldo().doubleValue();
/*      */       } 
/*  810 */       Kardex kar2 = this.kardexFacade.findByVariedadEstacionUnidadDetalleNoSaldo(idVariedad.intValue(), libroActual.getIdestacion().getIdestacion().intValue(), this.controlVariableActual
/*  811 */           .getIdunidad(), tipoCosecha);
/*  812 */       this.controlVariableActual.setIdkardex(kar2.getIdkardex());
/*  813 */       this.controlvariableFacade.edit(this.controlVariableActual);
/*  814 */       Detallekardex nuevo = new Detallekardex();
/*  815 */       nuevo.setIdkardex(kar);
/*      */       
/*  817 */       Double cantidadDet = Double.valueOf(this.controlVariableActual.getCantidad());
/*  818 */       cantidadelemento += cantidadDet.doubleValue();
/*  819 */       nuevo.setCantidaddetalle(BigDecimal.valueOf(cantidadDet.doubleValue()));
/*  820 */       nuevo.setEstadodetalle("AC");
/*  821 */       nuevo.setFechakardex(Calendar.getInstance().getTime());
/*  822 */       nuevo.setTipokardex(Integer.valueOf(1));
/*  823 */       nuevo.setValor(BigDecimal.valueOf(this.controlVariableActual.getTotalvariable().doubleValue()));
/*  824 */       nuevo.setDetalles("Aumenta Stock Producción en Perennes: " + libroActual.getCodigolibrocampo());
/*  825 */       nuevo.setIdusuario(Integer.valueOf(getUsuarioActual().getId().intValue()));
/*  826 */       nuevo.setIdlibrocampo(libroActual.getIdlibrocampo());
/*  827 */       nuevo.setFechacreacion(Calendar.getInstance().getTime());
/*  828 */       this.detallekardexFacade.create(nuevo);
/*  829 */       String kardex = nuevo.getIdkardex().getDetalle() + " ";
/*  830 */       String str1 = nuevo.getCantidaddetalle().setScale(2, RoundingMode.HALF_UP).toString();
/*      */     } 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  844 */     if (!this.controlVariableActual.getIdvariable().getNombre().contains("JORNAL") && 
/*  845 */       !this.controlVariableActual.getIdvariable().getNombre().contains("EQUIPO") && 
/*  846 */       !this.controlVariableActual.getIdvariable().getNombre().contains("INSUMO") && 
/*  847 */       controlActual.getIdproducto().getEnlace().equals("KA")) {
/*  848 */       kar.setSaldo(BigDecimal.valueOf(cantidadelemento));
/*  849 */       kar.setTotalingreso(BigDecimal.valueOf(cantidadelemento));
/*  850 */       this.kardexFacade.edit(kar);
/*      */     } 
/*      */     
/*  853 */     if (controlActual.getIdproducto().getNombrerequisito().equals("ALMACENAMIENTO")) {
/*  854 */       BigDecimal cantProd = BigDecimal.ZERO;
/*  855 */       if (libroActual.getCantProd() != null) {
/*  856 */         cantProd = libroActual.getCantProd();
/*      */       }
/*      */       
/*  859 */       cantProd = cantProd.add(BigDecimal.valueOf(cantidadelemento));
/*  860 */       libroActual.setCantProd(cantProd);
/*  861 */       this.librodecampoFacade.edit(libroActual);
/*      */     } 
/*  863 */     return kar;
/*      */   }
/*      */   
/*      */   private void guardarArchivo(byte[] fotoB, Controlproducto controlproducto, String codigolibrocampo, String nombreOriginal) {
/*      */     try {
/*  868 */       File directorio = new File("/opt/documentosINIAP/" + codigolibrocampo);
/*  869 */       directorio.mkdirs();
/*      */       
/*  871 */       String nombre = "";
/*  872 */       nombre = nombreOriginal;
/*  873 */       if (nombreOriginal.indexOf(".") != 0) {
/*  874 */         nombre = nombreOriginal.substring(0, nombreOriginal.indexOf("."));
/*      */       }
/*  876 */       OutputStream out = null;
/*  877 */       String fileName = controlproducto.getIdproducto().getIdproducto().toString();
/*  878 */       FileOutputStream fileOuputStream = new FileOutputStream(new File(directorio.getPath() + "/" + fileName + "_" + nombre + ".jpg"));
/*  879 */       fileOuputStream.write(fotoB);
/*  880 */       fileOuputStream.close();
/*      */ 
/*      */       
/*  883 */       controlproducto.setEstadoescaneo("CU");
/*  884 */       Integer cant = Integer.valueOf(0);
/*  885 */       List<File> files = new ArrayList<>();
/*  886 */       for (File archivos : directorio.listFiles()) {
/*  887 */         if (archivos.getName().startsWith(controlproducto.getIdproducto().getIdproducto() + "_")) {
/*  888 */           Integer integer1 = cant, integer2 = cant = Integer.valueOf(cant.intValue() + 1);
/*      */         }
/*      */       } 
/*  891 */       controlproducto.setCantidadAdjuntos(cant);
/*  892 */       this.controlproductoFacade.edit(controlproducto);
/*      */       
/*  894 */       String dirFoto = directorio.getPath() + "/" + fileName + "_" + nombre + ".jpg";
/*  895 */       String nombreFoto = nombre + ".jpg";
/*  896 */       this.controlVariableActual.setDirfoto(dirFoto);
/*  897 */       this.controlVariableActual.setNombrefoto(nombreFoto);
/*  898 */       this.controlvariableFacade.edit(this.controlVariableActual);
/*  899 */     } catch (IOException ex) {
/*  900 */       ex.printStackTrace();
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private void guardarArchivo(File foto, Controlproducto controlproducto, String codigolibrocampo) {
/*      */     try {
/*  907 */       InputStream targetStream = new FileInputStream(foto);
/*  908 */       copyFile(codigolibrocampo, controlproducto.getIdproducto().getIdproducto().toString(), targetStream, "image/jpg", foto.getName());
/*  909 */       controlproducto.setEstadoescaneo("CU");
/*  910 */       Integer cant = Integer.valueOf(0);
/*  911 */       File directorio = new File("/opt/documentosINIAP/" + codigolibrocampo);
/*  912 */       List<File> files = new ArrayList<>();
/*  913 */       for (File archivos : directorio.listFiles()) {
/*  914 */         if (archivos.getName().startsWith(controlproducto.getIdproducto().getIdproducto() + "_")) {
/*  915 */           Integer integer1 = cant, integer2 = cant = Integer.valueOf(cant.intValue() + 1);
/*      */         }
/*      */       } 
/*  918 */       controlproducto.setCantidadAdjuntos(cant);
/*  919 */       this.controlproductoFacade.edit(controlproducto);
/*  920 */       Utilidades.Mensaje(FacesMessage.SEVERITY_INFO, "Documentos", "Archivo cargado con éxito!");
/*  921 */     } catch (IOException ex) {
/*  922 */       ex.printStackTrace();
/*      */     } 
/*      */   }
/*      */   
/*      */   public Object[][] getEspecies() {
/*  927 */     Object[][] especiesArr = (Object[][])null;
/*  928 */     List<Especie> especies = this.especieFacade.findbyEstado("AC");
/*  929 */     if (especies != null && !especies.isEmpty()) {
/*  930 */       especiesArr = new Object[especies.size()][2];
/*  931 */       int in = 0;
/*  932 */       for (Especie esp : especies) {
/*  933 */         especiesArr[in][0] = esp.getIdespecie();
/*  934 */         especiesArr[in][1] = esp.getNombrevulgarespece();
/*  935 */         in++;
/*      */       } 
/*      */     } 
/*  938 */     return especiesArr;
/*      */   }
/*      */   
/*      */   public Object[][] getVariedades() {
/*  942 */     Object[][] variedadesArr = (Object[][])null;
/*  943 */     List<Variedad> variedades = this.variedadFacade.findbyEstado("AC");
/*  944 */     if (variedades != null && !variedades.isEmpty()) {
/*  945 */       variedadesArr = new Object[variedades.size()][2];
/*  946 */       int in = 0;
/*  947 */       for (Variedad esp : variedades) {
/*  948 */         variedadesArr[in][0] = esp.getIdvariedad();
/*  949 */         variedadesArr[in][1] = esp.getDescripcionvariedad();
/*  950 */         in++;
/*      */       } 
/*      */     } 
/*  953 */     return variedadesArr;
/*      */   }
/*      */   
/*      */   public Object[][] getTiposCosecha() {
/*  957 */     Object[][] tiposCosArr = (Object[][])null;
/*  958 */     List<Tipocosecha> tiposCos = this.tipocosechaFacade.findbyEstado("AC");
/*  959 */     if (tiposCos != null && !tiposCos.isEmpty()) {
/*  960 */       tiposCosArr = new Object[tiposCos.size()][2];
/*  961 */       int in = 0;
/*  962 */       for (Tipocosecha tc : tiposCos) {
/*  963 */         tiposCosArr[in][0] = tc.getIdtipocosecha();
/*  964 */         tiposCosArr[in][1] = tc.getDescripcion();
/*  965 */         in++;
/*      */       } 
/*      */     } 
/*  968 */     return tiposCosArr;
/*      */   }
/*      */   
/*      */   private void copyFile(String codigolibro, String fileName, InputStream in, String extension, String nombreOriginal) {
/*      */     try {
/*  973 */       File directorio = new File("/opt/documentosINIAP/" + codigolibro);
/*  974 */       directorio.mkdirs();
/*  975 */       String nombre = "";
/*  976 */       nombre = nombreOriginal.substring(0, nombreOriginal.indexOf("."));
/*  977 */       OutputStream out = null;
/*  978 */       if (extension.equals("application/pdf")) {
/*  979 */         out = new FileOutputStream(new File(directorio.getPath() + "/" + fileName + "_" + nombre + ".pdf"));
/*  980 */       } else if (extension.equals("image/jpg")) {
/*  981 */         out = new FileOutputStream(new File(directorio.getPath() + "/" + fileName + "_" + nombre + ".jpg"));
/*  982 */       } else if (extension.equals("image/jpeg")) {
/*  983 */         out = new FileOutputStream(new File(directorio.getPath() + "/" + fileName + "_" + nombre + ".jpg"));
/*  984 */       } else if (extension.equals("application/vnd.openxmlformats-officedocument.wordprocessingml.document")) {
/*  985 */         out = new FileOutputStream(new File(directorio.getPath() + "/" + fileName + "_" + nombre + ".docx"));
/*  986 */       } else if (extension.equals("application/vnd.openxmlformats-officedocument.presentationml.presentation")) {
/*  987 */         out = new FileOutputStream(new File(directorio.getPath() + "/" + fileName + "_" + nombre + ".pptx"));
/*  988 */       } else if (extension.equals("application/msword")) {
/*  989 */         out = new FileOutputStream(new File(directorio.getPath() + "/" + fileName + "_" + nombre + ".doc"));
/*  990 */       } else if (extension.equals("application/vnd.ms-excel")) {
/*  991 */         out = new FileOutputStream(new File(directorio.getPath() + "/" + fileName + "_" + nombre + ".xls"));
/*  992 */       } else if (extension.equals("application/vnd.oasis.opendocument.spreadsheet")) {
/*  993 */         out = new FileOutputStream(new File(directorio.getPath() + "/" + fileName + "_" + nombre + ".ods"));
/*  994 */       } else if (extension.equals("application/vnd.oasis.opendocument.text")) {
/*  995 */         out = new FileOutputStream(new File(directorio.getPath() + "/" + fileName + "_" + nombre + ".odt"));
/*  996 */       } else if (extension.equals("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet")) {
/*  997 */         out = new FileOutputStream(new File(directorio.getPath() + "/" + fileName + "_" + nombre + ".xlsx"));
/*  998 */       } else if (extension.equals("application/vnd.oasis.opendocument.presentation")) {
/*  999 */         out = new FileOutputStream(new File(directorio.getPath() + "/" + fileName + "_" + nombre + ".odp"));
/* 1000 */       } else if (extension.equals("application/vnd.ms-powerpoint")) {
/* 1001 */         out = new FileOutputStream(new File(directorio.getPath() + "/" + fileName + "_" + nombre + ".ppt"));
/*      */       } else {
/* 1003 */         out = new FileOutputStream(new File(directorio.getPath() + "/" + fileName + "_" + nombre + ".png"));
/*      */       } 
/*      */       
/* 1006 */       int read = 0;
/* 1007 */       byte[] bytes = new byte[1024];
/*      */       
/* 1009 */       while ((read = in.read(bytes)) != -1) {
/* 1010 */         out.write(bytes, 0, read);
/*      */       }
/*      */       
/* 1013 */       in.close();
/* 1014 */       out.flush();
/* 1015 */       out.close();
/*      */     }
/* 1017 */     catch (IOException e) {
/* 1018 */       e.printStackTrace();
/*      */     } 
/*      */   }
/*      */   
/*      */   public Boolean guardaControlEsp2(Controlvariable controlVariable, int idespecie, int idvariedad, Integer idtipocosecha) {
/* 1023 */     Boolean guarda = Boolean.valueOf(false);
/*      */     
/*      */     try {
/* 1026 */       Controlvarespecies controlvarespecies = new Controlvarespecies();
/* 1027 */       controlvarespecies.setIdcontrolvariable(controlVariable);
/* 1028 */       controlvarespecies.setIdespecie(idespecie);
/* 1029 */       controlvarespecies.setIdvariedad(idvariedad);
/* 1030 */       if (idtipocosecha != null) {
/* 1031 */         controlvarespecies.setIdtipocosecha(idtipocosecha.intValue());
/*      */       }
/* 1033 */       controlvarespecies.setAndroid(Boolean.valueOf(true));
/* 1034 */       this.controlvarespeciesFacade.create(controlvarespecies);
/* 1035 */       guarda = Boolean.valueOf(true);
/* 1036 */     } catch (Exception e) {
/* 1037 */       e.printStackTrace();
/*      */     } 
/* 1039 */     return guarda;
/*      */   }
/*      */   
/*      */   public Boolean guardaControlEsp(Integer idcontrolvariable, int idespecie, int idvariedad, Integer idtipocosecha) {
/* 1043 */     Boolean guarda = Boolean.valueOf(false);
/*      */     try {
/* 1045 */       Controlvariable controlVariable = (Controlvariable)this.controlvariableFacade.find(Long.valueOf(idcontrolvariable.longValue()));
/* 1046 */       Controlvarespecies controlvarespecies = new Controlvarespecies();
/* 1047 */       controlvarespecies.setIdcontrolvariable(controlVariable);
/* 1048 */       controlvarespecies.setIdespecie(idespecie);
/* 1049 */       controlvarespecies.setIdvariedad(idvariedad);
/* 1050 */       if (idtipocosecha != null) {
/* 1051 */         controlvarespecies.setIdtipocosecha(idtipocosecha.intValue());
/*      */       }
/* 1053 */       controlvarespecies.setAndroid(Boolean.valueOf(true));
/* 1054 */       this.controlvarespeciesFacade.create(controlvarespecies);
/* 1055 */       guarda = Boolean.valueOf(true);
/* 1056 */     } catch (Exception e) {
/* 1057 */       e.printStackTrace();
/*      */     } 
/* 1059 */     return guarda;
/*      */   }
/*      */   
/*      */   public Controlvariable getControlVariableActual() {
/* 1063 */     return this.controlVariableActual;
/*      */   }
/*      */   
/*      */   public void setControlVariableActual(Controlvariable controlVariableActual) {
/* 1067 */     this.controlVariableActual = controlVariableActual;
/*      */   }
/*      */   
/*      */   public Usuario getUsuarioActual() {
/* 1071 */     return this.usuarioActual;
/*      */   }
/*      */   
/*      */   public void setUsuarioActual(Usuario usuarioActual) {
/* 1075 */     this.usuarioActual = usuarioActual;
/*      */   }
/*      */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Seguimiento\Logica\SeguimientoFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */