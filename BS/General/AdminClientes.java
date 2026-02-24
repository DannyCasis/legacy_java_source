/*     */ package BS.General;
/*     */ 
/*     */ import BS.Produccion.Entidades.Cliente;
/*     */ import BS.Produccion.Entidades.Tipocliente;
/*     */ import java.math.BigDecimal;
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
/*     */ public class AdminClientes
/*     */ {
/*     */   private Cliente cliente1;
/*     */   private Cliente cliente2;
/*     */   private Cliente cliente3;
/*     */   private Tipocliente tipo;
/*     */   private Integer contadorClientes;
/*     */   private Boolean verificaTipo;
/*     */   private String mensajedecorreo;
/*     */   
/*     */   public Boolean inicializar() {
/*  28 */     this.cliente1 = new Cliente();
/*  29 */     this.cliente2 = new Cliente();
/*  30 */     this.tipo = new Tipocliente();
/*  31 */     this.contadorClientes = Integer.valueOf(0);
/*  32 */     this.verificaTipo = Boolean.valueOf(false);
/*  33 */     this.mensajedecorreo = "";
/*  34 */     this.cliente3 = new Cliente();
/*  35 */     return Boolean.valueOf(true);
/*     */   }
/*     */   
/*     */   private void agregarNombre(Cliente c, Integer valor, String nombrecom, String codigo) {
/*  39 */     if (c != null) {
/*  40 */       c.setNombrecomercialcliente(nombrecom);
/*  41 */       c.setCodigocliente(codigo);
/*  42 */       String nombreCodigo = c.obtenerNombreCodigo();
/*  43 */       if (valor != null) {
/*  44 */         Double valorD = Double.valueOf(valor.intValue());
/*  45 */         BigDecimal valorpro = BigDecimal.valueOf(valorD.doubleValue()).multiply(BigDecimal.valueOf(1.5D));
/*  46 */         c.setValorproyecto(valorpro);
/*     */       } 
/*     */     } 
/*     */   }
/*     */ 
/*     */   
/*     */   public void probar() {
/*  53 */     inicializar();
/*  54 */     agregarNombre(this.cliente1, null, "REBECA TORRES", "COD1");
/*  55 */     agregarNombre(this.cliente2, Integer.valueOf(5), "KARLA AGUIRRE", "COD2");
/*  56 */     agregarNombre(this.cliente3, Integer.valueOf(2), "EDUARDO P", "COD3");
/*     */   }
/*     */   
/*     */   public static void main(String[] args) {
/*  60 */     AdminClientes ac = new AdminClientes();
/*     */     
/*  62 */     ac.probarOper();
/*     */   }
/*     */   
/*     */   private Boolean operaciones(Integer num1, Integer num2, Integer num3) {
/*  66 */     Boolean noerrores = Boolean.valueOf(false);
/*  67 */     if (num1 == null) {
/*  68 */       noerrores = Boolean.valueOf(true);
/*     */     } else {
/*  70 */       if (num2 != null) {
/*  71 */         Integer suma = Integer.valueOf(num1.intValue() + num2.intValue());
/*  72 */         Integer integer1 = Integer.valueOf(num1.intValue() * num2.intValue());
/*     */       } 
/*     */       
/*  75 */       if (num3 != null) {
/*  76 */         Double d = Double.valueOf(num3.intValue());
/*  77 */         Double multD = Double.valueOf(d.doubleValue() * Double.valueOf(3.8D).doubleValue());
/*     */         
/*  79 */         Double double_1 = Double.valueOf(multD.doubleValue() - num1.intValue());
/*     */       } 
/*     */     } 
/*     */ 
/*     */     
/*  84 */     return noerrores;
/*     */   }
/*     */ 
/*     */   
/*     */   public void probarOper() {}
/*     */ 
/*     */   
/*     */   public Cliente getCliente1() {
/*  92 */     return this.cliente1;
/*     */   }
/*     */   
/*     */   public void setCliente1(Cliente cliente1) {
/*  96 */     this.cliente1 = cliente1;
/*     */   }
/*     */   
/*     */   public Cliente getCliente2() {
/* 100 */     return this.cliente2;
/*     */   }
/*     */   
/*     */   public void setCliente2(Cliente cliente2) {
/* 104 */     this.cliente2 = cliente2;
/*     */   }
/*     */   
/*     */   public Tipocliente getTipo() {
/* 108 */     return this.tipo;
/*     */   }
/*     */   
/*     */   public void setTipo(Tipocliente tipo) {
/* 112 */     this.tipo = tipo;
/*     */   }
/*     */   
/*     */   public Integer getContadorClientes() {
/* 116 */     return this.contadorClientes;
/*     */   }
/*     */   
/*     */   public void setContadorClientes(Integer contadorClientes) {
/* 120 */     this.contadorClientes = contadorClientes;
/*     */   }
/*     */   
/*     */   public Boolean isVerificaTipo() {
/* 124 */     return this.verificaTipo;
/*     */   }
/*     */   
/*     */   public void setVerificaTipo(Boolean verificaTipo) {
/* 128 */     this.verificaTipo = verificaTipo;
/*     */   }
/*     */   
/*     */   public String getMensajedecorreo() {
/* 132 */     return this.mensajedecorreo;
/*     */   }
/*     */   
/*     */   public void setMensajedecorreo(String mensajedecorreo) {
/* 136 */     this.mensajedecorreo = mensajedecorreo;
/*     */   }
/*     */   
/*     */   public Cliente getCliente3() {
/* 140 */     return this.cliente3;
/*     */   }
/*     */   
/*     */   public void setCliente3(Cliente cliente3) {
/* 144 */     this.cliente3 = cliente3;
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\General\AdminClientes.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */