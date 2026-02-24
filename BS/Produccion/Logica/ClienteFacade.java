/*     */ package BS.Produccion.Logica;
/*     */ 
/*     */ import BS.General.Utilidades;
/*     */ import BS.Produccion.Entidades.Cliente;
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
/*     */ @Stateless
/*     */ public class ClienteFacade
/*     */   extends AbstractFacade<Cliente>
/*     */ {
/*     */   @PersistenceContext(unitName = "INIAP")
/*     */   private EntityManager em;
/*     */   
/*     */   protected EntityManager getEntityManager() {
/*  31 */     return this.em;
/*     */   }
/*     */   
/*     */   public ClienteFacade() {
/*  35 */     super(Cliente.class);
/*     */   }
/*     */ 
/*     */   
/*     */   public List<Cliente> findAll() {
/*  40 */     Query query = this.em.createNamedQuery("Cliente.findAll");
/*  41 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public List<Cliente> findbyEstado(String estado) {
/*  45 */     Query query = this.em.createNamedQuery("Cliente.findByEstadocliente");
/*  46 */     query.setParameter("estadocliente", estado);
/*  47 */     return query.getResultList();
/*     */   }
/*     */   
/*     */   public SelectItem[] getComboCliente() {
/*  51 */     SelectItem[] datos = null;
/*  52 */     List<Cliente> clientes = findbyEstado("AC");
/*  53 */     if (!clientes.isEmpty()) {
/*  54 */       datos = new SelectItem[clientes.size()];
/*  55 */       int i = 0;
/*  56 */       for (Cliente cliente : clientes) {
/*  57 */         datos[i++] = new SelectItem(cliente.getIdcliente(), cliente.getRazonsocialcliente());
/*     */       }
/*     */     } 
/*  60 */     return datos;
/*     */   }
/*     */   
/*     */   public Cliente findbyCodigoCliente(String c) {
/*  64 */     Cliente cc = null;
/*     */     try {
/*  66 */       Query querySol = this.em.createNamedQuery("Cliente.findByCodigocliente");
/*  67 */       querySol.setParameter("codigocliente", c);
/*  68 */       cc = (Cliente)querySol.getSingleResult();
/*  69 */       Utilidades.Mensaje(FacesMessage.SEVERITY_ERROR, "Error!!", "Cliente duplicado");
/*     */     }
/*  71 */     catch (Exception e) {
/*  72 */       return null;
/*     */     } 
/*  74 */     return cc;
/*     */   }
/*     */   
/*     */   public Cliente findbyRazonSocialCliente(String c) {
/*  78 */     Cliente cc = null;
/*     */     try {
/*  80 */       Query querySol = this.em.createNamedQuery("Cliente.findByRazonsocialcliente");
/*  81 */       querySol.setParameter("razonsocialcliente", c);
/*  82 */       cc = (Cliente)querySol.getSingleResult();
/*  83 */     } catch (Exception ex) {
/*  84 */       return null;
/*     */     } 
/*  86 */     return cc;
/*     */   }
/*     */   
/*     */   public List<String> complete(String query) {
/*  90 */     List<String> results = new ArrayList<>();
/*  91 */     List<Cliente> datos = findAll();
/*  92 */     for (Cliente cliente : datos) {
/*  93 */       if (cliente.getRazonsocialcliente().toLowerCase().contains(query.toLowerCase())) {
/*  94 */         results.add(cliente.getRazonsocialcliente());
/*     */       }
/*     */     } 
/*  97 */     return results;
/*     */   }
/*     */   
/*     */   public List<Cliente> findByAny(String any) {
/* 101 */     Query query = this.em.createNamedQuery("Cliente.findByAny");
/* 102 */     query.setParameter("any", any);
/* 103 */     List<Cliente> clientes = query.getResultList();
/* 104 */     return clientes;
/*     */   }
/*     */   
/*     */   public Cliente findbyCedulaCliente(String cedula) {
/* 108 */     Cliente emp = null;
/*     */     try {
/* 110 */       Query querySol = this.em.createNamedQuery("Cliente.findbyCedulaCliente");
/* 111 */       querySol.setParameter("cedula", cedula);
/* 112 */       emp = (Cliente)querySol.getSingleResult();
/* 113 */       Utilidades.Mensaje(FacesMessage.SEVERITY_ERROR, "Error!!", "Cliente duplicado");
/* 114 */     } catch (Exception e) {
/* 115 */       return null;
/*     */     } 
/* 117 */     return emp;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Produccion\Logica\ClienteFacade.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */