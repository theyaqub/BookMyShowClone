package com.alpha.customerService.dto;
import java.math.BigDecimal;
import java.util.List;

public class LockedSeatResponseDTO {

    private long showId;
    private List<SeatDetails> seatDetails;

    public static class SeatDetails {

        private String category;
        private BigDecimal price;
        private String seatNo;

        public String getCategory() {
            return category;
        }

        public void setCategory(String category) {
            this.category = category;
        }

        public BigDecimal getPrice() {
            return price;
        }

        public void setPrice(BigDecimal price) {
            this.price = price;
        }

        public String getSeatNo() {
            return seatNo;
        }

        public void setSeatNo(String seatNo) {
            this.seatNo = seatNo;
        }
    }

    public long getShowId() {
        return showId;
    }

    public void setShowId(long showId) {
        this.showId = showId;
    }

    public List<SeatDetails> getSeatDetails() {
        return seatDetails;
    }

    public void setSeatDetails(List<SeatDetails> seatDetails) {
        this.seatDetails = seatDetails;
    }
}
