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
public class ornek6nokta46 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int sayac=0;
        for(int i=1;i<=9;i++){
            for(int j=0;j<=9;j++){
                for(int k=0;k<=9;k++){
                    for(int a=0;a<=9;a++){
                    if(i+j==k+a){
                       int sayi;
                             sayi  =(1000*i) + (100*j) + (10*k) +(a);
                             System.out.println(sayi);
                             sayac++;
                    }
                    
                }
                        
                }
            }
        }
        System.out.println(sayac +" tane sayi vardir");
        
    }
    
}
