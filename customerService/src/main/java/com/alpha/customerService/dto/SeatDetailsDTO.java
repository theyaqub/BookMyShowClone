package com.alpha.customerService.dto;


public class SeatDetailsDTO {

    private String seatNo;
    private String category;
    private long price;

    public void setPrice(long price) {
		this.price = price;
	}

	public String getSeatNo() {
        return seatNo;
    }

    public long getPrice() {
		return price;
	}

	public void setSeatNo(String seatNo) {
        this.seatNo = seatNo;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

}
