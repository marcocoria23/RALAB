/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Funciones;

/**
 *
 * @author ANTONIO.CORIA
 */
public class V3_Conver {
    
   
    
        public static String No_identificado_number(String Aux){
           
            if (Aux.toUpperCase().trim().equals("NO IDENTIFICADO") ||
               Aux.toUpperCase().trim().equals("NO IDENTIFICADOS")) {
                return "-1";
            }
            return Aux;
            
        }
        

    
    
}
