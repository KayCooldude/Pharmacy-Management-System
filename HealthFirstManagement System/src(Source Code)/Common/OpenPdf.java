/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Common;

import dao.HealthFirstUtils;
import java.io.File;
import javax.swing.JOptionPane;

/**
 *
 * @author ME
 */
public class OpenPdf {
    public static void openById(String id){
      try{
       if((new File(HealthFirstUtils.billPath+id+".pdf")).exists()){
           Process p = Runtime.getRuntime().exec("rund1132 url.dll,FileProtocolHandler"+HealthFirstUtils.billPath+""+id+".pdf");
      }else{
        JOptionPane.showMessageDialog(null,"File does not exist");
       }
      }
      catch(Exception e){
       JOptionPane.showMessageDialog(null,e);
      }
    }
    
}
