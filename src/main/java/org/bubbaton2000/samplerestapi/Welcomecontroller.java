package org.bubbaton2000.samplerestapi;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Welcomecontroller {

    @GetMapping("/welcome")
    public String welcome() {
    return "Welcome to the Sample REST API!";
    }
}
