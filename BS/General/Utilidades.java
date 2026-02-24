/*      */ package BS.General;
/*      */ 
/*      */ import BS.Produccion.Entidades.Parametros;
/*      */ import BS.Produccion.Logica.ParametrosFacade;
/*      */ import com.lowagie.text.Document;
/*      */ import com.lowagie.text.DocumentException;
/*      */ import com.lowagie.text.pdf.PdfReader;
/*      */ import com.lowagie.text.pdf.PdfStamper;
/*      */ import java.awt.image.BufferedImage;
/*      */ import java.io.File;
/*      */ import java.io.FileInputStream;
/*      */ import java.io.FileNotFoundException;
/*      */ import java.io.FileOutputStream;
/*      */ import java.io.IOException;
/*      */ import java.io.InputStream;
/*      */ import java.math.BigDecimal;
/*      */ import java.math.BigInteger;
/*      */ import java.net.MalformedURLException;
/*      */ import java.net.URL;
/*      */ import java.net.URLConnection;
/*      */ import java.security.MessageDigest;
/*      */ import java.security.NoSuchAlgorithmException;
/*      */ import java.text.Normalizer;
/*      */ import java.text.ParseException;
/*      */ import java.text.SimpleDateFormat;
/*      */ import java.util.Calendar;
/*      */ import java.util.Date;
/*      */ import java.util.GregorianCalendar;
/*      */ import java.util.Properties;
/*      */ import java.util.logging.Level;
/*      */ import java.util.logging.Logger;
/*      */ import java.util.regex.Pattern;
/*      */ import javax.annotation.Resource;
/*      */ import javax.faces.application.FacesMessage;
/*      */ import javax.faces.context.FacesContext;
/*      */ import javax.inject.Inject;
/*      */ import javax.inject.Named;
/*      */ import javax.mail.Address;
/*      */ import javax.mail.Authenticator;
/*      */ import javax.mail.BodyPart;
/*      */ import javax.mail.Message;
/*      */ import javax.mail.MessagingException;
/*      */ import javax.mail.Multipart;
/*      */ import javax.mail.NoSuchProviderException;
/*      */ import javax.mail.PasswordAuthentication;
/*      */ import javax.mail.Session;
/*      */ import javax.mail.Transport;
/*      */ import javax.mail.internet.InternetAddress;
/*      */ import javax.mail.internet.MimeBodyPart;
/*      */ import javax.mail.internet.MimeMessage;
/*      */ import javax.mail.internet.MimeMultipart;
/*      */ import javax.persistence.EntityManager;
/*      */ import javax.persistence.PersistenceContext;
/*      */ import javax.servlet.http.HttpServletResponse;
/*      */ import javax.transaction.UserTransaction;
/*      */ import org.apache.pdfbox.pdmodel.PDDocument;
/*      */ import org.apache.pdfbox.pdmodel.PDPage;
/*      */ import org.apache.pdfbox.rendering.ImageType;
/*      */ import org.apache.pdfbox.rendering.PDFRenderer;
/*      */ import org.apache.pdfbox.tools.imageio.ImageIOUtil;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ @Named
/*      */ public class Utilidades
/*      */ {
/*      */   @PersistenceContext(unitName = "INIAP")
/*      */   private EntityManager em;
/*      */   @Resource
/*      */   private UserTransaction utx;
/*   91 */   public static String reportParam = ""; public static final String URLPrincipal = "/";
/*      */   
/*      */   public String getParam() {
/*   94 */     return reportParam;
/*      */   }
/*      */   private String URLPrincipalReportes; public static final String URLDirectorioUpload = "/opt/documentosINIAP/";
/*      */   public static String getReportParam() {
/*   98 */     return reportParam;
/*      */   }
/*      */   
/*      */   public static void setReportParam(String reportParam) {
/*  102 */     Utilidades.reportParam = reportParam;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Date getFechaActual() {
/*      */     return Calendar.getInstance().getTime();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   @Inject
/*      */   public Utilidades() {
/*  131 */     this.URLPrincipalReportes = "/semillas/";
/*      */   }
/*      */   
/*      */   public String getURLPrincipalReportes() {
/*  135 */     return this.URLPrincipalReportes;
/*      */   }
/*      */   public static void redirectIndexURL() {
/*      */     try {
/*      */       HttpServletResponse resp = (HttpServletResponse)FacesContext.getCurrentInstance().getExternalContext().getResponse();
/*      */       resp.sendRedirect("/INIAP/semillas/index.xhtml");
/*      */     } catch (IOException ex) {
/*      */       Logger.getLogger(Utilidades.class.getName()).log(Level.SEVERE, (String)null, ex);
/*      */     } 
/*      */   }
/*      */   public static void Mensaje(FacesMessage.Severity severidad, String mensaje, String detalle) {
/*  146 */     FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severidad, mensaje, detalle));
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String CypherMD5(String input) {
/*  156 */     String md5 = null;
/*  157 */     if (null == input) {
/*  158 */       return null;
/*      */     }
/*      */     try {
/*  161 */       MessageDigest digest = MessageDigest.getInstance("MD5");
/*  162 */       digest.update(input.getBytes(), 0, input.length());
/*  163 */       md5 = (new BigInteger(1, digest.digest())).toString(16);
/*  164 */     } catch (NoSuchAlgorithmException noSuchAlgorithmException) {}
/*      */     
/*  166 */     return md5;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String CypherSHA256(String input) {
/*  176 */     String sha = null;
/*  177 */     if (null == input) {
/*  178 */       return null;
/*      */     }
/*      */     try {
/*  181 */       MessageDigest digest = MessageDigest.getInstance("SHA-256");
/*  182 */       digest.update(input.getBytes(), 0, input.length());
/*  183 */       sha = (new BigInteger(1, digest.digest())).toString(16);
/*  184 */     } catch (NoSuchAlgorithmException noSuchAlgorithmException) {}
/*      */     
/*  186 */     return sha;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String CypherSHA512(String input) {
/*  196 */     String sha = null;
/*  197 */     if (null == input) {
/*  198 */       return null;
/*      */     }
/*      */     try {
/*  201 */       MessageDigest digest = MessageDigest.getInstance("SHA-512");
/*  202 */       digest.update(input.getBytes(), 0, input.length());
/*  203 */       sha = (new BigInteger(1, digest.digest())).toString(16);
/*  204 */     } catch (NoSuchAlgorithmException noSuchAlgorithmException) {}
/*      */     
/*  206 */     return sha;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public void persist(Object object) {
/*      */     try {
/*  226 */       this.utx.begin();
/*  227 */       this.em.persist(object);
/*  228 */       this.utx.commit();
/*  229 */     } catch (Exception e) {
/*  230 */       Logger.getLogger(getClass().getName()).log(Level.SEVERE, "exception caught", e);
/*  231 */       throw new RuntimeException(e);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   public String getURLImagen() {
/*  237 */     String url = FacesContext.getCurrentInstance().getExternalContext().getRequestContextPath();
/*  238 */     return url + "/imagenes/fondo.jpg";
/*      */   }
/*      */   
/*      */   public static Boolean VerificaCedula(String ci) {
/*  242 */     boolean valor = false;
/*      */     try {
/*  244 */       if ((((Integer.valueOf(ci.substring(0, 2)).intValue() < 1) ? 1 : 0) | ((Integer.valueOf(ci.substring(0, 2)).intValue() > 24) ? 1 : 0)) != 0) {
/*  245 */         return Boolean.valueOf(valor);
/*      */       }
/*  247 */       if (ci.length() >= 10) {
/*  248 */         int dig, sum = 0;
/*      */         
/*  250 */         for (int i = 0; i < 9; i++) {
/*  251 */           int aux = Integer.valueOf(ci.substring(i, i + 1)).intValue();
/*  252 */           if (i % 2 == 0) {
/*  253 */             aux *= 2;
/*      */           }
/*  255 */           if (aux > 9) {
/*  256 */             aux -= 9;
/*      */           }
/*  258 */           sum += aux;
/*      */         } 
/*  260 */         if (sum % 10 == 0) {
/*  261 */           dig = 0;
/*      */         } else {
/*  263 */           dig = 10 - sum % 10;
/*      */         } 
/*  265 */         if (dig == Integer.valueOf(ci.substring(9, 10)).intValue()) {
/*  266 */           valor = true;
/*      */         }
/*      */       } 
/*  269 */     } catch (NumberFormatException e) {
/*  270 */       e.printStackTrace();
/*      */     } 
/*  272 */     return Boolean.valueOf(valor);
/*      */   }
/*      */   
/*      */   public static Boolean VerificaCedulaRUC(String cedula) {
/*  276 */     Boolean valida = Boolean.valueOf(false);
/*  277 */     int[] coeficiente = null;
/*  278 */     Boolean modulo11 = Boolean.valueOf(false);
/*  279 */     String idError = "";
/*  280 */     if (cedula.length() == 13)
/*  281 */     { idError = "RUC";
/*  282 */       if (cedula.substring(10).equals("000")) {
/*  283 */         Mensaje(FacesMessage.SEVERITY_ERROR, idError, "No puede terminar con 000");
/*  284 */         return Boolean.valueOf(false);
/*      */       } 
/*  286 */       if (cedula.substring(2, 3).equals("9")) {
/*  287 */         coeficiente = new int[] { 4, 3, 2, 7, 6, 5, 4, 3, 2 };
/*  288 */         modulo11 = Boolean.valueOf(true);
/*  289 */       } else if (cedula.substring(2, 3).equals("6")) {
/*  290 */         coeficiente = new int[] { 3, 2, 7, 6, 5, 4, 3, 2 };
/*  291 */         modulo11 = Boolean.valueOf(true);
/*      */       } else {
/*  293 */         return VerificaCedula(cedula);
/*      */       }  }
/*  295 */     else { if (cedula.length() == 10) {
/*  296 */         return VerificaCedula(cedula);
/*      */       }
/*  298 */       Mensaje(FacesMessage.SEVERITY_WARN, "Error", "Debe ingresar 10 dígitos");
/*  299 */       return Boolean.valueOf(false); }
/*      */     
/*  301 */     int provincia = Integer.parseInt(cedula.substring(0, 2));
/*  302 */     if ((((provincia > 0) ? 1 : 0) & ((provincia < 25) ? 1 : 0)) != 0) {
/*  303 */       char[] digitos = cedula.substring(0, 9).toCharArray();
/*  304 */       int total = 0;
/*  305 */       int digito = 0;
/*  306 */       for (int i = 0; i < coeficiente.length; i++) {
/*  307 */         digito = Integer.parseInt(digitos[i] + "") * coeficiente[i];
/*  308 */         if ((((cedula.length() == 13) ? 1 : 0) & modulo11.booleanValue()) != 0) {
/*  309 */           total += digito;
/*      */         } else {
/*  311 */           total += digito % 10 + digito / 10;
/*      */         } 
/*      */       } 
/*  314 */       if (coeficiente.length == 8) {
/*  315 */         total += Integer.parseInt(digitos[8] + "");
/*      */       }
/*  317 */       if ((((cedula.length() == 13) ? 1 : 0) & modulo11.booleanValue()) != 0) {
/*  318 */         digito = (total % 11 == 0) ? 0 : (11 - total % 11);
/*      */       } else {
/*  320 */         digito = 10 - total % 10;
/*      */       } 
/*  322 */       if (Integer.parseInt(cedula.substring(9, 10)) == digito) {
/*  323 */         valida = Boolean.valueOf(true);
/*      */       }
/*      */     } 
/*  326 */     return valida;
/*      */   }
/*      */   
/*      */   public static String quitaTilde(String texto) {
/*  330 */     String nombres = texto;
/*  331 */     String temp = nombres;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  361 */     return texto;
/*      */   }
/*      */   
/*      */   public static String quitaCaracteresEspecialesSinMayusculas(String texto) {
/*  365 */     String nombres = texto;
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/*  374 */     nombres = nombres.replace("Ã", "Ñ");
/*  375 */     nombres = nombres.replace("Ã“", "Ñ");
/*  376 */     nombres = nombres.replace("Ãš", "Ñ");
/*  377 */     nombres = nombres.replace("Ã±", "Ñ");
/*  378 */     nombres = nombres.replace("Ã‘", "Ñ");
/*  379 */     nombres = nombres.replace("­Â­", "Ñ");
/*  380 */     nombres = nombres.replace("uÃn", "Ñ");
/*  381 */     nombres = nombres.replace("í±", "Ñ");
/*      */ 
/*      */ 
/*      */     
/*  385 */     return nombres;
/*      */   }
/*      */ 
/*      */   
/*      */   public static String remove1(String input) {
/*  390 */     String original = "áàäéèëíìïóòöúùuñÁÀÄÉÈËÍÌÏÓÒÖÚÙÜÑçÇ";
/*      */     
/*  392 */     String ascii = "aaaeeeiiiooouuunAAAEEEIIIOOOUUUNcC";
/*  393 */     String output = input;
/*  394 */     for (int i = 0; i < original.length(); i++)
/*      */     {
/*  396 */       output = output.replace(original.charAt(i), ascii.charAt(i));
/*      */     }
/*  398 */     return output;
/*      */   }
/*      */ 
/*      */   
/*      */   public static String remove2(String input) {
/*  403 */     String normalized = Normalizer.normalize(input, Normalizer.Form.NFD);
/*      */     
/*  405 */     Pattern pattern = Pattern.compile("\\p{ASCII}+");
/*  406 */     return pattern.matcher(normalized).replaceAll("");
/*      */   }
/*      */   
/*      */   public static void enviaMail1(String to, String text) {
/*      */     try {
/*  411 */       Properties props = new Properties();
/*  412 */       props.put("mail.smtp.host", "mail.iniap.gob.ec");
/*  413 */       props.put("mail.smtp.socketFactory.port", "80");
/*  414 */       props.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
/*      */       
/*  416 */       props.put("mail.smtp.auth", "true");
/*      */ 
/*      */       
/*  419 */       props.put("mail.smtp.port", "80");
/*  420 */       Session session = Session.getDefaultInstance(props, new Authenticator()
/*      */           {
/*      */             protected PasswordAuthentication getPasswordAuthentication()
/*      */             {
/*  424 */               return new PasswordAuthentication("produccion@iniap.gob.ec", "Iniap2015.");
/*      */             }
/*      */           });
/*      */       
/*  428 */       MimeMessage msg = new MimeMessage(session);
/*      */       
/*  430 */       msg.addRecipient(Message.RecipientType.TO, (Address)new InternetAddress(to));
/*      */       
/*  432 */       msg.setFrom("Sistema_ABRACOL");
/*  433 */       msg.setSubject("ABRACOL");
/*  434 */       msg.setContent("<font size='20' color='darkgreen'>ABRACOL</font><br/>" + text, "text/html; charset=utf-8");
/*  435 */       Transport.send((Message)msg);
/*  436 */     } catch (NoSuchProviderException ex) {
/*  437 */       Logger.getLogger(Utilidades.class.getName()).log(Level.SEVERE, (String)null, (Throwable)ex);
/*  438 */     } catch (MessagingException ex) {
/*  439 */       Logger.getLogger(Utilidades.class.getName()).log(Level.SEVERE, (String)null, (Throwable)ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static Boolean enviaMailk(String to, String text, String[] attachFiles) {
/*  483 */     Boolean enviado = Boolean.valueOf(true);
/*      */     try {
/*  485 */       Properties propsDocumento = new Properties();
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  494 */       propsDocumento.put("mail.transport.protocol", "smtps");
/*  495 */       propsDocumento.put("mail.smtps.host", "mail.iniap.gob.ec");
/*  496 */       propsDocumento.setProperty("mail.smtps.auth", "true");
/*  497 */       propsDocumento.setProperty("mail.smtps.socketFactory.class", "BS.General.AlwaysTrustSSLContextFactory");
/*  498 */       propsDocumento.setProperty("mail.smtps.socketFactory.port", "465");
/*  499 */       propsDocumento.setProperty("mail.smtps.ssl.enable", "true");
/*  500 */       Session sessionDoc = Session.getInstance(propsDocumento, new Authenticator()
/*      */           {
/*      */             protected PasswordAuthentication getPasswordAuthentication()
/*      */             {
/*  504 */               return new PasswordAuthentication("produccion@iniap.gob.ec", "Iniap2015.");
/*      */             }
/*      */           });
/*      */       
/*  508 */       MimeMessage msgDoc = new MimeMessage(sessionDoc);
/*  509 */       msgDoc.setFrom("Sistema_INIAP");
/*  510 */       msgDoc.addRecipient(Message.RecipientType.TO, (Address)new InternetAddress(to));
/*      */ 
/*      */       
/*  513 */       msgDoc.setSubject("INIAP");
/*      */ 
/*      */       
/*  516 */       MimeBodyPart messageBodyPartDoc = new MimeBodyPart();
/*  517 */       messageBodyPartDoc.setContent("<font size='20' color='darkyellow'>Documento Electrónico Abracol</font><br/>" + text, "text/html; charset=utf-8");
/*      */ 
/*      */       
/*  520 */       MimeMultipart mimeMultipart = new MimeMultipart();
/*  521 */       mimeMultipart.addBodyPart((BodyPart)messageBodyPartDoc);
/*      */ 
/*      */       
/*  524 */       if (attachFiles != null && attachFiles.length > 0) {
/*  525 */         for (String filePath : attachFiles) {
/*  526 */           MimeBodyPart attachPartDoc = new MimeBodyPart();
/*      */           
/*      */           try {
/*  529 */             attachPartDoc.attachFile(filePath);
/*  530 */           } catch (IOException ex) {
/*  531 */             ex.printStackTrace();
/*      */           } 
/*      */           
/*  534 */           mimeMultipart.addBodyPart((BodyPart)attachPartDoc);
/*      */         } 
/*      */       }
/*      */ 
/*      */       
/*  539 */       msgDoc.setContent((Multipart)mimeMultipart);
/*      */ 
/*      */       
/*  542 */       Transport.send((Message)msgDoc);
/*      */     }
/*  544 */     catch (MessagingException ex) {
/*  545 */       enviado = Boolean.valueOf(false);
/*  546 */       Logger.getLogger(Utilidades.class.getName()).log(Level.SEVERE, (String)null, (Throwable)ex);
/*      */     } 
/*  548 */     return enviado;
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static Boolean enviaMail(String to, String text, String[] attachFiles, ParametrosFacade parametrosFacade) {
/*  554 */     if (text != null);
/*      */     
/*  556 */     Boolean enviado = Boolean.valueOf(true);
/*      */     try {
/*  558 */       String host = "mail.iniap.gob.ec";
/*  559 */       String username = "produccion@iniap.gob.ec";
/*  560 */       String password = "Iniap2015.";
/*  561 */       Parametros par1 = parametrosFacade.findbyNombre("HOST CORREO");
/*  562 */       if (par1 != null && par1.getConstantes() != null && !par1.getConstantes().isEmpty()) {
/*  563 */         host = par1.getConstantes();
/*      */       }
/*  565 */       Parametros par2 = parametrosFacade.findbyNombre("USUARIO CORREO");
/*  566 */       if (par2 != null && par2.getConstantes() != null && !par2.getConstantes().isEmpty()) {
/*  567 */         username = par2.getConstantes();
/*      */       }
/*  569 */       Parametros par3 = parametrosFacade.findbyNombre("CLAVE CORREO");
/*  570 */       if (par3 != null && par3.getConstantes() != null && !par3.getConstantes().isEmpty()) {
/*  571 */         password = par3.getConstantes();
/*      */       }
/*  573 */       Integer puerto = Integer.valueOf(465);
/*  574 */       Parametros par4 = parametrosFacade.findbyNombre("PUERTO CORREO");
/*  575 */       if (par4 != null && par4.getConstantes() != null && !par4.getConstantes().isEmpty()) {
/*  576 */         puerto = Integer.valueOf(par4.getConstantes());
/*      */       }
/*      */       
/*  579 */       Properties props = new Properties();
/*      */       
/*  581 */       props.put("mail.transport.protocol", "smtps");
/*  582 */       props.put("mail.smtps.host", host);
/*  583 */       props.setProperty("mail.smtps.auth", "true");
/*  584 */       props.setProperty("mail.smtps.socketFactory.class", "BS.General.AlwaysTrustSSLContextFactory");
/*  585 */       props.put("mail.smtps.socketFactory.port", puerto);
/*  586 */       props.setProperty("mail.smtps.ssl.enable", "true");
/*      */       
/*  588 */       Session session = Session.getInstance(props);
/*  589 */       MimeMessage msg = new MimeMessage(session);
/*  590 */       msg.addRecipient(Message.RecipientType.TO, (Address)new InternetAddress(to));
/*      */       
/*  592 */       msg.setFrom((Address)new InternetAddress(username));
/*      */       
/*  594 */       msg.setSubject("INIAP");
/*  595 */       msg.setContent("<font size='20' color='darkgreen'>INIAP</font><br/>" + text, "text/html; charset=utf-8");
/*  596 */       Transport t = session.getTransport("smtps");
/*      */       try {
/*  598 */         t.connect(host, puerto.intValue(), username, password);
/*  599 */         t.sendMessage((Message)msg, msg.getAllRecipients());
/*  600 */       } catch (MessagingException ex) {
/*  601 */         ex.printStackTrace();
/*  602 */         enviado = Boolean.valueOf(false);
/*  603 */         Logger.getLogger(Utilidades.class.getName()).log(Level.SEVERE, (String)null, (Throwable)ex);
/*      */       } finally {
/*  605 */         t.close();
/*      */       } 
/*  607 */     } catch (NoSuchProviderException ex) {
/*  608 */       Logger.getLogger(Utilidades.class.getName()).log(Level.SEVERE, (String)null, (Throwable)ex);
/*  609 */     } catch (MessagingException ex) {
/*  610 */       Logger.getLogger(Utilidades.class.getName()).log(Level.SEVERE, (String)null, (Throwable)ex);
/*      */     } 
/*  612 */     return enviado;
/*      */   }
/*      */   
/*      */   public static Boolean enviaMailErrorSSL(String to, String text, String[] attachFiles, ParametrosFacade parametrosFacade) {
/*  616 */     Boolean enviado = Boolean.valueOf(true);
/*      */     
/*      */     try {
/*  619 */       String host = "mail.iniap.gob.ec";
/*  620 */       String username = "produccion@iniap.gob.ec";
/*  621 */       String password = "Iniap2015.";
/*  622 */       Properties props = new Properties();
/*      */       
/*  624 */       props.put("mail.transport.protocol", "smtps");
/*  625 */       props.put("mail.smtps.host", "mail.iniap.gob.ec");
/*  626 */       props.setProperty("mail.smtps.auth", "true");
/*  627 */       props.setProperty("mail.smtps.socketFactory.class", "BS.General.AlwaysTrustSSLContextFactory");
/*  628 */       props.setProperty("mail.smtps.socketFactory.port", "465");
/*  629 */       props.setProperty("mail.smtps.ssl.enable", "true");
/*      */       
/*  631 */       Session session = Session.getInstance(props);
/*  632 */       MimeMessage msg = new MimeMessage(session);
/*  633 */       msg.addRecipient(Message.RecipientType.TO, (Address)new InternetAddress(to));
/*      */       
/*  635 */       msg.setFrom((Address)new InternetAddress(username));
/*      */       
/*  637 */       msg.setSubject("INIAP");
/*  638 */       msg.setContent("<font size='20' color='darkgreen'>INIAP</font><br/>" + text, "text/html; charset=utf-8");
/*  639 */       Transport t = session.getTransport("smtps");
/*      */       try {
/*  641 */         t.connect(host, username, password);
/*  642 */         t.sendMessage((Message)msg, msg.getAllRecipients());
/*  643 */       } catch (MessagingException ex) {
/*  644 */         ex.printStackTrace();
/*  645 */         enviado = Boolean.valueOf(false);
/*  646 */         Logger.getLogger(Utilidades.class.getName()).log(Level.SEVERE, (String)null, (Throwable)ex);
/*      */       } finally {
/*  648 */         t.close();
/*      */       } 
/*  650 */     } catch (NoSuchProviderException ex) {
/*  651 */       Logger.getLogger(Utilidades.class.getName()).log(Level.SEVERE, (String)null, (Throwable)ex);
/*  652 */     } catch (MessagingException ex) {
/*  653 */       Logger.getLogger(Utilidades.class.getName()).log(Level.SEVERE, (String)null, (Throwable)ex);
/*      */     } 
/*  655 */     return enviado;
/*      */   }
/*      */ 
/*      */   
/*      */   public static Boolean enviaMailgm(String to, String text, String[] attachFiles) {
/*  660 */     Boolean enviado = Boolean.valueOf(true);
/*      */     try {
/*  662 */       String host = "smtp.gmail.com";
/*  663 */       String username = "no.reply.iniap@gmail.com";
/*  664 */       String password = "iniap123";
/*  665 */       Properties props = new Properties();
/*  666 */       Session session = Session.getInstance(props);
/*  667 */       MimeMessage msg = new MimeMessage(session);
/*  668 */       msg.addRecipient(Message.RecipientType.TO, (Address)new InternetAddress(to));
/*      */       
/*  670 */       msg.setFrom("Sistema_INIAP");
/*  671 */       msg.setSubject("INIAP");
/*  672 */       msg.setContent("<font size='20' color='darkgreen'>INIAP</font><br/>" + text, "text/html; charset=utf-8");
/*  673 */       Transport t = session.getTransport("smtps");
/*      */       try {
/*  675 */         t.connect(host, username, password);
/*  676 */         t.sendMessage((Message)msg, msg.getAllRecipients());
/*  677 */       } catch (MessagingException ex) {
/*  678 */         ex.printStackTrace();
/*  679 */         enviado = Boolean.valueOf(false);
/*  680 */         Logger.getLogger(Utilidades.class.getName()).log(Level.SEVERE, (String)null, (Throwable)ex);
/*      */       } finally {
/*  682 */         t.close();
/*      */       } 
/*  684 */     } catch (NoSuchProviderException ex) {
/*  685 */       Logger.getLogger(Utilidades.class.getName()).log(Level.SEVERE, (String)null, (Throwable)ex);
/*  686 */     } catch (MessagingException ex) {
/*  687 */       Logger.getLogger(Utilidades.class.getName()).log(Level.SEVERE, (String)null, (Throwable)ex);
/*      */     } 
/*  689 */     return enviado;
/*      */   }
/*      */   
/*      */   public static Boolean enviaMailGMAIL(String to, String text, String[] attachFiles, ParametrosFacade parametrosFacade) {
/*  693 */     Boolean enviado = Boolean.valueOf(true);
/*      */     try {
/*  695 */       Parametros par1 = parametrosFacade.findbyNombre("HOST CORREO");
/*  696 */       String host = "smtp.gmail.com";
/*  697 */       if (par1 != null && par1.getConstantes() != null && !par1.getConstantes().isEmpty()) {
/*  698 */         host = par1.getConstantes();
/*      */       }
/*  700 */       Parametros par2 = parametrosFacade.findbyNombre("USUARIO CORREO");
/*  701 */       String username = "no.reply.iniap@gmail.com";
/*  702 */       if (par2 != null && par2.getConstantes() != null && !par2.getConstantes().isEmpty()) {
/*  703 */         username = par2.getConstantes();
/*      */       }
/*  705 */       Parametros par3 = parametrosFacade.findbyNombre("CLAVE CORREO");
/*  706 */       String password = "iniap123";
/*  707 */       if (par3 != null && par3.getConstantes() != null && !par3.getConstantes().isEmpty()) {
/*  708 */         password = par3.getConstantes();
/*      */       }
/*  710 */       Properties properties = new Properties();
/*      */ 
/*      */       
/*  713 */       properties.put("mail.smtp.host", "mail.gmail.com");
/*  714 */       properties.put("mail.smtp.starttls.enable", "true");
/*  715 */       properties.put("mail.smtp.port", Integer.valueOf(25));
/*  716 */       properties.put("mail.smtp.mail.sender", username);
/*  717 */       properties.put("mail.smtp.user", "usuario");
/*  718 */       properties.put("mail.smtp.auth", "true");
/*      */ 
/*      */       
/*  721 */       Session session = Session.getDefaultInstance(properties);
/*  722 */       MimeMessage msg = new MimeMessage(session);
/*  723 */       msg.addRecipient(Message.RecipientType.TO, (Address)new InternetAddress(to));
/*      */       
/*  725 */       msg.setFrom("Sistema_INIAP");
/*  726 */       msg.setSubject("INIAP");
/*  727 */       msg.setContent("<font size='20' color='darkgreen'>INIAP</font><br/>" + text, "text/html; charset=utf-8");
/*  728 */       Transport t = session.getTransport("smtp");
/*      */       try {
/*  730 */         t.connect(host, username, password);
/*  731 */         t.sendMessage((Message)msg, msg.getAllRecipients());
/*  732 */       } catch (MessagingException ex) {
/*  733 */         ex.printStackTrace();
/*  734 */         enviado = Boolean.valueOf(false);
/*  735 */         Logger.getLogger(Utilidades.class.getName()).log(Level.SEVERE, (String)null, (Throwable)ex);
/*      */       } finally {
/*  737 */         t.close();
/*      */       } 
/*  739 */     } catch (NoSuchProviderException ex) {
/*  740 */       Logger.getLogger(Utilidades.class.getName()).log(Level.SEVERE, (String)null, (Throwable)ex);
/*  741 */     } catch (MessagingException ex) {
/*  742 */       Logger.getLogger(Utilidades.class.getName()).log(Level.SEVERE, (String)null, (Throwable)ex);
/*      */     } 
/*  744 */     return enviado;
/*      */   }
/*      */   
/*      */   private static void correoEnviado(Boolean enviado) {
/*  748 */     String msj = "Correo enviado con éxito!";
/*  749 */     if (!enviado.booleanValue()) {
/*  750 */       msj = "El correo no pudo ser enviado.";
/*      */     }
/*  752 */     Mensaje(FacesMessage.SEVERITY_INFO, "Asignación", msj);
/*      */   }
/*      */   
/*  755 */   private static final String[] UNIDADES = new String[] { "", "UN ", "DOS ", "TRES ", "CUATRO ", "CINCO ", "SEIS ", "SIETE ", "OCHO ", "NUEVE ", "DIEZ ", "ONCE ", "DOCE ", "TRECE ", "CATORCE ", "QUINCE ", "DIECISEIS", "DIECISIETE", "DIECIOCHO", "DIECINUEVE", "VEINTE" };
/*      */ 
/*      */ 
/*      */   
/*  759 */   private static final String[] DECENAS = new String[] { "VENTI", "TREINTA ", "CUARENTA ", "CINCUENTA ", "SESENTA ", "SETENTA ", "OCHENTA ", "NOVENTA ", "CIEN " };
/*      */ 
/*      */   
/*  762 */   private static final String[] CENTENAS = new String[] { "CIENTO ", "DOSCIENTOS ", "TRESCIENTOS ", "CUATROCIENTOS ", "QUINIENTOS ", "SEISCIENTOS ", "SETECIENTOS ", "OCHOCIENTOS ", "NOVECIENTOS " };
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static String numerosALetras(String number) throws NumberFormatException {
/*  776 */     return numerosALetras(BigDecimal.valueOf(Double.valueOf(number).doubleValue()));
/*      */   }
/*      */ 
/*      */ 
/*      */   
/*      */   public static String numerosALetras(BigDecimal doubleNumber) throws NumberFormatException {
/*  782 */     StringBuilder converted = new StringBuilder();
/*      */ 
/*      */     
/*  785 */     if (doubleNumber.doubleValue() > 9.99999999E8D) {
/*  786 */       throw new NumberFormatException("El numero es mayor de 999'999.999, no es posible convertirlo");
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*  791 */     if (doubleNumber.doubleValue() < 0.0D) {
/*  792 */       throw new NumberFormatException("El numero debe ser positivo");
/*      */     }
/*      */ 
/*      */     
/*  796 */     String[] splitNumber = String.valueOf(doubleNumber).replace('.', '#').split("#");
/*      */ 
/*      */     
/*  799 */     int millon = Integer.parseInt(String.valueOf(getDigitAt(splitNumber[0], 8)) + 
/*      */         
/*  801 */         String.valueOf(getDigitAt(splitNumber[0], 7)) + 
/*  802 */         String.valueOf(getDigitAt(splitNumber[0], 6)));
/*  803 */     if (millon == 1) {
/*  804 */       converted.append("UN MILLON ");
/*  805 */     } else if (millon > 1) {
/*  806 */       converted.append(convertNumber(String.valueOf(millon)) + " MILLONES ");
/*      */     } 
/*      */ 
/*      */ 
/*      */     
/*  811 */     int miles = Integer.parseInt(String.valueOf(getDigitAt(splitNumber[0], 5)) + 
/*      */         
/*  813 */         String.valueOf(getDigitAt(splitNumber[0], 4)) + 
/*  814 */         String.valueOf(getDigitAt(splitNumber[0], 3)));
/*  815 */     if (miles == 1) {
/*  816 */       converted.append("MIL ");
/*  817 */     } else if (miles > 1) {
/*  818 */       converted.append(convertNumber(String.valueOf(miles)) + "MIL ");
/*      */     } 
/*      */ 
/*      */     
/*  822 */     int cientos = Integer.parseInt(String.valueOf(getDigitAt(splitNumber[0], 2)) + 
/*      */         
/*  824 */         String.valueOf(getDigitAt(splitNumber[0], 1)) + 
/*  825 */         String.valueOf(getDigitAt(splitNumber[0], 0)));
/*  826 */     if (cientos == 1) {
/*  827 */       converted.append("UN");
/*      */     }
/*      */     
/*  830 */     if (millon + miles + cientos == 0) {
/*  831 */       converted.append("CERO");
/*      */     }
/*  833 */     if (cientos > 1) {
/*  834 */       converted.append(convertNumber(String.valueOf(cientos)));
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*      */     try {
/*  840 */       String centavos1 = splitNumber[1];
/*      */       
/*  842 */       if (centavos1.length() < 2) {
/*  843 */         centavos1 = centavos1 + '0';
/*      */       }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */       
/*  850 */       converted.append(" CON " + centavos1 + "/100");
/*      */     }
/*  852 */     catch (Exception ex) {
/*  853 */       converted.append(" CON 00/100 ");
/*      */     } 
/*      */     
/*  856 */     return converted.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static String convertNumber(String number) {
/*  868 */     if (number.length() > 3) {
/*  869 */       throw new NumberFormatException("La longitud maxima debe ser 3 digitos");
/*      */     }
/*      */ 
/*      */ 
/*      */     
/*  874 */     if (number.equals("100")) {
/*  875 */       return "CIEN";
/*      */     }
/*      */     
/*  878 */     StringBuilder output = new StringBuilder();
/*  879 */     if (getDigitAt(number, 2) != 0) {
/*  880 */       output.append(CENTENAS[getDigitAt(number, 2) - 1]);
/*      */     }
/*      */     
/*  883 */     int k = Integer.parseInt(String.valueOf(getDigitAt(number, 1)) + 
/*  884 */         String.valueOf(getDigitAt(number, 0)));
/*      */     
/*  886 */     if (k <= 20) {
/*  887 */       output.append(UNIDADES[k]);
/*  888 */     } else if (k > 30 && getDigitAt(number, 0) != 0) {
/*  889 */       output.append(DECENAS[getDigitAt(number, 1) - 2] + "Y " + UNIDADES[
/*  890 */             getDigitAt(number, 0)]);
/*      */     } else {
/*  892 */       output.append(DECENAS[getDigitAt(number, 1) - 2] + UNIDADES[
/*  893 */             getDigitAt(number, 0)]);
/*      */     } 
/*      */     
/*  896 */     return output.toString();
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   private static int getDigitAt(String origin, int position) {
/*  907 */     if (origin.length() > position && position >= 0) {
/*  908 */       return origin.charAt(origin.length() - position - 1) - 48;
/*      */     }
/*  910 */     return 0;
/*      */   }
/*      */   
/*      */   public static String getURLReportServer(String uri, String carpeta, String reporte, String nombreCarpeta) {
/*  914 */     if (reportParam.trim().length() > 0) {
/*  915 */       String[] datos = reportParam.split(",");
/*  916 */       String datosParam = "";
/*  917 */       for (String param : datos) {
/*  918 */         datosParam = datosParam + "&" + param.split(":")[0] + "=" + param.split(":")[1];
/*      */       }
/*  920 */       reportParam = "";
/*      */       
/*  922 */       return "http://" + uri + ":8081/jasperserver/flow.html?_flowId=viewReportFlow&standAlone=true&_flowId=viewReportFlow&ParentFolderUri=%2F" + nombreCarpeta + "%2F" + carpeta + "&reportUnit=%2F" + nombreCarpeta + "%2F" + carpeta + "%2F" + reporte + datosParam + "&j_username=iniap&j_password=iniap123&output=pdf";
/*      */     } 
/*      */     
/*  925 */     return "http://" + uri + ":8081/jasperserver/flow.html?_flowId=viewReportFlow&standAlone=true&_flowId=viewReportFlow&ParentFolderUri=%2Freports_1%2F" + carpeta + "&reportUnit=%2Freports_1%2F" + carpeta + "%2F" + reporte + "&j_username=iniap&j_password=iniap123&output=pdf";
/*      */   }
/*      */   
/*      */   public static String getURLReportServerParams(String uri, String carpeta, String reporte, String params, String nombreCarpeta) {
/*  929 */     String datosParam = params;
/*      */     
/*  931 */     return "http://" + uri + ":8081/jasperserver/flow.html?_flowId=viewReportFlow&standAlone=true&_flowId=viewReportFlow&ParentFolderUri=%2F" + nombreCarpeta + "%2F" + carpeta + "&reportUnit=%2F" + nombreCarpeta + "%2F" + carpeta + "%2F" + reporte + datosParam + "&j_username=iniap&j_password=iniap123&output=pdf";
/*      */   }
/*      */   
/*      */   public static String getURLReportServerram(String uri, String carpeta, String reporte, String nombreCarpeta) {
/*  935 */     if (reportParam.trim().length() > 0) {
/*  936 */       String[] datos = reportParam.split(",");
/*  937 */       String datosParam = "";
/*  938 */       for (String param : datos) {
/*  939 */         datosParam = datosParam + "&" + param.split(":")[0] + "=" + param.split(":")[1];
/*      */       }
/*  941 */       reportParam = "";
/*      */       
/*  943 */       return "http://" + uri + ":8081/jasperserver/flow.html?_flowId=viewReportFlow&standAlone=true&_flowId=viewReportFlow&ParentFolderUri=%2F" + nombreCarpeta + "%2F" + carpeta + "&reportUnit=%2F" + nombreCarpeta + "%2F" + carpeta + "%2F" + reporte + datosParam + "&j_username=iniap&j_password=iniap123";
/*      */     } 
/*  945 */     return "http://" + uri + ":8081/jasperserver/flow.html?_flowId=viewReportFlow&standAlone=true&_flowId=viewReportFlow&ParentFolderUri=%2F" + nombreCarpeta + "%2F" + carpeta + "&reportUnit=%2F" + nombreCarpeta + "%2F" + carpeta + "%2F" + reporte + "&j_username=iniap&j_password=iniap123";
/*      */   }
/*      */ 
/*      */   
/*      */   public static Date sumarFechasAños(Date fecha, int años) {
/*  950 */     Calendar cal = new GregorianCalendar();
/*  951 */     cal.setTime(fecha);
/*  952 */     cal.add(1, años);
/*  953 */     return cal.getTime();
/*      */   }
/*      */   
/*      */   public static Date sumarFechasDias(Date fecha, int dias) {
/*  957 */     Calendar cal = new GregorianCalendar();
/*  958 */     cal.setTime(fecha);
/*  959 */     cal.add(5, dias);
/*  960 */     return cal.getTime();
/*      */   }
/*      */   
/*      */   public static String getFormattedDate(Date date, String pattern) {
/*  964 */     if (date == null) {
/*  965 */       return "";
/*      */     }
/*  967 */     return (new SimpleDateFormat(pattern)).format(date);
/*      */   }
/*      */   
/*      */   public static Date getDateFormatted(String dateString, String pattern) {
/*      */     try {
/*  972 */       SimpleDateFormat formatter = new SimpleDateFormat(pattern);
/*  973 */       Date date = formatter.parse(dateString);
/*  974 */       return date;
/*  975 */     } catch (ParseException e) {
/*  976 */       e.printStackTrace();
/*  977 */       return null;
/*      */     } 
/*      */   }
/*      */   
/*      */   public static String obtenerPrimeraPalabra(String palabra) {
/*  982 */     String primera = "";
/*  983 */     String temp = "";
/*  984 */     for (int x = 0; x < palabra.length(); x++) {
/*  985 */       char letra = palabra.charAt(x);
/*  986 */       if (letra == ' ') {
/*      */         break;
/*      */       }
/*  989 */       temp = temp.concat(String.valueOf(letra));
/*      */     } 
/*  991 */     primera = temp;
/*  992 */     return primera;
/*      */   }
/*      */   
/*      */   public static void convertirFile1(String archivoUrl, String archivoFinal) {
/*      */     try {
/*  997 */       URL url = new URL(archivoUrl);
/*  998 */       URLConnection connection = url.openConnection();
/*  999 */       InputStream in = connection.getInputStream();
/* 1000 */       FileOutputStream fos = new FileOutputStream(new File(archivoFinal));
/* 1001 */       byte[] buf = new byte[512];
/*      */       while (true) {
/* 1003 */         int len = in.read(buf);
/* 1004 */         if (len == -1) {
/*      */           break;
/*      */         }
/* 1007 */         fos.write(buf, 0, len);
/*      */       } 
/* 1009 */       in.close();
/* 1010 */       fos.flush();
/* 1011 */       fos.close();
/* 1012 */     } catch (MalformedURLException ex) {
/* 1013 */       Logger.getLogger(Utilidades.class.getName()).log(Level.SEVERE, (String)null, ex);
/* 1014 */     } catch (IOException ex) {
/* 1015 */       Logger.getLogger(Utilidades.class.getName()).log(Level.SEVERE, (String)null, ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void convertirFile(String archivoUrl, String archivoFinal) {
/*      */     try {
/* 1021 */       URL url = new URL(archivoUrl);
/* 1022 */       URLConnection connection = url.openConnection();
/* 1023 */       InputStream in = connection.getInputStream();
/* 1024 */       FileOutputStream fos = new FileOutputStream(new File(archivoFinal));
/* 1025 */       byte[] buf = new byte[512];
/*      */       while (true) {
/* 1027 */         int len = in.read(buf);
/* 1028 */         if (len == -1) {
/*      */           break;
/*      */         }
/* 1031 */         fos.write(buf, 0, len);
/*      */       } 
/* 1033 */       in.close();
/* 1034 */       fos.flush();
/* 1035 */       fos.close();
/* 1036 */     } catch (MalformedURLException ex) {
/*      */       
/* 1038 */       Logger.getLogger(Utilidades.class.getName()).log(Level.SEVERE, "Impresión: MalformedURLException", ex);
/* 1039 */     } catch (IOException ex) {
/*      */       
/* 1041 */       Logger.getLogger(Utilidades.class.getName()).log(Level.SEVERE, "Impresión: IOException", ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static void convertirFilePdf(String archivoUrl, String archivoFinal) {
/*      */     try {
/* 1047 */       URL url = new URL(archivoUrl);
/* 1048 */       URLConnection connection = url.openConnection();
/* 1049 */       InputStream in = connection.getInputStream();
/* 1050 */       FileOutputStream fos = new FileOutputStream(new File(archivoFinal));
/* 1051 */       byte[] buf = new byte[512];
/*      */       while (true) {
/* 1053 */         int len = in.read(buf);
/* 1054 */         if (len == -1) {
/*      */           break;
/*      */         }
/* 1057 */         fos.write(buf, 0, len);
/*      */       } 
/* 1059 */       in.close();
/* 1060 */       fos.flush();
/* 1061 */       fos.close();
/* 1062 */     } catch (MalformedURLException ex) {
/* 1063 */       Mensaje(FacesMessage.SEVERITY_ERROR, "Impresi�n", "No se pudo copiar el archivo:MalformedURLException");
/* 1064 */       Logger.getLogger(Utilidades.class.getName()).log(Level.SEVERE, "Impresi�n: MalformedURLException", ex);
/* 1065 */     } catch (IOException ex) {
/* 1066 */       Mensaje(FacesMessage.SEVERITY_ERROR, "Impresi�n", "No se pudo copiar el archivo:IOException");
/* 1067 */       Logger.getLogger(Utilidades.class.getName()).log(Level.SEVERE, "Impresi�n: IOException", ex);
/*      */     } 
/*      */   }
/*      */   
/*      */   public static String obtenerNombreAdjunto(String nombre) {
/* 1072 */     String primera = "";
/* 1073 */     String temp = "";
/* 1074 */     for (int x = 0; x < nombre.length(); x++) {
/* 1075 */       char letra = nombre.charAt(x);
/* 1076 */       if (letra == '_') {
/*      */         break;
/*      */       }
/* 1079 */       temp = temp.concat(String.valueOf(letra));
/*      */     } 
/* 1081 */     primera = temp;
/* 1082 */     return primera;
/*      */   }
/*      */   
/*      */   public static String obtenerNombreSinExt(String pathArchivo) {
/* 1086 */     String nombreArchivo = "";
/* 1087 */     String temp = "";
/* 1088 */     for (int x = 0; x < pathArchivo.length(); x++) {
/* 1089 */       Character car = Character.valueOf(pathArchivo.charAt(x));
/* 1090 */       if (car.equals(Character.valueOf('/'))) {
/* 1091 */         temp = "";
/*      */       } else {
/* 1093 */         if (car.equals(Character.valueOf('.'))) {
/*      */           break;
/*      */         }
/* 1096 */         temp = temp.concat(car.toString());
/*      */       } 
/*      */     } 
/*      */     
/* 1100 */     nombreArchivo = temp;
/* 1101 */     return nombreArchivo;
/*      */   }
/*      */   
/*      */   public static String obtenerExt(String pathArchivo) {
/* 1105 */     String nombreArchivo = "";
/* 1106 */     String temp = "";
/* 1107 */     Boolean ya = Boolean.valueOf(false);
/* 1108 */     for (int x = 0; x < pathArchivo.length(); x++) {
/* 1109 */       Character car = Character.valueOf(pathArchivo.charAt(x));
/* 1110 */       if (car.equals(Character.valueOf('/'))) {
/* 1111 */         temp = "";
/*      */       }
/* 1113 */       else if (car.equals(Character.valueOf('.'))) {
/* 1114 */         ya = Boolean.valueOf(true);
/*      */       }
/* 1116 */       else if (ya.booleanValue()) {
/* 1117 */         temp = temp.concat(car.toString());
/*      */       } 
/*      */     } 
/*      */ 
/*      */     
/* 1122 */     nombreArchivo = temp;
/* 1123 */     return nombreArchivo;
/*      */   }
/*      */ 
/*      */   
/*      */   public static void BorrarFichero(File Ffichero) {
/*      */     try {
/* 1129 */       if (Ffichero.exists())
/*      */       {
/* 1131 */         Ffichero.delete();
/*      */       }
/* 1133 */     } catch (Exception ex) {
/* 1134 */       ex.printStackTrace();
/*      */     } 
/*      */   }
/*      */   
/*      */   public static Date obtenerFechaPrimerDiaAnio(Integer año) {
/* 1139 */     Calendar cal = new GregorianCalendar();
/* 1140 */     cal.set(año.intValue(), 0, 1);
/* 1141 */     return cal.getTime();
/*      */   }
/*      */   
/*      */   public static Date obtenerFechaUltimoDiaAnio(Integer año) {
/* 1145 */     Calendar cal = new GregorianCalendar();
/* 1146 */     cal.set(año.intValue(), 11, 31);
/* 1147 */     return cal.getTime();
/*      */   }
/*      */   
/*      */   public static Integer obtenerAñoActual() {
/* 1151 */     Calendar fecha = Calendar.getInstance();
/* 1152 */     int año = fecha.get(1);
/* 1153 */     return Integer.valueOf(año);
/*      */   }
/*      */   
/*      */   public static Integer obtenerAño(Date fecha) {
/* 1157 */     Calendar cal = Calendar.getInstance();
/* 1158 */     cal.setTime(fecha);
/* 1159 */     int año = cal.get(1);
/* 1160 */     return Integer.valueOf(año);
/*      */   }
/*      */   
/*      */   public static String verificarDecimal(String nombre) {
/* 1164 */     String primera = "";
/* 1165 */     String temp = "";
/* 1166 */     for (int x = 0; x < nombre.length(); x++) {
/* 1167 */       char letra = nombre.charAt(x);
/* 1168 */       if (letra == ',') {
/* 1169 */         temp = temp.concat(String.valueOf("."));
/*      */       } else {
/* 1171 */         temp = temp.concat(String.valueOf(letra));
/*      */       } 
/*      */     } 
/* 1174 */     primera = temp;
/* 1175 */     return primera;
/*      */   }
/*      */   
/*      */   public static String verificarDecimalRev(String nombre) {
/* 1179 */     String primera = "";
/* 1180 */     String temp = "";
/* 1181 */     for (int x = 0; x < nombre.length(); x++) {
/* 1182 */       char letra = nombre.charAt(x);
/* 1183 */       if (letra == '.') {
/* 1184 */         temp = temp.concat(String.valueOf(","));
/*      */       } else {
/* 1186 */         temp = temp.concat(String.valueOf(letra));
/*      */       } 
/*      */     } 
/* 1189 */     primera = temp;
/* 1190 */     return primera;
/*      */   }
/*      */   
/*      */   public static Boolean copiarArchivo(String archivo1, String archivo2) {
/* 1194 */     System.out.println("archivo1;: " + archivo1);
/* 1195 */     System.out.println("archivo2;: " + archivo2);
/* 1196 */     File fichero1 = new File(archivo1);
/* 1197 */     File fichero2 = new File(archivo2);
/* 1198 */     boolean success = fichero1.renameTo(fichero2);
/* 1199 */     if (!success);
/*      */     
/* 1201 */     System.out.println("success;: " + success);
/* 1202 */     return Boolean.valueOf(success);
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void copiar(File inFile, File outFile) {
/*      */     try {
/* 1212 */       FileInputStream in = new FileInputStream(inFile);
/* 1213 */       FileOutputStream out = new FileOutputStream(outFile);
/*      */       
/*      */       int c;
/* 1216 */       while ((c = in.read()) != -1) {
/* 1217 */         out.write(c);
/*      */       }
/* 1219 */       in.close();
/* 1220 */       out.close();
/* 1221 */     } catch (IOException e) {
/* 1222 */       e.printStackTrace();
/*      */     } 
/*      */   }
/*      */   
/*      */   public static Date trim(Date date) {
/* 1227 */     Calendar calendar = Calendar.getInstance();
/* 1228 */     calendar.setTime(date);
/* 1229 */     calendar.set(14, 0);
/* 1230 */     calendar.set(13, 0);
/* 1231 */     calendar.set(12, 0);
/* 1232 */     calendar.set(11, 0);
/*      */     
/* 1234 */     return calendar.getTime();
/*      */   }
/*      */   
/*      */   public static String[] nombresEstacion(String nombreCompleto) {
/* 1238 */     String[] primera = new String[6];
/* 1239 */     String temp = "";
/* 1240 */     int i = 0;
/* 1241 */     for (int x = 0; x < nombreCompleto.length(); x++) {
/* 1242 */       char letra = nombreCompleto.charAt(x);
/* 1243 */       if (letra == ' ' || letra == '-' || letra == '/') {
/* 1244 */         primera[i] = temp;
/* 1245 */         temp = "";
/* 1246 */         i++;
/*      */       } else {
/* 1248 */         temp = temp.concat(String.valueOf(letra));
/*      */       } 
/*      */     } 
/* 1251 */     if (!temp.isEmpty()) {
/* 1252 */       primera[i] = temp;
/*      */     }
/*      */     
/* 1255 */     return primera;
/*      */   }
/*      */   
/*      */   public static Date getFinalDia(Date date) {
/* 1259 */     Calendar calendar = Calendar.getInstance();
/* 1260 */     calendar.setTime(date);
/* 1261 */     calendar.set(14, 0);
/* 1262 */     calendar.set(11, 23);
/* 1263 */     calendar.set(13, 59);
/* 1264 */     calendar.set(12, 59);
/* 1265 */     return calendar.getTime();
/*      */   }
/*      */   
/*      */   public static Date getInicioDia(Date date) {
/* 1269 */     Calendar calendar = Calendar.getInstance();
/* 1270 */     calendar.setTime(date);
/* 1271 */     calendar.set(14, 0);
/* 1272 */     calendar.set(13, 0);
/* 1273 */     calendar.set(12, 0);
/* 1274 */     calendar.set(11, 0);
/* 1275 */     return calendar.getTime();
/*      */   }
/*      */   
/*      */   public static Date setearFechaMesAnio(Integer año, Integer mes, Integer dia) {
/* 1279 */     Calendar cal = new GregorianCalendar();
/* 1280 */     cal.set(año.intValue(), mes.intValue() - 1, dia.intValue());
/* 1281 */     return cal.getTime();
/*      */   }
/*      */   
/*      */   public static String verificarLetra(String texto) {
/* 1285 */     String nombres = texto;
/* 1286 */     if (texto != null && !texto.isEmpty()) {
/* 1287 */       nombres = texto.toUpperCase();
/* 1288 */       nombres = nombres.replace("á", "á");
/* 1289 */       nombres = nombres.replace("é", "é");
/* 1290 */       nombres = nombres.replace("í", "í");
/* 1291 */       nombres = nombres.replace("ó", "ó");
/* 1292 */       nombres = nombres.replace("ú", "ú");
/* 1293 */       nombres = nombres.replace("Á", "Á");
/* 1294 */       nombres = nombres.replace("É", "É");
/* 1295 */       nombres = nombres.replace("Í", "Í");
/* 1296 */       nombres = nombres.replace("Ó", "Ó");
/* 1297 */       nombres = nombres.replace("Ú", "Ú");
/* 1298 */       nombres = nombres.replace("ñ", "ñ");
/* 1299 */       nombres = nombres.replace("Ñ", "Ñ");
/*      */     } 
/* 1301 */     return nombres;
/*      */   }
/*      */   
/*      */   public static String quitaCaracteresEspeciales(String texto) {
/* 1305 */     if (texto != null && !texto.isEmpty()) {
/* 1306 */       String nombres = texto.toUpperCase();
/* 1307 */       nombres = nombres.replace("Ã", "Á");
/* 1308 */       nombres = nombres.replace("Ã", "É");
/* 1309 */       nombres = nombres.replace("Ã", "Í");
/* 1310 */       nombres = nombres.replace("Ã", "Ó");
/* 1311 */       nombres = nombres.replace("Ã", "Ú");
/* 1312 */       nombres = nombres.replace("Ã", "Ñ");
/* 1313 */       return nombres.toUpperCase();
/*      */     } 
/* 1315 */     return null;
/*      */   }
/*      */ 
/*      */   
/*      */   public static Boolean convertirPdfToImage(String sourceDir, String destinationDir) {
/* 1320 */     Boolean listo = Boolean.valueOf(false);
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */     
/* 1354 */     return listo;
/*      */   }
/*      */   
/*      */   public static Boolean convertirPdfAImagen(String sourceDir) {
/* 1358 */     Boolean listo = Boolean.valueOf(false);
/*      */ 
/*      */     
/*      */     try {
/* 1362 */       PDDocument document = PDDocument.load(new File(sourceDir));
/* 1363 */       PDFRenderer pdfRenderer = new PDFRenderer(document);
/* 1364 */       int pageCounter = 0;
/* 1365 */       for (PDPage page : document.getPages()) {
/*      */ 
/*      */         
/* 1368 */         BufferedImage bim = pdfRenderer.renderImageWithDPI(pageCounter, 96.0F, ImageType.RGB);
/*      */ 
/*      */         
/* 1371 */         ImageIOUtil.writeImage(bim, sourceDir + "-" + pageCounter++ + ".png", 96);
/*      */       } 
/* 1373 */       document.close();
/* 1374 */       listo = Boolean.valueOf(true);
/*      */     }
/* 1376 */     catch (IOException ex) {
/* 1377 */       Logger.getLogger(Utilidades.class.getName()).log(Level.SEVERE, (String)null, ex);
/*      */     } 
/* 1379 */     return listo;
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void comprimirPdf(String src, String dest, String compr) {
/*      */     try {
/* 1471 */       PdfReader reader = new PdfReader(src);
/* 1472 */       PdfStamper stamper = new PdfStamper(reader, new FileOutputStream(dest), '5');
/* 1473 */       stamper.setFullCompression();
/* 1474 */       stamper.close();
/*      */       
/* 1476 */       reader = new PdfReader(src);
/* 1477 */       stamper = new PdfStamper(reader, new FileOutputStream(compr), '1');
/* 1478 */       Document.compress = false;
/* 1479 */       int total = reader.getNumberOfPages() + 1;
/* 1480 */       for (int i = 1; i < total; i++) {
/* 1481 */         reader.setPageContent(i, reader.getPageContent(i));
/*      */       }
/* 1483 */       stamper.close();
/*      */       
/* 1485 */       showFileSize(src);
/* 1486 */       showFileSize(dest);
/* 1487 */       showFileSize(compr);
/* 1488 */     } catch (IOException ex) {
/* 1489 */       Logger.getLogger(Utilidades.class.getName()).log(Level.SEVERE, (String)null, ex);
/* 1490 */     } catch (DocumentException ex) {
/* 1491 */       Logger.getLogger(Utilidades.class.getName()).log(Level.SEVERE, (String)null, (Throwable)ex);
/*      */     } 
/*      */   }
/*      */ 
/*      */   
/*      */   private static void showFileSize(String filename) throws IOException {
/* 1497 */     PdfReader reader = new PdfReader(filename);
/* 1498 */     System.out.print("Size ");
/* 1499 */     System.out.print(filename);
/* 1500 */     System.out.print(": ");
/* 1501 */     System.out.println(reader.getFileLength());
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void main(String[] args) throws Exception {
/* 1509 */     convertirPdfAImagen("/opt/documentosINIAP/EESC-A1A-SEMSC89/3946_3547_Lote_certificada_siembra.pdf");
/*      */   }
/*      */ 
/*      */ 
/*      */ 
/*      */   
/*      */   public static void comprimirPdf2(String src, String dest) {
/*      */     try {
/* 1517 */       PdfReader reader = new PdfReader(new FileInputStream(src));
/* 1518 */       PdfStamper stamper = new PdfStamper(reader, new FileOutputStream(dest));
/* 1519 */       int total = reader.getNumberOfPages() + 1;
/* 1520 */       for (int i = 1; i < total; i++) {
/* 1521 */         reader.setPageContent(i + 1, reader.getPageContent(i + 1));
/*      */       }
/* 1523 */       stamper.setFullCompression();
/* 1524 */       stamper.close();
/* 1525 */     } catch (FileNotFoundException ex) {
/* 1526 */       Logger.getLogger(Utilidades.class.getName()).log(Level.SEVERE, (String)null, ex);
/* 1527 */     } catch (IOException ex) {
/* 1528 */       Logger.getLogger(Utilidades.class.getName()).log(Level.SEVERE, (String)null, ex);
/* 1529 */     } catch (DocumentException ex) {
/* 1530 */       Logger.getLogger(Utilidades.class.getName()).log(Level.SEVERE, (String)null, (Throwable)ex);
/*      */     } 
/*      */   }
/*      */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\General\Utilidades.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */