package com.alpha.theaterService.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public class ShowRequestDto {

    private long movieId;
    private long theaterId;
    private LocalDate showDate;
    private LocalTime showTime;
    private int screenNumber;
    private int seatCapacity;

    private long silverPrice;
    private long goldPrice;
    private long premiumPrice;

    public int getSeatCapacity() {
        return seatCapacity;
    }

    public void setSeatCapacity(int seatCapacity) {
        this.seatCapacity = seatCapacity;
    }

    public long getMovieId() {
        return movieId;
    }

    public void setMovieId(long movieId) {
        this.movieId = movieId;
    }

    public long getTheaterId() {
        return theaterId;
    }

    public void setTheaterId(long theaterId) {
        this.theaterId = theaterId;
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

    public long getSilverPrice() {
        return silverPrice;
    }

    public void setSilverPrice(long silverPrice) {
        this.silverPrice = silverPrice;
    }

    public long getGoldPrice() {
        return goldPrice;
    }

    public void setGoldPrice(long goldPrice) {
        this.goldPrice = goldPrice;
    }

    public long getPremiumPrice() {
        return premiumPrice;
    }

    public void setPremiumPrice(long premiumPrice) {
        this.premiumPrice = premiumPrice;
    }
}