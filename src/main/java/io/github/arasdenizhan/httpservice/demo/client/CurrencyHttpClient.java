package io.github.arasdenizhan.httpservice.demo.client;

import org.jspecify.annotations.NonNull;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.GetExchange;
import reactor.core.publisher.Mono;

public interface CurrencyHttpClient {
    @GetExchange("@{date}/v1/currencies/{currency}.json")
    Mono<@NonNull String> getCurrency(@PathVariable String date, @PathVariable String currency);
}
