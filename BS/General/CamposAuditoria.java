/*    */ package BS.General;
/*    */ 
/*    */ import javax.inject.Named;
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
/*    */ @Named
/*    */ public class CamposAuditoria
/*    */ {
/*    */   private String campo;
/*    */   private String anteriro;
/*    */   private String modificado;
/*    */   
/*    */   public String getCampo() {
/* 22 */     return this.campo;
/*    */   }
/*    */   
/*    */   public void setCampo(String campo) {
/* 26 */     this.campo = campo;
/*    */   }
/*    */   
/*    */   public String getAnteriro() {
/* 30 */     return this.anteriro;
/*    */   }
/*    */   
/*    */   public void setAnteriro(String anteriro) {
/* 34 */     this.anteriro = anteriro;
/*    */   }
/*    */   
/*    */   public String getModificado() {
/* 38 */     return this.modificado;
/*    */   }
/*    */   
/*    */   public void setModificado(String modificado) {
/* 42 */     this.modificado = modificado;
/*    */   }
/*    */   
/*    */   public CamposAuditoria(String campo, String anteriro, String modificado) {
/* 46 */     this.campo = campo;
/* 47 */     this.anteriro = anteriro;
/* 48 */     this.modificado = modificado;
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\General\CamposAuditoria.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */