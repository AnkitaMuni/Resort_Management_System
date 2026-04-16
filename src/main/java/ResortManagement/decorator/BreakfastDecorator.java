package ResortManagement.decorator;

public class BreakfastDecorator extends RoomOptionsDecorator {

    public BreakfastDecorator(RoomBilling billing) {
        super(billing);
    }

    @Override
    public double getCost() {
        return super.getCost() + 500;
    }
}
