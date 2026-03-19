public class CupcakeMachine {
    private int amount;
    private double cost;
    private int orderNum;

    public CupcakeMachine(int a, double p){
        amount =a;
        cost = p;
        orderNum = 1;
    }

    public String takeOrder(int i){
        if (i > amount) return "Order cannot be filled";
        String msg = "Order number " + orderNum + ", cost " + i * cost;
        amount -= i;
        orderNum++;
        return msg;
    }

    public double getCupcakeCost(){
        return cost;
    }

    public int getAvailCupcakes(){
        return amount;
    }
}
