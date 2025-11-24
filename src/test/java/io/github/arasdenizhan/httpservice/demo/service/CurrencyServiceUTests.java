package io.github.arasdenizhan.httpservice.demo.service;

import io.github.arasdenizhan.httpservice.demo.client.CurrencyHttpClient;
import io.github.arasdenizhan.httpservice.demo.service.impl.CurrencyServiceImpl;
import org.jspecify.annotations.NonNull;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.client.RestClient;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CurrencyServiceUTests {

    @Mock
    RestClient restClient;

    @Mock
    WebClient webClient;

    @Mock
    CurrencyHttpClient currencyHttpClient;

    @InjectMocks
    CurrencyServiceImpl testObject;

    @Test
    void testGetCurrencyWithHttpClient(){
        when(currencyHttpClient.getCurrency(anyString(), anyString()))
                .thenReturn(Mono.just("testBody"));

        Mono<@NonNull String> eur = testObject.getWithHttpServiceInterface("EUR");

        String value = eur.block();
        assertEquals("testBody", value);
    }

    @Test
    void testGetCurrencyWithRestClient(){
        RestClient.RequestBodyUriSpec requestBodyUriSpec = mock(RestClient.RequestBodyUriSpec.class);
        RestClient.ResponseSpec responseSpec = mock(RestClient.ResponseSpec.class);
        RestClient.RequestHeadersUriSpec headersUriSpec = mock(RestClient.RequestHeadersUriSpec.class);
        when(restClient.get()).thenReturn(headersUriSpec);
        when(headersUriSpec.uri(anyString())).thenReturn(requestBodyUriSpec);
        when(requestBodyUriSpec.retrieve()).thenReturn(responseSpec);
        when(responseSpec.body(String.class)).thenReturn("testResponseBody");

        String usd = testObject.getWithRestClient("USD");

        assertEquals("testResponseBody", usd);
    }

    @Test
    void testGetWithWebClient(){
        WebClient.RequestHeadersUriSpec headersUriSpec = mock(WebClient.RequestHeadersUriSpec.class);
        WebClient.RequestHeadersSpec requestHeadersSpec = mock(WebClient.RequestHeadersSpec.class);
        WebClient.ResponseSpec responseSpec = mock(WebClient.ResponseSpec.class);
        when(webClient.get()).thenReturn(headersUriSpec);
        when(headersUriSpec.uri(anyString())).thenReturn(requestHeadersSpec);
        when(requestHeadersSpec.retrieve()).thenReturn(responseSpec);
        when(responseSpec.bodyToMono(String.class)).thenReturn(Mono.just("testGbpValue"));


        Mono<@NonNull String> gbp = testObject.getWithWebClient("GBP");

        String value = gbp.block();
        assertEquals("testGbpValue", value);
    }

}
