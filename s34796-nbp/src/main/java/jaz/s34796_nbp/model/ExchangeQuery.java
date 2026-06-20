package jaz.s34796_nbp.model;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name="exchange_query")
public class ExchangeQuery {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String currency;
    private LocalDate startDate;
    private LocalDate endDate;
    private BigDecimal calculatedRate;
    private LocalDateTime queryDateTime;
    public ExchangeQuery() {}
    public ExchangeQuery(String currency, LocalDate startDate, LocalDate endDate, BigDecimal calculatedRate, LocalDateTime queryDateTime) {
        this.currency = currency;
        this.startDate = startDate;
        this.endDate = endDate;
        this.calculatedRate = calculatedRate;
        this.queryDateTime = LocalDateTime.now();
    }
    public Long getId() {
        return id;
    }
    public void setId(Long id) {
        this.id = id;
    }
    public String getCurrency() {
        return currency;
    }
    public void setCurrency(String currency) {
        this.currency = currency;
    }
    public LocalDate getStartDate() {
        return startDate;
    }
    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }
    public LocalDate getEndDate() {
        return endDate;
    }
    public void setEndDate(LocalDate endDate) {
        this.endDate = endDate;
    }
    public BigDecimal getCalculatedRate() {
        return calculatedRate;
    }
    public void setCalculatedRate(BigDecimal calculatedRate) {
        this.calculatedRate = calculatedRate;
    }
    public LocalDateTime getQueryDateTime() {
        return queryDateTime;
    }
    public void setQueryDateTime(LocalDateTime queryDateTime) {
        this.queryDateTime = queryDateTime;
    }

}
