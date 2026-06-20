package jaz.s34796_nbp.service;

import jaz.s34796_nbp.model.NbpResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;

@Service
public class NbpClient {
 private final RestTemplate restTemplate;
 public NbpClient(RestTemplate restTemplate) {
     this.restTemplate = restTemplate;
 }
 public NbpResponse getRates(String currency, LocalDate startDate, LocalDate endDate) {
     String url = "http://api.nbp.pl/api/exchangerates/rates/a/"
             + currency
             +"/"
             + startDate
             +"/"
             + endDate
             +"/?format=json";
     return restTemplate.getForObject(url, NbpResponse.class);
 }
}
