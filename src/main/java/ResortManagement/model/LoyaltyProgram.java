package ResortManagement.model;

import org.springframework.stereotype.Component;

@Component
public class LoyaltyProgram {

    public int calculatePoints(double billAmount, String tier) {
        double multiplier = 0.05; // Default Silver
        
        if ("Gold".equalsIgnoreCase(tier)) {
            multiplier = 0.10;
        } else if ("Platinum".equalsIgnoreCase(tier)) {
            multiplier = 0.20;
        }
        
        return (int) (billAmount * multiplier);
    }
}