package ResortManagement.repository;

import ResortManagement.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
    // You don't need to write any methods here! 
    // .findAll(), .save(), and .findById() are already included by Spring.
}