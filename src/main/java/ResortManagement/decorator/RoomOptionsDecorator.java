package ResortManagement.decorator;

public abstract class RoomOptionsDecorator implements RoomBilling {

    protected RoomBilling billing;

    public RoomOptionsDecorator(RoomBilling billing) {
        this.billing = billing;
    }

    @Override
    public double getCost() {
        return billing.getCost();
    }
}
