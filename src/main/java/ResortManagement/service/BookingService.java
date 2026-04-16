package ResortManagement.service;

import ResortManagement.model.Room;
import ResortManagement.model.User;
import ResortManagement.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BookingService {

    @Autowired
    private RoomRepository roomRepo;

    // Renamed to bookRoom to match your BookingController's call
    public double bookRoom(User user, int roomId, boolean useSpa) {
        Room room = roomRepo.findById((long) roomId).orElse(null);

        if (room != null) {
            // FIXED: Compare String instead of boolean
            if (!"Available".equals(room.getAvailable())) {
                System.out.println("Room #" + roomId + " is not available for booking.");
                return 0.0;
            }

            // FIXED: Set status as String "Occupied"
            room.setAvailable("Occupied");
            roomRepo.save(room); 
            
            double cost = room.getPrice();
            if (useSpa) cost += 1500.0;
            
            System.out.println("Booking successful for " + user.getName());
            return cost;
        }
        return 0.0;
    }
}