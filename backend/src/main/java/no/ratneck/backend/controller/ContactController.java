package no.ratneck.backend.controller;

import jakarta.validation.Valid;
import no.ratneck.backend.dto.ContactRequestDTO;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contact")
public class ContactController {


    @PostMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void sendEmail(@Valid @RequestBody ContactRequestDTO contactRequestDTO){

    }
}
