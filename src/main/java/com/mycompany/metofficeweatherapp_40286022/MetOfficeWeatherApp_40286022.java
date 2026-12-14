/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.metofficeweatherapp_40286022;

/**
 *
 * @author 40286022
 */
import java.util.Scanner;

public class MetOfficeWeatherApp_40286022 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in); //enables user input
        
        String MONTHS[]={"Jan","Feb","Mar","Apr","May","Jun", "Jul", "Aug","Sep","Oct","Nov","Dec"};
        
        //2 additional arrays to store temperatures for the years 2025 and 2026.
        int tempYear2025[]=new int[12]; // <--- stores the number of values inside the brackets
        int tempYear2026[]=new int[12];
        
        System.out.println("--Welcome to the Met Office - Weather App--");
        
        //processing user input via a for-loop.
        for (int i=0;i<MONTHS.length;i++){
            System.out.println("Enter the average temperature in London for "+MONTHS[i]);
            //user enters temperatures recorded in 2025
            System.out.println("2025:");
            tempYear2025[i]=s.nextInt();
            s.nextLine(); //consumes leftover newline from s.nextInt();
            //user enters temperatures recorded in 2026
            System.out.println("2026:");
            tempYear2026[i]=s.nextInt();
            s.nextLine();
            System.out.println("---------------------------------");//divider
        } //end
        
        //creates a table displaying user input results.
        System.out.println("Average temperatures in London:");
        System.out.println("Month \t 2025 \t 2026");
        for (int i=0;i<MONTHS.length;i++){
            System.out.println("---------------------------------");
            System.out.println(MONTHS[i]+"\t"+tempYear2025[i]+"\t"+tempYear2026[i]);
        }
        
        /*
        This part of the code will calculate the average temperatures for each year.
        Average is calculated by adding all the temps and dividing them by the
        number of values there are.
        Performed using a for-loop.
        */
        float sumYear2025=0.0f; //float is used to calculate decimals
        float sumYear2026=0.0f;
        
        for(int i=0;i<MONTHS.length;i++){
            sumYear2025=sumYear2025+tempYear2025[i];
            sumYear2026=sumYear2026+tempYear2026[i];
        }
        
        System.out.println("Average temperature for 2025 is: "+(sumYear2025/12));
        System.out.println("Average temperature for 2026 is: "+(sumYear2026/12));
        
        /*
        This part of the code will *compare* the average temperatures for 2025 and 2026.
        If they match, return true -- else, return false.
        Performed using a for-loop.
        */
        for(int i=0;i<MONTHS.length;i++){
            
            if(tempYear2025[i]==tempYear2026[i]){
                System.out.println("True");
            } else {
                System.out.println("False");
            }  
        }
        
        /*
        This part of the code will search and display an average temperature for
        a particular month.
        */
        System.out.println("Enter a month you would like to display the average temperature for: ");
        String searchMonth = s.nextLine();
        for(int i=0;i<MONTHS.length;i++){
            
            if(MONTHS[i].equalsIgnoreCase(searchMonth)){
                System.out.println("Average temperature for "+searchMonth+" in 2025 is: "+tempYear2025[i]);
                System.out.println("Average temperature for "+searchMonth+" in 2025 is: "+tempYear2025[i]);
            }  
        }
        
        /*
        This part of the code is going to sort out the temperatures for 2025 in ascending order.
        Bubble sort is used to do this.
        */
        //Bubble Sort begins here
        for(int i=0;i<MONTHS.length;i++){
            for(int j=0;j<MONTHS.length-i-1;j++){
                
                //swapping the two values using a temporary variable "temp".
                if(tempYear2025[j]<tempYear2025[j+1]){ //change to descending
                    int temp=tempYear2025[j];
                    tempYear2025[j]=tempYear2025[j+1];
                    tempYear2025[j+1]=temp;
                }
            }
        }
        System.out.println("Temperature for 2025 in ascending order: ");
        for(int i=0;i<MONTHS.length;i++){
            System.out.println(tempYear2025[i]);
        }
    }
}