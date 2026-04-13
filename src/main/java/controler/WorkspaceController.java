package controler;

import model.Workspace;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Collections;
import java.util.List;

@RestController
@RequestMapping("/workspaces")
public class WorkspaceController {

    @PostMapping
    public ResponseEntity<Workspace> create(@RequestBody Workspace ws) {
        ws.setId(101L);
        return new ResponseEntity<>(ws, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Workspace>> getAll() {
        return ResponseEntity.ok(Collections.singletonList(new Workspace(1L, "Open Space 1", 2, 10)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Workspace> getById(@PathVariable Long id) {
        return ResponseEntity.ok(new Workspace(id, "Meeting Room", 3, 5));
    }

    @GetMapping("/building/{buildingId}")
    public ResponseEntity<List<Workspace>> getByBuilding(@PathVariable Long buildingId) {
        return ResponseEntity.ok(Collections.singletonList(new Workspace(1L, "Office in Building " + buildingId, 1, 4)));
    }
}