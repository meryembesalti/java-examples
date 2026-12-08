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
public class sayfa241ornek40 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("bir sayi giriniz");
        int n = input.nextInt();
        for(int i=1;i<=n;i++){
            
            
            
           for(int j=1;j<=n-i;j++){
                System.out.print(" ");
                
            }
           for(int k=1;k<=2*i-1;k++){
            System.out.print("*");
            
        }
           System.out.println();
           
            
            
            
        }
    }
    
}
