package jaz.s34796_nbp.service;

import jaz.s34796_nbp.model.ExchangeQuery;
import jaz.s34796_nbp.model.NbpRate;
import jaz.s34796_nbp.model.NbpResponse;
import jaz.s34796_nbp.repository.ExchangeQueryRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
public class ExchangeService {
    private final NbpClient nbpClient;
    private final ExchangeQueryRepository exchangeQueryRepository;
    public ExchangeService(NbpClient nbpClient, ExchangeQueryRepository exchangeQueryRepository) {
        this.nbpClient = nbpClient;
        this.exchangeQueryRepository = exchangeQueryRepository;
    }
    public ExchangeQuery calculateAverageRate(String currency, LocalDate startDate, LocalDate endDate) {
        NbpResponse response = nbpClient.getRates(currency, startDate, endDate);
        BigDecimal sum = BigDecimal.ZERO;
        for (NbpRate rate : response.getRates()) {
            sum = sum.add(rate.getMid());
        }
        BigDecimal average = sum.divide(BigDecimal.valueOf(response.getRates().size()),
        4,
                RoundingMode.HALF_UP
                );
        ExchangeQuery query = new ExchangeQuery(
                currency.toUpperCase(),
                startDate,
                endDate,
                average,
                LocalDateTime.now()
        );
        return exchangeQueryRepository.save(query);

    }
}
