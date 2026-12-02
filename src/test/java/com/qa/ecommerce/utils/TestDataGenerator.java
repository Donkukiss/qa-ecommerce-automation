package com.qa.ecommerce.utils;

import com.github.javafaker.Faker;

import java.time.Year;
import java.util.Locale;

public final class TestDataGenerator {

    private static final Faker FAKER = new Faker(Locale.US);
    private static final String TEST_CARD_NUMBER = "4111111111111111";
    private static final String EMAIL_DOMAIN = "@qatest.com";
    private static final String[] COUNTRIES = {
            "United States", "Canada", "Australia", "New Zealand", "Singapore", "India", "Israel"
    };

    private TestDataGenerator() {
    }

    public static TestUser generateUser() {
        String firstName = onlyLetters(FAKER.name().firstName());
        String lastName = onlyLetters(FAKER.name().lastName());

        return new TestUser.Builder()
                .name(firstName + " " + lastName)
                .email(uniqueEmail(firstName + "." + lastName))
                .password("Qa" + FAKER.number().digits(6) + "!")
                .birthDate(
                        String.valueOf(FAKER.number().numberBetween(1, 29)),
                        String.valueOf(FAKER.number().numberBetween(1, 13)),
                        String.valueOf(FAKER.number().numberBetween(1975, 2005)))
                .firstName(firstName)
                .lastName(lastName)
                .company(FAKER.company().name())
                .address(FAKER.address().streetAddress())
                .address2(FAKER.address().secondaryAddress())
                .country(COUNTRIES[FAKER.number().numberBetween(0, COUNTRIES.length)])
                .state(FAKER.address().state())
                .city(FAKER.address().city())
                .zipcode(FAKER.address().zipCode())
                .mobileNumber("9" + FAKER.number().digits(8))
                .card(
                        TEST_CARD_NUMBER,
                        FAKER.number().digits(3),
                        String.format("%02d", FAKER.number().numberBetween(1, 13)),
                        String.valueOf(Year.now().getValue() + 3))
                .build();
    }

    public static String uniqueEmail(String prefix) {
        String cleanPrefix = prefix.toLowerCase(Locale.ROOT).replaceAll("[^a-z0-9.]", "");
        return cleanPrefix + "." + System.currentTimeMillis() + FAKER.number().digits(3) + EMAIL_DOMAIN;
    }

    private static String onlyLetters(String value) {
        return value.replaceAll("[^A-Za-z]", "");
    }
}
