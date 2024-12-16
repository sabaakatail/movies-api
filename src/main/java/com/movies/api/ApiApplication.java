package com.movies.api;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.movies.api.entities.Genre;
import com.movies.api.entities.Movie;
import com.movies.api.repositories.GenreRepository;
import com.movies.api.repositories.MovieRepository;
import com.movies.api.entities.Actor;
import com.movies.api.repositories.ActorRepository;

import java.time.LocalDate;
import java.time.Year;
import java.util.Set;

@SpringBootApplication
public class ApiApplication {

	private static final Logger log = LoggerFactory.getLogger(ApiApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(ApiApplication.class, args);
	}

	@Bean
	public CommandLineRunner initializeApi(GenreRepository genreRepository, ActorRepository actorRepository,
			MovieRepository movieRepository) {
		return (args) -> {
			// Genres
			Genre genre1 = new Genre("Action");
			Genre genre2 = new Genre("Comedy");
			Genre genre3 = new Genre("Drama");
			Genre genre4 = new Genre("Horror");
			Genre genre5 = new Genre("Science Fiction");
			genreRepository.saveAll(Set.of(genre1, genre2, genre3, genre4, genre5));

			// Actors
			Actor actor1 = new Actor("Scarlett Johansson", LocalDate.of(1984, 11, 22));
			Actor actor2 = new Actor("Natalie Portman", LocalDate.of(1981, 6, 9));
			Actor actor3 = new Actor("Elizabeth Olsen", LocalDate.of(1989, 2, 16));
			Actor actor4 = new Actor("Gal Gadot", LocalDate.of(1985, 4, 30));
			Actor actor5 = new Actor("Emma Stone", LocalDate.of(1988, 11, 6));
			Actor actor6 = new Actor("Jennifer Lawrence", LocalDate.of(1990, 8, 15));
			Actor actor7 = new Actor("Charlize Theron", LocalDate.of(1975, 8, 7));
			Actor actor8 = new Actor("Margot Robbie", LocalDate.of(1990, 7, 2));
			Actor actor9 = new Actor("Angelina Jolie", LocalDate.of(1975, 6, 4));
			Actor actor10 = new Actor("Anne Hathaway", LocalDate.of(1982, 11, 12));
			Actor actor11 = new Actor("Emily Blunt", LocalDate.of(1983, 2, 23));
			Actor actor12 = new Actor("Keira Knightley", LocalDate.of(1985, 3, 26));
			Actor actor13 = new Actor("Emma Watson", LocalDate.of(1990, 4, 15));
			Actor actor14 = new Actor("Meryl Streep", LocalDate.of(1949, 6, 22));
			Actor actor15 = new Actor("Kate Winslet", LocalDate.of(1975, 10, 5));
			actorRepository
					.saveAll(Set.of(actor1, actor2, actor3, actor4, actor5, actor6, actor7, actor8, actor9, actor10,
							actor11, actor12, actor13, actor14, actor15));

			// Movies
			Movie movie1 = new Movie("Black Widow", Year.of(2021), 134, Set.of(actor1), Set.of(genre1, genre3));
			Movie movie2 = new Movie("Thor: The Dark World", Year.of(2013), 112, Set.of(actor2),
					Set.of(genre1, genre5));
			Movie movie3 = new Movie("WandaVision", Year.of(2021), 350, Set.of(actor3), Set.of(genre1, genre3));
			Movie movie4 = new Movie("Wonder Woman", Year.of(2017), 141, Set.of(actor4), Set.of(genre1, genre5));
			Movie movie5 = new Movie("Cruella", Year.of(2021), 134, Set.of(actor5), Set.of(genre2, genre3));
			Movie movie6 = new Movie("The Hunger Games", Year.of(2012), 142, Set.of(actor6), Set.of(genre1, genre3));
			Movie movie7 = new Movie("Mad Max: Fury Road", Year.of(2015), 120, Set.of(actor7),
					Set.of(genre1, genre4));
			Movie movie8 = new Movie("Harley Quinn: Birds of Prey", Year.of(2020), 109, Set.of(actor8),
					Set.of(genre1, genre2));
			Movie movie9 = new Movie("Salt", Year.of(2010), 100, Set.of(actor9), Set.of(genre1, genre4));
			Movie movie10 = new Movie("The Devil Wears Prada", Year.of(2006), 109, Set.of(actor10),
					Set.of(genre3, genre2));
			Movie movie11 = new Movie("A Quiet Place", Year.of(2018), 90, Set.of(actor11), Set.of(genre4, genre3));
			Movie movie12 = new Movie("Pride & Prejudice", Year.of(2005), 129, Set.of(actor12), Set.of(genre3));
			Movie movie13 = new Movie("Harry Potter and the Philosopher's Stone", Year.of(2001), 152, Set.of(actor13),
					Set.of(genre5, genre3));
			Movie movie14 = new Movie("The Iron Lady", Year.of(2011), 105, Set.of(actor14), Set.of(genre3));
			Movie movie15 = new Movie("Titanic", Year.of(1997), 195, Set.of(actor15), Set.of(genre3, genre2));
			Movie movie16 = new Movie("La La Land", Year.of(2016), 128, Set.of(actor5), Set.of(genre2));
			Movie movie17 = new Movie("Snow White and the Huntsman", Year.of(2012), 127, Set.of(actor7),
					Set.of(genre1, genre4));
			Movie movie18 = new Movie("Lucy", Year.of(2014), 89, Set.of(actor1), Set.of(genre1, genre5));
			Movie movie19 = new Movie("Red Sparrow", Year.of(2018), 140, Set.of(actor6), Set.of(genre1, genre3));
			Movie movie20 = new Movie("Maleficent", Year.of(2014), 97, Set.of(actor9), Set.of(genre4, genre3));

			movieRepository
					.saveAll(Set.of(movie1, movie2, movie3, movie4, movie5, movie6, movie7, movie8, movie9, movie10,
							movie11, movie12, movie13, movie14, movie15, movie16, movie17, movie18, movie19, movie20));

			// Log genres
			log.info("Genres found with findAll():");
			genreRepository.findAll().forEach(genre -> log.info(genre.toString()));

			// Log actors
			log.info("Actors found with findAll():");
			actorRepository.findAll().forEach(actor -> log.info(actor.toString()));

			// Log movies
			log.info("Movies found with findAll():");
			movieRepository.findAll().forEach(movie -> log.info(movie.toString()));
		};
	}
}
