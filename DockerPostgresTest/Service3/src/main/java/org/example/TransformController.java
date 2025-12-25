package org.example;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class TransformController {

    @Value("${internal.token}")
    private String internalToken;

    @PostMapping("/transform")
    public Map<String, String> transform(
            @RequestHeader("X-Internal-Token") String token,
            @RequestBody Map<String, String> body
    ) {
        if (!internalToken.equals(token)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN);
        }

        String text = body.get("text");
        return Map.of("result", text.toUpperCase());
    }
}