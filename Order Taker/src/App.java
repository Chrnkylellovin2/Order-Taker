import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        
        Scanner input = new Scanner(System.in);
        String Outro = "";


    System.out.println("----------Welcome---------");
    System.out.println("----Tapsilugan ni Kyle----");
    System.out.println("-----TYPE YES TO ORDER----");
    System.out.println("----TYPE ANY TO CANCEL----");
      String intro = input.nextLine();
        
        if (intro.equalsIgnoreCase("yes")){
        
                 do{
                    System.out.println("[1] Dine in");
                    System.out.println("[2] Take Out");
                      int dt = input.nextInt();

                    System.out.println("[1] Tapsilog..............Php 55.00");
                    System.out.println("[2] Porksilog...........Php 50.00");
                    System.out.println("[3] Chicksilog........Php 45.00");
                    System.out.println("What is your Order?");
                      int order = input.nextInt();

                    System.out.println("How Many?");
                      int quantity1 = input.nextInt();

                    System.out.println("=Add Ons=");
                    System.out.println("[1] Coke................Php 15.75");
                    System.out.println("[2] Iced tea............Php 20.50");
                    System.out.println("[3] Extra Rice..........Php 15.00");
                    System.out.println("What is your other Order");
                      int otherOrder = input.nextInt();

                    System.out.println("How Many?");
                      int quantity2 = input.nextInt();

        String DT = "";              
        String food = "";
        double price1 = 0;
        double price2 = 0;

        String ao = "";
                    switch (dt) {
                        case 1:
                            DT = "Dine In";
                            break;
                        case 2:
                            DT = "Take Out";
                            break;

                        default:
                            DT = "Invalid Input";
                            break;
                    }

                    switch (order) {
                        case 1:
                            food = "Tapsilog";
                            price1 = 55.00;
                            break;
                        
                        case 2:
                            food = "Porksilog";
                            price1 = 50.00;
                            break;

                        case 3:
                            food = "Chicksilog";
                            price1 = 45.00;
 
                        default:
                            food = "Invalid Order";
                            break;
                    }

                    switch (otherOrder) {
                        case 1:
                            ao = "Coke";
                            price2 = 15.75;
                            break;

                        case 2:
                            ao = "Iced Tea";
                            price2 = 20.50;
                            break;

                        case 3:
                            ao = "Extra Rice";
                            price2 = 15.00;
                            break;

                        default:
                            ao = "Invalid Order";
                            break;
                    }

        double Total = (price1 * quantity1) + (price2 * quantity2);

        System.out.println(DT);

        System.out.println(food + "  " + price1);
        System.out.println("Quantity:" + " " + quantity1);

        System.out.println("---------------------------");

        System.out.println(ao + " " + price2 );
        System.out.println("Quantity:" + " " + quantity2);

        System.out.println("Total Amount is:" + " " + Total);

        System.out.println("---------------------------");
        
        System.out.println("Thank You");
        System.out.println("ENJOY YOUR MEAL");

        System.out.println("---------------------------");

        System.out.println("Enter Yes to Order Again :");
        System.out.println("Enter any to exit:");

        input.nextLine();
           Outro = input.nextLine();


                 } while (Outro.equalsIgnoreCase("yes"));

                 System.out.println("---Thankyou for Coming---");
            
        }else {
            System.out.println("---Thankyou for Coming---");
        }

    }
}
