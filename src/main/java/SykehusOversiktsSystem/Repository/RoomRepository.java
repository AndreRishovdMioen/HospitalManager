package SykehusOversiktsSystem.Repository;

import SykehusOversiktsSystem.Modules.Objects.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RoomRepository extends JpaRepository<Room, Long> {
}
