/*     */ package BS.Servicios.Logica;
/*     */ 
/*     */ import BS.Servicios.Entidades.Ordentrabajolab;
/*     */ import java.math.BigInteger;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Date;
/*     */ import java.util.List;
/*     */ import javax.ejb.Stateless;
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
/*     */ public class OrdentrabajolabFacade
/*     */   extends AbstractFacade<Ordentrabajolab>
/*     */ {
/*     */   @PersistenceContext(unitName = "INIAP")
/*     */   private EntityManager em;
/*     */   
/*     */   protected EntityManager getEntityManager() {
/*  30 */     return this.em;
/*     */   }
/*     */   
/*     */   public OrdentrabajolabFacade() {
/*  34 */     super(Ordentrabajolab.class);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Ordentrabajolab> findAll() {
/*  39 */     Query query = this.em.createNamedQuery("Ordentrabajolab.findAll");
/*  40 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Ordentrabajolab> findbyEstado(String estadoorden) {
/*  44 */     Query query = this.em.createNamedQuery("Ordentrabajolab.findByEstadoorden");
/*  45 */     query.setParameter("estadoorden", estadoorden);
/*  46 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Ordentrabajolab> findByNumeroorden(BigInteger numeroorden) {
/*  50 */     Query query = this.em.createNamedQuery("Ordentrabajolab.findByNumeroorden");
/*  51 */     query.setParameter("numeroorden", numeroorden);
/*  52 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Ordentrabajolab> findByEstadoEstacion(String estadoorden, Integer idestacion) {
/*  56 */     Query query = this.em.createNamedQuery("Ordentrabajolab.findByEstacion");
/*  57 */     if (estadoorden != null) {
/*  58 */       query = this.em.createNamedQuery("Ordentrabajolab.findByEstadoEstacion");
/*  59 */       query.setParameter("estadoorden", estadoorden);
/*     */     } 
/*  61 */     query.setParameter("idestacion", idestacion);
/*  62 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public Ordentrabajolab findbyCodigo(String codigo) {
/*  66 */     Ordentrabajolab orden = null;
/*     */     try {
/*  68 */       Query querySol = this.em.createNamedQuery("Ordentrabajolab.findByCodigo");
/*  69 */       querySol.setParameter("codigo", codigo);
/*  70 */       orden = (Ordentrabajolab)querySol.getSingleResult();
/*  71 */     } catch (Exception e) {
/*  72 */       return null;
/*     */     } 
/*  74 */     return orden;
/*     */   }
/*     */   
/*     */   public List<Ordentrabajolab> findByAny1(Integer idCliente, Date fechaini, Date fechafin, Integer secuencialN, String estadoOrden, Integer idlaboratorio) {
/*  78 */     List<Ordentrabajolab> ordenes = new ArrayList<>();
/*  79 */     Query query = this.em.createNamedQuery("Ordentrabajolab.findAll");
/*  80 */     if (idlaboratorio != null && idlaboratorio.intValue() != 0) {
/*  81 */       query = this.em.createNamedQuery("Ordentrabajolab.findByIdlaboratorio");
/*  82 */       if (estadoOrden != null && !estadoOrden.isEmpty()) {
/*  83 */         query = this.em.createNamedQuery("Ordentrabajolab.findByEstadoEstacion");
/*  84 */         query.setParameter("estadoorden", estadoOrden);
/*     */       } 
/*  86 */       query.setParameter("idlaboratorio", idlaboratorio);
/*     */     }
/*  88 */     else if (estadoOrden != null && !estadoOrden.isEmpty()) {
/*  89 */       query = this.em.createNamedQuery("Ordentrabajolab.findByEstadoorden");
/*  90 */       query.setParameter("estadoorden", estadoOrden);
/*     */     } 
/*     */     
/*  93 */     ordenes = query.getResultList();
/*  94 */     return ordenes;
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
/*     */   public List<Ordentrabajolab> findByAny(String tipo, Integer idcliente, Date fechaini, Date fechafin, Integer numeroOrden, String estadoOrden, Integer idlaboratorio, Integer idestacion, String codigo) {
/* 263 */     Query query = this.em.createNamedQuery("Ordentrabajolab.findAll");
/* 264 */     if (idlaboratorio != null && idlaboratorio.intValue() != 0) {
/* 265 */       query = this.em.createNamedQuery("Ordentrabajolab.findByIdlaboratorio");
/* 266 */       if (estadoOrden != null && !estadoOrden.isEmpty()) {
/* 267 */         query = this.em.createNamedQuery("Ordentrabajolab.findByEstadoLaboratorio");
/* 268 */         if (numeroOrden != null && numeroOrden.intValue() != 0) {
/* 269 */           query = this.em.createNamedQuery("Ordentrabajolab.findByEstadoLaboratorioNumero");
/* 270 */           if (fechaini != null && fechafin != null) {
/* 271 */             query = this.em.createNamedQuery("Ordentrabajolab.findByEstadoLaboratorioNumeroFecha");
/* 272 */             if (idcliente != null && idcliente.intValue() != 0) {
/* 273 */               query = this.em.createNamedQuery("Ordentrabajolab.findByEstadoLaboratorioNumeroFechaCliente");
/* 274 */               query.setParameter("idcliente", idcliente);
/*     */             } 
/* 276 */             query.setParameter("fechaini", fechaini);
/* 277 */             query.setParameter("fechafin", fechafin);
/*     */           }
/* 279 */           else if (idcliente != null && idcliente.intValue() != 0) {
/* 280 */             query = this.em.createNamedQuery("Ordentrabajolab.findByEstadoLaboratorioNumeroCliente");
/* 281 */             query.setParameter("idcliente", idcliente);
/*     */           } 
/*     */           
/* 284 */           query.setParameter("numeroorden", numeroOrden);
/*     */         }
/* 286 */         else if (fechaini != null && fechafin != null) {
/* 287 */           query = this.em.createNamedQuery("Ordentrabajolab.findByEstadoLaboratorioFecha");
/* 288 */           if (idcliente != null && idcliente.intValue() != 0) {
/* 289 */             query = this.em.createNamedQuery("Ordentrabajolab.findByEstadoLaboratorioFechaCliente");
/* 290 */             query.setParameter("idcliente", idcliente);
/*     */           } 
/* 292 */           query.setParameter("fechaini", fechaini);
/* 293 */           query.setParameter("fechafin", fechafin);
/*     */         }
/* 295 */         else if (idcliente != null && idcliente.intValue() != 0) {
/* 296 */           query = this.em.createNamedQuery("Ordentrabajolab.findByEstadoLaboratorioCliente");
/* 297 */           query.setParameter("idcliente", idcliente);
/*     */         } 
/*     */ 
/*     */         
/* 301 */         query.setParameter("estadoorden", estadoOrden);
/*     */       }
/* 303 */       else if (numeroOrden != null && numeroOrden.intValue() != 0) {
/* 304 */         query = this.em.createNamedQuery("Ordentrabajolab.findByLaboratorioNumero");
/* 305 */         if (fechaini != null && fechafin != null) {
/* 306 */           query = this.em.createNamedQuery("Ordentrabajolab.findByLaboratorioNumeroFecha");
/* 307 */           if (idcliente != null && idcliente.intValue() != 0) {
/* 308 */             query = this.em.createNamedQuery("Ordentrabajolab.findByLaboratorioNumeroFechaCliente");
/* 309 */             query.setParameter("idcliente", idcliente);
/*     */           } 
/* 311 */           query.setParameter("fechaini", fechaini);
/* 312 */           query.setParameter("fechafin", fechafin);
/*     */         }
/* 314 */         else if (idcliente != null && idcliente.intValue() != 0) {
/* 315 */           query = this.em.createNamedQuery("Ordentrabajolab.findByLaboratorioNumeroCliente");
/* 316 */           query.setParameter("idcliente", idcliente);
/*     */         } 
/*     */         
/* 319 */         query.setParameter("numeroorden", numeroOrden);
/*     */       }
/* 321 */       else if (fechaini != null && fechafin != null) {
/* 322 */         query = this.em.createNamedQuery("Ordentrabajolab.findByLaboratorioFecha");
/* 323 */         if (idcliente != null && idcliente.intValue() != 0) {
/* 324 */           query = this.em.createNamedQuery("Ordentrabajolab.findByLaboratorioFechaCliente");
/* 325 */           query.setParameter("idcliente", idcliente);
/*     */         } 
/* 327 */         query.setParameter("fechaini", fechaini);
/* 328 */         query.setParameter("fechafin", fechafin);
/*     */       }
/* 330 */       else if (idcliente != null && idcliente.intValue() != 0) {
/* 331 */         query = this.em.createNamedQuery("Ordentrabajolab.findByLaboratorioCliente");
/* 332 */         query.setParameter("idcliente", idcliente);
/*     */       } 
/*     */ 
/*     */ 
/*     */       
/* 337 */       query.setParameter("idlaboratorio", idlaboratorio);
/*     */     }
/* 339 */     else if (estadoOrden != null && !estadoOrden.isEmpty()) {
/* 340 */       query = this.em.createNamedQuery("Ordentrabajolab.findByEstadoorden");
/* 341 */       if (numeroOrden != null && numeroOrden.intValue() != 0) {
/* 342 */         query = this.em.createNamedQuery("Ordentrabajolab.findByEstadoNumero");
/* 343 */         if (fechaini != null && fechafin != null) {
/* 344 */           query = this.em.createNamedQuery("Ordentrabajolab.findByEstadoNumeroFecha");
/* 345 */           if (idcliente != null && idcliente.intValue() != 0) {
/* 346 */             query = this.em.createNamedQuery("Ordentrabajolab.findByEstadoNumeroFechaCliente");
/* 347 */             query.setParameter("idcliente", idcliente);
/*     */           } 
/* 349 */           query.setParameter("fechaini", fechaini);
/* 350 */           query.setParameter("fechafin", fechafin);
/*     */         }
/* 352 */         else if (idcliente != null && idcliente.intValue() != 0) {
/* 353 */           query = this.em.createNamedQuery("Ordentrabajolab.findByEstadoNumeroCliente");
/* 354 */           query.setParameter("idcliente", idcliente);
/*     */         } 
/*     */         
/* 357 */         query.setParameter("numeroorden", numeroOrden);
/*     */       }
/* 359 */       else if (fechaini != null && fechafin != null) {
/* 360 */         query = this.em.createNamedQuery("Ordentrabajolab.findByEstadoFecha");
/* 361 */         if (idcliente != null && idcliente.intValue() != 0) {
/* 362 */           query = this.em.createNamedQuery("Ordentrabajolab.findByEstadoFechaCliente");
/* 363 */           query.setParameter("idcliente", idcliente);
/*     */         } 
/* 365 */         query.setParameter("fechaini", fechaini);
/* 366 */         query.setParameter("fechafin", fechafin);
/*     */       }
/* 368 */       else if (idcliente != null && idcliente.intValue() != 0) {
/* 369 */         query = this.em.createNamedQuery("Ordentrabajolab.findByEstadoCliente");
/* 370 */         query.setParameter("idcliente", idcliente);
/*     */       } 
/*     */ 
/*     */       
/* 374 */       query.setParameter("estadoorden", estadoOrden);
/*     */     }
/* 376 */     else if (numeroOrden != null && numeroOrden.intValue() != 0) {
/* 377 */       query = this.em.createNamedQuery("Ordentrabajolab.findByNumero");
/* 378 */       if (fechaini != null && fechafin != null) {
/* 379 */         query = this.em.createNamedQuery("Ordentrabajolab.findByNumeroFecha");
/* 380 */         if (idcliente != null && idcliente.intValue() != 0) {
/* 381 */           query = this.em.createNamedQuery("Ordentrabajolab.findByNumeroFechaCliente");
/* 382 */           query.setParameter("idcliente", idcliente);
/*     */         } 
/* 384 */         query.setParameter("fechaini", fechaini);
/* 385 */         query.setParameter("fechafin", fechafin);
/*     */       }
/* 387 */       else if (idcliente != null && idcliente.intValue() != 0) {
/* 388 */         query = this.em.createNamedQuery("Ordentrabajolab.findByNumeroCliente");
/* 389 */         query.setParameter("idcliente", idcliente);
/*     */       } 
/*     */       
/* 392 */       query.setParameter("numeroorden", numeroOrden);
/*     */     }
/* 394 */     else if (fechaini != null && fechafin != null) {
/* 395 */       query = this.em.createNamedQuery("Ordentrabajolab.findByFecha");
/* 396 */       if (idcliente != null && idcliente.intValue() != 0) {
/* 397 */         query = this.em.createNamedQuery("Ordentrabajolab.findByFechaCliente");
/* 398 */         query.setParameter("idcliente", idcliente);
/*     */       } 
/* 400 */       query.setParameter("fechaini", fechaini);
/* 401 */       query.setParameter("fechafin", fechafin);
/*     */     }
/* 403 */     else if (idcliente != null && idcliente.intValue() != 0) {
/* 404 */       query = this.em.createNamedQuery("Ordentrabajolab.findByCliente");
/* 405 */       query.setParameter("idcliente", idcliente);
/*     */     } 
/*     */ 
/*     */ 
/*     */ 
/*     */     
/* 411 */     List<Ordentrabajolab> ordenesEstacion = query.getResultList();
/* 412 */     List<Ordentrabajolab> ordenesCodigo = new ArrayList<>();
/* 413 */     List<Ordentrabajolab> ordenesTipo = new ArrayList<>();
/* 414 */     List<Ordentrabajolab> ordenes = new ArrayList<>();
/* 415 */     if ((idlaboratorio == null || idlaboratorio.intValue() == 0) && idestacion != null && idestacion.intValue() != 0) {
/* 416 */       for (Ordentrabajolab orden : ordenesEstacion) {
/* 417 */         if (orden.getIdlaboratorio().getIdestacion().getIdestacion().equals(idestacion)) {
/* 418 */           ordenesCodigo.add(orden);
/*     */         }
/*     */       } 
/*     */     } else {
/* 422 */       ordenesCodigo.addAll(ordenesEstacion);
/*     */     } 
/* 424 */     if (codigo != null && !codigo.isEmpty()) {
/* 425 */       for (Ordentrabajolab orden : ordenesCodigo) {
/* 426 */         if (orden.getCodigo().contains(codigo)) {
/* 427 */           ordenesTipo.add(orden);
/*     */         }
/*     */       } 
/*     */     } else {
/* 431 */       ordenesTipo.addAll(ordenesCodigo);
/*     */     } 
/*     */     
/* 434 */     if (tipo != null && !tipo.isEmpty()) {
/* 435 */       for (Ordentrabajolab orden : ordenesTipo) {
/* 436 */         if (tipo.equals("P")) {
/*     */           
/* 438 */           ordenes.add(orden);
/*     */           continue;
/*     */         } 
/* 441 */         if (orden.getEstadoorden() != null && (orden.getEstadoorden().equals("ASI") || orden.getEstadoorden().equals("FIN") || orden.getEstadoorden().equals("PAG"))) {
/* 442 */           ordenes.add(orden);
/*     */         }
/*     */       } 
/*     */     } else {
/*     */       
/* 447 */       ordenes.addAll(ordenesTipo);
/*     */     } 
/*     */     
/* 450 */     return ordenes;
/*     */   }
/*     */   
/*     */   public BigInteger obtenerMaximoNumeroEstacion(Integer idestacion) {
/*     */     try {
/* 455 */       Query query = this.em.createNamedQuery("Ordentrabajolab.obtenerMaximoNumeroEstacion");
/* 456 */       query.setParameter("idestacion", idestacion);
/* 457 */       return (BigInteger)query.getSingleResult();
/* 458 */     } catch (Exception e) {
/* 459 */       return null;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Logica\OrdentrabajolabFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */