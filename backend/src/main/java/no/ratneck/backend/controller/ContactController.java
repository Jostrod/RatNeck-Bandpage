package no.ratneck.backend.controller;

import jakarta.validation.Valid;
import no.ratneck.backend.dto.ContactRequestDTO;
import no.ratneck.backend.service.ContactService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/contact")
public class ContactController {

    private final ContactService contactService;

    public ContactController(ContactService contactService) {
        this.contactService = contactService;
    }


    @PostMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void sendEmail(@Valid @RequestBody ContactRequestDTO contactRequestDTO){
        contactService.sendContactEmail(contactRequestDTO);
    }
}
