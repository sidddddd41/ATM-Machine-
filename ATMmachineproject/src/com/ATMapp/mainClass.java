package com.ATMapp;

import java.util.Scanner;

public class mainClass {

    public static void main(String[] args){
        AtmOperationInterf op=new AtmOperationImpl();
       int atmnumber = 12345;
       int atmpin = 123;
       Scanner in = new Scanner(System.in);
        System.out.println("Welcome to ATM machine !");
        System.out.println("Enter the atm number : ");
        int atmNumber=in.nextInt();
        System.out.println("enter the pin : ");
        int pin=in.nextInt();

        if((atmnumber==atmNumber)&&(atmpin==pin)){
            while(true){
                System.out.println("1.view Available balance\n2.withdraw Amount\n3.Deposit Amount\n4.view Ministatement\n5.Exit");
                System.out.println("enter the Choice");
                int ch=in.nextInt();
                if(ch==1){
                    op.viewBalance();

                }
                else if(ch==2){
                    System.out.println("enter withdrawn Amount");
                    double withdrawAmount=in.nextDouble();
                    op.withdrawAmount(withdrawAmount);

                }
                else if(ch==3){
                    System.out.println("enter how much amount to deposit :");
                    double depositAmount=in.nextDouble();
                    op.depositAmount(depositAmount);

                }
                else if(ch==4){
                    op.viewMiniStatement();

                }
                else if(ch==5){
                    System.out.println("collect your Atm card\n Thank you for choosing Atm machine");
                    //System.exit(status:0);
                }
                else{
                    System.out.println("please enter the correct choice");
                }
            }

        }
        else{
            System.out.println("incorrect atm number and pin");

            //System.exit(status:0);
        }

    }
}
