package ResortManagement.controller;

import ResortManagement.model.User;
import ResortManagement.service.BookingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BookingController {

    @Autowired
    private BookingService bookingService;

    public void handleBooking(User user, int roomId, boolean breakfast) {
        // This now matches the method in the Service
        double cost = bookingService.bookRoom(user, roomId, breakfast);
        System.out.println("Total Booking Cost: ₹" + cost);
    }
}