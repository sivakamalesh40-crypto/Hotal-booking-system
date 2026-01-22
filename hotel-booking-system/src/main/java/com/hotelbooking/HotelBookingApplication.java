package com.hotelbooking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer; // ADDED import

@SpringBootApplication
public class HotelBookingApplication extends SpringBootServletInitializer { // CHANGED: extends SpringBootServletInitializer

    public static void main(String[] args) {
        SpringApplication.run(HotelBookingApplication.class, args);
    }
}