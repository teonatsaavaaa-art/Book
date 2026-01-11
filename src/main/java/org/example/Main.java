package org.example;

import net.datafaker.Faker;

public class Main {

    public static void main(String[] args) {

        Faker faker = new Faker();

        String title = faker.book().title();
        String author = faker.book().author();
        int pages = faker.number().numberBetween(100, 250);

        Book book = new Book(title, author, pages);


        System.out.println(book);
    }
}


