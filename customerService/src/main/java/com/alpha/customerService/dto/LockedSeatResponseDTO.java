package com.alpha.customerService.dto;

import java.util.List;

public class LockedSeatResponseDTO {

    private long showId;
    private ShowDetailsDTO showDetails;
    private List<SeatDetailsDTO> seatDetails;

    public long getShowId() {
        return showId;
    }

    public void setShowId(long showId) {
        this.showId = showId;
    }

    public ShowDetailsDTO getShowDetails() {
        return showDetails;
    }

    public void setShowDetails(ShowDetailsDTO showDetails) {
        this.showDetails = showDetails;
    }

    public List<SeatDetailsDTO> getSeatDetails() {
        return seatDetails;
    }

    public void setSeatDetails(List<SeatDetailsDTO> seatDetails) {
        this.seatDetails = seatDetails;
    }
}