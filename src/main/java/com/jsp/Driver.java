package com.jsp;

import com.jsp.config.Config;
import com.jsp.model.Movie;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Driver {

    public static void main(String[] args) {

        ConfigurableApplicationContext context =
                new AnnotationConfigApplicationContext(Config.class);

        Movie movie = context.getBean(Movie.class);

        System.out.println("Movie Name: " + movie.getMovieName());
        System.out.println("Available Seats: " + movie.getAvailableSeats());

        movie.bookTicket(5);

        context.close();
    }
}
