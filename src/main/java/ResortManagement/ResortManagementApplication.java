package ResortManagement;

import ResortManagement.model.Room;
import ResortManagement.repository.RoomRepository;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;

@SpringBootApplication
public class ResortManagementApplication {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = SpringApplication.run(ResortManagementApplication.class, args);
        RoomRepository roomRepo = context.getBean(RoomRepository.class);

        if (roomRepo.count() == 0) {
            // Using Strings now: "Available", "Occupied", or "Maintenance"
            roomRepo.save(new Room(null, "Available", 2000.0));
            roomRepo.save(new Room(null, "Maintenance", 2500.0));
            roomRepo.save(new Room(null, "Occupied", 3500.0));
            roomRepo.save(new Room(null, "Available", 5000.0));
            System.out.println("✅ Database Seeded with String Statuses!");
        }
    }
}