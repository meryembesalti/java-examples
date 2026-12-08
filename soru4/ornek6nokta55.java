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
public class ornek6nokta55 {

    /**
     * @param args the command line arguments
     */
     public static long faktoriyel(int k){
      if(k<=1){
          return 1;   
     }
      else{
          return k*faktoriyel(k-1);
      }
     }
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       System.out.println("sayi giriniz");
       int k= input.nextInt();
       long sonuc =faktoriyel(k);
       System.out.println(sonuc);
      
       
       
         
                  
                  }
          
       }
       
    
    

