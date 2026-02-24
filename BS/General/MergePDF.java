/*     */ package BS.General;
/*     */ 
/*     */ import com.lowagie.text.Document;
/*     */ import com.lowagie.text.DocumentException;
/*     */ import com.lowagie.text.Element;
/*     */ import com.lowagie.text.Image;
/*     */ import com.lowagie.text.Rectangle;
/*     */ import com.lowagie.text.pdf.BaseFont;
/*     */ import com.lowagie.text.pdf.PdfContentByte;
/*     */ import com.lowagie.text.pdf.PdfImportedPage;
/*     */ import com.lowagie.text.pdf.PdfReader;
/*     */ import com.lowagie.text.pdf.PdfStamper;
/*     */ import com.lowagie.text.pdf.PdfTemplate;
/*     */ import com.lowagie.text.pdf.PdfWriter;
/*     */ import java.io.FileOutputStream;
/*     */ import java.io.IOException;
/*     */ import java.io.InputStream;
/*     */ import java.io.OutputStream;
/*     */ import java.util.ArrayList;
/*     */ import java.util.Iterator;
/*     */ import java.util.List;
/*     */ import java.util.logging.Level;
/*     */ import java.util.logging.Logger;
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
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ 
/*     */ public class MergePDF
/*     */ {
/*     */   public static void main(String[] args) {
/*  50 */     String nombreSinExt = Utilidades.obtenerNombreSinExt("/opt/documentosINIAP/EESC-A8-SEMSC184/31_2.xlsx");
/*  51 */     String ext = Utilidades.obtenerExt("/opt/documentosINIAP/EESC-A8-SEMSC184/31_2.xlsx");
/*     */   }
/*     */ 
/*     */ 
/*     */ 
/*     */   
/*     */   public static void concatPDFs(List<InputStream> streamOfPDFFiles, OutputStream outputStream, boolean paginate) {
/*  58 */     Document document = new Document();
/*     */     try {
/*  60 */       List<InputStream> pdfs = streamOfPDFFiles;
/*  61 */       List<PdfReader> readers = new ArrayList<>();
/*  62 */       int totalPages = 0;
/*  63 */       Iterator<InputStream> iteratorPDFs = pdfs.iterator();
/*     */       
/*  65 */       while (iteratorPDFs.hasNext()) {
/*  66 */         InputStream pdf = iteratorPDFs.next();
/*  67 */         PdfReader pdfReader = new PdfReader(pdf);
/*  68 */         readers.add(pdfReader);
/*  69 */         totalPages += pdfReader.getNumberOfPages();
/*     */       } 
/*     */       
/*  72 */       PdfWriter writer = PdfWriter.getInstance(document, outputStream);
/*     */       
/*  74 */       document.open();
/*  75 */       PdfContentByte cb = writer.getDirectContent();
/*     */ 
/*     */       
/*  78 */       int currentPageNumber = 0;
/*  79 */       int pageOfCurrentReaderPDF = 0;
/*  80 */       Iterator<PdfReader> iteratorPDFReader = readers.iterator();
/*     */       
/*  82 */       while (iteratorPDFReader.hasNext()) {
/*  83 */         PdfReader pdfReader = iteratorPDFReader.next();
/*     */         
/*  85 */         while (pageOfCurrentReaderPDF < pdfReader.getNumberOfPages()) {
/*     */           
/*  87 */           Rectangle rectangle = pdfReader.getPageSizeWithRotation(1);
/*  88 */           document.setPageSize(rectangle);
/*  89 */           document.newPage();
/*     */           
/*  91 */           pageOfCurrentReaderPDF++;
/*  92 */           currentPageNumber++;
/*  93 */           PdfImportedPage page = writer.getImportedPage(pdfReader, pageOfCurrentReaderPDF);
/*     */           
/*  95 */           switch (rectangle.getRotation()) {
/*     */             case 0:
/*  97 */               cb.addTemplate((PdfTemplate)page, 1.0F, 0.0F, 0.0F, 1.0F, 0.0F, 0.0F);
/*     */               break;
/*     */             case 90:
/* 100 */               cb.addTemplate((PdfTemplate)page, 0.0F, -1.0F, 1.0F, 0.0F, 0.0F, pdfReader
/* 101 */                   .getPageSizeWithRotation(1).getHeight());
/*     */               break;
/*     */             case 180:
/* 104 */               cb.addTemplate((PdfTemplate)page, -1.0F, 0.0F, 0.0F, -1.0F, 0.0F, 0.0F);
/*     */               break;
/*     */             case 270:
/* 107 */               cb.addTemplate((PdfTemplate)page, 0.0F, 1.0F, -1.0F, 0.0F, pdfReader
/* 108 */                   .getPageSizeWithRotation(1).getWidth(), 0.0F);
/*     */               break;
/*     */           } 
/*     */ 
/*     */           
/* 113 */           if (paginate) {
/* 114 */             cb.beginText();
/* 115 */             cb.getPdfDocument().getPageSize();
/* 116 */             cb.endText();
/*     */           } 
/*     */         } 
/* 119 */         pageOfCurrentReaderPDF = 0;
/*     */       } 
/* 121 */       outputStream.flush();
/* 122 */       document.close();
/* 123 */       outputStream.close();
/* 124 */     } catch (Exception e) {
/* 125 */       e.printStackTrace();
/*     */     } finally {
/* 127 */       if (document.isOpen())
/* 128 */         document.close(); 
/*     */       try {
/* 130 */         if (outputStream != null)
/* 131 */           outputStream.close(); 
/* 132 */       } catch (IOException ioe) {
/* 133 */         ioe.printStackTrace();
/*     */       } 
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void escribir(String nombre, String nombreModificado, String texto) {
/*     */     try {
/* 140 */       PdfReader reader = new PdfReader(nombre);
/* 141 */       PdfStamper stamper = new PdfStamper(reader, new FileOutputStream(nombreModificado));
/*     */       
/* 143 */       BaseFont bf = BaseFont.createFont("Helvetica", "Cp1252", false);
/*     */ 
/*     */ 
/*     */       
/* 147 */       for (int i = 1; i <= reader.getNumberOfPages(); i++) {
/*     */ 
/*     */ 
/*     */         
/* 151 */         PdfContentByte over = stamper.getOverContent(i);
/*     */ 
/*     */         
/* 154 */         over.beginText();
/* 155 */         over.setFontAndSize(bf, 10.0F);
/*     */         
/* 157 */         over.setTextMatrix(15.0F, 825.0F);
/*     */         
/* 159 */         over.showText(texto);
/* 160 */         over.endText();
/*     */ 
/*     */         
/* 163 */         over.setRGBColorStroke(255, 0, 0);
/*     */ 
/*     */         
/* 166 */         over.stroke();
/*     */       } 
/*     */       
/* 169 */       stamper.close();
/* 170 */     } catch (IOException ex) {
/* 171 */       Logger.getLogger(MergePDF.class.getName()).log(Level.SEVERE, (String)null, ex);
/* 172 */     } catch (DocumentException ex) {
/* 173 */       Logger.getLogger(MergePDF.class.getName()).log(Level.SEVERE, (String)null, (Throwable)ex);
/*     */     } 
/*     */   }
/*     */   
/*     */   public static void convertirImageToPDF(String nombreArchivo, String nombreSinext) {
/* 178 */     Document document = new Document();
/* 179 */     String input = nombreArchivo;
/* 180 */     String output = nombreSinext + ".pdf";
/*     */     try {
/* 182 */       FileOutputStream fos = new FileOutputStream(output);
/* 183 */       PdfWriter writer = PdfWriter.getInstance(document, fos);
/* 184 */       writer.open();
/* 185 */       document.open();
/* 186 */       document.add((Element)Image.getInstance(input));
/* 187 */       document.close();
/* 188 */       writer.close();
/*     */     }
/* 190 */     catch (Exception e) {
/* 191 */       e.printStackTrace();
/*     */     } 
/*     */   }
/*     */ }


/* Location:              C:\Users\casis\OneDrive\Documents\INIAP\Producción\INIAP\INIAP-ejb.jar!\BS\General\MergePDF.class
 * Java compiler version: 7 (51.0)
 * JD-Core Version:       1.1.3
 */