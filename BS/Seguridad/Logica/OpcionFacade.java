/*     */ package BS.Seguridad.Logica;
/*     */ 
/*     */ import BS.Seguridad.Entidades.Opcion;
/*     */ import java.util.ArrayList;
/*     */ import java.util.List;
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
/*     */ @Stateless
/*     */ public class OpcionFacade
/*     */   extends AbstractFacade<Opcion>
/*     */ {
/*     */   @PersistenceContext(unitName = "INIAP")
/*     */   private EntityManager em;
/*     */   
/*     */   protected EntityManager getEntityManager() {
/*  29 */     return this.em;
/*     */   }
/*     */   
/*     */   public OpcionFacade() {
/*  33 */     super(Opcion.class);
/*     */   }
/*     */   
/*     */   public List<Opcion> findByIdPadre(long idPadre) {
/*  37 */     Query query = this.em.createNamedQuery("Opcion.findByIdpadre");
/*  38 */     query.setParameter("idpadre", Long.valueOf(idPadre));
/*  39 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Opcion> findByIdpadrehijo(long idPadre, long idhijo) {
/*  43 */     Query query = this.em.createNamedQuery("Opcion.findByIdpadrehijo");
/*  44 */     query.setParameter("idpadre", Long.valueOf(idPadre));
/*  45 */     query.setParameter("idhijo", Long.valueOf(idhijo));
/*  46 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Opcion> getPadres() {
/*  50 */     Query query = this.em.createNamedQuery("Opcion.findMenuPadre");
/*  51 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Opcion> getHijos(long idpadre) {
/*  55 */     Query query = this.em.createNamedQuery("Opcion.findMenuHijo");
/*  56 */     query.setParameter("idpadre", Long.valueOf(idpadre));
/*  57 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Opcion> getNietos(long idpadre, long idhijo) {
/*  61 */     Query query = this.em.createNamedQuery("Opcion.findMenuNieto");
/*  62 */     query.setParameter("idpadre", Long.valueOf(idpadre));
/*  63 */     query.setParameter("idhijo", Long.valueOf(idhijo));
/*  64 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Opcion> findByIdHijo(long idpadre, long idHijo) {
/*  68 */     Query query = this.em.createNamedQuery("Opcion.findByIdhijo");
/*  69 */     query.setParameter("idhijo", Long.valueOf(idHijo));
/*  70 */     query.setParameter("idpadre", Long.valueOf(idpadre));
/*  71 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Opcion> findByEstado(boolean estado) {
/*  75 */     Query query = this.em.createNamedQuery("Opcion.findByEstado");
/*  76 */     query.setParameter("estado", Boolean.valueOf(estado));
/*  77 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Opcion> findByIdpadreOrdenado(Opcion op) {
/*  81 */     Query query = this.em.createNamedQuery("Opcion.findByIdpadreOrdenado");
/*  82 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Opcion> findByIdhijoOrdenado(Opcion op) {
/*  86 */     Query query = this.em.createNamedQuery("Opcion.findByIdhijoOrdenado");
/*  87 */     query.setParameter("idpadre", Long.valueOf(op.getIdpadre()));
/*  88 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Opcion> findByIdnietoOrdenado(Opcion op) {
/*  92 */     Query query = this.em.createNamedQuery("Opcion.findByIdnietoOrdenado");
/*  93 */     query.setParameter("idpadre", Long.valueOf(op.getIdpadre()));
/*  94 */     query.setParameter("idhijo", Long.valueOf(op.getIdhijo()));
/*  95 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Opcion> findAllOrdenado() {
/*  99 */     Query query = this.em.createNamedQuery("Opcion.findAllOrdenado");
/* 100 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboOpcion() {
/* 104 */     SelectItem[] datosopcion = null;
/* 105 */     List<Opcion> opciones = findByEstado(true);
/* 106 */     if (!opciones.isEmpty()) {
/* 107 */       datosopcion = new SelectItem[opciones.size()];
/* 108 */       int i = 0;
/* 109 */       for (Opcion opcion : opciones) {
/* 110 */         datosopcion[i++] = new SelectItem(opcion.getId(), opcion.getNombre());
/*     */       }
/*     */     } 
/*     */     
/* 114 */     opciones = null;
/* 115 */     return datosopcion;
/*     */   }
/*     */   
/*     */   public void regeneraOrden(Opcion opcion) {
/* 119 */     List<Opcion> opciones = new ArrayList<>();
/* 120 */     if ((((opcion.getIdhijo() == 0L) ? 1 : 0) & ((opcion.getIdnieto().intValue() == 0) ? 1 : 0)) != 0) {
/* 121 */       opciones = findByIdpadreOrdenado(opcion);
/*     */     }
/* 123 */     if ((((opcion.getIdhijo() != 0L) ? 1 : 0) & ((opcion.getIdnieto().intValue() == 0) ? 1 : 0)) != 0) {
/* 124 */       opciones = findByIdhijoOrdenado(opcion);
/*     */     }
/* 126 */     if ((((opcion.getIdhijo() != 0L) ? 1 : 0) & ((opcion.getIdnieto().intValue() != 0) ? 1 : 0)) != 0) {
/* 127 */       opciones = findByIdnietoOrdenado(opcion);
/*     */     }
/*     */     
/* 130 */     for (int i = 0; i < opciones.size(); i++) {
/* 131 */       Opcion opcionActual = opciones.get(i);
/* 132 */       opcionActual.setOrden(Integer.valueOf(i + 1));
/* 133 */       edit(opcionActual);
/*     */     } 
/*     */   }
/*     */   
/*     */   public short establecerIdPadre(Opcion opcionActual) {
/* 138 */     if (opcionActual.getIdpadre() == -1L) {
/* 139 */       return Short.valueOf("0").shortValue();
/*     */     }
/*     */     try {
/* 142 */       Query query = this.em.createNamedQuery("Opcion.maxIdPadre");
/* 143 */       short res = Short.valueOf(query.getSingleResult().toString()).shortValue();
/* 144 */       res = (short)(res + 1);
/* 145 */       return res;
/* 146 */     } catch (Exception ex) {
/* 147 */       return 1;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public short establecerIdHijo(Opcion opcionActual) {
/* 153 */     if (opcionActual.getIdpadre() == -1L) {
/* 154 */       return Short.valueOf("0").shortValue();
/*     */     }
/*     */     try {
/* 157 */       Query query = this.em.createNamedQuery("Opcion.maxIdHijo");
/* 158 */       query.setParameter("idpadre", Long.valueOf(opcionActual.getIdpadre()));
/* 159 */       short res = Short.valueOf(query.getSingleResult().toString()).shortValue();
/* 160 */       res = (short)(res + 1);
/* 161 */       return res;
/* 162 */     } catch (Exception ex) {
/* 163 */       return 1;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public short establecerIdNieto(Opcion opcionActual) {
/* 169 */     if (opcionActual.getIdhijo() == -1L) {
/* 170 */       return Short.valueOf("0").shortValue();
/*     */     }
/*     */     try {
/* 173 */       Query query = this.em.createNamedQuery("Opcion.maxIdNieto");
/* 174 */       query.setParameter("idpadre", Long.valueOf(opcionActual.getIdpadre()));
/* 175 */       query.setParameter("idhijo", Long.valueOf(opcionActual.getIdhijo()));
/* 176 */       short res = Short.valueOf(query.getSingleResult().toString()).shortValue();
/* 177 */       res = (short)(res + 1);
/* 178 */       return res;
/* 179 */     } catch (Exception ex) {
/* 180 */       return 1;
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public String getNombrePadre(int idPadre) {
/* 186 */     if (idPadre == 0) {
/* 187 */       return "Raiz";
/*     */     }
/* 189 */     Query query = this.em.createNamedQuery("Opcion.findByPadreHijo");
/* 190 */     query.setParameter("idhijo", Integer.valueOf(idPadre));
/* 191 */     return ((Opcion)query.getSingleResult()).getNombre();
/*     */   }
/*     */ 
/*     */   
/*     */   public String getNombreHijo(int idPadre, int idHijo) {
/* 196 */     if (idPadre == 0) {
/* 197 */       return "Raiz";
/*     */     }
/* 199 */     Query query = this.em.createNamedQuery("Opcion.findByPadreHijoNieto");
/* 200 */     query.setParameter("idhijo", Integer.valueOf(idPadre));
/* 201 */     query.setParameter("idhijo", Integer.valueOf(idPadre));
/* 202 */     return ((Opcion)query.getSingleResult()).getNombre();
/*     */   }
/*     */ 
/*     */   
/*     */   public SelectItem[] getMenuPadre() {
/* 207 */     SelectItem[] datos = null;
/* 208 */     Query query = this.em.createNamedQuery("Opcion.findMenuPadre");
/* 209 */     List<Opcion> opciones = query.getResultList();
/* 210 */     if (!opciones.isEmpty()) {
/* 211 */       datos = new SelectItem[opciones.size() + 1];
/* 212 */       int i = 1;
/* 213 */       datos[0] = new SelectItem(Integer.valueOf(0), "Raiz");
/* 214 */       for (Opcion opcion : opciones) {
/* 215 */         datos[i++] = new SelectItem(Long.valueOf(opcion.getIdpadre()), opcion.getNombre());
/*     */       }
/*     */     } 
/* 218 */     return datos;
/*     */   }
/*     */   
/*     */   public SelectItem[] getMenuHijo(long idpadre) {
/* 222 */     SelectItem[] datos = null;
/* 223 */     Query query = this.em.createNamedQuery("Opcion.findMenuHijo");
/* 224 */     query.setParameter("idpadre", Long.valueOf(idpadre));
/* 225 */     List<Opcion> opciones = query.getResultList();
/* 226 */     if (!opciones.isEmpty()) {
/* 227 */       datos = new SelectItem[opciones.size() + 1];
/* 228 */       int i = 1;
/* 229 */       datos[0] = new SelectItem(Integer.valueOf(0), "Ninguno");
/* 230 */       for (Opcion opcion : opciones) {
/* 231 */         if (opcion.getIdhijo() > 0L) {
/* 232 */           datos[i++] = new SelectItem(Long.valueOf(opcion.getIdhijo()), opcion.getNombre());
/*     */         }
/*     */       } 
/*     */     } else {
/* 236 */       datos = new SelectItem[1];
/* 237 */       datos[0] = new SelectItem(Integer.valueOf(0), "Ninguno");
/*     */     } 
/* 239 */     return datos;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Seguridad\Logica\OpcionFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */