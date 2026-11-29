package ru.academits.alekseev.phonebookhibernate;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class PhoneBookHibernateOct26AlekseevApplication {
    public static void main(String[] args) {
        SpringApplication.run(PhoneBookHibernateOct26AlekseevApplication.class, args);
    }
}
