package com.solvd.apiAutomation.utils;

import com.github.javafaker.Faker;
import com.github.javafaker.service.FakeValuesService;
import com.github.javafaker.service.RandomService;

import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class UserFactory {

    public static Map<String, Object> getRandomUser() {
        Map<String, Object> randomUser = new HashMap<>();

        Faker user = new Faker();
        FakeValuesService fakeValuesService = new FakeValuesService(Locale.ENGLISH, new RandomService());

        String email = fakeValuesService.bothify("??????????#####@??????.com");

        randomUser.put("name", user.name().fullName());
        randomUser.put("gender", "male");
        randomUser.put("email", email);
        randomUser.put("status", "active");

        return randomUser;
    }
}
