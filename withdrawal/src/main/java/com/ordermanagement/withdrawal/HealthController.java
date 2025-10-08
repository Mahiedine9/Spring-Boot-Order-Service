package com.ordermanagement.withdrawal;

// import org.springframework.beans.factory.ObjectProvider;
import org.springframework.beans.factory.ObjectProvider;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {
    private final ObjectProvider<JdbcTemplate> jdbc;

    public HealthController(ObjectProvider<JdbcTemplate> jdbc) {
        this.jdbc = jdbc;
    }

    @GetMapping("/ping")
    public String ping() {
        return "withdrawal:pong \n";
    }

    @GetMapping("/db")
    public String db() {
        JdbcTemplate tpl = jdbc.getIfAvailable();
        if (tpl == null) return "withdrawal->db:not-configured \n";
        Integer one = tpl.queryForObject("SELECT 1", Integer.class);
        return (one != null && one == 1) ? "withdrawal->db:ok \n" : "withdrawal->db:ko \n";
    }
}
