/*     */ package BS.Servicios.Logica;
/*     */ 
/*     */ import BS.Servicios.Entidades.Cabeceradocumento;
/*     */ import BS.Servicios.Entidades.Establecimiento;
/*     */ import BS.Servicios.Entidades.Puntoemision;
/*     */ import java.math.BigDecimal;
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
/*     */ @Stateless
/*     */ public class CabeceradocumentoFacade
/*     */   extends AbstractFacade<Cabeceradocumento>
/*     */ {
/*     */   @PersistenceContext(unitName = "INIAP")
/*     */   private EntityManager em;
/*     */   
/*     */   protected EntityManager getEntityManager() {
/*  30 */     return this.em;
/*     */   }
/*     */   
/*     */   public CabeceradocumentoFacade() {
/*  34 */     super(Cabeceradocumento.class);
/*     */   }
/*     */   
/*     */   public List<Cabeceradocumento> findByCliente(int idcliente) {
/*  38 */     Query query = this.em.createNamedQuery("Cabeceradocumento.findByIdcliente");
/*  39 */     query.setParameter("idcliente", Integer.valueOf(idcliente));
/*  40 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Cabeceradocumento> findByClienteProduccion(int idcliente) {
/*  44 */     Query query = this.em.createNamedQuery("Cabeceradocumento.findByIdclienteProduccion");
/*  45 */     query.setParameter("idcliente", Integer.valueOf(idcliente));
/*  46 */     return query.getResultList();
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Cabeceradocumento> findByAny(Boolean todas, int idcliente, Date fechaini, Date fechafin, Establecimiento establecimiento, Puntoemision puntoemision, Integer secuencialInt, Integer idtipodoc, String estado, Integer idEstacion, List<Integer> idsEstacion, String acta) {
/*  51 */     BigDecimal secuencial = BigDecimal.ZERO;
/*  52 */     List<Cabeceradocumento> factTodas = new ArrayList<>();
/*  53 */     if (secuencialInt != null) {
/*  54 */       secuencial = BigDecimal.valueOf(secuencialInt.intValue());
/*     */     }
/*  56 */     Query query = this.em.createNamedQuery("Cabeceradocumento.findByFechaemisionSecuecialClienteTipodoc");
/*  57 */     if (idtipodoc.intValue() != 0) {
/*  58 */       if (idcliente != 0) {
/*  59 */         if (fechaini != null && fechafin != null) {
/*  60 */           if (secuencial.compareTo(BigDecimal.ZERO) != 0) {
/*  61 */             query.setParameter("secuecialcabecera", secuencial);
/*     */           } else {
/*  63 */             query = this.em.createNamedQuery("Cabeceradocumento.findByFechaemisionClienteTipodoc");
/*     */           } 
/*  65 */           query.setParameter("fechaini", fechaini);
/*  66 */           query.setParameter("fechafin", fechafin);
/*     */         }
/*  68 */         else if (secuencial.compareTo(BigDecimal.ZERO) != 0) {
/*  69 */           query = this.em.createNamedQuery("Cabeceradocumento.findBySecuecialClienteTipodoc");
/*  70 */           query.setParameter("secuecialcabecera", secuencial);
/*     */         } else {
/*  72 */           query = this.em.createNamedQuery("Cabeceradocumento.findByClienteTipodoc");
/*     */         } 
/*     */         
/*  75 */         query.setParameter("idcliente", Integer.valueOf(idcliente));
/*     */       } else {
/*  77 */         query = this.em.createNamedQuery("Cabeceradocumento.findByFechaemisionSecuecialTipodoc");
/*  78 */         if (fechaini != null && fechafin != null) {
/*  79 */           if (secuencial.compareTo(BigDecimal.ZERO) != 0) {
/*  80 */             query.setParameter("secuecialcabecera", secuencial);
/*     */           } else {
/*  82 */             query = this.em.createNamedQuery("Cabeceradocumento.findByFechaemisionTipodoc");
/*     */           } 
/*  84 */           query.setParameter("fechaini", fechaini);
/*  85 */           query.setParameter("fechafin", fechafin);
/*     */         }
/*  87 */         else if (secuencial.compareTo(BigDecimal.ZERO) != 0) {
/*  88 */           query = this.em.createNamedQuery("Cabeceradocumento.findBySecuecialTipodoc");
/*  89 */           query.setParameter("secuecialcabecera", secuencial);
/*     */         } else {
/*  91 */           query = this.em.createNamedQuery("Cabeceradocumento.findByTipodoc");
/*     */         } 
/*     */       } 
/*     */       
/*  95 */       query.setParameter("idtipofactura", idtipodoc);
/*     */     } else {
/*  97 */       query = this.em.createNamedQuery("Cabeceradocumento.findByFechaemisionSecuecialCliente");
/*  98 */       if (idcliente != 0) {
/*  99 */         if (fechaini != null && fechafin != null) {
/* 100 */           if (secuencial.compareTo(BigDecimal.ZERO) != 0) {
/* 101 */             query.setParameter("secuecialcabecera", secuencial);
/*     */           } else {
/* 103 */             query = this.em.createNamedQuery("Cabeceradocumento.findByFechaemisionCliente");
/*     */           } 
/* 105 */           query.setParameter("fechaini", fechaini);
/* 106 */           query.setParameter("fechafin", fechafin);
/*     */         }
/* 108 */         else if (secuencial.compareTo(BigDecimal.ZERO) != 0) {
/* 109 */           query = this.em.createNamedQuery("Cabeceradocumento.findBySecuecialCliente");
/* 110 */           query.setParameter("secuecialcabecera", secuencial);
/*     */         } else {
/* 112 */           query = this.em.createNamedQuery("Cabeceradocumento.findByClienteTodas");
/*     */         } 
/*     */         
/* 115 */         query.setParameter("idcliente", Integer.valueOf(idcliente));
/*     */       } else {
/* 117 */         query = this.em.createNamedQuery("Cabeceradocumento.findByFechaemisionSecuencial");
/* 118 */         if (fechaini != null && fechafin != null) {
/* 119 */           if (secuencial.compareTo(BigDecimal.ZERO) != 0) {
/* 120 */             query.setParameter("secuecialcabecera", secuencial);
/*     */           } else {
/* 122 */             query = this.em.createNamedQuery("Cabeceradocumento.findByFechaemision");
/*     */           } 
/* 124 */           query.setParameter("fechaini", fechaini);
/* 125 */           query.setParameter("fechafin", fechafin);
/*     */         } else {
/* 127 */           query = this.em.createNamedQuery("Cabeceradocumento.findBySecuencial");
/* 128 */           if (secuencial.compareTo(BigDecimal.ZERO) != 0) {
/* 129 */             query.setParameter("secuecialcabecera", secuencial);
/*     */           } else {
/* 131 */             query = this.em.createNamedQuery("Cabeceradocumento.findAll");
/*     */           } 
/*     */         } 
/*     */       } 
/*     */     } 
/* 136 */     List<Cabeceradocumento> facts = query.getResultList();
/* 137 */     if (idtipodoc.intValue() == 1 && establecimiento != null && establecimiento.getIdestablecimiento() != null && establecimiento.getIdestablecimiento().intValue() != 0) {
/* 138 */       for (Cabeceradocumento cabeceradocumento : facts) {
/* 139 */         if (cabeceradocumento.getIdestablecimiento() != null && cabeceradocumento.getIdestablecimiento().getIdestablecimiento() == establecimiento.getIdestablecimiento()) {
/* 140 */           if (puntoemision != null && puntoemision.getIdpuntoemision() != null && puntoemision.getIdpuntoemision().intValue() != 0) {
/* 141 */             if (cabeceradocumento.getIdpuntoemision().getIdpuntoemision() == puntoemision.getIdpuntoemision()) {
/* 142 */               factTodas.add(cabeceradocumento); continue;
/*     */             } 
/* 144 */             factTodas.add(cabeceradocumento);
/*     */             continue;
/*     */           } 
/* 147 */           factTodas.add(cabeceradocumento);
/*     */         }
/*     */       
/*     */       }
/*     */     
/* 152 */     } else if (acta == null) {
/* 153 */       factTodas.addAll(facts);
/*     */     } else {
/* 155 */       for (Cabeceradocumento doc : facts) {
/* 156 */         if (doc != null && doc.getNumerointerno() != null) {
/* 157 */           String num = doc.getNumerointerno();
/* 158 */           if (num.contains(acta)) {
/* 159 */             factTodas.add(doc);
/*     */           }
/*     */         } 
/*     */       } 
/*     */     } 
/*     */     
/* 165 */     List<Integer> estsId = new ArrayList<>();
/* 166 */     if (idEstacion != null && idEstacion.intValue() != 0) {
/* 167 */       estsId.add(idEstacion);
/* 168 */     } else if (idsEstacion != null && !idsEstacion.isEmpty()) {
/* 169 */       estsId.addAll(idsEstacion);
/*     */     } 
/* 171 */     if (!estsId.isEmpty()) {
/* 172 */       List<Cabeceradocumento> factTodas2 = new ArrayList<>();
/* 173 */       for (Cabeceradocumento cabeceradocumento : factTodas) {
/* 174 */         for (Integer idEst : estsId) {
/* 175 */           if (cabeceradocumento.getIdestacion().getIdestacion() == idEst) {
/* 176 */             factTodas2.add(cabeceradocumento);
/*     */           }
/*     */         } 
/*     */       } 
/*     */       
/* 181 */       factTodas = factTodas2;
/*     */     } 
/* 183 */     if (estado != null && !"".equals(estado)) {
/* 184 */       List<Cabeceradocumento> factTodas2 = new ArrayList<>();
/* 185 */       for (Cabeceradocumento cabeceradocumento : factTodas) {
/* 186 */         if ("AN".equals(estado)) {
/* 187 */           if (cabeceradocumento.getEstadocabecera() != null && cabeceradocumento.getEstadocabecera().equals(estado))
/* 188 */             factTodas2.add(cabeceradocumento);  continue;
/*     */         } 
/* 190 */         if ("N".equals(estado)) {
/* 191 */           if ((cabeceradocumento.getEstadocabecera() == null && cabeceradocumento.getEstadopagocabecera() == null) || (cabeceradocumento
/* 192 */             .getEstadocabecera() != null && !cabeceradocumento.getEstadocabecera().equals("AN") && cabeceradocumento
/* 193 */             .getEstadopagocabecera() != null && !cabeceradocumento.getEstadopagocabecera().equals("PA")))
/* 194 */             factTodas2.add(cabeceradocumento);  continue;
/*     */         } 
/* 196 */         if ("PA".equals(estado) && 
/* 197 */           cabeceradocumento.getEstadopagocabecera() != null && cabeceradocumento.getEstadopagocabecera().equals(estado)) {
/* 198 */           factTodas2.add(cabeceradocumento);
/*     */         }
/*     */       } 
/*     */       
/* 202 */       factTodas = factTodas2;
/*     */     } 
/* 204 */     return factTodas;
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
/*     */   public Cabeceradocumento findUltimaByIdcliente(int idcliente) {
/* 268 */     Cabeceradocumento cab = null;
/* 269 */     Query query = this.em.createNamedQuery("Cabeceradocumento.findUltimaByIdcliente");
/* 270 */     query.setParameter("idcliente", Integer.valueOf(idcliente));
/* 271 */     List<Integer> docs = query.getResultList();
/* 272 */     if (docs != null && docs.size() != 0) {
/* 273 */       Integer idCab = Integer.valueOf(0);
/* 274 */       if (docs != null && docs.size() == 1) {
/* 275 */         idCab = docs.get(0);
/*     */       }
/* 277 */       if (idCab != null && idCab.intValue() != 0) {
/* 278 */         cab = find(idCab);
/*     */       }
/*     */     } 
/* 281 */     return cab;
/*     */   }
/*     */   
/*     */   public Cabeceradocumento findUltimaProformaByCliente(int idcliente) {
/* 285 */     Cabeceradocumento cab = null;
/* 286 */     Query query = this.em.createNamedQuery("Cabeceradocumento.findUltimaProformaByCliente");
/* 287 */     query.setParameter("idcliente", Integer.valueOf(idcliente));
/* 288 */     List<Integer> docs = query.getResultList();
/* 289 */     if (docs != null && docs.size() != 0) {
/* 290 */       Integer idCab = Integer.valueOf(0);
/* 291 */       if (docs != null && docs.size() == 1) {
/* 292 */         idCab = docs.get(0);
/*     */       }
/* 294 */       if (idCab != null && idCab.intValue() != 0) {
/* 295 */         cab = find(idCab);
/*     */       }
/*     */     } 
/* 298 */     return cab;
/*     */   }
/*     */   
/*     */   public Cabeceradocumento findUltimaDarBajaByCliente(int idcliente) {
/* 302 */     Cabeceradocumento cab = null;
/* 303 */     Query query = this.em.createNamedQuery("Cabeceradocumento.findUltimaDarBajaByCliente");
/* 304 */     query.setParameter("idcliente", Integer.valueOf(idcliente));
/* 305 */     List<Integer> docs = query.getResultList();
/* 306 */     if (docs != null && docs.size() != 0) {
/* 307 */       Integer idCab = Integer.valueOf(0);
/* 308 */       if (docs != null && docs.size() == 1) {
/* 309 */         idCab = docs.get(0);
/*     */       }
/* 311 */       if (idCab != null && idCab.intValue() != 0) {
/* 312 */         cab = find(idCab);
/*     */       }
/*     */     } 
/* 315 */     return cab;
/*     */   }
/*     */   
/*     */   public Cabeceradocumento findUltimaByCliente(Integer idcliente, Integer idestablecimiento, Integer idpuntoemision) {
/* 319 */     Cabeceradocumento cab = null;
/* 320 */     Query query = this.em.createNamedQuery("Cabeceradocumento.findUltimaByCliente");
/* 321 */     query.setParameter("idcliente", idcliente);
/* 322 */     query.setParameter("idestablecimiento", idestablecimiento);
/* 323 */     query.setParameter("idpuntoemision", idpuntoemision);
/* 324 */     List<Integer> docs = query.getResultList();
/* 325 */     if (docs != null && docs.size() != 0) {
/* 326 */       Integer idCab = Integer.valueOf(0);
/* 327 */       if (docs != null && docs.size() == 1) {
/* 328 */         idCab = docs.get(0);
/*     */       }
/* 330 */       if (idCab != null && idCab.intValue() != 0) {
/* 331 */         cab = find(idCab);
/*     */       }
/*     */     } 
/* 334 */     return cab;
/*     */   }
/*     */   
/*     */   public Cabeceradocumento findUltimaFac(Integer idestablecimiento, Integer idpuntoemision) {
/* 338 */     Cabeceradocumento cab = null;
/* 339 */     Query query = this.em.createNamedQuery("Cabeceradocumento.findUltimaFac");
/*     */     
/* 341 */     query.setParameter("idestablecimiento", idestablecimiento);
/* 342 */     query.setParameter("idpuntoemision", idpuntoemision);
/* 343 */     List<Integer> docs = query.getResultList();
/* 344 */     if (docs != null && docs.size() != 0) {
/* 345 */       Integer idCab = Integer.valueOf(0);
/* 346 */       if (docs != null && docs.size() == 1) {
/* 347 */         idCab = docs.get(0);
/*     */       }
/* 349 */       if (idCab != null && idCab.intValue() != 0) {
/* 350 */         cab = find(idCab);
/*     */       }
/*     */     } 
/* 353 */     return cab;
/*     */   }
/*     */   
/*     */   public Cabeceradocumento findUltimaFacEstacion(Integer idestablecimiento, Integer idpuntoemision, Integer idestacion) {
/* 357 */     Cabeceradocumento cab = null;
/* 358 */     Query query = this.em.createNamedQuery("Cabeceradocumento.findUltimaFacEstacion");
/* 359 */     query.setParameter("idestacion", idestacion);
/* 360 */     query.setParameter("idestablecimiento", idestablecimiento);
/* 361 */     query.setParameter("idpuntoemision", idpuntoemision);
/* 362 */     List<Integer> docs = query.getResultList();
/* 363 */     if (docs != null && docs.size() != 0) {
/* 364 */       Integer idCab = Integer.valueOf(0);
/* 365 */       if (docs != null && docs.size() == 1) {
/* 366 */         idCab = docs.get(0);
/*     */       }
/* 368 */       if (idCab != null && idCab.intValue() != 0) {
/* 369 */         cab = find(idCab);
/*     */       }
/*     */     } 
/* 372 */     return cab;
/*     */   }
/*     */   
/*     */   public Cabeceradocumento findUltimaFacSecEstacion(Integer idestablecimiento, Integer idpuntoemision, Integer idestacion) {
/* 376 */     Cabeceradocumento cab = null;
/* 377 */     Query query = this.em.createNamedQuery("Cabeceradocumento.findUltimaFacSecEstacion");
/* 378 */     query.setParameter("idestacion", idestacion);
/* 379 */     query.setParameter("idestablecimiento", idestablecimiento);
/* 380 */     query.setParameter("idpuntoemision", idpuntoemision);
/* 381 */     List<BigDecimal> docs = query.getResultList();
/* 382 */     if (docs != null && docs.size() != 0) {
/* 383 */       BigDecimal idCab = BigDecimal.ZERO;
/* 384 */       if (docs != null && docs.size() == 1) {
/* 385 */         idCab = docs.get(0);
/*     */       }
/* 387 */       if (idCab != null && idCab.compareTo(BigDecimal.ZERO) != 0) {
/* 388 */         cab = new Cabeceradocumento();
/* 389 */         cab.setSecuecialcabecera(idCab);
/*     */       } 
/*     */     } 
/* 392 */     return cab;
/*     */   }
/*     */   
/*     */   public Cabeceradocumento findUltimaProformaEstacion(Integer idestacion) {
/* 396 */     Cabeceradocumento cab = null;
/* 397 */     Query query = this.em.createNamedQuery("Cabeceradocumento.findUltimaProformaEstacion");
/* 398 */     query.setParameter("idestacion", idestacion);
/* 399 */     List<Integer> docs = query.getResultList();
/* 400 */     if (docs != null && docs.size() != 0) {
/* 401 */       Integer idCab = Integer.valueOf(0);
/* 402 */       if (docs != null && docs.size() == 1) {
/* 403 */         idCab = docs.get(0);
/*     */       }
/* 405 */       if (idCab != null && idCab.intValue() != 0) {
/* 406 */         cab = find(idCab);
/*     */       }
/*     */     } 
/* 409 */     return cab;
/*     */   }
/*     */   
/*     */   public Cabeceradocumento findUltimaProformaSecEstacion(Integer idestacion) {
/* 413 */     Cabeceradocumento cab = null;
/* 414 */     Query query = this.em.createNamedQuery("Cabeceradocumento.findUltimaProformaSecEstacion");
/* 415 */     query.setParameter("idestacion", idestacion);
/* 416 */     List<BigDecimal> docs = query.getResultList();
/* 417 */     if (docs != null && docs.size() != 0) {
/* 418 */       BigDecimal idCab = BigDecimal.ZERO;
/* 419 */       if (docs != null && docs.size() == 1) {
/* 420 */         idCab = docs.get(0);
/*     */       }
/* 422 */       if (idCab != null && idCab.compareTo(BigDecimal.ZERO) != 0) {
/* 423 */         cab = new Cabeceradocumento();
/* 424 */         cab.setSecuecialcabecera(idCab);
/*     */       } 
/*     */     } 
/* 427 */     return cab;
/*     */   }
/*     */   
/*     */   public Cabeceradocumento findUltimaDarBajaEstacion(Integer idestacion) {
/* 431 */     Cabeceradocumento cab = null;
/* 432 */     Query query = this.em.createNamedQuery("Cabeceradocumento.findUltimaDarBajaEstacion");
/* 433 */     query.setParameter("idestacion", idestacion);
/* 434 */     List<Integer> docs = query.getResultList();
/* 435 */     if (docs != null && docs.size() != 0) {
/* 436 */       Integer idCab = Integer.valueOf(0);
/* 437 */       if (docs != null && docs.size() == 1) {
/* 438 */         idCab = docs.get(0);
/*     */       }
/* 440 */       if (idCab != null && idCab.intValue() != 0) {
/* 441 */         cab = find(idCab);
/*     */       }
/*     */     } 
/* 444 */     return cab;
/*     */   }
/*     */   
/*     */   public Cabeceradocumento findUltimaDarBajaSecEstacion(Integer idestacion) {
/* 448 */     Cabeceradocumento cab = null;
/* 449 */     Query query = this.em.createNamedQuery("Cabeceradocumento.findUltimaDarBajaSecEstacion");
/* 450 */     query.setParameter("idestacion", idestacion);
/* 451 */     List<BigDecimal> docs = query.getResultList();
/* 452 */     if (docs != null && docs.size() != 0) {
/* 453 */       BigDecimal idCab = BigDecimal.ZERO;
/* 454 */       if (docs != null && docs.size() == 1) {
/* 455 */         idCab = docs.get(0);
/*     */       }
/* 457 */       if (idCab != null && idCab.compareTo(BigDecimal.ZERO) != 0) {
/* 458 */         cab = new Cabeceradocumento();
/* 459 */         cab.setSecuecialcabecera(idCab);
/*     */       } 
/*     */     } 
/* 462 */     return cab;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Servicios\Logica\CabeceradocumentoFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */