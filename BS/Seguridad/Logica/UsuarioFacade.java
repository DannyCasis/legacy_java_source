/*     */ package BS.Seguridad.Logica;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import BS.Seguridad.Entidades.Opcion;
/*     */ import BS.Seguridad.Entidades.Perfil;
/*     */ import BS.Seguridad.Entidades.Perfilopcion;
/*     */ import BS.Seguridad.Entidades.Perfilusuario;
/*     */ import BS.Seguridad.Entidades.Usuario;
/*     */ import java.math.BigInteger;
/*     */ import java.security.SecureRandom;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Collection;
/*     */ import java.util.Collections;
/*     */ import java.util.Comparator;
/*     */ import java.util.List;
/*     */ import javax.ejb.EJB;
/*     */ import javax.ejb.Stateless;
/*     */ import javax.faces.application.FacesMessage;
/*     */ import javax.faces.context.FacesContext;
/*     */ import javax.faces.model.SelectItem;
/*     */ import javax.persistence.EntityManager;
/*     */ import javax.persistence.PersistenceContext;
/*     */ import javax.persistence.Query;
/*     */ import javax.servlet.http.HttpServletRequest;
/*     */ import javax.servlet.http.HttpSession;
/*     */ import org.primefaces.model.menu.DefaultMenuItem;
/*     */ import org.primefaces.model.menu.DefaultMenuModel;
/*     */ import org.primefaces.model.menu.DefaultSeparator;
/*     */ import org.primefaces.model.menu.DefaultSubMenu;
/*     */ import org.primefaces.model.menu.MenuElement;
/*     */ import org.primefaces.model.menu.MenuModel;
/*     */ 
/*     */ @Stateless
/*     */ public class UsuarioFacade
/*     */   extends AbstractFacade<Usuario> {
/*     */   @PersistenceContext(unitName = "INIAP")
/*     */   private EntityManager em;
/*     */   @EJB
/*     */   private AuditoriaFacade auditoriaFacade;
/*     */   @EJB
/*     */   private PerfilopcionFacade perfilopcionFacade;
/*     */   @EJB
/*     */   private OpcionFacade opcionFacade;
/*     */   private int intentos;
/*     */   private boolean autentificado;
/*     */   private Collection<Perfilusuario> perfilesBase;
/*     */   
/*     */   protected EntityManager getEntityManager() {
/*  49 */     return this.em;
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
/*     */   public Collection<Perfilusuario> getPerfilesBase() {
/*  64 */     return this.perfilesBase;
/*     */   }
/*     */   
/*     */   public void setPerfilesBase(Collection<Perfilusuario> perfilesBase) {
/*  68 */     this.perfilesBase = perfilesBase;
/*     */   }
/*     */   
/*     */   public boolean isAutentificado() {
/*  72 */     return this.autentificado;
/*     */   }
/*     */   
/*     */   public void setAutentificado(boolean autentificado) {
/*  76 */     this.autentificado = autentificado;
/*     */   }
/*     */   
/*     */   public int getIntentos() {
/*  80 */     return this.intentos;
/*     */   }
/*     */   
/*     */   public void setIntentos(int intentos) {
/*  84 */     this.intentos = intentos;
/*     */   }
/*     */   
/*     */   public UsuarioFacade() {
/*  88 */     super(Usuario.class);
/*     */   }
/*     */   
/*     */   public Usuario findByUserName(String userName) {
/*     */     try {
/*  93 */       Query query = this.em.createNamedQuery("Usuario.findByUsername");
/*  94 */       query.setParameter("username", userName.toLowerCase());
/*  95 */       return (Usuario)query.getSingleResult();
/*  96 */     } catch (Exception e) {
/*  97 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Usuario> findByEstado(boolean estado) {
/* 104 */     Query query = this.em.createNamedQuery("Usuario.findByEstado");
/* 105 */     query.setParameter("estado", Boolean.valueOf(estado));
/* 106 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Usuario> findByIdempleado(Integer idempleado) {
/* 110 */     Query query = this.em.createNamedQuery("Usuario.findByIdempleado");
/* 111 */     query.setParameter("idempleado", idempleado);
/* 112 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboUsuario() {
/* 116 */     SelectItem[] datosusuario = null;
/* 117 */     List<Usuario> usuarios = findByEstado(true);
/* 118 */     if (!usuarios.isEmpty()) {
/* 119 */       datosusuario = new SelectItem[usuarios.size()];
/* 120 */       int i = 0;
/* 121 */       for (Usuario usuario : usuarios) {
/* 122 */         datosusuario[i++] = new SelectItem(usuario.getId(), usuario.getUsername());
/*     */       }
/*     */     } 
/*     */     
/* 126 */     usuarios = null;
/* 127 */     return datosusuario;
/*     */   }
/*     */ 
/*     */   
/*     */   public SelectItem[] getComboUsuarioNombre() {
/* 132 */     SelectItem[] datosusuario = null;
/* 133 */     List<Usuario> usuarios = findByEstado(true);
/* 134 */     if (!usuarios.isEmpty()) {
/* 135 */       datosusuario = new SelectItem[usuarios.size()];
/* 136 */       int i = 0;
/* 137 */       for (Usuario usuario : usuarios) {
/* 138 */         datosusuario[i++] = new SelectItem(usuario.getUsername().toLowerCase(), usuario.getUsername());
/*     */       }
/*     */     } 
/*     */     
/* 142 */     return datosusuario;
/*     */   }
/*     */   
/*     */   public boolean Autentifica(String nombre, String password) {
/* 146 */     this.intentos++;
/* 147 */     setAutentificado(false);
/* 148 */     if (this.intentos < 5) {
/* 149 */       Usuario usu = findByUserName(nombre);
/* 150 */       Boolean loggedIn = Boolean.valueOf(false);
/* 151 */       setAutentificado(false);
/* 152 */       if (usu != null) {
/* 153 */         if (usu.getEstado()) {
/* 154 */           if (Utilidades.CypherSHA512(password).equals(usu.getClave())) {
/* 155 */             this.perfilesBase = usu.getPerfilusuarioCollection();
/*     */             
/* 157 */             this.intentos = 0;
/* 158 */             setAutentificado(true);
/* 159 */             return true;
/*     */           } 
/* 161 */           Utilidades.Mensaje(FacesMessage.SEVERITY_WARN, "Ingreso al Sistema", "Clave incorrecta...");
/* 162 */           return false;
/*     */         } 
/*     */         
/* 165 */         Utilidades.Mensaje(FacesMessage.SEVERITY_WARN, "Ingreso al Sistema", "Usuario inactivo...");
/* 166 */         return false;
/*     */       } 
/*     */       
/* 169 */       Utilidades.Mensaje(FacesMessage.SEVERITY_WARN, "Ingreso al Sistema", "Usuario no válido...");
/* 170 */       return false;
/*     */     } 
/*     */     
/* 173 */     Utilidades.Mensaje(FacesMessage.SEVERITY_WARN, "Ingreso al Sistema", "Sobrepasó el número de intentos...");
/* 174 */     this.intentos = 0;
/* 175 */     return true;
/*     */   }
/*     */ 
/*     */   
/*     */   public boolean AutentificaWS(String nombre, String password) {
/* 180 */     Usuario usu = findByUserName(nombre);
/* 181 */     Boolean loggedIn = Boolean.valueOf(false);
/* 182 */     setAutentificado(false);
/* 183 */     if (usu != null) {
/* 184 */       if (usu.getEstado()) {
/* 185 */         if (Utilidades.CypherSHA512(password).equals(usu.getClave())) {
/* 186 */           this.perfilesBase = usu.getPerfilusuarioCollection();
/* 187 */           this.intentos = 0;
/* 188 */           setAutentificado(true);
/* 189 */           return true;
/*     */         } 
/* 191 */         return false;
/*     */       } 
/*     */       
/* 194 */       return false;
/*     */     } 
/*     */     
/* 197 */     return false;
/*     */   }
/*     */ 
/*     */   
/*     */   public Usuario autentificaUsuarioWS(String nombre, String password) {
/* 202 */     Usuario usu = findByUserName(nombre);
/* 203 */     setAutentificado(false);
/* 204 */     if (usu != null) {
/* 205 */       if (usu.getEstado()) {
/* 206 */         if (Utilidades.CypherSHA512(password).equals(usu.getClave())) {
/* 207 */           this.perfilesBase = usu.getPerfilusuarioCollection();
/* 208 */           this.intentos = 0;
/* 209 */           setAutentificado(true);
/* 210 */           return usu;
/*     */         } 
/* 212 */         return null;
/*     */       } 
/*     */       
/* 215 */       return null;
/*     */     } 
/*     */     
/* 218 */     return null;
/*     */   }
/*     */ 
/*     */   
/*     */   public Boolean tieneAcceso() {
/* 223 */     String uri = ((HttpServletRequest)FacesContext.getCurrentInstance().getExternalContext().getRequest()).getRequestURI();
/* 224 */     String[] arreglo = uri.split("/");
/* 225 */     String pagina = arreglo[arreglo.length - 1].substring(0, arreglo[arreglo.length - 1].length() - 6);
/* 226 */     for (Perfilusuario op : this.perfilesBase) {
/* 227 */       for (Perfilopcion pop : op.getIdperfil().getPerfilopcionCollection()) {
/* 228 */         String pag = pagina.substring(7);
/* 229 */         if (pop.getIdopcion().getAccion().endsWith(pag)) {
/* 230 */           return Boolean.valueOf(true);
/*     */         }
/*     */       } 
/*     */     } 
/* 234 */     return Boolean.valueOf(false);
/*     */   }
/*     */   
/*     */   public Boolean estaEnPerfil(String perfil) {
/* 238 */     for (Perfilusuario perfilUsuario : this.perfilesBase) {
/* 239 */       if (perfilUsuario.getIdperfil().getNombre().equals(perfil)) {
/* 240 */         return Boolean.valueOf(true);
/*     */       }
/*     */     } 
/* 243 */     return Boolean.valueOf(false);
/*     */   }
/*     */   
/*     */   public String crearMenu() {
/* 247 */     String retorno = "";
/* 248 */     List<Opcion> opcionesPrincipales = new ArrayList<>();
/* 249 */     List<Opcion> opcionesSecundarias = new ArrayList<>();
/* 250 */     for (Perfilusuario perfilUsuario : this.perfilesBase) {
/* 251 */       retorno = retorno + "<li class='menu-item menu-item-type-post_type menu-item-object-page '>";
/* 252 */       List<Perfilopcion> opcionesPerfil = (List<Perfilopcion>)perfilUsuario.getIdperfil().getPerfilopcionCollection();
/* 253 */       for (Perfilopcion perfilopcion : opcionesPerfil) {
/* 254 */         if (perfilopcion.getIdopcion().getIdpadre() == 0L) {
/* 255 */           if (!opcionesPrincipales.contains(perfilopcion.getIdopcion()))
/* 256 */             opcionesPrincipales.add(perfilopcion.getIdopcion()); 
/*     */           continue;
/*     */         } 
/* 259 */         if (!opcionesSecundarias.contains(perfilopcion.getIdopcion())) {
/* 260 */           opcionesSecundarias.add(perfilopcion.getIdopcion());
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 265 */     for (Opcion opcion : opcionesPrincipales) {
/*     */       
/* 267 */       retorno = retorno + "<li class='menu-item menu-item-type-post_type menu-item-object-page '><a class=''>" + opcion.getNombre() + "</a><ul class='sub-menu'>";
/* 268 */       for (Opcion opcion1 : opcionesSecundarias) {
/* 269 */         if (opcion1.getIdpadre() == opcion.getIdhijo())
/*     */         {
/* 271 */           retorno = retorno + "<li class='menu-item menu-item-type-custom menu-item-object-custom'><a href='/semillas/" + opcion1.getIdsistema().getNombre().toLowerCase() + "/" + opcion1.getAccion() + ".xhtml' >" + opcion1.getNombre() + "</a></li>";
/*     */         }
/*     */       } 
/*     */       
/* 275 */       retorno = retorno + "</ul></li>";
/*     */     } 
/* 277 */     return retorno;
/*     */   }
/*     */ 
/*     */   
/*     */   public MenuModel crearMenuPF(Boolean autentificado, Usuario usuario) {
/* 282 */     if (autentificado != null && autentificado.booleanValue()) {
/* 283 */       HttpServletRequest request = (HttpServletRequest)FacesContext.getCurrentInstance().getExternalContext().getRequest();
/* 284 */       HttpSession session = request.getSession(true);
/* 285 */       MenuModel mnu = (MenuModel)session.getAttribute(session.getId() + "menu");
/* 286 */       Boolean esAdmin = Boolean.valueOf(false);
/* 287 */       if (usuario != null) {
/* 288 */         this.perfilesBase = usuario.getPerfilusuarioCollection();
/*     */       }
/* 290 */       if (mnu == null) {
/* 291 */         DefaultMenuModel defaultMenuModel = new DefaultMenuModel();
/* 292 */         defaultMenuModel.getElements().clear();
/* 293 */         if (autentificado.booleanValue()) {
/* 294 */           List<Opcion> opcionesPadre = new ArrayList<>();
/* 295 */           List<Opcion> opcionesHijas = new ArrayList<>();
/* 296 */           List<Opcion> opcionesNietas = new ArrayList<>();
/* 297 */           for (Perfilusuario perfilUsuario : this.perfilesBase) {
/* 298 */             Perfil perfil = perfilUsuario.getIdperfil();
/*     */ 
/*     */ 
/*     */             
/* 302 */             if (perfil.getEsadmin() != null && perfil.getEsadmin().booleanValue()) {
/* 303 */               esAdmin = Boolean.valueOf(true);
/*     */             }
/* 305 */             List<Perfilopcion> opcionesPerfil = (List<Perfilopcion>)perfilUsuario.getIdperfil().getPerfilopcionCollection();
/* 306 */             for (Perfilopcion perfilopcion : opcionesPerfil) {
/* 307 */               if ((((perfilopcion.getIdopcion().getIdhijo() == 0L) ? 1 : 0) & ((perfilopcion.getIdopcion().getIdnieto().intValue() == 0) ? 1 : 0)) != 0 && 
/* 308 */                 !opcionesPadre.contains(perfilopcion.getIdopcion())) {
/* 309 */                 opcionesPadre.add(perfilopcion.getIdopcion());
/*     */               }
/*     */               
/* 312 */               if ((((perfilopcion.getIdopcion().getIdhijo() != 0L) ? 1 : 0) & ((perfilopcion.getIdopcion().getIdnieto().intValue() == 0) ? 1 : 0)) != 0) {
/* 313 */                 if (!opcionesHijas.contains(perfilopcion.getIdopcion())) {
/* 314 */                   opcionesHijas.add(perfilopcion.getIdopcion());
/*     */                 }
/* 316 */                 List<Opcion> padres = this.opcionFacade.findByIdPadre(perfilopcion.getIdopcion().getIdpadre());
/* 317 */                 if (padres != null && padres.size() == 1 && 
/* 318 */                   !opcionesPadre.contains(padres.get(0))) {
/* 319 */                   opcionesPadre.add(padres.get(0));
/*     */                 }
/*     */               } 
/*     */               
/* 323 */               if ((((perfilopcion.getIdopcion().getIdhijo() != 0L) ? 1 : 0) & ((perfilopcion.getIdopcion().getIdnieto().intValue() != 0) ? 1 : 0)) != 0) {
/* 324 */                 if (!opcionesNietas.contains(perfilopcion.getIdopcion())) {
/* 325 */                   opcionesNietas.add(perfilopcion.getIdopcion());
/*     */                 }
/* 327 */                 List<Opcion> padres = this.opcionFacade.findByIdpadrehijo(perfilopcion.getIdopcion().getIdpadre(), perfilopcion.getIdopcion().getIdhijo());
/* 328 */                 if (padres != null && padres.size() == 1 && 
/* 329 */                   !opcionesHijas.contains(padres.get(0))) {
/* 330 */                   opcionesHijas.add(padres.get(0));
/*     */                 }
/*     */               } 
/*     */             } 
/*     */           } 
/*     */           
/* 336 */           Collections.sort(opcionesPadre, new Comparator<Opcion>() {
/*     */                 public int compare(Opcion c1, Opcion c2) {
/* 338 */                   if (c2.getOrden().intValue() > c1.getOrden().intValue()) {
/* 339 */                     return -1;
/*     */                   }
/* 341 */                   if (c2.getOrden().intValue() < c1.getOrden().intValue()) {
/* 342 */                     return 1;
/*     */                   }
/* 344 */                   return 0;
/*     */                 }
/*     */               });
/* 347 */           Collections.sort(opcionesHijas, new Comparator<Opcion>() {
/*     */                 public int compare(Opcion c1, Opcion c2) {
/*     */                   try {
/* 350 */                     if (c2.getOrden().intValue() > c1.getOrden().intValue()) {
/* 351 */                       return -1;
/*     */                     }
/* 353 */                     if (c2.getOrden().intValue() < c1.getOrden().intValue()) {
/* 354 */                       return 1;
/*     */                     }
/* 356 */                     return 0;
/* 357 */                   } catch (Exception ex) {
/* 358 */                     return 1;
/*     */                   } 
/*     */                 }
/*     */               });
/* 362 */           Collections.sort(opcionesNietas, new Comparator<Opcion>() {
/*     */                 public int compare(Opcion c1, Opcion c2) {
/*     */                   try {
/* 365 */                     if (c2.getOrden().intValue() > c1.getOrden().intValue()) {
/* 366 */                       return -1;
/*     */                     }
/* 368 */                     if (c2.getOrden().intValue() < c1.getOrden().intValue()) {
/* 369 */                       return 1;
/*     */                     }
/* 371 */                     return 0;
/* 372 */                   } catch (Exception ex) {
/* 373 */                     return 1;
/*     */                   } 
/*     */                 }
/*     */               });
/* 377 */           for (Opcion opcion : opcionesPadre) {
/* 378 */             DefaultSubMenu defaultSubMenu = new DefaultSubMenu(opcion.getNombre());
/* 379 */             if (opcion.getNombre().toLowerCase().contains("seguridad")) {
/* 380 */               defaultSubMenu.setIcon("ui-icon-locked");
/* 381 */             } else if (opcion.getNombre().toLowerCase().contains("bpmn")) {
/* 382 */               defaultSubMenu.setIcon("ui-icon-link");
/* 383 */             } else if (opcion.getNombre().toLowerCase().contains("procesos")) {
/* 384 */               defaultSubMenu.setIcon("ui-icon-bookmark");
/*     */             } else {
/* 386 */               defaultSubMenu.setIcon("ui-icon-clipboard");
/*     */             } 
/* 388 */             for (Opcion opcion1 : opcionesHijas) {
/* 389 */               if (opcion1.getIdpadre() == opcion.getIdpadre()) {
/* 390 */                 if (opcion1.getAccion() != null) {
/* 391 */                   if (opcion1.getAccion().trim().length() > 0) {
/* 392 */                     DefaultMenuItem defaultMenuItem = new DefaultMenuItem(opcion1.getNombre());
/* 393 */                     if (opcion1.getNombre().toLowerCase().contains("usuario")) {
/* 394 */                       defaultMenuItem.setIcon("ui-icon-person");
/* 395 */                     } else if (opcion1.getNombre().toLowerCase().contains("perfil")) {
/* 396 */                       defaultMenuItem.setIcon("ui-icon-note");
/* 397 */                     } else if (opcion.getNombre().toLowerCase().contains("reporte")) {
/*     */                     
/*     */                     } 
/* 400 */                     defaultMenuItem.setUrl("/semillas/" + opcion1.getIdsistema().getNombre().toLowerCase() + "/" + opcion1.getAccion() + ".xhtml");
/* 401 */                     defaultSubMenu.addElement((MenuElement)defaultMenuItem); continue;
/*     */                   } 
/* 403 */                   DefaultSubMenu defaultSubMenu1 = new DefaultSubMenu(opcion1.getNombre());
/* 404 */                   for (Opcion opcion2 : opcionesNietas) {
/* 405 */                     if ((((opcion2.getIdpadre() == opcion1.getIdpadre()) ? 1 : 0) & ((opcion2.getIdhijo() == opcion1.getIdhijo()) ? 1 : 0)) != 0) {
/* 406 */                       DefaultMenuItem defaultMenuItem = new DefaultMenuItem(opcion2.getNombre());
/* 407 */                       if (opcion1.getNombre().toLowerCase().contains("usuario")) {
/* 408 */                         defaultSubMenu1.setIcon("ui-icon-person");
/* 409 */                       } else if (opcion1.getNombre().toLowerCase().contains("perfil")) {
/* 410 */                         defaultSubMenu1.setIcon("ui-icon-note");
/* 411 */                       } else if (opcion.getNombre().toLowerCase().contains("reporte")) {
/*     */                       
/*     */                       } 
/* 414 */                       if (opcion2.getNombre().toLowerCase().contains("de facturas")) {
/* 415 */                         defaultMenuItem.setUrl("/semillas/" + opcion2.getIdsistema().getNombre().toLowerCase() + "/" + opcion2.getAccion() + ".xhtml?numMenu=1");
/*     */                       } else {
/* 417 */                         defaultMenuItem.setUrl("/semillas/" + opcion2.getIdsistema().getNombre().toLowerCase() + "/" + opcion2.getAccion() + ".xhtml");
/*     */                       } 
/* 419 */                       defaultSubMenu1.addElement((MenuElement)defaultMenuItem);
/*     */                     } 
/*     */                   } 
/* 422 */                   defaultSubMenu.addElement((MenuElement)defaultSubMenu1);
/*     */                   continue;
/*     */                 } 
/* 425 */                 DefaultSubMenu SubmenuHijo = new DefaultSubMenu(opcion1.getNombre());
/* 426 */                 for (Opcion opcion2 : opcionesNietas) {
/* 427 */                   if ((((opcion2.getIdpadre() == opcion1.getIdpadre()) ? 1 : 0) & ((opcion2.getIdhijo() == opcion1.getIdhijo()) ? 1 : 0)) != 0) {
/* 428 */                     DefaultMenuItem defaultMenuItem = new DefaultMenuItem(opcion2.getNombre());
/* 429 */                     if (opcion1.getNombre().toLowerCase().contains("usuario")) {
/* 430 */                       SubmenuHijo.setIcon("ui-icon-person");
/* 431 */                     } else if (opcion1.getNombre().toLowerCase().contains("perfil")) {
/* 432 */                       SubmenuHijo.setIcon("ui-icon-note");
/* 433 */                     } else if (opcion.getNombre().toLowerCase().contains("reporte")) {
/*     */                     
/*     */                     } 
/* 436 */                     if (opcion2.getNombre().toLowerCase().contains("de facturas")) {
/* 437 */                       defaultMenuItem.setUrl("/semillas/" + opcion2.getIdsistema().getNombre().toLowerCase() + "/" + opcion2.getAccion() + ".xhtml?numMenu=1");
/*     */                     } else {
/* 439 */                       defaultMenuItem.setUrl("/semillas/" + opcion2.getIdsistema().getNombre().toLowerCase() + "/" + opcion2.getAccion() + ".xhtml");
/*     */                     } 
/* 441 */                     SubmenuHijo.addElement((MenuElement)defaultMenuItem);
/*     */                   } 
/*     */                 } 
/* 444 */                 defaultSubMenu.addElement((MenuElement)SubmenuHijo);
/*     */               } 
/*     */             } 
/*     */             
/* 448 */             defaultMenuModel.addElement((MenuElement)defaultSubMenu);
/*     */           } 
/* 450 */           DefaultSubMenu Submenu = new DefaultSubMenu("Opciones");
/* 451 */           Submenu.setIcon("ui-icon-document");
/* 452 */           DefaultMenuItem item = new DefaultMenuItem("Cambiar Contraseña");
/* 453 */           item.setIcon("ui-icon-refresh");
/* 454 */           item.setOnclick("chpass.show()");
/* 455 */           Submenu.addElement((MenuElement)item);
/*     */           
/* 457 */           if (esAdmin.booleanValue()) {
/* 458 */             Submenu.addElement((MenuElement)new DefaultSeparator());
/* 459 */             item = new DefaultMenuItem("Time Out");
/* 460 */             item.setIcon("ui-icon-clock");
/* 461 */             item.setOnclick("timeOut.show()");
/* 462 */             Submenu.addElement((MenuElement)item);
/* 463 */             Submenu.addElement((MenuElement)new DefaultSeparator());
/* 464 */             item = new DefaultMenuItem("Usar Fechas anteriores");
/* 465 */             item.setIcon("ui-icon-calendar");
/* 466 */             item.setOnclick("fechasAnt.show()");
/* 467 */             Submenu.addElement((MenuElement)item);
/*     */ 
/*     */             
/* 470 */             item = new DefaultMenuItem("Parámetros de Correo");
/* 471 */             item.setIcon("ui-icon-mail-closed");
/* 472 */             item.setOnclick("correo.show()");
/* 473 */             Submenu.addElement((MenuElement)item);
/* 474 */             item = new DefaultMenuItem("Valor de IVA");
/* 475 */             item.setIcon("ui-icon-calculator");
/* 476 */             item.setOnclick("iva.show()");
/* 477 */             Submenu.addElement((MenuElement)item);
/*     */           } 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */           
/* 485 */           defaultMenuModel.addElement((MenuElement)Submenu);
/*     */         } else {
/* 487 */           DefaultMenuItem item = new DefaultMenuItem("Login");
/* 488 */           item.setIcon("ui-icon-unlocked");
/* 489 */           item.setOnclick("login.show();");
/* 490 */           item.setId("1");
/* 491 */           defaultMenuModel.addElement((MenuElement)item);
/*     */         } 
/* 493 */         return (MenuModel)defaultMenuModel;
/*     */       } 
/* 495 */       return mnu;
/*     */     } 
/*     */     
/* 498 */     return (MenuModel)new DefaultMenuModel();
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
/*     */   public boolean cambia(String password, String passAnterior, String passNueva, String passConfirma, String nombre) {
/* 510 */     Boolean ok = Boolean.valueOf(false);
/* 511 */     if (passAnterior.equals(password)) {
/* 512 */       if (passNueva.equals(passConfirma)) {
/* 513 */         Usuario actual = findByUserName(nombre);
/* 514 */         Usuario anterior = new Usuario();
/*     */         
/* 516 */         actual.setClave(Utilidades.CypherSHA512(passNueva));
/* 517 */         this.auditoriaFacade.crearLogAccion("Cambio de clave", nombre);
/* 518 */         actual.setCambiaclave(true);
/* 519 */         edit(actual);
/* 520 */         ok = Boolean.valueOf(true);
/* 521 */         Utilidades.Mensaje(FacesMessage.SEVERITY_INFO, "Cambio", "Clave modificada con éxito. Es necesario que inicie sesión nuevamente!");
/*     */       } else {
/* 523 */         Utilidades.Mensaje(FacesMessage.SEVERITY_ERROR, "Diferentes", "Las claves ingresadas no son iguales...");
/*     */       } 
/*     */     } else {
/* 526 */       Utilidades.Mensaje(FacesMessage.SEVERITY_ERROR, "Error!", "Clave anterior no válida...");
/*     */     } 
/* 528 */     return ok.booleanValue();
/*     */   }
/*     */   
/*     */   public String generaClave() {
/* 532 */     SecureRandom rnd = new SecureRandom();
/* 533 */     return (new BigInteger(130, rnd)).toString(32).substring(0, 6);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Usuario> findAll() {
/* 538 */     Query query = this.em.createNamedQuery("Usuario.findAll");
/* 539 */     return query.getResultList();
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Seguridad\Logica\UsuarioFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */