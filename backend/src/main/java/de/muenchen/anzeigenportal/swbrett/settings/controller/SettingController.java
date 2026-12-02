package de.muenchen.anzeigenportal.swbrett.settings.controller;

import de.muenchen.anzeigenportal.configuration.OpenAPIDocumentationConfiguration;
import de.muenchen.anzeigenportal.swbrett.settings.model.SettingName;
import de.muenchen.anzeigenportal.swbrett.settings.model.SettingTO;
import de.muenchen.anzeigenportal.swbrett.settings.service.SettingService;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/settings", produces = MediaType.APPLICATION_JSON_VALUE)
@SecurityRequirement(name = OpenAPIDocumentationConfiguration.SECURITY_SCHEME_NAME)
public class SettingController {

    @Autowired
    private SettingService service;

    @GetMapping()
    @ResponseStatus(HttpStatus.OK)
    public List<SettingTO> getSettings() {
        return service.getAllSettings();
    }

    @GetMapping("/{settingName}")
    @ResponseStatus(HttpStatus.OK)
    public SettingTO getSetting(@PathVariable("settingName") final SettingName settingName) {
        return service.getSetting(settingName);
    }

    @PutMapping()
    @ResponseStatus(HttpStatus.OK)
    public List<SettingTO> updateSettings(@RequestBody final List<SettingTO> settings, HttpServletRequest request) {
        return service.saveSettings(settings);
    }
}
