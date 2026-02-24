/*     */ package BS.Produccion.Logica;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import BS.Produccion.Entidades.Especie;
/*     */ import java.util.ArrayList;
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
/*     */ 
/*     */ 
/*     */ @Stateless
/*     */ public class EspecieFacade
/*     */   extends AbstractFacade<Especie>
/*     */ {
/*     */   @PersistenceContext(unitName = "INIAP")
/*     */   private EntityManager em;
/*     */   
/*     */   protected EntityManager getEntityManager() {
/*  33 */     return this.em;
/*     */   }
/*     */   
/*     */   public EspecieFacade() {
/*  37 */     super(Especie.class);
/*     */   }
/*     */   
/*     */   public List<Especie> findbyEstado(String estado) {
/*  41 */     Query query = this.em.createNamedQuery("Especie.findByEstadoespecie");
/*  42 */     query.setParameter("estadoespecie", estado);
/*  43 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Especie> findByEstadoespecieTodos(String estado) {
/*  47 */     Query query = this.em.createNamedQuery("Especie.findByEstadoespecieTodos");
/*  48 */     query.setParameter("estadoespecie", estado);
/*  49 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Especie> findbyIdproyecto(int idproyecto) {
/*  53 */     Query query = this.em.createNamedQuery("Especie.findByIdproyecto");
/*  54 */     query.setParameter("idproyecto", Integer.valueOf(idproyecto));
/*  55 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Especie> findByIdSubproceso(int idsubproceso) {
/*  59 */     Query query = this.em.createNamedQuery("Especie.findByIdSubproceso");
/*  60 */     query.setParameter("idsubproceso", Integer.valueOf(idsubproceso));
/*  61 */     return query.getResultList();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public List<Especie> findAll() {
/*  67 */     Query query = this.em.createNamedQuery("Especie.findAll");
/*  68 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Especie> findAllActivas() {
/*  72 */     Query query = this.em.createNamedQuery("Especie.findAllActivas");
/*  73 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Especie> findbyIdproyectoEstacion(int idproyecto, int idestacion) {
/*  77 */     Query query = this.em.createNamedQuery("Especie.findByIdproyectoEstacion");
/*  78 */     query.setParameter("idproyecto", Integer.valueOf(idproyecto));
/*  79 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/*  80 */     return query.getResultList();
/*     */   }
/*     */   public List<Especie> findbyIdEstacion(int idestacion) {
/*  83 */     Query query = this.em.createNamedQuery("Especie.findByIdEstacion");
/*  84 */     query.setParameter("idestacion", Integer.valueOf(idestacion));
/*  85 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public SelectItem[] comboEspecie() {
/*  89 */     SelectItem[] datos = null;
/*  90 */     List<Especie> especies = findbyEstado("AC");
/*  91 */     if (!especies.isEmpty()) {
/*  92 */       int i = 0;
/*  93 */       datos = new SelectItem[especies.size()];
/*  94 */       for (Especie especie : especies) {
/*  95 */         datos[i++] = new SelectItem(especie.getIdespecie(), especie.getNombrevulgarespece());
/*     */       }
/*     */     } 
/*  98 */     return datos;
/*     */   }
/*     */   
/*     */   public SelectItem[] comboEspeciePlantas() {
/* 102 */     SelectItem[] datos = null;
/* 103 */     List<Especie> especies = new ArrayList<>();
/* 104 */     List<Especie> especiesTodas = findByEstadoespecieTodos("AC");
/* 105 */     for (Especie especie : especiesTodas) {
/* 106 */       Integer idproyecto = especie.getIdproyecto().getIdproyecto();
/* 107 */       if (idproyecto.intValue() != 1 && idproyecto.intValue() != 2) {
/* 108 */         especies.add(especie);
/*     */       }
/*     */     } 
/* 111 */     if (!especies.isEmpty()) {
/* 112 */       int i = 0;
/* 113 */       datos = new SelectItem[especies.size()];
/* 114 */       for (Especie especie : especies) {
/* 115 */         datos[i++] = new SelectItem(especie.getIdespecie(), especie.getNombrevulgarespece());
/*     */       }
/*     */     } 
/* 118 */     especiesTodas = null;
/* 119 */     especies = null;
/* 120 */     return datos;
/*     */   }
/*     */   
/*     */   public SelectItem[] comboEspecieXProyecto(int idproyecto) {
/* 124 */     SelectItem[] datos = null;
/* 125 */     List<Especie> especies = findbyIdproyecto(idproyecto);
/* 126 */     if (!especies.isEmpty()) {
/* 127 */       int i = 0;
/* 128 */       datos = new SelectItem[especies.size()];
/* 129 */       for (Especie especie : especies) {
/* 130 */         datos[i++] = new SelectItem(especie.getIdespecie(), especie.getNombrevulgarespece());
/*     */       }
/*     */     } 
/* 133 */     especies = null;
/* 134 */     return datos;
/*     */   }
/*     */ 
/*     */   
/*     */   public SelectItem[] comboEspecieXProyectoSel(List<Especie> especies) {
/* 139 */     SelectItem[] datos = null;
/* 140 */     if (!especies.isEmpty()) {
/* 141 */       int i = 0;
/* 142 */       datos = new SelectItem[especies.size()];
/* 143 */       for (Especie especie : especies) {
/* 144 */         datos[i++] = new SelectItem(especie.getIdespecie(), especie.getNombrevulgarespece());
/*     */       }
/*     */     } 
/* 147 */     return datos;
/*     */   }
/*     */   
/*     */   public SelectItem[] comboEspecieXSubproceso(int idsubproceso) {
/* 151 */     SelectItem[] datos = null;
/* 152 */     List<Especie> especies = findByIdSubproceso(idsubproceso);
/* 153 */     if (!especies.isEmpty()) {
/* 154 */       int i = 0;
/* 155 */       datos = new SelectItem[especies.size()];
/* 156 */       for (Especie especie : especies) {
/* 157 */         datos[i++] = new SelectItem(especie.getIdespecie(), especie.getNombrevulgarespece());
/*     */       }
/*     */     } 
/* 160 */     return datos;
/*     */   }
/*     */ 
/*     */   
/*     */   public SelectItem[] comboEspecieXProyectoEstacion(int idproyecto, int idestacion) {
/* 165 */     SelectItem[] datos = null;
/* 166 */     List<Especie> especies = findbyIdproyectoEstacion(idproyecto, idestacion);
/* 167 */     if (!especies.isEmpty()) {
/* 168 */       int i = 0;
/* 169 */       datos = new SelectItem[especies.size()];
/* 170 */       for (Especie especie : especies) {
/* 171 */         datos[i++] = new SelectItem(especie.getIdespecie(), especie.getNombrevulgarespece());
/*     */       }
/*     */     } 
/* 174 */     return datos;
/*     */   }
/*     */   
/*     */   public Especie findbyNombre(String especie) {
/* 178 */     Especie esp = null;
/*     */     try {
/* 180 */       Query querySol = this.em.createNamedQuery("Especie.findByNombrecientificoespecie");
/* 181 */       querySol.setParameter("nombrecientifico", especie);
/* 182 */       esp = (Especie)querySol.getSingleResult();
/* 183 */       Utilidades.Mensaje(FacesMessage.SEVERITY_ERROR, "Error!!", "Especie duplicada");
/* 184 */     } catch (Exception e) {
/* 185 */       return null;
/*     */     } 
/* 187 */     return esp;
/*     */   }
/*     */   
/*     */   public Especie findbyNombreVulgar(String especie, Integer idproyecto) {
/* 191 */     Especie esp = null;
/*     */     
/*     */     try {
/* 194 */       Query querySol = this.em.createNamedQuery("Especie.findByNombrevulgarespeceProyecto");
/* 195 */       querySol.setParameter("nombrevulgarespece", especie);
/* 196 */       querySol.setParameter("idproyecto", idproyecto);
/* 197 */       esp = (Especie)querySol.getSingleResult();
/*     */     }
/* 199 */     catch (Exception e) {
/* 200 */       return null;
/*     */     } 
/* 202 */     return esp;
/*     */   }
/*     */   
/*     */   public Especie findbyNombreVulgarProy(String especie, Integer idproyecto) {
/* 206 */     Especie esp = null;
/*     */     try {
/* 208 */       Query querySol = this.em.createNamedQuery("Especie.findByNombrevulgarespece");
/* 209 */       querySol.setParameter("nombrevulgarespece", especie);
/* 210 */       querySol.setParameter("idproyecto", idproyecto);
/* 211 */       esp = (Especie)querySol.getSingleResult();
/*     */     }
/* 213 */     catch (Exception e) {
/* 214 */       return null;
/*     */     } 
/* 216 */     return esp;
/*     */   }
/*     */   
/*     */   public Especie findbyNombres(Especie especie, Boolean mensaje) {
/* 220 */     Boolean esp = Boolean.valueOf(false);
/* 221 */     Especie especieEncontrada = null;
/*     */     try {
/* 223 */       Query querySol = this.em.createNamedQuery("Especie.findByNombrecientificoespecie");
/* 224 */       querySol.setParameter("nombrecientificoespecie", especie.getNombrecientificoespecie());
/* 225 */       List<Especie> especies = querySol.getResultList();
/* 226 */       if (especies != null && !especies.isEmpty()) {
/* 227 */         especieEncontrada = especies.get(0);
/*     */       }
/* 229 */       if (especieEncontrada == null) {
/* 230 */         Query querySol2 = this.em.createNamedQuery("Especie.findByNombrevulgarespece");
/* 231 */         querySol2.setParameter("nombrevulgarespece", especie.getNombrevulgarespece());
/* 232 */         List<Especie> especies2 = querySol2.getResultList();
/* 233 */         if (especies2 != null && !especies2.isEmpty()) {
/* 234 */           especieEncontrada = especies2.get(0);
/*     */         }
/*     */       } 
/*     */       
/* 238 */       if (especieEncontrada != null && especieEncontrada.getIdespecie().intValue() != 0) {
/* 239 */         Integer idPro1 = especie.getIdproyecto().getIdproyecto();
/* 240 */         Integer idPro2 = especieEncontrada.getIdproyecto().getIdproyecto();
/* 241 */         Integer idesp1 = especie.getIdespecie();
/* 242 */         Integer idesp2 = especieEncontrada.getIdespecie();
/* 243 */         if (!idPro1.equals(idPro2)) {
/* 244 */           especieEncontrada = null;
/*     */         }
/*     */       } 
/*     */       
/* 248 */       if (especieEncontrada != null && especieEncontrada.getIdespecie().intValue() != 0 && mensaje.booleanValue()) {
/* 249 */         esp = Boolean.valueOf(true);
/* 250 */         Utilidades.Mensaje(FacesMessage.SEVERITY_ERROR, "Error!!", "Especie duplicada!!!");
/*     */       } 
/* 252 */     } catch (Exception e) {
/* 253 */       e.printStackTrace();
/* 254 */       return null;
/*     */     } 
/* 256 */     return especieEncontrada;
/*     */   }
/*     */   
/*     */   public Especie findbyId(Long id) {
/* 260 */     Query query = this.em.createNamedQuery("Especie.findByIdespecie");
/* 261 */     query.setParameter("idespecie", id);
/* 262 */     return (Especie)query.getSingleResult();
/*     */   }
/*     */ 
/*     */   
/*     */   public SelectItem[] comboEspecieEstacion(int idestacion) {
/* 267 */     SelectItem[] datos = null;
/* 268 */     List<Especie> especies = findbyIdEstacion(idestacion);
/* 269 */     if (!especies.isEmpty()) {
/* 270 */       int i = 0;
/* 271 */       datos = new SelectItem[especies.size()];
/* 272 */       for (Especie especie : especies) {
/* 273 */         datos[i++] = new SelectItem(especie.getIdespecie(), especie.getNombrevulgarespece());
/*     */       }
/*     */     } 
/* 276 */     return datos;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\EspecieFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */