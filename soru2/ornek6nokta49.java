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
public class ornek6nokta49 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
      System.out.println("bir sayı giriniz");
      int n = input.nextInt();
      int sum= 0;
      
      if(100<=n && n<=999){
          while(0<n){
             int k=n%10;
             sum= sum +k;
             n=n/10;
          }
          
      }
      int ort =sum/3;
      System.out.println(ort);
    }
    
}
