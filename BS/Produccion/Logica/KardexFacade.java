/*     */ package BS.Produccion.Logica;
/*     */ 
/*     */ import BS.Produccion.Entidades.Kardex;
/*     */ import java.math.BigDecimal;
/*     */ import java.util.ArrayList;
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
/*     */ 
/*     */ 
/*     */ @Stateless
/*     */ public class KardexFacade
/*     */   extends AbstractFacade<Kardex>
/*     */ {
/*     */   @PersistenceContext(unitName = "INIAP")
/*     */   private EntityManager em;
/*     */   
/*     */   protected EntityManager getEntityManager() {
/*  31 */     return this.em;
/*     */   }
/*     */ 
/*     */   
/*     */   public KardexFacade() {
/*  36 */     super(Kardex.class);
/*     */   }
/*     */   
/*     */   public Kardex findByCategoriaVariedad(int idcategoria, int idvariedad) {
/*     */     try {
/*  41 */       Query query = this.em.createNamedQuery("Kardex.findByCategoriaVariedad");
/*  42 */       query.setParameter("idcategoria", Integer.valueOf(idcategoria));
/*  43 */       query.setParameter("idvariedad", Integer.valueOf(idvariedad));
/*  44 */       return (Kardex)query.getSingleResult();
/*  45 */     } catch (Exception ex) {
/*  46 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public Kardex findByCategoriaVariedadDetalle(int idcategoria, int idvariedad, String detalle) {
/*     */     try {
/*  52 */       Query query = this.em.createNamedQuery("Kardex.findByCategoriaVariedadDetalle");
/*  53 */       query.setParameter("idcategoria", Integer.valueOf(idcategoria));
/*  54 */       query.setParameter("idvariedad", Integer.valueOf(idvariedad));
/*  55 */       query.setParameter("detalle", detalle);
/*  56 */       return (Kardex)query.getSingleResult();
/*  57 */     } catch (Exception ex) {
/*  58 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public Kardex findByCategoriaVariedadDetalleEstacion(int idcategoria, int idvariedad, String detalle, int idestacion) {
/*     */     try {
/*  64 */       Query query = this.em.createNamedQuery("Kardex.findByCategoriaVariedadDetalleEstacion");
/*  65 */       query.setParameter("idcategoria", Integer.valueOf(idcategoria));
/*  66 */       query.setParameter("idvariedad", Integer.valueOf(idvariedad));
/*  67 */       query.setParameter("detalle", detalle);
/*  68 */       query.setParameter("idestacion", Integer.valueOf(idestacion));
/*  69 */       return (Kardex)query.getSingleResult();
/*  70 */     } catch (Exception ex) {
/*  71 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public Kardex findByCategoriaVariedadDetalleEstacionUnidad(int idcategoria, int idvariedad, String detalle, int idestacion, Integer idunidad) {
/*     */     try {
/*  78 */       Query query = this.em.createNamedQuery("Kardex.findByCategoriaVariedadDetalleEstacion");
/*  79 */       if (idunidad != null) {
/*  80 */         query = this.em.createNamedQuery("Kardex.findByCategoriaVariedadDetalleEstacionUnidad");
/*  81 */         query.setParameter("idunidad", idunidad);
/*     */       } 
/*  83 */       query.setParameter("idcategoria", Integer.valueOf(idcategoria));
/*  84 */       query.setParameter("idvariedad", Integer.valueOf(idvariedad));
/*  85 */       query.setParameter("detalle", detalle);
/*  86 */       query.setParameter("idestacion", Integer.valueOf(idestacion));
/*  87 */       return (Kardex)query.getSingleResult();
/*  88 */     } catch (Exception ex) {
/*  89 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public List<Kardex> findByExistenteEstacion(int idestacion) {
/*     */     try {
/*  95 */       Query query = this.em.createNamedQuery("Kardex.findBySaldoMayor");
/*  96 */       query.setParameter("valor", BigDecimal.ZERO);
/*  97 */       List<Kardex> resultados = query.getResultList();
/*  98 */       List<Kardex> filtrados = new ArrayList<>();
/*  99 */       for (Kardex resultado : resultados) {
/*     */         
/* 101 */         if (resultado.getIdestacion().getIdestacion().intValue() == idestacion) {
/* 102 */           filtrados.add(resultado);
/*     */         }
/*     */       } 
/* 105 */       return filtrados;
/* 106 */     } catch (Exception ex) {
/* 107 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public List<Kardex> findByExistenteEstacionSemillas(int idestacion) {
/*     */     try {
/* 113 */       Query query = this.em.createNamedQuery("Kardex.findBySaldoMayorSemillas");
/* 114 */       query.setParameter("valor", BigDecimal.ZERO);
/* 115 */       List<Kardex> resultados = query.getResultList();
/* 116 */       List<Kardex> filtrados = new ArrayList<>();
/* 117 */       for (Kardex resultado : resultados) {
/*     */         
/* 119 */         if (resultado.getIdestacion().getIdestacion().intValue() == idestacion) {
/* 120 */           filtrados.add(resultado);
/*     */         }
/*     */       } 
/* 123 */       return filtrados;
/* 124 */     } catch (Exception ex) {
/* 125 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public List<Kardex> findByVariedadEstacionUnidadConSaldo(int idvariedad, int idestacion, Integer idunidad) {
/*     */     try {
/* 131 */       Query query = this.em.createNamedQuery("Kardex.findByVariedadEstacionUnidadConSaldo");
/* 132 */       query.setParameter("valor", BigDecimal.ZERO);
/* 133 */       query.setParameter("idvariedad", Integer.valueOf(idvariedad));
/* 134 */       query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 135 */       query.setParameter("idunidad", idunidad);
/* 136 */       List<Kardex> resultados = query.getResultList();
/* 137 */       return resultados;
/* 138 */     } catch (Exception ex) {
/* 139 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public List<Kardex> findByVariedadEstacionUnidadNoSaldo(int idvariedad, int idestacion, Integer idunidad) {
/*     */     try {
/* 145 */       Query query = this.em.createNamedQuery("Kardex.findByVariedadEstacionUnidadConSaldo");
/* 146 */       query.setParameter("idvariedad", Integer.valueOf(idvariedad));
/* 147 */       query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 148 */       query.setParameter("idunidad", idunidad);
/* 149 */       List<Kardex> resultados = query.getResultList();
/* 150 */       return resultados;
/* 151 */     } catch (Exception ex) {
/* 152 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public Kardex findByVariedadEstacionUnidadDetalleConSaldo(int idvariedad, int idestacion, Integer idunidad, String detalle) {
/*     */     try {
/* 158 */       Query query = this.em.createNamedQuery("Kardex.findByVariedadEstacionUnidadDetalleConSaldo");
/* 159 */       query.setParameter("valor", BigDecimal.ZERO);
/* 160 */       query.setParameter("idvariedad", Integer.valueOf(idvariedad));
/* 161 */       query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 162 */       query.setParameter("idunidad", idunidad);
/* 163 */       query.setParameter("detalle", detalle);
/*     */ 
/*     */       
/* 166 */       return (Kardex)query.getSingleResult();
/* 167 */     } catch (Exception ex) {
/* 168 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public Kardex findByVariedadEstacionUnidadDetalleNoSaldo(int idvariedad, int idestacion, Integer idunidad, String detalle) {
/*     */     try {
/* 174 */       Query query = this.em.createNamedQuery("Kardex.findByVariedadEstacionUnidadDetalleNoSaldo");
/* 175 */       query.setParameter("idvariedad", Integer.valueOf(idvariedad));
/* 176 */       query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 177 */       query.setParameter("idunidad", idunidad);
/* 178 */       query.setParameter("detalle", detalle);
/*     */ 
/*     */       
/* 181 */       return (Kardex)query.getSingleResult();
/* 182 */     } catch (Exception ex) {
/* 183 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public List<Kardex> findByExistente() {
/*     */     try {
/* 189 */       Query query = this.em.createNamedQuery("Kardex.findBySaldoMayor");
/* 190 */       query.setParameter("valor", BigDecimal.ZERO);
/* 191 */       return query.getResultList();
/* 192 */     } catch (Exception ex) {
/* 193 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public BigDecimal valorProducto(int idkardex) {
/*     */     try {
/* 199 */       Query query = this.em.createNativeQuery("SELECT valor FROM produccion.detallekardex where idkardex=" + idkardex + " and tipokardex=1 order by  idkardex DESC LIMIT 1");
/* 200 */       return BigDecimal.valueOf(Double.parseDouble(query.getSingleResult().toString()));
/* 201 */     } catch (Exception ex) {
/* 202 */       return null;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Kardex> findAll() {
/* 208 */     Query query = this.em.createNamedQuery("Kardex.findAll");
/* 209 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Kardex> findBySaldoMayorEstacionSubProceso(int idestacion, int idsubproceso) {
/*     */     try {
/* 214 */       Query query = this.em.createNamedQuery("Kardex.findBySaldoMayorEstacionSubProceso");
/* 215 */       query.setParameter("valor", BigDecimal.ZERO);
/* 216 */       query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 217 */       query.setParameter("idsubproceso", Integer.valueOf(idsubproceso));
/* 218 */       List<Kardex> resultados = query.getResultList();
/* 219 */       return resultados;
/* 220 */     } catch (Exception ex) {
/* 221 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public List<Kardex> findBySaldoMayorEstacionEspecie(int idestacion, int idespecie) {
/*     */     try {
/* 227 */       Query query = this.em.createNamedQuery("Kardex.findBySaldoMayorEstacionEspecie");
/* 228 */       query.setParameter("valor", BigDecimal.ZERO);
/* 229 */       query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 230 */       query.setParameter("idespecie", Integer.valueOf(idespecie));
/* 231 */       List<Kardex> resultados = query.getResultList();
/* 232 */       return resultados;
/* 233 */     } catch (Exception ex) {
/* 234 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public List<Kardex> findBySaldoMayorEstacionVariedad(int idestacion, int idvariedad) {
/*     */     try {
/* 240 */       Query query = this.em.createNamedQuery("Kardex.findBySaldoMayorEstacionVariedad");
/* 241 */       query.setParameter("valor", BigDecimal.ZERO);
/* 242 */       query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 243 */       query.setParameter("idvariedad", Integer.valueOf(idvariedad));
/* 244 */       List<Kardex> resultados = query.getResultList();
/* 245 */       return resultados;
/* 246 */     } catch (Exception ex) {
/* 247 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public List<Kardex> findBySaldoMayorEstacionDetalle(int idestacion, String detalle) {
/*     */     try {
/* 253 */       Query query = this.em.createNamedQuery("Kardex.findBySaldoMayorEstacionDetalle");
/* 254 */       query.setParameter("valor", BigDecimal.ZERO);
/* 255 */       query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 256 */       query.setParameter("detalle", detalle);
/* 257 */       List<Kardex> resultados = query.getResultList();
/* 258 */       return resultados;
/* 259 */     } catch (Exception ex) {
/* 260 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public List<Kardex> findBySaldoMayorEstacionEspDetalle(int idestacion, int idespecie, String detalle) {
/*     */     try {
/* 266 */       Query query = this.em.createNamedQuery("Kardex.findBySaldoMayorEstacionEspDetalle");
/* 267 */       query.setParameter("valor", BigDecimal.ZERO);
/* 268 */       query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 269 */       query.setParameter("idespecie", Integer.valueOf(idespecie));
/* 270 */       query.setParameter("detalle", detalle);
/* 271 */       List<Kardex> resultados = query.getResultList();
/* 272 */       return resultados;
/* 273 */     } catch (Exception ex) {
/* 274 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public List<Kardex> findBySaldoMayorEstacionVarDetalle(int idestacion, int idvariedad, String detalle) {
/*     */     try {
/* 280 */       Query query = this.em.createNamedQuery("Kardex.findBySaldoMayorEstacionVarDetalle");
/* 281 */       query.setParameter("valor", BigDecimal.ZERO);
/* 282 */       query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 283 */       query.setParameter("idvariedad", Integer.valueOf(idvariedad));
/* 284 */       query.setParameter("detalle", detalle);
/* 285 */       List<Kardex> resultados = query.getResultList();
/* 286 */       return resultados;
/* 287 */     } catch (Exception ex) {
/* 288 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public List<Kardex> findByIdEstacion(int idestacion) {
/*     */     try {
/* 294 */       Query query = this.em.createNamedQuery("Kardex.findByIdEstacion");
/* 295 */       query.setParameter("idestacion", Integer.valueOf(idestacion));
/* 296 */       List<Kardex> resultados = query.getResultList();
/* 297 */       return resultados;
/* 298 */     } catch (Exception ex) {
/* 299 */       return null;
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\KardexFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */