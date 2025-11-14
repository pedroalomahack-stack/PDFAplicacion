/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pdfaplicacion;
import pdf.PDF;
/**
 *
 * @author Whiteraven
 */
public class PDFAplicacion {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        String ruta="archivo.pdf";
        
        PDF p=new PDF();
        
        p.generarPDF(ruta);
    }
    
}
