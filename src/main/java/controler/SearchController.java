package controler;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/search")
public class SearchController {
    @GetMapping("/workspaces")
    public String searchWorkspaces(@RequestParam String query) { return "Search workspaces: " + query; }

    @GetMapping("/users")
    public String searchUsers(@RequestParam String query) { return "Search users: " + query; }
}