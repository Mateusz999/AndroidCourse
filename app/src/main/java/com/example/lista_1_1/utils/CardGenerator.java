package com.example.lista_1_1.utils;

import com.example.lista_1_1.model.BussinesCard;
import java.util.Random;

public class CardGenerator {

    private static final String[] FIRST_NAMES = {
            "Mateusz","Marek","Adrian","Marcin","Aleksander","Arkadiusz","Waldemar","Piotr","Dawid" };
    private static final String[] LAST_NAMES = {
            "Biernat","Kowalski","Wierzba","Trojan","Mochnik","Musiol","Harrari","Martyniuk","Halupczok","Orzel" };

    private static final String[] PHONE_NUMBERS = {
            "111 111 111","222 222 222 222","333 333 333","444 444 444","555 555 555","666 666 666","777 777 777","888 888 888","999 999 999","000 000 000" };

    private static final String[] DOMAINS = {
            "@gmail.com", "@o2.pl", "@wp.pl", "@example.com"
    };

    private static final  Random random = new Random();
    public static  BussinesCard generateRandomCard(){

        String firstname = FIRST_NAMES[random.nextInt(FIRST_NAMES.length)];
        String lastname = LAST_NAMES[random.nextInt(LAST_NAMES.length)];
        String phone = PHONE_NUMBERS[random.nextInt(PHONE_NUMBERS.length)];
        String email = generateEmail(firstname, lastname);


        return new BussinesCard(firstname,lastname,phone,email);
    };

    private static String generateEmail(String firstName, String lastName) {
        String domain = DOMAINS[random.nextInt(DOMAINS.length)];
        return (firstName + "." + lastName + domain).toLowerCase();
    }
}
