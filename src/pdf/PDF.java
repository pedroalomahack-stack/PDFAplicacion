/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pdf;
import org.apache.pdfbox.pdmodel.*;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
/**
 *
 * @author Whiteraven
 */
public class PDF {
    
    public void generarPDF(String archivo){
    
        PDDocument document=new PDDocument();
        PDPage page=new PDPage();
        
        document.addPage(page);
        
        
        try {
            PDPageContentStream cs=new PDPageContentStream(document, page);
            cs.setFont(PDType1Font.HELVETICA_OBLIQUE, 20);
            cs.beginText();
            cs.newLineAtOffset(200, 600);
            cs.showText("Santofimio");
            cs.endText();
            cs.close();
            
            document.save(archivo);
            System.out.println("Documento generado.");
            
        } catch (Exception e) {
            
            System.out.println("Errores: "+e);
        }
        
        
    }
    
}
