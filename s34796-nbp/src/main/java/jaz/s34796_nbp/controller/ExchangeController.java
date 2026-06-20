package jaz.s34796_nbp.controller;

import jaz.s34796_nbp.model.ExchangeQuery;
import jaz.s34796_nbp.service.ExchangeService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalDateTime;

@RestController
@RequestMapping("exchange")
public class ExchangeController {
    private final ExchangeService exchangeService;
    public ExchangeController(ExchangeService exchangeService) {
        this.exchangeService = exchangeService;
    }
    @GetMapping("/{currency}")
    public ResponseEntity<ExchangeQuery> getAverageRate(
            @PathVariable String currency,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate
            ){
        ExchangeQuery result = exchangeService.calculateAverageRate(currency,startDate,endDate);
        return ResponseEntity.ok(result);
    }

}
