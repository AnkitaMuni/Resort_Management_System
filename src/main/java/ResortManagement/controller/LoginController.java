package ResortManagement.controller;

import ResortManagement.model.*;
import ResortManagement.repository.*;
import ResortManagement.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

@Controller
public class LoginController {

    @Autowired private UserService userService;
    @Autowired private GuestRepository guestRepository;
    @Autowired private RoomRepository roomRepository;
    @Autowired private TransactionRepository transactionRepository;
    @Autowired private LoyaltyProgram loyaltyProgram;

    @GetMapping("/dashboard")
    public String showDashboard(Model model) {
        List<Guest> guests = guestRepository.findAll();
        List<Transaction> txs = transactionRepository.findAll();

        double totalRevenue = txs.stream().mapToDouble(Transaction::getAmount).sum();
        long activeCheckins = guests.stream().filter(g -> "Checked In".equals(g.getStatus())).count();
        
        Map<Long, Double> spendingMap = txs.stream()
            .filter(t -> t.getGuest() != null)
            .collect(Collectors.groupingBy(t -> t.getGuest().getId(), 
                     Collectors.summingDouble(Transaction::getAmount)));

        model.addAttribute("guests", guests);
        model.addAttribute("spendingMap", spendingMap);
        model.addAttribute("totalRevenue", totalRevenue);
        model.addAttribute("activeBookings", activeCheckins);
        return "dashboard";
    }

    @PostMapping("/updateProfile")
    public String updateProfile(@RequestParam Long id, @RequestParam String phone, 
                                @RequestParam String gender, @RequestParam String address) {
        Guest guest = guestRepository.findById(id).orElseThrow();
        guest.setPhone(phone);
        guest.setGender(gender);
        guest.setAddress(address);
        guestRepository.save(guest);
        return "redirect:/dashboard";
    }

    @GetMapping("/checkout/{id}")
    public String checkOutGuest(@PathVariable Long id) {
        Guest guest = guestRepository.findById(id).orElseThrow();
        List<Transaction> guestTxs = transactionRepository.findAll().stream()
                .filter(t -> t.getGuest() != null && t.getGuest().getId().equals(id))
                .toList();
        
        if (!guestTxs.isEmpty()) {
            Transaction latest = guestTxs.get(guestTxs.size() - 1);
            int earned = loyaltyProgram.calculatePoints(latest.getAmount(), guest.getLoyaltyTier());
            guest.setPoints(guest.getPoints() + earned);
        }
        guest.setStatus("Checked Out");
        guestRepository.save(guest);

        // Find any occupied room and free it
        roomRepository.findAll().stream()
            .filter(r -> "Occupied".equals(r.getAvailable()))
            .findFirst()
            .ifPresent(r -> {
                r.setAvailable("Available");
                roomRepository.save(r);
            });
        return "redirect:/dashboard";
    }

    @PostMapping("/calculate-bill")
    public String calculateBill(@RequestParam Long guestId, @RequestParam Long roomId,
                                @RequestParam(required = false) boolean spa, @RequestParam(required = false) boolean dinner,
                                @RequestParam(required = false) boolean pickup, @RequestParam(required = false) boolean tour,
                                @RequestParam(required = false) boolean gym) {
        Room room = roomRepository.findById(roomId).orElseThrow();
        double total = room.getPrice();
        StringBuilder desc = new StringBuilder("Stay (Room #" + roomId + ")");
        if (spa) { total += 1500; desc.append(", Spa"); }
        if (dinner) { total += 2500; desc.append(", Dinner"); }
        if (pickup) { total += 1200; desc.append(", Pickup"); }
        if (tour) { total += 3000; desc.append(", Tour"); }
        if (gym) { total += 800; desc.append(", Gym"); }

        Guest guest = guestRepository.findById(guestId).orElseThrow();
        Transaction tx = new Transaction();
        tx.setAmount(total); tx.setDescription(desc.toString());
        tx.setDate(LocalDateTime.now()); tx.setGuest(guest);
        transactionRepository.save(tx);
        return "redirect:/dashboard";
    }

    @GetMapping("/updateStatus/{id}/{status}")
    public String updateStatus(@PathVariable Long id, @PathVariable String status) {
        Guest g = guestRepository.findById(id).orElseThrow();
        g.setStatus(status);
        guestRepository.save(g);
        return "redirect:/dashboard";
    }

    @GetMapping("/toggleRoomStatus/{id}/{status}")
    public String toggleRoomStatus(@PathVariable Long id, @PathVariable String status) {
        Room r = roomRepository.findById(id).orElseThrow();
        r.setAvailable(status);
        roomRepository.save(r);
        return "redirect:/rooms";
    }

    @GetMapping("/delete/{id}")
    public String deleteGuest(@PathVariable Long id) {
        guestRepository.deleteById(id);
        return "redirect:/dashboard";
    }

    @GetMapping("/rooms")
    public String showRooms(Model model) {
        model.addAttribute("rooms", roomRepository.findAll());
        return "rooms";
    }

    @GetMapping("/billing")
    public String showBilling(Model model) {
        model.addAttribute("guests", guestRepository.findAll());
        model.addAttribute("rooms", roomRepository.findAll());
        return "billing";
    }

    @GetMapping("/register")
    public String showReg() { return "register"; }
}