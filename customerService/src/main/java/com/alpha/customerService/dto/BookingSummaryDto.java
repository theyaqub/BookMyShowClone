package com.alpha.customerService.dto;


import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;

public class BookingSummaryDto {

    private String movieName;
    private String theaterName;
    private String city;
    private LocalDate showDate;
    private LocalTime showTime;
    private int screenNumber;
    private List<String> seatNumbers;
    private double ticketPrice;
    private double totalAmount;


    public BookingSummaryDto() {
    }

    public BookingSummaryDto(String movieName, String theaterName, String city,
            LocalDate showDate, LocalTime showTime, int screenNumber,
            List<String> seatNumbers, double ticketPrice,
             double totalAmount
            ) {
        this.movieName = movieName;
        this.theaterName = theaterName;
        this.city = city;
        this.showDate = showDate;
        this.showTime = showTime;
        this.screenNumber = screenNumber;
        this.seatNumbers = seatNumbers;
        this.ticketPrice = ticketPrice;
        this.totalAmount = totalAmount;
    }

    public String getMovieName() {
        return movieName;
    }

    public void setMovieName(String movieName) {
        this.movieName = movieName;
    }

    public String getTheaterName() {
        return theaterName;
    }

    public void setTheaterName(String theaterName) {
        this.theaterName = theaterName;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public LocalDate getShowDate() {
        return showDate;
    }

    public void setShowDate(LocalDate showDate) {
        this.showDate = showDate;
    }

    public LocalTime getShowTime() {
        return showTime;
    }

    public void setShowTime(LocalTime showTime) {
        this.showTime = showTime;
    }

    public int getScreenNumber() {
        return screenNumber;
    }

    public void setScreenNumber(int screenNumber) {
        this.screenNumber = screenNumber;
    }

    public List<String> getSeatNumbers() {
        return seatNumbers;
    }

    public void setSeatNumbers(List<String> seatNumbers) {
        this.seatNumbers = seatNumbers;
    }

    public double getTicketPrice() {
        return ticketPrice;
    }

    public void setTicketPrice(double ticketPrice) {
        this.ticketPrice = ticketPrice;
    }


    public double getTotalAmount() {
        return totalAmount;
    }

    public void setTotalAmount(double totalAmount) {
        this.totalAmount = totalAmount;
    }


}
