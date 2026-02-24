/*     */ package BS.Produccion.Logica;
/*     */ 
/*     */ import BS.Bpmn.Entidades.Actividad;
/*     */ import BS.Bpmn.Logica.ActividadFacade;
/*     */ import BS.Produccion.Entidades.Detallelibro;
/*     */ import BS.Produccion.Entidades.Librodecampo;
/*     */ import java.math.BigDecimal;
/*     */ import java.sql.Date;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import javax.ejb.EJB;
/*     */ import javax.ejb.Stateless;
/*     */ import javax.persistence.EntityManager;
/*     */ import javax.persistence.PersistenceContext;
/*     */ import javax.persistence.Query;
/*     */ 
/*     */ 
/*     */ 
/*     */ @Stateless
/*     */ public class LibrodecampoFacade
/*     */   extends AbstractFacade<Librodecampo>
/*     */ {
/*     */   @PersistenceContext(unitName = "INIAP")
/*     */   private EntityManager em;
/*     */   @EJB
/*     */   private EmpleadoFacade empleadoFacade;
/*     */   @EJB
/*     */   private LoteFacade loteFacade;
/*     */   @EJB
/*     */   private CategoriaFacade categoriaFacade;
/*     */   
/*     */   protected EntityManager getEntityManager() {
/*  34 */     return this.em;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   @EJB
/*     */   private VariedadFacade variedadFacade;
/*     */   
/*     */   @EJB
/*     */   private CiclosproduccionFacade ciclosproduccionFacade;
/*     */   
/*     */   @EJB
/*     */   private PoaFacade poaFacade;
/*     */   
/*     */   @EJB
/*     */   private ActividadFacade actividadFacade;
/*     */ 
/*     */   
/*     */   public LibrodecampoFacade() {
/*  53 */     super(Librodecampo.class);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Librodecampo> librosXEstadoEmpleado(int idestadocumplimiento, int idempleado, String estado) {
/*  58 */     Query query = this.em.createNativeQuery("SELECT distinct produccion.librodecampo.idlibrocampo,produccion.librodecampo.idempleado,produccion.librodecampo.idlote,produccion.librodecampo.idcategoria,produccion.librodecampo.idvariedad,produccion.librodecampo.codigolibrocampo,produccion.librodecampo.fechalibrocampo,produccion.librodecampo.fechasiembralote,produccion.librodecampo.cantidadsiembralote,produccion.librodecampo.fechaemergencialote,produccion.librodecampo.plantasporhalote,produccion.librodecampo.origensemillalibrocampo,produccion.librodecampo.estadolibrocampo,produccion.librodecampo.idpoa FROM produccion.librodecampo INNER JOIN produccion.detallelibro ON produccion.detallelibro.idlibrocampo = produccion.librodecampo.idlibrocampo where detallelibro.idestadocumplimiento = " + idestadocumplimiento + " and detallelibro.idempleado = " + idempleado + " and librodecampo.estadolibrocampo='PE' and librodecampo.idanalisis IS NULL ORDER BY produccion.librodecampo.idlibrocampo");
/*  59 */     if (estado.equals("CU")) {
/*  60 */       query = this.em.createNativeQuery("SELECT distinct produccion.librodecampo.idlibrocampo,produccion.librodecampo.idempleado,produccion.librodecampo.idlote,produccion.librodecampo.idcategoria,produccion.librodecampo.idvariedad,produccion.librodecampo.codigolibrocampo,produccion.librodecampo.fechalibrocampo,produccion.librodecampo.fechasiembralote,produccion.librodecampo.cantidadsiembralote,produccion.librodecampo.fechaemergencialote,produccion.librodecampo.plantasporhalote,produccion.librodecampo.origensemillalibrocampo,produccion.librodecampo.estadolibrocampo,produccion.librodecampo.idpoa FROM produccion.librodecampo INNER JOIN produccion.detallelibro ON produccion.detallelibro.idlibrocampo = produccion.librodecampo.idlibrocampo where detallelibro.idestadocumplimiento = " + idestadocumplimiento + " and detallelibro.idempleado = " + idempleado + " and librodecampo.estadolibrocampo='CU' and librodecampo.idanalisis IS NULL ORDER BY produccion.librodecampo.idlibrocampo");
/*     */     }
/*  62 */     if (idempleado == 0) {
/*  63 */       query = this.em.createNativeQuery("SELECT distinct produccion.librodecampo.idlibrocampo,produccion.librodecampo.idempleado,produccion.librodecampo.idlote,produccion.librodecampo.idcategoria,produccion.librodecampo.idvariedad,produccion.librodecampo.codigolibrocampo,produccion.librodecampo.fechalibrocampo,produccion.librodecampo.fechasiembralote,produccion.librodecampo.cantidadsiembralote,produccion.librodecampo.fechaemergencialote,produccion.librodecampo.plantasporhalote,produccion.librodecampo.origensemillalibrocampo,produccion.librodecampo.estadolibrocampo,produccion.librodecampo.idpoa FROM produccion.librodecampo INNER JOIN produccion.detallelibro ON produccion.detallelibro.idlibrocampo = produccion.librodecampo.idlibrocampo where detallelibro.idestadocumplimiento = " + idestadocumplimiento + " and librodecampo.estadolibrocampo='PE' and librodecampo.idanalisis IS NULL ORDER BY produccion.librodecampo.idlibrocampo");
/*  64 */       if (estado.equals("CU")) {
/*  65 */         query = this.em.createNativeQuery("SELECT distinct produccion.librodecampo.idlibrocampo,produccion.librodecampo.idempleado,produccion.librodecampo.idlote,produccion.librodecampo.idcategoria,produccion.librodecampo.idvariedad,produccion.librodecampo.codigolibrocampo,produccion.librodecampo.fechalibrocampo,produccion.librodecampo.fechasiembralote,produccion.librodecampo.cantidadsiembralote,produccion.librodecampo.fechaemergencialote,produccion.librodecampo.plantasporhalote,produccion.librodecampo.origensemillalibrocampo,produccion.librodecampo.estadolibrocampo,produccion.librodecampo.idpoa FROM produccion.librodecampo INNER JOIN produccion.detallelibro ON produccion.detallelibro.idlibrocampo = produccion.librodecampo.idlibrocampo where detallelibro.idestadocumplimiento = " + idestadocumplimiento + " and librodecampo.estadolibrocampo='CU' and librodecampo.idanalisis IS NULL ORDER BY produccion.librodecampo.idlibrocampo");
/*     */       }
/*     */     } 
/*  68 */     List<Librodecampo> libros = new ArrayList<>();
/*  69 */     for (Object aobject : query.getResultList().toArray()) {
/*  70 */       Object[] object = (Object[])aobject;
/*     */       
/*  72 */       Librodecampo lib = new Librodecampo();
/*  73 */       lib.setIdlibrocampo(Integer.valueOf(Integer.parseInt(object[0].toString())));
/*  74 */       lib.setIdempleado(this.empleadoFacade.find(Integer.valueOf(Integer.parseInt(object[1].toString()))));
/*     */       
/*  76 */       lib.setIdcategoria(this.categoriaFacade.find(Integer.valueOf(Integer.parseInt(object[3].toString()))));
/*  77 */       lib.setIdvariedad(this.variedadFacade.find(Integer.valueOf(Integer.parseInt(object[4].toString()))));
/*     */       
/*  79 */       lib.setCodigolibrocampo(object[5].toString());
/*  80 */       lib.setFechalibrocampo(Date.valueOf(object[6].toString()));
/*  81 */       lib.setFechasiembralote(Date.valueOf(object[7].toString()));
/*  82 */       BigDecimal cantidadSiembra = BigDecimal.valueOf(Double.parseDouble(object[8].toString()));
/*  83 */       if (cantidadSiembra != null) {
/*  84 */         lib.setCantidadsiembralote(cantidadSiembra);
/*     */       }
/*     */       
/*  87 */       if (object[9] != null) {
/*  88 */         lib.setFechaemergencialote(Date.valueOf(object[9].toString()));
/*     */       }
/*  90 */       lib.setPlantasporhalote(Integer.valueOf(Integer.parseInt(object[10].toString())));
/*  91 */       lib.setOrigensemillalibrocampo(object[11].toString());
/*  92 */       lib.setEstadolibrocampo(object[12].toString());
/*  93 */       lib.setIdpoa(this.poaFacade.find(Integer.valueOf(Integer.parseInt(object[13].toString()))));
/*  94 */       libros.add(lib);
/*     */     } 
/*  96 */     return libros;
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Librodecampo> librosXEstadoEmpleado1(int idestadocumplimiento, int idempleado, String estado) {
/* 104 */     Query query = this.em.createNativeQuery("SELECT distinct produccion.librodecampo.idlibrocampo,produccion.librodecampo.idempleado,produccion.librodecampo.idlote,produccion.librodecampo.idcategoria,produccion.librodecampo.idvariedad,produccion.librodecampo.codigolibrocampo,produccion.librodecampo.fechalibrocampo,produccion.librodecampo.fechasiembralote,produccion.librodecampo.cantidadsiembralote,produccion.librodecampo.fechaemergencialote,produccion.librodecampo.plantasporhalote,produccion.librodecampo.origensemillalibrocampo,produccion.librodecampo.estadolibrocampo,produccion.librodecampo.idpoa FROM produccion.librodecampo INNER JOIN produccion.detallelibro ON produccion.detallelibro.idlibrocampo = produccion.librodecampo.idlibrocampo where detallelibro.idestadocumplimiento = " + idestadocumplimiento + " and detallelibro.idempleado = " + idempleado + " and librodecampo.idanalisis IS NULL ORDER BY produccion.librodecampo.idlibrocampo");
/* 105 */     if (idempleado == 0) {
/* 106 */       query = this.em.createNativeQuery("SELECT distinct produccion.librodecampo.idlibrocampo,produccion.librodecampo.idempleado,produccion.librodecampo.idlote,produccion.librodecampo.idcategoria,produccion.librodecampo.idvariedad,produccion.librodecampo.codigolibrocampo,produccion.librodecampo.fechalibrocampo,produccion.librodecampo.fechasiembralote,produccion.librodecampo.cantidadsiembralote,produccion.librodecampo.fechaemergencialote,produccion.librodecampo.plantasporhalote,produccion.librodecampo.origensemillalibrocampo,produccion.librodecampo.estadolibrocampo,produccion.librodecampo.idpoa FROM produccion.librodecampo INNER JOIN produccion.detallelibro ON produccion.detallelibro.idlibrocampo = produccion.librodecampo.idlibrocampo where detallelibro.idestadocumplimiento = " + idestadocumplimiento + " and librodecampo.idanalisis IS NULL ORDER BY produccion.librodecampo.idlibrocampo");
/*     */     }
/* 108 */     List<Librodecampo> libros = new ArrayList<>();
/* 109 */     for (Object aobject : query.getResultList().toArray()) {
/* 110 */       Object[] object = (Object[])aobject;
/*     */       
/* 112 */       Librodecampo lib = new Librodecampo();
/* 113 */       lib.setIdlibrocampo(Integer.valueOf(Integer.parseInt(object[0].toString())));
/* 114 */       lib.setIdempleado(this.empleadoFacade.find(Integer.valueOf(Integer.parseInt(object[1].toString()))));
/*     */       
/* 116 */       lib.setIdcategoria(this.categoriaFacade.find(Integer.valueOf(Integer.parseInt(object[3].toString()))));
/* 117 */       lib.setIdvariedad(this.variedadFacade.find(Integer.valueOf(Integer.parseInt(object[4].toString()))));
/*     */       
/* 119 */       lib.setCodigolibrocampo(object[5].toString());
/* 120 */       lib.setFechalibrocampo(Date.valueOf(object[6].toString()));
/* 121 */       lib.setFechasiembralote(Date.valueOf(object[7].toString()));
/*     */       
/* 123 */       BigDecimal cantidadSiembra = BigDecimal.valueOf(Double.parseDouble(object[8].toString()));
/* 124 */       if (cantidadSiembra != null) {
/* 125 */         lib.setCantidadsiembralote(cantidadSiembra);
/*     */       }
/* 127 */       if (object[9] != null) {
/* 128 */         lib.setFechaemergencialote(Date.valueOf(object[9].toString()));
/*     */       }
/* 130 */       lib.setPlantasporhalote(Integer.valueOf(Integer.parseInt(object[10].toString())));
/* 131 */       lib.setOrigensemillalibrocampo(object[11].toString());
/* 132 */       lib.setEstadolibrocampo(object[12].toString());
/* 133 */       lib.setIdpoa(this.poaFacade.find(Integer.valueOf(Integer.parseInt(object[13].toString()))));
/* 134 */       libros.add(lib);
/*     */     } 
/* 136 */     return libros;
/*     */   }
/*     */   
/*     */   public List<Librodecampo> librosXEstadoEmpleadoServicios(int idestadocumplimiento, int idempleado) {
/* 140 */     Query query = this.em.createNativeQuery("SELECT distinct produccion.librodecampo.idlibrocampo,produccion.librodecampo.idempleado,produccion.librodecampo.idanalisis,produccion.librodecampo.idlaboratorio,produccion.librodecampo.codigolibrocampo,produccion.librodecampo.fechalibrocampo,produccion.librodecampo.cantidadsiembralote,produccion.librodecampo.estadolibrocampo,produccion.librodecampo.idpoa FROM produccion.librodecampo INNER JOIN produccion.detallelibro ON produccion.detallelibro.idlibrocampo = produccion.librodecampo.idlibrocampo where detallelibro.idestadocumplimiento = " + idestadocumplimiento + " and detallelibro.idempleado = " + idempleado + " and detallelibro.estadodetallelibro='PE' and librodecampo.estadolibrocampo='PE' and librodecampo.idanalisis IS NOT NULL ORDER BY produccion.librodecampo.idlibrocampo");
/* 141 */     List<Librodecampo> libros = new ArrayList<>();
/* 142 */     for (Object aobject : query.getResultList().toArray()) {
/* 143 */       Object[] object = (Object[])aobject;
/*     */       
/* 145 */       Librodecampo lib = new Librodecampo();
/* 146 */       lib.setIdlibrocampo(Integer.valueOf(Integer.parseInt(object[0].toString())));
/* 147 */       lib.setIdempleado(this.empleadoFacade.find(Integer.valueOf(Integer.parseInt(object[1].toString()))));
/* 148 */       lib.setIdanalisis(Integer.valueOf(Integer.parseInt(object[2].toString())));
/* 149 */       lib.setIdlaboratorio(Integer.valueOf(Integer.parseInt(object[3].toString())));
/* 150 */       lib.setCodigolibrocampo(object[4].toString());
/* 151 */       lib.setFechalibrocampo(Date.valueOf(object[5].toString()));
/*     */       
/* 153 */       BigDecimal cantidadSiembra = BigDecimal.valueOf(Double.parseDouble(object[6].toString()));
/* 154 */       if (cantidadSiembra != null) {
/* 155 */         lib.setCantidadsiembralote(cantidadSiembra);
/*     */       }
/* 157 */       lib.setEstadolibrocampo(object[7].toString());
/* 158 */       lib.setIdpoa(this.poaFacade.find(Integer.valueOf(Integer.parseInt(object[8].toString()))));
/* 159 */       libros.add(lib);
/*     */     } 
/* 161 */     return libros;
/*     */   }
/*     */   
/*     */   public List<Librodecampo> librosXEstado(int idestadocumplimiento) {
/* 165 */     Query query = this.em.createNativeQuery("SELECT distinct produccion.librodecampo.idlibrocampo,produccion.librodecampo.idempleado,produccion.librodecampo.idlote,produccion.librodecampo.idcategoria,produccion.librodecampo.idvariedad,produccion.librodecampo.codigolibrocampo,produccion.librodecampo.fechalibrocampo,produccion.librodecampo.fechasiembralote,produccion.librodecampo.cantidadsiembralote,produccion.librodecampo.fechaemergencialote,produccion.librodecampo.plantasporhalote,produccion.librodecampo.origensemillalibrocampo,produccion.librodecampo.estadolibrocampo,produccion.librodecampo.idpoa FROM produccion.librodecampo INNER JOIN produccion.detallelibro ON produccion.detallelibro.idlibrocampo = produccion.librodecampo.idlibrocampo where detallelibro.idestadocumplimiento = " + idestadocumplimiento + " and detallelibro.estadodetallelibro='PE' and librodecampo.estadolibrocampo='PE'");
/* 166 */     List<Librodecampo> libros = new ArrayList<>();
/* 167 */     for (Object aobject : query.getResultList().toArray()) {
/* 168 */       Object[] object = (Object[])aobject;
/*     */       
/* 170 */       Librodecampo lib = new Librodecampo();
/* 171 */       lib.setIdlibrocampo(Integer.valueOf(Integer.parseInt(object[0].toString())));
/* 172 */       lib.setIdempleado(this.empleadoFacade.find(Integer.valueOf(Integer.parseInt(object[1].toString()))));
/* 173 */       lib.setIdlote(this.loteFacade.find(Integer.valueOf(Integer.parseInt(object[2].toString()))));
/* 174 */       lib.setIdcategoria(this.categoriaFacade.find(Integer.valueOf(Integer.parseInt(object[3].toString()))));
/* 175 */       lib.setIdvariedad(this.variedadFacade.find(Integer.valueOf(Integer.parseInt(object[4].toString()))));
/*     */       
/* 177 */       lib.setCodigolibrocampo(object[5].toString());
/* 178 */       lib.setFechalibrocampo(Date.valueOf(object[6].toString()));
/* 179 */       lib.setFechasiembralote(Date.valueOf(object[7].toString()));
/*     */       
/* 181 */       BigDecimal cantidadSiembra = BigDecimal.valueOf(Double.parseDouble(object[8].toString()));
/* 182 */       if (cantidadSiembra != null) {
/* 183 */         lib.setCantidadsiembralote(cantidadSiembra);
/*     */       }
/* 185 */       if (object[9] != null) {
/* 186 */         lib.setFechaemergencialote(Date.valueOf(object[9].toString()));
/*     */       }
/* 188 */       lib.setPlantasporhalote(Integer.valueOf(Integer.parseInt(object[10].toString())));
/* 189 */       lib.setOrigensemillalibrocampo(object[11].toString());
/* 190 */       lib.setEstadolibrocampo(object[12].toString());
/* 191 */       lib.setIdpoa(this.poaFacade.find(Integer.valueOf(Integer.parseInt(object[13].toString()))));
/* 192 */       libros.add(lib);
/*     */     } 
/* 194 */     return libros;
/*     */   }
/*     */   
/*     */   public List<Librodecampo> librosXDirector(int idempleado) {
/* 198 */     Query query = this.em.createNamedQuery("Librodecampo.findByDirector");
/* 199 */     query.setParameter("idempleado", Integer.valueOf(idempleado));
/* 200 */     List<Librodecampo> resultado = query.getResultList();
/* 201 */     List<Librodecampo> datos = new ArrayList<>();
/* 202 */     for (Librodecampo librodecampo : resultado) {
/* 203 */       for (Detallelibro detalle : librodecampo.getDetallelibroCollection()) {
/* 204 */         Actividad actActual = (Actividad)this.actividadFacade.find(detalle.getIdactividad());
/* 205 */         if (actActual.getOrden().intValue() == 1 && 
/* 206 */           detalle.getIdempleado() == null) {
/* 207 */           datos.add(librodecampo);
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 213 */     return datos;
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Librodecampo> librosXDirectorEstacionCodigo(int idempleado, int idestacion, String codigolibro) {
/* 219 */     Query query = this.em.createNamedQuery("Librodecampo.findByEstacionAll");
/* 220 */     if (idempleado != 0) {
/* 221 */       query = this.em.createNamedQuery("Librodecampo.findByDirectorEstacionAll");
/* 222 */       if (codigolibro != null) {
/* 223 */         query = this.em.createNamedQuery("Librodecampo.findByDirectorEstacionCodigo");
/* 224 */         query.setParameter("codigolibrocampo", "%" + codigolibro + "%");
/*     */       } 
/* 226 */       query.setParameter("idempleado", Integer.valueOf(idempleado));
/*     */     }
/* 228 */     else if (codigolibro != null) {
/* 229 */       query = this.em.createNamedQuery("Librodecampo.findByEstacionCodigo");
/* 230 */       query.setParameter("codigolibrocampo", "%" + codigolibro + "%");
/*     */     } 
/*     */     
/* 233 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 234 */     List<Librodecampo> resultado = query.getResultList();
/* 235 */     return resultado;
/*     */   }
/*     */   
/*     */   public List<Librodecampo> librosXDirectorEstacionCodigoAll(int idempleado, int idestacion) {
/* 239 */     Query query = this.em.createNamedQuery("Librodecampo.findByDirectorEstacionAll");
/* 240 */     if (idempleado != 0) {
/* 241 */       query.setParameter("idempleado", Integer.valueOf(idempleado));
/*     */     } else {
/* 243 */       query = this.em.createNamedQuery("Librodecampo.findByEstacionAll");
/*     */     } 
/*     */     
/* 246 */     if (idestacion != 0) {
/* 247 */       query.setParameter("idestacion", Integer.valueOf(idestacion));
/*     */     } else {
/* 249 */       query = this.em.createNamedQuery("Librodecampo.findAllLib");
/*     */     } 
/* 251 */     List<Librodecampo> resultado = query.getResultList();
/* 252 */     return resultado;
/*     */   }
/*     */   
/*     */   public List<Librodecampo> findByEstacionAll(int idestacion) {
/* 256 */     Query query = this.em.createNamedQuery("Librodecampo.findByEstacionAll");
/* 257 */     if (idestacion != 0) {
/* 258 */       query.setParameter("idestacion", Integer.valueOf(idestacion));
/*     */     } else {
/* 260 */       query = this.em.createNamedQuery("Librodecampo.findAllLib");
/*     */     } 
/* 262 */     List<Librodecampo> resultado = query.getResultList();
/* 263 */     return resultado;
/*     */   }
/*     */   
/*     */   public List<Librodecampo> findByEstacionActivos(int idestacion) {
/* 267 */     Query query = this.em.createNamedQuery("Librodecampo.findByEstacionActivos");
/* 268 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 269 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Librodecampo> findByEstacionProyectoActivos(int idestacion, int idproyecto) {
/* 273 */     Query query = this.em.createNamedQuery("Librodecampo.findByEstacionProyectoActivos");
/* 274 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 275 */     query.setParameter("idproyecto", Integer.valueOf(idproyecto));
/* 276 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Librodecampo> findByProyectoActivos(int idproyecto) {
/* 280 */     Query query = this.em.createNamedQuery("Librodecampo.findByProyectoActivos");
/* 281 */     query.setParameter("idproyecto", Integer.valueOf(idproyecto));
/* 282 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Librodecampo> findAllActivos() {
/* 286 */     Query query = this.em.createNamedQuery("Librodecampo.findAllActivos");
/* 287 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Librodecampo> findEstacionAbiertos(int idestacion) {
/* 291 */     Query query = this.em.createNamedQuery("Librodecampo.findByEstacionAbiertos");
/*     */     
/* 293 */     if (idestacion != 0) {
/* 294 */       query.setParameter("idestacion", Integer.valueOf(idestacion));
/*     */     } else {
/* 296 */       query = this.em.createNamedQuery("Librodecampo.findAllLib");
/*     */     } 
/* 298 */     List<Librodecampo> resultado = query.getResultList();
/* 299 */     return resultado;
/*     */   }
/*     */   
/*     */   public List<Librodecampo> librosXDirectorEstacion(int idempleado, int idestacion) {
/* 303 */     Query query = this.em.createNamedQuery("Librodecampo.findByDirectorEstacion");
/* 304 */     query.setParameter("idempleado", Integer.valueOf(idempleado));
/* 305 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 306 */     List<Librodecampo> resultado = query.getResultList();
/* 307 */     List<Librodecampo> datos = new ArrayList<>();
/* 308 */     for (Librodecampo librodecampo : resultado) {
/* 309 */       for (Detallelibro detalle : librodecampo.getDetallelibroCollection()) {
/* 310 */         Actividad actActual = (Actividad)this.actividadFacade.find(detalle.getIdactividad());
/* 311 */         if (actActual.getOrden().intValue() == 1 && 
/* 312 */           detalle.getIdempleado() == null) {
/* 313 */           datos.add(librodecampo);
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 319 */     return datos;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Librodecampo> librosXCerrarDirectorEstacion(int idempleado, int idestacion) {
/* 324 */     Query query = this.em.createNamedQuery("Librodecampo.findByDirectorEstacion");
/* 325 */     query.setParameter("idempleado", Integer.valueOf(idempleado));
/* 326 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 327 */     List<Librodecampo> resultado = query.getResultList();
/* 328 */     List<Librodecampo> datos = new ArrayList<>();
/* 329 */     for (Librodecampo librodecampo : resultado) {
/* 330 */       for (Detallelibro detalle : librodecampo.getDetallelibroCollection()) {
/* 331 */         Actividad actActual = (Actividad)this.actividadFacade.find(detalle.getIdactividad());
/* 332 */         if (actActual.getOrden().intValue() == 1 && 
/* 333 */           detalle.getIdempleado() == null) {
/* 334 */           datos.add(librodecampo);
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 340 */     return datos;
/*     */   }
/*     */   
/*     */   public List<Librodecampo> librosXCerrarEstacion(int idestacion) {
/* 344 */     Query query = this.em.createNamedQuery("Librodecampo.findByXCerrarEstacion");
/* 345 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 346 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Librodecampo> librosXCerrarEstacionCodigoLike(int idestacion, String codigolibro) {
/* 350 */     Query query = this.em.createNamedQuery("Librodecampo.findByXCerrarEstacionCodigo");
/* 351 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 352 */     query.setParameter("codigolibrocampo", "%" + codigolibro + "%");
/* 353 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Librodecampo> librosAbiertosByProceso(Integer idsubproceso) {
/* 357 */     Query query = this.em.createNamedQuery("Librodecampo.findByProcesoAbiertos");
/* 358 */     query.setParameter("idsubproceso", idsubproceso);
/* 359 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Librodecampo> librosXCerrar() {
/* 363 */     Query query = this.em.createNamedQuery("Librodecampo.findByXCerrar");
/* 364 */     List<Librodecampo> resultado = query.getResultList();
/* 365 */     List<Librodecampo> datos = new ArrayList<>();
/* 366 */     for (Librodecampo librodecampo : resultado) {
/* 367 */       for (Detallelibro detalle : librodecampo.getDetallelibroCollection()) {
/* 368 */         if (detalle.getIdempleado() == null) {
/* 369 */           datos.add(librodecampo);
/*     */         }
/*     */       } 
/*     */     } 
/*     */     
/* 374 */     return datos;
/*     */   }
/*     */   
/*     */   public List<Librodecampo> librosXCerrarTodos() {
/* 378 */     Query query = this.em.createNamedQuery("Librodecampo.findByXCerrar");
/* 379 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Librodecampo> findByLote(int idlote) {
/* 383 */     Query query = this.em.createNamedQuery("Librodecampo.findByLote");
/* 384 */     query.setParameter("idlote", Integer.valueOf(idlote));
/* 385 */     return query.setMaxResults(5).getResultList();
/*     */   }
/*     */   
/*     */   public List<Librodecampo> librosXDirectorServicios(int idempleado) {
/* 389 */     Query query = this.em.createNamedQuery("Librodecampo.findByDirectorServicio");
/* 390 */     query.setParameter("idempleado", Integer.valueOf(idempleado));
/* 391 */     List<Librodecampo> resultado = query.getResultList();
/* 392 */     List<Librodecampo> datos = new ArrayList<>();
/* 393 */     for (Librodecampo librodecampo : resultado) {
/* 394 */       for (Detallelibro detalle : librodecampo.getDetallelibroCollection()) {
/* 395 */         Actividad actActual = (Actividad)this.actividadFacade.find(detalle.getIdactividad());
/* 396 */         if (actActual.getOrden().intValue() == 1 && 
/* 397 */           detalle.getIdempleado() == null) {
/* 398 */           datos.add(librodecampo);
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 404 */     return datos;
/*     */   }
/*     */   
/*     */   public List<Librodecampo> librosXDirectorServiciosEstacion(int idempleado, int idestacion) {
/* 408 */     Query query = this.em.createNamedQuery("Librodecampo.findByDirectorServicioEstacion");
/* 409 */     query.setParameter("idempleado", Integer.valueOf(idempleado));
/* 410 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 411 */     List<Librodecampo> resultado = query.getResultList();
/* 412 */     List<Librodecampo> datos = new ArrayList<>();
/* 413 */     for (Librodecampo librodecampo : resultado) {
/* 414 */       for (Detallelibro detalle : librodecampo.getDetallelibroCollection()) {
/* 415 */         Actividad actActual = (Actividad)this.actividadFacade.find(detalle.getIdactividad());
/* 416 */         if (actActual.getOrden().intValue() == 1 && 
/* 417 */           detalle.getIdempleado() == null) {
/* 418 */           datos.add(librodecampo);
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 424 */     return datos;
/*     */   }
/*     */   
/*     */   public List<Librodecampo> librosXCerrarServicios() {
/* 428 */     Query query = this.em.createNamedQuery("Librodecampo.findByDirectorServicio");
/* 429 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Librodecampo> librosXCerrarServiciosEstacion(int idestacion) {
/* 433 */     Query query = this.em.createNamedQuery("Librodecampo.findByDirectorServicioEstacion");
/* 434 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 435 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Librodecampo> librosXProcesoEstacion(int empleado, int idestacion) {
/* 439 */     Query query = this.em.createNamedQuery("Librodecampo.findByDirectorEstacion");
/* 440 */     query.setParameter("idempleado", Integer.valueOf(empleado));
/* 441 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 442 */     List<Librodecampo> resultado = query.getResultList();
/* 443 */     List<Librodecampo> datos = new ArrayList<>();
/* 444 */     for (Librodecampo librodecampo : resultado) {
/* 445 */       for (Detallelibro detalle : librodecampo.getDetallelibroCollection()) {
/* 446 */         Actividad actActual = (Actividad)this.actividadFacade.find(detalle.getIdactividad());
/* 447 */         if (actActual.getOrden().intValue() == 1 && 
/* 448 */           detalle.getIdempleado() == null) {
/* 449 */           datos.add(librodecampo);
/*     */         }
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/* 455 */     return datos;
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Librodecampo> findAll() {
/* 460 */     Query query = this.em.createNamedQuery("Librodecampo.findAll");
/* 461 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public Date obtenerAnioMenor() {
/*     */     try {
/* 466 */       Query query = this.em.createNamedQuery("Librodecampo.obtenerAnioMenor");
/* 467 */       return (Date)query.getSingleResult();
/* 468 */     } catch (Exception e) {
/* 469 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public Librodecampo findByIdPoa(Integer idPoa) {
/*     */     try {
/* 475 */       Query query = this.em.createNamedQuery("Librodecampo.findByPoa");
/* 476 */       query.setParameter("idPoa", idPoa);
/* 477 */       return (Librodecampo)query.getSingleResult();
/* 478 */     } catch (Exception e) {
/* 479 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public List<Librodecampo> obtenerPorFechas(Date fechaini, Date fechafin) {
/* 484 */     Query query = this.em.createNamedQuery("Librodecampo.obtenerPorFechas");
/* 485 */     query.setParameter("fechaini", fechaini);
/* 486 */     query.setParameter("fechafin", fechafin);
/* 487 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Librodecampo> obtenerPorFechaIniCiclo(Date fechaini, Date fechafin) {
/* 491 */     Query query = this.em.createNamedQuery("Librodecampo.obtenerPorFechaIniCiclo");
/* 492 */     query.setParameter("fechaini", fechaini);
/* 493 */     query.setParameter("fechafin", fechafin);
/* 494 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Librodecampo> obtenerPorFechaIniCicloEstacion(Date fechaini, Date fechafin, int idestacion) {
/* 498 */     Query query = this.em.createNamedQuery("Librodecampo.obtenerPorFechaIniCicloEstacion");
/* 499 */     query.setParameter("fechaini", fechaini);
/* 500 */     query.setParameter("fechafin", fechafin);
/* 501 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 502 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Librodecampo> findByCodigolibrocampo(String codigolibrocampo) {
/* 506 */     Query query = this.em.createNamedQuery("Librodecampo.findByCodigolibrocampo");
/* 507 */     query.setParameter("codigolibrocampo", codigolibrocampo);
/* 508 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public Date obtenerMaxFechaLibros() {
/* 512 */     Query query = this.em.createNamedQuery("Librodecampo.obtenerMaxFecha");
/* 513 */     return (Date)query.getSingleResult();
/*     */   }
/*     */   
/*     */   public Date obtenerMinFechaLibros() {
/* 517 */     Query query = this.em.createNamedQuery("Librodecampo.obtenerMinFecha");
/* 518 */     return (Date)query.getSingleResult();
/*     */   }
/*     */   
/*     */   public Date obtenerMaxFechaLibrosEst(int idestacion) {
/* 522 */     Query query = this.em.createNamedQuery("Librodecampo.obtenerMaxFechaEstacion");
/* 523 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 524 */     return (Date)query.getSingleResult();
/*     */   }
/*     */   
/*     */   public Date obtenerMinFechaLibrosEst(int idestacion) {
/* 528 */     Query query = this.em.createNamedQuery("Librodecampo.obtenerMinFechaEstacion");
/* 529 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 530 */     return (Date)query.getSingleResult();
/*     */   }
/*     */   
/*     */   public Integer countLibrosEstacion(int idestacion) {
/*     */     try {
/* 535 */       Query query = this.em.createNamedQuery("Librodecampo.countLibrosEstacion");
/* 536 */       query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 537 */       Long i = (Long)query.getSingleResult();
/* 538 */       return Integer.valueOf(i.intValue());
/* 539 */     } catch (Exception e) {
/* 540 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public Integer countLibros() {
/* 545 */     Query query = this.em.createNamedQuery("Librodecampo.countLibros");
/* 546 */     return (Integer)query.getSingleResult();
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\LibrodecampoFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */