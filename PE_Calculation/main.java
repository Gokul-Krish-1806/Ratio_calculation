package PE_Calculation;

import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        try (Scanner sc = new Scanner(System.in)) {

            PE1 p = new PE1();

            double o = 0; 
            double i = 0; 

            while (true) {

                System.out.println("1.Calculate PE");
                System.out.println("2.Display All");
                System.out.println("3.PE Cheat Sheet");
                System.out.println("Enter your option : ");

                int a = sc.nextInt();

                switch (a) {

                    case 1:
                        System.out.println("CalculationPE");

                        System.out.println("Enter your stock_currentprice:");
                        o = sc.nextDouble();

                        System.out.println("Enter the EPS value:");
                        i = sc.nextDouble();

                        double x = p.calculatePE(o, i);
                        System.out.println("CalculationPE : " + x);
                        break;

                    case 2:
                        System.out.println("Stock Price: " + p.stock_currentprice(o));
                        System.out.println("EPS: " + p.eps(i));
                        System.out.println("PE Ratio: " + p.calculatePE(o, i));
                        break; 
                    case 3:
                        if(p.calculatePE(o, i)>25){
                            System.out.println("Bulid cash");
                        }else if (p.calculatePE(o, i) >= 20 || p.calculatePE(o, i)<=15) {
                             System.out.println("Regular SIP only");
                        }else if (p.calculatePE(o, i)<15 || p.calculatePE(o, i)<=20) {
                            System.out.println("+25-50% SIP");
                        }else if (p.calculatePE(o, i) >=12 || p.calculatePE(o, i)<=15) {
                            System.out.println("2x-3x SIP");
                        }else if (p.calculatePE(o, i)<=12) {
                            System.out.println("Deploy Maximun");
                        }
                    default:
                        System.out.println("Invalid option");
                        break;
                }
            }
        }
    }
}