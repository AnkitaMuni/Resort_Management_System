package ResortManagement.service;

import ResortManagement.model.Guest;
import ResortManagement.repository.GuestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private GuestRepository guestRepository;

    public void saveGuest(Guest guest) {
        // You can add logic here later, like password encryption
        // For now, it just persists the guest object to MySQL
        guestRepository.save(guest);
    }
}