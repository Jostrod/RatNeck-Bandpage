package no.ratneck.backend.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;


public record ContactRequestDTO(

        @Email @NotBlank String replyTo,

        @NotBlank String message

) {
}
