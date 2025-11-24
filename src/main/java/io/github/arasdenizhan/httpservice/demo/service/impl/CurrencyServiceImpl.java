package io.github.arasdenizhan.httpservice.demo.service.impl;

import io.github.arasdenizhan.httpservice.demo.client.CurrencyHttpClient;
import io.github.arasdenizhan.httpservice.demo.service.CurrencyService;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.time.LocalDate;

@Service
public class CurrencyServiceImpl implements CurrencyService {

    private static final String CURRENCY_URI = "@%s/v1/currencies/%s.json";

    private final RestClient restClient;
    private final WebClient webClient;
    private final CurrencyHttpClient httpClient;

    public CurrencyServiceImpl(RestClient restClient, WebClient webClient, CurrencyHttpClient httpClient) {
        this.restClient = restClient;
        this.webClient = webClient;
        this.httpClient = httpClient;
    }

    @Override
    public Mono<@NonNull String> getWithWebClient(String currency) {
        String uri = String.format(CURRENCY_URI, LocalDate.now(), currency);
        return webClient.get().uri(uri).retrieve().bodyToMono(String.class);
    }

    @Override
    public String getWithRestClient(String currency) {
        String uri = String.format(CURRENCY_URI, LocalDate.now(), currency);
        return restClient.get().uri(uri).retrieve().body(String.class);
    }

    @Override
    public Mono<@NonNull String> getWithHttpServiceInterface(String currency) {
        return httpClient.getCurrency(LocalDate.now().toString(), currency);
    }
}
