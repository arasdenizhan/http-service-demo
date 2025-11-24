package io.github.arasdenizhan.httpservice.demo.service;

import org.jspecify.annotations.NonNull;
import reactor.core.publisher.Mono;

public interface CurrencyService {
    Mono<@NonNull String> getWithWebClient(String currency);
    String getWithRestClient(String currency);
    Mono<@NonNull String> getWithHttpServiceInterface(String currency);
}
