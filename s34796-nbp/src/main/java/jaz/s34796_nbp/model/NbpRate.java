package jaz.s34796_nbp.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public class NbpRate {
    private String no;
    private LocalDate effectiveDate;
    private BigDecimal mid;

    public String getNo() {
        return no;
    }
    public void setNo(String no) {
        this.no = no;
    }
    public LocalDate getEffectiveDate() {
        return effectiveDate;
    }
    public void setEffectiveDate(LocalDate effectiveDate) {
        this.effectiveDate = effectiveDate;
    }
    public BigDecimal getMid() {
        return mid;
    }
    public void setMid(BigDecimal mid) {
        this.mid = mid;
    }
}
