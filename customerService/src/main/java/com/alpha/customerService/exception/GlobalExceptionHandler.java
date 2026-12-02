package com.alpha.customerService.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import com.alpha.customerService.response.ResponseStructure;
@ControllerAdvice

public class GlobalExceptionHandler {
	@ExceptionHandler(CustomerAlreadyExistException.class)
	public ResponseEntity<ResponseStructure<String>> CustomerAlreadyExistExceptionHandler() {
		ResponseStructure<String> rs = new ResponseStructure<String>();
		rs.setStatusCode(HttpStatus.ALREADY_REPORTED.value());
		rs.setMessage("customer already exist");
		rs.setData("customer Already Exist");
		
		return new ResponseEntity<ResponseStructure<String>>(rs,HttpStatus.FOUND);
	}
	@ExceptionHandler(CustomerNotFoundException.class)
	public ResponseEntity<ResponseStructure<String>> CustomerNotFoundExceptionHandler() {
		ResponseStructure<String> rs = new ResponseStructure<String>();
		rs.setStatusCode(HttpStatus.ALREADY_REPORTED.value());
		rs.setMessage("customer not found");
		rs.setData("customer not found");
		
		return new ResponseEntity<ResponseStructure<String>>(rs,HttpStatus.FOUND);
	}
	
	 @ExceptionHandler(SeatAlreadyLockedException.class)
	    public ResponseEntity<ResponseStructure<String>> handleSeatAlreadyLocked(
	            SeatAlreadyLockedException ex) {
		 ResponseStructure<String> rs = new ResponseStructure<String>();
			rs.setStatusCode(HttpStatus.CONFLICT.value());
			rs.setMessage(ex.getMessage());
			rs.setData(ex.getMessage());
	        return new ResponseEntity<ResponseStructure<String>>(
	                rs,
	                HttpStatus.CONFLICT
	        );
	    }
	 @ExceptionHandler(TicketNotFoundException.class)
	 public ResponseEntity<ResponseStructure<String>> ticketNotFoundExceptionHandler() {
		 ResponseStructure<String> rs = new ResponseStructure<String>();
		 rs.setStatusCode(HttpStatus.CONFLICT.value());
		 rs.setMessage("ticket not found");
		 rs.setData("success");
		 return new ResponseEntity<ResponseStructure<String>>(
				 rs,
				 HttpStatus.CONFLICT
				 );
	 }
	 
}