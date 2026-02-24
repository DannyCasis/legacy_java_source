/*     */ package BS.WS.Logica;
/*     */ 
/*     */ import BS.Seguimiento.Logica.SeguimientoFacade;
/*     */ import javax.ejb.EJB;
/*     */ import javax.ejb.LocalBean;
/*     */ import javax.ejb.Stateless;
/*     */ import javax.jws.WebMethod;
/*     */ import javax.jws.WebParam;
/*     */ import javax.jws.WebService;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ @WebService
/*     */ @Stateless
/*     */ @LocalBean
/*     */ public class AdminSeguimiento
/*     */ {
/*     */   @EJB
/*     */   private SeguimientoFacade seguimientoFacade;
/*     */   
/*     */   @WebMethod(operationName = "hello")
/*     */   public String hello(@WebParam(name = "name") String txt) {
/*  35 */     return "Hello " + txt + " !";
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @WebMethod(operationName = "hello2")
/*     */   public String hello2(@WebParam(name = "name") String nombre) {
/*  45 */     return this.seguimientoFacade.test(nombre);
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
/*     */   @WebMethod(operationName = "autentificausuarioi")
/*     */   public Integer autentificausuarioi(@WebParam(name = "nombre") String nombre, @WebParam(name = "password") String password) {
/*  58 */     return this.seguimientoFacade.autentificaUsuarioWS(nombre, password);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @WebMethod(operationName = "librosabiertosempleado")
/*     */   public Object[][] librosabiertosempleado(@WebParam(name = "idusuario") int idusuario) {
/*  69 */     return this.seguimientoFacade.getLibrosAbiertosUsuarioArray(Integer.valueOf(idusuario));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @WebMethod(operationName = "nombreestacion")
/*     */   public String estacion(@WebParam(name = "idestacion") int idestacion) {
/*  79 */     return this.seguimientoFacade.getEstacion(Integer.valueOf(idestacion));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @WebMethod(operationName = "actividades")
/*     */   public Object[][] actividades() {
/*  88 */     return this.seguimientoFacade.getActividades();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @WebMethod(operationName = "subactividades")
/*     */   public Object[][] subactividades() {
/*  97 */     return this.seguimientoFacade.getSubactividades();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @WebMethod(operationName = "detalleslibro")
/*     */   public Object[][] detalleslibro(@WebParam(name = "idlibro") int idlibro) {
/* 107 */     return this.seguimientoFacade.getDetallesLibro(Integer.valueOf(idlibro));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @WebMethod(operationName = "variablesProducto")
/*     */   public Object[][] variablesProducto() {
/* 116 */     return this.seguimientoFacade.getVariablesProducto();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @WebMethod(operationName = "unidadesVariables")
/*     */   public Object[][] unidadesVariables() {
/* 125 */     return this.seguimientoFacade.getUnidadesVariables();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @WebMethod(operationName = "equipos")
/*     */   public Object[][] equipos() {
/* 134 */     return this.seguimientoFacade.getEquipos();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @WebMethod(operationName = "insumos")
/*     */   public Object[][] insumos(@WebParam(name = "idEstacion") int idEstacion) {
/* 144 */     return this.seguimientoFacade.getInsumos(idEstacion);
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @WebMethod(operationName = "controlesProducto")
/*     */   public Object[][] controlesProducto(@WebParam(name = "idDetalleLibro") int idDetalleLibro) {
/* 154 */     return this.seguimientoFacade.getControlesProducto(Integer.valueOf(idDetalleLibro));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @WebMethod(operationName = "especieslibro")
/*     */   public Object[][] especieslibro(@WebParam(name = "idlibro") int idlibro) {
/* 164 */     return this.seguimientoFacade.getEspeciesLibro(Integer.valueOf(idlibro));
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
/*     */ 
/*     */   
/*     */   @WebMethod(operationName = "recibeseguimiento")
/*     */   public Integer recibeseguimiento(@WebParam(name = "idlibro") int idlibro, @WebParam(name = "idusuario") int idusuario, @WebParam(name = "idcontrol") int idcontrol, @WebParam(name = "idvariable") int idvariable, @WebParam(name = "cantidad") Double cantidad, @WebParam(name = "descripcion") String descripcion, @WebParam(name = "observacion") String observacion, @WebParam(name = "fecha") String fecha, @WebParam(name = "valor") Double valor, @WebParam(name = "total") Double total, @WebParam(name = "unidad") String unidad, @WebParam(name = "idinsumo") Integer idinsumo, @WebParam(name = "espvartip2") String espvartip2, @WebParam(name = "foto") byte[] foto, @WebParam(name = "nombreArchivo") String nombreArchivo, @WebParam(name = "superficie") Double superficie) {
/* 194 */     return this.seguimientoFacade.guardaControlVariable(idlibro, Integer.valueOf(idusuario), idcontrol, idvariable, cantidad, descripcion, observacion, fecha, valor, total, unidad, idinsumo, espvartip2, foto, nombreArchivo, superficie);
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
/*     */   @WebMethod(operationName = "seguimientoespecies")
/*     */   public Boolean seguimientoespecies(@WebParam(name = "idcontrolvariable") int idcontrolvariable, @WebParam(name = "idespecie") int idespecie, @WebParam(name = "idvariedad") int idvariedad, @WebParam(name = "idtipocosecha") int idtipocosecha) {
/* 209 */     return this.seguimientoFacade.guardaControlEsp(Integer.valueOf(idcontrolvariable), idespecie, idvariedad, Integer.valueOf(idtipocosecha));
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @WebMethod(operationName = "especies")
/*     */   public Object[][] especies() {
/* 218 */     return this.seguimientoFacade.getEspecies();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @WebMethod(operationName = "variedades")
/*     */   public Object[][] variedades() {
/* 227 */     return this.seguimientoFacade.getVariedades();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   @WebMethod(operationName = "tiposcosecha")
/*     */   public Object[][] tiposcosecha() {
/* 236 */     return this.seguimientoFacade.getTiposCosecha();
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\WS\Logica\AdminSeguimiento.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */