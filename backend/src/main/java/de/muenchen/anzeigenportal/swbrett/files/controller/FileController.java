package de.muenchen.anzeigenportal.swbrett.files.controller;

import de.muenchen.anzeigenportal.configuration.OpenAPIDocumentationConfiguration;
import de.muenchen.anzeigenportal.swbrett.files.model.SwbFileTO;
import de.muenchen.anzeigenportal.swbrett.files.service.FileService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/files", produces = MediaType.APPLICATION_JSON_VALUE)
@SecurityRequirement(name = OpenAPIDocumentationConfiguration.SECURITY_SCHEME_NAME)
public class FileController {

    @Autowired
    private FileService service;

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public SwbFileTO getFile(@PathVariable("id") final long id) {
        return service.getFileTO(id);
    }
}
