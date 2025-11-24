package io.github.arasdenizhan.httpservice.demo.web;

import io.github.arasdenizhan.httpservice.demo.service.CurrencyService;
import org.jspecify.annotations.NonNull;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/v1/currency")
public class CurrencyController {
    private static final String CURRENCY_EURO = "eur";
    private final CurrencyService currencyService;

    public CurrencyController(CurrencyService currencyService) {
        this.currencyService = currencyService;
    }

    @GetMapping(value = "/rest-client/eur")
    ResponseEntity<@NonNull String> euroWithRestClient(){
        return ResponseEntity.ok(currencyService.getWithRestClient(CURRENCY_EURO));
    }

    @GetMapping(value = "/web-client/eur")
    Mono<@NonNull String> euroWithWebClient(){
        return currencyService.getWithWebClient(CURRENCY_EURO);
    }

    @GetMapping(value = "/http-client/eur")
    Mono<@NonNull String> euroWithHttpClient(){
        return currencyService.getWithHttpServiceInterface(CURRENCY_EURO);
    }
}
