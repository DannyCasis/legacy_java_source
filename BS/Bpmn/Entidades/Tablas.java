/*    */ package BS.Bpmn.Entidades;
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
/*    */ public class Tablas
/*    */ {
/*    */   private String schema;
/*    */   private String tabla;
/*    */   
/*    */   public String getSchema() {
/* 18 */     return this.schema;
/*    */   }
/*    */   
/*    */   public void setSchema(String schema) {
/* 22 */     this.schema = schema;
/*    */   }
/*    */   
/*    */   public String getTabla() {
/* 26 */     return this.tabla;
/*    */   }
/*    */   
/*    */   public void setTabla(String tabla) {
/* 30 */     this.tabla = tabla;
/*    */   }
/*    */ 
/*    */   
/*    */   public String toString() {
/* 35 */     return this.schema + "." + this.tabla;
/*    */   }
/*    */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\Bpmn\Entidades\Tablas.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */