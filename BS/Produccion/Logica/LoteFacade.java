/*     */ package BS.Produccion.Logica;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import BS.Produccion.Entidades.Lote;
/*     */ import java.util.List;
/*     */ import javax.ejb.Stateless;
/*     */ import javax.faces.application.FacesMessage;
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
/*     */ @Stateless
/*     */ public class LoteFacade
/*     */   extends AbstractFacade<Lote>
/*     */ {
/*     */   @PersistenceContext(unitName = "INIAP")
/*     */   private EntityManager em;
/*     */   
/*     */   protected EntityManager getEntityManager() {
/*  30 */     return this.em;
/*     */   }
/*     */   
/*     */   public LoteFacade() {
/*  34 */     super(Lote.class);
/*     */   }
/*     */   
/*     */   public List<Lote> findbyEstado(String estado) {
/*  38 */     Query query = this.em.createNamedQuery("Lote.findByEstadolote");
/*  39 */     query.setParameter("estadolote", estado);
/*  40 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Lote> findbyEstacion(long idestacion) {
/*  44 */     Query query = this.em.createNamedQuery("Lote.findByIdestacion");
/*  45 */     query.setParameter("idestacion", Long.valueOf(idestacion));
/*  46 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Lote> findbyEstacionProceso(long idestacion, Integer idproceso) {
/*  50 */     Query query = this.em.createNamedQuery("Lote.findByIdestacionProceso");
/*  51 */     query.setParameter("idestacion", Long.valueOf(idestacion));
/*  52 */     query.setParameter("idproceso", idproceso);
/*  53 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Lote> findbyEstacionProcesoTipo(long idestacion, Integer idproceso, String tipolote) {
/*  57 */     Query query = this.em.createNamedQuery("Lote.findByIdestacionProcesoTipoIn");
/*  58 */     if ("EX".equals(tipolote)) {
/*  59 */       query = this.em.createNamedQuery("Lote.findByIdestacionProcesoTipoEx");
/*     */     }
/*  61 */     query.setParameter("idestacion", Long.valueOf(idestacion));
/*  62 */     query.setParameter("idproceso", idproceso);
/*  63 */     query.setParameter("tipolote", tipolote);
/*  64 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Lote> findbyProcesoTipo(long idestacion, Integer idproceso, String tipolote) {
/*  68 */     Query query = this.em.createNamedQuery("Lote.findByProcesoTipoIn");
/*  69 */     if ("EX".equals(tipolote)) {
/*  70 */       query = this.em.createNamedQuery("Lote.findByProcesoTipoEx");
/*     */     }
/*     */     
/*  73 */     query.setParameter("idproceso", idproceso);
/*  74 */     query.setParameter("tipolote", tipolote);
/*  75 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Lote> findbyEstacionSinEstado(int idestacion) {
/*  79 */     Query query = this.em.createNamedQuery("Lote.findByIdestacionCompleto");
/*  80 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/*  81 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Lote> findbyEstacionSinEstadoTipo(int idestacion, String tipo) {
/*  85 */     Query query = this.em.createNamedQuery("Lote.findByIdestacionCompletoTipo");
/*  86 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/*  87 */     query.setParameter("tipolote", tipo);
/*  88 */     return query.getResultList();
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Lote> findAll() {
/*  93 */     Query query = this.em.createNamedQuery("Lote.findAll");
/*  94 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Lote> findAllTipo(String tipolote) {
/*  98 */     Query query = this.em.createNamedQuery("Lote.findAllTipoIn");
/*  99 */     if ("EX".equals(tipolote)) {
/* 100 */       query = this.em.createNamedQuery("Lote.findAllTipoEx");
/*     */     }
/* 102 */     query.setParameter("tipolote", tipolote);
/* 103 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboLote() {
/* 107 */     SelectItem[] datos = null;
/* 108 */     List<Lote> lotes = findbyEstado("AC");
/* 109 */     if (!lotes.isEmpty()) {
/* 110 */       datos = new SelectItem[lotes.size()];
/* 111 */       int i = 0;
/* 112 */       for (Lote lote : lotes) {
/* 113 */         datos[i++] = new SelectItem(lote.getIdlote(), lote.getNombrelote());
/*     */       }
/*     */     } 
/* 116 */     return datos;
/*     */   }
/*     */   public SelectItem[] getComboLoteCompleto() {
/* 119 */     SelectItem[] datos = null;
/* 120 */     List<Lote> lotes = findbyEstado("AC");
/* 121 */     if (!lotes.isEmpty()) {
/* 122 */       datos = new SelectItem[lotes.size()];
/* 123 */       int i = 0;
/* 124 */       for (Lote lote : lotes) {
/* 125 */         datos[i++] = new SelectItem(lote.getIdlote(), lote.getIdestacion().getNombreestacion() + " / " + lote.getNombrelote());
/*     */       }
/*     */     } 
/* 128 */     return datos;
/*     */   }
/*     */   public SelectItem[] getComboLoteCompletoLC() {
/* 131 */     SelectItem[] datos = null;
/* 132 */     List<Lote> lotes = findbyEstado("AC");
/* 133 */     if (!lotes.isEmpty()) {
/* 134 */       datos = new SelectItem[lotes.size()];
/* 135 */       int i = 0;
/* 136 */       for (Lote lote : lotes) {
/* 137 */         datos[i++] = new SelectItem(lote.getIdlote(), lote.getIdestacion().getNombreestacion() + " / " + lote.getNombrelote() + " - " + lote.getHectareaslote().toString().replace('.', ',') + " ha");
/*     */       }
/*     */     } 
/* 140 */     return datos;
/*     */   }
/*     */   public SelectItem[] getComboLoteCompletoLCEstacion(long idestacion) {
/* 143 */     SelectItem[] datos = null;
/* 144 */     List<Lote> lotes = findbyEstacion(idestacion);
/* 145 */     if (!lotes.isEmpty()) {
/* 146 */       datos = new SelectItem[lotes.size()];
/* 147 */       int i = 0;
/* 148 */       for (Lote lote : lotes) {
/* 149 */         datos[i++] = new SelectItem(lote.getIdlote(), lote.getIdestacion().getNombreestacion() + " / " + lote.getNombrelote() + " - " + lote.getHectareaslote().toString().replace('.', ',') + " ha");
/*     */       }
/*     */     } 
/* 152 */     return datos;
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboLoteCompletoLCEstacionProceso(long idestacion, Integer subproceso) {
/* 156 */     SelectItem[] datos = null;
/* 157 */     List<Lote> lotes = findbyEstacionProceso(idestacion, subproceso);
/* 158 */     if (!lotes.isEmpty()) {
/* 159 */       datos = new SelectItem[lotes.size()];
/* 160 */       int i = 0;
/* 161 */       for (Lote lote : lotes) {
/* 162 */         datos[i++] = new SelectItem(lote.getIdlote(), lote.getIdestacion().getNombreestacion() + " / " + lote.getNombrelote() + " - " + lote.getHectareaslote().toString().replace('.', ',') + " ha / " + lote.getLatitudgeo() + "° " + lote.getLongitudgeo() + "°");
/*     */       }
/*     */     } 
/* 165 */     return datos;
/*     */   }
/*     */ 
/*     */   
/*     */   public SelectItem[] getComboLoteCompletoLCEstacionProcesoTipo(long idestacion, int idproceso, String tipolote) {
/* 170 */     SelectItem[] datos = null;
/* 171 */     List<Lote> lotes = findbyEstacionProcesoTipo(idestacion, Integer.valueOf(idproceso), tipolote);
/* 172 */     if ("EX".equals(tipolote))
/*     */     {
/* 174 */       lotes = findbyEstacionProcesoTipo(idestacion, Integer.valueOf(idproceso), tipolote);
/*     */     }
/* 176 */     if (!lotes.isEmpty()) {
/* 177 */       datos = new SelectItem[lotes.size()];
/* 178 */       int i = 0;
/* 179 */       String unidad = " ha / ";
/* 180 */       if (idproceso == 2) {
/* 181 */         unidad = " m² / ";
/*     */       }
/* 183 */       for (Lote lote : lotes) {
/* 184 */         if ("IN".equals(tipolote)) {
/* 185 */           datos[i++] = new SelectItem(lote.getIdlote(), lote.getIdestacion().getNombreestacion() + " / " + lote.getNombrelote() + " - " + lote.getHectareaslote().toString().replace('.', ',') + unidad + lote.getLatitudgeo() + "° " + lote.getLongitudgeo() + "°"); continue;
/*     */         } 
/* 187 */         datos[i++] = new SelectItem(lote.getIdlote(), lote.getIdparroquia().getDescripcionparroquia() + " / " + lote.getNombrelote() + " - " + lote.getHectareaslote().toString().replace('.', ',') + unidad + lote.getLatitudgeo() + "° " + lote.getLongitudgeo() + "°");
/*     */       } 
/*     */     } 
/*     */     
/* 191 */     lotes = null;
/* 192 */     return datos;
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboLoteCompletoLCEstacionSubProcesoTipo(long idestacion, Integer subproceso, String tipolote) {
/* 196 */     SelectItem[] datos = null;
/* 197 */     List<Lote> lotes = findbyEstacionProcesoTipo(idestacion, subproceso, tipolote);
/* 198 */     if ("EX".equals(tipolote))
/*     */     {
/* 200 */       lotes = findbyEstacionProcesoTipo(idestacion, subproceso, tipolote);
/*     */     }
/* 202 */     if (!lotes.isEmpty()) {
/* 203 */       datos = new SelectItem[lotes.size()];
/* 204 */       int i = 0;
/* 205 */       for (Lote lote : lotes) {
/* 206 */         if ("IN".equals(tipolote)) {
/* 207 */           datos[i++] = new SelectItem(lote.getIdlote(), lote.getIdestacion().getNombreestacion() + " / " + lote.getNombrelote() + " - " + lote.getHectareaslote().toString().replace('.', ',') + " ha / " + lote.getLatitudgeo() + "° " + lote.getLongitudgeo() + "°"); continue;
/*     */         } 
/* 209 */         datos[i++] = new SelectItem(lote.getIdlote(), lote.getIdparroquia().getDescripcionparroquia() + " / " + lote.getNombrelote() + " - " + lote.getHectareaslote().toString().replace('.', ',') + " ha / " + lote.getLatitudgeo() + "° " + lote.getLongitudgeo() + "°");
/*     */       } 
/*     */     } 
/*     */     
/* 213 */     return datos;
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboLoteXEstacion(long idestacion) {
/* 217 */     SelectItem[] datos = null;
/* 218 */     List<Lote> lotes = findbyEstacion(idestacion);
/* 219 */     if (!lotes.isEmpty()) {
/* 220 */       datos = new SelectItem[lotes.size()];
/* 221 */       int i = 0;
/* 222 */       for (Lote lote : lotes) {
/* 223 */         datos[i++] = new SelectItem(lote.getIdlote(), lote.getNombrelote());
/*     */       }
/*     */     } 
/* 226 */     return datos;
/*     */   }
/*     */   
/*     */   public Lote findbyNumeroLote(String l, boolean msj) {
/* 230 */     Lote lote = null;
/*     */     try {
/* 232 */       Query querySol = this.em.createNamedQuery("Lote.findByNumerolote");
/* 233 */       querySol.setParameter("numerolote", l);
/* 234 */       lote = (Lote)querySol.getSingleResult();
/* 235 */       if (msj) {
/* 236 */         Utilidades.Mensaje(FacesMessage.SEVERITY_ERROR, "Error!!", "Lote duplicado");
/*     */       }
/* 238 */     } catch (Exception e) {
/* 239 */       return null;
/*     */     } 
/* 241 */     return lote;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\LoteFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */