/*     */ package BS.Bpmn.Logica;
/*     */ 
/*     */ import BS.Bpmn.Entidades.Variablesproducto;
/*     */ import BS.Costos.Entidades.Costosemilla;
/*     */ import BS.Costos.Logica.CostosemillaFacade;
/*     */ import BS.Produccion.Entidades.Estacion;
/*     */ import BS.Produccion.Entidades.Insumo;
/*     */ import BS.Produccion.Entidades.Kardex;
/*     */ import BS.Produccion.Entidades.Unidadesvariable;
/*     */ import BS.Produccion.Entidades.Unidadmedida;
/*     */ import BS.Produccion.Logica.EstacionFacade;
/*     */ import BS.Produccion.Logica.InsumoFacade;
/*     */ import BS.Produccion.Logica.KardexFacade;
/*     */ import BS.Produccion.Logica.UnidadesvariableFacade;
/*     */ import BS.Produccion.Logica.UnidadmedidaFacade;
/*     */ import java.math.BigDecimal;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ @Stateless
/*     */ public class VariablesproductoFacade
/*     */   extends AbstractFacade<Variablesproducto>
/*     */ {
/*     */   @EJB
/*     */   private KardexFacade kardexFacade;
/*     */   @EJB
/*     */   private CostosemillaFacade costosemillaFacade;
/*     */   @EJB
/*     */   private EstacionFacade estacionFacade;
/*     */   @EJB
/*     */   private InsumoFacade insumoFacade;
/*     */   @EJB
/*     */   private UnidadmedidaFacade unidadmedidaFacade;
/*     */   @EJB
/*     */   private UnidadesvariableFacade unidadesvariableFacade;
/*     */   @EJB
/*     */   private ProcesoFacade procesoFacade;
/*     */   @PersistenceContext(unitName = "INIAP")
/*     */   private EntityManager em;
/*     */   
/*     */   protected EntityManager getEntityManager() {
/*  62 */     return this.em;
/*     */   }
/*     */   
/*     */   public VariablesproductoFacade() {
/*  66 */     super(Variablesproducto.class);
/*     */   }
/*     */   
/*     */   public List<Variablesproducto> findbyEstado(String estado) {
/*  70 */     Query query = this.em.createNamedQuery("Variablesproducto.findByEstado");
/*  71 */     query.setParameter("estado", estado);
/*  72 */     return query.getResultList();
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
/*     */   public List<Variablesproducto> findbyProducto(int idproducto) {
/*  86 */     Query query = this.em.createNamedQuery("Variablesproducto.findByProducto");
/*  87 */     query.setParameter("idproducto", Integer.valueOf(idproducto));
/*  88 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Variablesproducto> findbyProductoSinEstado(int idproducto) {
/*  92 */     Query query = this.em.createNamedQuery("Variablesproducto.findByProductoCompleto");
/*  93 */     query.setParameter("idproducto", Integer.valueOf(idproducto));
/*  94 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Variablesproducto> findbyActividadSinEstado(int idactividad) {
/*  98 */     Query query = this.em.createNamedQuery("Variablesproducto.findByActividadCompleto");
/*  99 */     query.setParameter("idactividad", Integer.valueOf(idactividad));
/* 100 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Variablesproducto> findbySubprocesoSinEstado(int idsubproceso) {
/* 104 */     Query query = this.em.createNamedQuery("Variablesproducto.findBySubprocesoCompleto");
/* 105 */     query.setParameter("idsubproceso", Integer.valueOf(idsubproceso));
/* 106 */     return query.getResultList();
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public SelectItem[] getComboVariablesproducto() {
/* 117 */     SelectItem[] datos = null;
/* 118 */     List<Variablesproducto> variablesproductos = findbyEstado("AC");
/* 119 */     if (!variablesproductos.isEmpty()) {
/* 120 */       datos = new SelectItem[variablesproductos.size()];
/* 121 */       int i = 0;
/* 122 */       for (Variablesproducto variablesproducto : variablesproductos) {
/* 123 */         datos[i++] = new SelectItem(variablesproducto.getIdvariable(), variablesproducto.getNombre());
/*     */       }
/*     */     } 
/*     */     
/* 127 */     return datos;
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboVariablesproductoSinEstado(int idproducto) {
/* 131 */     SelectItem[] datos = null;
/* 132 */     List<Variablesproducto> variablesproductos = findbyProductoSinEstado(idproducto);
/* 133 */     if (!variablesproductos.isEmpty()) {
/* 134 */       datos = new SelectItem[variablesproductos.size()];
/* 135 */       int i = 0;
/* 136 */       for (Variablesproducto variablesproducto : variablesproductos) {
/* 137 */         datos[i++] = new SelectItem(variablesproducto.getIdvariable(), variablesproducto.getNombre());
/*     */       }
/*     */     } 
/*     */     
/* 141 */     return datos;
/*     */   }
/*     */   
/*     */   public SelectItem[] getTablasSistema() {
/* 145 */     SelectItem[] datos = null;
/* 146 */     Query query = this.em.createNativeQuery("select schemaname,tablename from pg_tables where schemaname not in ('pg_catalog','information_schema') order by schemaname,tablename");
/* 147 */     List tablas = query.getResultList();
/* 148 */     if (!tablas.isEmpty()) {
/* 149 */       datos = new SelectItem[tablas.size()];
/* 150 */       int i = 0;
/* 151 */       for (Object object : tablas) {
/* 152 */         datos[i++] = new SelectItem(((Object[])object)[0].toString() + "." + ((Object[])object)[1].toString());
/*     */       }
/*     */     } 
/*     */     
/* 156 */     tablas = null;
/* 157 */     return datos;
/*     */   }
/*     */   
/*     */   public String getIdTabla(String nombreTabla) {
/* 161 */     if (!nombreTabla.isEmpty()) {
/* 162 */       Query query = this.em.createNativeQuery("SELECT pg_attribute.attname FROM pg_index, pg_class, pg_attribute WHERE pg_class.oid = '" + nombreTabla + "'::regclass AND   indrelid = pg_class.oid AND pg_attribute.attrelid = pg_class.oid AND pg_attribute.attnum = any(pg_index.indkey) AND indisprimary");
/* 163 */       return query.getSingleResult().toString();
/*     */     } 
/* 165 */     return "";
/*     */   }
/*     */   
/*     */   public SelectItem[] getCamposTabla(String nombreTabla) {
/* 169 */     SelectItem[] datos = null;
/* 170 */     if (!nombreTabla.isEmpty()) {
/* 171 */       String[] schcamp = nombreTabla.replace('.', ' ').split(" ");
/* 172 */       Query query = this.em.createNativeQuery("SELECT COLUMN_NAME FROM information_schema.columns WHERE table_schema = '" + schcamp[0] + "'  AND table_name   = '" + schcamp[1] + "' and COLUMN_NAME not in (SELECT pg_attribute.attname FROM pg_index, pg_class, pg_attribute WHERE   pg_class.oid = '" + nombreTabla + "'::regclass AND   indrelid = pg_class.oid AND   pg_attribute.attrelid = pg_class.oid AND    pg_attribute.attnum = any(pg_index.indkey)   AND indisprimary) and COLUMN_NAME not in (SELECT      kcu.column_name FROM      information_schema.table_constraints AS tc      JOIN information_schema.key_column_usage AS kcu       ON tc.constraint_name = kcu.constraint_name     JOIN information_schema.constraint_column_usage AS ccu       ON ccu.constraint_name = tc.constraint_name WHERE constraint_type = 'FOREIGN KEY' AND tc.table_name='" + schcamp[1] + "') order by ordinal_position ");
/*     */       
/* 174 */       List tablas = query.getResultList();
/* 175 */       if (!tablas.isEmpty()) {
/* 176 */         datos = new SelectItem[tablas.size()];
/* 177 */         int i = 0;
/* 178 */         for (Object object : tablas) {
/* 179 */           datos[i++] = new SelectItem(object.toString());
/*     */         }
/*     */       } 
/*     */     } 
/* 183 */     return datos;
/*     */   }
/*     */ 
/*     */   
/*     */   public SelectItem[] getCamposTablaFiltro(String nombreTabla) {
/* 188 */     SelectItem[] datos = null;
/* 189 */     if (!nombreTabla.isEmpty()) {
/* 190 */       String[] schcamp = nombreTabla.replace('.', ' ').split(" ");
/*     */       
/* 192 */       Query query = this.em.createNativeQuery("SELECT COLUMN_NAME FROM information_schema.columns WHERE table_schema = '" + schcamp[0] + "'  AND table_name   = '" + schcamp[1] + "' and COLUMN_NAME not in (SELECT pg_attribute.attname FROM pg_index, pg_class, pg_attribute WHERE   pg_class.oid = '" + nombreTabla + "'::regclass AND   indrelid = pg_class.oid AND   pg_attribute.attrelid = pg_class.oid AND    pg_attribute.attnum = any(pg_index.indkey)   AND indisprimary)  order by ordinal_position");
/* 193 */       List tablas = query.getResultList();
/* 194 */       if (!tablas.isEmpty()) {
/* 195 */         datos = new SelectItem[tablas.size()];
/* 196 */         int i = 0;
/* 197 */         for (Object object : tablas) {
/* 198 */           datos[i++] = new SelectItem(object.toString());
/*     */         }
/*     */       } 
/*     */     } 
/* 202 */     return datos;
/*     */   }
/*     */ 
/*     */   
/*     */   public SelectItem[] getCamposTablaFiltroConstraint(String nombreTabla, String campofiltro) {
/* 207 */     SelectItem[] datos = null;
/* 208 */     if (((!nombreTabla.isEmpty() ? 1 : 0) & ((campofiltro != null) ? 1 : 0)) != 0) {
/* 209 */       String[] schcamp = nombreTabla.replace('.', ' ').split(" ");
/*     */       
/* 211 */       Query query = this.em.createNativeQuery("SELECT \tkcu.constraint_schema || '.' || ccu.table_name AS foreign_table_name, ccu.column_name AS foreign_column_name\tFROM    information_schema.table_constraints AS tc    JOIN information_schema.key_column_usage         AS kcu ON tc.constraint_name = kcu.constraint_name    JOIN information_schema.constraint_column_usage         AS ccu ON ccu.constraint_name = tc.constraint_name WHERE constraint_type = 'FOREIGN KEY' and tc.table_name='" + schcamp[1] + "' and kcu.column_name='" + campofiltro + "'");
/* 212 */       List tablas = query.getResultList();
/* 213 */       if (!tablas.isEmpty()) {
/* 214 */         for (Object object : tablas) {
/* 215 */           Object[] arr = (Object[])object;
/* 216 */           SelectItem[] dat = getCamposTabla(arr[0].toString());
/* 217 */           datos = new SelectItem[dat.length + 1];
/* 218 */           int i = 0;
/* 219 */           datos[i++] = new SelectItem(arr[0].toString() + "." + arr[1].toString(), arr[1].toString());
/* 220 */           for (SelectItem item : dat) {
/* 221 */             datos[i++] = new SelectItem(arr[0].toString() + "." + item.getValue().toString(), item.getValue().toString());
/*     */           }
/*     */         } 
/*     */       }
/*     */     } 
/* 226 */     return datos;
/*     */   }
/*     */ 
/*     */   
/*     */   public SelectItem[] getValoresCamposTabla(String nombreTabla, String campofiltro) {
/* 231 */     SelectItem[] datos = null;
/* 232 */     if (((!nombreTabla.isEmpty() ? 1 : 0) & ((campofiltro != null) ? 1 : 0)) != 0) {
/* 233 */       String[] schcamp = nombreTabla.replace('.', ' ').split(" ");
/* 234 */       SelectItem[] dat = getCamposTablaFiltroConstraint(nombreTabla, campofiltro);
/* 235 */       Query query = null;
/* 236 */       if (dat != null) {
/* 237 */         if (dat.length == 0) {
/* 238 */           query = this.em.createNativeQuery("SELECT distinct " + campofiltro + " FROM " + schcamp[0] + "." + schcamp[1]);
/*     */         } else {
/* 240 */           String campo = "";
/* 241 */           String id = "";
/* 242 */           String[] tabla = null;
/* 243 */           for (SelectItem obj : dat) {
/* 244 */             if ((obj.getValue().toString().contains("descrip") | obj.getValue().toString().contains("nombre")) != 0) {
/* 245 */               campo = obj.getLabel();
/* 246 */             } else if (obj.getValue().toString().contains("id")) {
/* 247 */               id = obj.getLabel();
/*     */             } 
/* 249 */             tabla = obj.getValue().toString().replace('.', ' ').split(" ");
/*     */           } 
/* 251 */           query = this.em.createNativeQuery("SELECT " + id + "," + campo + " FROM " + tabla[0] + "." + tabla[1]);
/*     */         } 
/* 253 */         List tablas = query.getResultList();
/* 254 */         if (!tablas.isEmpty()) {
/* 255 */           if (dat.length > 0) {
/* 256 */             datos = new SelectItem[tablas.size()];
/* 257 */             int i = 0;
/* 258 */             for (Object object : tablas) {
/* 259 */               if (object != null) {
/* 260 */                 Object[] res = (Object[])object;
/* 261 */                 datos[i++] = new SelectItem(res[0], res[1].toString());
/*     */               } 
/*     */             } 
/*     */           } else {
/*     */             
/* 266 */             datos = new SelectItem[tablas.size()];
/* 267 */             int i = 0;
/* 268 */             for (Object object : tablas) {
/* 269 */               if (object != null) {
/* 270 */                 datos[i++] = new SelectItem(object.toString());
/*     */               }
/*     */             } 
/*     */           } 
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 278 */     return datos;
/*     */   }
/*     */ 
/*     */   
/*     */   public SelectItem[] getCombo(String tabla, String id, String descripcion, Variablesproducto var) {
/* 283 */     SelectItem[] datos = null;
/* 284 */     Query query = null;
/* 285 */     if (var.getCampofiltro() == null) {
/* 286 */       query = this.em.createNativeQuery("Select " + id + "," + descripcion + " from " + tabla);
/*     */     } else {
/* 288 */       query = this.em.createNativeQuery("Select " + id + "," + descripcion + " from " + tabla + ((var.getCampofiltro().trim().length() > 0) ? (" where " + var.getCampofiltro() + "='" + var.getFiltro() + "'") : ""));
/*     */     } 
/* 290 */     List campos = query.getResultList();
/* 291 */     if (!campos.isEmpty()) {
/* 292 */       datos = new SelectItem[campos.size()];
/* 293 */       int i = 0;
/* 294 */       for (Object object : campos) {
/* 295 */         Object[] campo = (Object[])object;
/* 296 */         datos[i++] = new SelectItem(campo[0] + " - " + campo[1].toString(), campo[1].toString());
/*     */       } 
/*     */     } 
/* 299 */     return datos;
/*     */   }
/*     */   
/*     */   public SelectItem[] getCombo2(String tabla, String id, String descripcion, Variablesproducto var, int idEstacion, boolean semillas) {
/* 303 */     List<Kardex> kardex = new ArrayList<>();
/* 304 */     if (semillas) {
/* 305 */       kardex = this.kardexFacade.findByExistenteEstacionSemillas(idEstacion);
/* 306 */       for (Kardex k : kardex) {
/* 307 */         if (k.getIdcategoria() != null && k.getIdcategoria().getIdcategoria().intValue() != 3 && (
/* 308 */           k.getEsinsumo() == null || !k.getEsinsumo().booleanValue())) {
/* 309 */           BigDecimal costoSem = BigDecimal.ZERO;
/* 310 */           Costosemilla costo = this.costosemillaFacade.findByCategoriaEspecieVariedadUnidad(k.getIdcategoria().getIdcategoria().intValue(), k.getIdvariedad().getIdespecie().getIdespecie().intValue(), k.getIdvariedad().getIdvariedad().intValue());
/* 311 */           if (costo != null) {
/* 312 */             costoSem = costo.getValor();
/*     */           }
/* 314 */           k.setCosto(costoSem);
/* 315 */           Insumo insumo = new Insumo();
/* 316 */           String descripcionInsumo = "SEMILLAS (" + k.getDetalle() + ": " + k.getIdvariedad().getIdespecie().getNombrevulgarespece() + "-" + k.getIdvariedad().getDescripcionvariedad() + "-" + k.getIdcategoria().getDescripcioncategoria() + ")";
/*     */           
/* 318 */           insumo.setDescripcioninsumo(descripcionInsumo);
/* 319 */           insumo.setEstadoinsumo("AC");
/* 320 */           insumo.setValorinsumo(costoSem);
/* 321 */           insumo.setIdestacion((Estacion)this.estacionFacade.find(Integer.valueOf(idEstacion)));
/* 322 */           insumo.setEsproducion(Boolean.TRUE);
/* 323 */           insumo.setIdkardex(k.getIdkardex());
/*     */           
/* 325 */           Integer idUnidad = Integer.valueOf(0);
/* 326 */           Integer idProceso = this.procesoFacade.findbyNombre("SEMILLAS").getIdproceso();
/* 327 */           List<Unidadesvariable> unidadesProceso = this.unidadesvariableFacade.findByProceso(idProceso);
/* 328 */           for (Unidadesvariable uv : unidadesProceso) {
/* 329 */             Unidadmedida umed = (Unidadmedida)this.unidadmedidaFacade.find(uv.getIdunidadmedida().getIdunidadmedida());
/* 330 */             if (umed.getNombrelargo().contains("K")) {
/* 331 */               idUnidad = uv.getIdunidadmedida().getIdunidadmedida();
/*     */             }
/*     */           } 
/* 334 */           Unidadmedida um = (Unidadmedida)this.unidadmedidaFacade.find(idUnidad);
/* 335 */           insumo.setUnidad(um.getNombrecorto());
/* 336 */           insumo.setIdunidad(idUnidad);
/* 337 */           this.insumoFacade.create(insumo);
/* 338 */           k.setEsinsumo(Boolean.TRUE);
/* 339 */           this.kardexFacade.edit(k);
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 344 */     Integer tamKardex = Integer.valueOf(0);
/*     */     
/* 346 */     SelectItem[] datos = null;
/* 347 */     Query query = null;
/* 348 */     if (semillas) {
/* 349 */       if (var.getCampofiltro() == null) {
/* 350 */         query = this.em.createNativeQuery("Select " + id + "," + descripcion + " from " + tabla + " where idkardex is null and idestacion=" + idEstacion + "order by " + descripcion);
/*     */       } else {
/* 352 */         query = this.em.createNativeQuery("Select " + id + "," + descripcion + " from " + tabla + ((var.getCampofiltro().trim().length() > 0) ? (" where idkardex is null and " + var.getCampofiltro() + "='" + var.getFiltro() + "' and idestacion=" + idEstacion) : (" where idestacion=" + idEstacion)) + "order by " + descripcion);
/*     */       }
/*     */     
/* 355 */     } else if (var.getCampofiltro() == null) {
/* 356 */       query = this.em.createNativeQuery("Select " + id + "," + descripcion + " from " + tabla + " where idestacion=" + idEstacion + "order by " + descripcion);
/*     */     } else {
/* 358 */       query = this.em.createNativeQuery("Select " + id + "," + descripcion + " from " + tabla + ((var.getCampofiltro().trim().length() > 0) ? (" where " + var.getCampofiltro() + "='" + var.getFiltro() + "' and idestacion=" + idEstacion) : (" where idestacion=" + idEstacion)) + "order by " + descripcion);
/*     */     } 
/*     */     
/* 361 */     List campos = query.getResultList();
/* 362 */     if (!campos.isEmpty()) {
/* 363 */       datos = new SelectItem[campos.size() + tamKardex.intValue()];
/* 364 */       int i = 0;
/* 365 */       for (Object object : campos) {
/* 366 */         Object[] campo = (Object[])object;
/* 367 */         datos[i++] = new SelectItem(campo[0], campo[1].toString());
/*     */       } 
/*     */     } 
/* 370 */     kardex = null;
/* 371 */     campos = null;
/* 372 */     return datos;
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
/*     */   public SelectItem[] getCombo(String tabla, String id, String descripcion, Variablesproducto var, int idEstacion) {
/* 401 */     SelectItem[] datos = null;
/* 402 */     Query query = null;
/* 403 */     if (var.getCampofiltro() == null) {
/* 404 */       query = this.em.createNativeQuery("Select " + id + "," + descripcion + " from " + tabla + " where idestacion=" + idEstacion + "order by " + descripcion);
/*     */     } else {
/* 406 */       query = this.em.createNativeQuery("Select " + id + "," + descripcion + " from " + tabla + ((var.getCampofiltro().trim().length() > 0) ? (" where " + var.getCampofiltro() + "='" + var.getFiltro() + "' and idestacion=" + idEstacion) : (" where idestacion=" + idEstacion)) + "order by " + descripcion);
/*     */     } 
/* 408 */     List campos = query.getResultList();
/* 409 */     if (!campos.isEmpty()) {
/* 410 */       datos = new SelectItem[campos.size()];
/* 411 */       int i = 0;
/* 412 */       for (Object object : campos) {
/* 413 */         Object[] campo = (Object[])object;
/* 414 */         datos[i++] = new SelectItem(campo[0] + " - " + campo[1].toString(), campo[1].toString());
/*     */       } 
/*     */     } 
/*     */     
/* 418 */     return datos;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Logica\VariablesproductoFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */