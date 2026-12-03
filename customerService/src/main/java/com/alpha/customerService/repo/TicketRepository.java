package com.alpha.customerService.repo;



import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.alpha.customerService.entity.Ticket;

public interface TicketRepository
        extends JpaRepository<Ticket, Long> {
	List<Ticket> findByCustomer_Id(Long customerId);
	List<Ticket> findByCustomer_IdAndDateGreaterThanEqual(
	        Long customerId, LocalDate date);
	List<Ticket> findByCustomer_IdAndDateBefore(
	        Long customerId, LocalDate date);
}
