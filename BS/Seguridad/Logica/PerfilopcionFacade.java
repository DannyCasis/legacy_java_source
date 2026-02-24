/*     */ package BS.Seguridad.Logica;
/*     */ 
/*     */ import BS.Bpmn.Entidades.Institucion;
/*     */ import BS.Bpmn.Logica.InstitucionFacade;
/*     */ import BS.Seguridad.Entidades.Opcion;
/*     */ import BS.Seguridad.Entidades.Perfil;
/*     */ import BS.Seguridad.Entidades.Perfilopcion;
/*     */ import java.sql.Connection;
/*     */ import java.sql.DriverManager;
/*     */ import java.sql.ResultSet;
/*     */ import java.sql.SQLException;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
/*     */ import javax.ejb.EJB;
/*     */ import javax.ejb.Stateless;
/*     */ import javax.faces.model.SelectItem;
/*     */ import javax.persistence.EntityManager;
/*     */ import javax.persistence.PersistenceContext;
/*     */ import javax.persistence.Query;
/*     */ import org.primefaces.model.DefaultTreeNode;
/*     */ import org.primefaces.model.TreeNode;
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
/*     */ public class PerfilopcionFacade
/*     */   extends AbstractFacade<Perfilopcion>
/*     */ {
/*     */   @EJB
/*     */   private OpcionFacade opcionFacade;
/*     */   @EJB
/*     */   private PerfilFacade perfilFacade;
/*     */   @EJB
/*     */   private InstitucionFacade institucionFacade;
/*     */   @PersistenceContext(unitName = "INIAP")
/*     */   private EntityManager em;
/*     */   
/*     */   protected EntityManager getEntityManager() {
/*  49 */     return this.em;
/*     */   }
/*     */   
/*     */   public PerfilopcionFacade() {
/*  53 */     super(Perfilopcion.class);
/*     */   }
/*     */   
/*     */   public void guardarPerfilOpcion(long idPerfil, TreeNode[] seleccionados) {
/*     */     try {
/*  58 */       Institucion inst = (Institucion)this.institucionFacade.find(Integer.valueOf(1));
/*  59 */       String nombrebase = inst.getNombrebase();
/*  60 */       Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/" + nombrebase, "postgres", "In1ap2017.");
/*     */       
/*  62 */       String sql = "delete from seguridad.perfilopcion where idperfil=" + idPerfil;
/*  63 */       conn.prepareStatement(sql).executeUpdate();
/*     */       
/*  65 */       sql = "select max(id) as ultimo from seguridad.perfilopcion";
/*  66 */       ResultSet res = conn.prepareStatement(sql).executeQuery();
/*  67 */       res.next();
/*  68 */       Long ultimo = Long.valueOf(res.getLong("ultimo"));
/*     */       
/*  70 */       sql = "ALTER SEQUENCE seguridad.perfilopcion_id_seq RESTART WITH " + (ultimo.longValue() + 1L);
/*  71 */       conn.prepareStatement(sql).executeUpdate();
/*     */       
/*  73 */       conn.close();
/*  74 */       Perfil perfil = this.perfilFacade.find(Long.valueOf(idPerfil));
/*  75 */       List<Opcion> existentes = new ArrayList<>();
/*  76 */       List<Opcion> existentesSeleccionadas = new ArrayList<>();
/*  77 */       List<Opcion> padresXAgregar = new ArrayList<>();
/*  78 */       List<Perfilopcion> porQuitar = new ArrayList<>();
/*  79 */       List<Perfilopcion> porAgregar = new ArrayList<>();
/*     */       
/*  81 */       for (Perfilopcion pop : perfil.getPerfilopcionCollection()) {
/*  82 */         existentes.add(pop.getIdopcion());
/*     */       }
/*     */       
/*  85 */       for (TreeNode nodo : seleccionados) {
/*  86 */         Opcion op = (Opcion)nodo.getData();
/*  87 */         existentesSeleccionadas.add(op);
/*     */       } 
/*     */       
/*  90 */       List<Opcion> principal = this.opcionFacade.getPadres();
/*     */       
/*  92 */       for (Perfilopcion pop : perfil.getPerfilopcionCollection()) {
/*  93 */         existentes.add(pop.getIdopcion());
/*     */       }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */       
/* 101 */       perfil = this.perfilFacade.find(Long.valueOf(idPerfil));
/*     */       
/* 103 */       existentes.clear();
/* 104 */       for (Perfilopcion pop : perfil.getPerfilopcionCollection()) {
/* 105 */         existentes.add(pop.getIdopcion());
/*     */       }
/*     */       
/* 108 */       for (Opcion op : existentesSeleccionadas) {
/* 109 */         if (!existentes.contains(op)) {
/* 110 */           Perfilopcion nuevo = new Perfilopcion();
/* 111 */           nuevo.setIdopcion(op);
/* 112 */           nuevo.setIdperfil(perfil);
/* 113 */           porAgregar.add(nuevo);
/*     */         } 
/*     */       } 
/*     */       
/* 117 */       for (Perfilopcion pop : porAgregar) {
/* 118 */         if (pop.getIdopcion().getIdnieto().intValue() > 0) {
/* 119 */           for (Opcion op : principal) {
/* 120 */             if ((((op.getIdpadre() == pop.getIdopcion().getIdpadre()) ? 1 : 0) & ((op.getIdhijo() == pop.getIdopcion().getIdhijo()) ? 1 : 0) & ((op.getIdnieto().intValue() == 0) ? 1 : 0)) != 0 && 
/* 121 */               !padresXAgregar.contains(op)) {
/* 122 */               padresXAgregar.add(op);
/*     */             }
/*     */           } 
/*     */         }
/*     */         
/* 127 */         if ((((pop.getIdopcion().getIdnieto().intValue() == 0) ? 1 : 0) & ((pop.getIdopcion().getIdhijo() > 0L) ? 1 : 0)) != 0) {
/* 128 */           for (Opcion op : principal) {
/* 129 */             if ((((op.getIdpadre() == pop.getIdopcion().getIdpadre()) ? 1 : 0) & ((op.getIdhijo() == 0L) ? 1 : 0)) != 0 && 
/* 130 */               !padresXAgregar.contains(op)) {
/* 131 */               padresXAgregar.add(op);
/*     */             }
/*     */           } 
/*     */         }
/*     */       } 
/*     */ 
/*     */       
/* 138 */       for (Opcion op : padresXAgregar) {
/* 139 */         Perfilopcion nuevo = new Perfilopcion();
/* 140 */         nuevo.setIdopcion(op);
/* 141 */         nuevo.setIdperfil(perfil);
/* 142 */         porAgregar.add(nuevo);
/*     */       } 
/*     */       
/* 145 */       for (Perfilopcion pop : porAgregar) {
/*     */         try {
/* 147 */           create(pop);
/* 148 */         } catch (Exception exception) {}
/*     */       }
/*     */     
/*     */     }
/* 152 */     catch (SQLException ex) {
/* 153 */       Logger.getLogger(PerfilopcionFacade.class.getName()).log(Level.SEVERE, (String)null, ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void remove(Perfilopcion entity) {
/*     */     try {
/* 163 */       Institucion inst = (Institucion)this.institucionFacade.find(Integer.valueOf(1));
/* 164 */       String nombrebase = inst.getNombrebase();
/* 165 */       Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/" + nombrebase, "postgres", "In1ap2017.");
/* 166 */       String sql = "delete from seguridad.perfilopcion where id=" + entity.getId();
/* 167 */       conn.prepareStatement(sql).executeUpdate();
/* 168 */       conn.close();
/* 169 */     } catch (SQLException ex) {
/* 170 */       Logger.getLogger(PerfilopcionFacade.class.getName()).log(Level.SEVERE, (String)null, ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public void create(Perfilopcion entity) {
/*     */     try {
/* 180 */       Institucion inst = (Institucion)this.institucionFacade.find(Integer.valueOf(1));
/* 181 */       String nombrebase = inst.getNombrebase();
/* 182 */       Connection conn = DriverManager.getConnection("jdbc:postgresql://localhost:5432/" + nombrebase, "postgres", "In1ap2017.");
/* 183 */       String sql = "Insert into seguridad.perfilopcion(idperfil,idopcion) values(" + entity.getIdperfil().getId() + "," + entity.getIdopcion().getId() + ")";
/* 184 */       conn.prepareStatement(sql).executeUpdate();
/* 185 */       conn.close();
/* 186 */     } catch (SQLException ex) {
/* 187 */       Logger.getLogger(PerfilopcionFacade.class.getName()).log(Level.SEVERE, (String)null, ex);
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public SelectItem[] getComboPerfil() {
/* 193 */     SelectItem[] datosperfil = null;
/* 194 */     List<Perfil> perfiles = this.perfilFacade.findbyEstado(true);
/* 195 */     if (!perfiles.isEmpty()) {
/* 196 */       datosperfil = new SelectItem[perfiles.size()];
/* 197 */       int i = 0;
/* 198 */       for (Perfil perfil : perfiles) {
/* 199 */         datosperfil[i++] = new SelectItem(perfil.getId(), perfil.getNombre());
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 204 */     return datosperfil;
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboOpcion() {
/* 208 */     SelectItem[] datosopcion = null;
/* 209 */     List<Opcion> opciones = this.opcionFacade.findByEstado(true);
/* 210 */     if (!opciones.isEmpty()) {
/* 211 */       datosopcion = new SelectItem[opciones.size()];
/* 212 */       int i = 0;
/* 213 */       for (Opcion opcion : opciones) {
/* 214 */         datosopcion[i++] = new SelectItem(opcion.getId(), opcion.getNombre());
/*     */       }
/*     */     } 
/*     */ 
/*     */     
/* 219 */     return datosopcion;
/*     */   }
/*     */   public TreeNode getNodoMenu(boolean carga, TreeNode nodoMenu, long idPerfil) {
/*     */     DefaultTreeNode defaultTreeNode;
/* 223 */     if (carga) {
/* 224 */       defaultTreeNode = new DefaultTreeNode();
/* 225 */       carga = false;
/* 226 */       Query query = this.em.createNamedQuery("Perfil.findById");
/* 227 */       query.setParameter("id", Long.valueOf(idPerfil));
/* 228 */       Perfil perfiles = (Perfil)query.getSingleResult();
/* 229 */       this.em.refresh(perfiles);
/* 230 */       if (perfiles != null) {
/* 231 */         List<Opcion> menuPrincipal = this.opcionFacade.getPadres();
/* 232 */         TreeNode[] nodo = new TreeNode[menuPrincipal.size()];
/* 233 */         int i = 0;
/* 234 */         for (Opcion opcion : menuPrincipal) {
/* 235 */           DefaultTreeNode defaultTreeNode1 = new DefaultTreeNode(opcion, (TreeNode)defaultTreeNode);
/* 236 */           defaultTreeNode1.setExpanded(true);
/* 237 */           nodo[i++] = (TreeNode)defaultTreeNode1;
/* 238 */           List<Opcion> submenu = this.opcionFacade.getHijos(opcion.getIdpadre());
/* 239 */           for (Opcion subopcion : submenu) {
/* 240 */             DefaultTreeNode defaultTreeNode2 = new DefaultTreeNode(subopcion, (TreeNode)defaultTreeNode1);
/* 241 */             defaultTreeNode2.setExpanded(true);
/* 242 */             for (Perfilopcion perfilop : perfiles.getPerfilopcionCollection()) {
/* 243 */               if (perfilop.getIdopcion().getId().equals(subopcion.getId())) {
/* 244 */                 if (this.opcionFacade.getNietos(opcion.getIdpadre(), subopcion.getIdhijo()).isEmpty()) {
/* 245 */                   defaultTreeNode2.setSelected(true);
/*     */                 }
/*     */                 
/*     */                 break;
/*     */               } 
/*     */             } 
/* 251 */             List<Opcion> subsubmenu = this.opcionFacade.getNietos(opcion.getIdpadre(), subopcion.getIdhijo());
/* 252 */             for (Opcion subsubopcion : subsubmenu) {
/* 253 */               DefaultTreeNode defaultTreeNode3 = new DefaultTreeNode(subsubopcion, (TreeNode)defaultTreeNode2);
/* 254 */               for (Perfilopcion perfilop : perfiles.getPerfilopcionCollection()) {
/* 255 */                 if (perfilop.getIdopcion().getId().equals(subsubopcion.getId())) {
/* 256 */                   defaultTreeNode3.setSelected(true);
/* 257 */                   defaultTreeNode2.setSelected(true);
/*     */                 } 
/*     */               } 
/*     */             } 
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 266 */     return (TreeNode)defaultTreeNode;
/*     */   }
/*     */   
/*     */   public List<Perfilopcion> findByIdPerfil(Long idperfil) {
/* 270 */     Query query = this.em.createNamedQuery("Perfilopcion.findByIdPerfil");
/* 271 */     query.setParameter("idperfil", idperfil);
/* 272 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public void verificarOpcionesNoguardadas(Long idperfil) {
/* 276 */     Perfil perfil = this.perfilFacade.find(idperfil);
/* 277 */     List<Perfilopcion> opcionesPerfil = findByIdPerfil(idperfil);
/* 278 */     List<Opcion> opcionesPadre = new ArrayList<>();
/* 279 */     List<Opcion> opcionesHijas = new ArrayList<>();
/* 280 */     List<Opcion> opcionesNietas = new ArrayList<>();
/* 281 */     for (Perfilopcion perfilopcion : opcionesPerfil) {
/* 282 */       if ((((perfilopcion.getIdopcion().getIdhijo() == 0L) ? 1 : 0) & ((perfilopcion.getIdopcion().getIdnieto().intValue() == 0) ? 1 : 0)) != 0 && 
/* 283 */         !opcionesPadre.contains(perfilopcion.getIdopcion())) {
/* 284 */         opcionesPadre.add(perfilopcion.getIdopcion());
/*     */       }
/*     */       
/* 287 */       if ((((perfilopcion.getIdopcion().getIdhijo() != 0L) ? 1 : 0) & ((perfilopcion.getIdopcion().getIdnieto().intValue() == 0) ? 1 : 0)) != 0) {
/* 288 */         if (!opcionesHijas.contains(perfilopcion.getIdopcion())) {
/* 289 */           opcionesHijas.add(perfilopcion.getIdopcion());
/*     */         }
/* 291 */         List<Opcion> padres = this.opcionFacade.findByIdPadre(perfilopcion.getIdopcion().getIdpadre());
/* 292 */         if (padres != null && padres.size() == 1 && 
/* 293 */           !opcionesPadre.contains(padres.get(0))) {
/* 294 */           opcionesPadre.add(padres.get(0));
/*     */         }
/*     */       } 
/*     */       
/* 298 */       if ((((perfilopcion.getIdopcion().getIdhijo() != 0L) ? 1 : 0) & ((perfilopcion.getIdopcion().getIdnieto().intValue() != 0) ? 1 : 0)) != 0) {
/* 299 */         if (!opcionesNietas.contains(perfilopcion.getIdopcion())) {
/* 300 */           opcionesNietas.add(perfilopcion.getIdopcion());
/*     */         }
/* 302 */         List<Opcion> padres = this.opcionFacade.findByIdpadrehijo(perfilopcion.getIdopcion().getIdpadre(), perfilopcion.getIdopcion().getIdhijo());
/* 303 */         if (padres != null && padres.size() == 1 && 
/* 304 */           !opcionesHijas.contains(padres.get(0))) {
/* 305 */           opcionesHijas.add(padres.get(0));
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 310 */     for (Opcion opcionnieta : opcionesNietas) {
/* 311 */       List<Opcion> padres = this.opcionFacade.findByIdpadrehijo(opcionnieta.getIdpadre(), opcionnieta.getIdhijo());
/* 312 */       for (Opcion opcionpadre : padres) {
/* 313 */         Perfilopcion perfilop = findByPerfilOpcion(idperfil, opcionpadre.getId());
/* 314 */         if (perfilop == null) {
/* 315 */           Perfilopcion padre = new Perfilopcion();
/* 316 */           padre.setIdperfil(perfil);
/* 317 */           padre.setIdopcion(opcionpadre);
/* 318 */           create(padre);
/*     */         } 
/* 320 */         List<Opcion> abuelos = this.opcionFacade.findByIdPadre(opcionpadre.getIdpadre());
/* 321 */         for (Opcion opcionabuelo : abuelos) {
/* 322 */           Perfilopcion perfilopab = findByPerfilOpcion(idperfil, opcionabuelo.getId());
/* 323 */           if (perfilopab == null) {
/* 324 */             Perfilopcion abuelo = new Perfilopcion();
/* 325 */             abuelo.setIdperfil(perfil);
/* 326 */             abuelo.setIdopcion(opcionabuelo);
/* 327 */             create(abuelo);
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 333 */     for (Opcion opcionpadre : opcionesHijas) {
/* 334 */       Perfilopcion perfilop = findByPerfilOpcion(idperfil, opcionpadre.getId());
/* 335 */       if (perfilop == null) {
/* 336 */         Perfilopcion padre = new Perfilopcion();
/* 337 */         padre.setIdperfil(perfil);
/* 338 */         padre.setIdopcion(opcionpadre);
/* 339 */         create(padre);
/*     */       } 
/* 341 */       List<Opcion> abuelos = this.opcionFacade.findByIdPadre(opcionpadre.getIdpadre());
/* 342 */       for (Opcion opcionabuelo : abuelos) {
/* 343 */         Perfilopcion perfilopab = findByPerfilOpcion(idperfil, opcionabuelo.getId());
/* 344 */         if (perfilopab == null) {
/* 345 */           Perfilopcion abuelo = new Perfilopcion();
/* 346 */           abuelo.setIdperfil(perfil);
/* 347 */           abuelo.setIdopcion(opcionabuelo);
/* 348 */           create(abuelo);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public Perfilopcion findByPerfilOpcion(Long idperfil, Long idopcion) {
/*     */     try {
/* 356 */       Query query = this.em.createNamedQuery("Perfilopcion.findByPerfilOpcion");
/* 357 */       query.setParameter("idperfil", idperfil);
/* 358 */       query.setParameter("idopcion", idopcion);
/* 359 */       return (Perfilopcion)query.getSingleResult();
/* 360 */     } catch (Exception e) {
/* 361 */       return null;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Seguridad\Logica\PerfilopcionFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */