import java.util.Scanner;
public class lab {

    //problem 1
//    public static void main(String[] args){
//        Scanner input=new Scanner(System.in);
//        System.out.print("Enter cappuccinos amount: ");
//        double cap= input.nextDouble();
//        System.out.print("Enter muffins amount: ");
//        double maf= input.nextDouble();
//        double capPrice=4.5*cap;
//        double mafPrice=3.0*maf;
//        double total=0;
//        total=capPrice+mafPrice+0.08*(capPrice+mafPrice)+5.0;
//        System.out.printf("Total price is: %.2f",total);
//    }

    //problem 2
//    public static void main(String[] args){
//        Scanner input=new Scanner(System.in);
//        System.out.print("Distance: ");
//        double distance= input.nextDouble();
//        double fuel=distance/100*8.5;
//        double cost=fuel*12500;
//        System.out.printf("Fuel needed: %.2f%n", fuel);
//        System.out.printf("Total cost: %,.2f", cost);
//    }

    //problem 3
//    public static void main(String[] args){
//        Scanner input=new Scanner(System.in);
//        System.out.print("enter seconds: ");
//        int seconds= input.nextInt();
//        int second=seconds%60;
//        int hour=seconds/60;
//        int minute=hour%60;
//        hour=hour/60;
//        System.out.print(hour+":"+minute+":"+second);
//    }

    //problem 4
//    public static void main(String[] args){
//        Scanner in=new Scanner(System.in);
//        System.out.print("Age: ");
//        int age= in.nextInt();
//        int price;
//        if(age>=0 && age<=12) {
//            price = 7;
//        } else if (age>=13 && age<=17) {
//            price = 10;
//        } else if (age>=18 && age<=64){
//            price = 15;
//        } else{
//            price = 10;
//        }
//        System.out.println("Ticket Price: "+price);
//    }

    //problem 5
//    public static void main(String[] args){
//        Scanner in=new Scanner(System.in);
//        System.out.print("enter a year ");
//        int year= in.nextInt();
//        if((year%4==0 &&year%100!=0) ||(year%400==0)){
//            System.out.println("leap year");
//        }else{
//            System.out.println("not a leap year");
//        }
//    }

    //problem 6
//    public static void main(String[] args){
//        Scanner in=new Scanner(System.in);
//        System.out.print("weight: ");
//        double kg= in.nextDouble();
//        double price;
//        if (kg<=2){
//            price=5.0;
//        } else if (kg>2 && kg<=10) {
//            price = 10.0;
//        }else{
//            price=10.0+(2*(kg-10));
//        }
//        System.out.print("shipping cost: "+price);
//    }

    //problem 7
//    public static void main(String[] args){
//        Scanner in=new Scanner(System.in);
//        int cons=1234;
//        int attempts=0;
//        System.out.println("Enter PIN: ");
//        while (attempts<3){
//            int pin=in.nextInt();
//            if (pin==cons){
//                System.out.print("Access granted");
//            }else{
//                System.out.println("Try again");
//                attempts++;
//            }
//        }
//        System.out.println("Account Locked");
//    }
    //problem 8
//    public static void main(String[] args){
//        double pop=100000;
//        int years=0;
//
//        while (pop<200000){
//            pop=pop+pop*0.05;
//            years++;
//        }
//        System.out.println("It will take "+years+" years to double");
//    }
    //problem 9
//    public static void main(String[] args){
//        int n=50;
//        for (int i = 1; i <=n; i++) {
//            if (i%3==0){
//                System.out.println("Fizz");
//            } else if (i%5==0) {
//                System.out.println("Buzz");
//            }else if (i%3==0 && i%5==0){
//                System.out.println("FizzBuzz");
//            }else{
//                System.out.println(i);
//            }
//        }
//    }

    //problem 10
//    public static void main(String[] args){
//        Scanner in=new Scanner(System.in);
//        double deposit=1000;
//        System.out.println("Enter years: ");
//        int years= in.nextInt();
//        double New=0;
//        for (int i = 1; i <=years ; i++) {
//            New=deposit+(deposit*0.05);
//            System.out.println("Year "+i+" "+New);
//            deposit=New;
//        }
//    }
}