
public class Deluxe extends Pizza {
    int  bag = 30;
    Deluxe(boolean veg) {
        super(veg);

        if (isVeg()) {
            price = 420;
        } else {
            price = 499;
        }

        extraCheese = 150;
        extraToppings= 150;

        addExtraCheese();
        addExtraToppings();
    }
    public void getBag(){
        this.price += bag;
    }
    public void getPizzaDPrice(){
        System.out.println("Total Bill :"+this.price);
    }
}

