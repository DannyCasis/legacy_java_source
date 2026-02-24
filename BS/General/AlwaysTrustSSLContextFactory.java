/*     */ package BS.General;
/*     */ 
/*     */ import java.io.IOException;
/*     */ import java.net.InetAddress;
/*     */ import java.net.Socket;
/*     */ import java.net.UnknownHostException;
/*     */ import java.security.KeyManagementException;
/*     */ import java.security.NoSuchAlgorithmException;
/*     */ import java.security.SecureRandom;
/*     */ import java.security.cert.CertificateException;
/*     */ import java.security.cert.X509Certificate;
/*     */ import javax.net.SocketFactory;
/*     */ import javax.net.ssl.SSLContext;
/*     */ import javax.net.ssl.SSLSocketFactory;
/*     */ import javax.net.ssl.TrustManager;
/*     */ import javax.net.ssl.X509TrustManager;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class AlwaysTrustSSLContextFactory
/*     */   extends SSLSocketFactory
/*     */ {
/*     */   private SSLSocketFactory factory;
/*     */   
/*     */   public static class DefaultTrustManager
/*     */     implements X509TrustManager
/*     */   {
/*     */     public void checkClientTrusted(X509Certificate[] arg0, String arg1) throws CertificateException {}
/*     */     
/*     */     public void checkServerTrusted(X509Certificate[] arg0, String arg1) throws CertificateException {}
/*     */     
/*     */     public X509Certificate[] getAcceptedIssuers() {
/*  46 */       return new X509Certificate[0];
/*     */     }
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public AlwaysTrustSSLContextFactory() throws NoSuchAlgorithmException, KeyManagementException {
/*  54 */     SSLContext ctx = SSLContext.getInstance("TLS");
/*  55 */     ctx.init(new javax.net.ssl.KeyManager[0], new TrustManager[] { new DefaultTrustManager() }, new SecureRandom());
/*     */     
/*  57 */     this.factory = ctx.getSocketFactory();
/*     */   }
/*     */   
/*     */   public static SocketFactory getDefault() {
/*     */     try {
/*  62 */       return new AlwaysTrustSSLContextFactory();
/*  63 */     } catch (Exception e) {
/*  64 */       throw new RuntimeException("Cannot instantiate default AlwaysTrustSSLContextFactory", e);
/*     */     } 
/*     */   }
/*     */   
/*     */   public Socket createSocket() throws IOException {
/*  69 */     return this.factory.createSocket();
/*     */   }
/*     */ 
/*     */ 
/*     */   
/*     */   public Socket createSocket(InetAddress address, int port, InetAddress localAddress, int localPort) throws IOException {
/*  75 */     return this.factory.createSocket(address, port, localAddress, localPort);
/*     */   }
/*     */   
/*     */   public Socket createSocket(InetAddress host, int port) throws IOException {
/*  79 */     return this.factory.createSocket(host, port);
/*     */   }
/*     */ 
/*     */   
/*     */   public Socket createSocket(Socket s, String host, int port, boolean autoClose) throws IOException {
/*  84 */     return this.factory.createSocket(s, host, port, autoClose);
/*     */   }
/*     */ 
/*     */   
/*     */   public Socket createSocket(String host, int port, InetAddress localHost, int localPort) throws IOException, UnknownHostException {
/*  89 */     return this.factory.createSocket(host, port, localHost, localPort);
/*     */   }
/*     */ 
/*     */   
/*     */   public Socket createSocket(String host, int port) throws IOException, UnknownHostException {
/*  94 */     return this.factory.createSocket(host, port);
/*     */   }
/*     */   
/*     */   public boolean equals(Object obj) {
/*  98 */     return this.factory.equals(obj);
/*     */   }
/*     */   
/*     */   public String[] getDefaultCipherSuites() {
/* 102 */     return this.factory.getDefaultCipherSuites();
/*     */   }
/*     */   
/*     */   public String[] getSupportedCipherSuites() {
/* 106 */     return this.factory.getSupportedCipherSuites();
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\General\AlwaysTrustSSLContextFactory.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */