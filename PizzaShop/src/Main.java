import java.util.Scanner;
public class Main{
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        boolean get = true;

        while(true) {
            System.out.println("Veg or No Veg:");
            String input = sc.nextLine();

            if (input.equals("Veg") || input.equals("veg")){
                get = true;
                break;
            }
            else if(input.equals("No Veg") || input.equals("no veg")) {
                get = false;
                break;
            }
            else{
                System.out.println("Invalid");
            }
        }

        System.out.println("Enter Pizza Size (Base / Deluxe)");
        String size = sc.nextLine();

        if(size.equals("base") || size.equals("Base")) {
            Pizza base = new Pizza(get);

            System.out.println("Enter :\n1.ADD EXTRA CHEESE\n2.ADD TOPPINGS\n3.BOTH(CHEESE & TOPPING)\n4.BAG\n5.CONFIRM ORDER");
            int getuser = sc.nextInt();

            if(getuser == 1){
                base.addExtraCheese();
                System.out.println("Wants Topping (1) or Bag (2) :");
                int getAgainUser = sc.nextInt();
                if(getAgainUser == 1){
                    base.addExtraToppings();
                }
                if(getAgainUser == 2){
                    base.getbag();
                }

                System.out.println("Base Prize : ");
            }
            else if(getuser == 2){
                base.addExtraToppings();
                System.out.println("Wants Cheese (1) or Bag (2) :");
                int getAgainUser = sc.nextInt();
                if(getAgainUser == 1){
                    base.addExtraCheese();
                }
                if(getAgainUser == 2){
                    base.getbag();
                }

                base.getPizzaPrice();
            }
            else if(getuser == 3){
                base.addExtraCheese();
                base.addExtraToppings();
                System.out.println("Wants Bag (1) :");
                int getAgainUser = sc.nextInt();
                if(getAgainUser == 1){
                    base.getbag();
                }

                base.getPizzaPrice();
            }
            else if(getuser == 4 ){
                base.getbag();
                System.out.println("Wants Topping (1) or Cheese (2) :");
                int getAgainUser = sc.nextInt();
                if(getAgainUser == 1){
                    base.addExtraToppings();
                }
                if(getAgainUser == 2){
                    base.addExtraCheese();
                }
                base.getPizzaPrice();
            }
            else if(getuser == 5){
                base.getPizzaPrice();
            }
            else{
                System.out.println("Invalid");
            }
        }

        else if(size.equals("Deluxe") || size.equals("deluxe")){
            Deluxe dex = new Deluxe(get);
            System.out.println("Enter:\n1.BAG\n2.CONFIRM ORDER");
            int getUser = sc.nextInt();
            if(getUser == 1){
                dex.getBag();
                dex.getPizzaDPrice();
            }
            else{
                dex.getPizzaDPrice();
            }
        }
        else{
            System.out.println("Currently Not Available");
        }

    }
}