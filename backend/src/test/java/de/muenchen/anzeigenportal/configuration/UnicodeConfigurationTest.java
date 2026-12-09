package de.muenchen.anzeigenportal.configuration;

import de.muenchen.anzeigenportal.MicroServiceApplication;
import de.muenchen.anzeigenportal.TestConstants;
import de.muenchen.anzeigenportal.swbrett.ads.model.AdCategory;
import de.muenchen.anzeigenportal.swbrett.ads.repository.AdCategoryRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.client.RestTestClient;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;
import org.testcontainers.utility.DockerImageName;

import static de.muenchen.anzeigenportal.TestConstants.SPRING_NO_SECURITY_PROFILE;
import static de.muenchen.anzeigenportal.TestConstants.SPRING_TEST_PROFILE;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@Testcontainers
@SpringBootTest(
        classes = { MicroServiceApplication.class },
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
@AutoConfigureRestTestClient
@ActiveProfiles(profiles = { SPRING_TEST_PROFILE, SPRING_NO_SECURITY_PROFILE })
class UnicodeConfigurationTest {

    @Container
    @ServiceConnection
    @SuppressWarnings("unused")
    private static final PostgreSQLContainer POSTGRE_SQL_CONTAINER = new PostgreSQLContainer(
            DockerImageName.parse(TestConstants.TESTCONTAINERS_POSTGRES_IMAGE));

    private static final String CATEGORY_ENDPOINT_URL = "/categories";

    /**
     * Decomposed string:
     * String "Ä-é" represented with unicode letters "A◌̈-e◌́"
     */
    private static final String TEXT_ATTRIBUTE_DECOMPOSED = "\u0041\u0308-\u0065\u0301";

    /**
     * Composed string:
     * String "Ä-é" represented with unicode letters "Ä-é".
     */
    private static final String TEXT_ATTRIBUTE_COMPOSED = "\u00c4-\u00e9";

    @Autowired
    private RestTestClient restTestClient;

    @Autowired
    private AdCategoryRepository adCategoryRepository;

    @Test
    void testForNfcNormalization() {
        // Persist category with decomposed string.
        final AdCategory request = new AdCategory();
        request.setName(TEXT_ATTRIBUTE_DECOMPOSED);
        assertEquals(TEXT_ATTRIBUTE_DECOMPOSED.length(), request.getName().length());
        final AdCategory response = restTestClient.post()
                .uri(CATEGORY_ENDPOINT_URL)
                .contentType(MediaType.APPLICATION_JSON)
                .body(request)
                .exchange()
                .expectStatus().isCreated()
                .expectBody(AdCategory.class)
                .returnResult()
                .getResponseBody();

        assertNotNull(response);

        // Check whether response contains a composed string.
        assertEquals(TEXT_ATTRIBUTE_COMPOSED, response.getName());
        assertEquals(TEXT_ATTRIBUTE_COMPOSED.length(), response.getName().length());

        // Check persisted entity contains a composed string via JPA repository.
        final AdCategory persistedCategory = adCategoryRepository.findById(response.getId()).orElse(null);
        assertNotNull(persistedCategory);
        assertEquals(TEXT_ATTRIBUTE_COMPOSED, persistedCategory.getName());
        assertEquals(TEXT_ATTRIBUTE_COMPOSED.length(), persistedCategory.getName().length());
    }

}
