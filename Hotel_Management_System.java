import java.util.Scanner;

public class HotelManagement {
    static double teaBill = 0, pizzaBill = 0, paneerBill = 0, coffeeBill = 0, totalBill = 0;


    static void tea(int order) 
    {
        teaBill += order * 10.0; 
        
    }
    
    static void pizza(int order) 
    { 
        pizzaBill += order * 599.0; 
        
    }
    
    static void paneer(int order) 
    {
        paneerBill += order * 250.0; 
        
    }
    
    static void coffee(int order) 
    {
        coffeeBill += order * 50.0; 
        
    }

    static void displayBill()
    {
        totalBill = teaBill + pizzaBill + paneerBill + coffeeBill;
        System.out.println("\n Tea Amount : ₹" + teaBill);
        System.out.println(" Pizza Amount : ₹" + pizzaBill);
        System.out.println(" Paneer Amount : ₹" + paneerBill);
        System.out.println(" Coffee Amount : ₹" + coffeeBill);
        System.out.println("\n Total Bill : ₹" + totalBill);
    }

    static void inputBill(Scanner sc) 
    {
        System.out.print("\n Enter Amount ₹" + totalBill + " : ");
        double enterBill = sc.nextDouble();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("\t\t ! ---- Welcome --- ! \n");
        System.out.println("\t Menu.");
        System.out.println("\t   1. Tea");
        System.out.println("\t   2. Pizza");
        System.out.println("\t   3. Paneer");
        System.out.println("\t   4. Coffee");
        System.out.println("\t   0. Exit");

        while (true) 
        {
            System.out.print("\n Select the code to order item : ");
            int choiceCode = sc.nextInt();

            if (choiceCode == 1)
            {
                System.out.print(" i. Tea.. ---- ₹10.\n Enter Number of Tea order : ");
                int noOrder = sc.nextInt();
                tea(noOrder);
            } 
            
            else if (choiceCode == 2)
            {
                System.out.print(" ii. Pizza ... ----- ₹599.\n Enter Number of Pizza order : ");
                int noOrder = sc.nextInt();
                pizza(noOrder);
            } 
            
            else if (choiceCode == 3) 
            {
                System.out.print(" iii. Paneer ... ----- ₹250.\n Enter Number of Paneer order : ");
                int noOrder = sc.nextInt();
                paneer(noOrder);
            }
            
            else if (choiceCode == 4) 
            {
                System.out.print(" iv. Coffee ... ----- ₹50.\n Enter Number of Coffee order : ");
                int noOrder = sc.nextInt();
                coffee(noOrder);
            } 
            
            else if (choiceCode == 0) 
            {
                System.out.println("\n Thank You !");
                break;
            } 
            
            else 
            {
                System.out.println(" Plz select a valid code.");
            }
        }

        displayBill();
        inputBill(sc);
        sc.close();
    }
}
