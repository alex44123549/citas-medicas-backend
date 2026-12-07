package com.jaoviedo.citas.health;
import jakarta.validation.Valid;
import java.time.LocalDate;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import java.util.HashMap;
import java.util.Map;


@RestController
@RequestMapping("/health")
public class healthController {
    @GetMapping
    public Map<String,String> healthController() {
        return Map.of("status", "ok");
    }
}
