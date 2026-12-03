package com.alpha.customerService.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.client.RestTemplate;

import com.alpha.customerService.dto.BookSeatDto;
import com.alpha.customerService.dto.CustomerDTO;
import com.alpha.customerService.dto.LockedSeatResponseDTO;
import com.alpha.customerService.dto.MovieResponseDTO;
import com.alpha.customerService.dto.SeatDetailsDTO;
import com.alpha.customerService.dto.SeatResponseDTO;
import com.alpha.customerService.dto.SeatStatusUpdateDto;
import com.alpha.customerService.entity.Customer;
import com.alpha.customerService.entity.Ticket;
import com.alpha.customerService.exception.CustomerAlreadyExistException;
import com.alpha.customerService.exception.CustomerNotFoundException;
import com.alpha.customerService.exception.SeatAlreadyLockedException;
import com.alpha.customerService.exception.TicketNotFoundException;
import com.alpha.customerService.repo.CustomerRepo;
import com.alpha.customerService.repo.TicketRepository;
import com.alpha.customerService.response.ResponseStructure;

import jakarta.validation.Valid;




@Service
public class CustomerService {
	@Autowired
	private CustomerRepo customerRepo;
	
	public ResponseEntity<ResponseStructure<Customer>> createCustomerAccount(@RequestBody @Valid CustomerDTO customer) {
		ResponseStructure<Customer> rs=new ResponseStructure<Customer>();
		if (customerRepo.findByPhone(customer.getPhone()).isPresent()) {
		    throw new CustomerAlreadyExistException();
		}
		Customer customer2=new Customer();
		customer2.setAge(customer.getAge());
		customer2.setGender(customer.getGender());
		customer2.setMail(customer.getMail());
		customer2.setName(customer.getName());
		customer2.setPhone(customer.getPhone());
		Customer csaved=customerRepo.save(customer2);
		rs.setStatusCode(HttpStatus.CREATED.value());
		rs.setMessage("customer Created Successfully");
		rs.setData(csaved);
		return new ResponseEntity<ResponseStructure<Customer>>(rs, HttpStatus.CREATED);
		
		
		
	}

	public ResponseEntity<ResponseStructure<Customer>> findCustomerById(long id) {
		ResponseStructure<Customer> rs=new ResponseStructure<Customer>();
		Customer c=customerRepo.findById(id).orElseThrow(()->new CustomerAlreadyExistException("Customer not found with id "+id));
		rs.setStatusCode(HttpStatus.FOUND.value());
		rs.setMessage("customer found");
		rs.setData(c);
		return new ResponseEntity<ResponseStructure<Customer>>(rs,HttpStatus.CREATED);
		
		
	}

	public ResponseEntity<ResponseStructure<Customer>> deleteCustomerById(long id) {
		ResponseStructure<Customer> rs=new ResponseStructure<Customer>();
		Customer c=customerRepo.findById(id).orElseThrow(()->new CustomerAlreadyExistException("Customer not found with id "+id));
		customerRepo.delete(c);
		rs.setStatusCode(HttpStatus.FOUND.value());
		rs.setMessage("customer with id "+ id+"deleteed");
		rs.setData(c);
		return new ResponseEntity<ResponseStructure<Customer>>(rs,HttpStatus.ACCEPTED);
	
	}

	@Autowired
	private RestTemplate restTemplate;
	
	public Object findMovieByNameService(String movieName) {
		
		System.out.println(movieName);
		
		String url="http://localhost:8080/customer/findMovieByName?MovieName="+movieName;
		
		Object movies=restTemplate.getForObject(url, Object.class);
		System.out.println(movies);
		return movies;
	}
	
	public ResponseStructure buyTicketsService(
	        String movieName,
	        String language,
	        LocalDate date,
	        String city) {

	    String url = "http://localhost:8080/theater/findShows"
	            + "?movieName={movieName}"
	            + "&language={language}"
	            + "&date={date}"
	            + "&city={city}";

	    ResponseEntity<ResponseStructure> response =
	            restTemplate.getForEntity(
	                    url,
	                    ResponseStructure.class,
	                    movieName,
	                    language,
	                    date,
	                    city
	            );

	    return response.getBody();
	}

	public @Nullable List<SeatResponseDTO> SelectSeats(long showId) {
		// TODO Auto-generated method stub
		String url = "http://localhost:8080/theater/selectSeat?showId=" + showId;

		ResponseEntity<ResponseStructure<List<SeatResponseDTO>>> response =
		        restTemplate.exchange(
		                url,
		                HttpMethod.GET,
		                null,
		                new ParameterizedTypeReference<ResponseStructure<List<SeatResponseDTO>>>() {}
		        );

		return response.getBody().getData();
	}
	
	@Autowired
	private TicketRepository ticketRepository;
	public LockedSeatResponseDTO lockSeatsService(BookSeatDto bookSeatDTo) {

	    String url = "http://localhost:8080/theater/lockSeats";

	    ResponseEntity<LockedSeatResponseDTO> response =
	            restTemplate.postForEntity(
	                    url,
	                    bookSeatDTo,
	                    LockedSeatResponseDTO.class
	            );

	    LockedSeatResponseDTO lockedResponse = response.getBody();

	    if (lockedResponse == null) {
	        throw new RuntimeException("Seat locking response is empty");
	    }

	    // Fetch customer
	    Customer customer = customerRepo.findById(bookSeatDTo.getCustomerId())
	            .orElseThrow(() -> new RuntimeException("Customer not found"));

	    // Calculate total booking price
	    double totalPrice = (double) lockedResponse.getSeatDetails()
	            .stream()
	            .mapToLong(SeatDetailsDTO::getPrice)
	            .sum();

	    // We will create the ticket objects here in the next step
	    List<Ticket> tickets = new ArrayList<>();

	    for (SeatDetailsDTO seatDetail : lockedResponse.getSeatDetails()) {

	        Ticket ticket = new Ticket();

	        ticket.setUsername(customer.getName());
	        ticket.setSeatNo(seatDetail.getSeatNo());
	        ticket.setMovieName(lockedResponse.getShowDetails().getMovieName());
	        ticket.setScreenNo(lockedResponse.getShowDetails().getScreenNumber());
	        ticket.setTotalAmount(seatDetail.getPrice());
	        ticket.setDate(lockedResponse.getShowDetails().getShowDate());
	        ticket.setLanguage(lockedResponse.getShowDetails().getLanguage());
	        ticket.setBookingDate(LocalDateTime.now());
	        ticket.setCustomer(customer);
	        ticket.setTheaterId(lockedResponse.getShowDetails().getTheaterId());
	        tickets.add(ticket);
	    }
	    ticketRepository.saveAll(tickets);
	    // sending the seat id and seatno to change the seat status to booked 
	    String url1="http://localhost:8080/theater/updateSeatsStatus";
	    SeatStatusUpdateDto statusUpdateDto=new SeatStatusUpdateDto();
	    statusUpdateDto.setShowId(lockedResponse.getShowId());
	    statusUpdateDto.setSeatNos(lockedResponse.getSeatDetails().stream()
	            .map(SeatDetailsDTO::getSeatNo)
	            .toList()
	    		);
	    
	    ResponseEntity<Void>  response1=restTemplate.postForEntity(
	    		url1,
	    		statusUpdateDto,
	    		Void.class
	    		);
	    		
	    return lockedResponse;
	}

	public void cancelTicketService(Long ticketId) {
		
		Ticket ticket=ticketRepository.findById(ticketId).orElseThrow(()-> new TicketNotFoundException());
		ticketRepository.delete(ticket);
	}

	public ResponseEntity<ResponseStructure<List<Ticket>>> ticketPurchaseHistoryService(long customerId) {
		Customer customer=customerRepo.findById(customerId).orElseThrow(()-> new CustomerNotFoundException());
		List<Ticket> listTickets=ticketRepository.findByCustomer_Id(customerId);
		ResponseStructure<List<Ticket>> rs= new ResponseStructure<List<Ticket>>();
		rs.setData(listTickets);
		rs.setMessage("success");
		rs.setStatusCode(HttpStatus.OK.value());
		
		return new ResponseEntity<ResponseStructure<List<Ticket>>>(rs, HttpStatus.OK);
		
	}

	public ResponseEntity<ResponseStructure<Ticket>> findTicketByTicketIdService(long ticketId) {
		
		Ticket ticket=ticketRepository.findById(ticketId).orElseThrow(()-> new TicketNotFoundException());
		
		ResponseStructure<Ticket> rs=new ResponseStructure<Ticket>();
		rs.setData(ticket);
		rs.setMessage("success");
		rs.setStatusCode(HttpStatus.OK.value());
		return new ResponseEntity<ResponseStructure<Ticket>>(rs, HttpStatus.OK);
		
	}

	public ResponseEntity<ResponseStructure<List<Ticket>>> ticketPurchaseUpcomingService(long customerId) {
		Customer customer=customerRepo.findById(customerId).orElseThrow(()-> new CustomerNotFoundException());
		LocalDate today=LocalDate.now();
		List<Ticket> listTicket= ticketRepository.findByCustomer_IdAndDateGreaterThanEqual(customerId,today);
		ResponseStructure<List<Ticket>> rs=new ResponseStructure<List<Ticket>>();
		rs.setData(listTicket);
		rs.setMessage("success");
		rs.setStatusCode(HttpStatus.OK.value());
		
		return new ResponseEntity<ResponseStructure<List<Ticket>>>(rs, HttpStatus.OK);
		
		
	}

	public ResponseEntity<ResponseStructure<List<Ticket>>> ticketPurchasePastService(long customerId) {
		Customer customer=customerRepo.findById(customerId).orElseThrow(()-> new CustomerNotFoundException());
		List<Ticket> pastTickets=ticketRepository.findByCustomer_IdAndDateBefore(customerId, LocalDate.now());
		
		ResponseStructure<List<Ticket>> rs=new ResponseStructure<List<Ticket>>();
		rs.setData(pastTickets);
		rs.setMessage("success");
		rs.setStatusCode(HttpStatus.OK.value());
		
		return new ResponseEntity<ResponseStructure<List<Ticket>>>(rs,HttpStatus.OK);
	}

}
