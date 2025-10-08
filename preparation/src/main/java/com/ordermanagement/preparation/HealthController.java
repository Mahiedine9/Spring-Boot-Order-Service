package com.ordermanagement.preparation;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

@RestController
public class HealthController {
    private final JdbcTemplate jdbc;

    public HealthController(JdbcTemplate jdbc) { this.jdbc = jdbc; }

    @GetMapping("/ping")
    public String ping() { return "preparation:pong \n"; }

    @GetMapping("/db")
    public String db() {
        Integer one = jdbc.queryForObject("SELECT 1", Integer.class);
        return (one != null && one == 1) ? "preparation:db:ok \n" : "preparation:db:ko \n";
    }
}
