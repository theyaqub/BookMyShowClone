package com.alpha.theaterService.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.data.redis.core.script.DefaultRedisScript;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import com.alpha.theaterService.dto.BookSeatDto;
import com.alpha.theaterService.dto.LockedSeatResponseDTO;
import com.alpha.theaterService.dto.MovieRequestDTO;
import com.alpha.theaterService.dto.MovieResponseDTO;
import com.alpha.theaterService.dto.ReleaseSeatLockDto;
import com.alpha.theaterService.dto.ResponseStructure;
import com.alpha.theaterService.dto.SeatDetailsDTO;
import com.alpha.theaterService.dto.SeatStatusUpdateDto;
import com.alpha.theaterService.dto.ShowDetailsDTO;
import com.alpha.theaterService.dto.ShowRequestDto;
import com.alpha.theaterService.dto.TheaterDto;
import com.alpha.theaterService.dto.UpdateShowDto;
import com.alpha.theaterService.entity.Address;
import com.alpha.theaterService.entity.Movie;
import com.alpha.theaterService.entity.Seat;
import com.alpha.theaterService.entity.Show;
import com.alpha.theaterService.entity.Theater;
import com.alpha.theaterService.enums.SeatCategory;
import com.alpha.theaterService.enums.SeatStatus;
import com.alpha.theaterService.exception.MovieAlreadyExistException;
import com.alpha.theaterService.exception.MovieNotFoundException;
import com.alpha.theaterService.exception.SeatAlreadyLockedException;
import com.alpha.theaterService.exception.ShowAlreadyExistException;
import com.alpha.theaterService.exception.ShowNotFoundException;
import com.alpha.theaterService.exception.ShowScheduleConflictException;
import com.alpha.theaterService.exception.TheaterAlreadyExistException;
import com.alpha.theaterService.exception.TheaterNotFoundException;
import com.alpha.theaterService.repo.AddressRepository;
import com.alpha.theaterService.repo.SeatRepository;
import com.alpha.theaterService.repo.ShowRepository;
import com.alpha.theaterService.repo.TheaterRepository;

import jakarta.transaction.Transactional;

@Service
public class TheaterServices {

	@Autowired
	TheaterRepository theaterRepository;
	@Autowired
	AddressRepository addressRepository;

	public ResponseEntity<ResponseStructure<Theater>> createTheaterAcoount(Theater theater) {
		ResponseStructure<Theater> rs = new ResponseStructure<Theater>();
		if (theaterRepository.findBycontactNumber(theater.getContactNumber()).isPresent()) {
			throw new TheaterAlreadyExistException();
		}
		theater.setStatus("Closed");
//		theater.setAllPlayingShows(null);
		Address add = theater.getAddress();
		if (add == null) {
			System.out.println("add is null");
		} else {
			add = addressRepository.save(add);
		}
		Theater th1 = theaterRepository.save(theater);
		th1.setAddress(add);
		rs.setStatuscode(HttpStatus.CREATED.value());
		rs.setMessage("Theater Created Successfully");
		rs.setData(th1);
		return new ResponseEntity<ResponseStructure<Theater>>(rs, HttpStatus.CREATED);
	}

	public ResponseEntity<ResponseStructure<Theater>> findTheater(long id) {

		ResponseStructure<Theater> rs = new ResponseStructure<Theater>();
		Theater theater = theaterRepository.findById(id).orElseThrow(() -> new TheaterNotFoundException());
		rs.setStatuscode(HttpStatus.FOUND.value());
		rs.setMessage("Theater Created Successfully");
		rs.setData(theater);
		return new ResponseEntity<ResponseStructure<Theater>>(rs, HttpStatus.FOUND);

	}

	public ResponseEntity<ResponseStructure<Theater>> deleteTheaterById(long id) {
		ResponseStructure<Theater> rs = new ResponseStructure<Theater>();
		Theater theater = theaterRepository.findById(id).orElseThrow(() -> new TheaterNotFoundException());
		theaterRepository.delete(theater);
		rs.setStatuscode(HttpStatus.ACCEPTED.value());
		rs.setMessage("Theater Deleted Successfully");
		rs.setData(theater);
		return new ResponseEntity<ResponseStructure<Theater>>(rs, HttpStatus.ACCEPTED);
	}

	@Autowired
	private com.alpha.theaterService.repo.addMovieRepo addMovieRepo;

	public ResponseEntity<ResponseStructure<MovieResponseDTO>> addMovieService(MovieRequestDTO dto) {
		ResponseStructure<MovieResponseDTO> rs = new ResponseStructure<MovieResponseDTO>();
		if (addMovieRepo.existsByTitleIgnoreCaseAndLanguageIgnoreCase(dto.getTitle(), dto.getLanguage())) {
			throw new MovieAlreadyExistException();
		}

		Movie movie = new Movie();
		movie.setTitle(dto.getTitle());
		movie.setDescription(dto.getDescription());
		movie.setCast(dto.getCast());
		movie.setLanguage(dto.getLanguage());
		movie.setDuration(dto.getDuration());
		Movie SaveMovie = addMovieRepo.save(movie);

		MovieResponseDTO movieResponseDTO = new MovieResponseDTO();
		movieResponseDTO.setMovieId(SaveMovie.getId());
		movieResponseDTO.setTitle(SaveMovie.getTitle());
		movieResponseDTO.setDescription(SaveMovie.getDescription());
		movieResponseDTO.setCast(SaveMovie.getCast());
		movieResponseDTO.setLanguage(SaveMovie.getLanguage());
		movieResponseDTO.setDuration(SaveMovie.getDuration());
		rs.setStatuscode(HttpStatus.CREATED.value());
		rs.setMessage("Movie added successfully");
		rs.setData(movieResponseDTO);

		return new ResponseEntity<ResponseStructure<MovieResponseDTO>>(rs, HttpStatus.CREATED);

	}

	public ResponseEntity<ResponseStructure<MovieResponseDTO>> findMovieService(long id) {
		ResponseStructure<MovieResponseDTO> rs = new ResponseStructure<MovieResponseDTO>();
		Movie movie = addMovieRepo.findById(id).orElseThrow(() -> new MovieNotFoundException());
		MovieResponseDTO movieResponseDTO = new MovieResponseDTO();
		movieResponseDTO.setMovieId(movie.getId());
		movieResponseDTO.setTitle(movie.getTitle());
		movieResponseDTO.setDescription(movie.getDescription());
		movieResponseDTO.setCast(movie.getCast());
		movieResponseDTO.setLanguage(movie.getLanguage());
		rs.setStatuscode(HttpStatus.OK.value());
		rs.setMessage("Movie Found");
		rs.setData(movieResponseDTO);

		return new ResponseEntity<ResponseStructure<MovieResponseDTO>>(rs, HttpStatus.OK);

	}

	public ResponseEntity<ResponseStructure<List<Movie>>> allMovieService() {
		ResponseStructure<List<Movie>> rs = new ResponseStructure<List<Movie>>();
		List<Movie> allMovie = addMovieRepo.findAll();
		rs.setStatuscode(HttpStatus.OK.value());
		rs.setMessage("sucess");
		rs.setData(allMovie);
		return new ResponseEntity<ResponseStructure<List<Movie>>>(rs, HttpStatus.OK);

	}

	public ResponseEntity<ResponseStructure<MovieResponseDTO>> deleteMoviebyId(long id) {
		ResponseStructure<MovieResponseDTO> rs = new ResponseStructure<MovieResponseDTO>();
		Movie movie = addMovieRepo.findById(id).orElseThrow(() -> new MovieNotFoundException());
		MovieResponseDTO movieResponseDTO = new MovieResponseDTO();
		movieResponseDTO.setMovieId(movie.getId());
		movieResponseDTO.setTitle(movie.getTitle());
		movieResponseDTO.setDescription(movie.getDescription());
		movieResponseDTO.setCast(movie.getCast());
		movieResponseDTO.setLanguage(movie.getLanguage());
		addMovieRepo.deleteById(id);
		rs.setStatuscode(HttpStatus.OK.value());
		rs.setMessage("Movie Found and deleted");
		rs.setData(movieResponseDTO);

		return new ResponseEntity<ResponseStructure<MovieResponseDTO>>(rs, HttpStatus.OK);

	}

	@Autowired
	private ShowRepository repository;
//	public ResponseEntity<ResponseStructure<Show>> addNewShowService(ShowRequestDto dto) {
//		
//		ResponseStructure<Show> rs=new ResponseStructure<Show>();
//		// Find theater
//		Theater theater = theaterRepository.findById(dto.getTheaterId())
//		        .orElseThrow(() -> new TheaterNotFoundException());
//		// Find movie
//		Movie movie = addMovieRepo.findById(dto.getMovieId())
//		        .orElseThrow(() -> new MovieNotFoundException());
//		boolean exists = repository
//				.existsByTheater_IdAndShowDateAndShowTimeAndScreenNumber(
//				        dto.getTheaterId(),
//				        dto.getShowDate(),
//				        dto.getShowTime(),
//				        dto.getScreenNumber()
//				    );
//
//			if (exists) {
//			    throw new ShowAlreadyExistException();
//			}
//		// Create a new show
//		Show show = new Show();
//
//		show.setMovie(movie);
//		show.setTheater(theater);
//		show.setShowDate(dto.getShowDate());
//		show.setShowTime(dto.getShowTime());
//		show.setScreenNumber(dto.getScreenNumber());
//		repository.save(show);
//		
//		rs.setStatuscode(HttpStatus.CREATED.value());
//		rs.setMessage("movie :"+show.getMovie().getTitle()+" added");
//		rs.setData(show);
//		return new ResponseEntity<ResponseStructure<Show>>(rs,HttpStatus.CREATED);
//		
//	}

	public ResponseEntity<ResponseStructure<List<Show>>> findallShowService(long theaterid) {
		Theater theater = theaterRepository.findById(theaterid).orElseThrow(() -> new TheaterNotFoundException());
		List<Show> allShows = theater.getAllPlayingShows();

		ResponseStructure<List<Show>> rs = new ResponseStructure<List<Show>>();
		rs.setStatuscode(HttpStatus.OK.value());
		rs.setMessage("Success");
		rs.setData(allShows);

		return new ResponseEntity<ResponseStructure<List<Show>>>(rs, HttpStatus.OK);

	}

	public ResponseEntity<ResponseStructure<Show>> findShowByIdService(long showId) {
		Show show = repository.findById(showId).orElseThrow(() -> new ShowAlreadyExistException());
		ResponseStructure<Show> rs = new ResponseStructure<Show>();
		rs.setStatuscode(HttpStatus.OK.value());
		rs.setMessage("success");
		rs.setData(show);
		return new ResponseEntity<ResponseStructure<Show>>(rs, HttpStatus.OK);

	}

	private void validateNoOverlap(long theaterId, int screen, LocalDate date, LocalTime time, int duration,
			Long excludeShowId) {
		final int BUFFER = 15; // minutes between shows
		LocalDateTime newStart = LocalDateTime.of(date, time);
		LocalDateTime newEnd = newStart.plusMinutes(duration + BUFFER);

// load the day before, the day itself and the day after
		List<Show> nearby = repository.findByTheater_IdAndScreenNumberAndShowDateBetween(theaterId, screen,
				date.minusDays(1), date.plusDays(1));

		for (Show s : nearby) {
			if (excludeShowId != null && s.getId() == excludeShowId)
				continue;
			LocalDateTime start = LocalDateTime.of(s.getShowDate(), s.getShowTime());
			LocalDateTime end = start.plusMinutes(s.getMovie().getDuration() + BUFFER);
			if (newStart.isBefore(end) && newEnd.isAfter(start)) {
				throw new ShowScheduleConflictException("Screen " + screen + " is busy until " + end.toLocalTime());
			}
		}
	}

	public ResponseEntity<ResponseStructure<Show>> updateShowByIdService(UpdateShowDto d) {

		boolean exists = repository.existsByShowDateAndShowTimeAndScreenNumber(d.getShowDate(), d.getShowTime(),
				d.getScreenNumber());
		if (exists) {
			throw new ShowAlreadyExistException();
		}
		Show show = repository.findById(d.getId()).orElseThrow(() -> new ShowAlreadyExistException());

		validateNoOverlap(show.getTheater().getId(),d.getScreenNumber(),d.getShowDate(),d.getShowTime(),show.getMovie().getDuration(),show.getId());
		ResponseStructure<Show> rs = new ResponseStructure<Show>();
		show.setScreenNumber(d.getScreenNumber());
		show.setShowDate(d.getShowDate());
		show.setShowTime(d.getShowTime());

		Show savedShow = repository.save(show);

		rs.setStatuscode(HttpStatus.OK.value());
		rs.setMessage("success");
		rs.setData(savedShow);

		return new ResponseEntity<ResponseStructure<Show>>(rs, HttpStatus.OK);

	}

	public ResponseEntity<ResponseStructure<List<Movie>>> findMovieByNameService(String movieName) {

		List<Movie> movie = addMovieRepo.findByTitleContainingIgnoreCase(movieName.trim());

		ResponseStructure<List<Movie>> rs = new ResponseStructure<>();

		rs.setStatuscode(HttpStatus.OK.value());
		rs.setMessage("success");
		rs.setData(movie);

		return new ResponseEntity<ResponseStructure<List<Movie>>>(rs, HttpStatus.OK);
	}

	public ResponseStructure<List<Show>> findShowsByMovieDetails(String movieName, String language, LocalDate date,
			String city) {

		List<Show> shows = repository
				.findByMovie_TitleContainingIgnoreCaseAndMovie_LanguageIgnoreCaseAndShowDateAndTheater_CityIgnoreCase(
						movieName.trim(), language.trim(), date, city.trim());

		ResponseStructure<List<Show>> rs = new ResponseStructure<>();

		rs.setStatuscode(HttpStatus.OK.value());
		rs.setMessage("Shows fetched successfully");
		rs.setData(shows);

		return rs;
	}

	private List<Seat> generateSeats(Show show, int seatCapacity, long goldprice, long premiumprice, long silverprice) {

		if (seatCapacity <= 0) {
			throw new IllegalArgumentException("Seat capacity must be greater than zero");
		}

		List<Seat> seats = new ArrayList<>();

		int seatsPerRow = 10;
		int totalRows = (int) Math.ceil((double) seatCapacity / seatsPerRow);

		if (totalRows > 26) {
			throw new IllegalArgumentException("Maximum supported rows are 26");
		}

		int silverRows = (int) Math.ceil(totalRows / 3.0);
		int goldRows = (int) Math.ceil(totalRows / 3.0);

		for (int i = 0; i < seatCapacity; i++) {

			int rowIndex = i / seatsPerRow;
			int seatNumber = (i % seatsPerRow) + 1;

			String seatNo = (char) ('A' + rowIndex) + "" + seatNumber;

			SeatCategory category;
			long price;
			if (rowIndex < silverRows) {
				category = SeatCategory.SILVER;
				price = silverprice;
			} else if (rowIndex < silverRows + goldRows) {
				category = SeatCategory.GOLD;
				price = goldprice;
			} else {
				category = SeatCategory.PREMIUM;
				price = premiumprice;
			}

			Seat seat = new Seat(seatNo, category, SeatStatus.AVAILABLE, show, price);

			seats.add(seat);
		}

		return seats;
	}

	public ResponseStructure<Show> addNewShowService(ShowRequestDto dto) {

		// 1. Fetch theater
		Theater theater = theaterRepository.findById(dto.getTheaterId())
				.orElseThrow(() -> new TheaterNotFoundException());

		// 2. Fetch movie
		Movie movie = addMovieRepo.findById(dto.getMovieId()).orElseThrow(() -> new MovieNotFoundException());

		// 3. Check duplicate show
		boolean exists = repository.existsByTheater_IdAndShowDateAndShowTimeAndScreenNumber(dto.getTheaterId(),
				dto.getShowDate(), dto.getShowTime(), dto.getScreenNumber());

		if (exists) {
			throw new ShowAlreadyExistException();
		}
		
		validateNoOverlap(dto.getTheaterId(),dto.getScreenNumber(),dto.getShowDate(),dto.getShowTime(),movie.getDuration(),null);

		// 4. Create show
		Show show = new Show();

		show.setMovie(movie);
		show.setTheater(theater);
		show.setShowDate(dto.getShowDate());
		show.setShowTime(dto.getShowTime());
		show.setScreenNumber(dto.getScreenNumber());

		// 5. Generate seats for this show
		List<Seat> seats = generateSeats(show, dto.getSeatCapacity(), dto.getGoldPrice(), dto.getPremiumPrice(),
				dto.getSilverPrice());

		// 6. Attach seats to show
		show.setListSeats(seats);

		// 7. Save show and seats together
		Show savedShow = repository.save(show);

		// 8. Prepare response
		ResponseStructure<Show> rs = new ResponseStructure<>();

		rs.setStatuscode(HttpStatus.CREATED.value());
		rs.setMessage("Show and seats created successfully");
		rs.setData(savedShow);

		return rs;
	}

	@Autowired
	private SeatRepository seatRepository;

	public ResponseEntity<ResponseStructure<List<Seat>>> availableSeats(long showId) {

		List<Seat> listSeats = seatRepository.findByShow_Id(showId);
		ResponseStructure<List<Seat>> rs = new ResponseStructure<List<Seat>>();

		rs.setData(listSeats);
		rs.setMessage("List of Seats");
		rs.setStatuscode(HttpStatus.OK.value());

		return new ResponseEntity<ResponseStructure<List<Seat>>>(rs, HttpStatus.OK);
	}

	public ResponseEntity<ResponseStructure<List<String>>> findAllCitiesService() {

		List<String> cities = theaterRepository.findAllCities();

		ResponseStructure<List<String>> rs = new ResponseStructure<>();

		rs.setStatuscode(HttpStatus.OK.value());
		rs.setMessage("Cities fetched successfully");
		rs.setData(cities);

		return new ResponseEntity<>(rs, HttpStatus.OK);
	}

	@Autowired
	private StringRedisTemplate redisTemplate;

	public LockedSeatResponseDTO bookSeatService(BookSeatDto bookSeatDto) {
		// TODO Auto-generated method stub
		Show show = repository.findById(bookSeatDto.getShowId()).orElseThrow(() -> new ShowNotFoundException());
		List<String> seatNumbers = bookSeatDto.getSeatNo();
		if (seatNumbers == null || seatNumbers.isEmpty()) {
			throw new RuntimeException("Seat numbers cannot be empty");
		}
		if (seatNumbers.stream().distinct().count() != seatNumbers.size()) {
			throw new RuntimeException("Duplicate seat numbers provided");
		}
		List<Seat> seats = seatRepository.findByShow_IdAndSeatNoIn(bookSeatDto.getShowId(), seatNumbers);

		if (seats.size() != seatNumbers.size()) {
			throw new RuntimeException("Some seats do not exist for this show");
		}

		// Create Redis keys for each seat
		List<String> redisKeys = seatNumbers.stream()
				.map(seatNo -> "lockseat:" + bookSeatDto.getShowId() + ":" + seatNo).toList();

		// Lua script for atomic seat locking
		DefaultRedisScript<Long> script = new DefaultRedisScript<>();

		script.setScriptText("for i = 1, #KEYS do " + "if redis.call('EXISTS', KEYS[i]) == 1 then return 0 end "
				+ "end " + "for i = 1, #KEYS do " + "redis.call('SET', KEYS[i], ARGV[1], 'EX', ARGV[2]) " + "end "
				+ "return 1");

		script.setResultType(Long.class);

		// Execute the script
		Long result = redisTemplate.execute(script, redisKeys, String.valueOf(bookSeatDto.getCustomerId()), "300");

		if (result == null || !result.equals(1L)) {
			throw new SeatAlreadyLockedException("Some seats are already locked");
		}
		LockedSeatResponseDTO response = new LockedSeatResponseDTO();
		response.setShowId(bookSeatDto.getShowId());
		ShowDetailsDTO showDetails = new ShowDetailsDTO();

		showDetails.setMovieName(show.getMovie().getTitle());
		showDetails.setLanguage(show.getMovie().getLanguage());
		showDetails.setShowDate(show.getShowDate());
		showDetails.setShowTime(show.getShowTime());
		showDetails.setScreenNumber(show.getScreenNumber());
		showDetails.setTheaterId(show.getTheater().getId());

		response.setShowDetails(showDetails);

		List<SeatDetailsDTO> seatDetails = new ArrayList<>();

		for (Seat seat : seats) {

			SeatDetailsDTO detail = new SeatDetailsDTO();

			detail.setSeatNo(seat.getSeatNo());

			detail.setCategory(seat.getCategory().name());

			detail.setPrice(seat.getPrice());

			seatDetails.add(detail);
		}
		response.setSeatDetails(seatDetails);
		return response;

	}

	public ResponseEntity<ResponseStructure<Theater>> updateTheaterAccountService(long theaterId, TheaterDto dto) {

		Theater theater = theaterRepository.findById(theaterId).orElseThrow(() -> new TheaterNotFoundException());

		theater.setAddress(dto.getAddress());
		theater.setCity(dto.getCity());
		theater.setContactNumber(dto.getContactNumber());
		theater.setDescription(dto.getDescription());
		theater.setMailId(dto.getMailId());

		theater.setName(dto.getName());
		theater.setStatus(dto.getStatus());
		theater.setTotalScreens(dto.getTotalScreens());

		Theater savedTheater = theaterRepository.save(theater);
		ResponseStructure<Theater> rs = new ResponseStructure<Theater>();
		rs.setData(savedTheater);
		rs.setMessage("updated");
		rs.setStatuscode(HttpStatus.OK.value());

		return new ResponseEntity<ResponseStructure<Theater>>(rs, HttpStatus.OK);

	}

	public ResponseEntity<ResponseStructure<String>> deleteShowInTheaterByIdService(long showId, long theaterId) {

		Theater theater = theaterRepository.findById(theaterId).orElseThrow(() -> new TheaterNotFoundException());
		Show show = repository.findById(showId).orElseThrow(() -> new ShowNotFoundException());

		repository.delete(show);
		ResponseStructure<String> rs = new ResponseStructure<String>();
		rs.setData("show deleted");
		rs.setMessage("show deleted");
		rs.setStatuscode(HttpStatus.OK.value());

		return new ResponseEntity<ResponseStructure<String>>(rs, HttpStatus.OK);

	}

	public ResponseEntity<ResponseStructure<List<Show>>> findByShowByDateService(long theaterId, LocalDate showDate) {
		Theater theater = theaterRepository.findById(theaterId).orElseThrow(() -> new TheaterNotFoundException());
		List<Show> listShow = repository.findByShowDateAndTheater_Id(showDate, theaterId);

		ResponseStructure<List<Show>> rs = new ResponseStructure<List<Show>>();
		rs.setData(listShow);
		rs.setMessage("list of shows");
		rs.setStatuscode(HttpStatus.OK.value());

		return new ResponseEntity<ResponseStructure<List<Show>>>(rs, HttpStatus.OK);

	}

	@Transactional
	public void updateSeatsStatusService(SeatStatusUpdateDto statusUpdateDto) {

		Show show = repository.findById(statusUpdateDto.getShowId()).orElseThrow(() -> new ShowNotFoundException());
		List<Seat> listSeats = seatRepository.findByShow_IdAndSeatNoIn(show.getId(), statusUpdateDto.getSeatNos());

		for (Seat seat : listSeats) {
			seat.setStatus(SeatStatus.BOOKED);
		}
		seatRepository.saveAll(listSeats);

	}
	
	public void releaseSeatLocksService(ReleaseSeatLockDto dto) {

	    Long showId = dto.getShowId();
	    List<String> seatNumbers = dto.getSeatNumbers();

	    if (seatNumbers == null || seatNumbers.isEmpty()) {
	        throw new RuntimeException("No seats provided");
	    }

	    for (String seatNo : seatNumbers) {

	        String key = "lockseat:" + showId + ":" + seatNo;

	        redisTemplate.delete(key);
	    }
	}

	public ResponseStructure<MovieResponseDTO> updateMovieService(MovieResponseDTO dto) {
		Movie movie=addMovieRepo.findById(dto.getMovieId()).orElseThrow(()-> new MovieNotFoundException());
		boolean exists = addMovieRepo
		        .existsByTitleIgnoreCaseAndLanguageIgnoreCaseAndIdNot(
		                dto.getTitle(),
		                dto.getLanguage(),
		                dto.getMovieId()
		        );

		if (exists) {
		    throw new MovieAlreadyExistException();
		}
		
		movie.setCast(dto.getCast());
		movie.setDescription(dto.getDescription());
		movie.setDuration(dto.getDuration());
		movie.setLanguage(dto.getLanguage());
		movie.setTitle(dto.getTitle());
		
		addMovieRepo.save(movie);
		
		MovieResponseDTO responseDto = new MovieResponseDTO();
	    responseDto.setMovieId(movie.getId());
	    responseDto.setTitle(movie.getTitle());
	    responseDto.setDescription(movie.getDescription());
	    responseDto.setCast(movie.getCast());
	    responseDto.setLanguage(movie.getLanguage());
	    responseDto.setDuration(movie.getDuration());

	    ResponseStructure<MovieResponseDTO> response = new ResponseStructure<>();
	    response.setStatuscode(HttpStatus.OK.value());
	    response.setMessage("Movie updated successfully");
	    response.setData(responseDto);

	    return response;
	}

	public ResponseEntity<ResponseStructure<List<Show>>> findByshowByScreenAndTheaterIdService(long theaterId, int screenNumber) {
		theaterRepository.findById(theaterId)
        .orElseThrow(() -> new TheaterNotFoundException());
		List<Show> shows=repository.findByTheater_IdAndScreenNumber(theaterId, screenNumber);
		
		ResponseStructure<List<Show>> rs=new ResponseStructure<List<Show>>();
		rs.setData(shows);
		rs.setMessage("success");
		rs.setStatuscode(HttpStatus.OK.value());
		
		return new ResponseEntity<ResponseStructure<List<Show>>>(rs, HttpStatus.OK);
		
	}

	
	

}
