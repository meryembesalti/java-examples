/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package github;

/**
 *
 * @author MERYEM
 */
import java.util.Scanner;
import java.util.Random;
public class sayfa241ornek38 {

    /**
     * @param args the command line arguments
     */
    public static final String kirmizi ="\u001B[31m";
    public static final String beyaz="\u001B[37m";
    public static final String sifirla="\u001B[0m";
    public static void main(String[] args) {
        Random rastgele =new Random();
       Scanner input = new Scanner(System.in);
       
       
       while(true){
           int n = rastgele.nextInt(100);
           if(n%2==0){
               
               System.out.println(kirmizi + n +" bir cift sayidir" + sifirla);
               
           }
           else {
               System.out.println(beyaz + n + " bir tek sayidir" + sifirla);
               
           }
           
          
           String giris= input.nextLine();
           if(!giris.isEmpty()){
               break;
           }
                   
           
       }
    }
    
}
