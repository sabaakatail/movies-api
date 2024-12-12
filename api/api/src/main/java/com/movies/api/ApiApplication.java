package com.movies.api;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.movies.api.entities.Genre;
import com.movies.api.repositories.GenreRepository;

import com.movies.api.entities.Actor;
import com.movies.api.repositories.ActorRepository;

import java.time.LocalDate;

@SpringBootApplication
public class ApiApplication {

	private static final Logger log = LoggerFactory.getLogger(ApiApplication.class);

	public static void main(String[] args) {
		SpringApplication.run(ApiApplication.class, args);
	}

	@Bean
	public CommandLineRunner initializeGenres(GenreRepository genreRepository, ActorRepository actorRepository) {
		return (args) -> {
			genreRepository.save(new Genre("Action"));
			genreRepository.save(new Genre("Comedy"));
			genreRepository.save(new Genre("Drama"));
			genreRepository.save(new Genre("Horror"));
			genreRepository.save(new Genre("Science Fiction"));

			// Fetch all genres
			log.info("Genres found with findAll():");
			log.info("-------------------------------");
			genreRepository.findAll().forEach(genre -> {
				log.info(genre.toString());
			});
			log.info("");

			// Adding actors
			actorRepository.save(new Actor("Robert Downey Jr.", LocalDate.of(1965, 4, 4)));
			actorRepository.save(new Actor("Chris Hemsworth", LocalDate.of(1983, 8, 11)));
			actorRepository.save(new Actor("Scarlett Johansson", LocalDate.of(1984, 11, 22)));
			actorRepository.save(new Actor("Tom Hiddleston", LocalDate.of(1981, 2, 9)));
			actorRepository.save(new Actor("Chris Evans", LocalDate.of(1981, 6, 13)));
			actorRepository.save(new Actor("Mark Ruffalo", LocalDate.of(1967, 11, 22)));
			actorRepository.save(new Actor("Jeremy Renner", LocalDate.of(1971, 1, 7)));
			actorRepository.save(new Actor("Natalie Portman", LocalDate.of(1981, 6, 9)));
			actorRepository.save(new Actor("Tom Holland", LocalDate.of(1996, 6, 1)));
			actorRepository.save(new Actor("Chadwick Boseman", LocalDate.of(1976, 11, 29)));
			actorRepository.save(new Actor("Benedict Cumberbatch", LocalDate.of(1976, 7, 19)));
			actorRepository.save(new Actor("Paul Rudd", LocalDate.of(1969, 4, 6)));
			actorRepository.save(new Actor("Chris Pratt", LocalDate.of(1979, 6, 21)));
			actorRepository.save(new Actor("Elizabeth Olsen", LocalDate.of(1989, 2, 16)));
			actorRepository.save(new Actor("Samuel L. Jackson", LocalDate.of(1948, 12, 21)));

			// Fetch and log all actors
			log.info("Actors found with findAll():");
			log.info("-------------------------------");
			actorRepository.findAll().forEach(actor -> {
				log.info(actor.toString());
			});
			log.info("");

		};
	}

}
