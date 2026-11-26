package com.alpha.customerService.Service;

import java.time.LocalDate;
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
import org.springframework.web.client.RestTemplate;

import com.alpha.customerService.dto.BookSeatDto;
import com.alpha.customerService.dto.CustomerDTO;
import com.alpha.customerService.dto.MovieResponseDTO;
import com.alpha.customerService.dto.SeatResponseDTO;
import com.alpha.customerService.entity.Customer;
import com.alpha.customerService.exception.CustomerAlreadyExistException;
import com.alpha.customerService.exception.SeatAlreadyLockedException;
import com.alpha.customerService.repo.CustomerRepo;
import com.alpha.customerService.response.ResponseStructure;




@Service
public class CustomerService {
	@Autowired
	private CustomerRepo customerRepo;
	
	public ResponseEntity<ResponseStructure<Customer>> createCustomerAccount(Customer customer) {
		ResponseStructure<Customer> rs=new ResponseStructure<Customer>();
		if (customerRepo.findByPhone(customer.getPhone()).isPresent()) {
		    throw new CustomerAlreadyExistException();
		}
		
		Customer c=customerRepo.save(customer);
		rs.setStatusCode(HttpStatus.CREATED.value());
		rs.setMessage("customer Created Successfully");
		rs.setData(c);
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
	        LocalDate date) {

	    String url = "http://localhost:8080/theater/findShows"
	            + "?movieName={movieName}"
	            + "&language={language}"
	            + "&date={date}";

	    ResponseEntity<ResponseStructure> response =
	            restTemplate.getForEntity(
	                    url,
	                    ResponseStructure.class,
	                    movieName,
	                    language,
	                    date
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

	public @Nullable ResponseEntity<ResponseStructure<BookSeatDto>> lockSeatService(BookSeatDto bookSeatDto) {
		
		String url="http://localhost:8080/theater/lockSeats";
		HttpEntity<BookSeatDto> request =
		        new HttpEntity<>(bookSeatDto);
		try {
			

		ResponseEntity<ResponseStructure<BookSeatDto>> rs =
		        restTemplate.exchange(
		                url,
		                HttpMethod.POST,
		                request,
		                new ParameterizedTypeReference<ResponseStructure<BookSeatDto>>() {}
		        );

		return rs;
		}catch(Exception e) {
			throw new SeatAlreadyLockedException(e.getMessage());
		}
	}

}
