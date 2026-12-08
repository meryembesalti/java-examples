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
public class ornek6nokta50 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       int sayi =(int) (Math.random()*100);
               
       System.out.println("bir sayı giriniz");
       int n = input.nextInt();
       int tahmin = 0;
      
       while(sayi!=n){
       
       
         if(n>sayi){
        System.out.println("daha kucuk bir sayi giriniz");
    }
       else if(n<sayi){
        System.out.println("daha buyuk bir sayi giriniz");
    }
      tahmin++; 
      n = input.nextInt();
    }
        System.out.println("tebrikler dogru bildiniz");
        System.out.println("tahmin sayisi= "+ tahmin);
       
    }
    
}
