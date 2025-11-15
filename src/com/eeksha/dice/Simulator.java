package com.eeksha.dice;

import java.util.Random;
import java.util.Scanner;
import java.util.InputMismatchException;
public class Simulator {
    public static void main(String[] args){
        Scanner scanner=new Scanner(System.in);
        System.out.println("Please Enter your name:");
        String name=scanner.nextLine();
        System.out.println("Hello "+name);

        boolean rolled=false;
        do{
            try{
                System.out.println("How many dice would you like to role");
                int numberOfDice=scanner.nextInt();
                rolled=true;
                System.out.println("About to roll: "+ numberOfDice+"  times");
                Random rand=new Random();
                for(int i=0; i<numberOfDice;i++){
                    int rolledNumber =rand.nextInt(6)+1;
                    System.out.println(display((rolledNumber)));
                }
            }catch(InputMismatchException e){
                System.out.println("That is not a valid Number");
                scanner.next();
            }
        }while(!rolled);



    }

    static String display(int value){
        switch(value){
            case 1: return "---------\n|       |\n|   o   |\n|       |\n---------";
            case 2: return "---------\n| o     |\n|       |\n|     o |\n---------";
            case 3: return "---------\n| o     |\n|   o   |\n|     o |\n---------";
            case 4: return "---------\n| o   o |\n|       |\n| o   o |\n---------";
            case 5: return "---------\n| o   o |\n|   o   |\n| o   o |\n---------";
            case 6: return "---------\n| o   o |\n| o   o |\n| o   o |\n---------";
            default: return "Not a valid value";
        }
    }
}
