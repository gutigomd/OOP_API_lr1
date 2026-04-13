package controler;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/analytics")
public class AnalyticsController {
    @GetMapping("/workspaces/count")
    public String getWorkspacesCount() { return "GET /analytics/workspaces/count OK: 10"; }

    @GetMapping("/users/count")
    public String getUsersCount() { return "GET /analytics/users/count OK: 5"; }

    @GetMapping("/buildings/workload")
    public String getWorkload() { return "GET /analytics/buildings/workload OK: 75%"; }
}