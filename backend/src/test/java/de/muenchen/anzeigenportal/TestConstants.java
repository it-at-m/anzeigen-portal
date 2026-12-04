package de.muenchen.anzeigenportal;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@SuppressWarnings({ "PMD.TestClassWithoutTestCases" })
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class TestConstants {

    public static final String SPRING_TEST_PROFILE = "test";

    public static final String SPRING_NO_SECURITY_PROFILE = "no-security";

    public static final String SPRING_JSON_LOGGING_PROFILE = "json-logging";

    public static final String TESTCONTAINERS_POSTGRES_IMAGE = "postgres:16.0-alpine3.18";

}
