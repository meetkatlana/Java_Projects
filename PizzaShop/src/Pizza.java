public class Pizza {
    protected int price;
    protected boolean veg;

    protected int extraCheese = 100;
    protected int extraToppings = 100;
    private int bag = 20;

    Pizza(boolean veg) {
        this.veg = veg;
        if (this.veg) {
            price = 299;
        } else {
            price = 399;
        }
    }

    public boolean isVeg() {
        return veg;
    }


    public void addExtraCheese(){
        price +=extraCheese;
    }

    public void addExtraToppings(){
        price +=extraToppings;
    }

    public void getbag(){
        price += bag;
    }

    public void getPizzaPrice(){
        System.out.println("Total Bill :"+this.price);
    }
}


