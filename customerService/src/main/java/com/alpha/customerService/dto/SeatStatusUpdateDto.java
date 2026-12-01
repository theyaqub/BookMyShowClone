package com.alpha.customerService.dto;

import java.util.List;

public class SeatStatusUpdateDto {
	
	private long showId;
	private List<String> seatNos;
	public long getShowId() {
		return showId;
	}
	public void setShowId(long showId) {
		this.showId = showId;
	}
	public List<String> getSeatNos() {
		return seatNos;
	}
	public void setSeatNos(List<String> seatNos) {
		this.seatNos = seatNos;
	}
	@Override
	public String toString() {
		return "SeatStatusUpdateDto [showId=" + showId + ", seatNos=" + seatNos + "]";
	}
	
	//getters and setters
	
	// tostring
	
}
