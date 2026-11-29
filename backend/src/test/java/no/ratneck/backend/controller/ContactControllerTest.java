package no.ratneck.backend.controller;


import no.ratneck.backend.config.SecurityConfig;
import no.ratneck.backend.dto.ContactRequestDTO;
import no.ratneck.backend.service.ContactService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;
import tools.jackson.databind.ObjectMapper;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(value = ContactController.class, properties = "ADMIN_PASSWORD=test")
@Import(SecurityConfig.class)
public class ContactControllerTest {

    @Autowired
    private MockMvc mvc;

    @Autowired
    private ObjectMapper objectMapper;

    @MockitoBean
    private ContactService contactService;

    @Test
    public void given_valid_request_when_post_contact_returns_no_content()throws Exception{
        ContactRequestDTO requestDTO = new ContactRequestDTO("email@email.com", "This is a message, hello!");

        mvc.perform(post("/api/contact").contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isNoContent());

        verify(contactService).sendContactEmail(requestDTO);

    }

    @Test
    public void given_invalid_email_when_post_contact_returns_bad_request()throws Exception{
        ContactRequestDTO requestDTO = new ContactRequestDTO("email", "This is a message");

        mvc.perform(post("/api/contact").contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isBadRequest());

        verify(contactService, never()).sendContactEmail(any(ContactRequestDTO.class));
    }

    @Test
    public void given_invalid_message_when_post_contact_returns_bad_request()throws Exception{
        ContactRequestDTO requestDTO = new ContactRequestDTO("email@email.com", "");

        mvc.perform(post("/api/contact").contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(requestDTO)))
                .andExpect(status().isBadRequest());
        verify(contactService, never()).sendContactEmail(any(ContactRequestDTO.class));
    }

    @Test
    public void given_not_authenticated_when_post_concerts_returns_unauthorized()throws Exception{
     ContactRequestDTO requestDTO = new ContactRequestDTO("email@email.com", "This is a message");

     mvc.perform(post("/api/concerts").contentType(MediaType.APPLICATION_JSON).content(objectMapper.writeValueAsString(requestDTO)))
             .andExpect(status().isUnauthorized());
    }





}
