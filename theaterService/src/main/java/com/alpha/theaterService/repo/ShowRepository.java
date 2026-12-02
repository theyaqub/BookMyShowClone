package com.alpha.theaterService.repo;


import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alpha.theaterService.entity.Show;

public interface ShowRepository
        extends JpaRepository<Show, Long> {
	public boolean existsByTheater_IdAndShowDateAndShowTimeAndScreenNumber(
	        long theaterId,
	        LocalDate showDate,
	        LocalTime showTime,
	        int screenNumber
	);
	public boolean existsByShowDateAndShowTimeAndScreenNumber(
			LocalDate showDate,
			LocalTime showTime,
			int screenNumber
			);
	
	public List<Show>
	findByMovie_TitleContainingIgnoreCaseAndMovie_LanguageIgnoreCaseAndShowDateAndTheater_CityIgnoreCase(
	        String movieName,
	        String language,
	        LocalDate showDate,
	        String city
	);
	public List<Show>
	findByShowDateAndTheater_Id(LocalDate showDate,long theaterId);
	public List<Show> findByTheater_IdAndScreenNumberAndShowDate(Long id, int screenNumber, LocalDate showDate);
	public List<Show> findByTheater_IdAndScreenNumberAndShowDateBetween(long theaterId, int screen, LocalDate minusDays,
			LocalDate plusDays);
	List<Show> findByTheater_IdAndScreenNumber(Long theaterId, int screenNumber);
}
