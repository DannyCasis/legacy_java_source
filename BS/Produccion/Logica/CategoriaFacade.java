/*    */ package BS.Produccion.Logica;
/*    */ 
/*    */ import BS.General.Utilidades;
/*    */ import BS.Produccion.Entidades.Categoria;
/*    */ import java.util.List;
/*    */ import javax.ejb.Stateless;
/*    */ import javax.faces.application.FacesMessage;
/*    */ import javax.faces.model.SelectItem;
/*    */ import javax.persistence.EntityManager;
/*    */ import javax.persistence.PersistenceContext;
/*    */ import javax.persistence.Query;
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ 
/*    */ @Stateless
/*    */ public class CategoriaFacade
/*    */   extends AbstractFacade<Categoria>
/*    */ {
/*    */   @PersistenceContext(unitName = "INIAP")
/*    */   private EntityManager em;
/*    */   
/*    */   protected EntityManager getEntityManager() {
/* 31 */     return this.em;
/*    */   }
/*    */   
/*    */   public CategoriaFacade() {
/* 35 */     super(Categoria.class);
/*    */   }
/*    */   
/*    */   public SelectItem[] comboCategoria() {
/* 39 */     SelectItem[] datos = null;
/* 40 */     List<Categoria> categorias = findbyEstado("AC");
/* 41 */     if (!categorias.isEmpty()) {
/* 42 */       int i = 0;
/* 43 */       datos = new SelectItem[categorias.size()];
/* 44 */       for (Categoria categoria : categorias) {
/* 45 */         datos[i++] = new SelectItem(categoria.getIdcategoria(), categoria.getDescripcioncategoria());
/*    */       }
/*    */     } 
/* 48 */     categorias = null;
/* 49 */     return datos;
/*    */   }
/*    */   
/*    */   public List<Categoria> findbyEstado(String estado) {
/* 53 */     Query query = this.em.createNamedQuery("Categoria.findByEstadocategoria");
/* 54 */     query.setParameter("estadocategoria", estado);
/* 55 */     return query.getResultList();
/*    */   }
/*    */   
/*    */   public Categoria findbyNombre(String c) {
/* 59 */     Categoria cat = null;
/*    */     try {
/* 61 */       Query querySol = this.em.createNamedQuery("Categoria.findByDescripcioncategoria");
/* 62 */       querySol.setParameter("descripcioncategoria", c);
/* 63 */       cat = (Categoria)querySol.getSingleResult();
/* 64 */       Utilidades.Mensaje(FacesMessage.SEVERITY_ERROR, "Error!!", "Categoría duplicada");
/*    */     }
/* 66 */     catch (Exception e) {
/* 67 */       return null;
/*    */     } 
/* 69 */     return cat;
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\CategoriaFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */