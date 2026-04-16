package ResortManagement.decorator;

public class BaseRoomBilling implements RoomBilling {

    private double basePrice;

    public BaseRoomBilling(double basePrice) {
        this.basePrice = basePrice;
    }

    @Override
    public double getCost() {
        return basePrice;
    }
}
