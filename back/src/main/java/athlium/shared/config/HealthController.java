package athlium.shared.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    private static final Logger log = LoggerFactory.getLogger(HealthController.class);

    @GetMapping("/health")
    public String health() {
        log.info("Health check OK");
        return "OK";
    }

    @GetMapping("/error-test")
    public String errorTest() {
        log.error("Forced error log example");
        return "ERROR_LOGGED";
    }
}