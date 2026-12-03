package com.alpha.customerService.Controller;
import java.time.LocalDate;
import java.util.List;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.alpha.customerService.Service.CustomerService;
import com.alpha.customerService.dto.BookSeatDto;
import com.alpha.customerService.dto.CustomerDTO;
import com.alpha.customerService.dto.LockedSeatResponseDTO;
import com.alpha.customerService.dto.MovieResponseDTO;
import com.alpha.customerService.dto.ReleaseSeatLockDto;
import com.alpha.customerService.dto.SeatResponseDTO;
import com.alpha.customerService.entity.Customer;
import com.alpha.customerService.entity.Ticket;
import com.alpha.customerService.response.ResponseStructure;

import jakarta.validation.Valid;



@RestController

public class CustomerController {
	
	@Autowired
	private CustomerService CustomerService;
	@PostMapping("/Customer/CreateAccount")
	public ResponseEntity<ResponseStructure<Customer>> CreateCustomer(
	        @Valid @RequestBody CustomerDTO customer) {

	    return CustomerService.createCustomerAccount(customer);
	}
	
	
	@GetMapping("/Customer/Find")
	public ResponseEntity<ResponseStructure<Customer>> findCustomer(@RequestParam long id) {
		return CustomerService.findCustomerById(id);

	}
	
	@DeleteMapping("/Customer/delete")
	public ResponseEntity<ResponseStructure<Customer>> deleteCustomer(@RequestParam long id) {
		 return CustomerService.deleteCustomerById(id);
	}
	
	@GetMapping("/customer/findMovieByName")
	public Object findMovieByname(@RequestParam String MovieName) {
		return CustomerService.findMovieByNameService(MovieName);
	}
	
	@GetMapping("/customer/buyTickets")
	public ResponseEntity<?> buyTickets(
	        @RequestParam String movieName,
	        @RequestParam String language,
	        @RequestParam
	        @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
	        LocalDate date,
	        @RequestParam String city) {

	    return ResponseEntity.ok(
	            CustomerService.buyTicketsService(
	                    movieName, language, date,city
	            )
	    );
	}
	
	@GetMapping("/customer/selectSeat")
	public @Nullable List<SeatResponseDTO> selectSeats(@RequestParam long showId) {
		return CustomerService.SelectSeats(showId);
	}
	
	
	@PostMapping("/customer/lockSeat")
	public @Nullable LockedSeatResponseDTO lockSeat(@RequestBody BookSeatDto bookSeatDto) {
		return CustomerService.lockSeatsService(bookSeatDto);
	}
	
	@Autowired
	private RestTemplate restTemplate;
	@PostMapping("/customer/releaseSeatLocks")
	public void releaseSeatLocksService(ReleaseSeatLockDto dto) {

	    String url = "http://localhost:8080/theater/releaseSeatLocks";

	    ResponseEntity<String> response = restTemplate.postForEntity(
	        url,
	        dto,
	        String.class
	    );

	    if (!response.getStatusCode().is2xxSuccessful()) {
	        throw new RuntimeException("Unable to release seat locks");
	    }
	}
	
	@DeleteMapping("/customer/cancelTicket/{ticketId}")
	public ResponseEntity<String> cancelTicketController(
	        @PathVariable Long ticketId) {

	    CustomerService.cancelTicketService(ticketId);

	    return ResponseEntity.ok("Ticket cancelled successfully");
	}
	@GetMapping("/customer/ticketpurchase/history")
	public ResponseEntity<ResponseStructure<List<Ticket>>> ticketpurchasehistory(@RequestParam long customerId) {
		return CustomerService.ticketPurchaseHistoryService(customerId);
	}
	
	@GetMapping("/customer/ticketpurchase/find")
	public ResponseEntity<ResponseStructure<Ticket>> findTicketByTicketId(@RequestParam long ticketId) {
		return CustomerService.findTicketByTicketIdService(ticketId);
	}
	@GetMapping("/customer/ticketpurchase/upcoming")
	public ResponseEntity<ResponseStructure<List<Ticket>>> ticketpurchaseupcoming(@RequestParam long customerId) {
		return CustomerService.ticketPurchaseUpcomingService(customerId);
	}
	
	@GetMapping("/customer/ticketpurchase/past/")
	public ResponseEntity<ResponseStructure<List<Ticket>>> ticketPurchasePast(@RequestParam long customerId ) {
		return CustomerService.ticketPurchasePastService(customerId);
	}
	
}