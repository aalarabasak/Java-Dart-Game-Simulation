/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import java.util.*;
/**
 *
 * @author alara
 */
public class Dart {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the number of darts to be thrown: ");
        int numofdarts = input.nextInt();
        
        
        int counta = 0;
        int countb = 0;
        int countc = 0;
        int countd = 0;        
        int counte = 0;
        int countf = 0;
        int countundecided = 0;
       
        for(int i = 1; i <= numofdarts; i++){
            
            int decider_x = (int)(Math.random()*10);
            double x = 0;
            double y = 0;
                        
            if(decider_x == 0)
            {
                x = -1;
            }
            else if(decider_x > 0 && decider_x < 5)
            {
                int randomnum = (int)(Math.random()*10);
                double randomdnum = (double) randomnum/10;
                x = randomdnum * (-1);  
            }
            else if(decider_x == 5)
            {
                x = 1;
            }
            else if(decider_x > 5 && decider_x < 10)
            {
                int randomnum = (int)(Math.random()*10);
                double randomdnum = (double) randomnum/10;
                x = randomdnum * (1);  
            }
            
            int decider_y = (int)(Math.random()*10);
            
                        
            if(decider_y == 0)
            {
                y = -1;
            }
            else if(decider_y > 0 && decider_y < 5)
            {
                int randomnum = (int)(Math.random()*10);
                double randomdnum = (double) randomnum/10;
                y = randomdnum * (-1);  
            }
            else if(decider_y == 5)
            {
                y = 1;
            }
            else if(decider_y > 5 && decider_y < 10)
            {
                int randomnum = (int)(Math.random()*10);
                double randomdnum = (double) randomnum/10;
                y = randomdnum * (1);  
            }   
                
            System.out.println("Dart " + i + ": ");
            System.out.println("Coordinates: " + "(" + x + "," + y + ")");
            if( x == 0){
                countundecided++;
                System.out.println("Undecided ");
                
                
            }
            else if( y == 0){
                countundecided++;
                System.out.println("Undecided ");
                
                
            }
            else if(x==y || x+y ==1){
                countundecided++;
                System.out.println("Undecided ");
                
                
            }
            else if(x>0 && y<0){
                countf++;
                System.out.println("Region: F ");
            }
            else if(x<0 && y>0){
                countc++;
                System.out.println("Region: C ");
            }
            else if(x>0 && y>0 && x+y<1){
                counta++;
                System.out.println("Region: A ");
            }
            else if(x>0 && y>0 && x+y>1){
                countb++;
                System.out.println("Region: B ");
            }
            else if(x<0 && y<0 && x<y){
                countd++;
                System.out.println("Region: D ");
            }
            else if(x<0 && y<0 && x>y){
                counte++;
                System.out.println("Region: E ");
            }
            
            
            
            
                
                
            
        }
        
        System.out.println("Region statistics: ");
        double statistica = ((double)counta / (double)numofdarts) * 100;
        System.out.println("A: " + counta + " dart" + "(" + statistica + "%)" );
        
        double statisticb = ((double)countb / (double)numofdarts) * 100;
        System.out.println("B: " + countb + " dart" + "(" + statisticb + "%)" );
        
        double statisticc = ((double)countc / (double)numofdarts) * 100;
        System.out.println("C: " + countc + " dart" + "(" + statisticc + "%)" );
        
        double statisticd = ((double)countd / (double)numofdarts) * 100;
        System.out.println("D: " + countd + " dart" + "(" + statisticd + "%)" );
        
        double statistice = ((double)counte / (double)numofdarts) * 100;
        System.out.println("E: " + counte + " dart" + "(" + statistice + "%)" );
        
        double statisticf = ((double)countf / (double)numofdarts) * 100;
        System.out.println("A: " + countf + " dart" + "(" + statisticf + "%)" );
        
        double statisticundecided = ((double)countundecided / (double)numofdarts) * 100;
        System.out.println("Undecided: " + countundecided + " dart" + "(" + statisticundecided + "%)" );
    }
    
}
