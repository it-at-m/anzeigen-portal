package de.muenchen.anzeigenportal.swbrett.ads.controller;

import de.muenchen.anzeigenportal.configuration.OpenAPIDocumentationConfiguration;
import de.muenchen.anzeigenportal.swbrett.ads.model.AdCategory;
import de.muenchen.anzeigenportal.swbrett.ads.service.AdCategoryService;
import edu.umd.cs.findbugs.annotations.SuppressFBWarnings;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/categories", produces = MediaType.APPLICATION_JSON_VALUE)
@SecurityRequirement(name = OpenAPIDocumentationConfiguration.SECURITY_SCHEME_NAME)
@SuppressFBWarnings(
        value = { "ENTITY_LEAK", "ENTITY_MASS_ASSIGNMENT" },
        justification = "AdCategory entity only contains non-sensitive fields (id, name); returning it directly is the existing API design"
)
public class AdCategoryController {

    @Autowired
    private AdCategoryService service;

    @GetMapping()
    @ResponseStatus(HttpStatus.OK)
    public List<AdCategory> getAllAdCategories() {
        return service.getAdCategories();
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public AdCategory getAdCategory(@PathVariable("id") final long id) {
        return service.getAdCategory(id);
    }

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public AdCategory createAdCategory(@RequestBody final AdCategory adCategory, HttpServletRequest request) {
        return service.saveAdCategory(adCategory);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public AdCategory updateAdCategory(@PathVariable("id") long id, @RequestBody final AdCategory adCategory, HttpServletRequest request) {
        return service.saveAdCategory(adCategory);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void deleteAdCategory(@PathVariable("id") final long id, HttpServletRequest request) {
        service.deleteAdCategory(id);
    }
}
