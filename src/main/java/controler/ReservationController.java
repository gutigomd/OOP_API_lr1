package controler;

import model.Reservation;
import model.ReservationStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/reservations")
public class ReservationController {

    @GetMapping
    public ResponseEntity<List<Reservation>> getAll() {
        return ResponseEntity.ok(Collections.singletonList(
                new Reservation(1L, LocalDateTime.now(), LocalDateTime.now().plusHours(2), ReservationStatus.ACTIVE)
        ));
    }

    @GetMapping("/active")
    public ResponseEntity<List<Reservation>> getActive() {
        return ResponseEntity.ok(Collections.singletonList(
                new Reservation(2L, LocalDateTime.now(), LocalDateTime.now().plusDays(1), ReservationStatus.ACTIVE)
        ));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> cancel(@PathVariable Long id) {
        return ResponseEntity.noContent().build();
    }
}