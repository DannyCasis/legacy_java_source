/*     */ package BS.Produccion.Logica;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import BS.Produccion.Entidades.Variedad;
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
/*     */ @Stateless
/*     */ public class VariedadFacade
/*     */   extends AbstractFacade<Variedad>
/*     */ {
/*     */   @PersistenceContext(unitName = "INIAP")
/*     */   private EntityManager em;
/*     */   
/*     */   protected EntityManager getEntityManager() {
/*  31 */     return this.em;
/*     */   }
/*     */   
/*     */   public VariedadFacade() {
/*  35 */     super(Variedad.class);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Variedad> findAll() {
/*  40 */     Query query = this.em.createNamedQuery("Variedad.findAll");
/*  41 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Variedad> findbyEstado(String estado) {
/*  45 */     Query query = this.em.createNamedQuery("Variedad.findByEstadovariedad");
/*  46 */     query.setParameter("estadovariedad", estado);
/*  47 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public SelectItem[] comboVariedad() {
/*  51 */     SelectItem[] datos = null;
/*  52 */     List<Variedad> variedades = findbyEstado("AC");
/*  53 */     if (!variedades.isEmpty()) {
/*  54 */       int i = 0;
/*  55 */       datos = new SelectItem[variedades.size()];
/*  56 */       for (Variedad variedad : variedades) {
/*  57 */         datos[i++] = new SelectItem(variedad.getIdvariedad(), variedad.getDescripcionvariedad());
/*     */       }
/*     */     } 
/*  60 */     return datos;
/*     */   }
/*     */   
/*     */   public SelectItem[] comboVariedadXEspecie(int idespecie) {
/*  64 */     SelectItem[] datos = null;
/*  65 */     List<Variedad> variedades = findbyEspecie(idespecie);
/*  66 */     if (!variedades.isEmpty()) {
/*  67 */       int i = 0;
/*  68 */       datos = new SelectItem[variedades.size()];
/*  69 */       for (Variedad variedad : variedades) {
/*  70 */         datos[i++] = new SelectItem(variedad.getIdvariedad(), variedad.getDescripcionvariedad());
/*     */       }
/*     */     } 
/*  73 */     variedades = null;
/*  74 */     return datos;
/*     */   }
/*     */   
/*     */   public SelectItem[] comboVariedades(List<Variedad> variedades) {
/*  78 */     SelectItem[] datos = null;
/*  79 */     if (!variedades.isEmpty()) {
/*  80 */       int i = 0;
/*  81 */       datos = new SelectItem[variedades.size()];
/*  82 */       for (Variedad variedad : variedades) {
/*  83 */         datos[i++] = new SelectItem(variedad.getIdvariedad(), variedad.getDescripcionvariedad());
/*     */       }
/*     */     } 
/*  86 */     return datos;
/*     */   }
/*     */   
/*     */   public Variedad findbyNombreEspecie(String descripcionvariedad, Integer idespecie) {
/*  90 */     Query query = this.em.createNamedQuery("Variedad.findByDescripcionvariedadIdEspecie");
/*  91 */     query.setParameter("descripcionvariedad", descripcionvariedad);
/*  92 */     query.setParameter("idespecie", idespecie);
/*     */     try {
/*  94 */       return (Variedad)query.getSingleResult();
/*  95 */     } catch (Exception e) {
/*  96 */       return null;
/*     */     } 
/*     */   }
/*     */   
/*     */   public Variedad findbyNombre(String var, Integer ide, Boolean msj) {
/* 101 */     Variedad v = null;
/*     */     try {
/* 103 */       Query querySol = this.em.createNamedQuery("Variedad.findByDescripcionvariedadIdEspecie");
/* 104 */       querySol.setParameter("descripcionvariedad", var);
/* 105 */       querySol.setParameter("idespecie", ide);
/* 106 */       List<Variedad> variedades = querySol.getResultList();
/*     */       
/* 108 */       if (variedades != null && !variedades.isEmpty()) {
/* 109 */         v = variedades.get(0);
/* 110 */         if (msj.booleanValue()) {
/* 111 */           Utilidades.Mensaje(FacesMessage.SEVERITY_ERROR, "Error!!", "Variedad duplicada: " + var);
/*     */         }
/*     */       } 
/* 114 */     } catch (Exception e) {
/* 115 */       return null;
/*     */     } 
/* 117 */     return v;
/*     */   }
/*     */   public List<Variedad> findbyEspecie(int idespecie) {
/* 120 */     List<Variedad> v = null;
/*     */     try {
/* 122 */       Query querySol = this.em.createNamedQuery("Variedad.findByIdespecie");
/* 123 */       querySol.setParameter("idespecie", Integer.valueOf(idespecie));
/* 124 */       v = querySol.getResultList();
/* 125 */     } catch (Exception e) {
/* 126 */       return null;
/*     */     } 
/* 128 */     return v;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\VariedadFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */