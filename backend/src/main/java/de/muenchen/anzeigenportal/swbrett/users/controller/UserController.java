package de.muenchen.anzeigenportal.swbrett.users.controller;

import de.muenchen.anzeigenportal.configuration.OpenAPIDocumentationConfiguration;
import de.muenchen.anzeigenportal.swbrett.users.model.SwbUserFind;
import de.muenchen.anzeigenportal.swbrett.users.model.SwbUserTO;
import de.muenchen.anzeigenportal.swbrett.users.service.UserService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@Slf4j
@RestController
@RequestMapping(value = "/users", produces = MediaType.APPLICATION_JSON_VALUE)
@SecurityRequirement(name = OpenAPIDocumentationConfiguration.SECURITY_SCHEME_NAME)
public class UserController {

    @Autowired
    private UserService service;

    @GetMapping("/admin/{userId}")
    @ResponseStatus(HttpStatus.OK)
    public SwbUserTO getUser(@PathVariable("userId") final long userId) {
        return service.getUser(userId);
    }

    /**
     * Put Method to encrypt the email with https.
     *
     * @param swbUserFind unique description in keycloak for every user
     * @return SwbUserTO with id, if user found. id = null if no user found
     */
    @PutMapping("/find")
    @ResponseStatus(HttpStatus.OK)
    public SwbUserTO findUser(@RequestBody final SwbUserFind swbUserFind) {
        // Not necessary anymore but security wise not that bad
        final String sanitizedId = swbUserFind.lhmObjectID().replaceAll("[\\r\\n\"]", "");
        final Optional<SwbUserTO> userTO = service.findUser(sanitizedId);
        log.debug("CONTROLLER | findUser was successful: {}", userTO.isPresent());
        return userTO.orElseGet(SwbUserTO::new);
    }

    @PostMapping()
    @ResponseStatus(HttpStatus.OK)
    public SwbUserTO createUser(@RequestBody final SwbUserTO userTO) {
        return service.createUser(userTO);
    }
}
